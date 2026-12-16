package io.github.unurgunite.crystal.inspections

import com.intellij.testFramework.fixtures.BasePlatformTestCase

/** Any-style cast readers have a fixed result shape, not the receiver's type. */
class CrystalAnyConversionTypeTest : BasePlatformTestCase() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CrystalTypeCheckInspection::class.java)
    }

    fun testIndexedValueAsArray() {
        myFixture.configureByText(
            "test.cr",
            """
            def take(items : Array(JSON::Any))
            end

            def run(page : JSON::Any)
              take(page["alerts"].as_a)
            end
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    fun testStringAndHashReaders() {
        myFixture.configureByText(
            "test.cr",
            """
            def take_text(text : String)
            end

            def take_hash(map : Hash(String, JSON::Any))
            end

            def run(node : JSON::Any)
              take_text(node.as_s)
              take_hash(node.as_h)
            end
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }
}
