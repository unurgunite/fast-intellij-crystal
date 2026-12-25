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

  @NotNull
  List<CrystalAsmExpression> getAsmExpressionList();

  @NotNull
  List<CrystalAssignment> getAssignmentList();

  @NotNull
  List<CrystalBareCommandExpression> getBareCommandExpressionList();

  @NotNull
  List<CrystalBeginStatement> getBeginStatementList();

  @NotNull
  List<CrystalBreakExpression> getBreakExpressionList();

  @NotNull
  List<CrystalCaseStatement> getCaseStatementList();

  @NotNull
  List<CrystalClassVarAccess> getClassVarAccessList();

  @NotNull
  List<CrystalCommandExpression> getCommandExpressionList();

  @NotNull
  List<CrystalDotCallAccess> getDotCallAccessList();

  @NotNull
  List<CrystalEscapedMacroStatement> getEscapedMacroStatementList();

  @NotNull
  List<CrystalExpression> getExpressionList();

  @Nullable
  CrystalGroupedExpression getGroupedExpression();

  @Nullable
  CrystalHashLiteral getHashLiteral();

  @NotNull
  List<CrystalHeredocLiteral> getHeredocLiteralList();

  @NotNull
  List<CrystalIfStatement> getIfStatementList();

  @NotNull
  List<CrystalImplicitObjectCall> getImplicitObjectCallList();

  @NotNull
  List<CrystalInstanceSizeofExpression> getInstanceSizeofExpressionList();

  @NotNull
  List<CrystalInstanceVarAccess> getInstanceVarAccessList();

  @Nullable
  CrystalMacroArrayTail getMacroArrayTail();

  @NotNull
  List<CrystalMacroControl> getMacroControlList();

  @NotNull
  List<CrystalMacroInterpolation> getMacroInterpolationList();

  @NotNull
  List<CrystalMethodCallExpression> getMethodCallExpressionList();

  @NotNull
  List<CrystalNamespaceAccess> getNamespaceAccessList();

  @NotNull
  List<CrystalNextExpression> getNextExpressionList();

  @NotNull
  List<CrystalOffsetofExpression> getOffsetofExpressionList();

  @NotNull
  List<CrystalPercentLiteral> getPercentLiteralList();

  @NotNull
  List<CrystalPointerofExpression> getPointerofExpressionList();

  @Nullable
  CrystalProcLiteral getProcLiteral();

  @NotNull
  List<CrystalRegexExpression> getRegexExpressionList();

  @NotNull
  List<CrystalReturnExpression> getReturnExpressionList();

  @NotNull
  List<CrystalSelectStatement> getSelectStatementList();

  @NotNull
  List<CrystalSizeofExpression> getSizeofExpressionList();

  @NotNull
  List<CrystalStringExpression> getStringExpressionList();

  @NotNull
  List<CrystalSymbolStringExpression> getSymbolStringExpressionList();

  @Nullable
  CrystalTupleLiteral getTupleLiteral();

  @Nullable
  CrystalTypeArguments getTypeArguments();

  @Nullable
  CrystalTypeReceiverExpression getTypeReceiverExpression();

  @NotNull
  List<CrystalTypeReference> getTypeReferenceList();

  @NotNull
  List<CrystalTypeofExpression> getTypeofExpressionList();

  @NotNull
  List<CrystalUninitializedExpression> getUninitializedExpressionList();

  @NotNull
  List<CrystalUnlessStatement> getUnlessStatementList();

  @NotNull
  List<CrystalUntilStatement> getUntilStatementList();

  @NotNull
  List<CrystalVariableReference> getVariableReferenceList();

  @NotNull
  List<CrystalWhileStatement> getWhileStatementList();

  @NotNull
  List<CrystalYieldExpression> getYieldExpressionList();

}
