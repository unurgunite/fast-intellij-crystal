package io.github.unurgunite.crystal.inspections

import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * A receiver-less bare call must not be matched against a same-named instance
 * method of an unrelated class from another file: a 0-parameter `context`
 * elsewhere used to turn a valid `context "..." do` DSL call into
 * "expected at most 0, got 1".
 */
class CrystalArgumentCountBareOwnerTest : BasePlatformTestCase() {
    private fun enable() = myFixture.enableInspections(CrystalArgumentCountInspection())

    fun testUnrelatedZeroParamOwnerDoesNotFlagBareCall() {
        myFixture.addFileToProject(
            "lib/ui.cr",
            "class Params\n  def context : Int32\n    1\n  end\n\n  def context(&)\n    yield\n  end\nend\n",
        )
        enable()
        myFixture.configureByText(
            "spec.cr",
            """
            context "basic assignments" do
            end
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    fun testSameFileTopLevelHelperStillChecked() {
        enable()
        myFixture.configureByText(
            "main.cr",
            """
            def helper(code : String, other : Int32) : Nil
              code
            end

            <error descr="Missing required argument(s): 'other'">helper</error> "x"
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    fun testCrossFileTopLevelHelperStillChecked() {
        myFixture.addFileToProject("lib/helpers.cr", "def helper(a : String, b : Int32) : Nil\n  a\nend\n")
        enable()
        myFixture.configureByText(
            "main2.cr",
            """
            <error descr="Missing required argument(s): 'b'">helper</error> "x"
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }
}
