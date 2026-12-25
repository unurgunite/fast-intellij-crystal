// This is a generated file. Not intended for manual editing.
package io.github.unurgunite.crystal.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CrystalPropertyMacro extends PsiElement {

  @Nullable
  CrystalBlock getBlock();

  @NotNull
  List<CrystalExpression> getExpressionList();

  @NotNull
  List<CrystalMacroInterpolation> getMacroInterpolationList();

  @NotNull
  List<CrystalTypeReference> getTypeReferenceList();

}
