package io.github.unurgunite.crystal.type

import com.intellij.psi.PsiElement
import io.github.unurgunite.crystal.psi.CrystalMethodDefinition
import io.github.unurgunite.crystal.psi.util.CrystalPsiUtils

/**
 * Receiver-to-method owner matching for CONSTANT receiver calls: a short
 * receiver resolves lexically (`Config` inside `module Demo` is
 * `Demo::Config`), so a same-short-named owner from another namespace
 * (`Other::Config`) must not be checked against the call.
 */
internal object CrystalMethodOwner {
    /** Qualified type name of a CONSTANT receiver resolved at [callSite], or null when unknown. */
    fun resolveQualifiedReceiver(
        receiverName: String,
        callSite: PsiElement,
    ): String? {
        val link =
            CrystalTypeHierarchy
                .resolveChain(receiverName, callSite.project, callSite.containingFile, callSite)
                .firstOrNull() ?: return null
        return CrystalPsiUtils.buildQualifiedName(link.element) ?: link.element.name
    }

    /**
     * True when [method]'s owner matches a receiver: short-owner match always,
     * and when both receiver and owner are namespaced their qualified names
     * must agree. A compact stub owner may lack its prefix (`Methods` for
     * `Gate::Spec::Methods`), so an unqualified owner is accepted rather than
     * dropping real methods.
     */
    fun ownerMatchesReceiver(
        method: CrystalMethodDefinition,
        receiverName: String,
        receiverQualified: String?,
    ): Boolean {
        val owner = CrystalMethodLookup.getEnclosingClassName(method) ?: return false
        if (owner != receiverName && receiverName.substringAfterLast("::") != owner) return false
        if (receiverQualified == null) return true
        val ownerQualified = CrystalMethodLookup.getEnclosingQualifiedName(method)
        if (ownerQualified == null || !ownerQualified.contains("::")) return true
        return ownerQualified == receiverQualified || ownerQualified == receiverName
    }
}
