// This is a generated file. Not intended for manual editing.
package io.github.unurgunite.crystal.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CrystalLibExternalVar extends PsiElement {

  @NotNull
  List<CrystalArgument> getArgumentList();

  @Nullable
  CrystalArrayLiteral getArrayLiteral();

  @Nullable
  CrystalAsmExpression getAsmExpression();

  @NotNull
  List<CrystalAssignment> getAssignmentList();

  @Nullable
  CrystalBareCommandExpression getBareCommandExpression();

  @Nullable
  CrystalBeginStatement getBeginStatement();

  @Nullable
  CrystalBreakExpression getBreakExpression();

  @Nullable
  CrystalCaseStatement getCaseStatement();

  @Nullable
  CrystalClassVarAccess getClassVarAccess();

  @Nullable
  CrystalCommandExpression getCommandExpression();

  @NotNull
  List<CrystalDotCallAccess> getDotCallAccessList();

  @Nullable
  CrystalEscapedMacroStatement getEscapedMacroStatement();

  @NotNull
  List<CrystalExpression> getExpressionList();

  @Nullable
  CrystalGroupedExpression getGroupedExpression();

  @Nullable
  CrystalHashLiteral getHashLiteral();

  @Nullable
  CrystalHeredocLiteral getHeredocLiteral();

  @Nullable
  CrystalIfStatement getIfStatement();

  @Nullable
  CrystalImplicitObjectCall getImplicitObjectCall();

  @Nullable
  CrystalInstanceSizeofExpression getInstanceSizeofExpression();

  @Nullable
  CrystalInstanceVarAccess getInstanceVarAccess();

  @Nullable
  CrystalMacroArrayTail getMacroArrayTail();

  @NotNull
  List<CrystalMacroControl> getMacroControlList();

  @NotNull
  List<CrystalMacroInterpolation> getMacroInterpolationList();

  @Nullable
  CrystalMethodCallExpression getMethodCallExpression();

  @NotNull
  List<CrystalNamespaceAccess> getNamespaceAccessList();

  @Nullable
  CrystalNextExpression getNextExpression();

  @Nullable
  CrystalOffsetofExpression getOffsetofExpression();

  @Nullable
  CrystalPercentLiteral getPercentLiteral();

  @Nullable
  CrystalPointerofExpression getPointerofExpression();

  @Nullable
  CrystalProcLiteral getProcLiteral();

  @Nullable
  CrystalRegexExpression getRegexExpression();

  @Nullable
  CrystalReturnExpression getReturnExpression();

  @Nullable
  CrystalSelectStatement getSelectStatement();

  @Nullable
  CrystalSizeofExpression getSizeofExpression();

  @Nullable
  CrystalStringExpression getStringExpression();

  @Nullable
  CrystalSymbolStringExpression getSymbolStringExpression();

  @Nullable
  CrystalTupleLiteral getTupleLiteral();

  @Nullable
  CrystalTypeArguments getTypeArguments();

  @Nullable
  CrystalTypeReceiverExpression getTypeReceiverExpression();

  @NotNull
  List<CrystalTypeReference> getTypeReferenceList();

  @Nullable
  CrystalTypeofExpression getTypeofExpression();

  @Nullable
  CrystalUninitializedExpression getUninitializedExpression();

  @Nullable
  CrystalUnlessStatement getUnlessStatement();

  @Nullable
  CrystalUntilStatement getUntilStatement();

  @Nullable
  CrystalVariableReference getVariableReference();

  @Nullable
  CrystalWhileStatement getWhileStatement();

  @Nullable
  CrystalYieldExpression getYieldExpression();

}
