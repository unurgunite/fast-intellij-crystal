package io.github.unurgunite.crystal.inspections

import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * A space-first array literal after a dot call (`Demo.new [1, 2]`) is a call
 * argument, not an index. The grammar used to parse the bracketed value as an
 * index postfix on `.new`, leaving `new` with no arguments and reporting a
 * missing required parameter.
 */
class CrystalSpacedArrayArgumentTest : BasePlatformTestCase() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CrystalArgumentCountInspection())
    }

    fun testSpacedArrayArgumentIsNotAnIndex() {
        myFixture.configureByText(
            "test.cr",
            """
            class Demo
              def initialize(items : Array(Int32))
              end
            end

            value = Demo.new [1, 2]
            """.trimIndent(),
        )
        val infos =
            myFixture.doHighlighting().filter {
                it.description?.contains("Missing required argument") == true
            }
        assertEmpty(infos.mapNotNull { it.description }.toString(), infos)
    }

    fun testGluedArrayIndexStillWorks() {
        myFixture.configureByText(
            "test.cr",
            """
            class Holder
              def initialize(items : Array(Int32))
                @items = items
              end
              def items : Array(Int32)
                @items
              end
              def [](index : Int32) : Int32
                @items[index]
              end
            end

            h = Holder.new [1, 2]
            x = h[0]
            y = h.items[0]
            """.trimIndent(),
        )
        val infos =
            myFixture.doHighlighting().filter {
                it.description?.contains("Missing required argument") == true ||
                    it.description?.contains("Too many arguments") == true
            }
        assertEmpty(infos.mapNotNull { it.description }.toString(), infos)
    }
}
