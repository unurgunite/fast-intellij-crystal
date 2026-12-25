package io.github.unurgunite.crystal.parser

import com.intellij.psi.PsiErrorElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * Bare-call and named-argument shapes the parser used to reject: string-keyed
 * named arguments, spaced typed labels, assignment-style bare arguments, typed
 * brace literals as bare arguments, and nested bare calls whose first argument
 * carries a postfix call.
 */
class CrystalArgumentFormsTest : BasePlatformTestCase() {
    private fun assertParses(code: String) {
        myFixture.configureByText("test.cr", code)
        val errors = PsiTreeUtil.findChildrenOfType(myFixture.file, PsiErrorElement::class.java).toList()
        assertEmpty(errors.map { it.errorDescription + " at " + it.text }.toString(), errors)
    }

    fun testStringKeyedNamedArguments() {
        assertParses("tester.run(\"-h\": true, \"--raw\": true)\n")
        assertParses("tester.execute \"--bar\": true\n")
    }

    fun testSpacedTypedArgumentsInBareCall() {
        assertParses("get \"/x\", num1 : Int32, num2 : Int32, return_type: Int32 do\nend\n")
        assertParses("configuration ::A::B, name : String? = nil\n")
        assertParses("foo location : ::Time::Location = ::Time::Location::UTC\n")
    }

    fun testAssignmentStyleBareArguments() {
        assertParses("Foo.new output = self.output, other\n")
        assertParses("collection.add \"foo\", foo = ART::Route.new(\"/foo\"), 0\n")
    }

    fun testTypedBraceLiteralAsBareArgument() {
        assertParses("foo ::HTTP::Headers{\"k\" => \"v\"} do\nend\n")
    }

    fun testNestedBareCallWithPostfixFirstArgument() {
        assertParses("self.write_text sprintf(\"%s\", a), context\n")
        assertParses("should be_close Time.utc, 1.second\n")
    }

    fun testNamedBareValueTypedBraceLiteral() {
        assertParses("foo a: Type{\"k\" => \"v\"}\n")
    }
}
