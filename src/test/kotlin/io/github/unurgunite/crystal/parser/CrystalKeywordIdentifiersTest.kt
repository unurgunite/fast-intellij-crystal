package io.github.unurgunite.crystal.parser

import com.intellij.psi.PsiErrorElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * Keywords usable as ordinary identifiers: `record` as a property, parameter and
 * named argument, and `verbatim` as a value in expressions.
 */
class CrystalKeywordIdentifiersTest : BasePlatformTestCase() {
    private fun assertParses(code: String) {
        myFixture.configureByText("test.cr", code)
        val errors = PsiTreeUtil.findChildrenOfType(myFixture.file, PsiErrorElement::class.java).toList()
        assertEmpty(errors.map { it.errorDescription + " at " + it.text }.toString(), errors)
    }

    fun testRecordAsPropertyName() {
        assertParses("class Foo\n  property record : String? = nil\nend\n")
    }

    fun testRecordAsParameterName() {
        assertParses("def foo(record : String)\nend\n")
    }

    fun testRecordAsNamedArgument() {
        assertParses("foo(record: 1)\n")
    }

    fun testVerbatimAsExpressionValue() {
        assertParses("x = (verbatim ? 1 : 0)\n")
        assertParses("x = (a ? 1 : 0) + (verbatim)\n")
    }
}
