// This is a generated file. Not intended for manual editing.
package io.github.unurgunite.crystal.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CrystalStatement extends PsiElement {

  @Nullable
  CrystalAssignment getAssignment();

  @Nullable
  CrystalBareCommandExpression getBareCommandExpression();

  @Nullable
  CrystalBareCommandSpaceFirst getBareCommandSpaceFirst();

  @Nullable
  CrystalBeginStatement getBeginStatement();

  @Nullable
  CrystalBreakStatement getBreakStatement();

  @Nullable
  CrystalConstantAssignment getConstantAssignment();

  @Nullable
  CrystalDotSpaceStatement getDotSpaceStatement();

  @Nullable
  CrystalEscapedMacroStatement getEscapedMacroStatement();

  @Nullable
  CrystalExpressionStatement getExpressionStatement();

  @Nullable
  CrystalExtendStatement getExtendStatement();

  @Nullable
  CrystalForStatement getForStatement();

  @NotNull
  List<CrystalHeredocDeferredBody> getHeredocDeferredBodyList();

  @Nullable
  CrystalIfStatement getIfStatement();

  @Nullable
  CrystalIncludeStatement getIncludeStatement();

  @Nullable
  CrystalMacroControl getMacroControl();

  @Nullable
  CrystalMacroDefinition getMacroDefinition();

  @Nullable
  CrystalMacroDefinitionOpen getMacroDefinitionOpen();

  @Nullable
  CrystalMethodDefinition getMethodDefinition();

  @Nullable
  CrystalMultiAssignment getMultiAssignment();

  @Nullable
  CrystalNextStatement getNextStatement();

  @Nullable
  CrystalPropertyDeclaration getPropertyDeclaration();

  @Nullable
  CrystalPropertyMacro getPropertyMacro();

  @Nullable
  CrystalRequireStatement getRequireStatement();

  @Nullable
  CrystalReturnStatement getReturnStatement();

  @Nullable
  CrystalSelectStatement getSelectStatement();

  @Nullable
  CrystalUnlessStatement getUnlessStatement();

  @Nullable
  CrystalUntilStatement getUntilStatement();

  @Nullable
  CrystalWhileStatement getWhileStatement();

  @Nullable
  CrystalWithYieldStatement getWithYieldStatement();

  @Nullable
  CrystalYieldStatement getYieldStatement();

}
