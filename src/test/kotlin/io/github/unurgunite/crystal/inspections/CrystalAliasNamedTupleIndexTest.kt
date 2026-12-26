package io.github.unurgunite.crystal.inspections

import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/** Indexing a NamedTuple alias resolves to the member type, not the alias name. */
class CrystalAliasNamedTupleIndexTest : BasePlatformTestCase() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CrystalTypeCheckInspection())
    }

    private fun problems() = myFixture.doHighlighting().filter { it.severity >= HighlightSeverity.WARNING }

    fun testNamedTupleAliasIndexMatchesMemberType() {
        myFixture.configureByText(
            "test.cr",
            """
            alias Entry = NamedTuple(title: String, good: String?)

            def code_sample(heading : String, code : String?) : Array(String)
              [] of String
            end

            def render(entry : Entry)
              code_sample("Good", entry[:good])
              code_sample("Title", entry[:title])
            end
            """.trimIndent() + "\n",
        )
        assertEmpty(problems())
    }

    fun testNamedTupleAliasIndexStillReportsMismatch() {
        myFixture.configureByText(
            "test.cr",
            """
            alias Entry = NamedTuple(title: String, count: Int32)

            def take_int(n : Int32)
            end

            def render(entry : Entry)
              take_int(entry[:title])
            end
            """.trimIndent() + "\n",
        )
        assertEquals(1, problems().size)
    }
}
