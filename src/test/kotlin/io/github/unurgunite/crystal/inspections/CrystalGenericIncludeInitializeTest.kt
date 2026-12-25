package io.github.unurgunite.crystal.inspections

import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * A constructor may come from an `initialize` declared in a generic module
 * that the class includes (`include Mixin(Type)`): the type arguments are not
 * part of the module name, so the mixin has to resolve and its `initialize`
 * has to count as the class's own.
 */
class CrystalGenericIncludeInitializeTest : BasePlatformTestCase() {
    private fun highlighting(code: String): List<String> {
        myFixture.enableInspections(CrystalArgumentCountInspection())
        myFixture.configureByText("spec.cr", code.trimIndent())
        return myFixture.doHighlighting().mapNotNull { it.description }
    }

    fun testIncludedGenericModuleProvidesInitialize() {
        val found =
            highlighting(
                """
                module Base
                  def initialize(@message : String = "")
                  end
                end

                module Mixin(ValueType)
                  getter value : ValueType

                  def initialize(@value : ValueType, message : String = "")
                  end
                end

                class EqualTo(ValueType) < Base
                  include Mixin(ValueType)
                end

                EqualTo.new(value: 1)
                """,
            )
        assertTrue(found.toString(), found.none { it.startsWith("Unknown named argument") })
    }

    fun testUnknownNamedArgumentIsStillReported() {
        val found =
            highlighting(
                """
                module Mixin(ValueType)
                  def initialize(@value : ValueType)
                  end
                end

                class EqualTo(ValueType)
                  include Mixin(ValueType)
                end

                EqualTo.new(bogus: 1)
                """,
            )
        assertTrue(found.toString(), found.any { it == "Unknown named argument 'bogus'" })
    }
}
