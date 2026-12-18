package io.github.unurgunite.crystal.inspections

import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * A parameter typed with a union alias (`alias Value = Nil | String |
 * Hash(String, Value)`) is compared member by member. The alias itself is not
 * a type the compatibility rules know, so leaving it unexpanded rejected
 * arguments the alias body accepts.
 */
class CrystalAliasUnionParameterTest : BasePlatformTestCase() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CrystalTypeCheckInspection::class.java)
    }

    fun testAliasMemberAcceptsHashLiteral() {
        myFixture.configureByText(
            "test.cr",
            """
            class Payload
              alias Value = Nil | Bool | Int64 | Float64 | String | Array(Value) | Hash(String, Value)

              def self.new(value : Value)
              end
            end

            def use(p : Payload)
            end

            use(Payload.new({"a" => Payload.new("b")}))
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    fun testAliasBodyElementAcceptsArrayLiteral() {
        myFixture.configureByText(
            "test.cr",
            """
            alias Value = Nil | Int32 | Array(Value)

            def take(v : Value)
            end

            take([1, 2, 3])
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    /** Expansion must not turn a real mismatch into a pass. */
    fun testAliasWithoutMatchingMemberStillReports() {
        myFixture.configureByText(
            "test.cr",
            """
            alias Value = Nil | String

            def take(v : Value)
            end

            take(<error descr="Type mismatch: expected 'Value', got 'Int32'">42</error>)
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    /** A name declared in two files is ambiguous, so it stays unexpanded. */
    fun testAmbiguousAliasIsNotExpanded() {
        myFixture.addFileToProject("other.cr", "alias Value = String\n")
        myFixture.configureByText(
            "test.cr",
            """
            alias Value = Int32

            def take(v : Value)
            end

            take(42)
            """.trimIndent(),
        )
        assertTrue(mismatches().none { it.contains("expected 'Value'") })
    }

    /** An alias declared in another file belongs to that file's namespace. */
    fun testAliasFromAnotherFileIsNotExpanded() {
        myFixture.addFileToProject("other.cr", "alias Context = Array(String)\n")
        myFixture.configureByText(
            "test.cr",
            """
            def take(v : Context)
            end

            def run
              c = Context.new
              take(c)
            end
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    /** Passing the alias itself must not be compared against its expanded body. */
    fun testArgumentOfAliasTypeIsAccepted() {
        myFixture.configureByText(
            "test.cr",
            """
            alias Value = Set(String)

            def make : Value
              Set(String).new
            end

            def take(v : Value)
            end

            def run
              take(make)
            end
            """.trimIndent(),
        )
        myFixture.checkHighlighting()
    }

    /** A `||` operand union whose members are aliases fits the expanded parameter. */
    fun testAliasUnionArgumentWithAliasMemberIsAccepted() {
        myFixture.configureByText(
            "test.cr",
            """
            alias NameSet = Set(String)

            class Registry
              @active : NameSet?

              def initialize
                @active = nil
              end

              def take(set : NameSet)
              end

              def run
                take(@active || NameSet.new)
              end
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
