package io.github.unurgunite.crystal.inspections

import com.intellij.testFramework.fixtures.BasePlatformTestCase

class CrystalTypeCheckOperatorOperandsTest : BasePlatformTestCase() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CrystalTypeCheckInspection::class.java)
    }

    fun testLogicalOrWithDotCallOperandsDoesNotTypeAsLeftOperand() {
        // The operator sits after a postfix chain, and the right operand is a
        // postfix chain too: the whole expression must not fall back to the
        // left call's `String?`.
        myFixture.configureByText(
            "test.cr",
            """
            record Decl, default : Proc(Float64)
            def raw(key : String) : String?
            end
            def take(v : Float64)
            end
            def value(decl : Decl)
              take(raw("k").try(&.to_f?) || decl.default.call)
            end
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    fun testLogicalOrWithRaiseDoesNotInheritReceiverType() {
        // `raw.try(&.to_s)` has an unknown return type; falling back to the
        // receiver's `Int32?` made `name = ... || raise` look like Int32?.
        myFixture.configureByText(
            "test.cr",
            """
            def take_name(value : String)
            end

            def handle(raw : Int32?)
              name = raw.try(&.to_s) || raise "nope"
              take_name(name)
            end
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    fun testDottedComparisonYieldsBool() {
        myFixture.configureByText(
            "test.cr",
            """
            def take(b : Bool)
            end
            take("a".size == "b".size)
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    fun testDottedComparisonStillReportsBoolMismatch() {
        myFixture.configureByText(
            "test.cr",
            """
            def take(s : String)
            end
            take(<error descr="Type mismatch: expected 'String', got 'Bool'">"a".size == "b".size</error>)
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }
}
