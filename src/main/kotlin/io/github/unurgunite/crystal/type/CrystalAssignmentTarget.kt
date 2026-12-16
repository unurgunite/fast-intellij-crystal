package io.github.unurgunite.crystal.type

import com.intellij.psi.PsiElement
import com.intellij.psi.TokenType
import com.intellij.psi.tree.IElementType
import io.github.unurgunite.crystal.psi.CrystalAssignment
import io.github.unurgunite.crystal.psi.CrystalTypes

/**
 * Assignment LHS/RHS accessors for type inference: the call/index-aware
 * `assignment` shape exposes targets and values as lists (a chain like
 * `node.anchor` contributes several expressions).
 */
internal object CrystalAssignmentTarget {
    /**
     * LHS text of an assignment: plain `variable` (IDENTIFIER leaf) or the first
     * identifier of a call/index chain (`node.anchor` → `node`). The chain's own
     * type comes from the receiver, not the assignment, so only the base name
     * matters here.
     */
    fun targetText(assignment: CrystalAssignment): String? {
        val identNode =
            assignment.node.findChildByType(CrystalTypes.IDENTIFIER)
                ?: assignment.firstChild?.node?.findChildByType(CrystalTypes.IDENTIFIER)
        if (identNode != null) return identNode.text
        val ivar = assignment.instanceVarAccessList.firstOrNull() ?: assignment.classVarAccessList.firstOrNull()
        return ivar?.text
    }

    /**
     * RHS of an assignment: the last `expression` child (targets contribute
     * expressions too — `a[i]` — so FIRST is wrong for index targets).
     */
    fun rhs(assignment: CrystalAssignment): PsiElement? = assignment.expressionList.lastOrNull()

    /**
     * True when the assignment binds the local/ivar itself (`x = v`,
     * `@x = v`), not a member or index of it (`x.y = v`, `x[i] = v`). The
     * right-hand value of a member write says nothing about the receiver's
     * type, so it must not become a candidate for the variable.
     */
    fun isPlainTarget(assignment: CrystalAssignment): Boolean {
        val first = assignment.firstChild ?: return false
        var next = first.nextSibling
        while (next != null && next.node.elementType == TokenType.WHITE_SPACE) next = next.nextSibling
        return next?.node?.elementType in PLAIN_ASSIGN_OPERATORS
    }

    /** Assignment operators that bind the target itself, not a member of it. */
    private val PLAIN_ASSIGN_OPERATORS: Set<IElementType> =
        setOf(
            CrystalTypes.ASSIGN,
            CrystalTypes.PLUS_ASSIGN,
            CrystalTypes.MINUS_ASSIGN,
            CrystalTypes.STAR_ASSIGN,
            CrystalTypes.SLASH_ASSIGN,
            CrystalTypes.OR_OR_ASSIGN,
            CrystalTypes.AND_AND_ASSIGN,
            CrystalTypes.CARET_ASSIGN,
            CrystalTypes.PERCENT_ASSIGN,
            CrystalTypes.AMPERSAND_ASSIGN,
            CrystalTypes.PIPE_ASSIGN,
            CrystalTypes.DOUBLE_STAR_ASSIGN,
            CrystalTypes.DOUBLE_SLASH_ASSIGN,
            CrystalTypes.LSHIFT_ASSIGN,
            CrystalTypes.RSHIFT_ASSIGN,
            CrystalTypes.WRAP_PLUS_ASSIGN,
            CrystalTypes.WRAP_MINUS_ASSIGN,
            CrystalTypes.WRAP_STAR_ASSIGN,
            CrystalTypes.WRAP_DOUBLE_STAR_ASSIGN,
        )
}
