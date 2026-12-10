package io.github.unurgunite.crystal.type

import com.intellij.openapi.project.Project
import com.intellij.psi.PsiElement
import com.intellij.psi.util.PsiTreeUtil
import io.github.unurgunite.crystal.psi.CrystalAssignment
import io.github.unurgunite.crystal.psi.CrystalExpression
import io.github.unurgunite.crystal.psi.CrystalMacroDefinition
import io.github.unurgunite.crystal.psi.CrystalMethodDefinition
import io.github.unurgunite.crystal.psi.CrystalTypes
import io.github.unurgunite.crystal.psi.util.extractParameterName
import io.github.unurgunite.crystal.type.CrystalExpressionTypeResolver
import io.github.unurgunite.crystal.type.CrystalMethodReturnTypeInference.inferReturnTypeOfMethodList
import io.github.unurgunite.crystal.type.CrystalMethodReturnTypeInference.splitTypeNames

/**
 * Basic type inference for Crystal variables.
 * Resolves the type of an identifier by analyzing its assignment or declaration context.
 * Literal shapes live in [CrystalLiteralTypeInference], method return types in
 * [CrystalMethodReturnTypeInference].
 */
object CrystalTypeInference {
    // Recursion budget for chained inference (`x = obj.foo`, unions, aliases).
    // Prevents the StackOverflow seen on self-referential assignments (`x = x.to_s`).
    private const val MAX_INFERENCE_DEPTH = 5

    /**
     * Infers the type (class name) of a variable at the given position.
     * Returns null if the type cannot be determined.
     */
    fun inferType(
        variableName: String,
        context: PsiElement,
        project: Project,
    ): String? {
        val types = inferTypeList(variableName, context, project)
        return if (types.isEmpty()) null else types.joinToString(" | ")
    }

    /**
     * All candidate types for [variableName], including union members (e.g. `Int32 | Nil`)
     * and receiver-derived types (e.g. `x = obj.foo` where `obj`'s type is known). Used by
     * Go-to-Definition and completion so a union-typed variable resolves methods across every
     * member type, not just the first.
     */
    fun inferTypeList(
        variableName: String,
        context: PsiElement,
        project: Project,
        depth: Int = 0,
    ): List<String> {
        if (depth > MAX_INFERENCE_DEPTH) return emptyList()
        // Cross-bridge guard: inferTypeList ↔ resolveType call each other
        // (`command.downcase` infers `command` whose assignment resolves
        // through the resolver back into inference). The `depth` parameter
        // resets at every bridge crossing (resolver calls inferTypeList
        // with default depth 0), so a parameter budget alone never trips —
        // redis cluster.cr hung the IDE this way (infinite ping-pong, not
        // a stack overflow: each hop does PSI walks). ThreadLocal because
        // inference runs on EDT and background threads concurrently.
        val cross = crossBridgeDepth.get()
        if (cross > MAX_INFERENCE_DEPTH) return emptyList()
        crossBridgeDepth.set(cross + 1)
        try {
            return inferInScope(variableName, context, project, depth)
        } finally {
            crossBridgeDepth.set(cross)
        }
    }

    /** One scope-bound attempt: declared ivars, parameters, then assignments. */
    private fun inferInScope(
        variableName: String,
        context: PsiElement,
        project: Project,
        depth: Int,
    ): List<String> {
        // `@`-prefixed queries never match parameters by exact name (the
        // shorthand strip only fires from the param side), so consult declared
        // ivar types first; assignments still follow through the index below.
        if (variableName.trimStart().startsWith("@")) {
            val declared = CrystalInstanceVarTypeInference.inferDeclaredType(variableName, context)
            if (declared.isNotEmpty()) return declared
        }
        val paramType = CrystalTypeScope.parameterTypes(variableName, context)
        if (paramType != null) return paramType
        // Re-entry guard: a self-referential assignment (`x = x.copy_with ...`)
        // resolves the whole assignment list again for `x`. Depth caps alone
        // cannot help: every level re-resolves EVERY assignment to the name,
        // so N such lines cost N^depth (measured: 4 lines 4s, 6 lines 27s,
        // 10 lines 348s — a file with 17 never finishes highlighting).
        // The re-entrant call cannot contribute a new candidate anyway, so
        // returning empty breaks the cycle and leaves the real initializer.
        val resolving = resolvingNames.get()
        if (!resolving.add(variableName)) return emptyList()
        try {
            return inferFromAssignmentList(variableName, context, project, depth)
        } finally {
            resolving.remove(variableName)
        }
    }

    private val crossBridgeDepth = ThreadLocal.withInitial { 0 }

    /**
     * Variable names being inferred up the current call chain (see the re-entry
     * guard in [inferTypeList]). ThreadLocal because inference runs on EDT and
     * background threads concurrently.
     */
    private val resolvingNames = ThreadLocal.withInitial { mutableSetOf<String>() }

    /**
     * Search for assignments to this variable in the current scope.
     * Patterns recognized:
     * - x = Klasse.new → type is "Klasse"
     * - x = Klasse.method_name → return type (union) of method_name
     * - x = receiver.method → return type of method on the inferred receiver type
     * - x = method_name → return type (union) of top-level/enclosing method
     * Reassigned variables accumulate all candidate types (unions are preserved).
     *
     * Candidates come from [CrystalAssignmentIndex] (one cached walk per file
     * version), not a fresh whole-file scan — inference recurses, and a fresh
     * scan per level drowned the IDE on big files (`path.cr`).
     */
    private fun inferFromAssignmentList(
        name: String,
        context: PsiElement,
        project: Project,
        depth: Int,
    ): List<String> {
        val containingFile = context.containingFile ?: return emptyList()
        val assignments = CrystalAssignmentIndex.assignmentsFor(containingFile, name)
        val results = mutableListOf<String>()
        for (assignment in assignments.reversed()) {
            results.addAll(inferFromSingleAssignment(assignment, name, context, project, depth))
        }
        return results.distinct()
    }

    /** Types contributed by one assignment, or empty when it does not target [name]. */
    private fun inferFromSingleAssignment(
        assignment: CrystalAssignment,
        name: String,
        context: PsiElement,
        project: Project,
        depth: Int,
    ): List<String> {
        val targetText = CrystalAssignmentTarget.targetText(assignment) ?: return emptyList()
        val expr = CrystalAssignmentTarget.rhs(assignment) ?: return emptyList()
        // Locals do not leak across def/macro boundaries: `command = ...` in one
        // method must not type the same-named local of another. Ivars belong to
        // the type, so they are exempt.
        val leaks =
            !targetText.startsWith("@") &&
                CrystalTypeScope.enclosing(assignment) != CrystalTypeScope.enclosing(context)
        val relevant =
            (targetText == name || targetText == "@$name") &&
                assignment.textOffset <= context.textOffset &&
                !leaks
        return if (relevant) inferTypeFromExpressionList(expr, project, depth) else emptyList()
    }

    /**
     * Infers the type(s) from an expression, returning every candidate (union members
     * preserved). Dispatches in specificity order: literals, control-flow, collection
     * shapes, then `Klasse.new` / `Klasse.method` / `receiver.method` / bare calls.
     */
    private fun inferTypeFromExpressionList(
        expr: PsiElement,
        project: Project,
        depth: Int,
    ): List<String> {
        inferFromScalarOrControlFlow(expr)?.let { return it }
        CrystalLiteralTypeInference.inferFromCollectionShape(expr)?.let { return it }
        inferFromDottedCall(expr, project, depth)?.let { return it }
        inferFromIvarRef(expr, project, depth)?.let { return it }
        return inferFromBareCall(expr, project)
    }

    /** Scalar literals and ternary/control-flow (delegated, may be a union). */
    private fun inferFromScalarOrControlFlow(expr: PsiElement): List<String>? {
        val literalType = CrystalLiteralTypeInference.inferFromLiteral(expr)
        if (literalType != null) return listOf(literalType)

        // Ternary / control-flow: delegate to CrystalExpressionTypeResolver (may be a union)
        if (expr is CrystalExpression) {
            val resolved = CrystalExpressionTypeResolver.resolveType(expr)
            if (resolved != null) return splitTypeNames(resolved.typeName)
        }
        return null
    }

    /**
     * Dotted calls: `Klasse.new`, `Klasse.method(...)` and `receiver.method`
     * (receiver type inferred recursively). Returns null when no dotted pattern matches.
     *
     * Chained calls (`ENV.fetch(...).to_i`) resolve through the tail-aware
     * expression resolver first: the head-match regexes below would otherwise
     * type the chain by its first link (`.fetch` → String, losing `.to_i`).
     */
    private fun inferFromDottedCall(
        expr: PsiElement,
        project: Project,
        depth: Int,
    ): List<String>? {
        if (expr is CrystalExpression) {
            val resolved = CrystalExpressionTypeResolver.resolveType(expr)
            if (resolved != null) return splitTypeNames(resolved.typeName)
        }
        val text = expr.text.trim()

        // Pattern: Klasse.new (handles multi-line args and bare args without parens).
        // Leading `::` tolerated (`::Set(String).new`); generic args kept.
        val newMatch = Regex("""^(?:::)?([A-Z]\w*(?:::\w+)*)(\([^)]*\))?\.new(?:\([\s\S]*\)|\s+[\s\S]+)?$""").find(text)
        if (newMatch != null) {
            val args = newMatch.groupValues[2]
            return listOf(newMatch.groupValues[1] + args)
        }

        // Pattern: Klasse.method_name(...) (handles multi-line args and bare args)
        val classMethodMatch = Regex("""^([A-Z]\w*(?:::\w+)*)\.(\w+)(?:\([\s\S]*\)|\s+[\s\S]+)?$""").find(text)
        if (classMethodMatch != null) {
            return inferFromClassMethodMatch(classMethodMatch, project)
        }

        return inferFromReceiverMethodCall(expr, text, project, depth)
    }

    private fun inferFromClassMethodMatch(
        classMethodMatch: MatchResult,
        project: Project,
    ): List<String> {
        val className = classMethodMatch.groupValues[1]
        val methodName = classMethodMatch.groupValues[2]
        if (methodName == "new") return listOf(className)
        return inferReturnTypeOfMethodList(methodName, className, project)
    }

    /**
     * Pattern: receiver.method where receiver is a variable (e.g. x = obj.foo).
     * Infers the receiver's type, then the method's return type across that type.
     * Returns null when the text is not a receiver-method call at all; an empty
     * list when it is, but the receiver type is unknown (no guessing).
     */
    private fun inferFromReceiverMethodCall(
        expr: PsiElement,
        text: String,
        project: Project,
        depth: Int,
    ): List<String>? {
        val recvMethodMatch =
            Regex("""^([a-z]\w*)\.(\w+)(?:\([\s\S]*\)|\s+[\s\S]+)?$""").find(text)
                ?: return null
        val recv = recvMethodMatch.groupValues[1]
        val meth = recvMethodMatch.groupValues[2]
        val recvTypes = inferTypeList(recv, expr, project, depth + 1)
        val results = mutableListOf<String>()
        for (rt in recvTypes) results.addAll(inferReturnTypeOfMethodList(meth, rt, project))
        // Receiver type unknown — no guess; fall through (no bare-call match for `a.b`).
        return results
    }

    /** Bare method call (no dot): return type union of that method, if lowercase. */
    private fun inferFromBareCall(
        expr: PsiElement,
        project: Project,
    ): List<String> {
        // Pattern: bare method_call (no dot) (handles multi-line args and bare args)
        val bareCallMatch = Regex("""^(\w+)(?:\([\s\S]*\)|\s+[\s\S]+)?$""").find(expr.text.trim()) ?: return emptyList()
        val methodName = bareCallMatch.groupValues[1]
        // Only if it starts with lowercase (method, not class)
        if (!methodName[0].isLowerCase()) return emptyList()
        return inferReturnTypeOfMethodList(methodName, null, project, expr.containingFile)
    }
}

/**
 * `@ivar` / `@@cvar` reference: declared types first (shorthand params,
 * property declarations), then `@ivar = expr` assignments. Ivar-shaped
 * text returns a list (possibly empty = unknown, no guessing); null when
 * the text is not an ivar at all, so other shapes still fall through.
 *
 * File-level (not a member) to keep the object above under detekt's
 * TooManyFunctions budget — same pattern as the matchers in
 * CrystalDotCallReference.kt.
 */
private fun inferFromIvarRef(
    expr: PsiElement,
    project: Project,
    depth: Int,
): List<String>? {
    val text = expr.text.trim()
    if (!CrystalInstanceVarTypeInference.isIvarRef(text)) return null
    return CrystalInstanceVarTypeInference.inferIvarType(text, expr, project, depth)
}
