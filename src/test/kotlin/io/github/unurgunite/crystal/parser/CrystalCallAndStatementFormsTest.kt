package io.github.unurgunite.crystal.parser

import com.intellij.psi.PsiErrorElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * Call and statement shapes the parser rejected: space-paren dot calls on
 * chained receivers (including inside assignments and conditions), a
 * whitespace-separated `::` after an identifier in a multi-assignment, `require`
 * as a statement, property macros in statement position, `union(...)` calls,
 * leading-`::` calls as arguments, and typed constant assignments.
 */
class CrystalCallAndStatementFormsTest : BasePlatformTestCase() {
    private fun assertParses(code: String) {
        myFixture.configureByText("test.cr", code)
        val errors = PsiTreeUtil.findChildrenOfType(myFixture.file, PsiErrorElement::class.java).toList()
        assertEmpty(errors.map { it.errorDescription + " at " + it.text }.toString(), errors)
    }

    fun testSpaceParenDotCallOnChainedReceiver() {
        assertParses("self.validator.validate [1, 2], foo: 1\n")
        assertParses("url.sub (-2..-1), \"%2E%2E\"\n")
        assertParses("builder.icmp (a), p1\n")
    }

    fun testArrayFirstDotCallWithBlock() {
        assertParses("bar.iterate [1, 2] do |v|\n  v\nend\n")
    }

    fun testSpaceParenDotCallInsideAssignmentAndCondition() {
        assertParses("x = builder.icmp (a), p1\n")
        assertParses("while x = builder.icmp (a), p1\nend\n")
    }

    fun testWhitespaceNamespaceIsNotAMultiAssignmentTarget() {
        assertParses("a ::Foo, b\n")
        assertParses("a, b = 1, 2\n")
    }

    fun testRequireInsideBegin() {
        assertParses("begin\n  require \"x\"\nend\n")
    }

    fun testPropertyMacroInStatementPosition() {
        assertParses("describe Foo do\n  getter config = {a: 1}\nend\n")
    }

    fun testUnionCallAndLeadingNamespaceCallArgument() {
        assertParses("union(int_type, string_type)\n")
        assertParses("foo(::Union(Int32 | Nil))\n")
    }

    fun testTypedConstantAssignment() {
        assertParses("ROW_TYPE : Array(Int64) = [1]\n")
    }
}
