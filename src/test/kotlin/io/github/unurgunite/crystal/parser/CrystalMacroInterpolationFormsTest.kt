package io.github.unurgunite.crystal.parser

import com.intellij.psi.PsiErrorElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * Macro interpolation shapes the parser rejected: a glued suffix after a
 * macro-generated namespace or type-path segment, a macro-generated property
 * name, a macro-generated callee followed directly by a block, and
 * newline-separated macro interpolations in argument lists.
 */
class CrystalMacroInterpolationFormsTest : BasePlatformTestCase() {
    private fun assertParses(code: String) {
        myFixture.configureByText("test.cr", code)
        val errors = PsiTreeUtil.findChildrenOfType(myFixture.file, PsiErrorElement::class.java).toList()
        assertEmpty(errors.map { it.errorDescription + " at " + it.text }.toString(), errors)
    }

    fun testGluedSuffixAfterMacroGeneratedNamespace() {
        assertParses(
            "{% for type in %w[class module].map(&.id) %}\n" +
                "  node = scope.node.should be_a(Crystal::{{ type.capitalize }}Def)\n" +
                "{% end %}\n",
        )
    }

    fun testMacroGeneratedPropertyName() {
        assertParses(
            "macro foo\n" +
                "  getter {{ getter_name.id }} = [] of String\n" +
                "end\n",
        )
    }

    fun testMacroGeneratedCalleeWithBlock() {
        assertParses(
            "{% for context in [:a] %}\n" +
                "  {{context.id}} do |parent_tx|\n" +
                "  end\n" +
                "{% end %}\n",
        )
    }

    fun testNewlineSeparatedMacroInterpolationArguments() {
        assertParses("foo(\n  {{a}}\n  {{b}}\n)\n")
    }

    fun testMacroSpliceWithInterpolationArgument() {
        assertParses("foo({% if x %} {{a}} {% end %})\n")
    }
}
