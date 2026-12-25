package io.github.unurgunite.crystal.parser

import com.intellij.psi.PsiErrorElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * Lexer constructs that previously split into broken tokens: suffixed literals
 * and proc arrows inside string interpolation, escaped delimiters in `%q(...)`
 * literals, and `abstract def` lines inside a macro body (the generic `def`
 * block-opener counter swallowed the macro's closing `end`).
 */
class CrystalLexerConstructsTest : BasePlatformTestCase() {
    private fun assertParses(code: String) {
        myFixture.configureByText("test.cr", code)
        val errors = PsiTreeUtil.findChildrenOfType(myFixture.file, PsiErrorElement::class.java).toList()
        assertEmpty(errors.map { it.errorDescription + " at " + it.text }.toString(), errors)
    }

    fun testProcArrowInsideStringInterpolation() {
        assertParses(
            "expression = \"#{name.split(%q(:)).join(\"[^:]*:\", &->Regex.escape(String))}[^:]*\"\n",
        )
    }

    fun testSuffixedLiteralInsidePercentInterpolation() {
        assertParses("x = %({#{1 + 10_000_000_i64}})\n")
    }

    fun testFloatLiteralInsideStringInterpolation() {
        assertParses("x = \"#{1.5 + 2_i64}\"\n")
    }

    fun testEscapedClosingDelimiterInPercentLiteral() {
        assertParses("x = %q(a\\(b\\)c)\n")
        assertParses("x = %q(\\(abc\\))\n")
    }

    fun testBalancedPercentLiteralStillParses() {
        assertParses("x = %q(a(b)c)\n")
    }

    fun testAbstractDefInMacroBodyDoesNotSwallowMacroEnd() {
        assertParses(
            "macro foo(name)\n" +
                "  abstract def {{name.id}}\n" +
                "end\n\n" +
                "def bar\n" +
                "end\n",
        )
    }
}
