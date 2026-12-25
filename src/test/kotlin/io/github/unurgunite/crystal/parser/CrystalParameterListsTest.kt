package io.github.unurgunite.crystal.parser

import com.intellij.psi.PsiErrorElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * Parameter-list shapes the parser rejected: an annotation on a parameter that
 * starts on the following line, recursively nested block-parameter
 * destructuring, and a multi-parameter proc shorthand type.
 */
class CrystalParameterListsTest : BasePlatformTestCase() {
    private fun assertParses(code: String) {
        myFixture.configureByText("test.cr", code)
        val errors = PsiTreeUtil.findChildrenOfType(myFixture.file, PsiErrorElement::class.java).toList()
        assertEmpty(errors.map { it.errorDescription + " at " + it.text }.toString(), errors)
    }

    fun testParameterAnnotationOnFollowingLine() {
        assertParses("def foo(@[Ann]\n  value : Float64)\nend\n")
    }

    fun testNestedBlockParameterDestructuring() {
        assertParses("foo { |(_, (value, _))| value }\n")
    }

    fun testMultiParameterProcShorthandType() {
        assertParses("def foo(cb : E, EDI -> Nil)\nend\n")
    }
}
