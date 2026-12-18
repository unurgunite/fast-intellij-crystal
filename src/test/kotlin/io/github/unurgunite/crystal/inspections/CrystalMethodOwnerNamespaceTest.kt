package io.github.unurgunite.crystal.inspections

import com.intellij.testFramework.fixtures.BasePlatformTestCase

/**
 * An unqualified CONSTANT receiver resolves to its lexical type (`Config`
 * inside `module Demo` is `Demo::Config`), so a same-named type's class
 * method from another namespace (`Alpha::Config.load`) must not be checked
 * against the call.
 */
class CrystalMethodOwnerNamespaceTest : BasePlatformTestCase() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CrystalArgumentCountInspection())
    }

    fun testForeignSameNamedClassMethodIsNotChecked() {
        myFixture.addFileToProject(
            "alpha/config.cr",
            """
            module Alpha
              struct Config
                def self.load(path : String = "alpha.yml") : Config
                  Config.new
                end
              end
            end
            """.trimIndent(),
        )
        myFixture.addFileToProject(
            "demo/config.cr",
            """
            class Demo::Config
            end
            """.trimIndent(),
        )
        myFixture.configureByText(
            "spec.cr",
            """
            module Demo
              class Presenter
                def run
                  Config.load(skip_cache: true)
                end
              end
            end
            """.trimIndent(),
        )
        val infos = myFixture.doHighlighting().filter { it.description?.contains("Unknown named argument") == true }
        assertEmpty(infos.mapNotNull { it.description }.toString(), infos)
    }

    fun testOwnSameNamedClassMethodIsStillChecked() {
        myFixture.addFileToProject(
            "alpha/config.cr",
            """
            module Alpha
              struct Config
                def self.load(path : String = "alpha.yml") : Config
                  Config.new
                end
              end
            end
            """.trimIndent(),
        )
        myFixture.addFileToProject(
            "demo/config.cr",
            """
            class Demo::Config
              def self.load(skip_cache : Bool = false) : Config
                Config.new
              end
            end
            """.trimIndent(),
        )
        myFixture.configureByText(
            "spec.cr",
            """
            module Demo
              class Presenter
                def run
                  Config.load(skip_cache: true)
                end
              end
            end
            """.trimIndent(),
        )
        val infos = myFixture.doHighlighting().filter { it.description?.contains("Unknown named argument") == true }
        assertEmpty(infos.mapNotNull { it.description }.toString(), infos)
    }
}
