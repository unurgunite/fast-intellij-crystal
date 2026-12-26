// This is a generated file. Not intended for manual editing.
package io.github.unurgunite.crystal.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CrystalMacroControl extends PsiElement {

  @NotNull
  List<CrystalAnnotationUsage> getAnnotationUsageList();

  @NotNull
  List<CrystalAssignment> getAssignmentList();

  @NotNull
  List<CrystalConstantAssignment> getConstantAssignmentList();

  @NotNull
  List<CrystalEnumDefinition> getEnumDefinitionList();

  @NotNull
  List<CrystalExpression> getExpressionList();

  @NotNull
  List<CrystalForStatement> getForStatementList();

  @NotNull
  List<CrystalFunDefinition> getFunDefinitionList();

  @NotNull
  List<CrystalLibExternalVar> getLibExternalVarList();

  @NotNull
  List<CrystalLibField> getLibFieldList();

  @NotNull
  List<CrystalLibStructDefinition> getLibStructDefinitionList();

  @NotNull
  List<CrystalLibTypeAlias> getLibTypeAliasList();

  @NotNull
  List<CrystalLibUnionDefinition> getLibUnionDefinitionList();

  @NotNull
  List<CrystalMacroControl> getMacroControlList();

  @NotNull
  List<CrystalMacroInterpolation> getMacroInterpolationList();

  @NotNull
  List<CrystalPostfixModifier> getPostfixModifierList();

  @NotNull
  List<CrystalTypeAliasLib> getTypeAliasLibList();

}
