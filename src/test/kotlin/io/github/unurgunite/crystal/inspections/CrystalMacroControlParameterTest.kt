package io.github.unurgunite.crystal.inspections

import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * A parameter list may hold macro control: `{% if flag?(:mt) %} delay : Int32 = 0,
 * {% end %} &blk : ->`. The marker that opens a parameter (`*`, `**`, `&`) then
 * has a macro control node — and the whitespace after it — in front of it, so
 * reading the first child missed the marker and the block parameter was taken
 * for a required positional one: a call that passes a block reported a missing
 * argument named after it.
 */
class CrystalMacroControlParameterTest : BasePlatformTestCase() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CrystalArgumentCountInspection::class.java)
    }

    fun testBlockParameterBehindMacroControl() {
        myFixture.configureByText(
            "test.cr",
            """
            class Fiber
              def self.new(name : String? = nil, {% if flag?(:mt) %}ctx : Int32 = 1,{% end %} &proc : ->) : self
              end
            end

            Fiber.new { }
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    fun testSplatParameterBehindMacroControl() {
        myFixture.configureByText(
            "test.cr",
            """
            class Pool
              def initialize(name : String? = nil, {% if flag?(:mt) %}size : Int32 = 1,{% end %} *rest) : Nil
              end
            end

            Pool.new("a", 1, 2, 3)
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    fun testDoubleSplatParameterBehindMacroControl() {
        myFixture.configureByText(
            "test.cr",
            """
            class Pool
              def initialize(name : String? = nil, {% if flag?(:mt) %}size : Int32 = 1,{% end %} **opts) : Nil
              end
            end

            Pool.new(anything: 1)
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    fun testMissingArgumentStillReported() {
        myFixture.configureByText(
            "test.cr",
            """
            class Job
              def initialize(attempt_id : Int64, name : String)
              end
            end

            Job.new(1)
            """.trimIndent(),
        )
        assertTrue(messages().any { it.contains("Missing required argument(s): 'name'") })
    }

    fun testExcessArgumentStillReported() {
        myFixture.configureByText(
            "test.cr",
            """
            class Job
              def initialize(attempt_id : Int64)
              end
            end

            Job.new(1, 2)
            """.trimIndent(),
        )
        assertTrue(messages().any { it.contains("Too many arguments: expected at most 1, got 2") })
    }

    private fun messages(): List<String> =
        myFixture
            .doHighlighting()
            .mapNotNull { it.description }
}
