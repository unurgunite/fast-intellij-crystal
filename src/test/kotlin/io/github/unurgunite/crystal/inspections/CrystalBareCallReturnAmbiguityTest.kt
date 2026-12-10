package io.github.unurgunite.crystal.inspections

import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * A bare call has no receiver, so its target is not knowable from the name
 * alone: same-named definitions in different files are different methods.
 * Taking the first annotated one typed the caller's variable with an
 * unrelated definition's return type.
 */
class CrystalBareCallReturnAmbiguityTest : BasePlatformTestCase() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CrystalTypeCheckInspection::class.java)
    }

    fun testUnrelatedDefinitionDoesNotTypeTheCaller() {
        myFixture.addFileToProject("helper.cr", "def write(name)\n  name\nend\n")
        myFixture.addFileToProject("other.cr", "def write(name) : Nil\nend\n")
        myFixture.configureByText(
            "test.cr",
            """
            def run(paths : Array(String))
            end

            def go
              path = write("dir")
              run([path])
            end
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    fun testSameFileDefinitionWins() {
        myFixture.addFileToProject("other.cr", "def write(name) : Nil\nend\n")
        myFixture.configureByText(
            "test.cr",
            """
            def run(paths : Array(String))
            end

            def write(name) : String
              name
            end

            def go
              run([write("dir")])
            end
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    /** An unambiguous name still resolves, so real mismatches keep reporting. */
    fun testSingleDefinitionStillResolves() {
        myFixture.configureByText(
            "test.cr",
            """
            def count : Int32
              0
            end

            def take(text : String)
            end

            def go
              n = count
              take(<error descr="Type mismatch: expected 'String', got 'Int32'">n</error>)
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
