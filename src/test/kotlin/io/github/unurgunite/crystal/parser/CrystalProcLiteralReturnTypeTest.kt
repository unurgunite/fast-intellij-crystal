package io.github.unurgunite.crystal.parser

import com.intellij.psi.PsiErrorElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * A proc literal may carry an explicit return type between its parameter list
 * (or the `->`) and its body: `-> : Nil { ... }`, `->(x : Int32) : Nil { x }`,
 * `-> : Nil do ... end`. The `proc_literal` rule had no `: Type` alternative, so
 * the `:` after `->`/`)` was left unparsed and the whole literal became an
 * error element.
 */
class CrystalProcLiteralReturnTypeTest : BasePlatformTestCase() {
    private fun assertParses(code: String) {
        val file = myFixture.configureByText("a.cr", code)
        val errors = PsiTreeUtil.collectElementsOfType(file, PsiErrorElement::class.java)
        assertEmpty(errors.joinToString { it.errorDescription }, errors)
    }

    private fun assertDoesNotParse(code: String) {
        val file = myFixture.configureByText("a.cr", code)
        val errors = PsiTreeUtil.collectElementsOfType(file, PsiErrorElement::class.java)
        assertNotEmpty(errors.toList())
    }

    fun testBodylessProcWithReturnType() {
        assertParses("def f\n  wrapper = -> : Nil {\n    x = 1\n  }\nend\n")
    }

    fun testParenthesisedProcWithReturnType() {
        assertParses("def f\n  wrapper = ->(x : Int32) : Nil { x }\nend\n")
    }

    fun testProcDoFormWithReturnType() {
        assertParses("def f\n  cb = -> : Nil do\n    x = 1\n  end\nend\n")
    }

    fun testPlainProcStillParses() {
        assertParses("def f\n  wrapper = -> { 1 }\nend\n")
    }

    fun testReturnTypeWithoutTypeNameStillErrors() {
        assertDoesNotParse("def f\n  wrapper = -> : { 1 }\nend\n")
    }
}
