package io.github.unurgunite.crystal.parser

import com.intellij.psi.PsiErrorElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.ParsingTestCase
import io.github.unurgunite.crystal.CrystalParserDefinition

/**
 * A multi-line index argument (`enc(Bytes[\n  0x89,\n])`) used to leave the
 * closing bracket dangling: the index postfix had no newline before `RBRACKET`
 * and `range_argument_list` accepted no trailing comma.
 */
class CrystalMultilineIndexArgTest : ParsingTestCase("", "cr", CrystalParserDefinition()) {
    override fun getTestDataPath(): String = "src/test/testData/parser"

    private fun assertParses(code: String) {
        myFile = createPsiFile("a.cr", code)
        ensureParsed(myFile)
        val errors = PsiTreeUtil.findChildrenOfType(myFile, PsiErrorElement::class.java).toList()
        assertEmpty(errors.map { it.errorDescription + " at " + it.text }.toString(), errors)
    }

    fun testMultilineIndexArgInCall() = assertParses("enc(Bytes[\n  0x89, 0x50,\n])\n")

    fun testMultilineIndexArgNoTrailingComma() = assertParses("enc(Bytes[\n  0x89, 0x50\n])\n")

    fun testSingleLineIndexArg() = assertParses("enc(Bytes[0x89, 0x50])\n")

    fun testMultilineIndexAssignment() = assertParses("X = Bytes[\n  0x89, 0x50,\n]\n")

    fun testMultilineIndexCallReceiver() = assertParses("a[\n  1, 2,\n].size\n")
}
