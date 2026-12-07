package io.github.unurgunite.crystal.inspections

import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * A parenthesised `&&`-style command reads its callee. `(a & mask) == 0`
 * parses as a paren-less call on `a` with a block-pass argument, so the callee
 * counts as a read — otherwise a pure bitwise use reported the variable dead.
 */
class CrystalUnusedVarCommandTest : BasePlatformTestCase() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CrystalUnusedVariableInspection())
    }

    fun testBitwiseAndOperandIsRead() {
        myFixture.configureByText(
            "spec.cr",
            """
            def check(request_ip_decimal : UInt32, address_decimal : UInt32) : Bool
              mask = 3_u32
              (request_ip_decimal & mask) == (address_decimal & mask)
            end
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    fun testBareCallArgumentIsRead() {
        myFixture.configureByText(
            "spec.cr",
            """
            def check
              value = compute
              puts value
            end
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    fun testUnusedValueStillReported() {
        myFixture.configureByText(
            "spec.cr",
            """
            def check : Bool
              <weak_warning descr="Variable 'value' is never used">value</weak_warning> = compute
              2 == 3
            end
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }
}
