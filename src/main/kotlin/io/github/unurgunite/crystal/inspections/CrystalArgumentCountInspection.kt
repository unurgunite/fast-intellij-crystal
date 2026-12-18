package io.github.unurgunite.crystal.inspections

import com.intellij.codeInspection.LocalInspectionTool
import com.intellij.codeInspection.ProblemHighlightType
import com.intellij.codeInspection.ProblemsHolder
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiElementVisitor
import io.github.unurgunite.crystal.inspections.CrystalOverloadEvaluator.OverloadMatch
import io.github.unurgunite.crystal.psi.CrystalBareArgumentList
import io.github.unurgunite.crystal.psi.CrystalBareCommandExpression
import io.github.unurgunite.crystal.psi.CrystalBareCommandSpaceFirst
import io.github.unurgunite.crystal.psi.CrystalBareMethodCallExpression
import io.github.unurgunite.crystal.psi.CrystalCallArgs
import io.github.unurgunite.crystal.psi.CrystalDotCallAccess
import io.github.unurgunite.crystal.psi.CrystalMethodCallExpression
import io.github.unurgunite.crystal.psi.CrystalMethodDefinition
import io.github.unurgunite.crystal.psi.CrystalTypes
import io.github.unurgunite.crystal.type.CrystalCallArguments
import io.github.unurgunite.crystal.type.CrystalCallArguments.ArgumentInfo
import io.github.unurgunite.crystal.type.CrystalCallArguments.DotCallInfo
import io.github.unurgunite.crystal.type.CrystalDotCallScan
import io.github.unurgunite.crystal.type.CrystalMethodLookup
import io.github.unurgunite.crystal.type.CrystalMethodOwner
import io.github.unurgunite.crystal.type.CrystalTypeHierarchy

/**
 * Inspection that validates argument count against method parameter definitions.
 * Reports warnings when:
 * - Required (non-default) parameters are missing
 * - Too many arguments are provided (excess args highlighted individually)
 *
 * Handles:
 * - Parenthesized calls: foo(arg1, arg2)
 * - Bare calls: foo arg1, arg2
 * - DOT-calls: Foo.bar(arg1)
 * - Named arguments: foo(name: value)
 * - Splat (*args) and double-splat (**kwargs) parameters
 * - Block (&block) parameters (not counted)
 * - Default parameter values (make parameter optional)
 * - Multiple overloads (only reports if NO overload matches)
 *
 * Call-shape extraction lives in [CrystalCallArguments], overload matching in
 * [CrystalOverloadEvaluator], `record` constructors in [CrystalRecordArgumentCheck].
 */
class CrystalArgumentCountInspection : LocalInspectionTool() {
    override fun buildVisitor(
        holder: ProblemsHolder,
        isOnTheFly: Boolean,
    ): PsiElementVisitor =
        object : PsiElementVisitor() {
            override fun visitElement(element: PsiElement) {
                if (!isAnalyzableCrystalFile(element.containingFile)) return
                when (element) {
                    is CrystalMethodCallExpression -> {
                        checkCall(element, holder)
                    }

                    is CrystalBareMethodCallExpression -> {
                        checkCall(element, holder)
                    }

                    is CrystalBareCommandExpression -> {
                        checkCall(element, holder)
                    }

                    is CrystalBareCommandSpaceFirst -> {
                        checkCall(element, holder)
                    }

                    is CrystalCallArgs, is CrystalBareArgumentList -> {
                        val dotCallInfo = CrystalDotCallScan.detectDotCall(element)
                        if (dotCallInfo != null) {
                            checkDotCall(element, dotCallInfo, holder)
                        }
                    }

                    is CrystalDotCallAccess -> {
                        val dotCallInfo = CrystalDotCallScan.detectParenlessDotCall(element)
                        if (dotCallInfo != null) {
                            // A paren-less call carries no argument list.
                            checkDotCallShape(element, dotCallInfo, emptyList(), holder)
                        }
                    }
                }
            }
        }

    private fun checkCall(
        callExpr: PsiElement,
        holder: ProblemsHolder,
    ) {
        val methodName = CrystalCallArguments.extractMethodName(callExpr) ?: return
        if (isSkippedBareCall(callExpr, methodName)) return
        val arguments = CrystalCallArguments.extractArguments(callExpr)
        val methodNameElement = findMethodNameElement(callExpr)
        // A DSL entry inside a macro configuration block (`properties do
        // line_number 1 end`) is expanded by that macro; its name must not be
        // matched against an unrelated same-named method from the stdlib.
        if (methodNameElement == null || CrystalMacroSetters.isMacroBlockEntry(callExpr)) return

        val methods =
            if (methodName == "new") {
                val className = CrystalCallArguments.findClassNameBeforeNew(callExpr)
                if (checkNewConstructorCall(className, arguments, methodNameElement, callExpr, holder)) return
                // Anything else must still be owned by the receiver: a name-only
                // `new` lookup also returns stdlib reopenings such as
                // `def Nil.new(pull : JSON::PullParser)`, whose required `pull`
                // used to be demanded from every unrelated `X.new`.
                className?.let { CrystalNewConstructorCheck.candidatesFor(it, callExpr.project) }.orEmpty()
            } else {
                val candidates = CrystalOverloadEvaluator.findCandidateMethods(methodName, callExpr.project)
                // A receiver-less bare call (`context "..." do`) can only bind to a
                // top-level def or one in its own file — never to an instance method
                // of an unrelated class. Matching every same-named method project-wide
                // let an unrelated `def context : Context` (0 params) turn a valid DSL
                // call into "expected at most 0, got 1".
                if (hasNoReceiver(callExpr)) {
                    candidates.filter { retainsForBareCall(it, callExpr) }
                } else {
                    candidates
                }
            }
        if (methods.isEmpty()) return

        checkArgumentCount(methods, arguments, methodNameElement, holder)
    }

    /**
     * Paren-less dot call (`Foo::Bar.new`, `x.empty?`): no args holder exists,
     * so the call carries zero arguments. Without this the receiver was never
     * checked at all — a missing-required-argument call went unreported.
     */
    private fun checkDotCall(
        argsElement: PsiElement,
        info: DotCallInfo,
        holder: ProblemsHolder,
    ) {
        checkDotCallShape(argsElement, info, CrystalCallArguments.extractArgumentsFromArgsElement(argsElement), holder)
    }

    private fun checkDotCallShape(
        contextElement: PsiElement,
        info: DotCallInfo,
        arguments: List<ArgumentInfo>,
        holder: ProblemsHolder,
    ) {
        // Spec matchers accept anything — never arity/type-check them.
        if (io.github.unurgunite.crystal.type.CrystalLocalScope
                .isSpecMatcherCall(info.methodName)
        ) {
            return
        }
        // Skip DOT-calls on local variables/parameters — we can't reliably determine
        // the receiver's type, so we only check calls on Constants (class methods).
        val firstChar = info.receiverName.firstOrNull() ?: return
        if (!firstChar.isUpperCase()) return

        var methods = CrystalOverloadEvaluator.findCandidateMethods(info.methodName, contextElement.project)

        // Filter to methods defined inside a class/module matching the receiver name.
        // This prevents false positives like ::Bytes.new(...) matching unrelated new overloads.
        // Only filter when methods actually have an enclosing type; top-level defs stay.
        val receiverQualified =
            if (info.methodName == "new") null else CrystalMethodOwner.resolveQualifiedReceiver(info.receiverName, contextElement)
        methods =
            methods.filter { method ->
                val enclosing = CrystalMethodLookup.getEnclosingClassName(method)
                // `new` has no top-level form in Crystal: an ownerless candidate is
                // always a `def Type.new` reopening resolving to the wrong receiver.
                if (info.methodName ==
                    "new"
                ) {
                    enclosing == info.receiverName
                } else {
                    ownsDotCall(enclosing, info.receiverName, method, contextElement, receiverQualified)
                }
            }

        if (info.methodName == "new") {
            if (checkNewConstructorCall(info.receiverName, arguments, info.methodNameElement, contextElement, holder)) return
        }

        if (methods.isEmpty()) return

        checkArgumentCount(methods, arguments, info.methodNameElement, holder)
    }

    /**
     * Record/`initialize`/`param` constructor check. Returns true when handled
     * (record params, `initialize` or macro `param` declarations found),
     * false to fall through to regular methods.
     *
     * Priority: record > literal initialize > macro `param` (file-level
     * helpers keep this class under detekt's TooManyFunctions budget).
     */
    private fun checkNewConstructorCall(
        className: String?,
        arguments: List<ArgumentInfo>,
        methodNameElement: PsiElement,
        contextElement: PsiElement,
        holder: ProblemsHolder,
    ): Boolean {
        if (className == null) return false
        if (CrystalNewConstructorCheck.checkRecord(className, arguments, methodNameElement, contextElement, holder)) return true
        val checkCount: (List<CrystalMethodDefinition>) -> Unit = { methods ->
            checkArgumentCount(methods, arguments, methodNameElement, holder)
        }
        if (CrystalNewConstructorCheck.checkInitialize(className, contextElement, checkCount)) return true
        return CrystalNewConstructorCheck.checkParam(className, arguments, methodNameElement, contextElement, holder)
    }

    private fun checkArgumentCount(
        methods: List<CrystalMethodDefinition>,
        arguments: List<ArgumentInfo>,
        methodNameElement: PsiElement,
        holder: ProblemsHolder,
    ) {
        // If any argument has an unresolvable splat/double-splat, skip the check entirely
        if (CrystalOverloadEvaluator.hasUnresolvedSplat(arguments)) return
        // `severity :warning` / `queue_name :q`: macro-defined DSL setters share
        // their name with a generated zero-param getter, so arity is unknowable.
        val name = methodNameElement.text
        if (name != "new" && CrystalMacroSetters.hasMacro(name, methodNameElement.project)) return

        // Expand resolved splats into effective argument counts
        val effectivePositionalCount = CrystalOverloadEvaluator.effectivePositionalCount(arguments)

        // Collect named arg names (including resolved double-splat keys)
        val namedArgNames = CrystalOverloadEvaluator.collectNamedArgNames(arguments)

        val effectiveArgCount = effectivePositionalCount + namedArgNames.size

        // Check each overload
        val bestMatch =
            CrystalOverloadEvaluator.findBestOverloadMatch(methods, effectiveArgCount, effectivePositionalCount, namedArgNames)
        if (bestMatch == null) return // At least one overload accepts this call

        // No overload matched — report problem
        reportOverloadMismatch(bestMatch, arguments, effectiveArgCount, methodNameElement, holder)
    }

    /**
     * Reports the best-match overload failure: missing params, excess args or
     * unknown named args.
     */
    private fun reportOverloadMismatch(
        match: OverloadMatch,
        arguments: List<ArgumentInfo>,
        effectiveArgCount: Int,
        methodNameElement: PsiElement,
        holder: ProblemsHolder,
    ) {
        when {
            match.missingParams.isNotEmpty() -> {
                reportMissingParams(match, methodNameElement, holder)
            }

            match.excessStartIndex >= 0 -> {
                reportExcessArgs(match, arguments, effectiveArgCount, methodNameElement, holder)
            }

            match.unknownNamedArgs.isNotEmpty() -> {
                reportUnknownNamedArgs(match, arguments, methodNameElement, holder)
            }
        }
    }

    private fun reportMissingParams(
        match: OverloadMatch,
        methodNameElement: PsiElement,
        holder: ProblemsHolder,
    ) {
        val missing = match.missingParams.joinToString(", ") { "'$it'" }
        holder.registerProblem(
            methodNameElement,
            "Missing required argument(s): $missing",
            ProblemHighlightType.GENERIC_ERROR,
        )
    }

    private fun reportExcessArgs(
        match: OverloadMatch,
        arguments: List<ArgumentInfo>,
        effectiveArgCount: Int,
        methodNameElement: PsiElement,
        holder: ProblemsHolder,
    ) {
        if (arguments.any { it.isSplat || it.isDoubleSplat }) {
            holder.registerProblem(
                methodNameElement,
                "Too many arguments: expected at most ${match.maxArgs}, got $effectiveArgCount",
                ProblemHighlightType.GENERIC_ERROR,
            )
            return
        }
        // Block bodies are zero-count markers, never excess highlights: skip them
        // when mapping the excess window back onto argument elements.
        val valueArgs = arguments.filter { !it.isBlock }
        for (i in match.excessStartIndex until valueArgs.size) {
            val argExpr = valueArgs[i].element
            val target = CrystalCallArguments.highlightTarget(argExpr)
            holder.registerProblem(
                target,
                "Too many arguments: expected at most ${match.maxArgs}, got $effectiveArgCount",
                ProblemHighlightType.GENERIC_ERROR,
            )
        }
    }

    private fun reportUnknownNamedArgs(
        match: OverloadMatch,
        arguments: List<ArgumentInfo>,
        methodNameElement: PsiElement,
        holder: ProblemsHolder,
    ) {
        val unknownNames = match.unknownNamedArgs.joinToString(", ") { "'$it'" }
        var highlighted = false
        for (arg in arguments) {
            if (arg.name != null && arg.name in match.unknownNamedArgs) {
                holder.registerProblem(
                    arg.element,
                    "Unknown named argument '${arg.name}'",
                    ProblemHighlightType.GENERIC_ERROR,
                )
                highlighted = true
            }
        }
        if (!highlighted) {
            // Unknown keys came from resolved double-splat — report on method name
            holder.registerProblem(
                methodNameElement,
                "Unknown named argument(s): $unknownNames",
                ProblemHighlightType.GENERIC_ERROR,
            )
        }
    }

    private fun findMethodNameElement(callExpr: PsiElement): PsiElement? {
        var child = callExpr.firstChild
        var lastNameElement: PsiElement? = null
        var foundDot = false
        while (child != null) {
            val type = child.node?.elementType
            if (type == CrystalTypes.DOT) {
                foundDot = true
            } else if (foundDot && (type == CrystalTypes.IDENTIFIER || type == CrystalTypes.CONSTANT)) {
                return child
            } else if (!foundDot && (type == CrystalTypes.IDENTIFIER || type == CrystalTypes.CONSTANT)) {
                lastNameElement = child
            }
            child = child.nextSibling
        }
        return lastNameElement
    }
}

/**
 * Constructor dispatch for `.new`: record > literal `initialize` > macro
 * `param`. File-level to keep the inspection class under detekt's
 * TooManyFunctions budget.
 */
private object CrystalNewConstructorCheck {
    /** `new` candidates owned by [className] (see [CrystalMethodLookup.getEnclosingClassName]). */
    fun candidatesFor(
        className: String,
        project: com.intellij.openapi.project.Project,
    ): List<CrystalMethodDefinition> =
        CrystalOverloadEvaluator
            .findCandidateMethods("new", project)
            .filter { CrystalMethodLookup.getEnclosingClassName(it) == className }

    /** Record-definition fast path (highest priority). */
    fun checkRecord(
        className: String,
        arguments: List<CrystalCallArguments.ArgumentInfo>,
        methodNameElement: PsiElement,
        contextElement: PsiElement,
        holder: ProblemsHolder,
    ): Boolean {
        // Check record definition first — if `record Config, ...` exists in the
        // current file, its parameters take priority over any `class Config`
        // defined elsewhere (which might have a different `initialize`).
        val recordParams = CrystalRecordArgumentCheck.findRecordParameters(className, contextElement) ?: return false
        CrystalRecordArgumentCheck.checkRecordArguments(recordParams, arguments, methodNameElement, holder)
        return true
    }

    /**
     * Literal `def initialize` path — unless it is an empty fallback
     * (`def initialize; end`) inherited from a macro base (Mosquito's
     * `QueuedJob` ships one for the zero-params case) while the class
     * itself declares macro `param`s. The macro-generated constructor
     * (`initialize(@attempt_id, ...)`) is invisible in source, so arity
     * against the empty fallback reports every named arg as unknown —
     * yield to the `param` path instead (overload semantics: the empty
     * fallback stays valid for zero-arg calls, `param` covers the rest).
     */
    fun checkInitialize(
        className: String,
        contextElement: PsiElement,
        checkArgumentCount: (List<CrystalMethodDefinition>) -> Unit,
    ): Boolean {
        val initMethods =
            CrystalMethodLookup.getInitializeMethods(
                className,
                contextElement.project,
                contextElement.containingFile,
                contextElement,
            )
        if (initMethods.isEmpty()) return false
        if (initMethods.size == 1 && isEmptyFallback(initMethods.first()) && hasParamDeclarations(className, contextElement)) {
            return false
        }
        checkArgumentCount(initMethods)
        return true
    }

    /** True when [method] takes no parameters at all (empty fallback shape). */
    private fun isEmptyFallback(method: CrystalMethodDefinition): Boolean = method.parameterList?.parameterList.isNullOrEmpty()

    /** True when [className] declares macro `param`s (project-wide lookup). */
    private fun hasParamDeclarations(
        className: String,
        contextElement: PsiElement,
    ): Boolean {
        val file = contextElement.containingFile ?: return false
        return io.github.unurgunite.crystal.type.CrystalParamLookup
            .paramsForProject(className, contextElement.project, file)
            .isNotEmpty()
    }

    /**
     * Macro `param` declarations (Mosquito-style `param name : Type`) generate
     * the constructor at compile time. Lowest priority: literal initialize
     * and record win when present.
     */
    fun checkParam(
        className: String,
        arguments: List<CrystalCallArguments.ArgumentInfo>,
        methodNameElement: PsiElement,
        contextElement: PsiElement,
        holder: ProblemsHolder,
    ): Boolean {
        val file = contextElement.containingFile ?: return false
        val paramSets =
            io.github.unurgunite.crystal.type.CrystalParamLookup
                .paramSetsForProject(className, contextElement.project, file)
        if (paramSets.isEmpty()) return false
        // The macro-generated zero-arg `def initialize; end` only exists for a
        // param-macro job: it inherits the macro base (`class Job < QueuedJob`)
        // or is reopened (one reopening may declare its params, another none).
        // A lone `class X; param y; end` still requires its params.
        val zeroArgValid =
            paramSets.size > 1 ||
                CrystalTypeHierarchy
                    .findTypeByName(className, contextElement.project, file)
                    ?.element
                    ?.let { CrystalTypeHierarchy.collectSuperclassName(it) != null } == true
        // One reopening may accept the call while another does not: report only
        // when no reopening's generated constructor accepts it.
        if (paramSets.any { acceptsParamSet(it, arguments, zeroArgValid) }) return true
        checkParamArity(paramSets.first(), arguments, methodNameElement, holder)
        return true
    }

    /** True when [params] describes a constructor callable with [arguments]. */
    private fun acceptsParamSet(
        params: List<io.github.unurgunite.crystal.type.CrystalParamLookup.ParamEntry>,
        arguments: List<CrystalCallArguments.ArgumentInfo>,
        zeroArgValid: Boolean,
    ): Boolean {
        val positional = CrystalOverloadEvaluator.effectivePositionalCount(arguments)
        val named = CrystalOverloadEvaluator.collectNamedArgNames(arguments)
        // A param job also generates `def initialize; end`; `Job.new.perform`
        // raising at runtime is the documented shape.
        if (positional == 0 && named.isEmpty()) return zeroArgValid
        val known = params.map { it.name }.toSet()
        if (named.any { it !in known }) return false
        // The generated constructor has no splat: more positionals than params is
        // excess. (Only provided names count — not every declared param name.)
        if (positional + named.size > params.size) return false
        val requiredNames = params.filter { !it.hasDefault }.map { it.name }.toSet()
        val satisfied = minOf(positional, requiredNames.size) + requiredNames.intersect(named).size
        return satisfied >= requiredNames.size
    }

    /**
     * Arity check against macro `param` declarations: same overload shape as
     * record params (no splat), unknown named args reported per argument.
     */
    private fun checkParamArity(
        paramEntries: List<io.github.unurgunite.crystal.type.CrystalParamLookup.ParamEntry>,
        arguments: List<CrystalCallArguments.ArgumentInfo>,
        methodNameElement: PsiElement,
        holder: ProblemsHolder,
    ) {
        val params =
            paramEntries.map {
                CrystalOverloadEvaluator.ParamInfo(it.name, it.hasDefault)
            }
        CrystalRecordArgumentCheck.checkRecordArguments(params, arguments, methodNameElement, holder)
    }
}

/**
 * True when a bare call must not be arity-checked: the name resolves to a
 * variable/parameter (shadows any method — binary-op ambiguity like
 * `count + 87` parsed as a call), it is a spec matcher (accepts anything), or
 * a definition macro (`define`, `delegate` — declare methods, not calls).
 */
internal fun isSkippedBareCall(
    callExpr: PsiElement,
    methodName: String,
): Boolean {
    // The parameter shadows any same-named method, and a binary-op parse like
    // `count + 87` must not be reported as a call.
    val resolvedRef = callExpr.reference?.resolve()
    if (resolvedRef != null && resolvedRef !is CrystalMethodDefinition) return true
    val scope = io.github.unurgunite.crystal.type.CrystalLocalScope
    if (scope.isSpecMatcherCall(methodName)) return true
    return scope.isDefinitionMacroCall(methodName)
}

/**
 * A non-`new` candidate is an acceptable match when its owner matches the
 * receiver, or when it has no owner but lives in the file being analyzed.
 *
 * Ownerless candidates come from module-level definitions in shards and the
 * stdlib (`def eq(value)` in `Spec::Expectations`, top-level `def raise`),
 * which are reachable from everywhere and so used to be matched against every
 * call of the same name — 60-80 reported problems per name.
 */
private fun ownsDotCall(
    enclosing: String?,
    receiverName: String,
    method: CrystalMethodDefinition,
    callSite: PsiElement,
    receiverQualified: String?,
): Boolean {
    // The owner comes from the stub parent chain as a SHORT name while the
    // receiver may be fully qualified (`Gate::Spec::Methods`), so compare the
    // last segment too — otherwise a qualified receiver drops its own matches.
    val shortReceiver = receiverName.substringAfterLast("::")
    if (enclosing == receiverName || enclosing == shortReceiver) {
        // A namespaced receiver must not match a same-short-named owner from
        // another namespace (`Demo::Config` vs `Other::Config`).
        return CrystalMethodOwner.ownerMatchesReceiver(method, receiverName, receiverQualified)
    }
    // A top-level (`enclosing == null`) def only answers unqualified calls in its own file.
    return enclosing == null &&
        !receiverName.contains("::") &&
        method.containingFile?.virtualFile == callSite.containingFile?.virtualFile
}

/** True when no DOT token precedes the method's argument list (a bare call). */
private fun hasNoReceiver(callExpr: PsiElement): Boolean {
    var child = callExpr.firstChild
    while (child != null) {
        when {
            child.node?.elementType == CrystalTypes.DOT -> return false
            child is CrystalCallArgs || child is CrystalBareArgumentList -> return true
            child.node?.elementType == CrystalTypes.LPAREN -> return true
        }
        child = child.nextSibling
    }
    return true
}

/** A bare call keeps top-level defs (ownerless) and defs declared in its own file. */
private fun retainsForBareCall(
    method: CrystalMethodDefinition,
    callExpr: PsiElement,
): Boolean =
    CrystalMethodLookup.getEnclosingClassName(method) == null ||
        method.containingFile?.virtualFile == callExpr.containingFile?.virtualFile
