package io.github.unurgunite.crystal.navigation

import com.intellij.psi.PsiReference
import com.intellij.testFramework.fixtures.BasePlatformTestCase

/** Enum members resolve to their declaration, both bare and qualified. */
class CrystalEnumConstantNavigationTest : BasePlatformTestCase() {
    private val code =
        """
        module Demo
          enum Purity
            Pure
            ReadOnly

            def token : String
              case self
              when Pure
                "pure"
              when ReadOnly
                "read_only"
              else
                "x"
              end
            end

            def self.default : Purity
              Purity::Pure
            end
          end
        end
        """.trimIndent() + "\n"

    private fun resolveAt(offset: Int): String? {
        val file = myFixture.configureByText("purity.cr", code)
        val leaf = file.findElementAt(offset) ?: return null
        var cur: com.intellij.psi.PsiElement? = leaf
        while (cur != null && cur !== file) {
            val refs: Array<PsiReference> = cur.references
            for (ref in refs) {
                val resolved = ref.resolve() ?: continue
                return "${resolved.text}:${resolved.containingFile.name}"
            }
            cur = cur.parent
        }
        return null
    }

    fun testBareEnumMemberInWhenClause() {
        val resolved = resolveAt(code.indexOf("when ReadOnly") + "when ".length)
        assertEquals("ReadOnly:purity.cr", resolved)
    }

    fun testBareEnumMemberResolvesToDeclarationNotUsage() {
        assertEquals("Pure:purity.cr", resolveAt(code.indexOf("when Pure") + "when ".length))
    }

    fun testQualifiedEnumMember() {
        assertEquals("Pure:purity.cr", resolveAt(code.lastIndexOf("Pure")))
    }
}
