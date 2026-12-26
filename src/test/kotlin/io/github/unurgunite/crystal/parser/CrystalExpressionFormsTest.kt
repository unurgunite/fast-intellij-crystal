package io.github.unurgunite.crystal.parser

import com.intellij.psi.PsiErrorElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * Expression shapes the parser used to cut short: a ternary at end of input or
 * with assignment branches, a ternary or postfix modifier inside interpolation,
 * `yield || raise`, control-flow expressions, and escaped macro controls.
 */
class CrystalExpressionFormsTest : BasePlatformTestCase() {
    private fun assertParses(code: String) {
        myFixture.configureByText("test.cr", code)
        val errors = PsiTreeUtil.findChildrenOfType(myFixture.file, PsiErrorElement::class.java).toList()
        assertEmpty(errors.map { it.errorDescription + " at " + it.text }.toString(), errors)
    }

    fun testTernaryAtEndOfInput() {
        assertParses("x = true ? 1 : 2")
        assertParses("x = true ? 1 : nil")
    }

    fun testTernaryWithAssignmentBranches() {
        assertParses("x = arg == \"--x\" ? options.output = value : options.format = value\n")
    }

    fun testTernaryInsideMacroInterpolation() {
        assertParses("x = {{ a ? \"x\" : \"y\" }}\n")
    }

    fun testTernaryAndPostfixInsideStringInterpolation() {
        assertParses("x = \"#{count == 1 ? \"\" : \"s\"}\"\n")
        assertParses("x = \"#{\"a\" unless b}\"\n")
    }

    fun testYieldWithOrRaise() {
        assertParses("def foo\n  yield || raise \"x\"\nend\n")
    }

    fun testControlFlowAsExpression() {
        assertParses("x = while foo\n  bar\nend\n")
        assertParses("x = select\nwhen foo\n  1\nend\n")
    }

    fun testEscapedMacroControlInExpression() {
        assertParses("{% begin %}\n  foo (\\{{bar}})\n{% end %}\n")
    }
}
