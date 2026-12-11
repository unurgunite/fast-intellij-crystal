package io.github.unurgunite.crystal.inspections

import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * A splat argument expands into as many positional arguments as the splatted
 * value has elements, so it has no single parameter position. Comparing it as
 * one argument reported the whole tuple against the first parameter's type.
 */
class CrystalTypeCheckSplatArgumentTest : BasePlatformTestCase() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CrystalTypeCheckInspection::class.java)
    }

    fun testSplatOfTupleParameterFillsParameters() {
        myFixture.configureByText(
            "test.cr",
            """
            def brush(kind : Symbol, r : Float64, g : Float64, b : Float64, a : Float64)
            end

            def go(color : {Float64, Float64, Float64})
              brush(:solid, *color, 0.5)
            end
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    fun testSplatOfTupleLiteralFillsParameters() {
        myFixture.configureByText(
            "test.cr",
            """
            def move(x : Int32, y : Int32)
            end

            move(*{1, 2})
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    /** Arguments before a splat still have known positions. */
    fun testArgumentBeforeSplatStillChecked() {
        myFixture.configureByText(
            "test.cr",
            """
            def brush(kind : Symbol, r : Float64, g : Float64)
            end

            def go(color : {Float64, Float64})
              brush(<error descr="Type mismatch: expected 'Symbol', got 'Int32'">1</error>, *color)
            end
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    private fun mismatches(): List<String> =
        myFixture
            .doHighlighting()
            .filter { it.severity == HighlightSeverity.ERROR }
            .mapNotNull { it.description }
            .filter { it.contains("Type mismatch") }
}
