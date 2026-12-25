package io.github.unurgunite.crystal.psi.references

import com.intellij.openapi.project.Project
import com.intellij.psi.PsiElement
import com.intellij.psi.search.GlobalSearchScope
import com.intellij.psi.stubs.StubIndex
import io.github.unurgunite.crystal.psi.CrystalEnumDefinition
import io.github.unurgunite.crystal.psi.CrystalNamedElement
import io.github.unurgunite.crystal.psi.CrystalTypes
import io.github.unurgunite.crystal.psi.util.CrystalPsiUtils
import io.github.unurgunite.crystal.stubs.CrystalClassIndex
import io.github.unurgunite.crystal.type.CrystalSearchScopes

/**
 * Enum members (`Pure`, `ReadOnly`) are declared as `enum_constant` nodes, not
 * `constant_assignment`, so neither `CrystalConstantIndex` nor `CrystalClassIndex`
 * knows about them. Resolve them textually against the enum body instead.
 */
internal fun findEnumConstant(
    enumDef: CrystalEnumDefinition,
    name: String,
): PsiElement? {
    val body = enumDef.enumBody ?: return null
    for (constant in body.enumConstantList) {
        val leaf =
            constant.node
                .getChildren(null)
                .firstOrNull { it.elementType == CrystalTypes.CONSTANT }
                ?.psi ?: continue
        if (leaf.text == name) return leaf
    }
    return null
}

/** Unqualified enum member used inside the enum body (`when Pure`). */
internal fun resolveEnclosingEnumConstant(
    context: PsiElement,
    name: String,
): PsiElement? {
    var current: PsiElement? = context.parent
    while (current != null) {
        if (current is CrystalEnumDefinition) {
            findEnumConstant(current, name)?.let { return it }
        }
        current = current.parent
    }
    return null
}

/** Qualified enum member (`Purity::Pure`): resolve the enum, then its constant. */
internal fun resolveQualifiedEnumConstant(
    project: Project,
    fullName: String,
): PsiElement? {
    val enumName = fullName.substringBeforeLast("::", "")
    val member = fullName.substringAfterLast("::")
    if (enumName.isEmpty()) return null
    val simpleEnum = enumName.substringAfterLast("::")
    val scope = CrystalSearchScopes.project(project)
    val candidates =
        StubIndex.getElements(
            CrystalClassIndex.KEY,
            simpleEnum,
            project,
            scope,
            CrystalNamedElement::class.java,
        )
    for (candidate in candidates) {
        if (candidate !is CrystalEnumDefinition) continue
        if (enumName.contains("::") && CrystalPsiUtils.buildQualifiedName(candidate) != enumName) continue
        findEnumConstant(candidate, member)?.let { return it }
    }
    return null
}
