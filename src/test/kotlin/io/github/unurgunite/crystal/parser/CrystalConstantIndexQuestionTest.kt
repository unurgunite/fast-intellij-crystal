package io.github.unurgunite.crystal.parser

import com.intellij.psi.PsiErrorElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase
import io.github.unurgunite.crystal.psi.CrystalArrayLiteral

/**
 * `CONSTANT["key"]` is an index, not a typed array literal. The unguarded
 * `named_type_brace` positional arm used to pair any constant with a following
 * `[...]` as a typed array literal, which stole every `ENV["K"]` / `ARGV[0]`
 * lookup and stranded the trailing `?` as a leftover QUESTION token.
 */
class CrystalConstantIndexQuestionTest : BasePlatformTestCase() {
    private fun parse(code: String) {
        myFixture.configureByText("test.cr", code)
        val errors = PsiTreeUtil.findChildrenOfType(myFixture.file, PsiErrorElement::class.java).toList()
        assertEmpty(errors.map { it.errorDescription + " at " + it.text }.toString(), errors)
    }

    fun testConstantIndexWithNilablePostfix() {
        parse("x = ENV[\"A\"]? || ENV[\"B\"]?\n")
        val arrays = PsiTreeUtil.findChildrenOfType(myFixture.file, CrystalArrayLiteral::class.java).toList()
        assertEmpty("constant indexing was read as an array literal: $arrays", arrays)
    }

    fun testConstantIndexOnBareConstant() {
        parse("x = ARGV[0]?.to_i || 0\n")
        val arrays = PsiTreeUtil.findChildrenOfType(myFixture.file, CrystalArrayLiteral::class.java).toList()
        assertEmpty("constant indexing was read as an array literal: $arrays", arrays)
    }

    fun testTypedHashLiteralStillParses() {
        parse("headers = HTTP::Headers{\"Accept\" => \"application/xml\"}\n")
    }

    fun testTypedTupleLiteralStillParses() {
        parse("pair = Tuple(Int32, String){1, \"a\"}\n")
    }
}
