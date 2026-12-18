package io.github.unurgunite.crystal.parser

import com.intellij.psi.PsiErrorElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase
import io.github.unurgunite.crystal.psi.CrystalArgument
import io.github.unurgunite.crystal.psi.CrystalBareArgumentList
import io.github.unurgunite.crystal.psi.CrystalMethodCallExpression

/**
 * A binary operator after a paren-free dot call is a binary operator, not the
 * start of a bare argument list. Without this, `recv.height - other.height`
 * parsed as `recv.height(- other.height)`, so every arithmetic operand that
 * started with a method call became a call argument: argument counts were read
 * from the wrong shape and operators were resolved against the wrong types.
 */
class CrystalDotCallBinaryOperandTest : BasePlatformTestCase() {
    private fun parse(code: String) {
        myFixture.configureByText("test.cr", code)
        val errors = PsiTreeUtil.findChildrenOfType(myFixture.file, PsiErrorElement::class.java).toList()
        assertEmpty(errors.map { it.errorDescription + " at " + it.text }.toString(), errors)
    }

    fun testBinaryMinusAfterDotCallIsNotABareArgument() {
        parse("x = background.height - piece.height + 1\n")
        val bareArgs =
            PsiTreeUtil.findChildrenOfType(myFixture.file, CrystalBareArgumentList::class.java).toList()
        assertEmpty("a binary operand was read as a bare argument: $bareArgs", bareArgs)
    }

    fun testBinaryOperandInCallKeepsBothArguments() {
        parse("f(background.height - piece.height + 1, y)\n")
        val call =
            PsiTreeUtil
                .findChildrenOfType(myFixture.file, CrystalMethodCallExpression::class.java)
                .single()
        val args = PsiTreeUtil.findChildrenOfType(call, CrystalArgument::class.java).toList()
        assertEquals("f must keep its two arguments", 2, args.size)
    }

    fun testGluedUnaryMinusArgumentStillNeedsParentheses() {
        // Whitespace-blind lookahead: `recv.method -x` is subtraction, so the
        // unary-argument form must be parenthesised. Documented tradeoff.
        parse("f(recv.method(-x))\n")
    }
}
