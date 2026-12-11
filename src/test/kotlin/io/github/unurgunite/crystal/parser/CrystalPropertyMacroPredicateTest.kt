package io.github.unurgunite.crystal.parser

import com.intellij.psi.PsiErrorElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * The property-generating macros accept a `?` suffix, so a class-level
 * predicate (`class_getter? ready = false`) is a property macro like any
 * other. `class_getter`, `class_setter` and `class_property` were listed
 * without their `?` form, so the name matched the suffix-less alternative and
 * the declaration stopped at the `=` of its default value.
 */
class CrystalPropertyMacroPredicateTest : BasePlatformTestCase() {
    private fun assertParses(code: String) {
        val file = myFixture.configureByText("a.cr", code)
        val errors = PsiTreeUtil.collectElementsOfType(file, PsiErrorElement::class.java)
        assertEmpty(errors.joinToString { it.errorDescription }, errors)
    }

    fun testClassGetterPredicateWithDefault() = assertParses("class A\n  class_getter? ready = false\nend\n")

    fun testClassPropertyPredicateWithDefault() = assertParses("class A\n  class_property? ready = true\nend\n")

    fun testClassSetterPredicateWithDefault() = assertParses("class A\n  class_setter? ready = false\nend\n")

    fun testInstancePredicateStillParses() = assertParses("class A\n  getter? ready = false\n  property? done = true\nend\n")

    fun testSuffixLessClassMacrosStillParse() = assertParses("class A\n  class_getter ready = false\nend\n")

    fun testPredicateWithoutDefault() = assertParses("class A\n  class_getter? ready : Bool\nend\n")
}
