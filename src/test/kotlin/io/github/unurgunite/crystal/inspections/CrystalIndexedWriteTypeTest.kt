package io.github.unurgunite.crystal.inspections

import com.intellij.testFramework.fixtures.BasePlatformTestCase

/** Assigning into an index does not retype the hash variable itself. */
class CrystalIndexedWriteTypeTest : BasePlatformTestCase() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CrystalTypeCheckInspection::class.java)
    }

    fun testIndexedWriteDoesNotRetypeVariable() {
        myFixture.configureByText(
            "test.cr",
            """
            def take(body : Hash(String, JSON::Any))
            end

            describe Thing do
              build = ->(key : String) do
                {
                  "key"   => JSON::Any.new(key),
                  "count" => JSON::Any.new(1),
                }
              end

              it "works" do
                body = build.call("x")
                body["count"] = JSON::Any.new(2)
                take(body)
              end
            end
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }
}
