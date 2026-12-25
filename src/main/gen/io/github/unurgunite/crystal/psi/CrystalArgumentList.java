// This is a generated file. Not intended for manual editing.
package io.github.unurgunite.crystal.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CrystalArgumentList extends PsiElement {

  @NotNull
  List<CrystalArgument> getArgumentList();

  @NotNull
  List<CrystalHeredocDeferredBody> getHeredocDeferredBodyList();

  @NotNull
  List<CrystalMacroControl> getMacroControlList();

  @NotNull
  List<CrystalMacroInterpolation> getMacroInterpolationList();

}
