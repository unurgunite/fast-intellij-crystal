package io.github.unurgunite.crystal.inspections

import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * A ternary whose branches cannot both be resolved used to fall through to
 * first-child descent and take the condition's type (`flag(p) ? LIMIT : TABLE[0]`
 * typed Bool). See `CrystalControlFlowTypeResolver.resolveCompoundExpression`.
 */
class CrystalTernaryTypeTest : BasePlatformTestCase() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CrystalTypeCheckInspection::class.java)
    }

    fun testTernaryWithUnresolvableBranchIsNotTypedAsCondition() {
        val found =
            mismatchDescriptions(
                """
                LIMIT = 10
                TABLE = {0 => "x"}

                def flag(p : String) : Bool
                  true
                end

                def take(s : String)
                end

                take(flag(p) ? LIMIT : TABLE[0])
                """,
            )
        assertEquals(emptyList<String>(), found)
    }

    /**
     * The ternary's branches decide the type, not a dot-call inside the
     * condition or a branch: `cond ? token[2..] : token[-1..]` is a String,
     * but the deep fragment search returned `char_at`'s Char.
     */
    fun testTernaryWithDotCallsInConditionIsNotTypedAsTheCall() {
        val found =
            mismatchDescriptions(
                """
                class Thing
                  def char_at(i : Int32) : Char
                    'x'
                  end
                end

                def take(s : String)
                end

                def check(token : String, thing : Thing)
                  name = '-' == thing.char_at(1) ? token[2..] : token[-1..]
                  take(name)
                end
                """,
            )
        assertEquals(emptyList<String>(), found)
    }

    /** A binary operator is never typed as a dot-call nested in its operands. */
    fun testOperatorWithDotCallOperandKeepsItsOwnType() {
        val found =
            mismatchDescriptions(
                """
                class Thing
                  def size : Int32
                    1
                  end
                end

                def take(b : Bool)
                end

                def check(thing : Thing)
                  take(thing.size > 1)
                end
                """,
            )
        assertEquals(emptyList<String>(), found)
    }

    fun testTernaryBranchMismatchIsStillReported() {
        val found =
            mismatchDescriptions(
                """
                def flag(p : String) : Bool
                  true
                end

                def take(n : Int32)
                end

                take(flag(p) ? "a" : "b")
                """,
            )
        assertEquals(1, found.size)
    }

    private fun mismatchDescriptions(code: String): List<String> {
        myFixture.configureByText("test.cr", code.trimIndent())
        return myFixture
            .doHighlighting()
            .filter { it.description?.contains("Type mismatch") == true }
            .map { it.description!! }
    }
}
