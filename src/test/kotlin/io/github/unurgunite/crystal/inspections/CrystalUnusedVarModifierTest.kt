package io.github.unurgunite.crystal.inspections

import com.intellij.testFramework.fixtures.BasePlatformTestCase

/** A value reassigned behind a modifier `if` may keep the earlier value. */
class CrystalUnusedVarModifierTest : BasePlatformTestCase() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CrystalUnusedVariableInspection::class.java)
    }

    fun testValueReassignedBehindModifierIfIsRead() {
        myFixture.configureByText(
            "test.cr",
            """
            def read_frame
              size = 10
              length = size.to_i
              length = 20 if size == 126
              length = 30 if size == 127
              buffer = Bytes.new(length)
              buffer
            end
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }
}
