package io.github.unurgunite.crystal.parser

import com.intellij.psi.PsiErrorElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.ParsingTestCase
import io.github.unurgunite.crystal.CrystalParserDefinition

/**
 * A brace literal as a named-argument value must keep its postfix tail:
 * `body: {"u" => login}.to_json` used to orphan the `.to_json` because the
 * `named_brace_value` arm stopped at the closing brace.
 */
class CrystalNamedBraceValueTest : ParsingTestCase("", "cr", CrystalParserDefinition()) {
    override fun getTestDataPath(): String = "src/test/testData/parser"

    private fun assertParses(code: String) {
        myFile = createPsiFile("a.cr", code)
        ensureParsed(myFile)
        val errors = PsiTreeUtil.findChildrenOfType(myFile, PsiErrorElement::class.java).toList()
        assertEmpty(errors.map { it.errorDescription + " at " + it.text }.toString(), errors)
    }

    fun testHashNamedValueWithTrailingCall() = assertParses("def post(url, body = nil)\nend\npost(\"x\", body: {\"u\" => login}.to_json)\n")

    fun testTypedHashNamedValue() = assertParses("def post(url, headers = nil)\nend\npost(\"x\", headers: HTTP::Headers{\"a\" => \"b\"})\n")

    fun testTypedHashNamedValueWithTrailingCall() =
        assertParses("def post(url, headers = nil)\nend\npost(\"x\", headers: HTTP::Headers{\"a\" => \"b\"}.dup)\n")

    fun testTypedHashPositionalArgument() = assertParses("def call(headers)\nend\ncall(HTTP::Headers{\"a\" => \"b\"})\n")

    fun testTypedHashPositionalArgumentInMultilineCall() =
        assertParses(
            "def create : Response\n" +
                "  pid = 42\n" +
                "  Response.new(%({\"id\":#{pid},\"ok\":true}), Status::ACCEPTED,\n" +
                "    Headers{\"Content-Type\" => \"application/json\"})\n" +
                "end\n",
        )

    fun testPlainHashNamedValue() = assertParses("def post(url, body = nil)\nend\npost(\"x\", body: {\"u\" => login})\n")
}
