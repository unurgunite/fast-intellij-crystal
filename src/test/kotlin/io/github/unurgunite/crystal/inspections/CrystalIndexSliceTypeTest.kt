package io.github.unurgunite.crystal.inspections

import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * Index reads are shape-aware: `String[int]` is a `Char`, while a range or
 * `[start, count]` slice keeps the receiver type (`String`, `Array(T)`).
 */
class CrystalIndexSliceTypeTest : BasePlatformTestCase() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CrystalTypeCheckInspection())
    }

    fun testStringIndexIsChar() {
        myFixture.configureByText(
            "test.cr",
            """
            def take_char(c : Char)
            end

            def run(text : String, index : Int32)
              take_char(text[index])
            end
            """.trimIndent() + "\n",
        )
        assertEmpty(problems())
    }

    fun testStringSliceStaysString() {
        myFixture.configureByText(
            "test.cr",
            """
            def take_string(s : String)
            end

            def run(text : String, index : Int32)
              take_string(text[index..])
            end
            """.trimIndent() + "\n",
        )
        assertEmpty(problems())
    }

    fun testArraySliceStaysArray() {
        myFixture.configureByText(
            "test.cr",
            """
            def take_array(values : Array(Int32))
            end

            def run(values : Array(Int32))
              take_array(values[1..])
              take_array(values[0, 2])
            end
            """.trimIndent() + "\n",
        )
        assertEmpty(problems())
    }

    fun testArrayIndexStillYieldsElement() {
        myFixture.configureByText(
            "test.cr",
            """
            def take_array(values : Array(Int32))
            end

            def run(values : Array(Int32))
              take_array(values[0])
            end
            """.trimIndent() + "\n",
        )
        assertEquals(1, problems().size)
    }

    private fun problems() = myFixture.doHighlighting().filter { it.severity >= HighlightSeverity.WARNING }
}
