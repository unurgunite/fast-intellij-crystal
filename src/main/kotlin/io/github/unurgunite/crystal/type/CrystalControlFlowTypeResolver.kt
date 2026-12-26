package io.github.unurgunite.crystal.type

import com.intellij.lang.ASTNode
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiWhiteSpace
import io.github.unurgunite.crystal.psi.CrystalCaseStatement
import io.github.unurgunite.crystal.psi.CrystalIfStatement
import io.github.unurgunite.crystal.psi.CrystalStatement
import io.github.unurgunite.crystal.psi.CrystalTypes
import io.github.unurgunite.crystal.type.CrystalExpressionTypeResolver.ResolvedType
import io.github.unurgunite.crystal.type.CrystalExpressionTypeResolver.resolveType

/**
 * Types of control-flow expressions: ternaries, binary operators,
 * `if`/`else` chains and `case`/`when` branches (unions across branches).
 */
object CrystalControlFlowTypeResolver {
    // A binary operator needs at least 3 children: left operand, operator, right operand.
    private const val MIN_BINARY_OPERATOR_CHILDREN = 3

    /** Every operator [resolveOperatorType] understands (see [holdsCompoundShape]). */
    private val BINARY_OPERATORS = OPERATOR_PRECEDENCE.keys

    /** Ternary first (QUESTION always means ternary), then operators, then first child. */
    fun resolveCompoundExpression(expr: PsiElement): ResolvedType? {
        resolveCompoundShape(expr)?.let { return it }
        val astChildren = expr.node.getChildren(null)
        // A ternary is never typed by descending into its condition: unknown
        // branches stay unknown (`flag(p) ? LIMIT : TABLE[0]` is not Bool).
        if (findTernaryBranches(astChildren) != null) return null
        // An unresolved operator stays unknown too: descending to the first
        // operand typed `raw(key).try(&.to_f?) || decl.default.call` as the
        // left call's `String?`.
        if (astChildren.any { it.elementType in BINARY_OPERATORS }) return null
        return expr.firstChild?.let { resolveType(it) }
    }

    /**
     * The compound part of [resolveCompoundExpression]: index access, ternary
     * and binary operators — everything that decides the type WITHOUT
     * descending into the first child. Callers that would otherwise steal an
     * operand's type (a dot-call fragment nested in a branch) ask this first.
     */
    fun resolveCompoundShape(expr: PsiElement): ResolvedType? {
        val astChildren = expr.node.getChildren(null)

        // Index access `d["phone"]` / `d["phone"]?`: yields the collection's
        // value type (plus Nil for `[]?`), never the receiver itself.
        // Checked before operator/first-child descent, which would take the
        // bare receiver (`d` → Hash) and lose the access.
        resolveIndexAccessOf(astChildren)?.let { return it }

        // Ternary expression: or_expression QUESTION expression COLON expression
        // Check FIRST — QUESTION always indicates ternary, takes priority over operators.
        // A ternary is never typed as its condition: when neither branch
        // resolves the answer is unknown, not `Bool` (a `flag(p) ? A : TABLE[i]`
        // with an unresolved collection index used to type Bool and mismatch
        // the String parameter it was passed to).
        if (findTernaryBranches(astChildren) != null) return resolveTernary(astChildren)

        // Operator detection — binary operators like ==, +, etc.
        return resolveOperatorType(astChildren)
    }

    /**
     * True when [expr] is a ternary or carries a binary operator, so its type
     * is decided by [resolveCompoundShape] — never by a dot-call nested in one
     * of its operands (`a == x.b ? y.c : z` is not `Char`).
     */
    fun holdsCompoundShape(expr: PsiElement): Boolean {
        val astChildren = expr.node.getChildren(null)
        if (findTernaryBranches(astChildren) != null) return true
        if (astChildren.any { it.elementType in BINARY_OPERATORS }) return true
        // The operator tower nests one precedence level per node
        // (`expression` -> `or_expression` -> ... -> `comparison`), so a
        // single-child shell still holds the operator further down.
        val significant = astChildren.filter { it.psi !is PsiWhiteSpace }
        return significant.size == 1 && holdsCompoundShape(significant[0].psi)
    }

    fun resolveIfExpression(expr: CrystalIfStatement): ResolvedType? {
        val branches = mutableListOf<ResolvedType>()

        val thenStatements = expr.statementList?.statementList
        if (!thenStatements.isNullOrEmpty()) {
            val lastThen = thenStatements.lastOrNull()
            if (lastThen != null) {
                val thenType = resolveType(lastThen)
                if (thenType != null) branches.add(thenType)
            }
        }

        val elseClause = expr.elseClause
        if (elseClause != null) {
            resolveLastStatement(elseClause.statementList.statementList)?.let { branches.add(it) }
        } else {
            branches.add(ResolvedType("Nil"))
        }

        return mergeBranches(branches)
    }

    fun resolveCaseExpression(expr: CrystalCaseStatement): ResolvedType? {
        val branches = mutableListOf<ResolvedType>()

        for (whenClause in expr.whenClauseList) {
            resolveLastStatement(whenClause.statementList.statementList)?.let { branches.add(it) }
        }

        val elseClause = expr.elseClause
        if (elseClause != null) {
            resolveLastStatement(elseClause.statementList.statementList)?.let { branches.add(it) }
        }

        return mergeBranches(branches)
    }

    /** Type of the last statement in a branch, if resolvable. */
    private fun resolveLastStatement(statements: List<CrystalStatement>): ResolvedType? {
        val last = statements.lastOrNull() ?: return null
        return resolveType(last)
    }

    /** Union across branch types: empty → unknown, one → itself, many → `A | B`. */
    private fun mergeBranches(branches: List<ResolvedType>): ResolvedType? {
        if (branches.isEmpty()) return null
        if (branches.size == 1) return branches.first()
        val typeList = branches.joinToString(" | ") { it.typeName }
        return ResolvedType(typeList)
    }

    internal fun resolveOperatorType(astChildren: Array<ASTNode>): ResolvedType? {
        val nonWhitespace = astChildren.filter { it.psi !is PsiWhiteSpace }
        if (nonWhitespace.size < MIN_BINARY_OPERATOR_CHILDREN) return null

        val opIndex = findBinaryOperatorIndex(nonWhitespace) ?: return null
        val opType = nonWhitespace[opIndex].elementType
        val left = resolveOperandOf(nonWhitespace.subList(0, opIndex))
        val right = resolveOperandOf(nonWhitespace.subList(opIndex + 1, nonWhitespace.size))

        return when (opType) {
            CrystalTypes.EQ, CrystalTypes.NEQ,
            CrystalTypes.LT, CrystalTypes.LTE,
            CrystalTypes.GT, CrystalTypes.GTE,
            CrystalTypes.SPACESHIP, CrystalTypes.CASE_EQ,
            CrystalTypes.MATCH_OP,
            -> {
                ResolvedType("Bool")
            }

            CrystalTypes.AND_AND, CrystalTypes.OR_OR -> {
                // `&&`/`||` yield an operand, never Bool (`mode? || "test"`
                // is String, not Bool): union both sides. Over-wide, never
                // narrow — a union suppresses false mismatches, a wrong
                // Bool creates them.
                resolveLogicalType(left, right)
            }

            CrystalTypes.PLUS, CrystalTypes.MINUS,
            CrystalTypes.STAR, CrystalTypes.SLASH,
            CrystalTypes.DOUBLE_SLASH, CrystalTypes.PERCENT,
            CrystalTypes.DOUBLE_STAR,
            -> {
                resolveArithmeticType(left, right)
            }

            // `1..2` / `1...2` are Range literals, not arithmetic on the start
            // value: descending to the first operand would type them Int32.
            CrystalTypes.DOTDOT, CrystalTypes.DOTDOTDOT -> {
                resolveRangeType(left, right)
            }

            else -> {
                null
            }
        }
    }

    /** Arithmetic keeps the operand type only when both sides agree. */
    private fun resolveArithmeticType(
        left: ResolvedType?,
        right: ResolvedType?,
    ): ResolvedType? {
        if (left != null && left.typeName == right?.typeName) return left
        return null
    }

    /** `&&`/`||` operand union (file-level companion: detekt budget). */
    private fun resolveLogicalType(
        left: ResolvedType?,
        right: ResolvedType?,
    ): ResolvedType? {
        val leftType = left?.typeName
        val rightType = right?.typeName
        if (leftType == null && rightType == null) return null
        val parts = listOfNotNull(leftType, rightType).distinct()
        return ResolvedType(parts.joinToString(" | "))
    }
}

/**
 * Binary operator precedence from the expression tower. The private grammar
 * rules flatten operands and operator tokens into one child list, so the
 * operator is not always at index 1 and operands can be multi-node postfix
 * chains (`raw(key).try(...) || decl.default.call`).
 */
private val OPERATOR_PRECEDENCE =
    mapOf(
        CrystalTypes.OR_OR to 1,
        CrystalTypes.AND_AND to 2,
        CrystalTypes.EQ to 3,
        CrystalTypes.NEQ to 3,
        CrystalTypes.LT to 3,
        CrystalTypes.LTE to 3,
        CrystalTypes.GT to 3,
        CrystalTypes.GTE to 3,
        CrystalTypes.SPACESHIP to 3,
        CrystalTypes.CASE_EQ to 3,
        CrystalTypes.MATCH_OP to 3,
        CrystalTypes.DOTDOT to 4,
        CrystalTypes.DOTDOTDOT to 4,
        CrystalTypes.PIPE to 5,
        CrystalTypes.CARET to 6,
        CrystalTypes.AMPERSAND to 7,
        CrystalTypes.PLUS to 9,
        CrystalTypes.MINUS to 9,
        CrystalTypes.STAR to 10,
        CrystalTypes.SLASH to 10,
        CrystalTypes.DOUBLE_SLASH to 10,
        CrystalTypes.PERCENT to 10,
        CrystalTypes.DOUBLE_STAR to 11,
    )

/** Lowest-precedence binary operator with operands on both sides; unary tokens are skipped. */
private fun findBinaryOperatorIndex(nodes: List<ASTNode>): Int? {
    var bestIndex = -1
    var bestPrecedence = Int.MAX_VALUE
    for (i in 1 until nodes.size - 1) {
        val precedence = OPERATOR_PRECEDENCE[nodes[i].elementType]
        val unary = nodes[i - 1].elementType in OPERATOR_PRECEDENCE
        if (precedence != null && !unary && precedence < bestPrecedence) {
            bestPrecedence = precedence
            bestIndex = i
        }
    }
    return bestIndex.takeIf { it > 0 }
}

/** One operand of a flat operator expression: a single node, index access or postfix chain. */
private fun resolveOperandOf(nodes: List<ASTNode>): ResolvedType? {
    if (nodes.isEmpty()) return null
    if (nodes.size == 1) return resolveType(nodes[0].psi)
    val composite =
        resolveIndexAccessOf(nodes.toTypedArray())
            ?: CrystalControlFlowTypeResolver.resolveOperatorType(nodes.toTypedArray())
            ?: nodes.lastOrNull { it.elementType == CrystalTypes.DOT_CALL_ACCESS }?.psi?.let { resolveType(it) }
    if (composite != null) return composite
    // A call chain (`recv.method(block)`) whose return type is unknown: the
    // receiver's type is not the call's type (`raw.try(&.to_s)` is not Int32?).
    // Guessing it produced wrong "(got ...)" types (`x || raise` inherited
    // the receiver type from the left operand).
    if (nodes.any { it.elementType == CrystalTypes.DOT || it.elementType == CrystalTypes.DOT_CALL_ACCESS }) return null
    return resolveType(nodes.last().psi) ?: resolveType(nodes.first().psi)
}

/**
 * `Range(B, E)` for a `1..2` / `1...2` literal; the end type is nilable because
 * `1..` is legal. File-level: the resolver object is at detekt's function budget.
 */
private fun resolveRangeType(
    left: ResolvedType?,
    right: ResolvedType?,
): ResolvedType? {
    val begin = left?.typeName ?: return null
    val end = right?.typeName ?: return null
    return ResolvedType("Range($begin, $end?)")
}

/**
 * Index-access element type (`d["phone"]?` → `String | Nil`).
 * File-level: the resolver object is at detekt's function budget.
 * Single return: every miss funnels to one null through takeIf chains.
 */
private fun resolveIndexAccessOf(astChildren: Array<ASTNode>): ResolvedType? {
    val bracketIdx = astChildren.indexOfFirst { it.elementType == CrystalTypes.LBRACKET }.takeIf { it > 0 } ?: return null
    if (astChildren.none { it.elementType == CrystalTypes.RBRACKET }) return null
    val receiverType = astChildren.getOrNull(bracketIdx - 1)?.psi?.let { resolveType(it)?.typeName }
    val valueType = receiverType?.let { indexValueTypeOf(it) }
    if (valueType == null) return null
    val hasQuestion = astChildren.any { it.elementType == CrystalTypes.QUESTION }
    return if (hasQuestion) ResolvedType("$valueType | Nil") else ResolvedType(valueType)
}

/** Value type of a generic collection (`Hash(K, V)` → V, `Array(T)` → T), else null. */
private fun indexValueTypeOf(receiverType: String): String? {
    val base = receiverType.substringBefore("(").trim()
    val args = splitGenericArgsOf(receiverType)
    return when {
        base == "Hash" && args.size >= 2 -> args[1]
        base == "Array" && args.size >= 1 -> args[0]
        else -> null
    }
}

/** Generic arguments of `Base(A, B)` respecting nested parens, empty otherwise. */
private fun splitGenericArgsOf(typeName: String): List<String> {
    val openIdx = typeName.indexOf('(')
    val closeIdx = typeName.lastIndexOf(')')
    if (openIdx < 0 || closeIdx <= openIdx) return emptyList()
    val inner = typeName.substring(openIdx + 1, closeIdx)
    val result = mutableListOf<String>()
    var depth = 0
    var start = 0
    for (i in inner.indices) {
        when (inner[i]) {
            '(' -> {
                depth++
            }

            ')' -> {
                depth--
            }

            ',' -> {
                if (depth == 0) {
                    result.add(inner.substring(start, i).trim())
                    start = i + 1
                }
            }
        }
    }
    result.add(inner.substring(start).trim())
    return result
}

private fun resolveTernary(astChildren: Array<ASTNode>): ResolvedType? {
    val (trueExpr, falseExpr) = findTernaryBranches(astChildren) ?: return null
    val trueType = trueExpr?.let { resolveType(it) }
    val falseType = falseExpr?.let { resolveType(it) }
    return mergeBranchPair(trueType, falseType)
}

/** The true/false branch elements around `?` and `:`, or null when not a ternary. */
private fun findTernaryBranches(astChildren: Array<ASTNode>): Pair<PsiElement?, PsiElement?>? {
    val questionIdx = astChildren.indexOfFirst { it.elementType == CrystalTypes.QUESTION }
    if (questionIdx < 0) return null
    val colonIdx = astChildren.indexOfFirst { it.elementType == CrystalTypes.COLON }
    if (colonIdx <= questionIdx) return null
    val trueExpr = astChildren.drop(questionIdx + 1).firstOrNull { it.psi !is PsiWhiteSpace }?.psi
    val falseExpr = astChildren.drop(colonIdx + 1).firstOrNull { it.psi !is PsiWhiteSpace }?.psi
    return trueExpr to falseExpr
}

/** Union of two branch types (either side may be unresolvable). */
private fun mergeBranchPair(
    first: ResolvedType?,
    second: ResolvedType?,
): ResolvedType? {
    if (first != null && second != null) {
        if (first.typeName == second.typeName) return first
        return ResolvedType("${first.typeName} | ${second.typeName}")
    }
    if (first != null) return first
    return second
}
