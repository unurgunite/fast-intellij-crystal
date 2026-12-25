package io.github.unurgunite.crystal.inspections

import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * `Unsupported.new(...)` in one namespace must not be checked against an
 * `initialize` of a same-named class in a sibling namespace. When the resolved
 * class defines no `initialize`, the lookup must not fall back to a project-wide
 * short-name search that mixes classes from other namespaces.
 */
class CrystalNewSameNamedClassTest : BasePlatformTestCase() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CrystalArgumentCountInspection())
    }

    fun testSameNamedClassInitializeFromOtherNamespaceIsIgnored() {
        myFixture.addFileToProject(
            "demo/frontends/unsupported.cr",
            """
            module Demo
              module Frontends
                class Unsupported < Exception
                  def initialize(reason : String, detail : String)
                  end
                end
              end
            end
            """.trimIndent(),
        )
        myFixture.configureByText(
            "parser.cr",
            """
            module Demo
              module Contracts
                class Unsupported < Exception
                end

                class Parser
                  def run
                    raise Unsupported.new("message")
                  end
                end
              end
            end
            """.trimIndent(),
        )
        val infos = myFixture.doHighlighting().filter { it.description?.contains("Missing required argument") == true }
        assertEmpty(infos.mapNotNull { it.description }.toString(), infos)
    }

    fun testOwnClassInitializeIsStillChecked() {
        myFixture.configureByText(
            "test.cr",
            """
            class Demo::Unsupported < Exception
              def initialize(reason : String, detail : String)
              end
            end

            class Demo::Parser
              def run
                raise Demo::Unsupported.new("message")
              end
            end
            """.trimIndent(),
        )
        val infos = myFixture.doHighlighting().filter { it.description?.contains("Missing required argument") == true }
        assertEquals(listOf("Missing required argument(s): 'detail'"), infos.mapNotNull { it.description })
    }
}
