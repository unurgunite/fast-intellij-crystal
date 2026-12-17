package io.github.unurgunite.crystal.parser

import com.intellij.psi.PsiErrorElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.ParsingTestCase
import io.github.unurgunite.crystal.CrystalParserDefinition
import io.github.unurgunite.crystal.psi.CrystalDotCallAccess
import io.github.unurgunite.crystal.psi.CrystalExpression
import io.github.unurgunite.crystal.psi.CrystalTypes

/** A bracket glued to a paren-free dot call is an index, not an array argument. */
class CrystalParenlessCallIndexTest : ParsingTestCase("", "cr", CrystalParserDefinition()) {
    override fun getTestDataPath(): String = "src/test/testData/parser"

    private fun parse(code: String) {
        myFile = createPsiFile("a.cr", code)
        ensureParsed(myFile)
        val errors = PsiTreeUtil.findChildrenOfType(myFile, PsiErrorElement::class.java).toList()
        assertEmpty(errors.map { it.errorDescription + " at " + it.text }.toString(), errors)
    }

    fun testIndexAfterParenlessDotCallStaysIndex() {
        parse("Source.call[\"alerts\"].as_a\n")
        val expression =
            PsiTreeUtil
                .findChildrenOfType(myFile, CrystalExpression::class.java)
                .firstOrNull { it.text == "Source.call[\"alerts\"].as_a" }
        assertNotNull(expression)
        val dotCalls = PsiTreeUtil.findChildrenOfType(expression, CrystalDotCallAccess::class.java)
        assertEquals(listOf(".call", ".as_a"), dotCalls.map { it.text })
        val elementTypes = expression!!.node.getChildren(null).map { it.elementType }
        assertTrue(elementTypes.contains(CrystalTypes.LBRACKET))
        assertTrue(elementTypes.contains(CrystalTypes.RBRACKET))
    }
}
