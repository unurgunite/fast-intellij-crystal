// This is a generated file. Not intended for manual editing.
package io.github.unurgunite.crystal.psi.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static io.github.unurgunite.crystal.psi.CrystalTypes.*;
import com.intellij.extapi.psi.ASTWrapperPsiElement;
import io.github.unurgunite.crystal.psi.*;

public class CrystalMacroControlImpl extends ASTWrapperPsiElement implements CrystalMacroControl {

  public CrystalMacroControlImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CrystalVisitor visitor) {
    visitor.visitMacroControl(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CrystalVisitor) accept((CrystalVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<CrystalAnnotationUsage> getAnnotationUsageList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CrystalAnnotationUsage.class);
  }

  @Override
  @NotNull
  public List<CrystalAssignment> getAssignmentList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CrystalAssignment.class);
  }

  @Override
  @NotNull
  public List<CrystalConstantAssignment> getConstantAssignmentList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CrystalConstantAssignment.class);
  }

  @Override
  @NotNull
  public List<CrystalEnumDefinition> getEnumDefinitionList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CrystalEnumDefinition.class);
  }

  @Override
  @NotNull
  public List<CrystalExpression> getExpressionList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CrystalExpression.class);
  }

  @Override
  @NotNull
  public List<CrystalForStatement> getForStatementList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CrystalForStatement.class);
  }

  @Override
  @NotNull
  public List<CrystalFunDefinition> getFunDefinitionList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CrystalFunDefinition.class);
  }

  @Override
  @NotNull
  public List<CrystalLibExternalVar> getLibExternalVarList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CrystalLibExternalVar.class);
  }

  @Override
  @NotNull
  public List<CrystalLibField> getLibFieldList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CrystalLibField.class);
  }

  @Override
  @NotNull
  public List<CrystalLibStructDefinition> getLibStructDefinitionList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CrystalLibStructDefinition.class);
  }

  @Override
  @NotNull
  public List<CrystalLibTypeAlias> getLibTypeAliasList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CrystalLibTypeAlias.class);
  }

  @Override
  @NotNull
  public List<CrystalLibUnionDefinition> getLibUnionDefinitionList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CrystalLibUnionDefinition.class);
  }

  @Override
  @NotNull
  public List<CrystalMacroControl> getMacroControlList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CrystalMacroControl.class);
  }

  @Override
  @NotNull
  public List<CrystalMacroInterpolation> getMacroInterpolationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CrystalMacroInterpolation.class);
  }

  @Override
  @NotNull
  public List<CrystalPostfixModifier> getPostfixModifierList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CrystalPostfixModifier.class);
  }

  @Override
  @NotNull
  public List<CrystalTypeAliasLib> getTypeAliasLibList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CrystalTypeAliasLib.class);
  }

}
