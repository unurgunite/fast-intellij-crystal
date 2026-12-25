// This is a generated file. Not intended for manual editing.
package io.github.unurgunite.crystal.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CrystalYieldStatement extends PsiElement {

  @NotNull
  List<CrystalArgument> getArgumentList();

  @Nullable
  CrystalBareArgumentList getBareArgumentList();

  @Nullable
  CrystalExpression getExpression();

  @NotNull
  List<CrystalMacroControl> getMacroControlList();

  @Nullable
  CrystalPostfixModifier getPostfixModifier();

}
