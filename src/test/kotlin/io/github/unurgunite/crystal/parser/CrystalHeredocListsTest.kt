package io.github.unurgunite.crystal.parser

import com.intellij.psi.PsiErrorElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * A heredoc used as a non-final element of an argument list, hash literal or
 * tuple literal puts its body after the following comma. Those lists need to
 * accept the deferred heredoc tokens between entries.
 */
class CrystalHeredocListsTest : BasePlatformTestCase() {
    private fun assertParses(code: String) {
        myFixture.configureByText("test.cr", code)
        val errors = PsiTreeUtil.findChildrenOfType(myFixture.file, PsiErrorElement::class.java).toList()
        assertEmpty(errors.map { it.errorDescription + " at " + it.text }.toString(), errors)
    }

    fun testHeredocBetweenCallArguments() {
        assertParses(
            "key = DB.db.query_one?(\n" +
                "  <<-SQL,\n" +
                "    SELECT 1\n" +
                "    SQL\n" +
                "  attempt_id,\n" +
                ")\n",
        )
    }

    fun testHeredocBetweenHashEntries() {
        assertParses(
            "h = {\n" +
                "  \"a\" => <<-X,\n" +
                "    body\n" +
                "    X\n" +
                "  \"b\" => 2,\n" +
                "}\n",
        )
    }

    fun testHeredocBetweenTupleElements() {
        assertParses(
            "t = {\n" +
                "  1,\n" +
                "  <<-X,\n" +
                "    body\n" +
                "    X\n" +
                "  2,\n" +
                "}\n",
        )
    }
}
