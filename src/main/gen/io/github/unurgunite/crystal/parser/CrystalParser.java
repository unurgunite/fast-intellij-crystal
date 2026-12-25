// This is a generated file. Not intended for manual editing.
package io.github.unurgunite.crystal.parser;

import com.intellij.lang.PsiBuilder;
import com.intellij.lang.PsiBuilder.Marker;
import static io.github.unurgunite.crystal.psi.CrystalTypes.*;
import static io.github.unurgunite.crystal.parser.CrystalParserUtil.*;
import com.intellij.psi.tree.IElementType;
import com.intellij.lang.ASTNode;
import com.intellij.psi.tree.TokenSet;
import com.intellij.lang.PsiParser;
import com.intellij.lang.LightPsiParser;

@SuppressWarnings({"SimplifiableIfStatement", "UnusedAssignment"})
public class CrystalParser implements PsiParser, LightPsiParser {

  public ASTNode parse(IElementType root_, PsiBuilder builder_) {
    parseLight(root_, builder_);
    return builder_.getTreeBuilt();
  }

  public void parseLight(IElementType root_, PsiBuilder builder_) {
    boolean result_;
    builder_ = adapt_builder_(root_, builder_, this, null);
    Marker marker_ = enter_section_(builder_, 0, _COLLAPSE_, null);
    result_ = parse_root_(root_, builder_);
    exit_section_(builder_, 0, marker_, root_, result_, true, TRUE_CONDITION);
  }

  protected boolean parse_root_(IElementType root_, PsiBuilder builder_) {
    return parse_root_(root_, builder_, 0);
  }

  static boolean parse_root_(IElementType root_, PsiBuilder builder_, int level_) {
    return crystalFile(builder_, level_ + 1);
  }

  /* ********************************************************** */
  // NEWLINE*
  static boolean NLS(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "NLS")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!consumeToken(builder_, NEWLINE)) break;
      if (!empty_element_parsed_guard_(builder_, "NLS", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // ABSTRACT DEF method_name [LPAREN NLS parameter_list NLS RPAREN] [COLON type_reference] [FORALL CONSTANT (COMMA CONSTANT)*]
  public static boolean abstract_method_definition(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "abstract_method_definition")) return false;
    if (!nextTokenIs(builder_, ABSTRACT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, ABSTRACT, DEF);
    result_ = result_ && method_name(builder_, level_ + 1);
    result_ = result_ && abstract_method_definition_3(builder_, level_ + 1);
    result_ = result_ && abstract_method_definition_4(builder_, level_ + 1);
    result_ = result_ && abstract_method_definition_5(builder_, level_ + 1);
    exit_section_(builder_, marker_, ABSTRACT_METHOD_DEFINITION, result_);
    return result_;
  }

  // [LPAREN NLS parameter_list NLS RPAREN]
  private static boolean abstract_method_definition_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "abstract_method_definition_3")) return false;
    abstract_method_definition_3_0(builder_, level_ + 1);
    return true;
  }

  // LPAREN NLS parameter_list NLS RPAREN
  private static boolean abstract_method_definition_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "abstract_method_definition_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && parameter_list(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [COLON type_reference]
  private static boolean abstract_method_definition_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "abstract_method_definition_4")) return false;
    abstract_method_definition_4_0(builder_, level_ + 1);
    return true;
  }

  // COLON type_reference
  private static boolean abstract_method_definition_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "abstract_method_definition_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [FORALL CONSTANT (COMMA CONSTANT)*]
  private static boolean abstract_method_definition_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "abstract_method_definition_5")) return false;
    abstract_method_definition_5_0(builder_, level_ + 1);
    return true;
  }

  // FORALL CONSTANT (COMMA CONSTANT)*
  private static boolean abstract_method_definition_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "abstract_method_definition_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, FORALL, CONSTANT);
    result_ = result_ && abstract_method_definition_5_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA CONSTANT)*
  private static boolean abstract_method_definition_5_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "abstract_method_definition_5_0_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!abstract_method_definition_5_0_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "abstract_method_definition_5_0_2", pos_)) break;
    }
    return true;
  }

  // COMMA CONSTANT
  private static boolean abstract_method_definition_5_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "abstract_method_definition_5_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, COMMA, CONSTANT);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // multiplicative_expression ((PLUS | MINUS | WRAP_PLUS | WRAP_MINUS) NLS multiplicative_expression)*
  static boolean additive_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "additive_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = multiplicative_expression(builder_, level_ + 1);
    result_ = result_ && additive_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ((PLUS | MINUS | WRAP_PLUS | WRAP_MINUS) NLS multiplicative_expression)*
  private static boolean additive_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "additive_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!additive_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "additive_expression_1", pos_)) break;
    }
    return true;
  }

  // (PLUS | MINUS | WRAP_PLUS | WRAP_MINUS) NLS multiplicative_expression
  private static boolean additive_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "additive_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = additive_expression_1_0_0(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && multiplicative_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // PLUS | MINUS | WRAP_PLUS | WRAP_MINUS
  private static boolean additive_expression_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "additive_expression_1_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, PLUS);
    if (!result_) result_ = consumeToken(builder_, MINUS);
    if (!result_) result_ = consumeToken(builder_, WRAP_PLUS);
    if (!result_) result_ = consumeToken(builder_, WRAP_MINUS);
    return result_;
  }

  /* ********************************************************** */
  // ALIAS type_name ASSIGN type_reference (COMMA NLS type_reference)* [ARROW NLS type_reference]
  public static boolean alias_definition(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "alias_definition")) return false;
    if (!nextTokenIs(builder_, ALIAS)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, ALIAS_DEFINITION, null);
    result_ = consumeToken(builder_, ALIAS);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, type_name(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, consumeToken(builder_, ASSIGN)) && result_;
    result_ = pinned_ && report_error_(builder_, type_reference(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, alias_definition_4(builder_, level_ + 1)) && result_;
    result_ = pinned_ && alias_definition_5(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // (COMMA NLS type_reference)*
  private static boolean alias_definition_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "alias_definition_4")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!alias_definition_4_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "alias_definition_4", pos_)) break;
    }
    return true;
  }

  // COMMA NLS type_reference
  private static boolean alias_definition_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "alias_definition_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [ARROW NLS type_reference]
  private static boolean alias_definition_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "alias_definition_5")) return false;
    alias_definition_5_0(builder_, level_ + 1);
    return true;
  }

  // ARROW NLS type_reference
  private static boolean alias_definition_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "alias_definition_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ARROW);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // variable (AND_AND_ASSIGN | OR_OR_ASSIGN) NLS expression
  static boolean and_assign_argument(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "and_assign_argument")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = variable(builder_, level_ + 1);
    result_ = result_ && and_assign_argument_1(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // AND_AND_ASSIGN | OR_OR_ASSIGN
  private static boolean and_assign_argument_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "and_assign_argument_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, AND_AND_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, OR_OR_ASSIGN);
    return result_;
  }

  /* ********************************************************** */
  // shift_expression (AMPERSAND NLS shift_expression)*
  static boolean and_bitwise_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "and_bitwise_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = shift_expression(builder_, level_ + 1);
    result_ = result_ && and_bitwise_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (AMPERSAND NLS shift_expression)*
  private static boolean and_bitwise_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "and_bitwise_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!and_bitwise_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "and_bitwise_expression_1", pos_)) break;
    }
    return true;
  }

  // AMPERSAND NLS shift_expression
  private static boolean and_bitwise_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "and_bitwise_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, AMPERSAND);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && shift_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // not_expression (AND_AND NLS not_expression)*
  static boolean and_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "and_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = not_expression(builder_, level_ + 1);
    result_ = result_ && and_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (AND_AND NLS not_expression)*
  private static boolean and_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "and_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!and_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "and_expression_1", pos_)) break;
    }
    return true;
  }

  // AND_AND NLS not_expression
  private static boolean and_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "and_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, AND_AND);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && not_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // ANNOTATION type_name (NEWLINE | SEMICOLON)* END
  public static boolean annotation_definition(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "annotation_definition")) return false;
    if (!nextTokenIs(builder_, ANNOTATION)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, ANNOTATION_DEFINITION, null);
    result_ = consumeToken(builder_, ANNOTATION);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, type_name(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, annotation_definition_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, END) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // (NEWLINE | SEMICOLON)*
  private static boolean annotation_definition_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "annotation_definition_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!annotation_definition_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "annotation_definition_2", pos_)) break;
    }
    return true;
  }

  // NEWLINE | SEMICOLON
  private static boolean annotation_definition_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "annotation_definition_2_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    return result_;
  }

  /* ********************************************************** */
  // AT LBRACKET type_path [LPAREN NLS argument_list NLS RPAREN] RBRACKET
  public static boolean annotation_usage(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "annotation_usage")) return false;
    if (!nextTokenIs(builder_, AT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, AT, LBRACKET);
    result_ = result_ && type_path(builder_, level_ + 1);
    result_ = result_ && annotation_usage_3(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACKET);
    exit_section_(builder_, marker_, ANNOTATION_USAGE, result_);
    return result_;
  }

  // [LPAREN NLS argument_list NLS RPAREN]
  private static boolean annotation_usage_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "annotation_usage_3")) return false;
    annotation_usage_3_0(builder_, level_ + 1);
    return true;
  }

  // LPAREN NLS argument_list NLS RPAREN
  private static boolean annotation_usage_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "annotation_usage_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && argument_list(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // STAR expression
  //            | SPLAT expression
  //            | DOUBLE_STAR expression
  //            // `&.` shorthand also takes bare trailing args (`&.should eq A::B`
  //            // — lint specs). `implicit_object_call`'s own `[bare_argument_list]`
  //            // is unreachable from here because `& ` commits as AMPERSAND+expression,
  //            // so the callee tolerates the list itself.
  //            | AMPERSAND expression [bare_argument_list]
  //            | OUT (IDENTIFIER | instance_var_access)
  //            | named_argument
  //            | and_assign_argument
  //            | assign_argument
  //            | bracket_type_label
  //            | macro_control
  //            | expression
  public static boolean argument(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _COLLAPSE_, ARGUMENT, "<argument>");
    result_ = argument_0(builder_, level_ + 1);
    if (!result_) result_ = argument_1(builder_, level_ + 1);
    if (!result_) result_ = argument_2(builder_, level_ + 1);
    if (!result_) result_ = argument_3(builder_, level_ + 1);
    if (!result_) result_ = argument_4(builder_, level_ + 1);
    if (!result_) result_ = named_argument(builder_, level_ + 1);
    if (!result_) result_ = and_assign_argument(builder_, level_ + 1);
    if (!result_) result_ = assign_argument(builder_, level_ + 1);
    if (!result_) result_ = bracket_type_label(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // STAR expression
  private static boolean argument_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STAR);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // SPLAT expression
  private static boolean argument_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, SPLAT);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // DOUBLE_STAR expression
  private static boolean argument_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOUBLE_STAR);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // AMPERSAND expression [bare_argument_list]
  private static boolean argument_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, AMPERSAND);
    result_ = result_ && expression(builder_, level_ + 1);
    result_ = result_ && argument_3_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [bare_argument_list]
  private static boolean argument_3_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_3_2")) return false;
    bare_argument_list(builder_, level_ + 1);
    return true;
  }

  // OUT (IDENTIFIER | instance_var_access)
  private static boolean argument_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, OUT);
    result_ = result_ && argument_4_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER | instance_var_access
  private static boolean argument_4_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_4_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = instance_var_access(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // (macro_arg_splice | argument | macro_control) (NLS COMMA NLS heredoc_deferred_body* NLS (macro_arg_splice | argument | macro_control) | NLS heredoc_deferred_body | NLS &(MACRO_INTERPOLATION_BEGIN) (argument | macro_interpolation | macro_control))* [NLS COMMA]
  public static boolean argument_list(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, ARGUMENT_LIST, "<argument list>");
    result_ = argument_list_0(builder_, level_ + 1);
    result_ = result_ && argument_list_1(builder_, level_ + 1);
    result_ = result_ && argument_list_2(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // macro_arg_splice | argument | macro_control
  private static boolean argument_list_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list_0")) return false;
    boolean result_;
    result_ = macro_arg_splice(builder_, level_ + 1);
    if (!result_) result_ = argument(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    return result_;
  }

  // (NLS COMMA NLS heredoc_deferred_body* NLS (macro_arg_splice | argument | macro_control) | NLS heredoc_deferred_body | NLS &(MACRO_INTERPOLATION_BEGIN) (argument | macro_interpolation | macro_control))*
  private static boolean argument_list_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!argument_list_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "argument_list_1", pos_)) break;
    }
    return true;
  }

  // NLS COMMA NLS heredoc_deferred_body* NLS (macro_arg_splice | argument | macro_control) | NLS heredoc_deferred_body | NLS &(MACRO_INTERPOLATION_BEGIN) (argument | macro_interpolation | macro_control)
  private static boolean argument_list_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = argument_list_1_0_0(builder_, level_ + 1);
    if (!result_) result_ = argument_list_1_0_1(builder_, level_ + 1);
    if (!result_) result_ = argument_list_1_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS COMMA NLS heredoc_deferred_body* NLS (macro_arg_splice | argument | macro_control)
  private static boolean argument_list_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list_1_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && argument_list_1_0_0_3(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && argument_list_1_0_0_5(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // heredoc_deferred_body*
  private static boolean argument_list_1_0_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list_1_0_0_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!heredoc_deferred_body(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "argument_list_1_0_0_3", pos_)) break;
    }
    return true;
  }

  // macro_arg_splice | argument | macro_control
  private static boolean argument_list_1_0_0_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list_1_0_0_5")) return false;
    boolean result_;
    result_ = macro_arg_splice(builder_, level_ + 1);
    if (!result_) result_ = argument(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    return result_;
  }

  // NLS heredoc_deferred_body
  private static boolean argument_list_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list_1_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && heredoc_deferred_body(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS &(MACRO_INTERPOLATION_BEGIN) (argument | macro_interpolation | macro_control)
  private static boolean argument_list_1_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list_1_0_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && argument_list_1_0_2_1(builder_, level_ + 1);
    result_ = result_ && argument_list_1_0_2_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &(MACRO_INTERPOLATION_BEGIN)
  private static boolean argument_list_1_0_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list_1_0_2_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = consumeToken(builder_, MACRO_INTERPOLATION_BEGIN);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // argument | macro_interpolation | macro_control
  private static boolean argument_list_1_0_2_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list_1_0_2_2")) return false;
    boolean result_;
    result_ = argument(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    return result_;
  }

  // [NLS COMMA]
  private static boolean argument_list_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list_2")) return false;
    argument_list_2_0(builder_, level_ + 1);
    return true;
  }

  // NLS COMMA
  private static boolean argument_list_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // &MACRO_CONTROL_BEGIN (macro_control | argument | macro_control_token | COMMA | NEWLINE)+
  static boolean argument_list_macro(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list_macro")) return false;
    if (!nextTokenIs(builder_, MACRO_CONTROL_BEGIN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = argument_list_macro_0(builder_, level_ + 1);
    result_ = result_ && argument_list_macro_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &MACRO_CONTROL_BEGIN
  private static boolean argument_list_macro_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list_macro_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = consumeToken(builder_, MACRO_CONTROL_BEGIN);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (macro_control | argument | macro_control_token | COMMA | NEWLINE)+
  private static boolean argument_list_macro_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list_macro_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = argument_list_macro_1_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!argument_list_macro_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "argument_list_macro_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // macro_control | argument | macro_control_token | COMMA | NEWLINE
  private static boolean argument_list_macro_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "argument_list_macro_1_0")) return false;
    boolean result_;
    result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = argument(builder_, level_ + 1);
    if (!result_) result_ = macro_control_token(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, COMMA);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    return result_;
  }

  /* ********************************************************** */
  // LBRACKET NLS [expression_list] NLS heredoc_deferred_body* NLS RBRACKET [OF type_reference array_of_tail?] heredoc_deferred_body*
  //                 | LBRACKET NLS bare_arg_name COLON type_reference (NLS COMMA NLS bare_arg_name COLON type_reference)* [NLS COMMA] NLS RBRACKET
  public static boolean array_literal(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_literal")) return false;
    if (!nextTokenIs(builder_, LBRACKET)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = array_literal_0(builder_, level_ + 1);
    if (!result_) result_ = array_literal_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, ARRAY_LITERAL, result_);
    return result_;
  }

  // LBRACKET NLS [expression_list] NLS heredoc_deferred_body* NLS RBRACKET [OF type_reference array_of_tail?] heredoc_deferred_body*
  private static boolean array_literal_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_literal_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACKET);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && array_literal_0_2(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && array_literal_0_4(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACKET);
    result_ = result_ && array_literal_0_7(builder_, level_ + 1);
    result_ = result_ && array_literal_0_8(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [expression_list]
  private static boolean array_literal_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_literal_0_2")) return false;
    expression_list(builder_, level_ + 1);
    return true;
  }

  // heredoc_deferred_body*
  private static boolean array_literal_0_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_literal_0_4")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!heredoc_deferred_body(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "array_literal_0_4", pos_)) break;
    }
    return true;
  }

  // [OF type_reference array_of_tail?]
  private static boolean array_literal_0_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_literal_0_7")) return false;
    array_literal_0_7_0(builder_, level_ + 1);
    return true;
  }

  // OF type_reference array_of_tail?
  private static boolean array_literal_0_7_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_literal_0_7_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, OF);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && array_literal_0_7_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // array_of_tail?
  private static boolean array_literal_0_7_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_literal_0_7_0_2")) return false;
    array_of_tail(builder_, level_ + 1);
    return true;
  }

  // heredoc_deferred_body*
  private static boolean array_literal_0_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_literal_0_8")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!heredoc_deferred_body(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "array_literal_0_8", pos_)) break;
    }
    return true;
  }

  // LBRACKET NLS bare_arg_name COLON type_reference (NLS COMMA NLS bare_arg_name COLON type_reference)* [NLS COMMA] NLS RBRACKET
  private static boolean array_literal_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_literal_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACKET);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_arg_name(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && array_literal_1_5(builder_, level_ + 1);
    result_ = result_ && array_literal_1_6(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACKET);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS COMMA NLS bare_arg_name COLON type_reference)*
  private static boolean array_literal_1_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_literal_1_5")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!array_literal_1_5_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "array_literal_1_5", pos_)) break;
    }
    return true;
  }

  // NLS COMMA NLS bare_arg_name COLON type_reference
  private static boolean array_literal_1_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_literal_1_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_arg_name(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [NLS COMMA]
  private static boolean array_literal_1_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_literal_1_6")) return false;
    array_literal_1_6_0(builder_, level_ + 1);
    return true;
  }

  // NLS COMMA
  private static boolean array_literal_1_6_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_literal_1_6_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (COMMA NLS type_union)+ ARROW [type_reference]
  public static boolean array_of_tail(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_of_tail")) return false;
    if (!nextTokenIs(builder_, COMMA)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = array_of_tail_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, ARROW);
    result_ = result_ && array_of_tail_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, ARRAY_OF_TAIL, result_);
    return result_;
  }

  // (COMMA NLS type_union)+
  private static boolean array_of_tail_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_of_tail_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = array_of_tail_0_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!array_of_tail_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "array_of_tail_0", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // COMMA NLS type_union
  private static boolean array_of_tail_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_of_tail_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_union(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [type_reference]
  private static boolean array_of_tail_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_of_tail_2")) return false;
    type_reference(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // string_expression (NLS COMMA NLS string_expression)*
  static boolean asm_clobber_list(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_clobber_list")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = string_expression(builder_, level_ + 1);
    result_ = result_ && asm_clobber_list_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS COMMA NLS string_expression)*
  private static boolean asm_clobber_list_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_clobber_list_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!asm_clobber_list_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "asm_clobber_list_1", pos_)) break;
    }
    return true;
  }

  // NLS COMMA NLS string_expression
  private static boolean asm_clobber_list_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_clobber_list_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && string_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // ASM LPAREN NLS string_expression NLS [asm_sections] NLS RPAREN
  public static boolean asm_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_expression")) return false;
    if (!nextTokenIs(builder_, ASM)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, ASM_EXPRESSION, null);
    result_ = consumeTokens(builder_, 1, ASM, LPAREN);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, NLS(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, string_expression(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, NLS(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, asm_expression_5(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, NLS(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, RPAREN) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [asm_sections]
  private static boolean asm_expression_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_expression_5")) return false;
    asm_sections(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // string_expression LPAREN expression RPAREN
  public static boolean asm_operand(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_operand")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, ASM_OPERAND, "<asm operand>");
    result_ = string_expression(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, LPAREN);
    result_ = result_ && expression(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // asm_operand (NLS COMMA NLS asm_operand)*
  static boolean asm_operand_list(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_operand_list")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = asm_operand(builder_, level_ + 1);
    result_ = result_ && asm_operand_list_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS COMMA NLS asm_operand)*
  private static boolean asm_operand_list_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_operand_list_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!asm_operand_list_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "asm_operand_list_1", pos_)) break;
    }
    return true;
  }

  // NLS COMMA NLS asm_operand
  private static boolean asm_operand_list_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_operand_list_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && asm_operand(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // string_expression (NLS COMMA NLS string_expression)*
  static boolean asm_option_list(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_option_list")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = string_expression(builder_, level_ + 1);
    result_ = result_ && asm_option_list_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS COMMA NLS string_expression)*
  private static boolean asm_option_list_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_option_list_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!asm_option_list_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "asm_option_list_1", pos_)) break;
    }
    return true;
  }

  // NLS COMMA NLS string_expression
  private static boolean asm_option_list_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_option_list_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && string_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // DOUBLE_COLON NLS COLON NLS [asm_clobber_list] [NLS COLON NLS [asm_option_list]]
  //                        | DOUBLE_COLON NLS [asm_operand_list] [NLS COLON NLS [asm_clobber_list] [NLS COLON NLS [asm_option_list]]]
  //                        | COLON NLS [asm_operand_list] NLS DOUBLE_COLON NLS [asm_clobber_list] [NLS COLON NLS [asm_option_list]]
  //                        | COLON NLS [asm_operand_list] [NLS COLON NLS [asm_operand_list] [NLS COLON NLS [asm_clobber_list] [NLS COLON NLS [asm_option_list]]]]
  static boolean asm_sections(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections")) return false;
    if (!nextTokenIs(builder_, "", COLON, DOUBLE_COLON)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = asm_sections_0(builder_, level_ + 1);
    if (!result_) result_ = asm_sections_1(builder_, level_ + 1);
    if (!result_) result_ = asm_sections_2(builder_, level_ + 1);
    if (!result_) result_ = asm_sections_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // DOUBLE_COLON NLS COLON NLS [asm_clobber_list] [NLS COLON NLS [asm_option_list]]
  private static boolean asm_sections_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOUBLE_COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && asm_sections_0_4(builder_, level_ + 1);
    result_ = result_ && asm_sections_0_5(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [asm_clobber_list]
  private static boolean asm_sections_0_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_0_4")) return false;
    asm_clobber_list(builder_, level_ + 1);
    return true;
  }

  // [NLS COLON NLS [asm_option_list]]
  private static boolean asm_sections_0_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_0_5")) return false;
    asm_sections_0_5_0(builder_, level_ + 1);
    return true;
  }

  // NLS COLON NLS [asm_option_list]
  private static boolean asm_sections_0_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_0_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && asm_sections_0_5_0_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [asm_option_list]
  private static boolean asm_sections_0_5_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_0_5_0_3")) return false;
    asm_option_list(builder_, level_ + 1);
    return true;
  }

  // DOUBLE_COLON NLS [asm_operand_list] [NLS COLON NLS [asm_clobber_list] [NLS COLON NLS [asm_option_list]]]
  private static boolean asm_sections_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOUBLE_COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && asm_sections_1_2(builder_, level_ + 1);
    result_ = result_ && asm_sections_1_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [asm_operand_list]
  private static boolean asm_sections_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_1_2")) return false;
    asm_operand_list(builder_, level_ + 1);
    return true;
  }

  // [NLS COLON NLS [asm_clobber_list] [NLS COLON NLS [asm_option_list]]]
  private static boolean asm_sections_1_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_1_3")) return false;
    asm_sections_1_3_0(builder_, level_ + 1);
    return true;
  }

  // NLS COLON NLS [asm_clobber_list] [NLS COLON NLS [asm_option_list]]
  private static boolean asm_sections_1_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_1_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && asm_sections_1_3_0_3(builder_, level_ + 1);
    result_ = result_ && asm_sections_1_3_0_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [asm_clobber_list]
  private static boolean asm_sections_1_3_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_1_3_0_3")) return false;
    asm_clobber_list(builder_, level_ + 1);
    return true;
  }

  // [NLS COLON NLS [asm_option_list]]
  private static boolean asm_sections_1_3_0_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_1_3_0_4")) return false;
    asm_sections_1_3_0_4_0(builder_, level_ + 1);
    return true;
  }

  // NLS COLON NLS [asm_option_list]
  private static boolean asm_sections_1_3_0_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_1_3_0_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && asm_sections_1_3_0_4_0_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [asm_option_list]
  private static boolean asm_sections_1_3_0_4_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_1_3_0_4_0_3")) return false;
    asm_option_list(builder_, level_ + 1);
    return true;
  }

  // COLON NLS [asm_operand_list] NLS DOUBLE_COLON NLS [asm_clobber_list] [NLS COLON NLS [asm_option_list]]
  private static boolean asm_sections_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && asm_sections_2_2(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DOUBLE_COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && asm_sections_2_6(builder_, level_ + 1);
    result_ = result_ && asm_sections_2_7(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [asm_operand_list]
  private static boolean asm_sections_2_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_2_2")) return false;
    asm_operand_list(builder_, level_ + 1);
    return true;
  }

  // [asm_clobber_list]
  private static boolean asm_sections_2_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_2_6")) return false;
    asm_clobber_list(builder_, level_ + 1);
    return true;
  }

  // [NLS COLON NLS [asm_option_list]]
  private static boolean asm_sections_2_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_2_7")) return false;
    asm_sections_2_7_0(builder_, level_ + 1);
    return true;
  }

  // NLS COLON NLS [asm_option_list]
  private static boolean asm_sections_2_7_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_2_7_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && asm_sections_2_7_0_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [asm_option_list]
  private static boolean asm_sections_2_7_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_2_7_0_3")) return false;
    asm_option_list(builder_, level_ + 1);
    return true;
  }

  // COLON NLS [asm_operand_list] [NLS COLON NLS [asm_operand_list] [NLS COLON NLS [asm_clobber_list] [NLS COLON NLS [asm_option_list]]]]
  private static boolean asm_sections_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && asm_sections_3_2(builder_, level_ + 1);
    result_ = result_ && asm_sections_3_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [asm_operand_list]
  private static boolean asm_sections_3_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_3_2")) return false;
    asm_operand_list(builder_, level_ + 1);
    return true;
  }

  // [NLS COLON NLS [asm_operand_list] [NLS COLON NLS [asm_clobber_list] [NLS COLON NLS [asm_option_list]]]]
  private static boolean asm_sections_3_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_3_3")) return false;
    asm_sections_3_3_0(builder_, level_ + 1);
    return true;
  }

  // NLS COLON NLS [asm_operand_list] [NLS COLON NLS [asm_clobber_list] [NLS COLON NLS [asm_option_list]]]
  private static boolean asm_sections_3_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_3_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && asm_sections_3_3_0_3(builder_, level_ + 1);
    result_ = result_ && asm_sections_3_3_0_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [asm_operand_list]
  private static boolean asm_sections_3_3_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_3_3_0_3")) return false;
    asm_operand_list(builder_, level_ + 1);
    return true;
  }

  // [NLS COLON NLS [asm_clobber_list] [NLS COLON NLS [asm_option_list]]]
  private static boolean asm_sections_3_3_0_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_3_3_0_4")) return false;
    asm_sections_3_3_0_4_0(builder_, level_ + 1);
    return true;
  }

  // NLS COLON NLS [asm_clobber_list] [NLS COLON NLS [asm_option_list]]
  private static boolean asm_sections_3_3_0_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_3_3_0_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && asm_sections_3_3_0_4_0_3(builder_, level_ + 1);
    result_ = result_ && asm_sections_3_3_0_4_0_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [asm_clobber_list]
  private static boolean asm_sections_3_3_0_4_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_3_3_0_4_0_3")) return false;
    asm_clobber_list(builder_, level_ + 1);
    return true;
  }

  // [NLS COLON NLS [asm_option_list]]
  private static boolean asm_sections_3_3_0_4_0_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_3_3_0_4_0_4")) return false;
    asm_sections_3_3_0_4_0_4_0(builder_, level_ + 1);
    return true;
  }

  // NLS COLON NLS [asm_option_list]
  private static boolean asm_sections_3_3_0_4_0_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_3_3_0_4_0_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && asm_sections_3_3_0_4_0_4_0_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [asm_option_list]
  private static boolean asm_sections_3_3_0_4_0_4_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "asm_sections_3_3_0_4_0_4_0_3")) return false;
    asm_option_list(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // variable assign_op NLS? expression
  static boolean assign_argument(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assign_argument")) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = variable(builder_, level_ + 1);
    result_ = result_ && assign_op(builder_, level_ + 1);
    pinned_ = result_; // pin = 2
    result_ = result_ && report_error_(builder_, assign_argument_2(builder_, level_ + 1));
    result_ = pinned_ && expression(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // NLS?
  private static boolean assign_argument_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assign_argument_2")) return false;
    NLS(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // ASSIGN | PLUS_ASSIGN | MINUS_ASSIGN | STAR_ASSIGN | SLASH_ASSIGN
  //                     | OR_OR_ASSIGN | AND_AND_ASSIGN | CARET_ASSIGN | PERCENT_ASSIGN
  //                     | AMPERSAND_ASSIGN | PIPE_ASSIGN | DOUBLE_STAR_ASSIGN | DOUBLE_SLASH_ASSIGN
  //                     | LSHIFT_ASSIGN | RSHIFT_ASSIGN
  //                     | WRAP_PLUS_ASSIGN | WRAP_MINUS_ASSIGN | WRAP_STAR_ASSIGN | WRAP_DOUBLE_STAR_ASSIGN
  static boolean assign_op(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assign_op")) return false;
    boolean result_;
    result_ = consumeToken(builder_, ASSIGN);
    if (!result_) result_ = consumeToken(builder_, PLUS_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, MINUS_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, STAR_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, SLASH_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, OR_OR_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, AND_AND_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, CARET_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, PERCENT_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, AMPERSAND_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, PIPE_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_SLASH_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, LSHIFT_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, RSHIFT_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, WRAP_PLUS_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, WRAP_MINUS_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, WRAP_STAR_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, WRAP_DOUBLE_STAR_ASSIGN);
    return result_;
  }

  /* ********************************************************** */
  // CONSTANT (dot_call_access | namespace_access | LBRACKET NLS [range_argument_list] RBRACKET [QUESTION])+
  //                           | (SELF | instance_var_access | class_var_access | GLOBAL_VAR | IDENTIFIER | OUT) (dot_call_access | LBRACKET NLS [range_argument_list] RBRACKET [QUESTION])+
  static boolean assignable_call(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_call")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = assignable_call_0(builder_, level_ + 1);
    if (!result_) result_ = assignable_call_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // CONSTANT (dot_call_access | namespace_access | LBRACKET NLS [range_argument_list] RBRACKET [QUESTION])+
  private static boolean assignable_call_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_call_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, CONSTANT);
    result_ = result_ && assignable_call_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (dot_call_access | namespace_access | LBRACKET NLS [range_argument_list] RBRACKET [QUESTION])+
  private static boolean assignable_call_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_call_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = assignable_call_0_1_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!assignable_call_0_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "assignable_call_0_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // dot_call_access | namespace_access | LBRACKET NLS [range_argument_list] RBRACKET [QUESTION]
  private static boolean assignable_call_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_call_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = dot_call_access(builder_, level_ + 1);
    if (!result_) result_ = namespace_access(builder_, level_ + 1);
    if (!result_) result_ = assignable_call_0_1_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // LBRACKET NLS [range_argument_list] RBRACKET [QUESTION]
  private static boolean assignable_call_0_1_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_call_0_1_0_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACKET);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && assignable_call_0_1_0_2_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACKET);
    result_ = result_ && assignable_call_0_1_0_2_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [range_argument_list]
  private static boolean assignable_call_0_1_0_2_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_call_0_1_0_2_2")) return false;
    range_argument_list(builder_, level_ + 1);
    return true;
  }

  // [QUESTION]
  private static boolean assignable_call_0_1_0_2_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_call_0_1_0_2_4")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // (SELF | instance_var_access | class_var_access | GLOBAL_VAR | IDENTIFIER | OUT) (dot_call_access | LBRACKET NLS [range_argument_list] RBRACKET [QUESTION])+
  private static boolean assignable_call_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_call_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = assignable_call_1_0(builder_, level_ + 1);
    result_ = result_ && assignable_call_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // SELF | instance_var_access | class_var_access | GLOBAL_VAR | IDENTIFIER | OUT
  private static boolean assignable_call_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_call_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, SELF);
    if (!result_) result_ = instance_var_access(builder_, level_ + 1);
    if (!result_) result_ = class_var_access(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, GLOBAL_VAR);
    if (!result_) result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, OUT);
    return result_;
  }

  // (dot_call_access | LBRACKET NLS [range_argument_list] RBRACKET [QUESTION])+
  private static boolean assignable_call_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_call_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = assignable_call_1_1_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!assignable_call_1_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "assignable_call_1_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // dot_call_access | LBRACKET NLS [range_argument_list] RBRACKET [QUESTION]
  private static boolean assignable_call_1_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_call_1_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = dot_call_access(builder_, level_ + 1);
    if (!result_) result_ = assignable_call_1_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // LBRACKET NLS [range_argument_list] RBRACKET [QUESTION]
  private static boolean assignable_call_1_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_call_1_1_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACKET);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && assignable_call_1_1_0_1_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACKET);
    result_ = result_ && assignable_call_1_1_0_1_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [range_argument_list]
  private static boolean assignable_call_1_1_0_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_call_1_1_0_1_2")) return false;
    range_argument_list(builder_, level_ + 1);
    return true;
  }

  // [QUESTION]
  private static boolean assignable_call_1_1_0_1_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_call_1_1_0_1_4")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  /* ********************************************************** */
  // (SELF | instance_var_access | class_var_access | GLOBAL_VAR | CONSTANT | IDENTIFIER | OUT) (DOT (IDENTIFIER | CONSTANT | keyword_as_method | INSTANCE_VAR | CLASS_VAR) | namespace_access | LBRACKET NLS [range_argument_list] RBRACKET [QUESTION])
  static boolean assignable_head(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_head")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = assignable_head_0(builder_, level_ + 1);
    result_ = result_ && assignable_head_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // SELF | instance_var_access | class_var_access | GLOBAL_VAR | CONSTANT | IDENTIFIER | OUT
  private static boolean assignable_head_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_head_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, SELF);
    if (!result_) result_ = instance_var_access(builder_, level_ + 1);
    if (!result_) result_ = class_var_access(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, GLOBAL_VAR);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, OUT);
    return result_;
  }

  // DOT (IDENTIFIER | CONSTANT | keyword_as_method | INSTANCE_VAR | CLASS_VAR) | namespace_access | LBRACKET NLS [range_argument_list] RBRACKET [QUESTION]
  private static boolean assignable_head_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_head_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = assignable_head_1_0(builder_, level_ + 1);
    if (!result_) result_ = namespace_access(builder_, level_ + 1);
    if (!result_) result_ = assignable_head_1_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // DOT (IDENTIFIER | CONSTANT | keyword_as_method | INSTANCE_VAR | CLASS_VAR)
  private static boolean assignable_head_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_head_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOT);
    result_ = result_ && assignable_head_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER | CONSTANT | keyword_as_method | INSTANCE_VAR | CLASS_VAR
  private static boolean assignable_head_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_head_1_0_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = keyword_as_method(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, INSTANCE_VAR);
    if (!result_) result_ = consumeToken(builder_, CLASS_VAR);
    return result_;
  }

  // LBRACKET NLS [range_argument_list] RBRACKET [QUESTION]
  private static boolean assignable_head_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_head_1_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACKET);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && assignable_head_1_2_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACKET);
    result_ = result_ && assignable_head_1_2_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [range_argument_list]
  private static boolean assignable_head_1_2_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_head_1_2_2")) return false;
    range_argument_list(builder_, level_ + 1);
    return true;
  }

  // [QUESTION]
  private static boolean assignable_head_1_2_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignable_head_1_2_4")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  /* ********************************************************** */
  // assignable_head DOT (IDENTIFIER | CONSTANT | keyword_as_method | INSTANCE_VAR | CLASS_VAR) (dot_call_access | namespace_access)* assign_op NLS? (assignment | dot_space_statement | expression) [postfix_modifier]
  //              | assignable_call assign_op NLS? (assignment | dot_space_statement | expression) [postfix_modifier]
  //              // Grouped-postfix receiver (`(stack - size).as(Int32*).value = type_id`
  //              // — instructions.cr `code:` hash entry): grouped_expression IS in
  //              // postfix_expression's primary tower, but the plain assignable
  //              // alternatives above can't start with it (PEG commits on the
  //              // receiver alternatives first and the group never matches). The
  //              // leading-`(` is disjoint from plain receivers (fail-fast), so
  //              // plain `a.b = v` keeps its shape — goldens confirm. The tail is
  //              // the shared chained form (DOT name + more DOTs + assign_op) so
  //              // `(a).b.c = v` chains work too. NOTE: optional trailing [block]
  //              // is NOT here — `foo.bar do end = x` is nonsense.
  //              | grouped_expression (dot_call_access | namespace_access)+ assign_op NLS? (assignment | dot_space_statement | expression) [postfix_modifier]
  //              | variable assign_op NLS? (assignment | dot_space_statement | expression) [postfix_modifier]
  public static boolean assignment(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _COLLAPSE_, ASSIGNMENT, "<assignment>");
    result_ = assignment_0(builder_, level_ + 1);
    if (!result_) result_ = assignment_1(builder_, level_ + 1);
    if (!result_) result_ = assignment_2(builder_, level_ + 1);
    if (!result_) result_ = assignment_3(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // assignable_head DOT (IDENTIFIER | CONSTANT | keyword_as_method | INSTANCE_VAR | CLASS_VAR) (dot_call_access | namespace_access)* assign_op NLS? (assignment | dot_space_statement | expression) [postfix_modifier]
  private static boolean assignment_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = assignable_head(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DOT);
    result_ = result_ && assignment_0_2(builder_, level_ + 1);
    result_ = result_ && assignment_0_3(builder_, level_ + 1);
    result_ = result_ && assign_op(builder_, level_ + 1);
    result_ = result_ && assignment_0_5(builder_, level_ + 1);
    result_ = result_ && assignment_0_6(builder_, level_ + 1);
    result_ = result_ && assignment_0_7(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER | CONSTANT | keyword_as_method | INSTANCE_VAR | CLASS_VAR
  private static boolean assignment_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_0_2")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = keyword_as_method(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, INSTANCE_VAR);
    if (!result_) result_ = consumeToken(builder_, CLASS_VAR);
    return result_;
  }

  // (dot_call_access | namespace_access)*
  private static boolean assignment_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_0_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!assignment_0_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "assignment_0_3", pos_)) break;
    }
    return true;
  }

  // dot_call_access | namespace_access
  private static boolean assignment_0_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_0_3_0")) return false;
    boolean result_;
    result_ = dot_call_access(builder_, level_ + 1);
    if (!result_) result_ = namespace_access(builder_, level_ + 1);
    return result_;
  }

  // NLS?
  private static boolean assignment_0_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_0_5")) return false;
    NLS(builder_, level_ + 1);
    return true;
  }

  // assignment | dot_space_statement | expression
  private static boolean assignment_0_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_0_6")) return false;
    boolean result_;
    result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = dot_space_statement(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  // [postfix_modifier]
  private static boolean assignment_0_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_0_7")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  // assignable_call assign_op NLS? (assignment | dot_space_statement | expression) [postfix_modifier]
  private static boolean assignment_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = assignable_call(builder_, level_ + 1);
    result_ = result_ && assign_op(builder_, level_ + 1);
    result_ = result_ && assignment_1_2(builder_, level_ + 1);
    result_ = result_ && assignment_1_3(builder_, level_ + 1);
    result_ = result_ && assignment_1_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS?
  private static boolean assignment_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_1_2")) return false;
    NLS(builder_, level_ + 1);
    return true;
  }

  // assignment | dot_space_statement | expression
  private static boolean assignment_1_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_1_3")) return false;
    boolean result_;
    result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = dot_space_statement(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  // [postfix_modifier]
  private static boolean assignment_1_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_1_4")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  // grouped_expression (dot_call_access | namespace_access)+ assign_op NLS? (assignment | dot_space_statement | expression) [postfix_modifier]
  private static boolean assignment_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = grouped_expression(builder_, level_ + 1);
    result_ = result_ && assignment_2_1(builder_, level_ + 1);
    result_ = result_ && assign_op(builder_, level_ + 1);
    result_ = result_ && assignment_2_3(builder_, level_ + 1);
    result_ = result_ && assignment_2_4(builder_, level_ + 1);
    result_ = result_ && assignment_2_5(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (dot_call_access | namespace_access)+
  private static boolean assignment_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_2_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = assignment_2_1_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!assignment_2_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "assignment_2_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // dot_call_access | namespace_access
  private static boolean assignment_2_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_2_1_0")) return false;
    boolean result_;
    result_ = dot_call_access(builder_, level_ + 1);
    if (!result_) result_ = namespace_access(builder_, level_ + 1);
    return result_;
  }

  // NLS?
  private static boolean assignment_2_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_2_3")) return false;
    NLS(builder_, level_ + 1);
    return true;
  }

  // assignment | dot_space_statement | expression
  private static boolean assignment_2_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_2_4")) return false;
    boolean result_;
    result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = dot_space_statement(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  // [postfix_modifier]
  private static boolean assignment_2_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_2_5")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  // variable assign_op NLS? (assignment | dot_space_statement | expression) [postfix_modifier]
  private static boolean assignment_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = variable(builder_, level_ + 1);
    result_ = result_ && assign_op(builder_, level_ + 1);
    result_ = result_ && assignment_3_2(builder_, level_ + 1);
    result_ = result_ && assignment_3_3(builder_, level_ + 1);
    result_ = result_ && assignment_3_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS?
  private static boolean assignment_3_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_3_2")) return false;
    NLS(builder_, level_ + 1);
    return true;
  }

  // assignment | dot_space_statement | expression
  private static boolean assignment_3_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_3_3")) return false;
    boolean result_;
    result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = dot_space_statement(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  // [postfix_modifier]
  private static boolean assignment_3_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "assignment_3_4")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // bare_multiplicative_expression ((PLUS | MINUS | WRAP_PLUS | WRAP_MINUS) NLS bare_multiplicative_expression)*
  static boolean bare_additive_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_additive_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_multiplicative_expression(builder_, level_ + 1);
    result_ = result_ && bare_additive_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ((PLUS | MINUS | WRAP_PLUS | WRAP_MINUS) NLS bare_multiplicative_expression)*
  private static boolean bare_additive_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_additive_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_additive_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_additive_expression_1", pos_)) break;
    }
    return true;
  }

  // (PLUS | MINUS | WRAP_PLUS | WRAP_MINUS) NLS bare_multiplicative_expression
  private static boolean bare_additive_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_additive_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_additive_expression_1_0_0(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_multiplicative_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // PLUS | MINUS | WRAP_PLUS | WRAP_MINUS
  private static boolean bare_additive_expression_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_additive_expression_1_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, PLUS);
    if (!result_) result_ = consumeToken(builder_, MINUS);
    if (!result_) result_ = consumeToken(builder_, WRAP_PLUS);
    if (!result_) result_ = consumeToken(builder_, WRAP_MINUS);
    return result_;
  }

  /* ********************************************************** */
  // bare_shift_expression (AMPERSAND NLS bare_shift_expression)*
  static boolean bare_and_bitwise_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_and_bitwise_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_shift_expression(builder_, level_ + 1);
    result_ = result_ && bare_and_bitwise_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (AMPERSAND NLS bare_shift_expression)*
  private static boolean bare_and_bitwise_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_and_bitwise_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_and_bitwise_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_and_bitwise_expression_1", pos_)) break;
    }
    return true;
  }

  // AMPERSAND NLS bare_shift_expression
  private static boolean bare_and_bitwise_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_and_bitwise_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, AMPERSAND);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_shift_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // bare_not_expression (AND_AND NLS bare_not_expression)*
  static boolean bare_and_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_and_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_not_expression(builder_, level_ + 1);
    result_ = result_ && bare_and_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (AND_AND NLS bare_not_expression)*
  private static boolean bare_and_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_and_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_and_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_and_expression_1", pos_)) break;
    }
    return true;
  }

  // AND_AND NLS bare_not_expression
  private static boolean bare_and_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_and_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, AND_AND);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_not_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // IDENTIFIER | keyword_as_record_field | string_expression
  static boolean bare_arg_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_arg_name")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = keyword_as_record_field(builder_, level_ + 1);
    if (!result_) result_ = string_expression(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // named_bare_argument
  //                 | STAR bare_expression
  //                 | SPLAT bare_expression
  //                 | DOUBLE_STAR bare_expression
  //                 | AMPERSAND bare_expression
  //                 | macro_control
  //                 // OUT-prefix BEFORE bare_expression: `foo(out x)` must match the
  //                 // prefix form — bare_expression would otherwise consume lone `out`
  //                 // (OUT is in variable_reference) and orphan `x` with no backtrack.
  //                  | OUT (IDENTIFIER | instance_var_access)
  //                  | and_assign_argument
  //                  | assign_argument
  //                  // Typed brace literal (`::HTTP::Headers{"k" => v}`): must win
  //                  // over the leading-`::` path arm whose LBRACE terminator would
  //                  // stop before the brace and orphan the hash/tuple as a statement.
  //                  | named_type_brace (hash_literal | tuple_literal) bare_postfix_op*
  //                  // Leading-`::` positional value (`it ::HTTP::Status do`,
  //                  // `foo ::A::B, x`): the bare tower has no leading-`::` primary
  //                  // (see the NOTE below), so it needs its own arm. Guarded by a
  //                  // terminator after the path so it can never steal the
  //                  // `CONSTANT::...` tail of a bare callee (`IO::Memory.new` —
  //                  // the regression the NOTE documents; there `.` follows).
  //                  | namespace_access (namespace_access)* &(COMMA | NEWLINE | DO | LBRACE | RBRACKET | RPAREN)
  //                  // Leading-`::` value that is a CALL on a constant
  //                  // (`new ::HTTP::Request.new method, path`,
  //                  // `raise ::DB::MappingException.new(msg)`): the plain path arm
  //                  // above stops before the dot. Terminator-guarded so it cannot
  //                  // steal a `CONSTANT::...` callee tail.
  //                  | namespace_access (namespace_access)* dot_call_access &(COMMA | NEWLINE | DO | LBRACE | RBRACKET | RPAREN | SEMICOLON)
  //                  // Leading-`::` value that is an INDEX on a constant
  //                  // (`File.open ::Path[dir, file], "w" do |r|` — the bare tower
  //                  // stops before `[`): same terminator guard as the arms above.
  //                  | namespace_access (namespace_access)* LBRACKET NLS [range_argument_list] [assign_op NLS expression] RBRACKET [QUESTION] &(COMMA | NEWLINE | DO | LBRACE | RBRACKET | RPAREN | SEMICOLON)
  //                  // Nilable type as a bare argument (`should eq String?`,
  //                  // `.get Bool?`, `foo A::B?`): the bare tower has no `?`
  //                  // tail, so `B` parses and the `?` is left dangling. The
  //                  // terminator set is the bare-argument boundary — the same
  //                  // shape `primary_expression` already accepts.
  //                  | (CONSTANT | namespace_access) (DOUBLE_COLON (CONSTANT | macro_interpolation) | namespace_access)* (type_arguments | named_tuple_type_args)? QUESTION
  //                  | bare_expression
  public static boolean bare_argument(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, BARE_ARGUMENT, "<bare argument>");
    result_ = named_bare_argument(builder_, level_ + 1);
    if (!result_) result_ = bare_argument_1(builder_, level_ + 1);
    if (!result_) result_ = bare_argument_2(builder_, level_ + 1);
    if (!result_) result_ = bare_argument_3(builder_, level_ + 1);
    if (!result_) result_ = bare_argument_4(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = bare_argument_6(builder_, level_ + 1);
    if (!result_) result_ = and_assign_argument(builder_, level_ + 1);
    if (!result_) result_ = assign_argument(builder_, level_ + 1);
    if (!result_) result_ = bare_argument_9(builder_, level_ + 1);
    if (!result_) result_ = bare_argument_10(builder_, level_ + 1);
    if (!result_) result_ = bare_argument_11(builder_, level_ + 1);
    if (!result_) result_ = bare_argument_12(builder_, level_ + 1);
    if (!result_) result_ = bare_argument_13(builder_, level_ + 1);
    if (!result_) result_ = bare_expression(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // STAR bare_expression
  private static boolean bare_argument_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STAR);
    result_ = result_ && bare_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // SPLAT bare_expression
  private static boolean bare_argument_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, SPLAT);
    result_ = result_ && bare_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // DOUBLE_STAR bare_expression
  private static boolean bare_argument_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOUBLE_STAR);
    result_ = result_ && bare_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // AMPERSAND bare_expression
  private static boolean bare_argument_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, AMPERSAND);
    result_ = result_ && bare_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // OUT (IDENTIFIER | instance_var_access)
  private static boolean bare_argument_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_6")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, OUT);
    result_ = result_ && bare_argument_6_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER | instance_var_access
  private static boolean bare_argument_6_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_6_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = instance_var_access(builder_, level_ + 1);
    return result_;
  }

  // named_type_brace (hash_literal | tuple_literal) bare_postfix_op*
  private static boolean bare_argument_9(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_9")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = named_type_brace(builder_, level_ + 1);
    result_ = result_ && bare_argument_9_1(builder_, level_ + 1);
    result_ = result_ && bare_argument_9_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // hash_literal | tuple_literal
  private static boolean bare_argument_9_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_9_1")) return false;
    boolean result_;
    result_ = hash_literal(builder_, level_ + 1);
    if (!result_) result_ = tuple_literal(builder_, level_ + 1);
    return result_;
  }

  // bare_postfix_op*
  private static boolean bare_argument_9_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_9_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_postfix_op(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_argument_9_2", pos_)) break;
    }
    return true;
  }

  // namespace_access (namespace_access)* &(COMMA | NEWLINE | DO | LBRACE | RBRACKET | RPAREN)
  private static boolean bare_argument_10(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_10")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = namespace_access(builder_, level_ + 1);
    result_ = result_ && bare_argument_10_1(builder_, level_ + 1);
    result_ = result_ && bare_argument_10_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (namespace_access)*
  private static boolean bare_argument_10_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_10_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_argument_10_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_argument_10_1", pos_)) break;
    }
    return true;
  }

  // (namespace_access)
  private static boolean bare_argument_10_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_10_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = namespace_access(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &(COMMA | NEWLINE | DO | LBRACE | RBRACKET | RPAREN)
  private static boolean bare_argument_10_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_10_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = bare_argument_10_2_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // COMMA | NEWLINE | DO | LBRACE | RBRACKET | RPAREN
  private static boolean bare_argument_10_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_10_2_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, COMMA);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, DO);
    if (!result_) result_ = consumeToken(builder_, LBRACE);
    if (!result_) result_ = consumeToken(builder_, RBRACKET);
    if (!result_) result_ = consumeToken(builder_, RPAREN);
    return result_;
  }

  // namespace_access (namespace_access)* dot_call_access &(COMMA | NEWLINE | DO | LBRACE | RBRACKET | RPAREN | SEMICOLON)
  private static boolean bare_argument_11(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_11")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = namespace_access(builder_, level_ + 1);
    result_ = result_ && bare_argument_11_1(builder_, level_ + 1);
    result_ = result_ && dot_call_access(builder_, level_ + 1);
    result_ = result_ && bare_argument_11_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (namespace_access)*
  private static boolean bare_argument_11_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_11_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_argument_11_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_argument_11_1", pos_)) break;
    }
    return true;
  }

  // (namespace_access)
  private static boolean bare_argument_11_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_11_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = namespace_access(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &(COMMA | NEWLINE | DO | LBRACE | RBRACKET | RPAREN | SEMICOLON)
  private static boolean bare_argument_11_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_11_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = bare_argument_11_3_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // COMMA | NEWLINE | DO | LBRACE | RBRACKET | RPAREN | SEMICOLON
  private static boolean bare_argument_11_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_11_3_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, COMMA);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, DO);
    if (!result_) result_ = consumeToken(builder_, LBRACE);
    if (!result_) result_ = consumeToken(builder_, RBRACKET);
    if (!result_) result_ = consumeToken(builder_, RPAREN);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    return result_;
  }

  // namespace_access (namespace_access)* LBRACKET NLS [range_argument_list] [assign_op NLS expression] RBRACKET [QUESTION] &(COMMA | NEWLINE | DO | LBRACE | RBRACKET | RPAREN | SEMICOLON)
  private static boolean bare_argument_12(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_12")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = namespace_access(builder_, level_ + 1);
    result_ = result_ && bare_argument_12_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, LBRACKET);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_argument_12_4(builder_, level_ + 1);
    result_ = result_ && bare_argument_12_5(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACKET);
    result_ = result_ && bare_argument_12_7(builder_, level_ + 1);
    result_ = result_ && bare_argument_12_8(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (namespace_access)*
  private static boolean bare_argument_12_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_12_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_argument_12_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_argument_12_1", pos_)) break;
    }
    return true;
  }

  // (namespace_access)
  private static boolean bare_argument_12_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_12_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = namespace_access(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [range_argument_list]
  private static boolean bare_argument_12_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_12_4")) return false;
    range_argument_list(builder_, level_ + 1);
    return true;
  }

  // [assign_op NLS expression]
  private static boolean bare_argument_12_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_12_5")) return false;
    bare_argument_12_5_0(builder_, level_ + 1);
    return true;
  }

  // assign_op NLS expression
  private static boolean bare_argument_12_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_12_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = assign_op(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [QUESTION]
  private static boolean bare_argument_12_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_12_7")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // &(COMMA | NEWLINE | DO | LBRACE | RBRACKET | RPAREN | SEMICOLON)
  private static boolean bare_argument_12_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_12_8")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = bare_argument_12_8_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // COMMA | NEWLINE | DO | LBRACE | RBRACKET | RPAREN | SEMICOLON
  private static boolean bare_argument_12_8_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_12_8_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, COMMA);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, DO);
    if (!result_) result_ = consumeToken(builder_, LBRACE);
    if (!result_) result_ = consumeToken(builder_, RBRACKET);
    if (!result_) result_ = consumeToken(builder_, RPAREN);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    return result_;
  }

  // (CONSTANT | namespace_access) (DOUBLE_COLON (CONSTANT | macro_interpolation) | namespace_access)* (type_arguments | named_tuple_type_args)? QUESTION
  private static boolean bare_argument_13(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_13")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_argument_13_0(builder_, level_ + 1);
    result_ = result_ && bare_argument_13_1(builder_, level_ + 1);
    result_ = result_ && bare_argument_13_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, QUESTION);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // CONSTANT | namespace_access
  private static boolean bare_argument_13_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_13_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = namespace_access(builder_, level_ + 1);
    return result_;
  }

  // (DOUBLE_COLON (CONSTANT | macro_interpolation) | namespace_access)*
  private static boolean bare_argument_13_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_13_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_argument_13_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_argument_13_1", pos_)) break;
    }
    return true;
  }

  // DOUBLE_COLON (CONSTANT | macro_interpolation) | namespace_access
  private static boolean bare_argument_13_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_13_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_argument_13_1_0_0(builder_, level_ + 1);
    if (!result_) result_ = namespace_access(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // DOUBLE_COLON (CONSTANT | macro_interpolation)
  private static boolean bare_argument_13_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_13_1_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOUBLE_COLON);
    result_ = result_ && bare_argument_13_1_0_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // CONSTANT | macro_interpolation
  private static boolean bare_argument_13_1_0_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_13_1_0_0_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    return result_;
  }

  // (type_arguments | named_tuple_type_args)?
  private static boolean bare_argument_13_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_13_2")) return false;
    bare_argument_13_2_0(builder_, level_ + 1);
    return true;
  }

  // type_arguments | named_tuple_type_args
  private static boolean bare_argument_13_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_13_2_0")) return false;
    boolean result_;
    result_ = type_arguments(builder_, level_ + 1);
    if (!result_) result_ = named_tuple_type_args(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // bare_argument (NLS COMMA NLS bare_argument | NLS macro_control)*
  public static boolean bare_argument_list(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_list")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, BARE_ARGUMENT_LIST, "<bare argument list>");
    result_ = bare_argument(builder_, level_ + 1);
    result_ = result_ && bare_argument_list_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (NLS COMMA NLS bare_argument | NLS macro_control)*
  private static boolean bare_argument_list_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_list_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_argument_list_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_argument_list_1", pos_)) break;
    }
    return true;
  }

  // NLS COMMA NLS bare_argument | NLS macro_control
  private static boolean bare_argument_list_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_list_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_argument_list_1_0_0(builder_, level_ + 1);
    if (!result_) result_ = bare_argument_list_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS COMMA NLS bare_argument
  private static boolean bare_argument_list_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_list_1_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_argument(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS macro_control
  private static boolean bare_argument_list_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_argument_list_1_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && macro_control(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // [DOUBLE_COLON] (IDENTIFIER | SELECT | UNION) !COLON !LPAREN !DOT !LBRACKET !binary_op_lookahead !(YIELD !LPAREN) (!LBRACE bare_argument_list [block] | block) [(OR_OR | AND_AND) NLS expression] [postfix_modifier]
  //                           | [DOUBLE_COLON] CONSTANT !COLON !LPAREN !DOT !(DOUBLE_COLON (CONSTANT | macro_interpolation) qualified_path_rest (LPAREN | DOT | QUESTION | COMMA)) !LBRACKET !binary_op_lookahead !(YIELD !LPAREN) (!LBRACE bare_argument_list [block] | block) [(OR_OR | AND_AND) NLS expression] [postfix_modifier]
  //                           | (SUPER | PREVIOUS_DEF) !LPAREN (!LBRACE bare_argument_list [block] | block) [postfix_modifier]
  //                           // The block lives in macro_callee_call (block-only arm):
  //                           // a second [block] here would duplicate the slot.
  //                           | macro_callee_call [postfix_modifier]
  public static boolean bare_command_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, BARE_COMMAND_EXPRESSION, "<bare command expression>");
    result_ = bare_command_expression_0(builder_, level_ + 1);
    if (!result_) result_ = bare_command_expression_1(builder_, level_ + 1);
    if (!result_) result_ = bare_command_expression_2(builder_, level_ + 1);
    if (!result_) result_ = bare_command_expression_3(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // [DOUBLE_COLON] (IDENTIFIER | SELECT | UNION) !COLON !LPAREN !DOT !LBRACKET !binary_op_lookahead !(YIELD !LPAREN) (!LBRACE bare_argument_list [block] | block) [(OR_OR | AND_AND) NLS expression] [postfix_modifier]
  private static boolean bare_command_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_command_expression_0_0(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_0_1(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_0_2(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_0_3(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_0_4(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_0_5(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_0_6(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_0_7(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_0_8(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_0_9(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_0_10(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [DOUBLE_COLON]
  private static boolean bare_command_expression_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_0")) return false;
    consumeToken(builder_, DOUBLE_COLON);
    return true;
  }

  // IDENTIFIER | SELECT | UNION
  private static boolean bare_command_expression_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, SELECT);
    if (!result_) result_ = consumeToken(builder_, UNION);
    return result_;
  }

  // !COLON
  private static boolean bare_command_expression_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, COLON);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !LPAREN
  private static boolean bare_command_expression_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, LPAREN);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !DOT
  private static boolean bare_command_expression_0_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, DOT);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !LBRACKET
  private static boolean bare_command_expression_0_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_5")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, LBRACKET);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !binary_op_lookahead
  private static boolean bare_command_expression_0_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_6")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !binary_op_lookahead(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !(YIELD !LPAREN)
  private static boolean bare_command_expression_0_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_7")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !bare_command_expression_0_7_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // YIELD !LPAREN
  private static boolean bare_command_expression_0_7_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_7_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, YIELD);
    result_ = result_ && bare_command_expression_0_7_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !LPAREN
  private static boolean bare_command_expression_0_7_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_7_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, LPAREN);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !LBRACE bare_argument_list [block] | block
  private static boolean bare_command_expression_0_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_8")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_command_expression_0_8_0(builder_, level_ + 1);
    if (!result_) result_ = block(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !LBRACE bare_argument_list [block]
  private static boolean bare_command_expression_0_8_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_8_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_command_expression_0_8_0_0(builder_, level_ + 1);
    result_ = result_ && bare_argument_list(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_0_8_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !LBRACE
  private static boolean bare_command_expression_0_8_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_8_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, LBRACE);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // [block]
  private static boolean bare_command_expression_0_8_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_8_0_2")) return false;
    block(builder_, level_ + 1);
    return true;
  }

  // [(OR_OR | AND_AND) NLS expression]
  private static boolean bare_command_expression_0_9(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_9")) return false;
    bare_command_expression_0_9_0(builder_, level_ + 1);
    return true;
  }

  // (OR_OR | AND_AND) NLS expression
  private static boolean bare_command_expression_0_9_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_9_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_command_expression_0_9_0_0(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // OR_OR | AND_AND
  private static boolean bare_command_expression_0_9_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_9_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, OR_OR);
    if (!result_) result_ = consumeToken(builder_, AND_AND);
    return result_;
  }

  // [postfix_modifier]
  private static boolean bare_command_expression_0_10(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_0_10")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  // [DOUBLE_COLON] CONSTANT !COLON !LPAREN !DOT !(DOUBLE_COLON (CONSTANT | macro_interpolation) qualified_path_rest (LPAREN | DOT | QUESTION | COMMA)) !LBRACKET !binary_op_lookahead !(YIELD !LPAREN) (!LBRACE bare_argument_list [block] | block) [(OR_OR | AND_AND) NLS expression] [postfix_modifier]
  private static boolean bare_command_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_command_expression_1_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, CONSTANT);
    result_ = result_ && bare_command_expression_1_2(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_1_3(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_1_4(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_1_5(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_1_6(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_1_7(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_1_8(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_1_9(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_1_10(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_1_11(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [DOUBLE_COLON]
  private static boolean bare_command_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_0")) return false;
    consumeToken(builder_, DOUBLE_COLON);
    return true;
  }

  // !COLON
  private static boolean bare_command_expression_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, COLON);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !LPAREN
  private static boolean bare_command_expression_1_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, LPAREN);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !DOT
  private static boolean bare_command_expression_1_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, DOT);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !(DOUBLE_COLON (CONSTANT | macro_interpolation) qualified_path_rest (LPAREN | DOT | QUESTION | COMMA))
  private static boolean bare_command_expression_1_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_5")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !bare_command_expression_1_5_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // DOUBLE_COLON (CONSTANT | macro_interpolation) qualified_path_rest (LPAREN | DOT | QUESTION | COMMA)
  private static boolean bare_command_expression_1_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOUBLE_COLON);
    result_ = result_ && bare_command_expression_1_5_0_1(builder_, level_ + 1);
    result_ = result_ && qualified_path_rest(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_1_5_0_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // CONSTANT | macro_interpolation
  private static boolean bare_command_expression_1_5_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_5_0_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    return result_;
  }

  // LPAREN | DOT | QUESTION | COMMA
  private static boolean bare_command_expression_1_5_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_5_0_3")) return false;
    boolean result_;
    result_ = consumeToken(builder_, LPAREN);
    if (!result_) result_ = consumeToken(builder_, DOT);
    if (!result_) result_ = consumeToken(builder_, QUESTION);
    if (!result_) result_ = consumeToken(builder_, COMMA);
    return result_;
  }

  // !LBRACKET
  private static boolean bare_command_expression_1_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_6")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, LBRACKET);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !binary_op_lookahead
  private static boolean bare_command_expression_1_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_7")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !binary_op_lookahead(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !(YIELD !LPAREN)
  private static boolean bare_command_expression_1_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_8")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !bare_command_expression_1_8_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // YIELD !LPAREN
  private static boolean bare_command_expression_1_8_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_8_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, YIELD);
    result_ = result_ && bare_command_expression_1_8_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !LPAREN
  private static boolean bare_command_expression_1_8_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_8_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, LPAREN);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !LBRACE bare_argument_list [block] | block
  private static boolean bare_command_expression_1_9(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_9")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_command_expression_1_9_0(builder_, level_ + 1);
    if (!result_) result_ = block(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !LBRACE bare_argument_list [block]
  private static boolean bare_command_expression_1_9_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_9_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_command_expression_1_9_0_0(builder_, level_ + 1);
    result_ = result_ && bare_argument_list(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_1_9_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !LBRACE
  private static boolean bare_command_expression_1_9_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_9_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, LBRACE);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // [block]
  private static boolean bare_command_expression_1_9_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_9_0_2")) return false;
    block(builder_, level_ + 1);
    return true;
  }

  // [(OR_OR | AND_AND) NLS expression]
  private static boolean bare_command_expression_1_10(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_10")) return false;
    bare_command_expression_1_10_0(builder_, level_ + 1);
    return true;
  }

  // (OR_OR | AND_AND) NLS expression
  private static boolean bare_command_expression_1_10_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_10_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_command_expression_1_10_0_0(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // OR_OR | AND_AND
  private static boolean bare_command_expression_1_10_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_10_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, OR_OR);
    if (!result_) result_ = consumeToken(builder_, AND_AND);
    return result_;
  }

  // [postfix_modifier]
  private static boolean bare_command_expression_1_11(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_1_11")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  // (SUPER | PREVIOUS_DEF) !LPAREN (!LBRACE bare_argument_list [block] | block) [postfix_modifier]
  private static boolean bare_command_expression_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_command_expression_2_0(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_2_1(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_2_2(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_2_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // SUPER | PREVIOUS_DEF
  private static boolean bare_command_expression_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_2_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, SUPER);
    if (!result_) result_ = consumeToken(builder_, PREVIOUS_DEF);
    return result_;
  }

  // !LPAREN
  private static boolean bare_command_expression_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_2_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, LPAREN);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !LBRACE bare_argument_list [block] | block
  private static boolean bare_command_expression_2_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_2_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_command_expression_2_2_0(builder_, level_ + 1);
    if (!result_) result_ = block(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !LBRACE bare_argument_list [block]
  private static boolean bare_command_expression_2_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_2_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_command_expression_2_2_0_0(builder_, level_ + 1);
    result_ = result_ && bare_argument_list(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_2_2_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !LBRACE
  private static boolean bare_command_expression_2_2_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_2_2_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, LBRACE);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // [block]
  private static boolean bare_command_expression_2_2_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_2_2_0_2")) return false;
    block(builder_, level_ + 1);
    return true;
  }

  // [postfix_modifier]
  private static boolean bare_command_expression_2_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_2_3")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  // macro_callee_call [postfix_modifier]
  private static boolean bare_command_expression_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_callee_call(builder_, level_ + 1);
    result_ = result_ && bare_command_expression_3_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [postfix_modifier]
  private static boolean bare_command_expression_3_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_expression_3_1")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // [DOUBLE_COLON] (IDENTIFIER | CONSTANT | SELECT | UNION) !binary_op_lookahead bare_space_args [block] [postfix_modifier]
  public static boolean bare_command_space_first(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_space_first")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, BARE_COMMAND_SPACE_FIRST, "<bare command space first>");
    result_ = bare_command_space_first_0(builder_, level_ + 1);
    result_ = result_ && bare_command_space_first_1(builder_, level_ + 1);
    result_ = result_ && bare_command_space_first_2(builder_, level_ + 1);
    result_ = result_ && bare_space_args(builder_, level_ + 1);
    result_ = result_ && bare_command_space_first_4(builder_, level_ + 1);
    result_ = result_ && bare_command_space_first_5(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // [DOUBLE_COLON]
  private static boolean bare_command_space_first_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_space_first_0")) return false;
    consumeToken(builder_, DOUBLE_COLON);
    return true;
  }

  // IDENTIFIER | CONSTANT | SELECT | UNION
  private static boolean bare_command_space_first_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_space_first_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = consumeToken(builder_, SELECT);
    if (!result_) result_ = consumeToken(builder_, UNION);
    return result_;
  }

  // !binary_op_lookahead
  private static boolean bare_command_space_first_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_space_first_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !binary_op_lookahead(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // [block]
  private static boolean bare_command_space_first_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_space_first_4")) return false;
    block(builder_, level_ + 1);
    return true;
  }

  // [postfix_modifier]
  private static boolean bare_command_space_first_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_command_space_first_5")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // bare_range_expression ((EQ | NEQ | LT | GT | LTE | GTE | SPACESHIP | CASE_EQ | MATCH_OP) NLS bare_not_expression)*
  static boolean bare_comparison_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_comparison_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_range_expression(builder_, level_ + 1);
    result_ = result_ && bare_comparison_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ((EQ | NEQ | LT | GT | LTE | GTE | SPACESHIP | CASE_EQ | MATCH_OP) NLS bare_not_expression)*
  private static boolean bare_comparison_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_comparison_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_comparison_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_comparison_expression_1", pos_)) break;
    }
    return true;
  }

  // (EQ | NEQ | LT | GT | LTE | GTE | SPACESHIP | CASE_EQ | MATCH_OP) NLS bare_not_expression
  private static boolean bare_comparison_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_comparison_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_comparison_expression_1_0_0(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_not_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // EQ | NEQ | LT | GT | LTE | GTE | SPACESHIP | CASE_EQ | MATCH_OP
  private static boolean bare_comparison_expression_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_comparison_expression_1_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, EQ);
    if (!result_) result_ = consumeToken(builder_, NEQ);
    if (!result_) result_ = consumeToken(builder_, LT);
    if (!result_) result_ = consumeToken(builder_, GT);
    if (!result_) result_ = consumeToken(builder_, LTE);
    if (!result_) result_ = consumeToken(builder_, GTE);
    if (!result_) result_ = consumeToken(builder_, SPACESHIP);
    if (!result_) result_ = consumeToken(builder_, CASE_EQ);
    if (!result_) result_ = consumeToken(builder_, MATCH_OP);
    return result_;
  }

  /* ********************************************************** */
  // bare_or_expression [QUESTION NLS (assignment | bare_expression) NLS COLON NLS (assignment | bare_expression) &(RPAREN | COMMA | NEWLINE | SEMICOLON | RBRACKET | RBRACE | END | DO | IF | UNLESS | WHILE | UNTIL | RESCUE | THEN | ELSE | ELSIF | MACRO_INTERPOLATION_END | STRING_INTERPOLATION_END | endOfFile)]
  static boolean bare_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_or_expression(builder_, level_ + 1);
    result_ = result_ && bare_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [QUESTION NLS (assignment | bare_expression) NLS COLON NLS (assignment | bare_expression) &(RPAREN | COMMA | NEWLINE | SEMICOLON | RBRACKET | RBRACE | END | DO | IF | UNLESS | WHILE | UNTIL | RESCUE | THEN | ELSE | ELSIF | MACRO_INTERPOLATION_END | STRING_INTERPOLATION_END | endOfFile)]
  private static boolean bare_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_expression_1")) return false;
    bare_expression_1_0(builder_, level_ + 1);
    return true;
  }

  // QUESTION NLS (assignment | bare_expression) NLS COLON NLS (assignment | bare_expression) &(RPAREN | COMMA | NEWLINE | SEMICOLON | RBRACKET | RBRACE | END | DO | IF | UNLESS | WHILE | UNTIL | RESCUE | THEN | ELSE | ELSIF | MACRO_INTERPOLATION_END | STRING_INTERPOLATION_END | endOfFile)
  private static boolean bare_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, QUESTION);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_expression_1_0_2(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_expression_1_0_6(builder_, level_ + 1);
    result_ = result_ && bare_expression_1_0_7(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // assignment | bare_expression
  private static boolean bare_expression_1_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_expression_1_0_2")) return false;
    boolean result_;
    result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = bare_expression(builder_, level_ + 1);
    return result_;
  }

  // assignment | bare_expression
  private static boolean bare_expression_1_0_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_expression_1_0_6")) return false;
    boolean result_;
    result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = bare_expression(builder_, level_ + 1);
    return result_;
  }

  // &(RPAREN | COMMA | NEWLINE | SEMICOLON | RBRACKET | RBRACE | END | DO | IF | UNLESS | WHILE | UNTIL | RESCUE | THEN | ELSE | ELSIF | MACRO_INTERPOLATION_END | STRING_INTERPOLATION_END | endOfFile)
  private static boolean bare_expression_1_0_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_expression_1_0_7")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = bare_expression_1_0_7_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // RPAREN | COMMA | NEWLINE | SEMICOLON | RBRACKET | RBRACE | END | DO | IF | UNLESS | WHILE | UNTIL | RESCUE | THEN | ELSE | ELSIF | MACRO_INTERPOLATION_END | STRING_INTERPOLATION_END | endOfFile
  private static boolean bare_expression_1_0_7_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_expression_1_0_7_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, RPAREN);
    if (!result_) result_ = consumeToken(builder_, COMMA);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    if (!result_) result_ = consumeToken(builder_, RBRACKET);
    if (!result_) result_ = consumeToken(builder_, RBRACE);
    if (!result_) result_ = consumeToken(builder_, END);
    if (!result_) result_ = consumeToken(builder_, DO);
    if (!result_) result_ = consumeToken(builder_, IF);
    if (!result_) result_ = consumeToken(builder_, UNLESS);
    if (!result_) result_ = consumeToken(builder_, WHILE);
    if (!result_) result_ = consumeToken(builder_, UNTIL);
    if (!result_) result_ = consumeToken(builder_, RESCUE);
    if (!result_) result_ = consumeToken(builder_, THEN);
    if (!result_) result_ = consumeToken(builder_, ELSE);
    if (!result_) result_ = consumeToken(builder_, ELSIF);
    if (!result_) result_ = consumeToken(builder_, MACRO_INTERPOLATION_END);
    if (!result_) result_ = consumeToken(builder_, STRING_INTERPOLATION_END);
    if (!result_) result_ = parseEndOfFile(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // [DOUBLE_COLON] (IDENTIFIER | CONSTANT | UNION | RESPONDS_TO | IS_A | NIL_QUESTION) call_args
  public static boolean bare_method_call_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_method_call_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, BARE_METHOD_CALL_EXPRESSION, "<bare method call expression>");
    result_ = bare_method_call_expression_0(builder_, level_ + 1);
    result_ = result_ && bare_method_call_expression_1(builder_, level_ + 1);
    result_ = result_ && call_args(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // [DOUBLE_COLON]
  private static boolean bare_method_call_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_method_call_expression_0")) return false;
    consumeToken(builder_, DOUBLE_COLON);
    return true;
  }

  // IDENTIFIER | CONSTANT | UNION | RESPONDS_TO | IS_A | NIL_QUESTION
  private static boolean bare_method_call_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_method_call_expression_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = consumeToken(builder_, UNION);
    if (!result_) result_ = consumeToken(builder_, RESPONDS_TO);
    if (!result_) result_ = consumeToken(builder_, IS_A);
    if (!result_) result_ = consumeToken(builder_, NIL_QUESTION);
    return result_;
  }

  /* ********************************************************** */
  // bare_power_expression ((STAR | SLASH | DOUBLE_SLASH | PERCENT | WRAP_STAR) NLS bare_power_expression)*
  static boolean bare_multiplicative_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_multiplicative_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_power_expression(builder_, level_ + 1);
    result_ = result_ && bare_multiplicative_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ((STAR | SLASH | DOUBLE_SLASH | PERCENT | WRAP_STAR) NLS bare_power_expression)*
  private static boolean bare_multiplicative_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_multiplicative_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_multiplicative_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_multiplicative_expression_1", pos_)) break;
    }
    return true;
  }

  // (STAR | SLASH | DOUBLE_SLASH | PERCENT | WRAP_STAR) NLS bare_power_expression
  private static boolean bare_multiplicative_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_multiplicative_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_multiplicative_expression_1_0_0(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_power_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // STAR | SLASH | DOUBLE_SLASH | PERCENT | WRAP_STAR
  private static boolean bare_multiplicative_expression_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_multiplicative_expression_1_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, SLASH);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_SLASH);
    if (!result_) result_ = consumeToken(builder_, PERCENT);
    if (!result_) result_ = consumeToken(builder_, WRAP_STAR);
    return result_;
  }

  /* ********************************************************** */
  // BANG bare_not_expression | bare_comparison_expression
  static boolean bare_not_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_not_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_not_expression_0(builder_, level_ + 1);
    if (!result_) result_ = bare_comparison_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // BANG bare_not_expression
  private static boolean bare_not_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_not_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, BANG);
    result_ = result_ && bare_not_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // bare_xor_expression (PIPE NLS bare_xor_expression)*
  static boolean bare_or_bitwise_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_or_bitwise_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_xor_expression(builder_, level_ + 1);
    result_ = result_ && bare_or_bitwise_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (PIPE NLS bare_xor_expression)*
  private static boolean bare_or_bitwise_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_or_bitwise_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_or_bitwise_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_or_bitwise_expression_1", pos_)) break;
    }
    return true;
  }

  // PIPE NLS bare_xor_expression
  private static boolean bare_or_bitwise_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_or_bitwise_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, PIPE);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_xor_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // bare_and_expression (OR_OR NLS bare_and_expression)*
  static boolean bare_or_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_or_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_and_expression(builder_, level_ + 1);
    result_ = result_ && bare_or_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (OR_OR NLS bare_and_expression)*
  private static boolean bare_or_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_or_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_or_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_or_expression_1", pos_)) break;
    }
    return true;
  }

  // OR_OR NLS bare_and_expression
  private static boolean bare_or_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_or_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, OR_OR);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_and_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // bare_primary_expression bare_postfix_op*
  static boolean bare_postfix_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_postfix_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_primary_expression(builder_, level_ + 1);
    result_ = result_ && bare_postfix_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // bare_postfix_op*
  private static boolean bare_postfix_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_postfix_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_postfix_op(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_postfix_expression_1", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // NLS DOT (AS | AS_QUESTION | IS_A) LPAREN type_reference RPAREN
  //                          | NLS dot_call_access
  //                          | namespace_access
  //                          | LBRACKET NLS [range_argument_list] [assign_op NLS expression] NLS RBRACKET [QUESTION !(NLS expression COLON)] index_assign_suffix?
  static boolean bare_postfix_op(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_postfix_op")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_postfix_op_0(builder_, level_ + 1);
    if (!result_) result_ = bare_postfix_op_1(builder_, level_ + 1);
    if (!result_) result_ = namespace_access(builder_, level_ + 1);
    if (!result_) result_ = bare_postfix_op_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS DOT (AS | AS_QUESTION | IS_A) LPAREN type_reference RPAREN
  private static boolean bare_postfix_op_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_postfix_op_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DOT);
    result_ = result_ && bare_postfix_op_0_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, LPAREN);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // AS | AS_QUESTION | IS_A
  private static boolean bare_postfix_op_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_postfix_op_0_2")) return false;
    boolean result_;
    result_ = consumeToken(builder_, AS);
    if (!result_) result_ = consumeToken(builder_, AS_QUESTION);
    if (!result_) result_ = consumeToken(builder_, IS_A);
    return result_;
  }

  // NLS dot_call_access
  private static boolean bare_postfix_op_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_postfix_op_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && dot_call_access(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // LBRACKET NLS [range_argument_list] [assign_op NLS expression] NLS RBRACKET [QUESTION !(NLS expression COLON)] index_assign_suffix?
  private static boolean bare_postfix_op_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_postfix_op_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACKET);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_postfix_op_3_2(builder_, level_ + 1);
    result_ = result_ && bare_postfix_op_3_3(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACKET);
    result_ = result_ && bare_postfix_op_3_6(builder_, level_ + 1);
    result_ = result_ && bare_postfix_op_3_7(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [range_argument_list]
  private static boolean bare_postfix_op_3_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_postfix_op_3_2")) return false;
    range_argument_list(builder_, level_ + 1);
    return true;
  }

  // [assign_op NLS expression]
  private static boolean bare_postfix_op_3_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_postfix_op_3_3")) return false;
    bare_postfix_op_3_3_0(builder_, level_ + 1);
    return true;
  }

  // assign_op NLS expression
  private static boolean bare_postfix_op_3_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_postfix_op_3_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = assign_op(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [QUESTION !(NLS expression COLON)]
  private static boolean bare_postfix_op_3_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_postfix_op_3_6")) return false;
    bare_postfix_op_3_6_0(builder_, level_ + 1);
    return true;
  }

  // QUESTION !(NLS expression COLON)
  private static boolean bare_postfix_op_3_6_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_postfix_op_3_6_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, QUESTION);
    result_ = result_ && bare_postfix_op_3_6_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !(NLS expression COLON)
  private static boolean bare_postfix_op_3_6_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_postfix_op_3_6_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !bare_postfix_op_3_6_0_1_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // NLS expression COLON
  private static boolean bare_postfix_op_3_6_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_postfix_op_3_6_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // index_assign_suffix?
  private static boolean bare_postfix_op_3_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_postfix_op_3_7")) return false;
    index_assign_suffix(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // bare_unary_expression ((DOUBLE_STAR | WRAP_DOUBLE_STAR) NLS bare_unary_expression)*
  static boolean bare_power_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_power_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_unary_expression(builder_, level_ + 1);
    result_ = result_ && bare_power_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ((DOUBLE_STAR | WRAP_DOUBLE_STAR) NLS bare_unary_expression)*
  private static boolean bare_power_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_power_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_power_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_power_expression_1", pos_)) break;
    }
    return true;
  }

  // (DOUBLE_STAR | WRAP_DOUBLE_STAR) NLS bare_unary_expression
  private static boolean bare_power_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_power_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_power_expression_1_0_0(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_unary_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // DOUBLE_STAR | WRAP_DOUBLE_STAR
  private static boolean bare_power_expression_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_power_expression_1_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, DOUBLE_STAR);
    if (!result_) result_ = consumeToken(builder_, WRAP_DOUBLE_STAR);
    return result_;
  }

  /* ********************************************************** */
  // &(IDENTIFIER bare_expression (COMMA | COLON)) bare_command_expression
  //                                   | grouped_expression
  //                                   | type_receiver_expression
  //                                   | macro_array_tail
  //                                   | array_literal
  //                                   | hash_literal
  //                                   | tuple_literal
  //                                   | named_type_brace (hash_literal | tuple_literal) postfix_op*
  //                                   | proc_literal
  //                                   | bare_method_call_expression
  //                                   | implicit_object_call
  //                                   | regex_expression
  //                                   | literal
  //                                   | instance_var_access
  //                                   | class_var_access
  //                                   | variable_reference
  //                                   | typeof_expression
  //                                   | sizeof_expression
  //                                   | instance_sizeof_expression
  //                                   | pointerof_expression
  //                                   | offsetof_expression
  //                                   | uninitialized_expression
  //                                   | asm_expression
  //                                   | macro_interpolation
  //                                   | escaped_macro_statement
  //                                   | return_expression
  //                                   | break_expression
  //                                   | next_expression
  //                                   | yield_paren_expression
  //                                   | yield_bare_multiarg
  static boolean bare_primary_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_primary_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_primary_expression_0(builder_, level_ + 1);
    if (!result_) result_ = grouped_expression(builder_, level_ + 1);
    if (!result_) result_ = type_receiver_expression(builder_, level_ + 1);
    if (!result_) result_ = macro_array_tail(builder_, level_ + 1);
    if (!result_) result_ = array_literal(builder_, level_ + 1);
    if (!result_) result_ = hash_literal(builder_, level_ + 1);
    if (!result_) result_ = tuple_literal(builder_, level_ + 1);
    if (!result_) result_ = bare_primary_expression_7(builder_, level_ + 1);
    if (!result_) result_ = proc_literal(builder_, level_ + 1);
    if (!result_) result_ = bare_method_call_expression(builder_, level_ + 1);
    if (!result_) result_ = implicit_object_call(builder_, level_ + 1);
    if (!result_) result_ = regex_expression(builder_, level_ + 1);
    if (!result_) result_ = literal(builder_, level_ + 1);
    if (!result_) result_ = instance_var_access(builder_, level_ + 1);
    if (!result_) result_ = class_var_access(builder_, level_ + 1);
    if (!result_) result_ = variable_reference(builder_, level_ + 1);
    if (!result_) result_ = typeof_expression(builder_, level_ + 1);
    if (!result_) result_ = sizeof_expression(builder_, level_ + 1);
    if (!result_) result_ = instance_sizeof_expression(builder_, level_ + 1);
    if (!result_) result_ = pointerof_expression(builder_, level_ + 1);
    if (!result_) result_ = offsetof_expression(builder_, level_ + 1);
    if (!result_) result_ = uninitialized_expression(builder_, level_ + 1);
    if (!result_) result_ = asm_expression(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    if (!result_) result_ = escaped_macro_statement(builder_, level_ + 1);
    if (!result_) result_ = return_expression(builder_, level_ + 1);
    if (!result_) result_ = break_expression(builder_, level_ + 1);
    if (!result_) result_ = next_expression(builder_, level_ + 1);
    if (!result_) result_ = yield_paren_expression(builder_, level_ + 1);
    if (!result_) result_ = yield_bare_multiarg(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &(IDENTIFIER bare_expression (COMMA | COLON)) bare_command_expression
  private static boolean bare_primary_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_primary_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_primary_expression_0_0(builder_, level_ + 1);
    result_ = result_ && bare_command_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &(IDENTIFIER bare_expression (COMMA | COLON))
  private static boolean bare_primary_expression_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_primary_expression_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = bare_primary_expression_0_0_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // IDENTIFIER bare_expression (COMMA | COLON)
  private static boolean bare_primary_expression_0_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_primary_expression_0_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, IDENTIFIER);
    result_ = result_ && bare_expression(builder_, level_ + 1);
    result_ = result_ && bare_primary_expression_0_0_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // COMMA | COLON
  private static boolean bare_primary_expression_0_0_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_primary_expression_0_0_0_2")) return false;
    boolean result_;
    result_ = consumeToken(builder_, COMMA);
    if (!result_) result_ = consumeToken(builder_, COLON);
    return result_;
  }

  // named_type_brace (hash_literal | tuple_literal) postfix_op*
  private static boolean bare_primary_expression_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_primary_expression_7")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = named_type_brace(builder_, level_ + 1);
    result_ = result_ && bare_primary_expression_7_1(builder_, level_ + 1);
    result_ = result_ && bare_primary_expression_7_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // hash_literal | tuple_literal
  private static boolean bare_primary_expression_7_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_primary_expression_7_1")) return false;
    boolean result_;
    result_ = hash_literal(builder_, level_ + 1);
    if (!result_) result_ = tuple_literal(builder_, level_ + 1);
    return result_;
  }

  // postfix_op*
  private static boolean bare_primary_expression_7_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_primary_expression_7_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!postfix_op(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_primary_expression_7_2", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // [LPAREN] (IDENTIFIER | keyword_as_record_field | NEXT | SYMBOL_LITERAL | macro_interpolation) [COLON type_reference] [RPAREN] [ASSIGN expression]
  static boolean bare_property_arg(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_property_arg")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_property_arg_0(builder_, level_ + 1);
    result_ = result_ && bare_property_arg_1(builder_, level_ + 1);
    result_ = result_ && bare_property_arg_2(builder_, level_ + 1);
    result_ = result_ && bare_property_arg_3(builder_, level_ + 1);
    result_ = result_ && bare_property_arg_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [LPAREN]
  private static boolean bare_property_arg_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_property_arg_0")) return false;
    consumeToken(builder_, LPAREN);
    return true;
  }

  // IDENTIFIER | keyword_as_record_field | NEXT | SYMBOL_LITERAL | macro_interpolation
  private static boolean bare_property_arg_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_property_arg_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = keyword_as_record_field(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, NEXT);
    if (!result_) result_ = consumeToken(builder_, SYMBOL_LITERAL);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    return result_;
  }

  // [COLON type_reference]
  private static boolean bare_property_arg_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_property_arg_2")) return false;
    bare_property_arg_2_0(builder_, level_ + 1);
    return true;
  }

  // COLON type_reference
  private static boolean bare_property_arg_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_property_arg_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [RPAREN]
  private static boolean bare_property_arg_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_property_arg_3")) return false;
    consumeToken(builder_, RPAREN);
    return true;
  }

  // [ASSIGN expression]
  private static boolean bare_property_arg_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_property_arg_4")) return false;
    bare_property_arg_4_0(builder_, level_ + 1);
    return true;
  }

  // ASSIGN expression
  private static boolean bare_property_arg_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_property_arg_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ASSIGN);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // [bare_or_bitwise_expression] (DOTDOT | DOTDOTDOT) NLS [bare_or_bitwise_expression]
  //                                 | bare_or_bitwise_expression
  static boolean bare_range_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_range_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_range_expression_0(builder_, level_ + 1);
    if (!result_) result_ = bare_or_bitwise_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [bare_or_bitwise_expression] (DOTDOT | DOTDOTDOT) NLS [bare_or_bitwise_expression]
  private static boolean bare_range_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_range_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_range_expression_0_0(builder_, level_ + 1);
    result_ = result_ && bare_range_expression_0_1(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_range_expression_0_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [bare_or_bitwise_expression]
  private static boolean bare_range_expression_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_range_expression_0_0")) return false;
    bare_or_bitwise_expression(builder_, level_ + 1);
    return true;
  }

  // DOTDOT | DOTDOTDOT
  private static boolean bare_range_expression_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_range_expression_0_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, DOTDOT);
    if (!result_) result_ = consumeToken(builder_, DOTDOTDOT);
    return result_;
  }

  // [bare_or_bitwise_expression]
  private static boolean bare_range_expression_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_range_expression_0_3")) return false;
    bare_or_bitwise_expression(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // bare_additive_expression ((LSHIFT | RSHIFT) NLS bare_additive_expression)*
  static boolean bare_shift_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_shift_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_additive_expression(builder_, level_ + 1);
    result_ = result_ && bare_shift_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ((LSHIFT | RSHIFT) NLS bare_additive_expression)*
  private static boolean bare_shift_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_shift_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_shift_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_shift_expression_1", pos_)) break;
    }
    return true;
  }

  // (LSHIFT | RSHIFT) NLS bare_additive_expression
  private static boolean bare_shift_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_shift_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_shift_expression_1_0_0(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_additive_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // LSHIFT | RSHIFT
  private static boolean bare_shift_expression_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_shift_expression_1_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, LSHIFT);
    if (!result_) result_ = consumeToken(builder_, RSHIFT);
    return result_;
  }

  /* ********************************************************** */
  // &((grouped_expression | array_literal) bare_postfix_op* (COMMA | DO | LBRACE)) bare_argument_list
  static boolean bare_space_args(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_space_args")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_space_args_0(builder_, level_ + 1);
    result_ = result_ && bare_argument_list(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &((grouped_expression | array_literal) bare_postfix_op* (COMMA | DO | LBRACE))
  private static boolean bare_space_args_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_space_args_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = bare_space_args_0_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (grouped_expression | array_literal) bare_postfix_op* (COMMA | DO | LBRACE)
  private static boolean bare_space_args_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_space_args_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_space_args_0_0_0(builder_, level_ + 1);
    result_ = result_ && bare_space_args_0_0_1(builder_, level_ + 1);
    result_ = result_ && bare_space_args_0_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // grouped_expression | array_literal
  private static boolean bare_space_args_0_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_space_args_0_0_0")) return false;
    boolean result_;
    result_ = grouped_expression(builder_, level_ + 1);
    if (!result_) result_ = array_literal(builder_, level_ + 1);
    return result_;
  }

  // bare_postfix_op*
  private static boolean bare_space_args_0_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_space_args_0_0_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_postfix_op(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_space_args_0_0_1", pos_)) break;
    }
    return true;
  }

  // COMMA | DO | LBRACE
  private static boolean bare_space_args_0_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_space_args_0_0_2")) return false;
    boolean result_;
    result_ = consumeToken(builder_, COMMA);
    if (!result_) result_ = consumeToken(builder_, DO);
    if (!result_) result_ = consumeToken(builder_, LBRACE);
    return result_;
  }

  /* ********************************************************** */
  // STAR &(COMMA | RPAREN | NEWLINE)
  static boolean bare_splat_separator(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_splat_separator")) return false;
    if (!nextTokenIs(builder_, STAR)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STAR);
    result_ = result_ && bare_splat_separator_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &(COMMA | RPAREN | NEWLINE)
  private static boolean bare_splat_separator_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_splat_separator_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = bare_splat_separator_1_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // COMMA | RPAREN | NEWLINE
  private static boolean bare_splat_separator_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_splat_separator_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, COMMA);
    if (!result_) result_ = consumeToken(builder_, RPAREN);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    return result_;
  }

  /* ********************************************************** */
  // (PLUS | MINUS | UNARY_PLUS | UNARY_MINUS | TILDE | AMPERSAND | STAR | WRAP_NEG) bare_unary_expression
  //                                 | bare_postfix_expression
  static boolean bare_unary_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_unary_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_unary_expression_0(builder_, level_ + 1);
    if (!result_) result_ = bare_postfix_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (PLUS | MINUS | UNARY_PLUS | UNARY_MINUS | TILDE | AMPERSAND | STAR | WRAP_NEG) bare_unary_expression
  private static boolean bare_unary_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_unary_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_unary_expression_0_0(builder_, level_ + 1);
    result_ = result_ && bare_unary_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // PLUS | MINUS | UNARY_PLUS | UNARY_MINUS | TILDE | AMPERSAND | STAR | WRAP_NEG
  private static boolean bare_unary_expression_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_unary_expression_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, PLUS);
    if (!result_) result_ = consumeToken(builder_, MINUS);
    if (!result_) result_ = consumeToken(builder_, UNARY_PLUS);
    if (!result_) result_ = consumeToken(builder_, UNARY_MINUS);
    if (!result_) result_ = consumeToken(builder_, TILDE);
    if (!result_) result_ = consumeToken(builder_, AMPERSAND);
    if (!result_) result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, WRAP_NEG);
    return result_;
  }

  /* ********************************************************** */
  // bare_and_bitwise_expression (CARET NLS bare_and_bitwise_expression)*
  static boolean bare_xor_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_xor_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_and_bitwise_expression(builder_, level_ + 1);
    result_ = result_ && bare_xor_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (CARET NLS bare_and_bitwise_expression)*
  private static boolean bare_xor_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_xor_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_xor_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "bare_xor_expression_1", pos_)) break;
    }
    return true;
  }

  // CARET NLS bare_and_bitwise_expression
  private static boolean bare_xor_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bare_xor_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, CARET);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_and_bitwise_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // BEGIN statement_list rescue_clause* [else_clause] [ensure_clause] END
  public static boolean begin_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "begin_statement")) return false;
    if (!nextTokenIs(builder_, BEGIN)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, BEGIN_STATEMENT, null);
    result_ = consumeToken(builder_, BEGIN);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, statement_list(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, begin_statement_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, begin_statement_3(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, begin_statement_4(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, END) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // rescue_clause*
  private static boolean begin_statement_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "begin_statement_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!rescue_clause(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "begin_statement_2", pos_)) break;
    }
    return true;
  }

  // [else_clause]
  private static boolean begin_statement_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "begin_statement_3")) return false;
    else_clause(builder_, level_ + 1);
    return true;
  }

  // [ensure_clause]
  private static boolean begin_statement_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "begin_statement_4")) return false;
    ensure_clause(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // (PLUS | MINUS | STAR | SLASH | DOUBLE_SLASH | PERCENT) expression_start_lookahead
  //                                // A range operator after the operand is never a bare-command
  //                                // argument: `line[dedent..]` and `a...b` are ranges, not
  //                                // `dedent ..` / `a ... b` calls with leading-dot args.
  //                                | (DOTDOT | DOTDOTDOT) !(DOT | LPAREN)
  //                                | DOUBLE_STAR binary_op_operand_lookahead
  static boolean binary_op_lookahead(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binary_op_lookahead")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = binary_op_lookahead_0(builder_, level_ + 1);
    if (!result_) result_ = binary_op_lookahead_1(builder_, level_ + 1);
    if (!result_) result_ = binary_op_lookahead_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (PLUS | MINUS | STAR | SLASH | DOUBLE_SLASH | PERCENT) expression_start_lookahead
  private static boolean binary_op_lookahead_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binary_op_lookahead_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = binary_op_lookahead_0_0(builder_, level_ + 1);
    result_ = result_ && expression_start_lookahead(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // PLUS | MINUS | STAR | SLASH | DOUBLE_SLASH | PERCENT
  private static boolean binary_op_lookahead_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binary_op_lookahead_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, PLUS);
    if (!result_) result_ = consumeToken(builder_, MINUS);
    if (!result_) result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, SLASH);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_SLASH);
    if (!result_) result_ = consumeToken(builder_, PERCENT);
    return result_;
  }

  // (DOTDOT | DOTDOTDOT) !(DOT | LPAREN)
  private static boolean binary_op_lookahead_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binary_op_lookahead_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = binary_op_lookahead_1_0(builder_, level_ + 1);
    result_ = result_ && binary_op_lookahead_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // DOTDOT | DOTDOTDOT
  private static boolean binary_op_lookahead_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binary_op_lookahead_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, DOTDOT);
    if (!result_) result_ = consumeToken(builder_, DOTDOTDOT);
    return result_;
  }

  // !(DOT | LPAREN)
  private static boolean binary_op_lookahead_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binary_op_lookahead_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !binary_op_lookahead_1_1_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // DOT | LPAREN
  private static boolean binary_op_lookahead_1_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binary_op_lookahead_1_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, DOT);
    if (!result_) result_ = consumeToken(builder_, LPAREN);
    return result_;
  }

  // DOUBLE_STAR binary_op_operand_lookahead
  private static boolean binary_op_lookahead_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binary_op_lookahead_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOUBLE_STAR);
    result_ = result_ && binary_op_operand_lookahead(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // expression_start_lookahead !(COMMA | RPAREN | RBRACKET | RBRACE | NEWLINE | SEMICOLON | LBRACE)
  static boolean binary_op_operand_lookahead(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binary_op_operand_lookahead")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expression_start_lookahead(builder_, level_ + 1);
    result_ = result_ && binary_op_operand_lookahead_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !(COMMA | RPAREN | RBRACKET | RBRACE | NEWLINE | SEMICOLON | LBRACE)
  private static boolean binary_op_operand_lookahead_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binary_op_operand_lookahead_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !binary_op_operand_lookahead_1_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // COMMA | RPAREN | RBRACKET | RBRACE | NEWLINE | SEMICOLON | LBRACE
  private static boolean binary_op_operand_lookahead_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binary_op_operand_lookahead_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, COMMA);
    if (!result_) result_ = consumeToken(builder_, RPAREN);
    if (!result_) result_ = consumeToken(builder_, RBRACKET);
    if (!result_) result_ = consumeToken(builder_, RBRACE);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    if (!result_) result_ = consumeToken(builder_, LBRACE);
    return result_;
  }

  /* ********************************************************** */
  // DO [PIPE NLS parameter_list NLS PIPE] statement_list rescue_clause* [else_clause] [ensure_clause] END
  //         | LBRACE [PIPE NLS parameter_list NLS PIPE] statement_list RBRACE
  public static boolean block(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "block")) return false;
    if (!nextTokenIs(builder_, "<block>", DO, LBRACE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, BLOCK, "<block>");
    result_ = block_0(builder_, level_ + 1);
    if (!result_) result_ = block_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // DO [PIPE NLS parameter_list NLS PIPE] statement_list rescue_clause* [else_clause] [ensure_clause] END
  private static boolean block_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "block_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DO);
    result_ = result_ && block_0_1(builder_, level_ + 1);
    result_ = result_ && statement_list(builder_, level_ + 1);
    result_ = result_ && block_0_3(builder_, level_ + 1);
    result_ = result_ && block_0_4(builder_, level_ + 1);
    result_ = result_ && block_0_5(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [PIPE NLS parameter_list NLS PIPE]
  private static boolean block_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "block_0_1")) return false;
    block_0_1_0(builder_, level_ + 1);
    return true;
  }

  // PIPE NLS parameter_list NLS PIPE
  private static boolean block_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "block_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, PIPE);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && parameter_list(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, PIPE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // rescue_clause*
  private static boolean block_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "block_0_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!rescue_clause(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "block_0_3", pos_)) break;
    }
    return true;
  }

  // [else_clause]
  private static boolean block_0_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "block_0_4")) return false;
    else_clause(builder_, level_ + 1);
    return true;
  }

  // [ensure_clause]
  private static boolean block_0_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "block_0_5")) return false;
    ensure_clause(builder_, level_ + 1);
    return true;
  }

  // LBRACE [PIPE NLS parameter_list NLS PIPE] statement_list RBRACE
  private static boolean block_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "block_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACE);
    result_ = result_ && block_1_1(builder_, level_ + 1);
    result_ = result_ && statement_list(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [PIPE NLS parameter_list NLS PIPE]
  private static boolean block_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "block_1_1")) return false;
    block_1_1_0(builder_, level_ + 1);
    return true;
  }

  // PIPE NLS parameter_list NLS PIPE
  private static boolean block_1_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "block_1_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, PIPE);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && parameter_list(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, PIPE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // LBRACKET NLS bare_arg_name COLON type_reference NLS RBRACKET
  static boolean bracket_type_label(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "bracket_type_label")) return false;
    if (!nextTokenIs(builder_, LBRACKET)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACKET);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_arg_name(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACKET);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // BREAK assignment (COMMA NLS expression)*
  //                    | BREAK expression? (COMMA NLS expression)*
  public static boolean break_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_expression")) return false;
    if (!nextTokenIs(builder_, BREAK)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = break_expression_0(builder_, level_ + 1);
    if (!result_) result_ = break_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, BREAK_EXPRESSION, result_);
    return result_;
  }

  // BREAK assignment (COMMA NLS expression)*
  private static boolean break_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, BREAK);
    result_ = result_ && assignment(builder_, level_ + 1);
    result_ = result_ && break_expression_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA NLS expression)*
  private static boolean break_expression_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_expression_0_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!break_expression_0_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "break_expression_0_2", pos_)) break;
    }
    return true;
  }

  // COMMA NLS expression
  private static boolean break_expression_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_expression_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // BREAK expression? (COMMA NLS expression)*
  private static boolean break_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_expression_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, BREAK);
    result_ = result_ && break_expression_1_1(builder_, level_ + 1);
    result_ = result_ && break_expression_1_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // expression?
  private static boolean break_expression_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_expression_1_1")) return false;
    expression(builder_, level_ + 1);
    return true;
  }

  // (COMMA NLS expression)*
  private static boolean break_expression_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_expression_1_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!break_expression_1_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "break_expression_1_2", pos_)) break;
    }
    return true;
  }

  // COMMA NLS expression
  private static boolean break_expression_1_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_expression_1_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // BREAK postfix_modifier
  //                   | BREAK assignment (COMMA NLS expression)* [postfix_modifier]
  //                   | BREAK expression? (COMMA NLS expression)* [postfix_modifier]
  //                   | BREAK
  public static boolean break_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_statement")) return false;
    if (!nextTokenIs(builder_, BREAK)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = break_statement_0(builder_, level_ + 1);
    if (!result_) result_ = break_statement_1(builder_, level_ + 1);
    if (!result_) result_ = break_statement_2(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, BREAK);
    exit_section_(builder_, marker_, BREAK_STATEMENT, result_);
    return result_;
  }

  // BREAK postfix_modifier
  private static boolean break_statement_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_statement_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, BREAK);
    result_ = result_ && postfix_modifier(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // BREAK assignment (COMMA NLS expression)* [postfix_modifier]
  private static boolean break_statement_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_statement_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, BREAK);
    result_ = result_ && assignment(builder_, level_ + 1);
    result_ = result_ && break_statement_1_2(builder_, level_ + 1);
    result_ = result_ && break_statement_1_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA NLS expression)*
  private static boolean break_statement_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_statement_1_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!break_statement_1_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "break_statement_1_2", pos_)) break;
    }
    return true;
  }

  // COMMA NLS expression
  private static boolean break_statement_1_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_statement_1_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [postfix_modifier]
  private static boolean break_statement_1_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_statement_1_3")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  // BREAK expression? (COMMA NLS expression)* [postfix_modifier]
  private static boolean break_statement_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_statement_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, BREAK);
    result_ = result_ && break_statement_2_1(builder_, level_ + 1);
    result_ = result_ && break_statement_2_2(builder_, level_ + 1);
    result_ = result_ && break_statement_2_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // expression?
  private static boolean break_statement_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_statement_2_1")) return false;
    expression(builder_, level_ + 1);
    return true;
  }

  // (COMMA NLS expression)*
  private static boolean break_statement_2_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_statement_2_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!break_statement_2_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "break_statement_2_2", pos_)) break;
    }
    return true;
  }

  // COMMA NLS expression
  private static boolean break_statement_2_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_statement_2_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [postfix_modifier]
  private static boolean break_statement_2_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "break_statement_2_3")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // LPAREN NLS argument_list NLS heredoc_deferred_body* NLS RPAREN
  //             | LPAREN NLS heredoc_deferred_body* NLS RPAREN
  public static boolean call_args(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "call_args")) return false;
    if (!nextTokenIs(builder_, LPAREN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = call_args_0(builder_, level_ + 1);
    if (!result_) result_ = call_args_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, CALL_ARGS, result_);
    return result_;
  }

  // LPAREN NLS argument_list NLS heredoc_deferred_body* NLS RPAREN
  private static boolean call_args_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "call_args_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && argument_list(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && call_args_0_4(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // heredoc_deferred_body*
  private static boolean call_args_0_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "call_args_0_4")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!heredoc_deferred_body(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "call_args_0_4", pos_)) break;
    }
    return true;
  }

  // LPAREN NLS heredoc_deferred_body* NLS RPAREN
  private static boolean call_args_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "call_args_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && call_args_1_2(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // heredoc_deferred_body*
  private static boolean call_args_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "call_args_1_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!heredoc_deferred_body(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "call_args_1_2", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // regex_expression
  //                            | NLS DOT (IDENTIFIER | RESPONDS_TO | IS_A | NIL_QUESTION | AS | AS_QUESTION | CASE_EQ | operator_method_name | BANG) [call_args | bare_argument_list]
  //                            | case_pattern_assign
  //                            | expression
  static boolean case_pattern_alt(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_pattern_alt")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = regex_expression(builder_, level_ + 1);
    if (!result_) result_ = case_pattern_alt_1(builder_, level_ + 1);
    if (!result_) result_ = case_pattern_assign(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS DOT (IDENTIFIER | RESPONDS_TO | IS_A | NIL_QUESTION | AS | AS_QUESTION | CASE_EQ | operator_method_name | BANG) [call_args | bare_argument_list]
  private static boolean case_pattern_alt_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_pattern_alt_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DOT);
    result_ = result_ && case_pattern_alt_1_2(builder_, level_ + 1);
    result_ = result_ && case_pattern_alt_1_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER | RESPONDS_TO | IS_A | NIL_QUESTION | AS | AS_QUESTION | CASE_EQ | operator_method_name | BANG
  private static boolean case_pattern_alt_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_pattern_alt_1_2")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, RESPONDS_TO);
    if (!result_) result_ = consumeToken(builder_, IS_A);
    if (!result_) result_ = consumeToken(builder_, NIL_QUESTION);
    if (!result_) result_ = consumeToken(builder_, AS);
    if (!result_) result_ = consumeToken(builder_, AS_QUESTION);
    if (!result_) result_ = consumeToken(builder_, CASE_EQ);
    if (!result_) result_ = operator_method_name(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, BANG);
    return result_;
  }

  // [call_args | bare_argument_list]
  private static boolean case_pattern_alt_1_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_pattern_alt_1_3")) return false;
    case_pattern_alt_1_3_0(builder_, level_ + 1);
    return true;
  }

  // call_args | bare_argument_list
  private static boolean case_pattern_alt_1_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_pattern_alt_1_3_0")) return false;
    boolean result_;
    result_ = call_args(builder_, level_ + 1);
    if (!result_) result_ = bare_argument_list(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // variable ASSIGN NLS expression
  static boolean case_pattern_assign(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_pattern_assign")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = variable(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, ASSIGN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // case_pattern_alt (NLS COMMA NLS case_pattern_alt)*
  static boolean case_pattern_list(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_pattern_list")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = case_pattern_alt(builder_, level_ + 1);
    result_ = result_ && case_pattern_list_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS COMMA NLS case_pattern_alt)*
  private static boolean case_pattern_list_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_pattern_list_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!case_pattern_list_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "case_pattern_list_1", pos_)) break;
    }
    return true;
  }

  // NLS COMMA NLS case_pattern_alt
  private static boolean case_pattern_list_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_pattern_list_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && case_pattern_alt(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // CASE [assignment | expression] NEWLINE* (NEWLINE* (when_clause | in_clause | macro_control))+ [else_clause] END
  public static boolean case_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_statement")) return false;
    if (!nextTokenIs(builder_, CASE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CASE_STATEMENT, null);
    result_ = consumeToken(builder_, CASE);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, case_statement_1(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, case_statement_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, case_statement_3(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, case_statement_4(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, END) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [assignment | expression]
  private static boolean case_statement_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_statement_1")) return false;
    case_statement_1_0(builder_, level_ + 1);
    return true;
  }

  // assignment | expression
  private static boolean case_statement_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_statement_1_0")) return false;
    boolean result_;
    result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  // NEWLINE*
  private static boolean case_statement_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_statement_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!consumeToken(builder_, NEWLINE)) break;
      if (!empty_element_parsed_guard_(builder_, "case_statement_2", pos_)) break;
    }
    return true;
  }

  // (NEWLINE* (when_clause | in_clause | macro_control))+
  private static boolean case_statement_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_statement_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = case_statement_3_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!case_statement_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "case_statement_3", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NEWLINE* (when_clause | in_clause | macro_control)
  private static boolean case_statement_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_statement_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = case_statement_3_0_0(builder_, level_ + 1);
    result_ = result_ && case_statement_3_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NEWLINE*
  private static boolean case_statement_3_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_statement_3_0_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!consumeToken(builder_, NEWLINE)) break;
      if (!empty_element_parsed_guard_(builder_, "case_statement_3_0_0", pos_)) break;
    }
    return true;
  }

  // when_clause | in_clause | macro_control
  private static boolean case_statement_3_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_statement_3_0_1")) return false;
    boolean result_;
    result_ = when_clause(builder_, level_ + 1);
    if (!result_) result_ = in_clause(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    return result_;
  }

  // [else_clause]
  private static boolean case_statement_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_statement_4")) return false;
    else_clause(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // class_member*
  public static boolean class_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_body")) return false;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CLASS_BODY, "<class body>");
    while (true) {
      int pos_ = current_position_(builder_);
      if (!class_member(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "class_body", pos_)) break;
    }
    exit_section_(builder_, level_, marker_, true, false, null);
    return true;
  }

  /* ********************************************************** */
  // [ABSTRACT] CLASS type_name [type_parameters] [superclass_clause] class_body END
  public static boolean class_definition(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_definition")) return false;
    if (!nextTokenIs(builder_, "<class definition>", ABSTRACT, CLASS)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CLASS_DEFINITION, "<class definition>");
    result_ = class_definition_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, CLASS);
    pinned_ = result_; // pin = 2
    result_ = result_ && report_error_(builder_, type_name(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, class_definition_3(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, class_definition_4(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, class_body(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, END) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [ABSTRACT]
  private static boolean class_definition_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_definition_0")) return false;
    consumeToken(builder_, ABSTRACT);
    return true;
  }

  // [type_parameters]
  private static boolean class_definition_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_definition_3")) return false;
    type_parameters(builder_, level_ + 1);
    return true;
  }

  // [superclass_clause]
  private static boolean class_definition_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_definition_4")) return false;
    superclass_clause(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // NEWLINE
  //                | SEMICOLON
  //                | annotation_usage
  //                | annotation_definition
  //                | abstract_method_definition
  //                | method_definition
  //                | macro_definition
  //                | macro_definition_open
  //                | class_definition
  //                | module_definition
  //                | struct_definition
  //                | enum_definition
  //                | record_definition
  //                | lib_definition
  //                | include_statement
  //                | extend_statement
  //                | alias_definition
  //                | visibility_modifier
  //                | property_declaration
  //                | property_macro
  //                | macro_control
  //                | statement
  static boolean class_member(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_member")) return false;
    boolean result_;
    result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    if (!result_) result_ = annotation_usage(builder_, level_ + 1);
    if (!result_) result_ = annotation_definition(builder_, level_ + 1);
    if (!result_) result_ = abstract_method_definition(builder_, level_ + 1);
    if (!result_) result_ = method_definition(builder_, level_ + 1);
    if (!result_) result_ = macro_definition(builder_, level_ + 1);
    if (!result_) result_ = macro_definition_open(builder_, level_ + 1);
    if (!result_) result_ = class_definition(builder_, level_ + 1);
    if (!result_) result_ = module_definition(builder_, level_ + 1);
    if (!result_) result_ = struct_definition(builder_, level_ + 1);
    if (!result_) result_ = enum_definition(builder_, level_ + 1);
    if (!result_) result_ = record_definition(builder_, level_ + 1);
    if (!result_) result_ = lib_definition(builder_, level_ + 1);
    if (!result_) result_ = include_statement(builder_, level_ + 1);
    if (!result_) result_ = extend_statement(builder_, level_ + 1);
    if (!result_) result_ = alias_definition(builder_, level_ + 1);
    if (!result_) result_ = visibility_modifier(builder_, level_ + 1);
    if (!result_) result_ = property_declaration(builder_, level_ + 1);
    if (!result_) result_ = property_macro(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = statement(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // AT AT macro_interpolation | CLASS_VAR
  public static boolean class_var_access(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_var_access")) return false;
    if (!nextTokenIs(builder_, "<class var access>", AT, CLASS_VAR)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CLASS_VAR_ACCESS, "<class var access>");
    result_ = class_var_access_0(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, CLASS_VAR);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // AT AT macro_interpolation
  private static boolean class_var_access_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_var_access_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, AT, AT);
    result_ = result_ && macro_interpolation(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // COMMAND_BEGIN (COMMAND_LITERAL | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END)* COMMAND_END
  public static boolean command_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "command_expression")) return false;
    if (!nextTokenIs(builder_, COMMAND_BEGIN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMAND_BEGIN);
    result_ = result_ && command_expression_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMAND_END);
    exit_section_(builder_, marker_, COMMAND_EXPRESSION, result_);
    return result_;
  }

  // (COMMAND_LITERAL | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END)*
  private static boolean command_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "command_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!command_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "command_expression_1", pos_)) break;
    }
    return true;
  }

  // COMMAND_LITERAL | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END
  private static boolean command_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "command_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMAND_LITERAL);
    if (!result_) result_ = consumeToken(builder_, STRING_ESCAPE);
    if (!result_) result_ = command_expression_1_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END
  private static boolean command_expression_1_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "command_expression_1_0_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STRING_INTERPOLATION_BEGIN);
    result_ = result_ && interpolation_expression(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, STRING_INTERPOLATION_END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // range_expression ((EQ | NEQ | LT | GT | LTE | GTE | SPACESHIP | CASE_EQ | MATCH_OP) NLS not_expression)*
  static boolean comparison_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "comparison_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = range_expression(builder_, level_ + 1);
    result_ = result_ && comparison_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ((EQ | NEQ | LT | GT | LTE | GTE | SPACESHIP | CASE_EQ | MATCH_OP) NLS not_expression)*
  private static boolean comparison_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "comparison_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!comparison_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "comparison_expression_1", pos_)) break;
    }
    return true;
  }

  // (EQ | NEQ | LT | GT | LTE | GTE | SPACESHIP | CASE_EQ | MATCH_OP) NLS not_expression
  private static boolean comparison_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "comparison_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = comparison_expression_1_0_0(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && not_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // EQ | NEQ | LT | GT | LTE | GTE | SPACESHIP | CASE_EQ | MATCH_OP
  private static boolean comparison_expression_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "comparison_expression_1_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, EQ);
    if (!result_) result_ = consumeToken(builder_, NEQ);
    if (!result_) result_ = consumeToken(builder_, LT);
    if (!result_) result_ = consumeToken(builder_, GT);
    if (!result_) result_ = consumeToken(builder_, LTE);
    if (!result_) result_ = consumeToken(builder_, GTE);
    if (!result_) result_ = consumeToken(builder_, SPACESHIP);
    if (!result_) result_ = consumeToken(builder_, CASE_EQ);
    if (!result_) result_ = consumeToken(builder_, MATCH_OP);
    return result_;
  }

  /* ********************************************************** */
  // condition_assignment | expression
  public static boolean condition(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "condition")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CONDITION, "<condition>");
    result_ = condition_assignment(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // variable ASSIGN NLS (dot_space_statement | expression)
  static boolean condition_assignment(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "condition_assignment")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = variable(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, ASSIGN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && condition_assignment_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // dot_space_statement | expression
  private static boolean condition_assignment_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "condition_assignment_3")) return false;
    boolean result_;
    result_ = dot_space_statement(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // CONSTANT [COLON type_reference] ASSIGN NLS expression [postfix_modifier]
  public static boolean constant_assignment(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "constant_assignment")) return false;
    if (!nextTokenIs(builder_, CONSTANT)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CONSTANT_ASSIGNMENT, null);
    result_ = consumeToken(builder_, CONSTANT);
    result_ = result_ && constant_assignment_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, ASSIGN);
    pinned_ = result_; // pin = 3
    result_ = result_ && report_error_(builder_, NLS(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, expression(builder_, level_ + 1)) && result_;
    result_ = pinned_ && constant_assignment_5(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [COLON type_reference]
  private static boolean constant_assignment_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "constant_assignment_1")) return false;
    constant_assignment_1_0(builder_, level_ + 1);
    return true;
  }

  // COLON type_reference
  private static boolean constant_assignment_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "constant_assignment_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [postfix_modifier]
  private static boolean constant_assignment_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "constant_assignment_5")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // top_level_statement*
  static boolean crystalFile(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "crystalFile")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!top_level_statement(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "crystalFile", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // &((IDENTIFIER | CONSTANT | DOUBLE_COLON | DOT | LBRACKET | RBRACKET | INTEGER_LITERAL | FLOAT_LITERAL)+ (LPAREN | STAR | DOUBLE_STAR | ARROW | QUESTION
  //                                 | ASSIGN | PLUS_ASSIGN | MINUS_ASSIGN | STAR_ASSIGN | SLASH_ASSIGN
  //                                 | OR_OR_ASSIGN | AND_AND_ASSIGN | CARET_ASSIGN | PERCENT_ASSIGN
  //                                 | AMPERSAND_ASSIGN | PIPE_ASSIGN | DOUBLE_STAR_ASSIGN | DOUBLE_SLASH_ASSIGN))
  static boolean decl_bare_complex_scan(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_bare_complex_scan")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = decl_bare_complex_scan_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (IDENTIFIER | CONSTANT | DOUBLE_COLON | DOT | LBRACKET | RBRACKET | INTEGER_LITERAL | FLOAT_LITERAL)+ (LPAREN | STAR | DOUBLE_STAR | ARROW | QUESTION
  //                                 | ASSIGN | PLUS_ASSIGN | MINUS_ASSIGN | STAR_ASSIGN | SLASH_ASSIGN
  //                                 | OR_OR_ASSIGN | AND_AND_ASSIGN | CARET_ASSIGN | PERCENT_ASSIGN
  //                                 | AMPERSAND_ASSIGN | PIPE_ASSIGN | DOUBLE_STAR_ASSIGN | DOUBLE_SLASH_ASSIGN)
  private static boolean decl_bare_complex_scan_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_bare_complex_scan_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = decl_bare_complex_scan_0_0(builder_, level_ + 1);
    result_ = result_ && decl_bare_complex_scan_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (IDENTIFIER | CONSTANT | DOUBLE_COLON | DOT | LBRACKET | RBRACKET | INTEGER_LITERAL | FLOAT_LITERAL)+
  private static boolean decl_bare_complex_scan_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_bare_complex_scan_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = decl_bare_complex_scan_0_0_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!decl_bare_complex_scan_0_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "decl_bare_complex_scan_0_0", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER | CONSTANT | DOUBLE_COLON | DOT | LBRACKET | RBRACKET | INTEGER_LITERAL | FLOAT_LITERAL
  private static boolean decl_bare_complex_scan_0_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_bare_complex_scan_0_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_COLON);
    if (!result_) result_ = consumeToken(builder_, DOT);
    if (!result_) result_ = consumeToken(builder_, LBRACKET);
    if (!result_) result_ = consumeToken(builder_, RBRACKET);
    if (!result_) result_ = consumeToken(builder_, INTEGER_LITERAL);
    if (!result_) result_ = consumeToken(builder_, FLOAT_LITERAL);
    return result_;
  }

  // LPAREN | STAR | DOUBLE_STAR | ARROW | QUESTION
  //                                 | ASSIGN | PLUS_ASSIGN | MINUS_ASSIGN | STAR_ASSIGN | SLASH_ASSIGN
  //                                 | OR_OR_ASSIGN | AND_AND_ASSIGN | CARET_ASSIGN | PERCENT_ASSIGN
  //                                 | AMPERSAND_ASSIGN | PIPE_ASSIGN | DOUBLE_STAR_ASSIGN | DOUBLE_SLASH_ASSIGN
  private static boolean decl_bare_complex_scan_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_bare_complex_scan_0_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, LPAREN);
    if (!result_) result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR);
    if (!result_) result_ = consumeToken(builder_, ARROW);
    if (!result_) result_ = consumeToken(builder_, QUESTION);
    if (!result_) result_ = consumeToken(builder_, ASSIGN);
    if (!result_) result_ = consumeToken(builder_, PLUS_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, MINUS_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, STAR_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, SLASH_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, OR_OR_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, AND_AND_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, CARET_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, PERCENT_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, AMPERSAND_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, PIPE_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_SLASH_ASSIGN);
    return result_;
  }

  /* ********************************************************** */
  // COMMA | NEWLINE | SEMICOLON | DO | LBRACE | IF | UNLESS | WHILE | UNTIL | RESCUE | RPAREN | END
  //                         | ASSIGN | PLUS_ASSIGN | MINUS_ASSIGN | STAR_ASSIGN | SLASH_ASSIGN
  //                         | OR_OR_ASSIGN | AND_AND_ASSIGN | CARET_ASSIGN | PERCENT_ASSIGN
  //                         | AMPERSAND_ASSIGN | PIPE_ASSIGN | DOUBLE_STAR_ASSIGN | DOUBLE_SLASH_ASSIGN
  static boolean decl_bare_end(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_bare_end")) return false;
    boolean result_;
    result_ = consumeToken(builder_, COMMA);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    if (!result_) result_ = consumeToken(builder_, DO);
    if (!result_) result_ = consumeToken(builder_, LBRACE);
    if (!result_) result_ = consumeToken(builder_, IF);
    if (!result_) result_ = consumeToken(builder_, UNLESS);
    if (!result_) result_ = consumeToken(builder_, WHILE);
    if (!result_) result_ = consumeToken(builder_, UNTIL);
    if (!result_) result_ = consumeToken(builder_, RESCUE);
    if (!result_) result_ = consumeToken(builder_, RPAREN);
    if (!result_) result_ = consumeToken(builder_, END);
    if (!result_) result_ = consumeToken(builder_, ASSIGN);
    if (!result_) result_ = consumeToken(builder_, PLUS_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, MINUS_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, STAR_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, SLASH_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, OR_OR_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, AND_AND_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, CARET_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, PERCENT_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, AMPERSAND_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, PIPE_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_SLASH_ASSIGN);
    return result_;
  }

  /* ********************************************************** */
  // decl_bare_complex_scan type_reference &decl_bare_end
  static boolean decl_bare_type_value(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_bare_type_value")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = decl_bare_complex_scan(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && decl_bare_type_value_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &decl_bare_end
  private static boolean decl_bare_type_value_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_bare_type_value_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = decl_bare_end(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // &((IDENTIFIER | CONSTANT | DOUBLE_COLON | DOT | LBRACKET | RBRACKET | INTEGER_LITERAL | FLOAT_LITERAL)+ (LPAREN | STAR | DOUBLE_STAR | ARROW | QUESTION
  //                                 | ASSIGN | PLUS_ASSIGN | MINUS_ASSIGN | STAR_ASSIGN | SLASH_ASSIGN
  //                                 | OR_OR_ASSIGN | AND_AND_ASSIGN | CARET_ASSIGN | PERCENT_ASSIGN
  //                                 | AMPERSAND_ASSIGN | PIPE_ASSIGN | DOUBLE_STAR_ASSIGN
  //                                 | DOUBLE_SLASH_ASSIGN | LSHIFT_ASSIGN | RSHIFT_ASSIGN
  //                                 | WRAP_PLUS_ASSIGN | WRAP_MINUS_ASSIGN
  //                                 | WRAP_STAR_ASSIGN | WRAP_DOUBLE_STAR_ASSIGN))
  static boolean decl_complex_scan(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_complex_scan")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = decl_complex_scan_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (IDENTIFIER | CONSTANT | DOUBLE_COLON | DOT | LBRACKET | RBRACKET | INTEGER_LITERAL | FLOAT_LITERAL)+ (LPAREN | STAR | DOUBLE_STAR | ARROW | QUESTION
  //                                 | ASSIGN | PLUS_ASSIGN | MINUS_ASSIGN | STAR_ASSIGN | SLASH_ASSIGN
  //                                 | OR_OR_ASSIGN | AND_AND_ASSIGN | CARET_ASSIGN | PERCENT_ASSIGN
  //                                 | AMPERSAND_ASSIGN | PIPE_ASSIGN | DOUBLE_STAR_ASSIGN
  //                                 | DOUBLE_SLASH_ASSIGN | LSHIFT_ASSIGN | RSHIFT_ASSIGN
  //                                 | WRAP_PLUS_ASSIGN | WRAP_MINUS_ASSIGN
  //                                 | WRAP_STAR_ASSIGN | WRAP_DOUBLE_STAR_ASSIGN)
  private static boolean decl_complex_scan_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_complex_scan_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = decl_complex_scan_0_0(builder_, level_ + 1);
    result_ = result_ && decl_complex_scan_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (IDENTIFIER | CONSTANT | DOUBLE_COLON | DOT | LBRACKET | RBRACKET | INTEGER_LITERAL | FLOAT_LITERAL)+
  private static boolean decl_complex_scan_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_complex_scan_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = decl_complex_scan_0_0_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!decl_complex_scan_0_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "decl_complex_scan_0_0", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER | CONSTANT | DOUBLE_COLON | DOT | LBRACKET | RBRACKET | INTEGER_LITERAL | FLOAT_LITERAL
  private static boolean decl_complex_scan_0_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_complex_scan_0_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_COLON);
    if (!result_) result_ = consumeToken(builder_, DOT);
    if (!result_) result_ = consumeToken(builder_, LBRACKET);
    if (!result_) result_ = consumeToken(builder_, RBRACKET);
    if (!result_) result_ = consumeToken(builder_, INTEGER_LITERAL);
    if (!result_) result_ = consumeToken(builder_, FLOAT_LITERAL);
    return result_;
  }

  // LPAREN | STAR | DOUBLE_STAR | ARROW | QUESTION
  //                                 | ASSIGN | PLUS_ASSIGN | MINUS_ASSIGN | STAR_ASSIGN | SLASH_ASSIGN
  //                                 | OR_OR_ASSIGN | AND_AND_ASSIGN | CARET_ASSIGN | PERCENT_ASSIGN
  //                                 | AMPERSAND_ASSIGN | PIPE_ASSIGN | DOUBLE_STAR_ASSIGN
  //                                 | DOUBLE_SLASH_ASSIGN | LSHIFT_ASSIGN | RSHIFT_ASSIGN
  //                                 | WRAP_PLUS_ASSIGN | WRAP_MINUS_ASSIGN
  //                                 | WRAP_STAR_ASSIGN | WRAP_DOUBLE_STAR_ASSIGN
  private static boolean decl_complex_scan_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_complex_scan_0_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, LPAREN);
    if (!result_) result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR);
    if (!result_) result_ = consumeToken(builder_, ARROW);
    if (!result_) result_ = consumeToken(builder_, QUESTION);
    if (!result_) result_ = consumeToken(builder_, ASSIGN);
    if (!result_) result_ = consumeToken(builder_, PLUS_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, MINUS_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, STAR_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, SLASH_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, OR_OR_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, AND_AND_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, CARET_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, PERCENT_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, AMPERSAND_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, PIPE_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_SLASH_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, LSHIFT_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, RSHIFT_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, WRAP_PLUS_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, WRAP_MINUS_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, WRAP_STAR_ASSIGN);
    if (!result_) result_ = consumeToken(builder_, WRAP_DOUBLE_STAR_ASSIGN);
    return result_;
  }

  /* ********************************************************** */
  // COMMA | RPAREN | NEWLINE | SEMICOLON
  static boolean decl_paren_end(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_paren_end")) return false;
    boolean result_;
    result_ = consumeToken(builder_, COMMA);
    if (!result_) result_ = consumeToken(builder_, RPAREN);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    return result_;
  }

  /* ********************************************************** */
  // decl_complex_scan type_reference (&decl_paren_end | assign_op NLS? expression)
  static boolean decl_type_value(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_type_value")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = decl_complex_scan(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && decl_type_value_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &decl_paren_end | assign_op NLS? expression
  private static boolean decl_type_value_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_type_value_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = decl_type_value_2_0(builder_, level_ + 1);
    if (!result_) result_ = decl_type_value_2_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &decl_paren_end
  private static boolean decl_type_value_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_type_value_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = decl_paren_end(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // assign_op NLS? expression
  private static boolean decl_type_value_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_type_value_2_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = assign_op(builder_, level_ + 1);
    result_ = result_ && decl_type_value_2_1_1(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS?
  private static boolean decl_type_value_2_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_type_value_2_1_1")) return false;
    NLS(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // DOT (AS | AS_QUESTION | IS_A) LPAREN NLS type_reference NLS RPAREN [ASSIGN]
  //                   | DOT AT macro_interpolation [ASSIGN] [call_args | !LBRACE bare_argument_list]
  //                   | DOT (INSTANCE_VAR | CLASS_VAR)
  //                   // Trailing `?` on index args (`headers["V"]?` — endless http
  //                   // shapes): the `?` binds the WHOLE index lookup, not the last
  //                   // inner arg (`foo["a"?]` would be nonsense). Without this the
  //                   // bare_argument_list swallows `["V"]` and the `?` dangles
  //                   // (j1/j13 minis). `!LBRACE` preserved (DescribeBlock guard);
  //                   // no QUESTION on the paren arm (`foo(x)?` is postfix `?`,
  //                   // handled by postfix_op/index_assign_suffix — untouched).
  //                   // `!binary_op_lookahead` keeps `recv.method - x` a binary
  //                   // expression instead of a call with a bare `- x` argument
  //                   // (`background.height - piece.height`). The token stream is
  //                   // whitespace-blind, so this also turns the rarer glued
  //                   // `recv.method -x` into subtraction: parenthesise it
  //                   // (`recv.method(-x)`) — same tradeoff as bare_command_expression.
  //                   | DOT !(INSTANCE_VAR | CLASS_VAR) (interpolated_method_segment | IDENTIFIER | CONSTANT | keyword_as_method | macro_interpolation | BANG) [call_args | !LBRACE !DOT !binary_op_lookahead !(YIELD !LPAREN) &spacedBracket bare_argument_list [QUESTION] | !LBRACE !LBRACKET !DOT !binary_op_lookahead !(YIELD !LPAREN) bare_argument_list [QUESTION]] [block]
  //                   // Operator DOT-call (`(seconds).*(100).trunc./(100)` — mosquito
  //                   // executor.cr): dot-form operator with paren args. Same PSI
  //                   // class (alternative, not a separate rule — a separate rule
  //                   // would fork every CrystalDotCallAccess check). call_args
  //                   // only (no bare-arg tail — `a.+ b` stays binary via the
  //                   // expression tower).
  //                   | DOT (PLUS | MINUS | STAR | SLASH | DOUBLE_SLASH | PERCENT | DOUBLE_STAR | SPACESHIP | EQ | NEQ | LT | LTE | GT | GTE) [call_args]
  public static boolean dot_call_access(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access")) return false;
    if (!nextTokenIs(builder_, DOT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = dot_call_access_0(builder_, level_ + 1);
    if (!result_) result_ = dot_call_access_1(builder_, level_ + 1);
    if (!result_) result_ = dot_call_access_2(builder_, level_ + 1);
    if (!result_) result_ = dot_call_access_3(builder_, level_ + 1);
    if (!result_) result_ = dot_call_access_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, DOT_CALL_ACCESS, result_);
    return result_;
  }

  // DOT (AS | AS_QUESTION | IS_A) LPAREN NLS type_reference NLS RPAREN [ASSIGN]
  private static boolean dot_call_access_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOT);
    result_ = result_ && dot_call_access_0_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    result_ = result_ && dot_call_access_0_7(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // AS | AS_QUESTION | IS_A
  private static boolean dot_call_access_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_0_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, AS);
    if (!result_) result_ = consumeToken(builder_, AS_QUESTION);
    if (!result_) result_ = consumeToken(builder_, IS_A);
    return result_;
  }

  // [ASSIGN]
  private static boolean dot_call_access_0_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_0_7")) return false;
    consumeToken(builder_, ASSIGN);
    return true;
  }

  // DOT AT macro_interpolation [ASSIGN] [call_args | !LBRACE bare_argument_list]
  private static boolean dot_call_access_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, DOT, AT);
    result_ = result_ && macro_interpolation(builder_, level_ + 1);
    result_ = result_ && dot_call_access_1_3(builder_, level_ + 1);
    result_ = result_ && dot_call_access_1_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [ASSIGN]
  private static boolean dot_call_access_1_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_1_3")) return false;
    consumeToken(builder_, ASSIGN);
    return true;
  }

  // [call_args | !LBRACE bare_argument_list]
  private static boolean dot_call_access_1_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_1_4")) return false;
    dot_call_access_1_4_0(builder_, level_ + 1);
    return true;
  }

  // call_args | !LBRACE bare_argument_list
  private static boolean dot_call_access_1_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_1_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = call_args(builder_, level_ + 1);
    if (!result_) result_ = dot_call_access_1_4_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !LBRACE bare_argument_list
  private static boolean dot_call_access_1_4_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_1_4_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = dot_call_access_1_4_0_1_0(builder_, level_ + 1);
    result_ = result_ && bare_argument_list(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !LBRACE
  private static boolean dot_call_access_1_4_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_1_4_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, LBRACE);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // DOT (INSTANCE_VAR | CLASS_VAR)
  private static boolean dot_call_access_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOT);
    result_ = result_ && dot_call_access_2_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // INSTANCE_VAR | CLASS_VAR
  private static boolean dot_call_access_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_2_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, INSTANCE_VAR);
    if (!result_) result_ = consumeToken(builder_, CLASS_VAR);
    return result_;
  }

  // DOT !(INSTANCE_VAR | CLASS_VAR) (interpolated_method_segment | IDENTIFIER | CONSTANT | keyword_as_method | macro_interpolation | BANG) [call_args | !LBRACE !DOT !binary_op_lookahead !(YIELD !LPAREN) &spacedBracket bare_argument_list [QUESTION] | !LBRACE !LBRACKET !DOT !binary_op_lookahead !(YIELD !LPAREN) bare_argument_list [QUESTION]] [block]
  private static boolean dot_call_access_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOT);
    result_ = result_ && dot_call_access_3_1(builder_, level_ + 1);
    result_ = result_ && dot_call_access_3_2(builder_, level_ + 1);
    result_ = result_ && dot_call_access_3_3(builder_, level_ + 1);
    result_ = result_ && dot_call_access_3_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !(INSTANCE_VAR | CLASS_VAR)
  private static boolean dot_call_access_3_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !dot_call_access_3_1_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // INSTANCE_VAR | CLASS_VAR
  private static boolean dot_call_access_3_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, INSTANCE_VAR);
    if (!result_) result_ = consumeToken(builder_, CLASS_VAR);
    return result_;
  }

  // interpolated_method_segment | IDENTIFIER | CONSTANT | keyword_as_method | macro_interpolation | BANG
  private static boolean dot_call_access_3_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_2")) return false;
    boolean result_;
    result_ = interpolated_method_segment(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = keyword_as_method(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, BANG);
    return result_;
  }

  // [call_args | !LBRACE !DOT !binary_op_lookahead !(YIELD !LPAREN) &spacedBracket bare_argument_list [QUESTION] | !LBRACE !LBRACKET !DOT !binary_op_lookahead !(YIELD !LPAREN) bare_argument_list [QUESTION]]
  private static boolean dot_call_access_3_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3")) return false;
    dot_call_access_3_3_0(builder_, level_ + 1);
    return true;
  }

  // call_args | !LBRACE !DOT !binary_op_lookahead !(YIELD !LPAREN) &spacedBracket bare_argument_list [QUESTION] | !LBRACE !LBRACKET !DOT !binary_op_lookahead !(YIELD !LPAREN) bare_argument_list [QUESTION]
  private static boolean dot_call_access_3_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = call_args(builder_, level_ + 1);
    if (!result_) result_ = dot_call_access_3_3_0_1(builder_, level_ + 1);
    if (!result_) result_ = dot_call_access_3_3_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !LBRACE !DOT !binary_op_lookahead !(YIELD !LPAREN) &spacedBracket bare_argument_list [QUESTION]
  private static boolean dot_call_access_3_3_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = dot_call_access_3_3_0_1_0(builder_, level_ + 1);
    result_ = result_ && dot_call_access_3_3_0_1_1(builder_, level_ + 1);
    result_ = result_ && dot_call_access_3_3_0_1_2(builder_, level_ + 1);
    result_ = result_ && dot_call_access_3_3_0_1_3(builder_, level_ + 1);
    result_ = result_ && dot_call_access_3_3_0_1_4(builder_, level_ + 1);
    result_ = result_ && bare_argument_list(builder_, level_ + 1);
    result_ = result_ && dot_call_access_3_3_0_1_6(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !LBRACE
  private static boolean dot_call_access_3_3_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, LBRACE);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !DOT
  private static boolean dot_call_access_3_3_0_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, DOT);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !binary_op_lookahead
  private static boolean dot_call_access_3_3_0_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_1_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !binary_op_lookahead(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !(YIELD !LPAREN)
  private static boolean dot_call_access_3_3_0_1_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_1_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !dot_call_access_3_3_0_1_3_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // YIELD !LPAREN
  private static boolean dot_call_access_3_3_0_1_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_1_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, YIELD);
    result_ = result_ && dot_call_access_3_3_0_1_3_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !LPAREN
  private static boolean dot_call_access_3_3_0_1_3_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_1_3_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, LPAREN);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // &spacedBracket
  private static boolean dot_call_access_3_3_0_1_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_1_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = parseSpacedBracket(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // [QUESTION]
  private static boolean dot_call_access_3_3_0_1_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_1_6")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // !LBRACE !LBRACKET !DOT !binary_op_lookahead !(YIELD !LPAREN) bare_argument_list [QUESTION]
  private static boolean dot_call_access_3_3_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = dot_call_access_3_3_0_2_0(builder_, level_ + 1);
    result_ = result_ && dot_call_access_3_3_0_2_1(builder_, level_ + 1);
    result_ = result_ && dot_call_access_3_3_0_2_2(builder_, level_ + 1);
    result_ = result_ && dot_call_access_3_3_0_2_3(builder_, level_ + 1);
    result_ = result_ && dot_call_access_3_3_0_2_4(builder_, level_ + 1);
    result_ = result_ && bare_argument_list(builder_, level_ + 1);
    result_ = result_ && dot_call_access_3_3_0_2_6(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !LBRACE
  private static boolean dot_call_access_3_3_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, LBRACE);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !LBRACKET
  private static boolean dot_call_access_3_3_0_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_2_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, LBRACKET);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !DOT
  private static boolean dot_call_access_3_3_0_2_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_2_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, DOT);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !binary_op_lookahead
  private static boolean dot_call_access_3_3_0_2_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_2_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !binary_op_lookahead(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !(YIELD !LPAREN)
  private static boolean dot_call_access_3_3_0_2_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_2_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !dot_call_access_3_3_0_2_4_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // YIELD !LPAREN
  private static boolean dot_call_access_3_3_0_2_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_2_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, YIELD);
    result_ = result_ && dot_call_access_3_3_0_2_4_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !LPAREN
  private static boolean dot_call_access_3_3_0_2_4_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_2_4_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, LPAREN);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // [QUESTION]
  private static boolean dot_call_access_3_3_0_2_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_3_0_2_6")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // [block]
  private static boolean dot_call_access_3_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_3_4")) return false;
    block(builder_, level_ + 1);
    return true;
  }

  // DOT (PLUS | MINUS | STAR | SLASH | DOUBLE_SLASH | PERCENT | DOUBLE_STAR | SPACESHIP | EQ | NEQ | LT | LTE | GT | GTE) [call_args]
  private static boolean dot_call_access_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOT);
    result_ = result_ && dot_call_access_4_1(builder_, level_ + 1);
    result_ = result_ && dot_call_access_4_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // PLUS | MINUS | STAR | SLASH | DOUBLE_SLASH | PERCENT | DOUBLE_STAR | SPACESHIP | EQ | NEQ | LT | LTE | GT | GTE
  private static boolean dot_call_access_4_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_4_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, PLUS);
    if (!result_) result_ = consumeToken(builder_, MINUS);
    if (!result_) result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, SLASH);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_SLASH);
    if (!result_) result_ = consumeToken(builder_, PERCENT);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR);
    if (!result_) result_ = consumeToken(builder_, SPACESHIP);
    if (!result_) result_ = consumeToken(builder_, EQ);
    if (!result_) result_ = consumeToken(builder_, NEQ);
    if (!result_) result_ = consumeToken(builder_, LT);
    if (!result_) result_ = consumeToken(builder_, LTE);
    if (!result_) result_ = consumeToken(builder_, GT);
    if (!result_) result_ = consumeToken(builder_, GTE);
    return result_;
  }

  // [call_args]
  private static boolean dot_call_access_4_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_call_access_4_2")) return false;
    call_args(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // (variable_reference | instance_var_access | class_var_access | namespace_access) (DOT (IDENTIFIER | CONSTANT | keyword_as_method | macro_interpolation | INSTANCE_VAR | CLASS_VAR) | namespace_access)+
  static boolean dot_space_receiver(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_space_receiver")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = dot_space_receiver_0(builder_, level_ + 1);
    result_ = result_ && dot_space_receiver_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // variable_reference | instance_var_access | class_var_access | namespace_access
  private static boolean dot_space_receiver_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_space_receiver_0")) return false;
    boolean result_;
    result_ = variable_reference(builder_, level_ + 1);
    if (!result_) result_ = instance_var_access(builder_, level_ + 1);
    if (!result_) result_ = class_var_access(builder_, level_ + 1);
    if (!result_) result_ = namespace_access(builder_, level_ + 1);
    return result_;
  }

  // (DOT (IDENTIFIER | CONSTANT | keyword_as_method | macro_interpolation | INSTANCE_VAR | CLASS_VAR) | namespace_access)+
  private static boolean dot_space_receiver_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_space_receiver_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = dot_space_receiver_1_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!dot_space_receiver_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "dot_space_receiver_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // DOT (IDENTIFIER | CONSTANT | keyword_as_method | macro_interpolation | INSTANCE_VAR | CLASS_VAR) | namespace_access
  private static boolean dot_space_receiver_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_space_receiver_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = dot_space_receiver_1_0_0(builder_, level_ + 1);
    if (!result_) result_ = namespace_access(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // DOT (IDENTIFIER | CONSTANT | keyword_as_method | macro_interpolation | INSTANCE_VAR | CLASS_VAR)
  private static boolean dot_space_receiver_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_space_receiver_1_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOT);
    result_ = result_ && dot_space_receiver_1_0_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER | CONSTANT | keyword_as_method | macro_interpolation | INSTANCE_VAR | CLASS_VAR
  private static boolean dot_space_receiver_1_0_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_space_receiver_1_0_0_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = keyword_as_method(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, INSTANCE_VAR);
    if (!result_) result_ = consumeToken(builder_, CLASS_VAR);
    return result_;
  }

  /* ********************************************************** */
  // dot_space_receiver bare_space_args [block]
  public static boolean dot_space_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_space_statement")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, DOT_SPACE_STATEMENT, "<dot space statement>");
    result_ = dot_space_receiver(builder_, level_ + 1);
    result_ = result_ && bare_space_args(builder_, level_ + 1);
    result_ = result_ && dot_space_statement_2(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // [block]
  private static boolean dot_space_statement_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "dot_space_statement_2")) return false;
    block(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // ELSE statement_list
  public static boolean else_clause(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "else_clause")) return false;
    if (!nextTokenIs(builder_, ELSE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ELSE);
    result_ = result_ && statement_list(builder_, level_ + 1);
    exit_section_(builder_, marker_, ELSE_CLAUSE, result_);
    return result_;
  }

  /* ********************************************************** */
  // ELSIF condition then_clause statement_list
  public static boolean elsif_clause(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "elsif_clause")) return false;
    if (!nextTokenIs(builder_, ELSIF)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ELSIF);
    result_ = result_ && condition(builder_, level_ + 1);
    result_ = result_ && then_clause(builder_, level_ + 1);
    result_ = result_ && statement_list(builder_, level_ + 1);
    exit_section_(builder_, marker_, ELSIF_CLAUSE, result_);
    return result_;
  }

  /* ********************************************************** */
  // ENSURE statement_list
  public static boolean ensure_clause(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "ensure_clause")) return false;
    if (!nextTokenIs(builder_, ENSURE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ENSURE);
    result_ = result_ && statement_list(builder_, level_ + 1);
    exit_section_(builder_, marker_, ENSURE_CLAUSE, result_);
    return result_;
  }

  /* ********************************************************** */
  // enum_member*
  public static boolean enum_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "enum_body")) return false;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, ENUM_BODY, "<enum body>");
    while (true) {
      int pos_ = current_position_(builder_);
      if (!enum_member(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "enum_body", pos_)) break;
    }
    exit_section_(builder_, level_, marker_, true, false, null);
    return true;
  }

  /* ********************************************************** */
  // class_var_access ASSIGN NLS expression
  static boolean enum_class_var(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "enum_class_var")) return false;
    if (!nextTokenIs(builder_, "", AT, CLASS_VAR)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = class_var_access(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, ASSIGN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (CONSTANT | macro_interpolation) [ASSIGN expression]
  public static boolean enum_constant(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "enum_constant")) return false;
    if (!nextTokenIs(builder_, "<enum constant>", CONSTANT, MACRO_INTERPOLATION_BEGIN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, ENUM_CONSTANT, "<enum constant>");
    result_ = enum_constant_0(builder_, level_ + 1);
    result_ = result_ && enum_constant_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // CONSTANT | macro_interpolation
  private static boolean enum_constant_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "enum_constant_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    return result_;
  }

  // [ASSIGN expression]
  private static boolean enum_constant_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "enum_constant_1")) return false;
    enum_constant_1_0(builder_, level_ + 1);
    return true;
  }

  // ASSIGN expression
  private static boolean enum_constant_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "enum_constant_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ASSIGN);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // ENUM type_name [COLON type_reference] enum_body END
  public static boolean enum_definition(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "enum_definition")) return false;
    if (!nextTokenIs(builder_, ENUM)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, ENUM_DEFINITION, null);
    result_ = consumeToken(builder_, ENUM);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, type_name(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, enum_definition_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, enum_body(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, END) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [COLON type_reference]
  private static boolean enum_definition_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "enum_definition_2")) return false;
    enum_definition_2_0(builder_, level_ + 1);
    return true;
  }

  // COLON type_reference
  private static boolean enum_definition_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "enum_definition_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // NEWLINE | SEMICOLON | annotation_usage | enum_constant | method_definition | macro_control | enum_class_var | visibility_modifier
  static boolean enum_member(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "enum_member")) return false;
    boolean result_;
    result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    if (!result_) result_ = annotation_usage(builder_, level_ + 1);
    if (!result_) result_ = enum_constant(builder_, level_ + 1);
    if (!result_) result_ = method_definition(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = enum_class_var(builder_, level_ + 1);
    if (!result_) result_ = visibility_modifier(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // BACKSLASH macro_control
  //                           | BACKSLASH macro_interpolation
  public static boolean escaped_macro_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "escaped_macro_statement")) return false;
    if (!nextTokenIs(builder_, BACKSLASH)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = escaped_macro_statement_0(builder_, level_ + 1);
    if (!result_) result_ = escaped_macro_statement_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, ESCAPED_MACRO_STATEMENT, result_);
    return result_;
  }

  // BACKSLASH macro_control
  private static boolean escaped_macro_statement_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "escaped_macro_statement_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, BACKSLASH);
    result_ = result_ && macro_control(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // BACKSLASH macro_interpolation
  private static boolean escaped_macro_statement_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "escaped_macro_statement_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, BACKSLASH);
    result_ = result_ && macro_interpolation(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // or_expression [QUESTION NLS (assignment | expression | bare_command_expression) NLS COLON NLS (assignment | expression | bare_command_expression) &(RPAREN | COMMA | NEWLINE | SEMICOLON | RBRACKET | RBRACE | END | DO | IF | UNLESS | WHILE | UNTIL | RESCUE | THEN | ELSE | ELSIF | MACRO_INTERPOLATION_END | STRING_INTERPOLATION_END | endOfFile)]
  public static boolean expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _COLLAPSE_, EXPRESSION, "<expression>");
    result_ = or_expression(builder_, level_ + 1);
    result_ = result_ && expression_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // [QUESTION NLS (assignment | expression | bare_command_expression) NLS COLON NLS (assignment | expression | bare_command_expression) &(RPAREN | COMMA | NEWLINE | SEMICOLON | RBRACKET | RBRACE | END | DO | IF | UNLESS | WHILE | UNTIL | RESCUE | THEN | ELSE | ELSIF | MACRO_INTERPOLATION_END | STRING_INTERPOLATION_END | endOfFile)]
  private static boolean expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_1")) return false;
    expression_1_0(builder_, level_ + 1);
    return true;
  }

  // QUESTION NLS (assignment | expression | bare_command_expression) NLS COLON NLS (assignment | expression | bare_command_expression) &(RPAREN | COMMA | NEWLINE | SEMICOLON | RBRACKET | RBRACE | END | DO | IF | UNLESS | WHILE | UNTIL | RESCUE | THEN | ELSE | ELSIF | MACRO_INTERPOLATION_END | STRING_INTERPOLATION_END | endOfFile)
  private static boolean expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, QUESTION);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression_1_0_2(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression_1_0_6(builder_, level_ + 1);
    result_ = result_ && expression_1_0_7(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // assignment | expression | bare_command_expression
  private static boolean expression_1_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_1_0_2")) return false;
    boolean result_;
    result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    if (!result_) result_ = bare_command_expression(builder_, level_ + 1);
    return result_;
  }

  // assignment | expression | bare_command_expression
  private static boolean expression_1_0_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_1_0_6")) return false;
    boolean result_;
    result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    if (!result_) result_ = bare_command_expression(builder_, level_ + 1);
    return result_;
  }

  // &(RPAREN | COMMA | NEWLINE | SEMICOLON | RBRACKET | RBRACE | END | DO | IF | UNLESS | WHILE | UNTIL | RESCUE | THEN | ELSE | ELSIF | MACRO_INTERPOLATION_END | STRING_INTERPOLATION_END | endOfFile)
  private static boolean expression_1_0_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_1_0_7")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = expression_1_0_7_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // RPAREN | COMMA | NEWLINE | SEMICOLON | RBRACKET | RBRACE | END | DO | IF | UNLESS | WHILE | UNTIL | RESCUE | THEN | ELSE | ELSIF | MACRO_INTERPOLATION_END | STRING_INTERPOLATION_END | endOfFile
  private static boolean expression_1_0_7_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_1_0_7_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, RPAREN);
    if (!result_) result_ = consumeToken(builder_, COMMA);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    if (!result_) result_ = consumeToken(builder_, RBRACKET);
    if (!result_) result_ = consumeToken(builder_, RBRACE);
    if (!result_) result_ = consumeToken(builder_, END);
    if (!result_) result_ = consumeToken(builder_, DO);
    if (!result_) result_ = consumeToken(builder_, IF);
    if (!result_) result_ = consumeToken(builder_, UNLESS);
    if (!result_) result_ = consumeToken(builder_, WHILE);
    if (!result_) result_ = consumeToken(builder_, UNTIL);
    if (!result_) result_ = consumeToken(builder_, RESCUE);
    if (!result_) result_ = consumeToken(builder_, THEN);
    if (!result_) result_ = consumeToken(builder_, ELSE);
    if (!result_) result_ = consumeToken(builder_, ELSIF);
    if (!result_) result_ = consumeToken(builder_, MACRO_INTERPOLATION_END);
    if (!result_) result_ = consumeToken(builder_, STRING_INTERPOLATION_END);
    if (!result_) result_ = parseEndOfFile(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // assign_op NLS? (assignment | expression)
  static boolean expression_assign_suffix(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_assign_suffix")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = assign_op(builder_, level_ + 1);
    result_ = result_ && expression_assign_suffix_1(builder_, level_ + 1);
    result_ = result_ && expression_assign_suffix_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS?
  private static boolean expression_assign_suffix_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_assign_suffix_1")) return false;
    NLS(builder_, level_ + 1);
    return true;
  }

  // assignment | expression
  private static boolean expression_assign_suffix_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_assign_suffix_2")) return false;
    boolean result_;
    result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // (assignment | expression | macro_control) ((NLS COMMA NLS heredoc_deferred_body* NLS !MACRO_CONTROL_BEGIN (assignment | expression)) | ([NLS COMMA] NLS macro_control [NLS (assignment | expression)]))* [NLS COMMA]
  public static boolean expression_list(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_list")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, EXPRESSION_LIST, "<expression list>");
    result_ = expression_list_0(builder_, level_ + 1);
    result_ = result_ && expression_list_1(builder_, level_ + 1);
    result_ = result_ && expression_list_2(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // assignment | expression | macro_control
  private static boolean expression_list_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_list_0")) return false;
    boolean result_;
    result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    return result_;
  }

  // ((NLS COMMA NLS heredoc_deferred_body* NLS !MACRO_CONTROL_BEGIN (assignment | expression)) | ([NLS COMMA] NLS macro_control [NLS (assignment | expression)]))*
  private static boolean expression_list_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_list_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!expression_list_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expression_list_1", pos_)) break;
    }
    return true;
  }

  // (NLS COMMA NLS heredoc_deferred_body* NLS !MACRO_CONTROL_BEGIN (assignment | expression)) | ([NLS COMMA] NLS macro_control [NLS (assignment | expression)])
  private static boolean expression_list_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_list_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expression_list_1_0_0(builder_, level_ + 1);
    if (!result_) result_ = expression_list_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS COMMA NLS heredoc_deferred_body* NLS !MACRO_CONTROL_BEGIN (assignment | expression)
  private static boolean expression_list_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_list_1_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression_list_1_0_0_3(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression_list_1_0_0_5(builder_, level_ + 1);
    result_ = result_ && expression_list_1_0_0_6(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // heredoc_deferred_body*
  private static boolean expression_list_1_0_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_list_1_0_0_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!heredoc_deferred_body(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expression_list_1_0_0_3", pos_)) break;
    }
    return true;
  }

  // !MACRO_CONTROL_BEGIN
  private static boolean expression_list_1_0_0_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_list_1_0_0_5")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, MACRO_CONTROL_BEGIN);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // assignment | expression
  private static boolean expression_list_1_0_0_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_list_1_0_0_6")) return false;
    boolean result_;
    result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  // [NLS COMMA] NLS macro_control [NLS (assignment | expression)]
  private static boolean expression_list_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_list_1_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expression_list_1_0_1_0(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && macro_control(builder_, level_ + 1);
    result_ = result_ && expression_list_1_0_1_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [NLS COMMA]
  private static boolean expression_list_1_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_list_1_0_1_0")) return false;
    expression_list_1_0_1_0_0(builder_, level_ + 1);
    return true;
  }

  // NLS COMMA
  private static boolean expression_list_1_0_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_list_1_0_1_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [NLS (assignment | expression)]
  private static boolean expression_list_1_0_1_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_list_1_0_1_3")) return false;
    expression_list_1_0_1_3_0(builder_, level_ + 1);
    return true;
  }

  // NLS (assignment | expression)
  private static boolean expression_list_1_0_1_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_list_1_0_1_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && expression_list_1_0_1_3_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // assignment | expression
  private static boolean expression_list_1_0_1_3_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_list_1_0_1_3_0_1")) return false;
    boolean result_;
    result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  // [NLS COMMA]
  private static boolean expression_list_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_list_2")) return false;
    expression_list_2_0(builder_, level_ + 1);
    return true;
  }

  // NLS COMMA
  private static boolean expression_list_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_list_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // IDENTIFIER | CONSTANT | STRING_LITERAL | INTEGER_LITERAL | FLOAT_LITERAL | CHAR_LITERAL
  //                                | SYMBOL_LITERAL | NIL | TRUE | FALSE | SELF | SUPER | PREVIOUS_DEF
  //                                | INSTANCE_VAR | CLASS_VAR | GLOBAL_VAR
  //                                | LPAREN | LBRACKET | LBRACE
  //                                | PERCENT_LITERAL_BEGIN | PERCENT_SYMBOL_BEGIN
  //                                | HEREDOC_START | HEREDOC_START_STACKED | COMMAND_BEGIN | REGEX_BEGIN | MACRO_INTERPOLATION_BEGIN
  static boolean expression_start_lookahead(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_start_lookahead")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = consumeToken(builder_, STRING_LITERAL);
    if (!result_) result_ = consumeToken(builder_, INTEGER_LITERAL);
    if (!result_) result_ = consumeToken(builder_, FLOAT_LITERAL);
    if (!result_) result_ = consumeToken(builder_, CHAR_LITERAL);
    if (!result_) result_ = consumeToken(builder_, SYMBOL_LITERAL);
    if (!result_) result_ = consumeToken(builder_, NIL);
    if (!result_) result_ = consumeToken(builder_, TRUE);
    if (!result_) result_ = consumeToken(builder_, FALSE);
    if (!result_) result_ = consumeToken(builder_, SELF);
    if (!result_) result_ = consumeToken(builder_, SUPER);
    if (!result_) result_ = consumeToken(builder_, PREVIOUS_DEF);
    if (!result_) result_ = consumeToken(builder_, INSTANCE_VAR);
    if (!result_) result_ = consumeToken(builder_, CLASS_VAR);
    if (!result_) result_ = consumeToken(builder_, GLOBAL_VAR);
    if (!result_) result_ = consumeToken(builder_, LPAREN);
    if (!result_) result_ = consumeToken(builder_, LBRACKET);
    if (!result_) result_ = consumeToken(builder_, LBRACE);
    if (!result_) result_ = consumeToken(builder_, PERCENT_LITERAL_BEGIN);
    if (!result_) result_ = consumeToken(builder_, PERCENT_SYMBOL_BEGIN);
    if (!result_) result_ = consumeToken(builder_, HEREDOC_START);
    if (!result_) result_ = consumeToken(builder_, HEREDOC_START_STACKED);
    if (!result_) result_ = consumeToken(builder_, COMMAND_BEGIN);
    if (!result_) result_ = consumeToken(builder_, REGEX_BEGIN);
    if (!result_) result_ = consumeToken(builder_, MACRO_INTERPOLATION_BEGIN);
    return result_;
  }

  /* ********************************************************** */
  // expression [expression_assign_suffix [postfix_modifier] | postfix_modifier]
  public static boolean expression_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_statement")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, EXPRESSION_STATEMENT, "<expression statement>");
    result_ = expression(builder_, level_ + 1);
    result_ = result_ && expression_statement_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // [expression_assign_suffix [postfix_modifier] | postfix_modifier]
  private static boolean expression_statement_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_statement_1")) return false;
    expression_statement_1_0(builder_, level_ + 1);
    return true;
  }

  // expression_assign_suffix [postfix_modifier] | postfix_modifier
  private static boolean expression_statement_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_statement_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expression_statement_1_0_0(builder_, level_ + 1);
    if (!result_) result_ = postfix_modifier(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // expression_assign_suffix [postfix_modifier]
  private static boolean expression_statement_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_statement_1_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expression_assign_suffix(builder_, level_ + 1);
    result_ = result_ && expression_statement_1_0_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [postfix_modifier]
  private static boolean expression_statement_1_0_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_statement_1_0_0_1")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // EXTEND (type_reference | SELF)
  public static boolean extend_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "extend_statement")) return false;
    if (!nextTokenIs(builder_, EXTEND)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, EXTEND_STATEMENT, null);
    result_ = consumeToken(builder_, EXTEND);
    pinned_ = result_; // pin = 1
    result_ = result_ && extend_statement_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // type_reference | SELF
  private static boolean extend_statement_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "extend_statement_1")) return false;
    boolean result_;
    result_ = type_reference(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, SELF);
    return result_;
  }

  /* ********************************************************** */
  // statement_list | (expression | when_clause | in_clause | macro_control | macro_control_token)+
  static boolean for_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "for_body")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = statement_list(builder_, level_ + 1);
    if (!result_) result_ = for_body_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (expression | when_clause | in_clause | macro_control | macro_control_token)+
  private static boolean for_body_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "for_body_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = for_body_1_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!for_body_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "for_body_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // expression | when_clause | in_clause | macro_control | macro_control_token
  private static boolean for_body_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "for_body_1_0")) return false;
    boolean result_;
    result_ = expression(builder_, level_ + 1);
    if (!result_) result_ = when_clause(builder_, level_ + 1);
    if (!result_) result_ = in_clause(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = macro_control_token(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // FOR IDENTIFIER (COMMA IDENTIFIER)* IN expression then_clause for_body END
  public static boolean for_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "for_statement")) return false;
    if (!nextTokenIs(builder_, FOR)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, FOR_STATEMENT, null);
    result_ = consumeTokens(builder_, 1, FOR, IDENTIFIER);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, for_statement_2(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, consumeToken(builder_, IN)) && result_;
    result_ = pinned_ && report_error_(builder_, expression(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, then_clause(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, for_body(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, END) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // (COMMA IDENTIFIER)*
  private static boolean for_statement_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "for_statement_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!for_statement_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "for_statement_2", pos_)) break;
    }
    return true;
  }

  // COMMA IDENTIFIER
  private static boolean for_statement_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "for_statement_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, COMMA, IDENTIFIER);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // PERCENT IDENTIFIER [LBRACE expression RBRACE]
  public static boolean fresh_var(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fresh_var")) return false;
    if (!nextTokenIs(builder_, PERCENT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, PERCENT, IDENTIFIER);
    result_ = result_ && fresh_var_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, FRESH_VAR, result_);
    return result_;
  }

  // [LBRACE expression RBRACE]
  private static boolean fresh_var_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fresh_var_2")) return false;
    fresh_var_2_0(builder_, level_ + 1);
    return true;
  }

  // LBRACE expression RBRACE
  private static boolean fresh_var_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fresh_var_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACE);
    result_ = result_ && expression(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // FUN interpolated_name [AT INTEGER_LITERAL] [ASSIGN (interpolated_name | string_expression)] [LPAREN NLS parameter_list NLS RPAREN] [COLON type_reference]
  public static boolean fun_definition(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fun_definition")) return false;
    if (!nextTokenIs(builder_, FUN)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, FUN_DEFINITION, null);
    result_ = consumeToken(builder_, FUN);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, interpolated_name(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, fun_definition_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, fun_definition_3(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, fun_definition_4(builder_, level_ + 1)) && result_;
    result_ = pinned_ && fun_definition_5(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [AT INTEGER_LITERAL]
  private static boolean fun_definition_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fun_definition_2")) return false;
    parseTokens(builder_, 0, AT, INTEGER_LITERAL);
    return true;
  }

  // [ASSIGN (interpolated_name | string_expression)]
  private static boolean fun_definition_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fun_definition_3")) return false;
    fun_definition_3_0(builder_, level_ + 1);
    return true;
  }

  // ASSIGN (interpolated_name | string_expression)
  private static boolean fun_definition_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fun_definition_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ASSIGN);
    result_ = result_ && fun_definition_3_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // interpolated_name | string_expression
  private static boolean fun_definition_3_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fun_definition_3_0_1")) return false;
    boolean result_;
    result_ = interpolated_name(builder_, level_ + 1);
    if (!result_) result_ = string_expression(builder_, level_ + 1);
    return result_;
  }

  // [LPAREN NLS parameter_list NLS RPAREN]
  private static boolean fun_definition_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fun_definition_4")) return false;
    fun_definition_4_0(builder_, level_ + 1);
    return true;
  }

  // LPAREN NLS parameter_list NLS RPAREN
  private static boolean fun_definition_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fun_definition_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && parameter_list(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [COLON type_reference]
  private static boolean fun_definition_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fun_definition_5")) return false;
    fun_definition_5_0(builder_, level_ + 1);
    return true;
  }

  // COLON type_reference
  private static boolean fun_definition_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fun_definition_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // LPAREN NLS expression (SEMICOLON NLS expression)* [assign_op NLS expression] [RESCUE expression] [(IF | UNLESS | WHILE | UNTIL) expression [expression_assign_suffix]] NLS RPAREN
  public static boolean grouped_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "grouped_expression")) return false;
    if (!nextTokenIs(builder_, LPAREN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    result_ = result_ && grouped_expression_3(builder_, level_ + 1);
    result_ = result_ && grouped_expression_4(builder_, level_ + 1);
    result_ = result_ && grouped_expression_5(builder_, level_ + 1);
    result_ = result_ && grouped_expression_6(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, GROUPED_EXPRESSION, result_);
    return result_;
  }

  // (SEMICOLON NLS expression)*
  private static boolean grouped_expression_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "grouped_expression_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!grouped_expression_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "grouped_expression_3", pos_)) break;
    }
    return true;
  }

  // SEMICOLON NLS expression
  private static boolean grouped_expression_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "grouped_expression_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, SEMICOLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [assign_op NLS expression]
  private static boolean grouped_expression_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "grouped_expression_4")) return false;
    grouped_expression_4_0(builder_, level_ + 1);
    return true;
  }

  // assign_op NLS expression
  private static boolean grouped_expression_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "grouped_expression_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = assign_op(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [RESCUE expression]
  private static boolean grouped_expression_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "grouped_expression_5")) return false;
    grouped_expression_5_0(builder_, level_ + 1);
    return true;
  }

  // RESCUE expression
  private static boolean grouped_expression_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "grouped_expression_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, RESCUE);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [(IF | UNLESS | WHILE | UNTIL) expression [expression_assign_suffix]]
  private static boolean grouped_expression_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "grouped_expression_6")) return false;
    grouped_expression_6_0(builder_, level_ + 1);
    return true;
  }

  // (IF | UNLESS | WHILE | UNTIL) expression [expression_assign_suffix]
  private static boolean grouped_expression_6_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "grouped_expression_6_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = grouped_expression_6_0_0(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    result_ = result_ && grouped_expression_6_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IF | UNLESS | WHILE | UNTIL
  private static boolean grouped_expression_6_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "grouped_expression_6_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IF);
    if (!result_) result_ = consumeToken(builder_, UNLESS);
    if (!result_) result_ = consumeToken(builder_, WHILE);
    if (!result_) result_ = consumeToken(builder_, UNTIL);
    return result_;
  }

  // [expression_assign_suffix]
  private static boolean grouped_expression_6_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "grouped_expression_6_0_2")) return false;
    expression_assign_suffix(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // grouped_expression bare_postfix_op*
  static boolean grouped_named_value(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "grouped_named_value")) return false;
    if (!nextTokenIs(builder_, LPAREN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = grouped_expression(builder_, level_ + 1);
    result_ = result_ && grouped_named_value_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // bare_postfix_op*
  private static boolean grouped_named_value_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "grouped_named_value_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_postfix_op(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "grouped_named_value_1", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // grouped_named_value
  //              | bracket_type_label
  //              // Value may be a setter-chain assignment (`code: (stack -
  //              // size).as(Int32*).value = type_id` — instructions.cr): the plain
  //              // `expression` commits on the receiver chain and orphans the
  //              // trailing `= tid` with no backtrack. `assignment` first
  //              // (fail-fast on non-assignables — plain values keep the
  //              // expression shape, goldens confirm). No new PSI type.
  //              | expression (DOUBLE_ARROW | COLON) (assignment | expression)
  public static boolean hash_entry(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, HASH_ENTRY, "<hash entry>");
    result_ = grouped_named_value(builder_, level_ + 1);
    if (!result_) result_ = bracket_type_label(builder_, level_ + 1);
    if (!result_) result_ = hash_entry_2(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // expression (DOUBLE_ARROW | COLON) (assignment | expression)
  private static boolean hash_entry_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expression(builder_, level_ + 1);
    result_ = result_ && hash_entry_2_1(builder_, level_ + 1);
    result_ = result_ && hash_entry_2_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // DOUBLE_ARROW | COLON
  private static boolean hash_entry_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_2_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, DOUBLE_ARROW);
    if (!result_) result_ = consumeToken(builder_, COLON);
    return result_;
  }

  // assignment | expression
  private static boolean hash_entry_2_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_2_2")) return false;
    boolean result_;
    result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // &MACRO_CONTROL_BEGIN (!RBRACE (macro_control | hash_entry | macro_interpolation | macro_control_token | COMMA | NEWLINE))+
  //                   // Line-break-separated entries without commas (`{a: {...}\n b:
  //                   // {...}}` — instructions.cr hash-of-hashes): real crystal
  //                   // treats a newline after a complete entry as a separator
  //                   // (verified 1.21.0 — `mc9` with-comma and `mc8` without both
  //                   // legal). Trailing-NEWLINE `each` guard: without it the
  //                   // `(NLS hash_entry)` arm matches EVERY entry boundary's
  //                   // newline then fails the entry, and PEG — no backtrack past
  //                   // a consumed repetition — drops the whole list (goldens
  //                   // regress). With the guard the arm only fires when an entry
  //                   // really follows (or `{%`, via the second arm).
  //                   | hash_entry ((NLS COMMA NLS heredoc_deferred_body* | NLS &hash_entry) NLS (hash_entry | macro_control) | NLS heredoc_deferred_body | NLS macro_control)* [NLS COMMA]
  public static boolean hash_entry_list(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, HASH_ENTRY_LIST, "<hash entry list>");
    result_ = hash_entry_list_0(builder_, level_ + 1);
    if (!result_) result_ = hash_entry_list_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // &MACRO_CONTROL_BEGIN (!RBRACE (macro_control | hash_entry | macro_interpolation | macro_control_token | COMMA | NEWLINE))+
  private static boolean hash_entry_list_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = hash_entry_list_0_0(builder_, level_ + 1);
    result_ = result_ && hash_entry_list_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &MACRO_CONTROL_BEGIN
  private static boolean hash_entry_list_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = consumeToken(builder_, MACRO_CONTROL_BEGIN);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (!RBRACE (macro_control | hash_entry | macro_interpolation | macro_control_token | COMMA | NEWLINE))+
  private static boolean hash_entry_list_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = hash_entry_list_0_1_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!hash_entry_list_0_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "hash_entry_list_0_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !RBRACE (macro_control | hash_entry | macro_interpolation | macro_control_token | COMMA | NEWLINE)
  private static boolean hash_entry_list_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = hash_entry_list_0_1_0_0(builder_, level_ + 1);
    result_ = result_ && hash_entry_list_0_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !RBRACE
  private static boolean hash_entry_list_0_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_0_1_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, RBRACE);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // macro_control | hash_entry | macro_interpolation | macro_control_token | COMMA | NEWLINE
  private static boolean hash_entry_list_0_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_0_1_0_1")) return false;
    boolean result_;
    result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = hash_entry(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    if (!result_) result_ = macro_control_token(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, COMMA);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    return result_;
  }

  // hash_entry ((NLS COMMA NLS heredoc_deferred_body* | NLS &hash_entry) NLS (hash_entry | macro_control) | NLS heredoc_deferred_body | NLS macro_control)* [NLS COMMA]
  private static boolean hash_entry_list_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = hash_entry(builder_, level_ + 1);
    result_ = result_ && hash_entry_list_1_1(builder_, level_ + 1);
    result_ = result_ && hash_entry_list_1_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ((NLS COMMA NLS heredoc_deferred_body* | NLS &hash_entry) NLS (hash_entry | macro_control) | NLS heredoc_deferred_body | NLS macro_control)*
  private static boolean hash_entry_list_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_1_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!hash_entry_list_1_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "hash_entry_list_1_1", pos_)) break;
    }
    return true;
  }

  // (NLS COMMA NLS heredoc_deferred_body* | NLS &hash_entry) NLS (hash_entry | macro_control) | NLS heredoc_deferred_body | NLS macro_control
  private static boolean hash_entry_list_1_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_1_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = hash_entry_list_1_1_0_0(builder_, level_ + 1);
    if (!result_) result_ = hash_entry_list_1_1_0_1(builder_, level_ + 1);
    if (!result_) result_ = hash_entry_list_1_1_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS COMMA NLS heredoc_deferred_body* | NLS &hash_entry) NLS (hash_entry | macro_control)
  private static boolean hash_entry_list_1_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_1_1_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = hash_entry_list_1_1_0_0_0(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && hash_entry_list_1_1_0_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS COMMA NLS heredoc_deferred_body* | NLS &hash_entry
  private static boolean hash_entry_list_1_1_0_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_1_1_0_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = hash_entry_list_1_1_0_0_0_0(builder_, level_ + 1);
    if (!result_) result_ = hash_entry_list_1_1_0_0_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS COMMA NLS heredoc_deferred_body*
  private static boolean hash_entry_list_1_1_0_0_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_1_1_0_0_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && hash_entry_list_1_1_0_0_0_0_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // heredoc_deferred_body*
  private static boolean hash_entry_list_1_1_0_0_0_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_1_1_0_0_0_0_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!heredoc_deferred_body(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "hash_entry_list_1_1_0_0_0_0_3", pos_)) break;
    }
    return true;
  }

  // NLS &hash_entry
  private static boolean hash_entry_list_1_1_0_0_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_1_1_0_0_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && hash_entry_list_1_1_0_0_0_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &hash_entry
  private static boolean hash_entry_list_1_1_0_0_0_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_1_1_0_0_0_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = hash_entry(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // hash_entry | macro_control
  private static boolean hash_entry_list_1_1_0_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_1_1_0_0_2")) return false;
    boolean result_;
    result_ = hash_entry(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    return result_;
  }

  // NLS heredoc_deferred_body
  private static boolean hash_entry_list_1_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_1_1_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && heredoc_deferred_body(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS macro_control
  private static boolean hash_entry_list_1_1_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_1_1_0_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && macro_control(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [NLS COMMA]
  private static boolean hash_entry_list_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_1_2")) return false;
    hash_entry_list_1_2_0(builder_, level_ + 1);
    return true;
  }

  // NLS COMMA
  private static boolean hash_entry_list_1_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_entry_list_1_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // LBRACE NLS [hash_entry_list] NLS heredoc_deferred_body* NLS RBRACE [OF type_reference DOUBLE_ARROW type_reference] heredoc_deferred_body*
  public static boolean hash_literal(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_literal")) return false;
    if (!nextTokenIs(builder_, LBRACE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACE);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && hash_literal_2(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && hash_literal_4(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACE);
    result_ = result_ && hash_literal_7(builder_, level_ + 1);
    result_ = result_ && hash_literal_8(builder_, level_ + 1);
    exit_section_(builder_, marker_, HASH_LITERAL, result_);
    return result_;
  }

  // [hash_entry_list]
  private static boolean hash_literal_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_literal_2")) return false;
    hash_entry_list(builder_, level_ + 1);
    return true;
  }

  // heredoc_deferred_body*
  private static boolean hash_literal_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_literal_4")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!heredoc_deferred_body(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "hash_literal_4", pos_)) break;
    }
    return true;
  }

  // [OF type_reference DOUBLE_ARROW type_reference]
  private static boolean hash_literal_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_literal_7")) return false;
    hash_literal_7_0(builder_, level_ + 1);
    return true;
  }

  // OF type_reference DOUBLE_ARROW type_reference
  private static boolean hash_literal_7_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_literal_7_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, OF);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DOUBLE_ARROW);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // heredoc_deferred_body*
  private static boolean hash_literal_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hash_literal_8")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!heredoc_deferred_body(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "hash_literal_8", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // (HEREDOC_CONTENT | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END)* HEREDOC_END
  public static boolean heredoc_deferred_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "heredoc_deferred_body")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, HEREDOC_DEFERRED_BODY, "<heredoc deferred body>");
    result_ = heredoc_deferred_body_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, HEREDOC_END);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (HEREDOC_CONTENT | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END)*
  private static boolean heredoc_deferred_body_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "heredoc_deferred_body_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!heredoc_deferred_body_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "heredoc_deferred_body_0", pos_)) break;
    }
    return true;
  }

  // HEREDOC_CONTENT | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END
  private static boolean heredoc_deferred_body_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "heredoc_deferred_body_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, HEREDOC_CONTENT);
    if (!result_) result_ = consumeToken(builder_, STRING_ESCAPE);
    if (!result_) result_ = heredoc_deferred_body_0_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END
  private static boolean heredoc_deferred_body_0_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "heredoc_deferred_body_0_0_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STRING_INTERPOLATION_BEGIN);
    result_ = result_ && interpolation_expression(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, STRING_INTERPOLATION_END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // HEREDOC_START (HEREDOC_CONTENT | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END)* HEREDOC_END?
  //                   | HEREDOC_START_STACKED
  public static boolean heredoc_literal(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "heredoc_literal")) return false;
    if (!nextTokenIs(builder_, "<heredoc literal>", HEREDOC_START, HEREDOC_START_STACKED)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, HEREDOC_LITERAL, "<heredoc literal>");
    result_ = heredoc_literal_0(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, HEREDOC_START_STACKED);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // HEREDOC_START (HEREDOC_CONTENT | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END)* HEREDOC_END?
  private static boolean heredoc_literal_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "heredoc_literal_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, HEREDOC_START);
    result_ = result_ && heredoc_literal_0_1(builder_, level_ + 1);
    result_ = result_ && heredoc_literal_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (HEREDOC_CONTENT | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END)*
  private static boolean heredoc_literal_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "heredoc_literal_0_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!heredoc_literal_0_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "heredoc_literal_0_1", pos_)) break;
    }
    return true;
  }

  // HEREDOC_CONTENT | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END
  private static boolean heredoc_literal_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "heredoc_literal_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, HEREDOC_CONTENT);
    if (!result_) result_ = consumeToken(builder_, STRING_ESCAPE);
    if (!result_) result_ = heredoc_literal_0_1_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END
  private static boolean heredoc_literal_0_1_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "heredoc_literal_0_1_0_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STRING_INTERPOLATION_BEGIN);
    result_ = result_ && interpolation_expression(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, STRING_INTERPOLATION_END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // HEREDOC_END?
  private static boolean heredoc_literal_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "heredoc_literal_0_2")) return false;
    consumeToken(builder_, HEREDOC_END);
    return true;
  }

  /* ********************************************************** */
  // IF condition then_clause statement_list elsif_clause* [else_clause] END
  public static boolean if_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "if_statement")) return false;
    if (!nextTokenIs(builder_, IF)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, IF_STATEMENT, null);
    result_ = consumeToken(builder_, IF);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, condition(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, then_clause(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, statement_list(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, if_statement_4(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, if_statement_5(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, END) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // elsif_clause*
  private static boolean if_statement_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "if_statement_4")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!elsif_clause(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "if_statement_4", pos_)) break;
    }
    return true;
  }

  // [else_clause]
  private static boolean if_statement_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "if_statement_5")) return false;
    else_clause(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // DOT (AS | AS_QUESTION | IS_A) LPAREN NLS type_reference NLS RPAREN
  //                        // `macro_interpolation` covers a method name spliced by `{{...}}`
  //                        // (`&.{{ name }}?(...)` — a generated visitor guard): the `&.` form
  //                        // reaches this rule, so the segment list needs the same arm
  //                        // `dot_call_access` has.
  //                        | DOT (IDENTIFIER | CONSTANT | keyword_as_method | macro_interpolation | INSTANCE_VAR | CLASS_VAR | CASE_EQ | operator_method_name | BANG) [call_args] (LBRACKET NLS [range_argument_list] RBRACKET [QUESTION])* [bare_argument_list] [block]
  //                        | DOT LBRACKET NLS [range_argument_list] RBRACKET [QUESTION] [assign_op expression]
  public static boolean implicit_object_call(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call")) return false;
    if (!nextTokenIs(builder_, DOT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = implicit_object_call_0(builder_, level_ + 1);
    if (!result_) result_ = implicit_object_call_1(builder_, level_ + 1);
    if (!result_) result_ = implicit_object_call_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, IMPLICIT_OBJECT_CALL, result_);
    return result_;
  }

  // DOT (AS | AS_QUESTION | IS_A) LPAREN NLS type_reference NLS RPAREN
  private static boolean implicit_object_call_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOT);
    result_ = result_ && implicit_object_call_0_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // AS | AS_QUESTION | IS_A
  private static boolean implicit_object_call_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call_0_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, AS);
    if (!result_) result_ = consumeToken(builder_, AS_QUESTION);
    if (!result_) result_ = consumeToken(builder_, IS_A);
    return result_;
  }

  // DOT (IDENTIFIER | CONSTANT | keyword_as_method | macro_interpolation | INSTANCE_VAR | CLASS_VAR | CASE_EQ | operator_method_name | BANG) [call_args] (LBRACKET NLS [range_argument_list] RBRACKET [QUESTION])* [bare_argument_list] [block]
  private static boolean implicit_object_call_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOT);
    result_ = result_ && implicit_object_call_1_1(builder_, level_ + 1);
    result_ = result_ && implicit_object_call_1_2(builder_, level_ + 1);
    result_ = result_ && implicit_object_call_1_3(builder_, level_ + 1);
    result_ = result_ && implicit_object_call_1_4(builder_, level_ + 1);
    result_ = result_ && implicit_object_call_1_5(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER | CONSTANT | keyword_as_method | macro_interpolation | INSTANCE_VAR | CLASS_VAR | CASE_EQ | operator_method_name | BANG
  private static boolean implicit_object_call_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call_1_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = keyword_as_method(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, INSTANCE_VAR);
    if (!result_) result_ = consumeToken(builder_, CLASS_VAR);
    if (!result_) result_ = consumeToken(builder_, CASE_EQ);
    if (!result_) result_ = operator_method_name(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, BANG);
    return result_;
  }

  // [call_args]
  private static boolean implicit_object_call_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call_1_2")) return false;
    call_args(builder_, level_ + 1);
    return true;
  }

  // (LBRACKET NLS [range_argument_list] RBRACKET [QUESTION])*
  private static boolean implicit_object_call_1_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call_1_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!implicit_object_call_1_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "implicit_object_call_1_3", pos_)) break;
    }
    return true;
  }

  // LBRACKET NLS [range_argument_list] RBRACKET [QUESTION]
  private static boolean implicit_object_call_1_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call_1_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACKET);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && implicit_object_call_1_3_0_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACKET);
    result_ = result_ && implicit_object_call_1_3_0_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [range_argument_list]
  private static boolean implicit_object_call_1_3_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call_1_3_0_2")) return false;
    range_argument_list(builder_, level_ + 1);
    return true;
  }

  // [QUESTION]
  private static boolean implicit_object_call_1_3_0_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call_1_3_0_4")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // [bare_argument_list]
  private static boolean implicit_object_call_1_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call_1_4")) return false;
    bare_argument_list(builder_, level_ + 1);
    return true;
  }

  // [block]
  private static boolean implicit_object_call_1_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call_1_5")) return false;
    block(builder_, level_ + 1);
    return true;
  }

  // DOT LBRACKET NLS [range_argument_list] RBRACKET [QUESTION] [assign_op expression]
  private static boolean implicit_object_call_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, DOT, LBRACKET);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && implicit_object_call_2_3(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACKET);
    result_ = result_ && implicit_object_call_2_5(builder_, level_ + 1);
    result_ = result_ && implicit_object_call_2_6(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [range_argument_list]
  private static boolean implicit_object_call_2_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call_2_3")) return false;
    range_argument_list(builder_, level_ + 1);
    return true;
  }

  // [QUESTION]
  private static boolean implicit_object_call_2_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call_2_5")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // [assign_op expression]
  private static boolean implicit_object_call_2_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call_2_6")) return false;
    implicit_object_call_2_6_0(builder_, level_ + 1);
    return true;
  }

  // assign_op expression
  private static boolean implicit_object_call_2_6_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "implicit_object_call_2_6_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = assign_op(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // IN tuple_literal [IF expression] then_clause statement_list
  //             | IN expression_list [IF expression] then_clause statement_list
  //             | IN DOT macro_interpolation [call_args | bare_argument_list] [IF expression] then_clause statement_list
  public static boolean in_clause(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "in_clause")) return false;
    if (!nextTokenIs(builder_, IN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = in_clause_0(builder_, level_ + 1);
    if (!result_) result_ = in_clause_1(builder_, level_ + 1);
    if (!result_) result_ = in_clause_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, IN_CLAUSE, result_);
    return result_;
  }

  // IN tuple_literal [IF expression] then_clause statement_list
  private static boolean in_clause_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "in_clause_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, IN);
    result_ = result_ && tuple_literal(builder_, level_ + 1);
    result_ = result_ && in_clause_0_2(builder_, level_ + 1);
    result_ = result_ && then_clause(builder_, level_ + 1);
    result_ = result_ && statement_list(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [IF expression]
  private static boolean in_clause_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "in_clause_0_2")) return false;
    in_clause_0_2_0(builder_, level_ + 1);
    return true;
  }

  // IF expression
  private static boolean in_clause_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "in_clause_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, IF);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IN expression_list [IF expression] then_clause statement_list
  private static boolean in_clause_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "in_clause_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, IN);
    result_ = result_ && expression_list(builder_, level_ + 1);
    result_ = result_ && in_clause_1_2(builder_, level_ + 1);
    result_ = result_ && then_clause(builder_, level_ + 1);
    result_ = result_ && statement_list(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [IF expression]
  private static boolean in_clause_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "in_clause_1_2")) return false;
    in_clause_1_2_0(builder_, level_ + 1);
    return true;
  }

  // IF expression
  private static boolean in_clause_1_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "in_clause_1_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, IF);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IN DOT macro_interpolation [call_args | bare_argument_list] [IF expression] then_clause statement_list
  private static boolean in_clause_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "in_clause_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, IN, DOT);
    result_ = result_ && macro_interpolation(builder_, level_ + 1);
    result_ = result_ && in_clause_2_3(builder_, level_ + 1);
    result_ = result_ && in_clause_2_4(builder_, level_ + 1);
    result_ = result_ && then_clause(builder_, level_ + 1);
    result_ = result_ && statement_list(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [call_args | bare_argument_list]
  private static boolean in_clause_2_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "in_clause_2_3")) return false;
    in_clause_2_3_0(builder_, level_ + 1);
    return true;
  }

  // call_args | bare_argument_list
  private static boolean in_clause_2_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "in_clause_2_3_0")) return false;
    boolean result_;
    result_ = call_args(builder_, level_ + 1);
    if (!result_) result_ = bare_argument_list(builder_, level_ + 1);
    return result_;
  }

  // [IF expression]
  private static boolean in_clause_2_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "in_clause_2_4")) return false;
    in_clause_2_4_0(builder_, level_ + 1);
    return true;
  }

  // IF expression
  private static boolean in_clause_2_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "in_clause_2_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, IF);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // INCLUDE type_reference
  public static boolean include_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "include_statement")) return false;
    if (!nextTokenIs(builder_, INCLUDE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, INCLUDE_STATEMENT, null);
    result_ = consumeToken(builder_, INCLUDE);
    pinned_ = result_; // pin = 1
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // [QUESTION] assign_op NLS? (assignment | expression)
  static boolean index_assign_suffix(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "index_assign_suffix")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = index_assign_suffix_0(builder_, level_ + 1);
    result_ = result_ && assign_op(builder_, level_ + 1);
    result_ = result_ && index_assign_suffix_2(builder_, level_ + 1);
    result_ = result_ && index_assign_suffix_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [QUESTION]
  private static boolean index_assign_suffix_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "index_assign_suffix_0")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // NLS?
  private static boolean index_assign_suffix_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "index_assign_suffix_2")) return false;
    NLS(builder_, level_ + 1);
    return true;
  }

  // assignment | expression
  private static boolean index_assign_suffix_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "index_assign_suffix_3")) return false;
    boolean result_;
    result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // or_expression QUESTION expression COLON expression
  static boolean index_ternary(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "index_ternary")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = or_expression(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, QUESTION);
    result_ = result_ && expression(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // INSTANCE_SIZEOF LPAREN NLS type_reference NLS RPAREN
  public static boolean instance_sizeof_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_sizeof_expression")) return false;
    if (!nextTokenIs(builder_, INSTANCE_SIZEOF)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, INSTANCE_SIZEOF_EXPRESSION, null);
    result_ = consumeTokens(builder_, 1, INSTANCE_SIZEOF, LPAREN);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, NLS(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, type_reference(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, NLS(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, RPAREN) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // AT macro_interpolation | INSTANCE_VAR
  public static boolean instance_var_access(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_var_access")) return false;
    if (!nextTokenIs(builder_, "<instance var access>", AT, INSTANCE_VAR)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, INSTANCE_VAR_ACCESS, "<instance var access>");
    result_ = instance_var_access_0(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, INSTANCE_VAR);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // AT macro_interpolation
  private static boolean instance_var_access_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_var_access_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, AT);
    result_ = result_ && macro_interpolation(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // IDENTIFIER gluedInterpolation macro_interpolation (IDENTIFIER | CONSTANT | INTEGER_LITERAL)?
  static boolean interpolated_method_segment(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "interpolated_method_segment")) return false;
    if (!nextTokenIs(builder_, IDENTIFIER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, IDENTIFIER);
    result_ = result_ && parseGluedInterpolation(builder_, level_ + 1);
    result_ = result_ && macro_interpolation(builder_, level_ + 1);
    result_ = result_ && interpolated_method_segment_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (IDENTIFIER | CONSTANT | INTEGER_LITERAL)?
  private static boolean interpolated_method_segment_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "interpolated_method_segment_3")) return false;
    interpolated_method_segment_3_0(builder_, level_ + 1);
    return true;
  }

  // IDENTIFIER | CONSTANT | INTEGER_LITERAL
  private static boolean interpolated_method_segment_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "interpolated_method_segment_3_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = consumeToken(builder_, INTEGER_LITERAL);
    return result_;
  }

  /* ********************************************************** */
  // macro_interpolation (IDENTIFIER | CONSTANT)?
  //                               | (IDENTIFIER | CONSTANT | keyword_as_method) (macro_interpolation (IDENTIFIER | CONSTANT)?)*
  static boolean interpolated_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "interpolated_name")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = interpolated_name_0(builder_, level_ + 1);
    if (!result_) result_ = interpolated_name_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // macro_interpolation (IDENTIFIER | CONSTANT)?
  private static boolean interpolated_name_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "interpolated_name_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_interpolation(builder_, level_ + 1);
    result_ = result_ && interpolated_name_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (IDENTIFIER | CONSTANT)?
  private static boolean interpolated_name_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "interpolated_name_0_1")) return false;
    interpolated_name_0_1_0(builder_, level_ + 1);
    return true;
  }

  // IDENTIFIER | CONSTANT
  private static boolean interpolated_name_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "interpolated_name_0_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    return result_;
  }

  // (IDENTIFIER | CONSTANT | keyword_as_method) (macro_interpolation (IDENTIFIER | CONSTANT)?)*
  private static boolean interpolated_name_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "interpolated_name_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = interpolated_name_1_0(builder_, level_ + 1);
    result_ = result_ && interpolated_name_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER | CONSTANT | keyword_as_method
  private static boolean interpolated_name_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "interpolated_name_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = keyword_as_method(builder_, level_ + 1);
    return result_;
  }

  // (macro_interpolation (IDENTIFIER | CONSTANT)?)*
  private static boolean interpolated_name_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "interpolated_name_1_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!interpolated_name_1_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "interpolated_name_1_1", pos_)) break;
    }
    return true;
  }

  // macro_interpolation (IDENTIFIER | CONSTANT)?
  private static boolean interpolated_name_1_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "interpolated_name_1_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_interpolation(builder_, level_ + 1);
    result_ = result_ && interpolated_name_1_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (IDENTIFIER | CONSTANT)?
  private static boolean interpolated_name_1_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "interpolated_name_1_1_0_1")) return false;
    interpolated_name_1_1_0_1_0(builder_, level_ + 1);
    return true;
  }

  // IDENTIFIER | CONSTANT
  private static boolean interpolated_name_1_1_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "interpolated_name_1_1_0_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    return result_;
  }

  /* ********************************************************** */
  // (assignment | expression) [postfix_modifier]
  static boolean interpolation_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "interpolation_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = interpolation_expression_0(builder_, level_ + 1);
    result_ = result_ && interpolation_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // assignment | expression
  private static boolean interpolation_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "interpolation_expression_0")) return false;
    boolean result_;
    result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  // [postfix_modifier]
  private static boolean interpolation_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "interpolation_expression_1")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // ABSTRACT | ALIAS | ANNOTATION | AS | AS_QUESTION | ASM
  //                             | BEGIN | BREAK
  //                             | CASE | CLASS
  //                             | DEF | DO
  //                             | ELSE | ELSIF | END | ENSURE | ENUM | EXTEND
  //                             | FALSE | FOR | FORALL | FUN
  //                             | IF | IN | INCLUDE | INSTANCE_SIZEOF | IS_A
  //                             | LIB
  //                             | MACRO | MODULE
  //                             | NEXT | NIL | NIL_QUESTION
  //                             | OF | OFFSETOF | OUT
  //                             | POINTEROF | PREVIOUS_DEF | PRIVATE | PROTECTED
  //                             | RECORD | REQUIRE | RESCUE | RESPONDS_TO | RETURN
  //                             | SELECT | SELF | SIZEOF | STRUCT | SUPER
  //                             | THEN | TRUE | TYPEOF
  //                             | UNINITIALIZED | UNION | UNLESS | UNTIL
  //                             | VERBATIM
  //                             | WHEN | WHILE | WITH
  //                             | YIELD
  //                             | PLUS | MINUS | STAR | SLASH | PERCENT | DOUBLE_STAR
  //                             | EQ | NEQ | LT | GT | LTE | GTE | SPACESHIP
  //                             | LSHIFT | RSHIFT | AMPERSAND | PIPE | CARET | TILDE
  //                             | DOUBLE_SLASH
  static boolean keyword_as_method(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "keyword_as_method")) return false;
    boolean result_;
    result_ = consumeToken(builder_, ABSTRACT);
    if (!result_) result_ = consumeToken(builder_, ALIAS);
    if (!result_) result_ = consumeToken(builder_, ANNOTATION);
    if (!result_) result_ = consumeToken(builder_, AS);
    if (!result_) result_ = consumeToken(builder_, AS_QUESTION);
    if (!result_) result_ = consumeToken(builder_, ASM);
    if (!result_) result_ = consumeToken(builder_, BEGIN);
    if (!result_) result_ = consumeToken(builder_, BREAK);
    if (!result_) result_ = consumeToken(builder_, CASE);
    if (!result_) result_ = consumeToken(builder_, CLASS);
    if (!result_) result_ = consumeToken(builder_, DEF);
    if (!result_) result_ = consumeToken(builder_, DO);
    if (!result_) result_ = consumeToken(builder_, ELSE);
    if (!result_) result_ = consumeToken(builder_, ELSIF);
    if (!result_) result_ = consumeToken(builder_, END);
    if (!result_) result_ = consumeToken(builder_, ENSURE);
    if (!result_) result_ = consumeToken(builder_, ENUM);
    if (!result_) result_ = consumeToken(builder_, EXTEND);
    if (!result_) result_ = consumeToken(builder_, FALSE);
    if (!result_) result_ = consumeToken(builder_, FOR);
    if (!result_) result_ = consumeToken(builder_, FORALL);
    if (!result_) result_ = consumeToken(builder_, FUN);
    if (!result_) result_ = consumeToken(builder_, IF);
    if (!result_) result_ = consumeToken(builder_, IN);
    if (!result_) result_ = consumeToken(builder_, INCLUDE);
    if (!result_) result_ = consumeToken(builder_, INSTANCE_SIZEOF);
    if (!result_) result_ = consumeToken(builder_, IS_A);
    if (!result_) result_ = consumeToken(builder_, LIB);
    if (!result_) result_ = consumeToken(builder_, MACRO);
    if (!result_) result_ = consumeToken(builder_, MODULE);
    if (!result_) result_ = consumeToken(builder_, NEXT);
    if (!result_) result_ = consumeToken(builder_, NIL);
    if (!result_) result_ = consumeToken(builder_, NIL_QUESTION);
    if (!result_) result_ = consumeToken(builder_, OF);
    if (!result_) result_ = consumeToken(builder_, OFFSETOF);
    if (!result_) result_ = consumeToken(builder_, OUT);
    if (!result_) result_ = consumeToken(builder_, POINTEROF);
    if (!result_) result_ = consumeToken(builder_, PREVIOUS_DEF);
    if (!result_) result_ = consumeToken(builder_, PRIVATE);
    if (!result_) result_ = consumeToken(builder_, PROTECTED);
    if (!result_) result_ = consumeToken(builder_, RECORD);
    if (!result_) result_ = consumeToken(builder_, REQUIRE);
    if (!result_) result_ = consumeToken(builder_, RESCUE);
    if (!result_) result_ = consumeToken(builder_, RESPONDS_TO);
    if (!result_) result_ = consumeToken(builder_, RETURN);
    if (!result_) result_ = consumeToken(builder_, SELECT);
    if (!result_) result_ = consumeToken(builder_, SELF);
    if (!result_) result_ = consumeToken(builder_, SIZEOF);
    if (!result_) result_ = consumeToken(builder_, STRUCT);
    if (!result_) result_ = consumeToken(builder_, SUPER);
    if (!result_) result_ = consumeToken(builder_, THEN);
    if (!result_) result_ = consumeToken(builder_, TRUE);
    if (!result_) result_ = consumeToken(builder_, TYPEOF);
    if (!result_) result_ = consumeToken(builder_, UNINITIALIZED);
    if (!result_) result_ = consumeToken(builder_, UNION);
    if (!result_) result_ = consumeToken(builder_, UNLESS);
    if (!result_) result_ = consumeToken(builder_, UNTIL);
    if (!result_) result_ = consumeToken(builder_, VERBATIM);
    if (!result_) result_ = consumeToken(builder_, WHEN);
    if (!result_) result_ = consumeToken(builder_, WHILE);
    if (!result_) result_ = consumeToken(builder_, WITH);
    if (!result_) result_ = consumeToken(builder_, YIELD);
    if (!result_) result_ = consumeToken(builder_, PLUS);
    if (!result_) result_ = consumeToken(builder_, MINUS);
    if (!result_) result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, SLASH);
    if (!result_) result_ = consumeToken(builder_, PERCENT);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR);
    if (!result_) result_ = consumeToken(builder_, EQ);
    if (!result_) result_ = consumeToken(builder_, NEQ);
    if (!result_) result_ = consumeToken(builder_, LT);
    if (!result_) result_ = consumeToken(builder_, GT);
    if (!result_) result_ = consumeToken(builder_, LTE);
    if (!result_) result_ = consumeToken(builder_, GTE);
    if (!result_) result_ = consumeToken(builder_, SPACESHIP);
    if (!result_) result_ = consumeToken(builder_, LSHIFT);
    if (!result_) result_ = consumeToken(builder_, RSHIFT);
    if (!result_) result_ = consumeToken(builder_, AMPERSAND);
    if (!result_) result_ = consumeToken(builder_, PIPE);
    if (!result_) result_ = consumeToken(builder_, CARET);
    if (!result_) result_ = consumeToken(builder_, TILDE);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_SLASH);
    return result_;
  }

  /* ********************************************************** */
  // WHEN | TYPE | IN | OUT | AS | OF | SELF | NEXT | CLASS | LIB | FUN | END | DO | IF | THEN | ELSE | MACRO
  //                                   | ABSTRACT | ALIAS | ASM | BEGIN | BREAK | CASE | DEF | ELSIF | ENSURE | ENUM | EXTEND | FALSE | FOR | FORALL | INCLUDE | IS_A | MODULE | NIL | NIL_QUESTION | OFFSETOF | POINTEROF | PRIVATE | PROTECTED | RECORD | REQUIRE | RESCUE | RESPONDS_TO | RETURN | SELECT | SIZEOF | STRUCT | SUPER | TRUE | TYPEOF | UNINITIALIZED | UNION | UNLESS | UNTIL | VERBATIM | WHILE | WITH | YIELD | PREVIOUS_DEF | INSTANCE_SIZEOF
  static boolean keyword_as_record_field(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "keyword_as_record_field")) return false;
    boolean result_;
    result_ = consumeToken(builder_, WHEN);
    if (!result_) result_ = consumeToken(builder_, TYPE);
    if (!result_) result_ = consumeToken(builder_, IN);
    if (!result_) result_ = consumeToken(builder_, OUT);
    if (!result_) result_ = consumeToken(builder_, AS);
    if (!result_) result_ = consumeToken(builder_, OF);
    if (!result_) result_ = consumeToken(builder_, SELF);
    if (!result_) result_ = consumeToken(builder_, NEXT);
    if (!result_) result_ = consumeToken(builder_, CLASS);
    if (!result_) result_ = consumeToken(builder_, LIB);
    if (!result_) result_ = consumeToken(builder_, FUN);
    if (!result_) result_ = consumeToken(builder_, END);
    if (!result_) result_ = consumeToken(builder_, DO);
    if (!result_) result_ = consumeToken(builder_, IF);
    if (!result_) result_ = consumeToken(builder_, THEN);
    if (!result_) result_ = consumeToken(builder_, ELSE);
    if (!result_) result_ = consumeToken(builder_, MACRO);
    if (!result_) result_ = consumeToken(builder_, ABSTRACT);
    if (!result_) result_ = consumeToken(builder_, ALIAS);
    if (!result_) result_ = consumeToken(builder_, ASM);
    if (!result_) result_ = consumeToken(builder_, BEGIN);
    if (!result_) result_ = consumeToken(builder_, BREAK);
    if (!result_) result_ = consumeToken(builder_, CASE);
    if (!result_) result_ = consumeToken(builder_, DEF);
    if (!result_) result_ = consumeToken(builder_, ELSIF);
    if (!result_) result_ = consumeToken(builder_, ENSURE);
    if (!result_) result_ = consumeToken(builder_, ENUM);
    if (!result_) result_ = consumeToken(builder_, EXTEND);
    if (!result_) result_ = consumeToken(builder_, FALSE);
    if (!result_) result_ = consumeToken(builder_, FOR);
    if (!result_) result_ = consumeToken(builder_, FORALL);
    if (!result_) result_ = consumeToken(builder_, INCLUDE);
    if (!result_) result_ = consumeToken(builder_, IS_A);
    if (!result_) result_ = consumeToken(builder_, MODULE);
    if (!result_) result_ = consumeToken(builder_, NIL);
    if (!result_) result_ = consumeToken(builder_, NIL_QUESTION);
    if (!result_) result_ = consumeToken(builder_, OFFSETOF);
    if (!result_) result_ = consumeToken(builder_, POINTEROF);
    if (!result_) result_ = consumeToken(builder_, PRIVATE);
    if (!result_) result_ = consumeToken(builder_, PROTECTED);
    if (!result_) result_ = consumeToken(builder_, RECORD);
    if (!result_) result_ = consumeToken(builder_, REQUIRE);
    if (!result_) result_ = consumeToken(builder_, RESCUE);
    if (!result_) result_ = consumeToken(builder_, RESPONDS_TO);
    if (!result_) result_ = consumeToken(builder_, RETURN);
    if (!result_) result_ = consumeToken(builder_, SELECT);
    if (!result_) result_ = consumeToken(builder_, SIZEOF);
    if (!result_) result_ = consumeToken(builder_, STRUCT);
    if (!result_) result_ = consumeToken(builder_, SUPER);
    if (!result_) result_ = consumeToken(builder_, TRUE);
    if (!result_) result_ = consumeToken(builder_, TYPEOF);
    if (!result_) result_ = consumeToken(builder_, UNINITIALIZED);
    if (!result_) result_ = consumeToken(builder_, UNION);
    if (!result_) result_ = consumeToken(builder_, UNLESS);
    if (!result_) result_ = consumeToken(builder_, UNTIL);
    if (!result_) result_ = consumeToken(builder_, VERBATIM);
    if (!result_) result_ = consumeToken(builder_, WHILE);
    if (!result_) result_ = consumeToken(builder_, WITH);
    if (!result_) result_ = consumeToken(builder_, YIELD);
    if (!result_) result_ = consumeToken(builder_, PREVIOUS_DEF);
    if (!result_) result_ = consumeToken(builder_, INSTANCE_SIZEOF);
    return result_;
  }

  /* ********************************************************** */
  // lib_member*
  public static boolean lib_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lib_body")) return false;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, LIB_BODY, "<lib body>");
    while (true) {
      int pos_ = current_position_(builder_);
      if (!lib_member(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "lib_body", pos_)) break;
    }
    exit_section_(builder_, level_, marker_, true, false, null);
    return true;
  }

  /* ********************************************************** */
  // LIB CONSTANT lib_body END
  public static boolean lib_definition(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lib_definition")) return false;
    if (!nextTokenIs(builder_, LIB)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, LIB_DEFINITION, null);
    result_ = consumeTokens(builder_, 1, LIB, CONSTANT);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, lib_body(builder_, level_ + 1));
    result_ = pinned_ && consumeToken(builder_, END) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // GLOBAL_VAR [ASSIGN primary_expression] COLON type_reference
  public static boolean lib_external_var(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lib_external_var")) return false;
    if (!nextTokenIs(builder_, GLOBAL_VAR)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, GLOBAL_VAR);
    result_ = result_ && lib_external_var_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, LIB_EXTERNAL_VAR, result_);
    return result_;
  }

  // [ASSIGN primary_expression]
  private static boolean lib_external_var_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lib_external_var_1")) return false;
    lib_external_var_1_0(builder_, level_ + 1);
    return true;
  }

  // ASSIGN primary_expression
  private static boolean lib_external_var_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lib_external_var_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ASSIGN);
    result_ = result_ && primary_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (IDENTIFIER | CONSTANT | keyword_as_method) COLON type_reference
  public static boolean lib_field(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lib_field")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, LIB_FIELD, "<lib field>");
    result_ = lib_field_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // IDENTIFIER | CONSTANT | keyword_as_method
  private static boolean lib_field_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lib_field_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = keyword_as_method(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // NEWLINE | SEMICOLON | annotation_usage | macro_control | fun_definition | type_alias_lib | lib_type_alias | lib_struct_definition | lib_union_definition | enum_definition | lib_external_var | lib_field | constant_assignment | include_statement | extend_statement
  static boolean lib_member(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lib_member")) return false;
    boolean result_;
    result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    if (!result_) result_ = annotation_usage(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = fun_definition(builder_, level_ + 1);
    if (!result_) result_ = type_alias_lib(builder_, level_ + 1);
    if (!result_) result_ = lib_type_alias(builder_, level_ + 1);
    if (!result_) result_ = lib_struct_definition(builder_, level_ + 1);
    if (!result_) result_ = lib_union_definition(builder_, level_ + 1);
    if (!result_) result_ = enum_definition(builder_, level_ + 1);
    if (!result_) result_ = lib_external_var(builder_, level_ + 1);
    if (!result_) result_ = lib_field(builder_, level_ + 1);
    if (!result_) result_ = constant_assignment(builder_, level_ + 1);
    if (!result_) result_ = include_statement(builder_, level_ + 1);
    if (!result_) result_ = extend_statement(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // STRUCT CONSTANT lib_body END
  //                         | STRUCT CONSTANT NEWLINE
  public static boolean lib_struct_definition(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lib_struct_definition")) return false;
    if (!nextTokenIs(builder_, STRUCT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = lib_struct_definition_0(builder_, level_ + 1);
    if (!result_) result_ = parseTokens(builder_, 0, STRUCT, CONSTANT, NEWLINE);
    exit_section_(builder_, marker_, LIB_STRUCT_DEFINITION, result_);
    return result_;
  }

  // STRUCT CONSTANT lib_body END
  private static boolean lib_struct_definition_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lib_struct_definition_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, STRUCT, CONSTANT);
    result_ = result_ && lib_body(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // IDENTIFIER CONSTANT ASSIGN type_reference
  //                  | TYPE CONSTANT ASSIGN type_reference
  public static boolean lib_type_alias(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lib_type_alias")) return false;
    if (!nextTokenIs(builder_, "<lib type alias>", IDENTIFIER, TYPE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, LIB_TYPE_ALIAS, "<lib type alias>");
    result_ = lib_type_alias_0(builder_, level_ + 1);
    if (!result_) result_ = lib_type_alias_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // IDENTIFIER CONSTANT ASSIGN type_reference
  private static boolean lib_type_alias_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lib_type_alias_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, IDENTIFIER, CONSTANT, ASSIGN);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // TYPE CONSTANT ASSIGN type_reference
  private static boolean lib_type_alias_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lib_type_alias_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, TYPE, CONSTANT, ASSIGN);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // UNION CONSTANT lib_body END
  //                        | UNION CONSTANT NEWLINE
  public static boolean lib_union_definition(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lib_union_definition")) return false;
    if (!nextTokenIs(builder_, UNION)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = lib_union_definition_0(builder_, level_ + 1);
    if (!result_) result_ = parseTokens(builder_, 0, UNION, CONSTANT, NEWLINE);
    exit_section_(builder_, marker_, LIB_UNION_DEFINITION, result_);
    return result_;
  }

  // UNION CONSTANT lib_body END
  private static boolean lib_union_definition_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lib_union_definition_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, UNION, CONSTANT);
    result_ = result_ && lib_body(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // INTEGER_LITERAL
  //                   | FLOAT_LITERAL
  //                   | CHAR_LITERAL
  //                   | string_expression
  //                   | symbol_string_expression
  //                   | SYMBOL_LITERAL
  //                   | bracket_type_label
  //                   // Symbol from macro interpolation (`:{{name.id}}` —
  //                   // colorize.cr: only legal inside `{% %}` in real crystal,
  //                   // accepted here as context-insensitive union, same
  //                   // precedent as `fun {{...}}` names. Disjoint first token
  //                   // (COLON): `::` lexes DOUBLE_COLON, named-arg/hash/ternary
  //                   // COLONs are consumed by their own rules — zero shape
  //                   // change elsewhere (goldens confirm).
  //                   | COLON macro_interpolation
  //                   | regex_expression
  //                   | command_expression
  //                   | NIL
  //                   | TRUE
  //                   | FALSE
  //                   | SELF
  //                   | SUPER
  //                   | PREVIOUS_DEF
  //                   | heredoc_literal
  //                   | percent_literal
  static boolean literal(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "literal")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, INTEGER_LITERAL);
    if (!result_) result_ = consumeToken(builder_, FLOAT_LITERAL);
    if (!result_) result_ = consumeToken(builder_, CHAR_LITERAL);
    if (!result_) result_ = string_expression(builder_, level_ + 1);
    if (!result_) result_ = symbol_string_expression(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, SYMBOL_LITERAL);
    if (!result_) result_ = bracket_type_label(builder_, level_ + 1);
    if (!result_) result_ = literal_7(builder_, level_ + 1);
    if (!result_) result_ = regex_expression(builder_, level_ + 1);
    if (!result_) result_ = command_expression(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, NIL);
    if (!result_) result_ = consumeToken(builder_, TRUE);
    if (!result_) result_ = consumeToken(builder_, FALSE);
    if (!result_) result_ = consumeToken(builder_, SELF);
    if (!result_) result_ = consumeToken(builder_, SUPER);
    if (!result_) result_ = consumeToken(builder_, PREVIOUS_DEF);
    if (!result_) result_ = heredoc_literal(builder_, level_ + 1);
    if (!result_) result_ = percent_literal(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // COLON macro_interpolation
  private static boolean literal_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "literal_7")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && macro_interpolation(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // macro_control (NLS (argument | macro_control | macro_interpolation))+
  static boolean macro_arg_splice(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_arg_splice")) return false;
    if (!nextTokenIs(builder_, MACRO_CONTROL_BEGIN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_control(builder_, level_ + 1);
    result_ = result_ && macro_arg_splice_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS (argument | macro_control | macro_interpolation))+
  private static boolean macro_arg_splice_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_arg_splice_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_arg_splice_1_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!macro_arg_splice_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "macro_arg_splice_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS (argument | macro_control | macro_interpolation)
  private static boolean macro_arg_splice_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_arg_splice_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && macro_arg_splice_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // argument | macro_control | macro_interpolation
  private static boolean macro_arg_splice_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_arg_splice_1_0_1")) return false;
    boolean result_;
    result_ = argument(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // LBRACKET NLS &MACRO_CONTROL_BEGIN (!RBRACKET (yield_bare_multiarg | yield_paren_expression | macro_control | macro_interpolation | expression | macro_control_token | COMMA | NEWLINE))+ NLS RBRACKET [OF type_reference array_of_tail?]
  public static boolean macro_array_tail(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_array_tail")) return false;
    if (!nextTokenIs(builder_, LBRACKET)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACKET);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && macro_array_tail_2(builder_, level_ + 1);
    result_ = result_ && macro_array_tail_3(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACKET);
    result_ = result_ && macro_array_tail_6(builder_, level_ + 1);
    exit_section_(builder_, marker_, MACRO_ARRAY_TAIL, result_);
    return result_;
  }

  // &MACRO_CONTROL_BEGIN
  private static boolean macro_array_tail_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_array_tail_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = consumeToken(builder_, MACRO_CONTROL_BEGIN);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (!RBRACKET (yield_bare_multiarg | yield_paren_expression | macro_control | macro_interpolation | expression | macro_control_token | COMMA | NEWLINE))+
  private static boolean macro_array_tail_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_array_tail_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_array_tail_3_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!macro_array_tail_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "macro_array_tail_3", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !RBRACKET (yield_bare_multiarg | yield_paren_expression | macro_control | macro_interpolation | expression | macro_control_token | COMMA | NEWLINE)
  private static boolean macro_array_tail_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_array_tail_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_array_tail_3_0_0(builder_, level_ + 1);
    result_ = result_ && macro_array_tail_3_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !RBRACKET
  private static boolean macro_array_tail_3_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_array_tail_3_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, RBRACKET);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // yield_bare_multiarg | yield_paren_expression | macro_control | macro_interpolation | expression | macro_control_token | COMMA | NEWLINE
  private static boolean macro_array_tail_3_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_array_tail_3_0_1")) return false;
    boolean result_;
    result_ = yield_bare_multiarg(builder_, level_ + 1);
    if (!result_) result_ = yield_paren_expression(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    if (!result_) result_ = macro_control_token(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, COMMA);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    return result_;
  }

  // [OF type_reference array_of_tail?]
  private static boolean macro_array_tail_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_array_tail_6")) return false;
    macro_array_tail_6_0(builder_, level_ + 1);
    return true;
  }

  // OF type_reference array_of_tail?
  private static boolean macro_array_tail_6_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_array_tail_6_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, OF);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && macro_array_tail_6_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // array_of_tail?
  private static boolean macro_array_tail_6_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_array_tail_6_0_2")) return false;
    array_of_tail(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // macro_body_element*
  public static boolean macro_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_body")) return false;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, MACRO_BODY, "<macro body>");
    while (true) {
      int pos_ = current_position_(builder_);
      if (!macro_body_element(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "macro_body", pos_)) break;
    }
    exit_section_(builder_, level_, marker_, true, false, null);
    return true;
  }

  /* ********************************************************** */
  // MACRO_BODY_CONTENT
  //                              | MACRO_FRESH_VAR
  //                              | macro_interpolation
  //                              | macro_control
  //                              | NEWLINE
  //                              // Escaped macro delimiters (`\{%`, `\{{` — big_int.cr,
  //                              // llvm.cr, ecr/macros.cr): the `\` suppresses
  //                              // immediate expansion; the content stays TEXT.
  //                              // The lexer already emits matching BEGIN tokens
  //                              // (pushState like the unescaped forms); here they
  //                              // parse as opaque body text — the matching ENDs
  //                              // ride the same rule (nesting via macro_control /
  //                              // macro_interpolation recursion stays balanced).
  //                              // The content soup mirrors macro_control's own
  //                              // (NOT macro_control_content*: after an escaped
  //                              // `{{n}}` the lexer emits MACRO_BODY_CONTENT for
  //                              // `}}` and bare `%`/`}` tokens, which the content
  //                              // rule rejects — verified 2026-09-16: the
  //                              // structured content alternative NEVER fires on
  //                              // `\{% if Int{{n}} == X %}`, only the soup does).
  //                              | BACKSLASH MACRO_CONTROL_BEGIN macro_escaped_content* MACRO_CONTROL_END
  //                              | BACKSLASH MACRO_INTERPOLATION_BEGIN (bare_command_expression | expression)? MACRO_INTERPOLATION_END
  static boolean macro_body_element(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_body_element")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, MACRO_BODY_CONTENT);
    if (!result_) result_ = consumeToken(builder_, MACRO_FRESH_VAR);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = macro_body_element_5(builder_, level_ + 1);
    if (!result_) result_ = macro_body_element_6(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // BACKSLASH MACRO_CONTROL_BEGIN macro_escaped_content* MACRO_CONTROL_END
  private static boolean macro_body_element_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_body_element_5")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, BACKSLASH, MACRO_CONTROL_BEGIN);
    result_ = result_ && macro_body_element_5_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, MACRO_CONTROL_END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // macro_escaped_content*
  private static boolean macro_body_element_5_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_body_element_5_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!macro_escaped_content(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "macro_body_element_5_2", pos_)) break;
    }
    return true;
  }

  // BACKSLASH MACRO_INTERPOLATION_BEGIN (bare_command_expression | expression)? MACRO_INTERPOLATION_END
  private static boolean macro_body_element_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_body_element_6")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, BACKSLASH, MACRO_INTERPOLATION_BEGIN);
    result_ = result_ && macro_body_element_6_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, MACRO_INTERPOLATION_END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (bare_command_expression | expression)?
  private static boolean macro_body_element_6_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_body_element_6_2")) return false;
    macro_body_element_6_2_0(builder_, level_ + 1);
    return true;
  }

  // bare_command_expression | expression
  private static boolean macro_body_element_6_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_body_element_6_2_0")) return false;
    boolean result_;
    result_ = bare_command_expression(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // macro_interpolation !binary_op_lookahead (bare_argument_list [block] | block)
  static boolean macro_callee_call(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_callee_call")) return false;
    if (!nextTokenIs(builder_, MACRO_INTERPOLATION_BEGIN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_interpolation(builder_, level_ + 1);
    result_ = result_ && macro_callee_call_1(builder_, level_ + 1);
    result_ = result_ && macro_callee_call_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !binary_op_lookahead
  private static boolean macro_callee_call_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_callee_call_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !binary_op_lookahead(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // bare_argument_list [block] | block
  private static boolean macro_callee_call_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_callee_call_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_callee_call_2_0(builder_, level_ + 1);
    if (!result_) result_ = block(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // bare_argument_list [block]
  private static boolean macro_callee_call_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_callee_call_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_argument_list(builder_, level_ + 1);
    result_ = result_ && macro_callee_call_2_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [block]
  private static boolean macro_callee_call_2_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_callee_call_2_0_1")) return false;
    block(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // MACRO_CONTROL_BEGIN macro_control_content* MACRO_CONTROL_END
  public static boolean macro_control(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_control")) return false;
    if (!nextTokenIs(builder_, MACRO_CONTROL_BEGIN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, MACRO_CONTROL_BEGIN);
    result_ = result_ && macro_control_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, MACRO_CONTROL_END);
    exit_section_(builder_, marker_, MACRO_CONTROL, result_);
    return result_;
  }

  // macro_control_content*
  private static boolean macro_control_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_control_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!macro_control_content(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "macro_control_1", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // macro_control_token | macro_control | macro_interpolation | macro_escaped_interpolation | macro_percent_literal | HEREDOC_START | HEREDOC_START_STACKED | HEREDOC_CONTENT | HEREDOC_END | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN | STRING_INTERPOLATION_END | BACKSLASH | fun_definition | lib_struct_definition | lib_union_definition | enum_definition | lib_external_var | lib_field | constant_assignment | type_alias_lib | lib_type_alias | annotation_usage
  //                               | for_statement
  static boolean macro_control_content(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_control_content")) return false;
    boolean result_;
    result_ = macro_control_token(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    if (!result_) result_ = macro_escaped_interpolation(builder_, level_ + 1);
    if (!result_) result_ = macro_percent_literal(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, HEREDOC_START);
    if (!result_) result_ = consumeToken(builder_, HEREDOC_START_STACKED);
    if (!result_) result_ = consumeToken(builder_, HEREDOC_CONTENT);
    if (!result_) result_ = consumeToken(builder_, HEREDOC_END);
    if (!result_) result_ = consumeToken(builder_, STRING_ESCAPE);
    if (!result_) result_ = consumeToken(builder_, STRING_INTERPOLATION_BEGIN);
    if (!result_) result_ = consumeToken(builder_, STRING_INTERPOLATION_END);
    if (!result_) result_ = consumeToken(builder_, BACKSLASH);
    if (!result_) result_ = fun_definition(builder_, level_ + 1);
    if (!result_) result_ = lib_struct_definition(builder_, level_ + 1);
    if (!result_) result_ = lib_union_definition(builder_, level_ + 1);
    if (!result_) result_ = enum_definition(builder_, level_ + 1);
    if (!result_) result_ = lib_external_var(builder_, level_ + 1);
    if (!result_) result_ = lib_field(builder_, level_ + 1);
    if (!result_) result_ = constant_assignment(builder_, level_ + 1);
    if (!result_) result_ = type_alias_lib(builder_, level_ + 1);
    if (!result_) result_ = lib_type_alias(builder_, level_ + 1);
    if (!result_) result_ = annotation_usage(builder_, level_ + 1);
    if (!result_) result_ = for_statement(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // IDENTIFIER | CONSTANT | INSTANCE_VAR | CLASS_VAR
  //                               | INTEGER_LITERAL | FLOAT_LITERAL | STRING_LITERAL | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN | STRING_INTERPOLATION_END
  //                               | SYMBOL_LITERAL | SYMBOL_COLON | CHAR_LITERAL
  //                               | TRUE | FALSE | NIL
  //                               | IF | ELSE | ELSIF | END | FOR | IN | UNLESS | BEGIN | YIELD | VERBATIM
  //                               | LPAREN | RPAREN | LBRACKET | RBRACKET | LBRACE | RBRACE | COMMA | DOT | COLON
  //                               | EQ | NEQ | LT | GT | LTE | GTE | OR_OR | AND_AND | PIPE | AMPERSAND
  //                               | ASSIGN | PLUS | MINUS | STAR | DOUBLE_STAR | SLASH | DOUBLE_SLASH | QUESTION | BANG | CARET | TILDE | DOTDOT | DOTDOTDOT
  //                               | LSHIFT | RSHIFT
  //                               | DOUBLE_COLON | PERCENT
  //                               | REGEX_BEGIN | REGEX_LITERAL | REGEX_END
  //                               | NEWLINE | SEMICOLON | HASH | AT | ARROW | ANNOTATION
  //                               | COMMAND_BEGIN | COMMAND_LITERAL | COMMAND_END
  //                               | MACRO_INTERPOLATION_BEGIN | MACRO_INTERPOLATION_END
  //                               | MACRO_BODY_CONTENT
  //                               | DO | DEF | CLASS | MODULE | STRUCT | ENUM | MACRO | RETURN | BREAK | NEXT
  //                               | THEN | WHEN | CASE | WHILE | UNTIL | RESCUE | ENSURE | FUN | LIB | TYPE | ALIAS
  //                               | AS | OF | IS_A | NIL_QUESTION | RESPONDS_TO | ABSTRACT | PROTECTED | PRIVATE
  //                               | SELECT | SUPER | PREVIOUS_DEF | WITH | UNION | EXTEND | INCLUDE | REQUIRE
  //                               | TYPEOF | SELF | ASM | FORALL | OUT | POINTEROF | SIZEOF | INSTANCE_SIZEOF
  //                               | OFFSETOF | UNINITIALIZED
  static boolean macro_control_token(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_control_token")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = consumeToken(builder_, INSTANCE_VAR);
    if (!result_) result_ = consumeToken(builder_, CLASS_VAR);
    if (!result_) result_ = consumeToken(builder_, INTEGER_LITERAL);
    if (!result_) result_ = consumeToken(builder_, FLOAT_LITERAL);
    if (!result_) result_ = consumeToken(builder_, STRING_LITERAL);
    if (!result_) result_ = consumeToken(builder_, STRING_ESCAPE);
    if (!result_) result_ = consumeToken(builder_, STRING_INTERPOLATION_BEGIN);
    if (!result_) result_ = consumeToken(builder_, STRING_INTERPOLATION_END);
    if (!result_) result_ = consumeToken(builder_, SYMBOL_LITERAL);
    if (!result_) result_ = consumeToken(builder_, SYMBOL_COLON);
    if (!result_) result_ = consumeToken(builder_, CHAR_LITERAL);
    if (!result_) result_ = consumeToken(builder_, TRUE);
    if (!result_) result_ = consumeToken(builder_, FALSE);
    if (!result_) result_ = consumeToken(builder_, NIL);
    if (!result_) result_ = consumeToken(builder_, IF);
    if (!result_) result_ = consumeToken(builder_, ELSE);
    if (!result_) result_ = consumeToken(builder_, ELSIF);
    if (!result_) result_ = consumeToken(builder_, END);
    if (!result_) result_ = consumeToken(builder_, FOR);
    if (!result_) result_ = consumeToken(builder_, IN);
    if (!result_) result_ = consumeToken(builder_, UNLESS);
    if (!result_) result_ = consumeToken(builder_, BEGIN);
    if (!result_) result_ = consumeToken(builder_, YIELD);
    if (!result_) result_ = consumeToken(builder_, VERBATIM);
    if (!result_) result_ = consumeToken(builder_, LPAREN);
    if (!result_) result_ = consumeToken(builder_, RPAREN);
    if (!result_) result_ = consumeToken(builder_, LBRACKET);
    if (!result_) result_ = consumeToken(builder_, RBRACKET);
    if (!result_) result_ = consumeToken(builder_, LBRACE);
    if (!result_) result_ = consumeToken(builder_, RBRACE);
    if (!result_) result_ = consumeToken(builder_, COMMA);
    if (!result_) result_ = consumeToken(builder_, DOT);
    if (!result_) result_ = consumeToken(builder_, COLON);
    if (!result_) result_ = consumeToken(builder_, EQ);
    if (!result_) result_ = consumeToken(builder_, NEQ);
    if (!result_) result_ = consumeToken(builder_, LT);
    if (!result_) result_ = consumeToken(builder_, GT);
    if (!result_) result_ = consumeToken(builder_, LTE);
    if (!result_) result_ = consumeToken(builder_, GTE);
    if (!result_) result_ = consumeToken(builder_, OR_OR);
    if (!result_) result_ = consumeToken(builder_, AND_AND);
    if (!result_) result_ = consumeToken(builder_, PIPE);
    if (!result_) result_ = consumeToken(builder_, AMPERSAND);
    if (!result_) result_ = consumeToken(builder_, ASSIGN);
    if (!result_) result_ = consumeToken(builder_, PLUS);
    if (!result_) result_ = consumeToken(builder_, MINUS);
    if (!result_) result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR);
    if (!result_) result_ = consumeToken(builder_, SLASH);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_SLASH);
    if (!result_) result_ = consumeToken(builder_, QUESTION);
    if (!result_) result_ = consumeToken(builder_, BANG);
    if (!result_) result_ = consumeToken(builder_, CARET);
    if (!result_) result_ = consumeToken(builder_, TILDE);
    if (!result_) result_ = consumeToken(builder_, DOTDOT);
    if (!result_) result_ = consumeToken(builder_, DOTDOTDOT);
    if (!result_) result_ = consumeToken(builder_, LSHIFT);
    if (!result_) result_ = consumeToken(builder_, RSHIFT);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_COLON);
    if (!result_) result_ = consumeToken(builder_, PERCENT);
    if (!result_) result_ = consumeToken(builder_, REGEX_BEGIN);
    if (!result_) result_ = consumeToken(builder_, REGEX_LITERAL);
    if (!result_) result_ = consumeToken(builder_, REGEX_END);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    if (!result_) result_ = consumeToken(builder_, HASH);
    if (!result_) result_ = consumeToken(builder_, AT);
    if (!result_) result_ = consumeToken(builder_, ARROW);
    if (!result_) result_ = consumeToken(builder_, ANNOTATION);
    if (!result_) result_ = consumeToken(builder_, COMMAND_BEGIN);
    if (!result_) result_ = consumeToken(builder_, COMMAND_LITERAL);
    if (!result_) result_ = consumeToken(builder_, COMMAND_END);
    if (!result_) result_ = consumeToken(builder_, MACRO_INTERPOLATION_BEGIN);
    if (!result_) result_ = consumeToken(builder_, MACRO_INTERPOLATION_END);
    if (!result_) result_ = consumeToken(builder_, MACRO_BODY_CONTENT);
    if (!result_) result_ = consumeToken(builder_, DO);
    if (!result_) result_ = consumeToken(builder_, DEF);
    if (!result_) result_ = consumeToken(builder_, CLASS);
    if (!result_) result_ = consumeToken(builder_, MODULE);
    if (!result_) result_ = consumeToken(builder_, STRUCT);
    if (!result_) result_ = consumeToken(builder_, ENUM);
    if (!result_) result_ = consumeToken(builder_, MACRO);
    if (!result_) result_ = consumeToken(builder_, RETURN);
    if (!result_) result_ = consumeToken(builder_, BREAK);
    if (!result_) result_ = consumeToken(builder_, NEXT);
    if (!result_) result_ = consumeToken(builder_, THEN);
    if (!result_) result_ = consumeToken(builder_, WHEN);
    if (!result_) result_ = consumeToken(builder_, CASE);
    if (!result_) result_ = consumeToken(builder_, WHILE);
    if (!result_) result_ = consumeToken(builder_, UNTIL);
    if (!result_) result_ = consumeToken(builder_, RESCUE);
    if (!result_) result_ = consumeToken(builder_, ENSURE);
    if (!result_) result_ = consumeToken(builder_, FUN);
    if (!result_) result_ = consumeToken(builder_, LIB);
    if (!result_) result_ = consumeToken(builder_, TYPE);
    if (!result_) result_ = consumeToken(builder_, ALIAS);
    if (!result_) result_ = consumeToken(builder_, AS);
    if (!result_) result_ = consumeToken(builder_, OF);
    if (!result_) result_ = consumeToken(builder_, IS_A);
    if (!result_) result_ = consumeToken(builder_, NIL_QUESTION);
    if (!result_) result_ = consumeToken(builder_, RESPONDS_TO);
    if (!result_) result_ = consumeToken(builder_, ABSTRACT);
    if (!result_) result_ = consumeToken(builder_, PROTECTED);
    if (!result_) result_ = consumeToken(builder_, PRIVATE);
    if (!result_) result_ = consumeToken(builder_, SELECT);
    if (!result_) result_ = consumeToken(builder_, SUPER);
    if (!result_) result_ = consumeToken(builder_, PREVIOUS_DEF);
    if (!result_) result_ = consumeToken(builder_, WITH);
    if (!result_) result_ = consumeToken(builder_, UNION);
    if (!result_) result_ = consumeToken(builder_, EXTEND);
    if (!result_) result_ = consumeToken(builder_, INCLUDE);
    if (!result_) result_ = consumeToken(builder_, REQUIRE);
    if (!result_) result_ = consumeToken(builder_, TYPEOF);
    if (!result_) result_ = consumeToken(builder_, SELF);
    if (!result_) result_ = consumeToken(builder_, ASM);
    if (!result_) result_ = consumeToken(builder_, FORALL);
    if (!result_) result_ = consumeToken(builder_, OUT);
    if (!result_) result_ = consumeToken(builder_, POINTEROF);
    if (!result_) result_ = consumeToken(builder_, SIZEOF);
    if (!result_) result_ = consumeToken(builder_, INSTANCE_SIZEOF);
    if (!result_) result_ = consumeToken(builder_, OFFSETOF);
    if (!result_) result_ = consumeToken(builder_, UNINITIALIZED);
    return result_;
  }

  /* ********************************************************** */
  // MACRO method_name [LPAREN NLS parameter_list NLS RPAREN] macro_body END
  public static boolean macro_definition(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_definition")) return false;
    if (!nextTokenIs(builder_, MACRO)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, MACRO_DEFINITION, null);
    result_ = consumeToken(builder_, MACRO);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, method_name(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, macro_definition_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, macro_body(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, END) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [LPAREN NLS parameter_list NLS RPAREN]
  private static boolean macro_definition_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_definition_2")) return false;
    macro_definition_2_0(builder_, level_ + 1);
    return true;
  }

  // LPAREN NLS parameter_list NLS RPAREN
  private static boolean macro_definition_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_definition_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && parameter_list(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // MACRO method_name [LPAREN NLS parameter_list NLS RPAREN] macro_body
  public static boolean macro_definition_open(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_definition_open")) return false;
    if (!nextTokenIs(builder_, MACRO)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, MACRO_DEFINITION_OPEN, null);
    result_ = consumeToken(builder_, MACRO);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, method_name(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, macro_definition_open_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && macro_body(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [LPAREN NLS parameter_list NLS RPAREN]
  private static boolean macro_definition_open_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_definition_open_2")) return false;
    macro_definition_open_2_0(builder_, level_ + 1);
    return true;
  }

  // LPAREN NLS parameter_list NLS RPAREN
  private static boolean macro_definition_open_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_definition_open_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && parameter_list(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // macro_control_token | macro_control | macro_interpolation | macro_escaped_interpolation | macro_percent_literal | HEREDOC_START | HEREDOC_START_STACKED | HEREDOC_CONTENT | HEREDOC_END | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN | STRING_INTERPOLATION_END | BACKSLASH | MACRO_BODY_CONTENT | MACRO_INTERPOLATION_BEGIN | MACRO_INTERPOLATION_END | NEWLINE | SEMICOLON
  //                              // Generated-code fragments the MACRO_BODY lexer
  //                              // leaves as structured tokens (they sit INSIDE
  //                              // macro text, so real crystal would reject them
  //                              // as code — verified illegal 1.21.0 — but the
  //                              // bodies are TEXT and the tokens must parse as
  //                              // SOMETHING): `=`/`(`/`)`/`[`/`]`/`]`-tails around
  //                              // `{{...}}` (`def f({{...}})`,
  //                              // `y = [{{...}}]` — macros.cr `record`). Each is
  //                              // a lone token element; the parser pairs them
  //                              // only by position, never as real syntax.
  //                              | ASSIGN
  //                              | LPAREN | RPAREN
  //                              | LBRACKET | RBRACKET
  static boolean macro_escaped_content(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_escaped_content")) return false;
    boolean result_;
    result_ = macro_control_token(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    if (!result_) result_ = macro_escaped_interpolation(builder_, level_ + 1);
    if (!result_) result_ = macro_percent_literal(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, HEREDOC_START);
    if (!result_) result_ = consumeToken(builder_, HEREDOC_START_STACKED);
    if (!result_) result_ = consumeToken(builder_, HEREDOC_CONTENT);
    if (!result_) result_ = consumeToken(builder_, HEREDOC_END);
    if (!result_) result_ = consumeToken(builder_, STRING_ESCAPE);
    if (!result_) result_ = consumeToken(builder_, STRING_INTERPOLATION_BEGIN);
    if (!result_) result_ = consumeToken(builder_, STRING_INTERPOLATION_END);
    if (!result_) result_ = consumeToken(builder_, BACKSLASH);
    if (!result_) result_ = consumeToken(builder_, MACRO_BODY_CONTENT);
    if (!result_) result_ = consumeToken(builder_, MACRO_INTERPOLATION_BEGIN);
    if (!result_) result_ = consumeToken(builder_, MACRO_INTERPOLATION_END);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    if (!result_) result_ = consumeToken(builder_, ASSIGN);
    if (!result_) result_ = consumeToken(builder_, LPAREN);
    if (!result_) result_ = consumeToken(builder_, RPAREN);
    if (!result_) result_ = consumeToken(builder_, LBRACKET);
    if (!result_) result_ = consumeToken(builder_, RBRACKET);
    return result_;
  }

  /* ********************************************************** */
  // MACRO_INTERPOLATION_BEGIN (macro_control_token | BACKSLASH | MACRO_BODY_CONTENT | MACRO_INTERPOLATION_BEGIN | MACRO_INTERPOLATION_END | NEWLINE)+
  static boolean macro_escaped_interpolation(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_escaped_interpolation")) return false;
    if (!nextTokenIs(builder_, MACRO_INTERPOLATION_BEGIN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, MACRO_INTERPOLATION_BEGIN);
    result_ = result_ && macro_escaped_interpolation_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (macro_control_token | BACKSLASH | MACRO_BODY_CONTENT | MACRO_INTERPOLATION_BEGIN | MACRO_INTERPOLATION_END | NEWLINE)+
  private static boolean macro_escaped_interpolation_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_escaped_interpolation_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_escaped_interpolation_1_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!macro_escaped_interpolation_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "macro_escaped_interpolation_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // macro_control_token | BACKSLASH | MACRO_BODY_CONTENT | MACRO_INTERPOLATION_BEGIN | MACRO_INTERPOLATION_END | NEWLINE
  private static boolean macro_escaped_interpolation_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_escaped_interpolation_1_0")) return false;
    boolean result_;
    result_ = macro_control_token(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, BACKSLASH);
    if (!result_) result_ = consumeToken(builder_, MACRO_BODY_CONTENT);
    if (!result_) result_ = consumeToken(builder_, MACRO_INTERPOLATION_BEGIN);
    if (!result_) result_ = consumeToken(builder_, MACRO_INTERPOLATION_END);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    return result_;
  }

  /* ********************************************************** */
  // &(MACRO_CONTROL_BEGIN (IF | UNLESS)) macro_control expression (macro_control expression)* macro_control
  static boolean macro_if_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_if_expression")) return false;
    if (!nextTokenIs(builder_, MACRO_CONTROL_BEGIN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_if_expression_0(builder_, level_ + 1);
    result_ = result_ && macro_control(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    result_ = result_ && macro_if_expression_3(builder_, level_ + 1);
    result_ = result_ && macro_control(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &(MACRO_CONTROL_BEGIN (IF | UNLESS))
  private static boolean macro_if_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_if_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = macro_if_expression_0_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // MACRO_CONTROL_BEGIN (IF | UNLESS)
  private static boolean macro_if_expression_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_if_expression_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, MACRO_CONTROL_BEGIN);
    result_ = result_ && macro_if_expression_0_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IF | UNLESS
  private static boolean macro_if_expression_0_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_if_expression_0_0_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IF);
    if (!result_) result_ = consumeToken(builder_, UNLESS);
    return result_;
  }

  // (macro_control expression)*
  private static boolean macro_if_expression_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_if_expression_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!macro_if_expression_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "macro_if_expression_3", pos_)) break;
    }
    return true;
  }

  // macro_control expression
  private static boolean macro_if_expression_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_if_expression_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_control(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // MACRO_INTERPOLATION_BEGIN NLS (bare_command_expression | expression) [postfix_modifier] NLS MACRO_INTERPOLATION_END
  //                       | MACRO_INTERPOLATION_BEGIN NLS (bare_command_expression | expression) [postfix_modifier] NLS RBRACE
  //                       // Macro-splat parameter (`def initialize({{ x.map ...
  //                       // end.splat }})` — macros.cr `record`): ILLEGAL in real
  //                       // crystal (verified 1.21.0: `unexpected token "{{"`),
  //                       // but macro bodies are TEXT — the lexer emits
  //                       // MACRO_BODY_CONTENT for the def text and the `{{` must
  //                       // parse as SOMETHING, or one error node orphans the
  //                       // whole macro tail. Tolerated leniency (same precedent
  //                       // as `{% %}` in `def` params, see docs/reports/wave-9-grammar.md).
  //                       // NLS inside (Reflect(X) in enumerable.cr puts `{{` /
  //                       // `}}` on their own lines): NLS is private (inlines, no
  //                       // shape change when absent).
  //                       | MACRO_INTERPOLATION_BEGIN NLS (bare_command_expression | expression)? NLS MACRO_INTERPOLATION_END
  public static boolean macro_interpolation(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_interpolation")) return false;
    if (!nextTokenIs(builder_, MACRO_INTERPOLATION_BEGIN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_interpolation_0(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation_1(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, MACRO_INTERPOLATION, result_);
    return result_;
  }

  // MACRO_INTERPOLATION_BEGIN NLS (bare_command_expression | expression) [postfix_modifier] NLS MACRO_INTERPOLATION_END
  private static boolean macro_interpolation_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_interpolation_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, MACRO_INTERPOLATION_BEGIN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && macro_interpolation_0_2(builder_, level_ + 1);
    result_ = result_ && macro_interpolation_0_3(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, MACRO_INTERPOLATION_END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // bare_command_expression | expression
  private static boolean macro_interpolation_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_interpolation_0_2")) return false;
    boolean result_;
    result_ = bare_command_expression(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  // [postfix_modifier]
  private static boolean macro_interpolation_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_interpolation_0_3")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  // MACRO_INTERPOLATION_BEGIN NLS (bare_command_expression | expression) [postfix_modifier] NLS RBRACE
  private static boolean macro_interpolation_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_interpolation_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, MACRO_INTERPOLATION_BEGIN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && macro_interpolation_1_2(builder_, level_ + 1);
    result_ = result_ && macro_interpolation_1_3(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // bare_command_expression | expression
  private static boolean macro_interpolation_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_interpolation_1_2")) return false;
    boolean result_;
    result_ = bare_command_expression(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  // [postfix_modifier]
  private static boolean macro_interpolation_1_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_interpolation_1_3")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  // MACRO_INTERPOLATION_BEGIN NLS (bare_command_expression | expression)? NLS MACRO_INTERPOLATION_END
  private static boolean macro_interpolation_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_interpolation_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, MACRO_INTERPOLATION_BEGIN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && macro_interpolation_2_2(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, MACRO_INTERPOLATION_END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (bare_command_expression | expression)?
  private static boolean macro_interpolation_2_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_interpolation_2_2")) return false;
    macro_interpolation_2_2_0(builder_, level_ + 1);
    return true;
  }

  // bare_command_expression | expression
  private static boolean macro_interpolation_2_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_interpolation_2_2_0")) return false;
    boolean result_;
    result_ = bare_command_expression(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // STRING_LITERAL | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END | SYMBOL_LITERAL | REGEX_LITERAL | COMMAND_LITERAL | NEWLINE
  static boolean macro_percent_content(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_percent_content")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STRING_LITERAL);
    if (!result_) result_ = consumeToken(builder_, STRING_ESCAPE);
    if (!result_) result_ = macro_percent_content_2(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, SYMBOL_LITERAL);
    if (!result_) result_ = consumeToken(builder_, REGEX_LITERAL);
    if (!result_) result_ = consumeToken(builder_, COMMAND_LITERAL);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END
  private static boolean macro_percent_content_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_percent_content_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STRING_INTERPOLATION_BEGIN);
    result_ = result_ && interpolation_expression(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, STRING_INTERPOLATION_END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // PERCENT_LITERAL_BEGIN macro_percent_content* PERCENT_LITERAL_END
  //                                 | PERCENT_SYMBOL_BEGIN macro_percent_symbol_content* PERCENT_SYMBOL_END
  static boolean macro_percent_literal(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_percent_literal")) return false;
    if (!nextTokenIs(builder_, "", PERCENT_LITERAL_BEGIN, PERCENT_SYMBOL_BEGIN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_percent_literal_0(builder_, level_ + 1);
    if (!result_) result_ = macro_percent_literal_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // PERCENT_LITERAL_BEGIN macro_percent_content* PERCENT_LITERAL_END
  private static boolean macro_percent_literal_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_percent_literal_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, PERCENT_LITERAL_BEGIN);
    result_ = result_ && macro_percent_literal_0_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, PERCENT_LITERAL_END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // macro_percent_content*
  private static boolean macro_percent_literal_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_percent_literal_0_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!macro_percent_content(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "macro_percent_literal_0_1", pos_)) break;
    }
    return true;
  }

  // PERCENT_SYMBOL_BEGIN macro_percent_symbol_content* PERCENT_SYMBOL_END
  private static boolean macro_percent_literal_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_percent_literal_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, PERCENT_SYMBOL_BEGIN);
    result_ = result_ && macro_percent_literal_1_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, PERCENT_SYMBOL_END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // macro_percent_symbol_content*
  private static boolean macro_percent_literal_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_percent_literal_1_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!macro_percent_symbol_content(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "macro_percent_literal_1_1", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // SYMBOL_LITERAL | NEWLINE
  static boolean macro_percent_symbol_content(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "macro_percent_symbol_content")) return false;
    if (!nextTokenIs(builder_, "", NEWLINE, SYMBOL_LITERAL)) return false;
    boolean result_;
    result_ = consumeToken(builder_, SYMBOL_LITERAL);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    return result_;
  }

  /* ********************************************************** */
  // statement_list rescue_clause+ [else_clause] [ensure_clause]
  //               | statement_list [else_clause] [ensure_clause]
  //               // `{% ... %}`-managed bodies (`{% begin %}`, macro-generated
  //               // `rescue`/`ensure` — http/server.cr `{% begin %} begin ...
  //               // ensure {% end %}` shape): raw macro controls interleave with
  //               // statements, so neither plain alternative commits. Fail-fast
  //               // `{%` guard keeps macro-free bodies on the plain paths.
  //               // The tail inlines (macro_control | statement_list)+ directly:
  //               // a named private rule would make GrammarKit emit a duplicate
  //               // flat+wrapper getStatementListList() overload pair that breaks
  //               // kotlinc (verified twice: tuple_literal, array_literal).
  //               | statement_list &(macro_control) (macro_control | statement_list)+ [rescue_clause+] [else_clause] [ensure_clause]
  public static boolean method_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, METHOD_BODY, "<method body>");
    result_ = method_body_0(builder_, level_ + 1);
    if (!result_) result_ = method_body_1(builder_, level_ + 1);
    if (!result_) result_ = method_body_2(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // statement_list rescue_clause+ [else_clause] [ensure_clause]
  private static boolean method_body_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = statement_list(builder_, level_ + 1);
    result_ = result_ && method_body_0_1(builder_, level_ + 1);
    result_ = result_ && method_body_0_2(builder_, level_ + 1);
    result_ = result_ && method_body_0_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // rescue_clause+
  private static boolean method_body_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = rescue_clause(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!rescue_clause(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "method_body_0_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [else_clause]
  private static boolean method_body_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body_0_2")) return false;
    else_clause(builder_, level_ + 1);
    return true;
  }

  // [ensure_clause]
  private static boolean method_body_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body_0_3")) return false;
    ensure_clause(builder_, level_ + 1);
    return true;
  }

  // statement_list [else_clause] [ensure_clause]
  private static boolean method_body_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = statement_list(builder_, level_ + 1);
    result_ = result_ && method_body_1_1(builder_, level_ + 1);
    result_ = result_ && method_body_1_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [else_clause]
  private static boolean method_body_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body_1_1")) return false;
    else_clause(builder_, level_ + 1);
    return true;
  }

  // [ensure_clause]
  private static boolean method_body_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body_1_2")) return false;
    ensure_clause(builder_, level_ + 1);
    return true;
  }

  // statement_list &(macro_control) (macro_control | statement_list)+ [rescue_clause+] [else_clause] [ensure_clause]
  private static boolean method_body_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = statement_list(builder_, level_ + 1);
    result_ = result_ && method_body_2_1(builder_, level_ + 1);
    result_ = result_ && method_body_2_2(builder_, level_ + 1);
    result_ = result_ && method_body_2_3(builder_, level_ + 1);
    result_ = result_ && method_body_2_4(builder_, level_ + 1);
    result_ = result_ && method_body_2_5(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &(macro_control)
  private static boolean method_body_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body_2_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = method_body_2_1_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (macro_control)
  private static boolean method_body_2_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body_2_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_control(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (macro_control | statement_list)+
  private static boolean method_body_2_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body_2_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = method_body_2_2_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!method_body_2_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "method_body_2_2", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // macro_control | statement_list
  private static boolean method_body_2_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body_2_2_0")) return false;
    boolean result_;
    result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = statement_list(builder_, level_ + 1);
    return result_;
  }

  // [rescue_clause+]
  private static boolean method_body_2_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body_2_3")) return false;
    method_body_2_3_0(builder_, level_ + 1);
    return true;
  }

  // rescue_clause+
  private static boolean method_body_2_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body_2_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = rescue_clause(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!rescue_clause(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "method_body_2_3_0", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [else_clause]
  private static boolean method_body_2_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body_2_4")) return false;
    else_clause(builder_, level_ + 1);
    return true;
  }

  // [ensure_clause]
  private static boolean method_body_2_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_body_2_5")) return false;
    ensure_clause(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // type_path call_args [block]
  //                          | [DOUBLE_COLON] (IDENTIFIER | CONSTANT | SELECT | UNION | RESPONDS_TO | IS_A | NIL_QUESTION) call_args [block]
  //                          | (IDENTIFIER | CONSTANT) block
  //                          | (SUPER | PREVIOUS_DEF) call_args [block]
  //                          | (SUPER | PREVIOUS_DEF) bare_argument_list
  //                          | (SUPER | PREVIOUS_DEF) block
  public static boolean method_call_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_call_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, METHOD_CALL_EXPRESSION, "<method call expression>");
    result_ = method_call_expression_0(builder_, level_ + 1);
    if (!result_) result_ = method_call_expression_1(builder_, level_ + 1);
    if (!result_) result_ = method_call_expression_2(builder_, level_ + 1);
    if (!result_) result_ = method_call_expression_3(builder_, level_ + 1);
    if (!result_) result_ = method_call_expression_4(builder_, level_ + 1);
    if (!result_) result_ = method_call_expression_5(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // type_path call_args [block]
  private static boolean method_call_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_call_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_path(builder_, level_ + 1);
    result_ = result_ && call_args(builder_, level_ + 1);
    result_ = result_ && method_call_expression_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [block]
  private static boolean method_call_expression_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_call_expression_0_2")) return false;
    block(builder_, level_ + 1);
    return true;
  }

  // [DOUBLE_COLON] (IDENTIFIER | CONSTANT | SELECT | UNION | RESPONDS_TO | IS_A | NIL_QUESTION) call_args [block]
  private static boolean method_call_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_call_expression_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = method_call_expression_1_0(builder_, level_ + 1);
    result_ = result_ && method_call_expression_1_1(builder_, level_ + 1);
    result_ = result_ && call_args(builder_, level_ + 1);
    result_ = result_ && method_call_expression_1_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [DOUBLE_COLON]
  private static boolean method_call_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_call_expression_1_0")) return false;
    consumeToken(builder_, DOUBLE_COLON);
    return true;
  }

  // IDENTIFIER | CONSTANT | SELECT | UNION | RESPONDS_TO | IS_A | NIL_QUESTION
  private static boolean method_call_expression_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_call_expression_1_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = consumeToken(builder_, SELECT);
    if (!result_) result_ = consumeToken(builder_, UNION);
    if (!result_) result_ = consumeToken(builder_, RESPONDS_TO);
    if (!result_) result_ = consumeToken(builder_, IS_A);
    if (!result_) result_ = consumeToken(builder_, NIL_QUESTION);
    return result_;
  }

  // [block]
  private static boolean method_call_expression_1_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_call_expression_1_3")) return false;
    block(builder_, level_ + 1);
    return true;
  }

  // (IDENTIFIER | CONSTANT) block
  private static boolean method_call_expression_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_call_expression_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = method_call_expression_2_0(builder_, level_ + 1);
    result_ = result_ && block(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER | CONSTANT
  private static boolean method_call_expression_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_call_expression_2_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    return result_;
  }

  // (SUPER | PREVIOUS_DEF) call_args [block]
  private static boolean method_call_expression_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_call_expression_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = method_call_expression_3_0(builder_, level_ + 1);
    result_ = result_ && call_args(builder_, level_ + 1);
    result_ = result_ && method_call_expression_3_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // SUPER | PREVIOUS_DEF
  private static boolean method_call_expression_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_call_expression_3_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, SUPER);
    if (!result_) result_ = consumeToken(builder_, PREVIOUS_DEF);
    return result_;
  }

  // [block]
  private static boolean method_call_expression_3_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_call_expression_3_2")) return false;
    block(builder_, level_ + 1);
    return true;
  }

  // (SUPER | PREVIOUS_DEF) bare_argument_list
  private static boolean method_call_expression_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_call_expression_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = method_call_expression_4_0(builder_, level_ + 1);
    result_ = result_ && bare_argument_list(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // SUPER | PREVIOUS_DEF
  private static boolean method_call_expression_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_call_expression_4_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, SUPER);
    if (!result_) result_ = consumeToken(builder_, PREVIOUS_DEF);
    return result_;
  }

  // (SUPER | PREVIOUS_DEF) block
  private static boolean method_call_expression_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_call_expression_5")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = method_call_expression_5_0(builder_, level_ + 1);
    result_ = result_ && block(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // SUPER | PREVIOUS_DEF
  private static boolean method_call_expression_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_call_expression_5_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, SUPER);
    if (!result_) result_ = consumeToken(builder_, PREVIOUS_DEF);
    return result_;
  }

  /* ********************************************************** */
  // DEF method_name [LPAREN NLS parameter_list NLS RPAREN] [COLON type_reference] [FORALL CONSTANT (COMMA CONSTANT)*] (NLS method_variant_header)* [method_body END]
  public static boolean method_definition(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_definition")) return false;
    if (!nextTokenIs(builder_, DEF)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, METHOD_DEFINITION, null);
    result_ = consumeToken(builder_, DEF);
    result_ = result_ && method_name(builder_, level_ + 1);
    pinned_ = result_; // pin = 2
    result_ = result_ && report_error_(builder_, method_definition_2(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, method_definition_3(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, method_definition_4(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, method_definition_5(builder_, level_ + 1)) && result_;
    result_ = pinned_ && method_definition_6(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [LPAREN NLS parameter_list NLS RPAREN]
  private static boolean method_definition_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_definition_2")) return false;
    method_definition_2_0(builder_, level_ + 1);
    return true;
  }

  // LPAREN NLS parameter_list NLS RPAREN
  private static boolean method_definition_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_definition_2_0")) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    pinned_ = result_; // pin = 2
    result_ = result_ && report_error_(builder_, parameter_list(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, NLS(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, RPAREN) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [COLON type_reference]
  private static boolean method_definition_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_definition_3")) return false;
    method_definition_3_0(builder_, level_ + 1);
    return true;
  }

  // COLON type_reference
  private static boolean method_definition_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_definition_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [FORALL CONSTANT (COMMA CONSTANT)*]
  private static boolean method_definition_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_definition_4")) return false;
    method_definition_4_0(builder_, level_ + 1);
    return true;
  }

  // FORALL CONSTANT (COMMA CONSTANT)*
  private static boolean method_definition_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_definition_4_0")) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = consumeTokens(builder_, 2, FORALL, CONSTANT);
    pinned_ = result_; // pin = 2
    result_ = result_ && method_definition_4_0_2(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // (COMMA CONSTANT)*
  private static boolean method_definition_4_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_definition_4_0_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!method_definition_4_0_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "method_definition_4_0_2", pos_)) break;
    }
    return true;
  }

  // COMMA CONSTANT
  private static boolean method_definition_4_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_definition_4_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 2, COMMA, CONSTANT);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS method_variant_header)*
  private static boolean method_definition_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_definition_5")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!method_definition_5_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "method_definition_5", pos_)) break;
    }
    return true;
  }

  // NLS method_variant_header
  private static boolean method_definition_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_definition_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && method_variant_header(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [method_body END]
  private static boolean method_definition_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_definition_6")) return false;
    method_definition_6_0(builder_, level_ + 1);
    return true;
  }

  // method_body END
  private static boolean method_definition_6_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_definition_6_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = method_body(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // IDENTIFIER [macro_interpolation] [BANG|QUESTION] [ASSIGN]
  //                       | type_path DOT (IDENTIFIER | CONSTANT | keyword_as_method | operator_method_name | macro_interpolation) [BANG|QUESTION] [ASSIGN]
  //                       | CONSTANT [macro_interpolation] [BANG|QUESTION] [ASSIGN]
  //                       | SELF DOT (IDENTIFIER [macro_interpolation] | CONSTANT | keyword_as_method | operator_method_name | macro_interpolation) [BANG|QUESTION] [ASSIGN]
  //                       // Operator `def` names (`def []`, `def []?`, `def []=`,
  //                       // `def !~`, `def ==` — array.cr/match_data.cr/string.cr):
  //                       // `[]` lexes as TWO tokens (LBRACKET RBRACKET), so the
  //                       // single-token operator_method_name arm can't match them.
  //                       // Disjoint first token (LBRACKET) — plain names keep
  //                       // their shapes (goldens confirm). Commits on the pair
  //                       // (fail-fast: `[` alone never matches a method name).
  //                       | LBRACKET RBRACKET [QUESTION | ASSIGN] [BANG|QUESTION]
  //                       // NOTE: the DOT-first form stays before the lone `{{a}}` form
  //                       // (PEG longer-first); the MacroSetter shape change comes from
  //                       // the new DOT AT / interpolated_method_segment alternatives in
  //                       // dot_call_access, which now attach `.{{...}}` as a postfix
  //                       // instead of an implicit-object bare arg.
  //                       | macro_interpolation DOT (IDENTIFIER | CONSTANT | keyword_as_method | operator_method_name | macro_interpolation) [BANG|QUESTION] [ASSIGN]
  //                       | macro_interpolation [BANG|QUESTION] [ASSIGN]
  //                       // PEG longer-first: operator_method_name precedes keyword_as_method
  //                       // because both match bare `&`/`+`/etc. single tokens, but only the
  //                       // operator rule has the longer `&{{op}}` / `!~` forms (`def &{{op.id}}`
  //                       // — primitives.cr). A bare-keyword match would commit first and leave
  //                       // the `{{...}}` unparsed.
  //                       | operator_method_name
  //                       | keyword_as_method [ASSIGN]
  //                       | macro_interpolation
  //                       // Backtick command-literal name (`def \`(command : String) : String`
  //                       // — process.cr; the lexer emits COMMAND_BEGIN without entering
  //                       // the BACKTICK state in method-name position, see Crystal.flex).
  //                       | COMMAND_BEGIN
  static boolean method_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = method_name_0(builder_, level_ + 1);
    if (!result_) result_ = method_name_1(builder_, level_ + 1);
    if (!result_) result_ = method_name_2(builder_, level_ + 1);
    if (!result_) result_ = method_name_3(builder_, level_ + 1);
    if (!result_) result_ = method_name_4(builder_, level_ + 1);
    if (!result_) result_ = method_name_5(builder_, level_ + 1);
    if (!result_) result_ = method_name_6(builder_, level_ + 1);
    if (!result_) result_ = operator_method_name(builder_, level_ + 1);
    if (!result_) result_ = method_name_8(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, COMMAND_BEGIN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER [macro_interpolation] [BANG|QUESTION] [ASSIGN]
  private static boolean method_name_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, IDENTIFIER);
    result_ = result_ && method_name_0_1(builder_, level_ + 1);
    result_ = result_ && method_name_0_2(builder_, level_ + 1);
    result_ = result_ && method_name_0_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [macro_interpolation]
  private static boolean method_name_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_0_1")) return false;
    macro_interpolation(builder_, level_ + 1);
    return true;
  }

  // [BANG|QUESTION]
  private static boolean method_name_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_0_2")) return false;
    method_name_0_2_0(builder_, level_ + 1);
    return true;
  }

  // BANG|QUESTION
  private static boolean method_name_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_0_2_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, BANG);
    if (!result_) result_ = consumeToken(builder_, QUESTION);
    return result_;
  }

  // [ASSIGN]
  private static boolean method_name_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_0_3")) return false;
    consumeToken(builder_, ASSIGN);
    return true;
  }

  // type_path DOT (IDENTIFIER | CONSTANT | keyword_as_method | operator_method_name | macro_interpolation) [BANG|QUESTION] [ASSIGN]
  private static boolean method_name_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_path(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DOT);
    result_ = result_ && method_name_1_2(builder_, level_ + 1);
    result_ = result_ && method_name_1_3(builder_, level_ + 1);
    result_ = result_ && method_name_1_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER | CONSTANT | keyword_as_method | operator_method_name | macro_interpolation
  private static boolean method_name_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_1_2")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = keyword_as_method(builder_, level_ + 1);
    if (!result_) result_ = operator_method_name(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    return result_;
  }

  // [BANG|QUESTION]
  private static boolean method_name_1_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_1_3")) return false;
    method_name_1_3_0(builder_, level_ + 1);
    return true;
  }

  // BANG|QUESTION
  private static boolean method_name_1_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_1_3_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, BANG);
    if (!result_) result_ = consumeToken(builder_, QUESTION);
    return result_;
  }

  // [ASSIGN]
  private static boolean method_name_1_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_1_4")) return false;
    consumeToken(builder_, ASSIGN);
    return true;
  }

  // CONSTANT [macro_interpolation] [BANG|QUESTION] [ASSIGN]
  private static boolean method_name_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, CONSTANT);
    result_ = result_ && method_name_2_1(builder_, level_ + 1);
    result_ = result_ && method_name_2_2(builder_, level_ + 1);
    result_ = result_ && method_name_2_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [macro_interpolation]
  private static boolean method_name_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_2_1")) return false;
    macro_interpolation(builder_, level_ + 1);
    return true;
  }

  // [BANG|QUESTION]
  private static boolean method_name_2_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_2_2")) return false;
    method_name_2_2_0(builder_, level_ + 1);
    return true;
  }

  // BANG|QUESTION
  private static boolean method_name_2_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_2_2_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, BANG);
    if (!result_) result_ = consumeToken(builder_, QUESTION);
    return result_;
  }

  // [ASSIGN]
  private static boolean method_name_2_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_2_3")) return false;
    consumeToken(builder_, ASSIGN);
    return true;
  }

  // SELF DOT (IDENTIFIER [macro_interpolation] | CONSTANT | keyword_as_method | operator_method_name | macro_interpolation) [BANG|QUESTION] [ASSIGN]
  private static boolean method_name_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, SELF, DOT);
    result_ = result_ && method_name_3_2(builder_, level_ + 1);
    result_ = result_ && method_name_3_3(builder_, level_ + 1);
    result_ = result_ && method_name_3_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER [macro_interpolation] | CONSTANT | keyword_as_method | operator_method_name | macro_interpolation
  private static boolean method_name_3_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_3_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = method_name_3_2_0(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = keyword_as_method(builder_, level_ + 1);
    if (!result_) result_ = operator_method_name(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER [macro_interpolation]
  private static boolean method_name_3_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_3_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, IDENTIFIER);
    result_ = result_ && method_name_3_2_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [macro_interpolation]
  private static boolean method_name_3_2_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_3_2_0_1")) return false;
    macro_interpolation(builder_, level_ + 1);
    return true;
  }

  // [BANG|QUESTION]
  private static boolean method_name_3_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_3_3")) return false;
    method_name_3_3_0(builder_, level_ + 1);
    return true;
  }

  // BANG|QUESTION
  private static boolean method_name_3_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_3_3_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, BANG);
    if (!result_) result_ = consumeToken(builder_, QUESTION);
    return result_;
  }

  // [ASSIGN]
  private static boolean method_name_3_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_3_4")) return false;
    consumeToken(builder_, ASSIGN);
    return true;
  }

  // LBRACKET RBRACKET [QUESTION | ASSIGN] [BANG|QUESTION]
  private static boolean method_name_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, LBRACKET, RBRACKET);
    result_ = result_ && method_name_4_2(builder_, level_ + 1);
    result_ = result_ && method_name_4_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [QUESTION | ASSIGN]
  private static boolean method_name_4_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_4_2")) return false;
    method_name_4_2_0(builder_, level_ + 1);
    return true;
  }

  // QUESTION | ASSIGN
  private static boolean method_name_4_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_4_2_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, QUESTION);
    if (!result_) result_ = consumeToken(builder_, ASSIGN);
    return result_;
  }

  // [BANG|QUESTION]
  private static boolean method_name_4_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_4_3")) return false;
    method_name_4_3_0(builder_, level_ + 1);
    return true;
  }

  // BANG|QUESTION
  private static boolean method_name_4_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_4_3_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, BANG);
    if (!result_) result_ = consumeToken(builder_, QUESTION);
    return result_;
  }

  // macro_interpolation DOT (IDENTIFIER | CONSTANT | keyword_as_method | operator_method_name | macro_interpolation) [BANG|QUESTION] [ASSIGN]
  private static boolean method_name_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_5")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_interpolation(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DOT);
    result_ = result_ && method_name_5_2(builder_, level_ + 1);
    result_ = result_ && method_name_5_3(builder_, level_ + 1);
    result_ = result_ && method_name_5_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER | CONSTANT | keyword_as_method | operator_method_name | macro_interpolation
  private static boolean method_name_5_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_5_2")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = keyword_as_method(builder_, level_ + 1);
    if (!result_) result_ = operator_method_name(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    return result_;
  }

  // [BANG|QUESTION]
  private static boolean method_name_5_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_5_3")) return false;
    method_name_5_3_0(builder_, level_ + 1);
    return true;
  }

  // BANG|QUESTION
  private static boolean method_name_5_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_5_3_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, BANG);
    if (!result_) result_ = consumeToken(builder_, QUESTION);
    return result_;
  }

  // [ASSIGN]
  private static boolean method_name_5_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_5_4")) return false;
    consumeToken(builder_, ASSIGN);
    return true;
  }

  // macro_interpolation [BANG|QUESTION] [ASSIGN]
  private static boolean method_name_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_6")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_interpolation(builder_, level_ + 1);
    result_ = result_ && method_name_6_1(builder_, level_ + 1);
    result_ = result_ && method_name_6_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [BANG|QUESTION]
  private static boolean method_name_6_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_6_1")) return false;
    method_name_6_1_0(builder_, level_ + 1);
    return true;
  }

  // BANG|QUESTION
  private static boolean method_name_6_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_6_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, BANG);
    if (!result_) result_ = consumeToken(builder_, QUESTION);
    return result_;
  }

  // [ASSIGN]
  private static boolean method_name_6_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_6_2")) return false;
    consumeToken(builder_, ASSIGN);
    return true;
  }

  // keyword_as_method [ASSIGN]
  private static boolean method_name_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_8")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = keyword_as_method(builder_, level_ + 1);
    result_ = result_ && method_name_8_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [ASSIGN]
  private static boolean method_name_8_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_name_8_1")) return false;
    consumeToken(builder_, ASSIGN);
    return true;
  }

  /* ********************************************************** */
  // macro_control NLS DEF method_name [LPAREN NLS parameter_list NLS RPAREN] [COLON type_reference] [FORALL CONSTANT (COMMA CONSTANT)*]
  public static boolean method_variant_header(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_variant_header")) return false;
    if (!nextTokenIs(builder_, MACRO_CONTROL_BEGIN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_control(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DEF);
    result_ = result_ && method_name(builder_, level_ + 1);
    result_ = result_ && method_variant_header_4(builder_, level_ + 1);
    result_ = result_ && method_variant_header_5(builder_, level_ + 1);
    result_ = result_ && method_variant_header_6(builder_, level_ + 1);
    exit_section_(builder_, marker_, METHOD_VARIANT_HEADER, result_);
    return result_;
  }

  // [LPAREN NLS parameter_list NLS RPAREN]
  private static boolean method_variant_header_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_variant_header_4")) return false;
    method_variant_header_4_0(builder_, level_ + 1);
    return true;
  }

  // LPAREN NLS parameter_list NLS RPAREN
  private static boolean method_variant_header_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_variant_header_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && parameter_list(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [COLON type_reference]
  private static boolean method_variant_header_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_variant_header_5")) return false;
    method_variant_header_5_0(builder_, level_ + 1);
    return true;
  }

  // COLON type_reference
  private static boolean method_variant_header_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_variant_header_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [FORALL CONSTANT (COMMA CONSTANT)*]
  private static boolean method_variant_header_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_variant_header_6")) return false;
    method_variant_header_6_0(builder_, level_ + 1);
    return true;
  }

  // FORALL CONSTANT (COMMA CONSTANT)*
  private static boolean method_variant_header_6_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_variant_header_6_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, FORALL, CONSTANT);
    result_ = result_ && method_variant_header_6_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA CONSTANT)*
  private static boolean method_variant_header_6_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_variant_header_6_0_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!method_variant_header_6_0_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "method_variant_header_6_0_2", pos_)) break;
    }
    return true;
  }

  // COMMA CONSTANT
  private static boolean method_variant_header_6_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "method_variant_header_6_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, COMMA, CONSTANT);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // MODULE type_name [type_parameters] class_body END
  public static boolean module_definition(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_definition")) return false;
    if (!nextTokenIs(builder_, MODULE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, MODULE_DEFINITION, null);
    result_ = consumeToken(builder_, MODULE);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, type_name(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, module_definition_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, class_body(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, END) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [type_parameters]
  private static boolean module_definition_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_definition_2")) return false;
    type_parameters(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // macro_interpolation
  //                       | STAR variable
  //                       | STAR UNDERSCORE
  //                       | assignable_call
  //                       | variable [COLON type_reference]
  //                       | UNDERSCORE
  //                       | LPAREN multi_assign_target COMMA multi_assign_target_list RPAREN
  public static boolean multi_assign_target(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multi_assign_target")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, MULTI_ASSIGN_TARGET, "<multi assign target>");
    result_ = macro_interpolation(builder_, level_ + 1);
    if (!result_) result_ = multi_assign_target_1(builder_, level_ + 1);
    if (!result_) result_ = parseTokens(builder_, 0, STAR, UNDERSCORE);
    if (!result_) result_ = assignable_call(builder_, level_ + 1);
    if (!result_) result_ = multi_assign_target_4(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, UNDERSCORE);
    if (!result_) result_ = multi_assign_target_6(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // STAR variable
  private static boolean multi_assign_target_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multi_assign_target_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STAR);
    result_ = result_ && variable(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // variable [COLON type_reference]
  private static boolean multi_assign_target_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multi_assign_target_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = variable(builder_, level_ + 1);
    result_ = result_ && multi_assign_target_4_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [COLON type_reference]
  private static boolean multi_assign_target_4_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multi_assign_target_4_1")) return false;
    multi_assign_target_4_1_0(builder_, level_ + 1);
    return true;
  }

  // COLON type_reference
  private static boolean multi_assign_target_4_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multi_assign_target_4_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // LPAREN multi_assign_target COMMA multi_assign_target_list RPAREN
  private static boolean multi_assign_target_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multi_assign_target_6")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && multi_assign_target(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && multi_assign_target_list(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // multi_assign_target (COMMA NLS multi_assign_target)*
  static boolean multi_assign_target_list(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multi_assign_target_list")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = multi_assign_target(builder_, level_ + 1);
    result_ = result_ && multi_assign_target_list_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA NLS multi_assign_target)*
  private static boolean multi_assign_target_list_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multi_assign_target_list_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!multi_assign_target_list_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "multi_assign_target_list_1", pos_)) break;
    }
    return true;
  }

  // COMMA NLS multi_assign_target
  private static boolean multi_assign_target_list_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multi_assign_target_list_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && multi_assign_target(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // expression (COMMA expression)*
  static boolean multi_assign_values(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multi_assign_values")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expression(builder_, level_ + 1);
    result_ = result_ && multi_assign_values_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA expression)*
  private static boolean multi_assign_values_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multi_assign_values_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!multi_assign_values_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "multi_assign_values_1", pos_)) break;
    }
    return true;
  }

  // COMMA expression
  private static boolean multi_assign_values_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multi_assign_values_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // multi_assign_target COMMA NLS multi_assign_target_list ASSIGN NLS multi_assign_values [postfix_modifier]
  public static boolean multi_assignment(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multi_assignment")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, MULTI_ASSIGNMENT, "<multi assignment>");
    result_ = multi_assign_target(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && multi_assign_target_list(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, ASSIGN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && multi_assign_values(builder_, level_ + 1);
    result_ = result_ && multi_assignment_7(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // [postfix_modifier]
  private static boolean multi_assignment_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multi_assignment_7")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // power_expression ((STAR | SLASH | DOUBLE_SLASH | PERCENT | WRAP_STAR) NLS power_expression)*
  static boolean multiplicative_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multiplicative_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = power_expression(builder_, level_ + 1);
    result_ = result_ && multiplicative_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ((STAR | SLASH | DOUBLE_SLASH | PERCENT | WRAP_STAR) NLS power_expression)*
  private static boolean multiplicative_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multiplicative_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!multiplicative_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "multiplicative_expression_1", pos_)) break;
    }
    return true;
  }

  // (STAR | SLASH | DOUBLE_SLASH | PERCENT | WRAP_STAR) NLS power_expression
  private static boolean multiplicative_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multiplicative_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = multiplicative_expression_1_0_0(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && power_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // STAR | SLASH | DOUBLE_SLASH | PERCENT | WRAP_STAR
  private static boolean multiplicative_expression_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "multiplicative_expression_1_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, SLASH);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_SLASH);
    if (!result_) result_ = consumeToken(builder_, PERCENT);
    if (!result_) result_ = consumeToken(builder_, WRAP_STAR);
    return result_;
  }

  /* ********************************************************** */
  // (macro_interpolation | IDENTIFIER | keyword_as_record_field | string_expression) (gluedColon | (COLON &(CONSTANT | DOUBLE_COLON | SELF | TYPEOF | LPAREN | LBRACE | macro_interpolation))) NLS? (macro_arg_splice | macro_control | named_brace_value | named_tuple_type_value | decl_type_value | expression)
  static boolean named_argument(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_argument")) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = named_argument_0(builder_, level_ + 1);
    result_ = result_ && named_argument_1(builder_, level_ + 1);
    pinned_ = result_; // pin = 2
    result_ = result_ && report_error_(builder_, named_argument_2(builder_, level_ + 1));
    result_ = pinned_ && named_argument_3(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // macro_interpolation | IDENTIFIER | keyword_as_record_field | string_expression
  private static boolean named_argument_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_argument_0")) return false;
    boolean result_;
    result_ = macro_interpolation(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = keyword_as_record_field(builder_, level_ + 1);
    if (!result_) result_ = string_expression(builder_, level_ + 1);
    return result_;
  }

  // gluedColon | (COLON &(CONSTANT | DOUBLE_COLON | SELF | TYPEOF | LPAREN | LBRACE | macro_interpolation))
  private static boolean named_argument_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_argument_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = parseGluedColon(builder_, level_ + 1);
    if (!result_) result_ = named_argument_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // COLON &(CONSTANT | DOUBLE_COLON | SELF | TYPEOF | LPAREN | LBRACE | macro_interpolation)
  private static boolean named_argument_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_argument_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && named_argument_1_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &(CONSTANT | DOUBLE_COLON | SELF | TYPEOF | LPAREN | LBRACE | macro_interpolation)
  private static boolean named_argument_1_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_argument_1_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = named_argument_1_1_1_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // CONSTANT | DOUBLE_COLON | SELF | TYPEOF | LPAREN | LBRACE | macro_interpolation
  private static boolean named_argument_1_1_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_argument_1_1_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_COLON);
    if (!result_) result_ = consumeToken(builder_, SELF);
    if (!result_) result_ = consumeToken(builder_, TYPEOF);
    if (!result_) result_ = consumeToken(builder_, LPAREN);
    if (!result_) result_ = consumeToken(builder_, LBRACE);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    return result_;
  }

  // NLS?
  private static boolean named_argument_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_argument_2")) return false;
    NLS(builder_, level_ + 1);
    return true;
  }

  // macro_arg_splice | macro_control | named_brace_value | named_tuple_type_value | decl_type_value | expression
  private static boolean named_argument_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_argument_3")) return false;
    boolean result_;
    result_ = macro_arg_splice(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = named_brace_value(builder_, level_ + 1);
    if (!result_) result_ = named_tuple_type_value(builder_, level_ + 1);
    if (!result_) result_ = decl_type_value(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // bare_arg_name (gluedColon | (COLON &(CONSTANT | DOUBLE_COLON | SELF | TYPEOF | LPAREN | LBRACE | macro_interpolation))) named_bare_value [ASSIGN (namespace_access bare_postfix_op* | bare_expression)]
  static boolean named_bare_argument(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_bare_argument")) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = bare_arg_name(builder_, level_ + 1);
    result_ = result_ && named_bare_argument_1(builder_, level_ + 1);
    pinned_ = result_; // pin = 2
    result_ = result_ && report_error_(builder_, named_bare_value(builder_, level_ + 1));
    result_ = pinned_ && named_bare_argument_3(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // gluedColon | (COLON &(CONSTANT | DOUBLE_COLON | SELF | TYPEOF | LPAREN | LBRACE | macro_interpolation))
  private static boolean named_bare_argument_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_bare_argument_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = parseGluedColon(builder_, level_ + 1);
    if (!result_) result_ = named_bare_argument_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // COLON &(CONSTANT | DOUBLE_COLON | SELF | TYPEOF | LPAREN | LBRACE | macro_interpolation)
  private static boolean named_bare_argument_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_bare_argument_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && named_bare_argument_1_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &(CONSTANT | DOUBLE_COLON | SELF | TYPEOF | LPAREN | LBRACE | macro_interpolation)
  private static boolean named_bare_argument_1_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_bare_argument_1_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = named_bare_argument_1_1_1_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // CONSTANT | DOUBLE_COLON | SELF | TYPEOF | LPAREN | LBRACE | macro_interpolation
  private static boolean named_bare_argument_1_1_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_bare_argument_1_1_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_COLON);
    if (!result_) result_ = consumeToken(builder_, SELF);
    if (!result_) result_ = consumeToken(builder_, TYPEOF);
    if (!result_) result_ = consumeToken(builder_, LPAREN);
    if (!result_) result_ = consumeToken(builder_, LBRACE);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    return result_;
  }

  // [ASSIGN (namespace_access bare_postfix_op* | bare_expression)]
  private static boolean named_bare_argument_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_bare_argument_3")) return false;
    named_bare_argument_3_0(builder_, level_ + 1);
    return true;
  }

  // ASSIGN (namespace_access bare_postfix_op* | bare_expression)
  private static boolean named_bare_argument_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_bare_argument_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ASSIGN);
    result_ = result_ && named_bare_argument_3_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // namespace_access bare_postfix_op* | bare_expression
  private static boolean named_bare_argument_3_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_bare_argument_3_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = named_bare_argument_3_0_1_0(builder_, level_ + 1);
    if (!result_) result_ = bare_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // namespace_access bare_postfix_op*
  private static boolean named_bare_argument_3_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_bare_argument_3_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = namespace_access(builder_, level_ + 1);
    result_ = result_ && named_bare_argument_3_0_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // bare_postfix_op*
  private static boolean named_bare_argument_3_0_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_bare_argument_3_0_1_0_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_postfix_op(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "named_bare_argument_3_0_1_0_1", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // grouped_named_value | named_type_brace (hash_literal | tuple_literal) postfix_op* | decl_bare_type_value | namespace_access bare_postfix_op* | if_statement | bare_expression
  static boolean named_bare_value(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_bare_value")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = grouped_named_value(builder_, level_ + 1);
    if (!result_) result_ = named_bare_value_1(builder_, level_ + 1);
    if (!result_) result_ = decl_bare_type_value(builder_, level_ + 1);
    if (!result_) result_ = named_bare_value_3(builder_, level_ + 1);
    if (!result_) result_ = if_statement(builder_, level_ + 1);
    if (!result_) result_ = bare_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // named_type_brace (hash_literal | tuple_literal) postfix_op*
  private static boolean named_bare_value_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_bare_value_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = named_type_brace(builder_, level_ + 1);
    result_ = result_ && named_bare_value_1_1(builder_, level_ + 1);
    result_ = result_ && named_bare_value_1_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // hash_literal | tuple_literal
  private static boolean named_bare_value_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_bare_value_1_1")) return false;
    boolean result_;
    result_ = hash_literal(builder_, level_ + 1);
    if (!result_) result_ = tuple_literal(builder_, level_ + 1);
    return result_;
  }

  // postfix_op*
  private static boolean named_bare_value_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_bare_value_1_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!postfix_op(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "named_bare_value_1_2", pos_)) break;
    }
    return true;
  }

  // namespace_access bare_postfix_op*
  private static boolean named_bare_value_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_bare_value_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = namespace_access(builder_, level_ + 1);
    result_ = result_ && named_bare_value_3_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // bare_postfix_op*
  private static boolean named_bare_value_3_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_bare_value_3_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!bare_postfix_op(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "named_bare_value_3_1", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // named_type_brace (hash_literal | tuple_literal) postfix_op*
  //                             | (hash_literal | tuple_literal | array_literal) postfix_op*
  static boolean named_brace_value(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_brace_value")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = named_brace_value_0(builder_, level_ + 1);
    if (!result_) result_ = named_brace_value_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // named_type_brace (hash_literal | tuple_literal) postfix_op*
  private static boolean named_brace_value_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_brace_value_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = named_type_brace(builder_, level_ + 1);
    result_ = result_ && named_brace_value_0_1(builder_, level_ + 1);
    result_ = result_ && named_brace_value_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // hash_literal | tuple_literal
  private static boolean named_brace_value_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_brace_value_0_1")) return false;
    boolean result_;
    result_ = hash_literal(builder_, level_ + 1);
    if (!result_) result_ = tuple_literal(builder_, level_ + 1);
    return result_;
  }

  // postfix_op*
  private static boolean named_brace_value_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_brace_value_0_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!postfix_op(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "named_brace_value_0_2", pos_)) break;
    }
    return true;
  }

  // (hash_literal | tuple_literal | array_literal) postfix_op*
  private static boolean named_brace_value_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_brace_value_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = named_brace_value_1_0(builder_, level_ + 1);
    result_ = result_ && named_brace_value_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // hash_literal | tuple_literal | array_literal
  private static boolean named_brace_value_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_brace_value_1_0")) return false;
    boolean result_;
    result_ = hash_literal(builder_, level_ + 1);
    if (!result_) result_ = tuple_literal(builder_, level_ + 1);
    if (!result_) result_ = array_literal(builder_, level_ + 1);
    return result_;
  }

  // postfix_op*
  private static boolean named_brace_value_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_brace_value_1_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!postfix_op(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "named_brace_value_1_1", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // LPAREN NLS (IDENTIFIER COLON NLS type_reference) (NLS COMMA NLS IDENTIFIER COLON NLS type_reference)* [NLS COMMA] NLS RPAREN
  static boolean named_tuple_type_args(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_tuple_type_args")) return false;
    if (!nextTokenIs(builder_, LPAREN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && named_tuple_type_args_2(builder_, level_ + 1);
    result_ = result_ && named_tuple_type_args_3(builder_, level_ + 1);
    result_ = result_ && named_tuple_type_args_4(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER COLON NLS type_reference
  private static boolean named_tuple_type_args_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_tuple_type_args_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, IDENTIFIER, COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS COMMA NLS IDENTIFIER COLON NLS type_reference)*
  private static boolean named_tuple_type_args_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_tuple_type_args_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!named_tuple_type_args_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "named_tuple_type_args_3", pos_)) break;
    }
    return true;
  }

  // NLS COMMA NLS IDENTIFIER COLON NLS type_reference
  private static boolean named_tuple_type_args_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_tuple_type_args_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeTokens(builder_, 0, IDENTIFIER, COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [NLS COMMA]
  private static boolean named_tuple_type_args_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_tuple_type_args_4")) return false;
    named_tuple_type_args_4_0(builder_, level_ + 1);
    return true;
  }

  // NLS COMMA
  private static boolean named_tuple_type_args_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_tuple_type_args_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // LBRACE NLS type_reference (NLS COMMA NLS type_reference)* NLS RBRACE
  static boolean named_tuple_type_value(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_tuple_type_value")) return false;
    if (!nextTokenIs(builder_, LBRACE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACE);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && named_tuple_type_value_3(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS COMMA NLS type_reference)*
  private static boolean named_tuple_type_value_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_tuple_type_value_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!named_tuple_type_value_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "named_tuple_type_value_3", pos_)) break;
    }
    return true;
  }

  // NLS COMMA NLS type_reference
  private static boolean named_tuple_type_value_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_tuple_type_value_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // [DOUBLE_COLON] CONSTANT (DOUBLE_COLON CONSTANT)*
  static boolean named_type_brace(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_type_brace")) return false;
    if (!nextTokenIs(builder_, "", CONSTANT, DOUBLE_COLON)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = named_type_brace_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, CONSTANT);
    result_ = result_ && named_type_brace_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [DOUBLE_COLON]
  private static boolean named_type_brace_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_type_brace_0")) return false;
    consumeToken(builder_, DOUBLE_COLON);
    return true;
  }

  // (DOUBLE_COLON CONSTANT)*
  private static boolean named_type_brace_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_type_brace_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!named_type_brace_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "named_type_brace_2", pos_)) break;
    }
    return true;
  }

  // DOUBLE_COLON CONSTANT
  private static boolean named_type_brace_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "named_type_brace_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, DOUBLE_COLON, CONSTANT);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // DOUBLE_COLON (CONSTANT | macro_interpolation (IDENTIFIER | CONSTANT)?)
  public static boolean namespace_access(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "namespace_access")) return false;
    if (!nextTokenIs(builder_, DOUBLE_COLON)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOUBLE_COLON);
    result_ = result_ && namespace_access_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, NAMESPACE_ACCESS, result_);
    return result_;
  }

  // CONSTANT | macro_interpolation (IDENTIFIER | CONSTANT)?
  private static boolean namespace_access_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "namespace_access_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = namespace_access_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // macro_interpolation (IDENTIFIER | CONSTANT)?
  private static boolean namespace_access_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "namespace_access_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_interpolation(builder_, level_ + 1);
    result_ = result_ && namespace_access_1_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (IDENTIFIER | CONSTANT)?
  private static boolean namespace_access_1_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "namespace_access_1_1_1")) return false;
    namespace_access_1_1_1_0(builder_, level_ + 1);
    return true;
  }

  // IDENTIFIER | CONSTANT
  private static boolean namespace_access_1_1_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "namespace_access_1_1_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    return result_;
  }

  /* ********************************************************** */
  // NEXT assignment (COMMA NLS expression)*
  //                   | NEXT expression? (COMMA NLS expression)*
  public static boolean next_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_expression")) return false;
    if (!nextTokenIs(builder_, NEXT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = next_expression_0(builder_, level_ + 1);
    if (!result_) result_ = next_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, NEXT_EXPRESSION, result_);
    return result_;
  }

  // NEXT assignment (COMMA NLS expression)*
  private static boolean next_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, NEXT);
    result_ = result_ && assignment(builder_, level_ + 1);
    result_ = result_ && next_expression_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA NLS expression)*
  private static boolean next_expression_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_expression_0_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!next_expression_0_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "next_expression_0_2", pos_)) break;
    }
    return true;
  }

  // COMMA NLS expression
  private static boolean next_expression_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_expression_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NEXT expression? (COMMA NLS expression)*
  private static boolean next_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_expression_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, NEXT);
    result_ = result_ && next_expression_1_1(builder_, level_ + 1);
    result_ = result_ && next_expression_1_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // expression?
  private static boolean next_expression_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_expression_1_1")) return false;
    expression(builder_, level_ + 1);
    return true;
  }

  // (COMMA NLS expression)*
  private static boolean next_expression_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_expression_1_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!next_expression_1_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "next_expression_1_2", pos_)) break;
    }
    return true;
  }

  // COMMA NLS expression
  private static boolean next_expression_1_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_expression_1_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // NEXT postfix_modifier
  //                  | NEXT assignment (COMMA NLS expression)* [postfix_modifier]
  //                  | NEXT expression? (COMMA NLS expression)* [postfix_modifier]
  //                  | NEXT
  public static boolean next_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_statement")) return false;
    if (!nextTokenIs(builder_, NEXT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = next_statement_0(builder_, level_ + 1);
    if (!result_) result_ = next_statement_1(builder_, level_ + 1);
    if (!result_) result_ = next_statement_2(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, NEXT);
    exit_section_(builder_, marker_, NEXT_STATEMENT, result_);
    return result_;
  }

  // NEXT postfix_modifier
  private static boolean next_statement_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_statement_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, NEXT);
    result_ = result_ && postfix_modifier(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NEXT assignment (COMMA NLS expression)* [postfix_modifier]
  private static boolean next_statement_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_statement_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, NEXT);
    result_ = result_ && assignment(builder_, level_ + 1);
    result_ = result_ && next_statement_1_2(builder_, level_ + 1);
    result_ = result_ && next_statement_1_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA NLS expression)*
  private static boolean next_statement_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_statement_1_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!next_statement_1_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "next_statement_1_2", pos_)) break;
    }
    return true;
  }

  // COMMA NLS expression
  private static boolean next_statement_1_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_statement_1_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [postfix_modifier]
  private static boolean next_statement_1_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_statement_1_3")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  // NEXT expression? (COMMA NLS expression)* [postfix_modifier]
  private static boolean next_statement_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_statement_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, NEXT);
    result_ = result_ && next_statement_2_1(builder_, level_ + 1);
    result_ = result_ && next_statement_2_2(builder_, level_ + 1);
    result_ = result_ && next_statement_2_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // expression?
  private static boolean next_statement_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_statement_2_1")) return false;
    expression(builder_, level_ + 1);
    return true;
  }

  // (COMMA NLS expression)*
  private static boolean next_statement_2_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_statement_2_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!next_statement_2_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "next_statement_2_2", pos_)) break;
    }
    return true;
  }

  // COMMA NLS expression
  private static boolean next_statement_2_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_statement_2_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [postfix_modifier]
  private static boolean next_statement_2_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "next_statement_2_3")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // BANG not_expression | comparison_expression
  static boolean not_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "not_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = not_expression_0(builder_, level_ + 1);
    if (!result_) result_ = comparison_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // BANG not_expression
  private static boolean not_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "not_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, BANG);
    result_ = result_ && not_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // OFFSETOF LPAREN NLS type_reference COMMA NLS instance_var_access NLS RPAREN
  public static boolean offsetof_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "offsetof_expression")) return false;
    if (!nextTokenIs(builder_, OFFSETOF)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, OFFSETOF_EXPRESSION, null);
    result_ = consumeTokens(builder_, 1, OFFSETOF, LPAREN);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, NLS(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, type_reference(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, consumeToken(builder_, COMMA)) && result_;
    result_ = pinned_ && report_error_(builder_, NLS(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, instance_var_access(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, NLS(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, RPAREN) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // PLUS | MINUS | STAR | SLASH | PERCENT | AMPERSAND macro_interpolation | AMPERSAND | PIPE | CARET | TILDE
  //                                | BANG TILDE
  //                                | WRAP_PLUS | WRAP_MINUS | WRAP_STAR | WRAP_DOUBLE_STAR
  //                                | DOUBLE_STAR | LSHIFT | RSHIFT | EQ | NEQ | LT | GT | LTE | GTE
  //                                | SPACESHIP | CASE_EQ | MATCH_OP | LBRACKET RBRACKET ASSIGN | LBRACKET RBRACKET QUESTION | LBRACKET RBRACKET
  static boolean operator_method_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "operator_method_name")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, PLUS);
    if (!result_) result_ = consumeToken(builder_, MINUS);
    if (!result_) result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, SLASH);
    if (!result_) result_ = consumeToken(builder_, PERCENT);
    if (!result_) result_ = operator_method_name_5(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, AMPERSAND);
    if (!result_) result_ = consumeToken(builder_, PIPE);
    if (!result_) result_ = consumeToken(builder_, CARET);
    if (!result_) result_ = consumeToken(builder_, TILDE);
    if (!result_) result_ = parseTokens(builder_, 0, BANG, TILDE);
    if (!result_) result_ = consumeToken(builder_, WRAP_PLUS);
    if (!result_) result_ = consumeToken(builder_, WRAP_MINUS);
    if (!result_) result_ = consumeToken(builder_, WRAP_STAR);
    if (!result_) result_ = consumeToken(builder_, WRAP_DOUBLE_STAR);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR);
    if (!result_) result_ = consumeToken(builder_, LSHIFT);
    if (!result_) result_ = consumeToken(builder_, RSHIFT);
    if (!result_) result_ = consumeToken(builder_, EQ);
    if (!result_) result_ = consumeToken(builder_, NEQ);
    if (!result_) result_ = consumeToken(builder_, LT);
    if (!result_) result_ = consumeToken(builder_, GT);
    if (!result_) result_ = consumeToken(builder_, LTE);
    if (!result_) result_ = consumeToken(builder_, GTE);
    if (!result_) result_ = consumeToken(builder_, SPACESHIP);
    if (!result_) result_ = consumeToken(builder_, CASE_EQ);
    if (!result_) result_ = consumeToken(builder_, MATCH_OP);
    if (!result_) result_ = parseTokens(builder_, 0, LBRACKET, RBRACKET, ASSIGN);
    if (!result_) result_ = parseTokens(builder_, 0, LBRACKET, RBRACKET, QUESTION);
    if (!result_) result_ = parseTokens(builder_, 0, LBRACKET, RBRACKET);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // AMPERSAND macro_interpolation
  private static boolean operator_method_name_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "operator_method_name_5")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, AMPERSAND);
    result_ = result_ && macro_interpolation(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // xor_expression (PIPE NLS xor_expression)*
  static boolean or_bitwise_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "or_bitwise_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = xor_expression(builder_, level_ + 1);
    result_ = result_ && or_bitwise_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (PIPE NLS xor_expression)*
  private static boolean or_bitwise_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "or_bitwise_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!or_bitwise_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "or_bitwise_expression_1", pos_)) break;
    }
    return true;
  }

  // PIPE NLS xor_expression
  private static boolean or_bitwise_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "or_bitwise_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, PIPE);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && xor_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // and_expression (OR_OR NLS and_expression)*
  static boolean or_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "or_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = and_expression(builder_, level_ + 1);
    result_ = result_ && or_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (OR_OR NLS and_expression)*
  private static boolean or_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "or_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!or_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "or_expression_1", pos_)) break;
    }
    return true;
  }

  // OR_OR NLS and_expression
  private static boolean or_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "or_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, OR_OR);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && and_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // LPAREN NLS (param_destructure | IDENTIFIER) (NLS COMMA NLS (param_destructure | IDENTIFIER))* NLS RPAREN
  static boolean param_destructure(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "param_destructure")) return false;
    if (!nextTokenIs(builder_, LPAREN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && param_destructure_2(builder_, level_ + 1);
    result_ = result_ && param_destructure_3(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_destructure | IDENTIFIER
  private static boolean param_destructure_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "param_destructure_2")) return false;
    boolean result_;
    result_ = param_destructure(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, IDENTIFIER);
    return result_;
  }

  // (NLS COMMA NLS (param_destructure | IDENTIFIER))*
  private static boolean param_destructure_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "param_destructure_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!param_destructure_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "param_destructure_3", pos_)) break;
    }
    return true;
  }

  // NLS COMMA NLS (param_destructure | IDENTIFIER)
  private static boolean param_destructure_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "param_destructure_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && param_destructure_3_0_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_destructure | IDENTIFIER
  private static boolean param_destructure_3_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "param_destructure_3_0_3")) return false;
    boolean result_;
    result_ = param_destructure(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, IDENTIFIER);
    return result_;
  }

  /* ********************************************************** */
  // IDENTIFIER | keyword_as_record_field
  static boolean param_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "param_name")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = keyword_as_record_field(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // annotation_usage NLS
  //                        | macro_control NLS
  //                        | OUT
  static boolean param_prefix(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "param_prefix")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = param_prefix_0(builder_, level_ + 1);
    if (!result_) result_ = param_prefix_1(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, OUT);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // annotation_usage NLS
  private static boolean param_prefix_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "param_prefix_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = annotation_usage(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // macro_control NLS
  private static boolean param_prefix_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "param_prefix_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_control(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // OUT COLON type_reference [ASSIGN expression]
  //             // Bodyless self type (`def initialize(source, &@on_call : Crystal::Call, self ->)`
  //             // — a visitor whose block receives the visitor itself). `self` is a
  //             // param_name keyword and `->` is not, so the generic named arms
  //             // commit on `self` and strand the arrow; the pair needs its own arm
  //             // FIRST (PEG longest-first, no backtrack).
  //             | SELF ARROW [type_union]
  //             | param_prefix* [STAR | DOUBLE_STAR | AMPERSAND] param_name instance_var_access [COLON type_reference] [ASSIGN expression]
  //             // Named multi-input proc (`&block : Subscription, self ->` —
  //             // redis connection.cr): block name + proc type with several
  //             // inputs and optional (possibly absent) return type. BEFORE the
  //             // plain named alternative (PEG longer-first): otherwise `&block :
  //             // Subscription` commits as one parameter and the `, self ->`
  //             // tail dangles with no backtrack.
  //             | param_prefix* AMPERSAND IDENTIFIER COLON type_union (COMMA type_union)* ARROW [type_union]
  //             | param_prefix* [STAR | DOUBLE_STAR | AMPERSAND] param_name IDENTIFIER [COLON type_reference] [ASSIGN expression]
  //             | param_prefix* [STAR | DOUBLE_STAR | AMPERSAND] param_name [macro_interpolation] [COLON (splat_type | type_reference)] [ASSIGN expression]
  //             // Macro-splat parameter (`def initialize({{ x.map ... end.splat }})`
  //             // — macros.cr `record`): the whole parameter is generated code.
  //             // Before the external/internal-name pair (fails fast without
  //             // `{{`); kept inside `parameter` (not parameter_item) so the
  //             // PARAMETER_LIST shape and CrystalParameterMixin stay intact.
  //             // The `[STAR]` covers the splat-after-interpolation shape
  //             // (`{{operands.splat(", ")}}*, node : ASTNode?` —
  //             // interpreter/compiler.cr): the `*` applies to the generated
  //             // list, never a bare STAR param (which has no `{{`).
  //             | macro_interpolation [STAR]
  //             | param_prefix* [STAR | DOUBLE_STAR | AMPERSAND] instance_var_access [COLON type_reference] [ASSIGN expression]
  //             | param_prefix* [STAR | DOUBLE_STAR | AMPERSAND] class_var_access [COLON type_reference] [ASSIGN expression]
  //             | param_prefix* AMPERSAND class_var_access [COLON type_reference]
  //             | param_prefix* AMPERSAND COLON type_union (COMMA type_union)* ARROW [type_union]
  //             | param_prefix* AMPERSAND [COLON type_reference]
  //             | param_prefix* param_destructure
  //             | param_prefix* type_reference
  public static boolean parameter(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, PARAMETER, "<parameter>");
    result_ = parameter_0(builder_, level_ + 1);
    if (!result_) result_ = parameter_1(builder_, level_ + 1);
    if (!result_) result_ = parameter_2(builder_, level_ + 1);
    if (!result_) result_ = parameter_3(builder_, level_ + 1);
    if (!result_) result_ = parameter_4(builder_, level_ + 1);
    if (!result_) result_ = parameter_5(builder_, level_ + 1);
    if (!result_) result_ = parameter_6(builder_, level_ + 1);
    if (!result_) result_ = parameter_7(builder_, level_ + 1);
    if (!result_) result_ = parameter_8(builder_, level_ + 1);
    if (!result_) result_ = parameter_9(builder_, level_ + 1);
    if (!result_) result_ = parameter_10(builder_, level_ + 1);
    if (!result_) result_ = parameter_11(builder_, level_ + 1);
    if (!result_) result_ = parameter_12(builder_, level_ + 1);
    if (!result_) result_ = parameter_13(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // OUT COLON type_reference [ASSIGN expression]
  private static boolean parameter_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, OUT, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && parameter_0_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [ASSIGN expression]
  private static boolean parameter_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_0_3")) return false;
    parameter_0_3_0(builder_, level_ + 1);
    return true;
  }

  // ASSIGN expression
  private static boolean parameter_0_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_0_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ASSIGN);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // SELF ARROW [type_union]
  private static boolean parameter_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, SELF, ARROW);
    result_ = result_ && parameter_1_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [type_union]
  private static boolean parameter_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_1_2")) return false;
    type_union(builder_, level_ + 1);
    return true;
  }

  // param_prefix* [STAR | DOUBLE_STAR | AMPERSAND] param_name instance_var_access [COLON type_reference] [ASSIGN expression]
  private static boolean parameter_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = parameter_2_0(builder_, level_ + 1);
    result_ = result_ && parameter_2_1(builder_, level_ + 1);
    result_ = result_ && param_name(builder_, level_ + 1);
    result_ = result_ && instance_var_access(builder_, level_ + 1);
    result_ = result_ && parameter_2_4(builder_, level_ + 1);
    result_ = result_ && parameter_2_5(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix*
  private static boolean parameter_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_2_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!param_prefix(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "parameter_2_0", pos_)) break;
    }
    return true;
  }

  // [STAR | DOUBLE_STAR | AMPERSAND]
  private static boolean parameter_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_2_1")) return false;
    parameter_2_1_0(builder_, level_ + 1);
    return true;
  }

  // STAR | DOUBLE_STAR | AMPERSAND
  private static boolean parameter_2_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_2_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR);
    if (!result_) result_ = consumeToken(builder_, AMPERSAND);
    return result_;
  }

  // [COLON type_reference]
  private static boolean parameter_2_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_2_4")) return false;
    parameter_2_4_0(builder_, level_ + 1);
    return true;
  }

  // COLON type_reference
  private static boolean parameter_2_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_2_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [ASSIGN expression]
  private static boolean parameter_2_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_2_5")) return false;
    parameter_2_5_0(builder_, level_ + 1);
    return true;
  }

  // ASSIGN expression
  private static boolean parameter_2_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_2_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ASSIGN);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix* AMPERSAND IDENTIFIER COLON type_union (COMMA type_union)* ARROW [type_union]
  private static boolean parameter_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = parameter_3_0(builder_, level_ + 1);
    result_ = result_ && consumeTokens(builder_, 0, AMPERSAND, IDENTIFIER, COLON);
    result_ = result_ && type_union(builder_, level_ + 1);
    result_ = result_ && parameter_3_5(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, ARROW);
    result_ = result_ && parameter_3_7(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix*
  private static boolean parameter_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_3_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!param_prefix(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "parameter_3_0", pos_)) break;
    }
    return true;
  }

  // (COMMA type_union)*
  private static boolean parameter_3_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_3_5")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!parameter_3_5_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "parameter_3_5", pos_)) break;
    }
    return true;
  }

  // COMMA type_union
  private static boolean parameter_3_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_3_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && type_union(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [type_union]
  private static boolean parameter_3_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_3_7")) return false;
    type_union(builder_, level_ + 1);
    return true;
  }

  // param_prefix* [STAR | DOUBLE_STAR | AMPERSAND] param_name IDENTIFIER [COLON type_reference] [ASSIGN expression]
  private static boolean parameter_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = parameter_4_0(builder_, level_ + 1);
    result_ = result_ && parameter_4_1(builder_, level_ + 1);
    result_ = result_ && param_name(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, IDENTIFIER);
    result_ = result_ && parameter_4_4(builder_, level_ + 1);
    result_ = result_ && parameter_4_5(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix*
  private static boolean parameter_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_4_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!param_prefix(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "parameter_4_0", pos_)) break;
    }
    return true;
  }

  // [STAR | DOUBLE_STAR | AMPERSAND]
  private static boolean parameter_4_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_4_1")) return false;
    parameter_4_1_0(builder_, level_ + 1);
    return true;
  }

  // STAR | DOUBLE_STAR | AMPERSAND
  private static boolean parameter_4_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_4_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR);
    if (!result_) result_ = consumeToken(builder_, AMPERSAND);
    return result_;
  }

  // [COLON type_reference]
  private static boolean parameter_4_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_4_4")) return false;
    parameter_4_4_0(builder_, level_ + 1);
    return true;
  }

  // COLON type_reference
  private static boolean parameter_4_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_4_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [ASSIGN expression]
  private static boolean parameter_4_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_4_5")) return false;
    parameter_4_5_0(builder_, level_ + 1);
    return true;
  }

  // ASSIGN expression
  private static boolean parameter_4_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_4_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ASSIGN);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix* [STAR | DOUBLE_STAR | AMPERSAND] param_name [macro_interpolation] [COLON (splat_type | type_reference)] [ASSIGN expression]
  private static boolean parameter_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_5")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = parameter_5_0(builder_, level_ + 1);
    result_ = result_ && parameter_5_1(builder_, level_ + 1);
    result_ = result_ && param_name(builder_, level_ + 1);
    result_ = result_ && parameter_5_3(builder_, level_ + 1);
    result_ = result_ && parameter_5_4(builder_, level_ + 1);
    result_ = result_ && parameter_5_5(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix*
  private static boolean parameter_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_5_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!param_prefix(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "parameter_5_0", pos_)) break;
    }
    return true;
  }

  // [STAR | DOUBLE_STAR | AMPERSAND]
  private static boolean parameter_5_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_5_1")) return false;
    parameter_5_1_0(builder_, level_ + 1);
    return true;
  }

  // STAR | DOUBLE_STAR | AMPERSAND
  private static boolean parameter_5_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_5_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR);
    if (!result_) result_ = consumeToken(builder_, AMPERSAND);
    return result_;
  }

  // [macro_interpolation]
  private static boolean parameter_5_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_5_3")) return false;
    macro_interpolation(builder_, level_ + 1);
    return true;
  }

  // [COLON (splat_type | type_reference)]
  private static boolean parameter_5_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_5_4")) return false;
    parameter_5_4_0(builder_, level_ + 1);
    return true;
  }

  // COLON (splat_type | type_reference)
  private static boolean parameter_5_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_5_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && parameter_5_4_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // splat_type | type_reference
  private static boolean parameter_5_4_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_5_4_0_1")) return false;
    boolean result_;
    result_ = splat_type(builder_, level_ + 1);
    if (!result_) result_ = type_reference(builder_, level_ + 1);
    return result_;
  }

  // [ASSIGN expression]
  private static boolean parameter_5_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_5_5")) return false;
    parameter_5_5_0(builder_, level_ + 1);
    return true;
  }

  // ASSIGN expression
  private static boolean parameter_5_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_5_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ASSIGN);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // macro_interpolation [STAR]
  private static boolean parameter_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_6")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_interpolation(builder_, level_ + 1);
    result_ = result_ && parameter_6_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [STAR]
  private static boolean parameter_6_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_6_1")) return false;
    consumeToken(builder_, STAR);
    return true;
  }

  // param_prefix* [STAR | DOUBLE_STAR | AMPERSAND] instance_var_access [COLON type_reference] [ASSIGN expression]
  private static boolean parameter_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_7")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = parameter_7_0(builder_, level_ + 1);
    result_ = result_ && parameter_7_1(builder_, level_ + 1);
    result_ = result_ && instance_var_access(builder_, level_ + 1);
    result_ = result_ && parameter_7_3(builder_, level_ + 1);
    result_ = result_ && parameter_7_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix*
  private static boolean parameter_7_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_7_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!param_prefix(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "parameter_7_0", pos_)) break;
    }
    return true;
  }

  // [STAR | DOUBLE_STAR | AMPERSAND]
  private static boolean parameter_7_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_7_1")) return false;
    parameter_7_1_0(builder_, level_ + 1);
    return true;
  }

  // STAR | DOUBLE_STAR | AMPERSAND
  private static boolean parameter_7_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_7_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR);
    if (!result_) result_ = consumeToken(builder_, AMPERSAND);
    return result_;
  }

  // [COLON type_reference]
  private static boolean parameter_7_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_7_3")) return false;
    parameter_7_3_0(builder_, level_ + 1);
    return true;
  }

  // COLON type_reference
  private static boolean parameter_7_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_7_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [ASSIGN expression]
  private static boolean parameter_7_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_7_4")) return false;
    parameter_7_4_0(builder_, level_ + 1);
    return true;
  }

  // ASSIGN expression
  private static boolean parameter_7_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_7_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ASSIGN);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix* [STAR | DOUBLE_STAR | AMPERSAND] class_var_access [COLON type_reference] [ASSIGN expression]
  private static boolean parameter_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_8")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = parameter_8_0(builder_, level_ + 1);
    result_ = result_ && parameter_8_1(builder_, level_ + 1);
    result_ = result_ && class_var_access(builder_, level_ + 1);
    result_ = result_ && parameter_8_3(builder_, level_ + 1);
    result_ = result_ && parameter_8_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix*
  private static boolean parameter_8_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_8_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!param_prefix(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "parameter_8_0", pos_)) break;
    }
    return true;
  }

  // [STAR | DOUBLE_STAR | AMPERSAND]
  private static boolean parameter_8_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_8_1")) return false;
    parameter_8_1_0(builder_, level_ + 1);
    return true;
  }

  // STAR | DOUBLE_STAR | AMPERSAND
  private static boolean parameter_8_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_8_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR);
    if (!result_) result_ = consumeToken(builder_, AMPERSAND);
    return result_;
  }

  // [COLON type_reference]
  private static boolean parameter_8_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_8_3")) return false;
    parameter_8_3_0(builder_, level_ + 1);
    return true;
  }

  // COLON type_reference
  private static boolean parameter_8_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_8_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [ASSIGN expression]
  private static boolean parameter_8_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_8_4")) return false;
    parameter_8_4_0(builder_, level_ + 1);
    return true;
  }

  // ASSIGN expression
  private static boolean parameter_8_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_8_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ASSIGN);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix* AMPERSAND class_var_access [COLON type_reference]
  private static boolean parameter_9(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_9")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = parameter_9_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, AMPERSAND);
    result_ = result_ && class_var_access(builder_, level_ + 1);
    result_ = result_ && parameter_9_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix*
  private static boolean parameter_9_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_9_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!param_prefix(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "parameter_9_0", pos_)) break;
    }
    return true;
  }

  // [COLON type_reference]
  private static boolean parameter_9_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_9_3")) return false;
    parameter_9_3_0(builder_, level_ + 1);
    return true;
  }

  // COLON type_reference
  private static boolean parameter_9_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_9_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix* AMPERSAND COLON type_union (COMMA type_union)* ARROW [type_union]
  private static boolean parameter_10(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_10")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = parameter_10_0(builder_, level_ + 1);
    result_ = result_ && consumeTokens(builder_, 0, AMPERSAND, COLON);
    result_ = result_ && type_union(builder_, level_ + 1);
    result_ = result_ && parameter_10_4(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, ARROW);
    result_ = result_ && parameter_10_6(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix*
  private static boolean parameter_10_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_10_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!param_prefix(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "parameter_10_0", pos_)) break;
    }
    return true;
  }

  // (COMMA type_union)*
  private static boolean parameter_10_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_10_4")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!parameter_10_4_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "parameter_10_4", pos_)) break;
    }
    return true;
  }

  // COMMA type_union
  private static boolean parameter_10_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_10_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && type_union(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [type_union]
  private static boolean parameter_10_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_10_6")) return false;
    type_union(builder_, level_ + 1);
    return true;
  }

  // param_prefix* AMPERSAND [COLON type_reference]
  private static boolean parameter_11(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_11")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = parameter_11_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, AMPERSAND);
    result_ = result_ && parameter_11_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix*
  private static boolean parameter_11_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_11_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!param_prefix(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "parameter_11_0", pos_)) break;
    }
    return true;
  }

  // [COLON type_reference]
  private static boolean parameter_11_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_11_2")) return false;
    parameter_11_2_0(builder_, level_ + 1);
    return true;
  }

  // COLON type_reference
  private static boolean parameter_11_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_11_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix* param_destructure
  private static boolean parameter_12(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_12")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = parameter_12_0(builder_, level_ + 1);
    result_ = result_ && param_destructure(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix*
  private static boolean parameter_12_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_12_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!param_prefix(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "parameter_12_0", pos_)) break;
    }
    return true;
  }

  // param_prefix* type_reference
  private static boolean parameter_13(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_13")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = parameter_13_0(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // param_prefix*
  private static boolean parameter_13_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_13_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!param_prefix(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "parameter_13_0", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // bare_splat_separator | DOTDOTDOT | parameter | macro_control
  static boolean parameter_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_item")) return false;
    boolean result_;
    result_ = bare_splat_separator(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, DOTDOTDOT);
    if (!result_) result_ = parameter(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // [parameter_item (COMMA NLS parameter_item)* [NLS COMMA]]
  public static boolean parameter_list(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_list")) return false;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, PARAMETER_LIST, "<parameter list>");
    parameter_list_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, true, false, null);
    return true;
  }

  // parameter_item (COMMA NLS parameter_item)* [NLS COMMA]
  private static boolean parameter_list_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_list_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = parameter_item(builder_, level_ + 1);
    result_ = result_ && parameter_list_0_1(builder_, level_ + 1);
    result_ = result_ && parameter_list_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA NLS parameter_item)*
  private static boolean parameter_list_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_list_0_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!parameter_list_0_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "parameter_list_0_1", pos_)) break;
    }
    return true;
  }

  // COMMA NLS parameter_item
  private static boolean parameter_list_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_list_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && parameter_item(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [NLS COMMA]
  private static boolean parameter_list_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_list_0_2")) return false;
    parameter_list_0_2_0(builder_, level_ + 1);
    return true;
  }

  // NLS COMMA
  private static boolean parameter_list_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parameter_list_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // PERCENT_LITERAL_BEGIN percent_literal_content* PERCENT_LITERAL_END
  //                   | PERCENT_SYMBOL_BEGIN percent_symbol_content* PERCENT_SYMBOL_END
  public static boolean percent_literal(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "percent_literal")) return false;
    if (!nextTokenIs(builder_, "<percent literal>", PERCENT_LITERAL_BEGIN, PERCENT_SYMBOL_BEGIN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, PERCENT_LITERAL, "<percent literal>");
    result_ = percent_literal_0(builder_, level_ + 1);
    if (!result_) result_ = percent_literal_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // PERCENT_LITERAL_BEGIN percent_literal_content* PERCENT_LITERAL_END
  private static boolean percent_literal_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "percent_literal_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, PERCENT_LITERAL_BEGIN);
    result_ = result_ && percent_literal_0_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, PERCENT_LITERAL_END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // percent_literal_content*
  private static boolean percent_literal_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "percent_literal_0_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!percent_literal_content(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "percent_literal_0_1", pos_)) break;
    }
    return true;
  }

  // PERCENT_SYMBOL_BEGIN percent_symbol_content* PERCENT_SYMBOL_END
  private static boolean percent_literal_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "percent_literal_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, PERCENT_SYMBOL_BEGIN);
    result_ = result_ && percent_literal_1_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, PERCENT_SYMBOL_END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // percent_symbol_content*
  private static boolean percent_literal_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "percent_literal_1_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!percent_symbol_content(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "percent_literal_1_1", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // STRING_LITERAL | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END | SYMBOL_LITERAL | REGEX_LITERAL | COMMAND_LITERAL | NEWLINE
  static boolean percent_literal_content(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "percent_literal_content")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STRING_LITERAL);
    if (!result_) result_ = consumeToken(builder_, STRING_ESCAPE);
    if (!result_) result_ = percent_literal_content_2(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, SYMBOL_LITERAL);
    if (!result_) result_ = consumeToken(builder_, REGEX_LITERAL);
    if (!result_) result_ = consumeToken(builder_, COMMAND_LITERAL);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END
  private static boolean percent_literal_content_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "percent_literal_content_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STRING_INTERPOLATION_BEGIN);
    result_ = result_ && interpolation_expression(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, STRING_INTERPOLATION_END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // SYMBOL_LITERAL | NEWLINE
  static boolean percent_symbol_content(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "percent_symbol_content")) return false;
    if (!nextTokenIs(builder_, "", NEWLINE, SYMBOL_LITERAL)) return false;
    boolean result_;
    result_ = consumeToken(builder_, SYMBOL_LITERAL);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    return result_;
  }

  /* ********************************************************** */
  // POINTEROF LPAREN NLS (postfix_expression | instance_var_access | class_var_access | variable_reference) NLS RPAREN
  public static boolean pointerof_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "pointerof_expression")) return false;
    if (!nextTokenIs(builder_, POINTEROF)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, POINTEROF_EXPRESSION, null);
    result_ = consumeTokens(builder_, 1, POINTEROF, LPAREN);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, NLS(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, pointerof_expression_3(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, NLS(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, RPAREN) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // postfix_expression | instance_var_access | class_var_access | variable_reference
  private static boolean pointerof_expression_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "pointerof_expression_3")) return false;
    boolean result_;
    result_ = postfix_expression(builder_, level_ + 1);
    if (!result_) result_ = instance_var_access(builder_, level_ + 1);
    if (!result_) result_ = class_var_access(builder_, level_ + 1);
    if (!result_) result_ = variable_reference(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // primary_expression postfix_op*
  static boolean postfix_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = primary_expression(builder_, level_ + 1);
    result_ = result_ && postfix_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // postfix_op*
  private static boolean postfix_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!postfix_op(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "postfix_expression_1", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // (IF | UNLESS | WHILE | UNTIL | RESCUE) expression [expression_assign_suffix]
  public static boolean postfix_modifier(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_modifier")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, POSTFIX_MODIFIER, "<postfix modifier>");
    result_ = postfix_modifier_0(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    result_ = result_ && postfix_modifier_2(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // IF | UNLESS | WHILE | UNTIL | RESCUE
  private static boolean postfix_modifier_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_modifier_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IF);
    if (!result_) result_ = consumeToken(builder_, UNLESS);
    if (!result_) result_ = consumeToken(builder_, WHILE);
    if (!result_) result_ = consumeToken(builder_, UNTIL);
    if (!result_) result_ = consumeToken(builder_, RESCUE);
    return result_;
  }

  // [expression_assign_suffix]
  private static boolean postfix_modifier_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_modifier_2")) return false;
    expression_assign_suffix(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // NLS DOT (AS | AS_QUESTION | IS_A) LPAREN type_reference RPAREN
  //                      // `dot_call_access` ends with its own [block]; a second
  //                      // one here let every nesting level retry the whole body
  //                      // twice, going exponential on six-deep do-blocks.
  //                      | NLS dot_call_access
  //                      | namespace_access
  //                      | LBRACKET NLS [range_argument_list] [assign_op NLS expression] NLS RBRACKET [QUESTION !(NLS expression COLON)] index_assign_suffix?
  //                      | NLS DOT (INSTANCE_VAR | CLASS_VAR)
  //                      | NLS DOT IDENTIFIER assign_op expression
  static boolean postfix_op(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_op")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = postfix_op_0(builder_, level_ + 1);
    if (!result_) result_ = postfix_op_1(builder_, level_ + 1);
    if (!result_) result_ = namespace_access(builder_, level_ + 1);
    if (!result_) result_ = postfix_op_3(builder_, level_ + 1);
    if (!result_) result_ = postfix_op_4(builder_, level_ + 1);
    if (!result_) result_ = postfix_op_5(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS DOT (AS | AS_QUESTION | IS_A) LPAREN type_reference RPAREN
  private static boolean postfix_op_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_op_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DOT);
    result_ = result_ && postfix_op_0_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, LPAREN);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // AS | AS_QUESTION | IS_A
  private static boolean postfix_op_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_op_0_2")) return false;
    boolean result_;
    result_ = consumeToken(builder_, AS);
    if (!result_) result_ = consumeToken(builder_, AS_QUESTION);
    if (!result_) result_ = consumeToken(builder_, IS_A);
    return result_;
  }

  // NLS dot_call_access
  private static boolean postfix_op_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_op_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && dot_call_access(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // LBRACKET NLS [range_argument_list] [assign_op NLS expression] NLS RBRACKET [QUESTION !(NLS expression COLON)] index_assign_suffix?
  private static boolean postfix_op_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_op_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACKET);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && postfix_op_3_2(builder_, level_ + 1);
    result_ = result_ && postfix_op_3_3(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACKET);
    result_ = result_ && postfix_op_3_6(builder_, level_ + 1);
    result_ = result_ && postfix_op_3_7(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [range_argument_list]
  private static boolean postfix_op_3_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_op_3_2")) return false;
    range_argument_list(builder_, level_ + 1);
    return true;
  }

  // [assign_op NLS expression]
  private static boolean postfix_op_3_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_op_3_3")) return false;
    postfix_op_3_3_0(builder_, level_ + 1);
    return true;
  }

  // assign_op NLS expression
  private static boolean postfix_op_3_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_op_3_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = assign_op(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [QUESTION !(NLS expression COLON)]
  private static boolean postfix_op_3_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_op_3_6")) return false;
    postfix_op_3_6_0(builder_, level_ + 1);
    return true;
  }

  // QUESTION !(NLS expression COLON)
  private static boolean postfix_op_3_6_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_op_3_6_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, QUESTION);
    result_ = result_ && postfix_op_3_6_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !(NLS expression COLON)
  private static boolean postfix_op_3_6_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_op_3_6_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !postfix_op_3_6_0_1_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // NLS expression COLON
  private static boolean postfix_op_3_6_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_op_3_6_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // index_assign_suffix?
  private static boolean postfix_op_3_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_op_3_7")) return false;
    index_assign_suffix(builder_, level_ + 1);
    return true;
  }

  // NLS DOT (INSTANCE_VAR | CLASS_VAR)
  private static boolean postfix_op_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_op_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DOT);
    result_ = result_ && postfix_op_4_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // INSTANCE_VAR | CLASS_VAR
  private static boolean postfix_op_4_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_op_4_2")) return false;
    boolean result_;
    result_ = consumeToken(builder_, INSTANCE_VAR);
    if (!result_) result_ = consumeToken(builder_, CLASS_VAR);
    return result_;
  }

  // NLS DOT IDENTIFIER assign_op expression
  private static boolean postfix_op_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "postfix_op_5")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeTokens(builder_, 0, DOT, IDENTIFIER);
    result_ = result_ && assign_op(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // unary_expression ((DOUBLE_STAR | WRAP_DOUBLE_STAR) NLS unary_expression)*
  static boolean power_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "power_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = unary_expression(builder_, level_ + 1);
    result_ = result_ && power_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ((DOUBLE_STAR | WRAP_DOUBLE_STAR) NLS unary_expression)*
  private static boolean power_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "power_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!power_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "power_expression_1", pos_)) break;
    }
    return true;
  }

  // (DOUBLE_STAR | WRAP_DOUBLE_STAR) NLS unary_expression
  private static boolean power_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "power_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = power_expression_1_0_0(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && unary_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // DOUBLE_STAR | WRAP_DOUBLE_STAR
  private static boolean power_expression_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "power_expression_1_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, DOUBLE_STAR);
    if (!result_) result_ = consumeToken(builder_, WRAP_DOUBLE_STAR);
    return result_;
  }

  /* ********************************************************** */
  // grouped_expression
  //                              | type_receiver_expression
  //                              // Nilable class literal as a value (`option(name, Bool?)`
  //                              // binding to `T.class` — a console helper input.cr):
  //                              // CONSTANT + glued `?` only where an argument ends
  //                              // (`)`/`,` follow). The guard keeps real ternaries
  //                              // (`cond ? a : b` — expression follows `?`) on the
  //                              // expression-level QUESTION tail, never here.
  //                              // The full path form covers qualified types in value
  //                              // position (`read(JSON::PullParser?)`, `Array(Int32)?`).
  //                              // (type_single covers the qualified and generic
  //                              // shapes: `JSON::PullParser?`, `Array(Int32)?`,
  //                              // `Tuple(Int64, Int64)?`.)
  //                              | macro_array_tail
  //                              | array_literal
  //                              | hash_literal
  //                              | tuple_literal
  //                              | proc_literal
  //                              // Nilable/generic type as a bare argument
  //                              // (`Bool?`, `Array(Int32)?`, `Tuple(Int64, Int64)?`).
  //                              // `&QUESTION` is a lookahead BEFORE the arm, so it
  //                              // must run on the type's first token: keep this arm
  //                              // ahead of `namespace_access` only for the `?` form.
  //                              // (A general type-as-value arm here broke 5
  //                              // resolution tests — do not widen it.)
  //                              | (CONSTANT | namespace_access) (DOUBLE_COLON CONSTANT | namespace_access)* (type_arguments | named_tuple_type_args)? QUESTION &(RPAREN | COMMA | NEWLINE | DO | SEMICOLON | LBRACE | RBRACE | RBRACKET)
  //                              // Typed brace literal in positional value position:
  //                              // `Type{"k" => v}` has no named-argument colon in
  //                              // front of it. Only `{`-shaped literals belong here:
  //                              // the compiler reads `Type[...]` as an index call,
  //                              // so allowing `array_literal` stole `ENV["K"]?`.
  //                              | named_type_brace (hash_literal | tuple_literal) postfix_op*
  //                              | method_call_expression
  //                              | namespace_access
  //                              | bare_command_expression
  //                              | implicit_object_call
  //                              | literal
  //                              | instance_var_access
  //                              | class_var_access
  //                              | variable_reference
  //                              | typeof_expression
  //                              | sizeof_expression
  //                              | instance_sizeof_expression
  //                              | pointerof_expression
  //                              | offsetof_expression
  //                              | uninitialized_expression
  //                              | asm_expression
  //                              | macro_interpolation
  //                              | yield_expression
  //                              | macro_if_expression
  //                              | macro_control
  //                              | if_statement
  //                              | unless_statement
  //                              | while_statement
  //                              | until_statement
  //                              | select_statement
  //                              | case_statement
  //                              | begin_statement
  //                              | escaped_macro_statement
  //                              | return_expression
  //                              | break_expression
  //                              | next_expression
  static boolean primary_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "primary_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = grouped_expression(builder_, level_ + 1);
    if (!result_) result_ = type_receiver_expression(builder_, level_ + 1);
    if (!result_) result_ = macro_array_tail(builder_, level_ + 1);
    if (!result_) result_ = array_literal(builder_, level_ + 1);
    if (!result_) result_ = hash_literal(builder_, level_ + 1);
    if (!result_) result_ = tuple_literal(builder_, level_ + 1);
    if (!result_) result_ = proc_literal(builder_, level_ + 1);
    if (!result_) result_ = primary_expression_7(builder_, level_ + 1);
    if (!result_) result_ = primary_expression_8(builder_, level_ + 1);
    if (!result_) result_ = method_call_expression(builder_, level_ + 1);
    if (!result_) result_ = namespace_access(builder_, level_ + 1);
    if (!result_) result_ = bare_command_expression(builder_, level_ + 1);
    if (!result_) result_ = implicit_object_call(builder_, level_ + 1);
    if (!result_) result_ = literal(builder_, level_ + 1);
    if (!result_) result_ = instance_var_access(builder_, level_ + 1);
    if (!result_) result_ = class_var_access(builder_, level_ + 1);
    if (!result_) result_ = variable_reference(builder_, level_ + 1);
    if (!result_) result_ = typeof_expression(builder_, level_ + 1);
    if (!result_) result_ = sizeof_expression(builder_, level_ + 1);
    if (!result_) result_ = instance_sizeof_expression(builder_, level_ + 1);
    if (!result_) result_ = pointerof_expression(builder_, level_ + 1);
    if (!result_) result_ = offsetof_expression(builder_, level_ + 1);
    if (!result_) result_ = uninitialized_expression(builder_, level_ + 1);
    if (!result_) result_ = asm_expression(builder_, level_ + 1);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    if (!result_) result_ = yield_expression(builder_, level_ + 1);
    if (!result_) result_ = macro_if_expression(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = if_statement(builder_, level_ + 1);
    if (!result_) result_ = unless_statement(builder_, level_ + 1);
    if (!result_) result_ = while_statement(builder_, level_ + 1);
    if (!result_) result_ = until_statement(builder_, level_ + 1);
    if (!result_) result_ = select_statement(builder_, level_ + 1);
    if (!result_) result_ = case_statement(builder_, level_ + 1);
    if (!result_) result_ = begin_statement(builder_, level_ + 1);
    if (!result_) result_ = escaped_macro_statement(builder_, level_ + 1);
    if (!result_) result_ = return_expression(builder_, level_ + 1);
    if (!result_) result_ = break_expression(builder_, level_ + 1);
    if (!result_) result_ = next_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (CONSTANT | namespace_access) (DOUBLE_COLON CONSTANT | namespace_access)* (type_arguments | named_tuple_type_args)? QUESTION &(RPAREN | COMMA | NEWLINE | DO | SEMICOLON | LBRACE | RBRACE | RBRACKET)
  private static boolean primary_expression_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "primary_expression_7")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = primary_expression_7_0(builder_, level_ + 1);
    result_ = result_ && primary_expression_7_1(builder_, level_ + 1);
    result_ = result_ && primary_expression_7_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, QUESTION);
    result_ = result_ && primary_expression_7_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // CONSTANT | namespace_access
  private static boolean primary_expression_7_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "primary_expression_7_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = namespace_access(builder_, level_ + 1);
    return result_;
  }

  // (DOUBLE_COLON CONSTANT | namespace_access)*
  private static boolean primary_expression_7_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "primary_expression_7_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!primary_expression_7_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "primary_expression_7_1", pos_)) break;
    }
    return true;
  }

  // DOUBLE_COLON CONSTANT | namespace_access
  private static boolean primary_expression_7_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "primary_expression_7_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = parseTokens(builder_, 0, DOUBLE_COLON, CONSTANT);
    if (!result_) result_ = namespace_access(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (type_arguments | named_tuple_type_args)?
  private static boolean primary_expression_7_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "primary_expression_7_2")) return false;
    primary_expression_7_2_0(builder_, level_ + 1);
    return true;
  }

  // type_arguments | named_tuple_type_args
  private static boolean primary_expression_7_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "primary_expression_7_2_0")) return false;
    boolean result_;
    result_ = type_arguments(builder_, level_ + 1);
    if (!result_) result_ = named_tuple_type_args(builder_, level_ + 1);
    return result_;
  }

  // &(RPAREN | COMMA | NEWLINE | DO | SEMICOLON | LBRACE | RBRACE | RBRACKET)
  private static boolean primary_expression_7_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "primary_expression_7_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = primary_expression_7_4_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // RPAREN | COMMA | NEWLINE | DO | SEMICOLON | LBRACE | RBRACE | RBRACKET
  private static boolean primary_expression_7_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "primary_expression_7_4_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, RPAREN);
    if (!result_) result_ = consumeToken(builder_, COMMA);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, DO);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    if (!result_) result_ = consumeToken(builder_, LBRACE);
    if (!result_) result_ = consumeToken(builder_, RBRACE);
    if (!result_) result_ = consumeToken(builder_, RBRACKET);
    return result_;
  }

  // named_type_brace (hash_literal | tuple_literal) postfix_op*
  private static boolean primary_expression_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "primary_expression_8")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = named_type_brace(builder_, level_ + 1);
    result_ = result_ && primary_expression_8_1(builder_, level_ + 1);
    result_ = result_ && primary_expression_8_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // hash_literal | tuple_literal
  private static boolean primary_expression_8_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "primary_expression_8_1")) return false;
    boolean result_;
    result_ = hash_literal(builder_, level_ + 1);
    if (!result_) result_ = tuple_literal(builder_, level_ + 1);
    return result_;
  }

  // postfix_op*
  private static boolean primary_expression_8_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "primary_expression_8_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!postfix_op(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "primary_expression_8_2", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // macro_control (NLS macro_control)* NLS?
  static boolean proc_lead(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_lead")) return false;
    if (!nextTokenIs(builder_, MACRO_CONTROL_BEGIN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_control(builder_, level_ + 1);
    result_ = result_ && proc_lead_1(builder_, level_ + 1);
    result_ = result_ && proc_lead_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS macro_control)*
  private static boolean proc_lead_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_lead_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!proc_lead_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "proc_lead_1", pos_)) break;
    }
    return true;
  }

  // NLS macro_control
  private static boolean proc_lead_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_lead_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && macro_control(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS?
  private static boolean proc_lead_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_lead_2")) return false;
    NLS(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // ARROW LPAREN NLS proc_parameter_list NLS RPAREN proc_return_type? LBRACE statement_list RBRACE
  //                | ARROW LPAREN NLS proc_parameter_list NLS RPAREN proc_return_type? DO statement_list END
  //                | ARROW proc_return_type? LBRACE statement_list RBRACE
  //                | ARROW proc_return_type? DO statement_list END
  //                | ARROW (instance_var_access | class_var_access | IDENTIFIER | CONSTANT) [DOT (IDENTIFIER | CONSTANT)] [LPAREN type_reference (COMMA type_reference)* RPAREN]
  public static boolean proc_literal(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal")) return false;
    if (!nextTokenIs(builder_, ARROW)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = proc_literal_0(builder_, level_ + 1);
    if (!result_) result_ = proc_literal_1(builder_, level_ + 1);
    if (!result_) result_ = proc_literal_2(builder_, level_ + 1);
    if (!result_) result_ = proc_literal_3(builder_, level_ + 1);
    if (!result_) result_ = proc_literal_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, PROC_LITERAL, result_);
    return result_;
  }

  // ARROW LPAREN NLS proc_parameter_list NLS RPAREN proc_return_type? LBRACE statement_list RBRACE
  private static boolean proc_literal_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, ARROW, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && proc_parameter_list(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    result_ = result_ && proc_literal_0_6(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, LBRACE);
    result_ = result_ && statement_list(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // proc_return_type?
  private static boolean proc_literal_0_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_0_6")) return false;
    proc_return_type(builder_, level_ + 1);
    return true;
  }

  // ARROW LPAREN NLS proc_parameter_list NLS RPAREN proc_return_type? DO statement_list END
  private static boolean proc_literal_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, ARROW, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && proc_parameter_list(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    result_ = result_ && proc_literal_1_6(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DO);
    result_ = result_ && statement_list(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // proc_return_type?
  private static boolean proc_literal_1_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_1_6")) return false;
    proc_return_type(builder_, level_ + 1);
    return true;
  }

  // ARROW proc_return_type? LBRACE statement_list RBRACE
  private static boolean proc_literal_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ARROW);
    result_ = result_ && proc_literal_2_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, LBRACE);
    result_ = result_ && statement_list(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // proc_return_type?
  private static boolean proc_literal_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_2_1")) return false;
    proc_return_type(builder_, level_ + 1);
    return true;
  }

  // ARROW proc_return_type? DO statement_list END
  private static boolean proc_literal_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ARROW);
    result_ = result_ && proc_literal_3_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DO);
    result_ = result_ && statement_list(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // proc_return_type?
  private static boolean proc_literal_3_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_3_1")) return false;
    proc_return_type(builder_, level_ + 1);
    return true;
  }

  // ARROW (instance_var_access | class_var_access | IDENTIFIER | CONSTANT) [DOT (IDENTIFIER | CONSTANT)] [LPAREN type_reference (COMMA type_reference)* RPAREN]
  private static boolean proc_literal_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ARROW);
    result_ = result_ && proc_literal_4_1(builder_, level_ + 1);
    result_ = result_ && proc_literal_4_2(builder_, level_ + 1);
    result_ = result_ && proc_literal_4_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // instance_var_access | class_var_access | IDENTIFIER | CONSTANT
  private static boolean proc_literal_4_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_4_1")) return false;
    boolean result_;
    result_ = instance_var_access(builder_, level_ + 1);
    if (!result_) result_ = class_var_access(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    return result_;
  }

  // [DOT (IDENTIFIER | CONSTANT)]
  private static boolean proc_literal_4_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_4_2")) return false;
    proc_literal_4_2_0(builder_, level_ + 1);
    return true;
  }

  // DOT (IDENTIFIER | CONSTANT)
  private static boolean proc_literal_4_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_4_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOT);
    result_ = result_ && proc_literal_4_2_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER | CONSTANT
  private static boolean proc_literal_4_2_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_4_2_0_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    return result_;
  }

  // [LPAREN type_reference (COMMA type_reference)* RPAREN]
  private static boolean proc_literal_4_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_4_3")) return false;
    proc_literal_4_3_0(builder_, level_ + 1);
    return true;
  }

  // LPAREN type_reference (COMMA type_reference)* RPAREN
  private static boolean proc_literal_4_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_4_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && proc_literal_4_3_0_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA type_reference)*
  private static boolean proc_literal_4_3_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_4_3_0_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!proc_literal_4_3_0_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "proc_literal_4_3_0_2", pos_)) break;
    }
    return true;
  }

  // COMMA type_reference
  private static boolean proc_literal_4_3_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_literal_4_3_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // [proc_lead? parameter_list proc_trail?]
  static boolean proc_parameter_list(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_parameter_list")) return false;
    proc_parameter_list_0(builder_, level_ + 1);
    return true;
  }

  // proc_lead? parameter_list proc_trail?
  private static boolean proc_parameter_list_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_parameter_list_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = proc_parameter_list_0_0(builder_, level_ + 1);
    result_ = result_ && parameter_list(builder_, level_ + 1);
    result_ = result_ && proc_parameter_list_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // proc_lead?
  private static boolean proc_parameter_list_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_parameter_list_0_0")) return false;
    proc_lead(builder_, level_ + 1);
    return true;
  }

  // proc_trail?
  private static boolean proc_parameter_list_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_parameter_list_0_2")) return false;
    proc_trail(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // COLON NLS type_reference
  static boolean proc_return_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_return_type")) return false;
    if (!nextTokenIs(builder_, COLON)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // NLS macro_control (NLS macro_control)*
  static boolean proc_trail(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_trail")) return false;
    if (!nextTokenIs(builder_, "", MACRO_CONTROL_BEGIN, NEWLINE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && macro_control(builder_, level_ + 1);
    result_ = result_ && proc_trail_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS macro_control)*
  private static boolean proc_trail_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_trail_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!proc_trail_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "proc_trail_2", pos_)) break;
    }
    return true;
  }

  // NLS macro_control
  private static boolean proc_trail_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proc_trail_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && macro_control(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (instance_var_access | class_var_access | IDENTIFIER | SELF DOT IDENTIFIER) COLON type_reference [ASSIGN expression]
  public static boolean property_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "property_declaration")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, PROPERTY_DECLARATION, "<property declaration>");
    result_ = property_declaration_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && property_declaration_3(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // instance_var_access | class_var_access | IDENTIFIER | SELF DOT IDENTIFIER
  private static boolean property_declaration_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "property_declaration_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = instance_var_access(builder_, level_ + 1);
    if (!result_) result_ = class_var_access(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = parseTokens(builder_, 0, SELF, DOT, IDENTIFIER);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [ASSIGN expression]
  private static boolean property_declaration_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "property_declaration_3")) return false;
    property_declaration_3_0(builder_, level_ + 1);
    return true;
  }

  // ASSIGN expression
  private static boolean property_declaration_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "property_declaration_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ASSIGN);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // property_macro_name (bare_property_arg (COMMA NLS bare_property_arg)* | bare_property_arg) [block]
  public static boolean property_macro(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "property_macro")) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, PROPERTY_MACRO, "<property macro>");
    result_ = property_macro_name(builder_, level_ + 1);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, property_macro_1(builder_, level_ + 1));
    result_ = pinned_ && property_macro_2(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // bare_property_arg (COMMA NLS bare_property_arg)* | bare_property_arg
  private static boolean property_macro_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "property_macro_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = property_macro_1_0(builder_, level_ + 1);
    if (!result_) result_ = bare_property_arg(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // bare_property_arg (COMMA NLS bare_property_arg)*
  private static boolean property_macro_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "property_macro_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_property_arg(builder_, level_ + 1);
    result_ = result_ && property_macro_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA NLS bare_property_arg)*
  private static boolean property_macro_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "property_macro_1_0_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!property_macro_1_0_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "property_macro_1_0_1", pos_)) break;
    }
    return true;
  }

  // COMMA NLS bare_property_arg
  private static boolean property_macro_1_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "property_macro_1_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_property_arg(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [block]
  private static boolean property_macro_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "property_macro_2")) return false;
    block(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // "getter?" | "getter" | "setter?" | "setter" | "property?" | "property" | "class_getter?" | "class_getter" | "class_setter?" | "class_setter" | "class_property?" | "class_property"
  static boolean property_macro_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "property_macro_name")) return false;
    boolean result_;
    result_ = consumeToken(builder_, "getter?");
    if (!result_) result_ = consumeToken(builder_, "getter");
    if (!result_) result_ = consumeToken(builder_, "setter?");
    if (!result_) result_ = consumeToken(builder_, "setter");
    if (!result_) result_ = consumeToken(builder_, "property?");
    if (!result_) result_ = consumeToken(builder_, "property");
    if (!result_) result_ = consumeToken(builder_, "class_getter?");
    if (!result_) result_ = consumeToken(builder_, "class_getter");
    if (!result_) result_ = consumeToken(builder_, "class_setter?");
    if (!result_) result_ = consumeToken(builder_, "class_setter");
    if (!result_) result_ = consumeToken(builder_, "class_property?");
    if (!result_) result_ = consumeToken(builder_, "class_property");
    return result_;
  }

  /* ********************************************************** */
  // (DOUBLE_COLON (CONSTANT | macro_interpolation))*
  static boolean qualified_path_rest(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_path_rest")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!qualified_path_rest_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "qualified_path_rest", pos_)) break;
    }
    return true;
  }

  // DOUBLE_COLON (CONSTANT | macro_interpolation)
  private static boolean qualified_path_rest_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_path_rest_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOUBLE_COLON);
    result_ = result_ && qualified_path_rest_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // CONSTANT | macro_interpolation
  private static boolean qualified_path_rest_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_path_rest_0_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // named_argument | index_ternary | range_expression !range_extends | argument
  static boolean range_argument(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "range_argument")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = named_argument(builder_, level_ + 1);
    if (!result_) result_ = index_ternary(builder_, level_ + 1);
    if (!result_) result_ = range_argument_2(builder_, level_ + 1);
    if (!result_) result_ = argument(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // range_expression !range_extends
  private static boolean range_argument_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "range_argument_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = range_expression(builder_, level_ + 1);
    result_ = result_ && range_argument_2_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !range_extends
  private static boolean range_argument_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "range_argument_2_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !range_extends(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // range_argument (NLS COMMA NLS range_argument)* [NLS COMMA]
  static boolean range_argument_list(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "range_argument_list")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = range_argument(builder_, level_ + 1);
    result_ = result_ && range_argument_list_1(builder_, level_ + 1);
    result_ = result_ && range_argument_list_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS COMMA NLS range_argument)*
  private static boolean range_argument_list_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "range_argument_list_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!range_argument_list_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "range_argument_list_1", pos_)) break;
    }
    return true;
  }

  // NLS COMMA NLS range_argument
  private static boolean range_argument_list_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "range_argument_list_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && range_argument(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [NLS COMMA]
  private static boolean range_argument_list_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "range_argument_list_2")) return false;
    range_argument_list_2_0(builder_, level_ + 1);
    return true;
  }

  // NLS COMMA
  private static boolean range_argument_list_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "range_argument_list_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // [or_bitwise_expression] (DOTDOT | DOTDOTDOT) NLS [or_bitwise_expression]
  //                            | or_bitwise_expression
  static boolean range_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "range_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = range_expression_0(builder_, level_ + 1);
    if (!result_) result_ = or_bitwise_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [or_bitwise_expression] (DOTDOT | DOTDOTDOT) NLS [or_bitwise_expression]
  private static boolean range_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "range_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = range_expression_0_0(builder_, level_ + 1);
    result_ = result_ && range_expression_0_1(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && range_expression_0_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [or_bitwise_expression]
  private static boolean range_expression_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "range_expression_0_0")) return false;
    or_bitwise_expression(builder_, level_ + 1);
    return true;
  }

  // DOTDOT | DOTDOTDOT
  private static boolean range_expression_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "range_expression_0_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, DOTDOT);
    if (!result_) result_ = consumeToken(builder_, DOTDOTDOT);
    return result_;
  }

  // [or_bitwise_expression]
  private static boolean range_expression_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "range_expression_0_3")) return false;
    or_bitwise_expression(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // OR_OR | AND_AND | EQ | NEQ | LT | GT | LTE | GTE | SPACESHIP | CASE_EQ | MATCH_OP
  static boolean range_extends(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "range_extends")) return false;
    boolean result_;
    result_ = consumeToken(builder_, OR_OR);
    if (!result_) result_ = consumeToken(builder_, AND_AND);
    if (!result_) result_ = consumeToken(builder_, EQ);
    if (!result_) result_ = consumeToken(builder_, NEQ);
    if (!result_) result_ = consumeToken(builder_, LT);
    if (!result_) result_ = consumeToken(builder_, GT);
    if (!result_) result_ = consumeToken(builder_, LTE);
    if (!result_) result_ = consumeToken(builder_, GTE);
    if (!result_) result_ = consumeToken(builder_, SPACESHIP);
    if (!result_) result_ = consumeToken(builder_, CASE_EQ);
    if (!result_) result_ = consumeToken(builder_, MATCH_OP);
    return result_;
  }

  /* ********************************************************** */
  // RECORD type_name [type_parameters] [superclass_clause] [COMMA NLS record_field (COMMA NLS record_field)*] (DO class_body END)?
  public static boolean record_definition(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_definition")) return false;
    if (!nextTokenIs(builder_, RECORD)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, RECORD_DEFINITION, null);
    result_ = consumeToken(builder_, RECORD);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, type_name(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, record_definition_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, record_definition_3(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, record_definition_4(builder_, level_ + 1)) && result_;
    result_ = pinned_ && record_definition_5(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [type_parameters]
  private static boolean record_definition_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_definition_2")) return false;
    type_parameters(builder_, level_ + 1);
    return true;
  }

  // [superclass_clause]
  private static boolean record_definition_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_definition_3")) return false;
    superclass_clause(builder_, level_ + 1);
    return true;
  }

  // [COMMA NLS record_field (COMMA NLS record_field)*]
  private static boolean record_definition_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_definition_4")) return false;
    record_definition_4_0(builder_, level_ + 1);
    return true;
  }

  // COMMA NLS record_field (COMMA NLS record_field)*
  private static boolean record_definition_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_definition_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && record_field(builder_, level_ + 1);
    result_ = result_ && record_definition_4_0_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA NLS record_field)*
  private static boolean record_definition_4_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_definition_4_0_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!record_definition_4_0_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "record_definition_4_0_3", pos_)) break;
    }
    return true;
  }

  // COMMA NLS record_field
  private static boolean record_definition_4_0_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_definition_4_0_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && record_field(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (DO class_body END)?
  private static boolean record_definition_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_definition_5")) return false;
    record_definition_5_0(builder_, level_ + 1);
    return true;
  }

  // DO class_body END
  private static boolean record_definition_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_definition_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DO);
    result_ = result_ && class_body(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (IDENTIFIER | keyword_as_record_field) [COLON type_reference] [ASSIGN expression] | STAR
  public static boolean record_field(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_field")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, RECORD_FIELD, "<record field>");
    result_ = record_field_0(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, STAR);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (IDENTIFIER | keyword_as_record_field) [COLON type_reference] [ASSIGN expression]
  private static boolean record_field_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_field_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = record_field_0_0(builder_, level_ + 1);
    result_ = result_ && record_field_0_1(builder_, level_ + 1);
    result_ = result_ && record_field_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER | keyword_as_record_field
  private static boolean record_field_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_field_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = keyword_as_record_field(builder_, level_ + 1);
    return result_;
  }

  // [COLON type_reference]
  private static boolean record_field_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_field_0_1")) return false;
    record_field_0_1_0(builder_, level_ + 1);
    return true;
  }

  // COLON type_reference
  private static boolean record_field_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_field_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [ASSIGN expression]
  private static boolean record_field_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_field_0_2")) return false;
    record_field_0_2_0(builder_, level_ + 1);
    return true;
  }

  // ASSIGN expression
  private static boolean record_field_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_field_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ASSIGN);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // REGEX_BEGIN (REGEX_LITERAL | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END)* REGEX_END
  public static boolean regex_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "regex_expression")) return false;
    if (!nextTokenIs(builder_, REGEX_BEGIN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, REGEX_BEGIN);
    result_ = result_ && regex_expression_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, REGEX_END);
    exit_section_(builder_, marker_, REGEX_EXPRESSION, result_);
    return result_;
  }

  // (REGEX_LITERAL | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END)*
  private static boolean regex_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "regex_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!regex_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "regex_expression_1", pos_)) break;
    }
    return true;
  }

  // REGEX_LITERAL | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END
  private static boolean regex_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "regex_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, REGEX_LITERAL);
    if (!result_) result_ = consumeToken(builder_, STRING_ESCAPE);
    if (!result_) result_ = regex_expression_1_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END
  private static boolean regex_expression_1_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "regex_expression_1_0_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STRING_INTERPOLATION_BEGIN);
    result_ = result_ && interpolation_expression(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, STRING_INTERPOLATION_END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // REQUIRE string_expression
  public static boolean require_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "require_statement")) return false;
    if (!nextTokenIs(builder_, REQUIRE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, REQUIRE_STATEMENT, null);
    result_ = consumeToken(builder_, REQUIRE);
    pinned_ = result_; // pin = 1
    result_ = result_ && string_expression(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // RESCUE [rescue_spec] then_clause statement_list
  public static boolean rescue_clause(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "rescue_clause")) return false;
    if (!nextTokenIs(builder_, RESCUE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, RESCUE);
    result_ = result_ && rescue_clause_1(builder_, level_ + 1);
    result_ = result_ && then_clause(builder_, level_ + 1);
    result_ = result_ && statement_list(builder_, level_ + 1);
    exit_section_(builder_, marker_, RESCUE_CLAUSE, result_);
    return result_;
  }

  // [rescue_spec]
  private static boolean rescue_clause_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "rescue_clause_1")) return false;
    rescue_spec(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // IDENTIFIER COLON type_reference
  //                       | IDENTIFIER
  //                       | type_reference (NLS macro_control | NLS PIPE NLS type_reference)*
  static boolean rescue_spec(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "rescue_spec")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = rescue_spec_0(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = rescue_spec_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER COLON type_reference
  private static boolean rescue_spec_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "rescue_spec_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, IDENTIFIER, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // type_reference (NLS macro_control | NLS PIPE NLS type_reference)*
  private static boolean rescue_spec_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "rescue_spec_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_reference(builder_, level_ + 1);
    result_ = result_ && rescue_spec_2_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS macro_control | NLS PIPE NLS type_reference)*
  private static boolean rescue_spec_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "rescue_spec_2_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!rescue_spec_2_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "rescue_spec_2_1", pos_)) break;
    }
    return true;
  }

  // NLS macro_control | NLS PIPE NLS type_reference
  private static boolean rescue_spec_2_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "rescue_spec_2_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = rescue_spec_2_1_0_0(builder_, level_ + 1);
    if (!result_) result_ = rescue_spec_2_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS macro_control
  private static boolean rescue_spec_2_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "rescue_spec_2_1_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && macro_control(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // NLS PIPE NLS type_reference
  private static boolean rescue_spec_2_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "rescue_spec_2_1_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, PIPE);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // RETURN assignment (COMMA NLS expression)*
  //                     | RETURN expression? (COMMA NLS expression)*
  public static boolean return_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_expression")) return false;
    if (!nextTokenIs(builder_, RETURN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = return_expression_0(builder_, level_ + 1);
    if (!result_) result_ = return_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, RETURN_EXPRESSION, result_);
    return result_;
  }

  // RETURN assignment (COMMA NLS expression)*
  private static boolean return_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, RETURN);
    result_ = result_ && assignment(builder_, level_ + 1);
    result_ = result_ && return_expression_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA NLS expression)*
  private static boolean return_expression_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_expression_0_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!return_expression_0_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "return_expression_0_2", pos_)) break;
    }
    return true;
  }

  // COMMA NLS expression
  private static boolean return_expression_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_expression_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // RETURN expression? (COMMA NLS expression)*
  private static boolean return_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_expression_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, RETURN);
    result_ = result_ && return_expression_1_1(builder_, level_ + 1);
    result_ = result_ && return_expression_1_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // expression?
  private static boolean return_expression_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_expression_1_1")) return false;
    expression(builder_, level_ + 1);
    return true;
  }

  // (COMMA NLS expression)*
  private static boolean return_expression_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_expression_1_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!return_expression_1_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "return_expression_1_2", pos_)) break;
    }
    return true;
  }

  // COMMA NLS expression
  private static boolean return_expression_1_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_expression_1_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // RETURN postfix_modifier
  //                    | RETURN assignment (COMMA NLS expression)* [postfix_modifier]
  //                    | RETURN expression? (COMMA NLS expression)* [postfix_modifier]
  //                    | RETURN
  public static boolean return_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_statement")) return false;
    if (!nextTokenIs(builder_, RETURN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = return_statement_0(builder_, level_ + 1);
    if (!result_) result_ = return_statement_1(builder_, level_ + 1);
    if (!result_) result_ = return_statement_2(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, RETURN);
    exit_section_(builder_, marker_, RETURN_STATEMENT, result_);
    return result_;
  }

  // RETURN postfix_modifier
  private static boolean return_statement_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_statement_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, RETURN);
    result_ = result_ && postfix_modifier(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // RETURN assignment (COMMA NLS expression)* [postfix_modifier]
  private static boolean return_statement_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_statement_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, RETURN);
    result_ = result_ && assignment(builder_, level_ + 1);
    result_ = result_ && return_statement_1_2(builder_, level_ + 1);
    result_ = result_ && return_statement_1_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA NLS expression)*
  private static boolean return_statement_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_statement_1_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!return_statement_1_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "return_statement_1_2", pos_)) break;
    }
    return true;
  }

  // COMMA NLS expression
  private static boolean return_statement_1_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_statement_1_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [postfix_modifier]
  private static boolean return_statement_1_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_statement_1_3")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  // RETURN expression? (COMMA NLS expression)* [postfix_modifier]
  private static boolean return_statement_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_statement_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, RETURN);
    result_ = result_ && return_statement_2_1(builder_, level_ + 1);
    result_ = result_ && return_statement_2_2(builder_, level_ + 1);
    result_ = result_ && return_statement_2_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // expression?
  private static boolean return_statement_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_statement_2_1")) return false;
    expression(builder_, level_ + 1);
    return true;
  }

  // (COMMA NLS expression)*
  private static boolean return_statement_2_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_statement_2_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!return_statement_2_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "return_statement_2_2", pos_)) break;
    }
    return true;
  }

  // COMMA NLS expression
  private static boolean return_statement_2_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_statement_2_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [postfix_modifier]
  private static boolean return_statement_2_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "return_statement_2_3")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // SELECT NEWLINE+ select_when_clause+ [else_clause] END
  public static boolean select_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "select_statement")) return false;
    if (!nextTokenIs(builder_, SELECT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, SELECT);
    result_ = result_ && select_statement_1(builder_, level_ + 1);
    result_ = result_ && select_statement_2(builder_, level_ + 1);
    result_ = result_ && select_statement_3(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, END);
    exit_section_(builder_, marker_, SELECT_STATEMENT, result_);
    return result_;
  }

  // NEWLINE+
  private static boolean select_statement_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "select_statement_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, NEWLINE);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!consumeToken(builder_, NEWLINE)) break;
      if (!empty_element_parsed_guard_(builder_, "select_statement_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // select_when_clause+
  private static boolean select_statement_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "select_statement_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = select_when_clause(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!select_when_clause(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "select_statement_2", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [else_clause]
  private static boolean select_statement_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "select_statement_3")) return false;
    else_clause(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // WHEN statement then_clause statement_list
  public static boolean select_when_clause(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "select_when_clause")) return false;
    if (!nextTokenIs(builder_, WHEN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, WHEN);
    result_ = result_ && statement(builder_, level_ + 1);
    result_ = result_ && then_clause(builder_, level_ + 1);
    result_ = result_ && statement_list(builder_, level_ + 1);
    exit_section_(builder_, marker_, SELECT_WHEN_CLAUSE, result_);
    return result_;
  }

  /* ********************************************************** */
  // additive_expression ((LSHIFT | RSHIFT) NLS additive_expression)*
  static boolean shift_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "shift_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = additive_expression(builder_, level_ + 1);
    result_ = result_ && shift_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ((LSHIFT | RSHIFT) NLS additive_expression)*
  private static boolean shift_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "shift_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!shift_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "shift_expression_1", pos_)) break;
    }
    return true;
  }

  // (LSHIFT | RSHIFT) NLS additive_expression
  private static boolean shift_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "shift_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = shift_expression_1_0_0(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && additive_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // LSHIFT | RSHIFT
  private static boolean shift_expression_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "shift_expression_1_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, LSHIFT);
    if (!result_) result_ = consumeToken(builder_, RSHIFT);
    return result_;
  }

  /* ********************************************************** */
  // SIZEOF LPAREN NLS type_reference NLS RPAREN
  public static boolean sizeof_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "sizeof_expression")) return false;
    if (!nextTokenIs(builder_, SIZEOF)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, SIZEOF_EXPRESSION, null);
    result_ = consumeTokens(builder_, 1, SIZEOF, LPAREN);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, NLS(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, type_reference(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, NLS(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, RPAREN) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // (STAR | DOUBLE_STAR) type_reference
  static boolean splat_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "splat_type")) return false;
    if (!nextTokenIs(builder_, "", DOUBLE_STAR, STAR)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = splat_type_0(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // STAR | DOUBLE_STAR
  private static boolean splat_type_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "splat_type_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR);
    return result_;
  }

  /* ********************************************************** */
  // !WHEN (if_statement
  //             | unless_statement
  //             | while_statement
  //             | until_statement
  //             | begin_statement
  //             | for_statement
  //             | select_statement
  //             | return_statement
  //             | break_statement
  //             | next_statement
  //             | yield_statement
  //             | with_yield_statement
  //             | require_statement
  //             | include_statement
  //             | extend_statement
  //             | multi_assignment
  //             | property_declaration
  //             | &(property_macro_name (IDENTIFIER | keyword_as_record_field | NEXT | SYMBOL_LITERAL | LPAREN | macro_interpolation)) property_macro
  //             | assignment
  //             | constant_assignment
  //             | macro_control
  //             | escaped_macro_statement
  //             | dot_space_statement
  //             | bare_command_space_first
  //             | bare_command_expression
  //             | method_definition
  //             | macro_definition
  //             | macro_definition_open
  //             | expression_statement) heredoc_deferred_body*
  public static boolean statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "statement")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, STATEMENT, "<statement>");
    result_ = statement_0(builder_, level_ + 1);
    result_ = result_ && statement_1(builder_, level_ + 1);
    result_ = result_ && statement_2(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // !WHEN
  private static boolean statement_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "statement_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, WHEN);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // if_statement
  //             | unless_statement
  //             | while_statement
  //             | until_statement
  //             | begin_statement
  //             | for_statement
  //             | select_statement
  //             | return_statement
  //             | break_statement
  //             | next_statement
  //             | yield_statement
  //             | with_yield_statement
  //             | require_statement
  //             | include_statement
  //             | extend_statement
  //             | multi_assignment
  //             | property_declaration
  //             | &(property_macro_name (IDENTIFIER | keyword_as_record_field | NEXT | SYMBOL_LITERAL | LPAREN | macro_interpolation)) property_macro
  //             | assignment
  //             | constant_assignment
  //             | macro_control
  //             | escaped_macro_statement
  //             | dot_space_statement
  //             | bare_command_space_first
  //             | bare_command_expression
  //             | method_definition
  //             | macro_definition
  //             | macro_definition_open
  //             | expression_statement
  private static boolean statement_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "statement_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = if_statement(builder_, level_ + 1);
    if (!result_) result_ = unless_statement(builder_, level_ + 1);
    if (!result_) result_ = while_statement(builder_, level_ + 1);
    if (!result_) result_ = until_statement(builder_, level_ + 1);
    if (!result_) result_ = begin_statement(builder_, level_ + 1);
    if (!result_) result_ = for_statement(builder_, level_ + 1);
    if (!result_) result_ = select_statement(builder_, level_ + 1);
    if (!result_) result_ = return_statement(builder_, level_ + 1);
    if (!result_) result_ = break_statement(builder_, level_ + 1);
    if (!result_) result_ = next_statement(builder_, level_ + 1);
    if (!result_) result_ = yield_statement(builder_, level_ + 1);
    if (!result_) result_ = with_yield_statement(builder_, level_ + 1);
    if (!result_) result_ = require_statement(builder_, level_ + 1);
    if (!result_) result_ = include_statement(builder_, level_ + 1);
    if (!result_) result_ = extend_statement(builder_, level_ + 1);
    if (!result_) result_ = multi_assignment(builder_, level_ + 1);
    if (!result_) result_ = property_declaration(builder_, level_ + 1);
    if (!result_) result_ = statement_1_17(builder_, level_ + 1);
    if (!result_) result_ = assignment(builder_, level_ + 1);
    if (!result_) result_ = constant_assignment(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = escaped_macro_statement(builder_, level_ + 1);
    if (!result_) result_ = dot_space_statement(builder_, level_ + 1);
    if (!result_) result_ = bare_command_space_first(builder_, level_ + 1);
    if (!result_) result_ = bare_command_expression(builder_, level_ + 1);
    if (!result_) result_ = method_definition(builder_, level_ + 1);
    if (!result_) result_ = macro_definition(builder_, level_ + 1);
    if (!result_) result_ = macro_definition_open(builder_, level_ + 1);
    if (!result_) result_ = expression_statement(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &(property_macro_name (IDENTIFIER | keyword_as_record_field | NEXT | SYMBOL_LITERAL | LPAREN | macro_interpolation)) property_macro
  private static boolean statement_1_17(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "statement_1_17")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = statement_1_17_0(builder_, level_ + 1);
    result_ = result_ && property_macro(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &(property_macro_name (IDENTIFIER | keyword_as_record_field | NEXT | SYMBOL_LITERAL | LPAREN | macro_interpolation))
  private static boolean statement_1_17_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "statement_1_17_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = statement_1_17_0_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // property_macro_name (IDENTIFIER | keyword_as_record_field | NEXT | SYMBOL_LITERAL | LPAREN | macro_interpolation)
  private static boolean statement_1_17_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "statement_1_17_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = property_macro_name(builder_, level_ + 1);
    result_ = result_ && statement_1_17_0_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER | keyword_as_record_field | NEXT | SYMBOL_LITERAL | LPAREN | macro_interpolation
  private static boolean statement_1_17_0_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "statement_1_17_0_0_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = keyword_as_record_field(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, NEXT);
    if (!result_) result_ = consumeToken(builder_, SYMBOL_LITERAL);
    if (!result_) result_ = consumeToken(builder_, LPAREN);
    if (!result_) result_ = macro_interpolation(builder_, level_ + 1);
    return result_;
  }

  // heredoc_deferred_body*
  private static boolean statement_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "statement_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!heredoc_deferred_body(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "statement_2", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // statement_or_separator*
  public static boolean statement_list(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "statement_list")) return false;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, STATEMENT_LIST, "<statement list>");
    while (true) {
      int pos_ = current_position_(builder_);
      if (!statement_or_separator(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "statement_list", pos_)) break;
    }
    exit_section_(builder_, level_, marker_, true, false, null);
    return true;
  }

  /* ********************************************************** */
  // NEWLINE | SEMICOLON | statement
  static boolean statement_or_separator(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "statement_or_separator")) return false;
    boolean result_;
    result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    if (!result_) result_ = statement(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // (STRING_LITERAL | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END)+
  public static boolean string_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "string_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, STRING_EXPRESSION, "<string expression>");
    result_ = string_expression_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!string_expression_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "string_expression", pos_)) break;
    }
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // STRING_LITERAL | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END
  private static boolean string_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "string_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STRING_LITERAL);
    if (!result_) result_ = consumeToken(builder_, STRING_ESCAPE);
    if (!result_) result_ = string_expression_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END
  private static boolean string_expression_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "string_expression_0_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STRING_INTERPOLATION_BEGIN);
    result_ = result_ && interpolation_expression(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, STRING_INTERPOLATION_END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // [ABSTRACT] STRUCT type_name [type_parameters] [superclass_clause] class_body END
  public static boolean struct_definition(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "struct_definition")) return false;
    if (!nextTokenIs(builder_, "<struct definition>", ABSTRACT, STRUCT)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, STRUCT_DEFINITION, "<struct definition>");
    result_ = struct_definition_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, STRUCT);
    pinned_ = result_; // pin = 2
    result_ = result_ && report_error_(builder_, type_name(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, struct_definition_3(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, struct_definition_4(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, class_body(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, END) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [ABSTRACT]
  private static boolean struct_definition_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "struct_definition_0")) return false;
    consumeToken(builder_, ABSTRACT);
    return true;
  }

  // [type_parameters]
  private static boolean struct_definition_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "struct_definition_3")) return false;
    type_parameters(builder_, level_ + 1);
    return true;
  }

  // [superclass_clause]
  private static boolean struct_definition_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "struct_definition_4")) return false;
    superclass_clause(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // LT type_reference
  public static boolean superclass_clause(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "superclass_clause")) return false;
    if (!nextTokenIs(builder_, LT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LT);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, SUPERCLASS_CLAUSE, result_);
    return result_;
  }

  /* ********************************************************** */
  // SYMBOL_COLON (STRING_LITERAL | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END)+
  public static boolean symbol_string_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "symbol_string_expression")) return false;
    if (!nextTokenIs(builder_, SYMBOL_COLON)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, SYMBOL_COLON);
    result_ = result_ && symbol_string_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, SYMBOL_STRING_EXPRESSION, result_);
    return result_;
  }

  // (STRING_LITERAL | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END)+
  private static boolean symbol_string_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "symbol_string_expression_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = symbol_string_expression_1_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!symbol_string_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "symbol_string_expression_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // STRING_LITERAL | STRING_ESCAPE | STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END
  private static boolean symbol_string_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "symbol_string_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STRING_LITERAL);
    if (!result_) result_ = consumeToken(builder_, STRING_ESCAPE);
    if (!result_) result_ = symbol_string_expression_1_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // STRING_INTERPOLATION_BEGIN interpolation_expression STRING_INTERPOLATION_END
  private static boolean symbol_string_expression_1_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "symbol_string_expression_1_0_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STRING_INTERPOLATION_BEGIN);
    result_ = result_ && interpolation_expression(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, STRING_INTERPOLATION_END);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // THEN | NEWLINE | SEMICOLON
  static boolean then_clause(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "then_clause")) return false;
    boolean result_;
    result_ = consumeToken(builder_, THEN);
    if (!result_) result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    return result_;
  }

  /* ********************************************************** */
  // FUN interpolated_name [AT INTEGER_LITERAL] [LPAREN NLS parameter_list NLS RPAREN] [COLON type_reference] method_body END
  public static boolean top_level_fun(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "top_level_fun")) return false;
    if (!nextTokenIs(builder_, FUN)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, TOP_LEVEL_FUN, null);
    result_ = consumeToken(builder_, FUN);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, interpolated_name(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, top_level_fun_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, top_level_fun_3(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, top_level_fun_4(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, method_body(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, END) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [AT INTEGER_LITERAL]
  private static boolean top_level_fun_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "top_level_fun_2")) return false;
    parseTokens(builder_, 0, AT, INTEGER_LITERAL);
    return true;
  }

  // [LPAREN NLS parameter_list NLS RPAREN]
  private static boolean top_level_fun_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "top_level_fun_3")) return false;
    top_level_fun_3_0(builder_, level_ + 1);
    return true;
  }

  // LPAREN NLS parameter_list NLS RPAREN
  private static boolean top_level_fun_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "top_level_fun_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && parameter_list(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [COLON type_reference]
  private static boolean top_level_fun_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "top_level_fun_4")) return false;
    top_level_fun_4_0(builder_, level_ + 1);
    return true;
  }

  // COLON type_reference
  private static boolean top_level_fun_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "top_level_fun_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // NEWLINE
  //                               | SEMICOLON
  //                               | require_statement
  //                               | include_statement
  //                               | extend_statement
  //                               | annotation_usage
  //                               | class_definition
  //                               | module_definition
  //                               | struct_definition
  //                               | enum_definition
  //                               | record_definition
  //                               | lib_definition
  //                               | top_level_fun
  //                               | annotation_definition
  //                               | method_definition
  //                               | macro_definition
  //                               | macro_definition_open
  //                               | alias_definition
  //                               | visibility_modifier
  //                               | macro_control
  //                               | property_macro
  //                               | statement
  static boolean top_level_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "top_level_statement")) return false;
    boolean result_;
    result_ = consumeToken(builder_, NEWLINE);
    if (!result_) result_ = consumeToken(builder_, SEMICOLON);
    if (!result_) result_ = require_statement(builder_, level_ + 1);
    if (!result_) result_ = include_statement(builder_, level_ + 1);
    if (!result_) result_ = extend_statement(builder_, level_ + 1);
    if (!result_) result_ = annotation_usage(builder_, level_ + 1);
    if (!result_) result_ = class_definition(builder_, level_ + 1);
    if (!result_) result_ = module_definition(builder_, level_ + 1);
    if (!result_) result_ = struct_definition(builder_, level_ + 1);
    if (!result_) result_ = enum_definition(builder_, level_ + 1);
    if (!result_) result_ = record_definition(builder_, level_ + 1);
    if (!result_) result_ = lib_definition(builder_, level_ + 1);
    if (!result_) result_ = top_level_fun(builder_, level_ + 1);
    if (!result_) result_ = annotation_definition(builder_, level_ + 1);
    if (!result_) result_ = method_definition(builder_, level_ + 1);
    if (!result_) result_ = macro_definition(builder_, level_ + 1);
    if (!result_) result_ = macro_definition_open(builder_, level_ + 1);
    if (!result_) result_ = alias_definition(builder_, level_ + 1);
    if (!result_) result_ = visibility_modifier(builder_, level_ + 1);
    if (!result_) result_ = macro_control(builder_, level_ + 1);
    if (!result_) result_ = property_macro(builder_, level_ + 1);
    if (!result_) result_ = statement(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // LBRACE NLS expression_list NLS heredoc_deferred_body* NLS RBRACE heredoc_deferred_body*
  public static boolean tuple_literal(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "tuple_literal")) return false;
    if (!nextTokenIs(builder_, LBRACE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACE);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression_list(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && tuple_literal_4(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACE);
    result_ = result_ && tuple_literal_7(builder_, level_ + 1);
    exit_section_(builder_, marker_, TUPLE_LITERAL, result_);
    return result_;
  }

  // heredoc_deferred_body*
  private static boolean tuple_literal_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "tuple_literal_4")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!heredoc_deferred_body(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "tuple_literal_4", pos_)) break;
    }
    return true;
  }

  // heredoc_deferred_body*
  private static boolean tuple_literal_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "tuple_literal_7")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!heredoc_deferred_body(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "tuple_literal_7", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // ALIAS CONSTANT ASSIGN type_reference (COMMA NLS type_reference)* [ARROW NLS type_reference]
  public static boolean type_alias_lib(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_alias_lib")) return false;
    if (!nextTokenIs(builder_, ALIAS)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, ALIAS, CONSTANT, ASSIGN);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && type_alias_lib_4(builder_, level_ + 1);
    result_ = result_ && type_alias_lib_5(builder_, level_ + 1);
    exit_section_(builder_, marker_, TYPE_ALIAS_LIB, result_);
    return result_;
  }

  // (COMMA NLS type_reference)*
  private static boolean type_alias_lib_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_alias_lib_4")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_alias_lib_4_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_alias_lib_4", pos_)) break;
    }
    return true;
  }

  // COMMA NLS type_reference
  private static boolean type_alias_lib_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_alias_lib_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [ARROW NLS type_reference]
  private static boolean type_alias_lib_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_alias_lib_5")) return false;
    type_alias_lib_5_0(builder_, level_ + 1);
    return true;
  }

  // ARROW NLS type_reference
  private static boolean type_alias_lib_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_alias_lib_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ARROW);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // type_reference | INTEGER_LITERAL
  static boolean type_argument(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_argument")) return false;
    boolean result_;
    result_ = type_reference(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, INTEGER_LITERAL);
    return result_;
  }

  /* ********************************************************** */
  // LPAREN NLS type_argument (NLS COMMA NLS type_argument)* [NLS COMMA] NLS RPAREN
  public static boolean type_arguments(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_arguments")) return false;
    if (!nextTokenIs(builder_, LPAREN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_argument(builder_, level_ + 1);
    result_ = result_ && type_arguments_3(builder_, level_ + 1);
    result_ = result_ && type_arguments_4(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, TYPE_ARGUMENTS, result_);
    return result_;
  }

  // (NLS COMMA NLS type_argument)*
  private static boolean type_arguments_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_arguments_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_arguments_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_arguments_3", pos_)) break;
    }
    return true;
  }

  // NLS COMMA NLS type_argument
  private static boolean type_arguments_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_arguments_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_argument(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [NLS COMMA]
  private static boolean type_arguments_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_arguments_4")) return false;
    type_arguments_4_0(builder_, level_ + 1);
    return true;
  }

  // NLS COMMA
  private static boolean type_arguments_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_arguments_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // INTEGER_LITERAL | CONSTANT !DOUBLE_COLON | type_reference
  static boolean type_index_arg(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_index_arg")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, INTEGER_LITERAL);
    if (!result_) result_ = type_index_arg_1(builder_, level_ + 1);
    if (!result_) result_ = type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // CONSTANT !DOUBLE_COLON
  private static boolean type_index_arg_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_index_arg_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, CONSTANT);
    result_ = result_ && type_index_arg_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !DOUBLE_COLON
  private static boolean type_index_arg_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_index_arg_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !consumeToken(builder_, DOUBLE_COLON);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // LBRACKET NLS type_index_arg (NLS COMMA NLS type_index_arg)* NLS RBRACKET
  static boolean type_index_args(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_index_args")) return false;
    if (!nextTokenIs(builder_, LBRACKET)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACKET);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_index_arg(builder_, level_ + 1);
    result_ = result_ && type_index_args_3(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACKET);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS COMMA NLS type_index_arg)*
  private static boolean type_index_args_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_index_args_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_index_args_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_index_args_3", pos_)) break;
    }
    return true;
  }

  // NLS COMMA NLS type_index_arg
  private static boolean type_index_args_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_index_args_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_index_arg(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // [DOUBLE_COLON] (CONSTANT | macro_interpolation (IDENTIFIER | CONSTANT)?) (DOUBLE_COLON (CONSTANT | macro_interpolation (IDENTIFIER | CONSTANT)?))*
  static boolean type_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_name")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_name_0(builder_, level_ + 1);
    result_ = result_ && type_name_1(builder_, level_ + 1);
    result_ = result_ && type_name_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [DOUBLE_COLON]
  private static boolean type_name_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_name_0")) return false;
    consumeToken(builder_, DOUBLE_COLON);
    return true;
  }

  // CONSTANT | macro_interpolation (IDENTIFIER | CONSTANT)?
  private static boolean type_name_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_name_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = type_name_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // macro_interpolation (IDENTIFIER | CONSTANT)?
  private static boolean type_name_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_name_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_interpolation(builder_, level_ + 1);
    result_ = result_ && type_name_1_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (IDENTIFIER | CONSTANT)?
  private static boolean type_name_1_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_name_1_1_1")) return false;
    type_name_1_1_1_0(builder_, level_ + 1);
    return true;
  }

  // IDENTIFIER | CONSTANT
  private static boolean type_name_1_1_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_name_1_1_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    return result_;
  }

  // (DOUBLE_COLON (CONSTANT | macro_interpolation (IDENTIFIER | CONSTANT)?))*
  private static boolean type_name_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_name_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_name_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_name_2", pos_)) break;
    }
    return true;
  }

  // DOUBLE_COLON (CONSTANT | macro_interpolation (IDENTIFIER | CONSTANT)?)
  private static boolean type_name_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_name_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOUBLE_COLON);
    result_ = result_ && type_name_2_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // CONSTANT | macro_interpolation (IDENTIFIER | CONSTANT)?
  private static boolean type_name_2_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_name_2_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = type_name_2_0_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // macro_interpolation (IDENTIFIER | CONSTANT)?
  private static boolean type_name_2_0_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_name_2_0_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_interpolation(builder_, level_ + 1);
    result_ = result_ && type_name_2_0_1_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (IDENTIFIER | CONSTANT)?
  private static boolean type_name_2_0_1_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_name_2_0_1_1_1")) return false;
    type_name_2_0_1_1_1_0(builder_, level_ + 1);
    return true;
  }

  // IDENTIFIER | CONSTANT
  private static boolean type_name_2_0_1_1_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_name_2_0_1_1_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    return result_;
  }

  /* ********************************************************** */
  // [STAR] CONSTANT [ASSIGN type_reference]
  static boolean type_parameter_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_parameter_item")) return false;
    if (!nextTokenIs(builder_, "", CONSTANT, STAR)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_parameter_item_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, CONSTANT);
    result_ = result_ && type_parameter_item_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [STAR]
  private static boolean type_parameter_item_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_parameter_item_0")) return false;
    consumeToken(builder_, STAR);
    return true;
  }

  // [ASSIGN type_reference]
  private static boolean type_parameter_item_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_parameter_item_2")) return false;
    type_parameter_item_2_0(builder_, level_ + 1);
    return true;
  }

  // ASSIGN type_reference
  private static boolean type_parameter_item_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_parameter_item_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ASSIGN);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // LPAREN NLS type_parameter_item (COMMA NLS type_parameter_item)* [COMMA] NLS RPAREN
  public static boolean type_parameters(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_parameters")) return false;
    if (!nextTokenIs(builder_, LPAREN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_parameter_item(builder_, level_ + 1);
    result_ = result_ && type_parameters_3(builder_, level_ + 1);
    result_ = result_ && type_parameters_4(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, TYPE_PARAMETERS, result_);
    return result_;
  }

  // (COMMA NLS type_parameter_item)*
  private static boolean type_parameters_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_parameters_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_parameters_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_parameters_3", pos_)) break;
    }
    return true;
  }

  // COMMA NLS type_parameter_item
  private static boolean type_parameters_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_parameters_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_parameter_item(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [COMMA]
  private static boolean type_parameters_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_parameters_4")) return false;
    consumeToken(builder_, COMMA);
    return true;
  }

  /* ********************************************************** */
  // [DOUBLE_COLON] (CONSTANT | macro_interpolation (IDENTIFIER | CONSTANT)?) (DOUBLE_COLON (CONSTANT | macro_interpolation (IDENTIFIER | CONSTANT)?))*
  public static boolean type_path(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_path")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, TYPE_PATH, "<type path>");
    result_ = type_path_0(builder_, level_ + 1);
    result_ = result_ && type_path_1(builder_, level_ + 1);
    result_ = result_ && type_path_2(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // [DOUBLE_COLON]
  private static boolean type_path_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_path_0")) return false;
    consumeToken(builder_, DOUBLE_COLON);
    return true;
  }

  // CONSTANT | macro_interpolation (IDENTIFIER | CONSTANT)?
  private static boolean type_path_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_path_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = type_path_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // macro_interpolation (IDENTIFIER | CONSTANT)?
  private static boolean type_path_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_path_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_interpolation(builder_, level_ + 1);
    result_ = result_ && type_path_1_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (IDENTIFIER | CONSTANT)?
  private static boolean type_path_1_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_path_1_1_1")) return false;
    type_path_1_1_1_0(builder_, level_ + 1);
    return true;
  }

  // IDENTIFIER | CONSTANT
  private static boolean type_path_1_1_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_path_1_1_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    return result_;
  }

  // (DOUBLE_COLON (CONSTANT | macro_interpolation (IDENTIFIER | CONSTANT)?))*
  private static boolean type_path_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_path_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_path_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_path_2", pos_)) break;
    }
    return true;
  }

  // DOUBLE_COLON (CONSTANT | macro_interpolation (IDENTIFIER | CONSTANT)?)
  private static boolean type_path_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_path_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOUBLE_COLON);
    result_ = result_ && type_path_2_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // CONSTANT | macro_interpolation (IDENTIFIER | CONSTANT)?
  private static boolean type_path_2_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_path_2_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = type_path_2_0_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // macro_interpolation (IDENTIFIER | CONSTANT)?
  private static boolean type_path_2_0_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_path_2_0_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_interpolation(builder_, level_ + 1);
    result_ = result_ && type_path_2_0_1_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (IDENTIFIER | CONSTANT)?
  private static boolean type_path_2_0_1_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_path_2_0_1_1_1")) return false;
    type_path_2_0_1_1_1_0(builder_, level_ + 1);
    return true;
  }

  // IDENTIFIER | CONSTANT
  private static boolean type_path_2_0_1_1_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_path_2_0_1_1_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    return result_;
  }

  /* ********************************************************** */
  // type_path type_arguments &DOT
  public static boolean type_receiver_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_receiver_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, TYPE_RECEIVER_EXPRESSION, "<type receiver expression>");
    result_ = type_path(builder_, level_ + 1);
    result_ = result_ && type_arguments(builder_, level_ + 1);
    result_ = result_ && type_receiver_expression_2(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // &DOT
  private static boolean type_receiver_expression_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_receiver_expression_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = consumeToken(builder_, DOT);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // type_union (COMMA NLS type_union)+ ARROW [type_union]
  //                  | type_union [ARROW [type_union]]
  //                  | ARROW [type_union]
  public static boolean type_reference(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_reference")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _COLLAPSE_, TYPE_REFERENCE, "<type reference>");
    result_ = type_reference_0(builder_, level_ + 1);
    if (!result_) result_ = type_reference_1(builder_, level_ + 1);
    if (!result_) result_ = type_reference_2(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // type_union (COMMA NLS type_union)+ ARROW [type_union]
  private static boolean type_reference_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_reference_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_union(builder_, level_ + 1);
    result_ = result_ && type_reference_0_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, ARROW);
    result_ = result_ && type_reference_0_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA NLS type_union)+
  private static boolean type_reference_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_reference_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_reference_0_1_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!type_reference_0_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_reference_0_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // COMMA NLS type_union
  private static boolean type_reference_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_reference_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_union(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [type_union]
  private static boolean type_reference_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_reference_0_3")) return false;
    type_union(builder_, level_ + 1);
    return true;
  }

  // type_union [ARROW [type_union]]
  private static boolean type_reference_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_reference_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_union(builder_, level_ + 1);
    result_ = result_ && type_reference_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [ARROW [type_union]]
  private static boolean type_reference_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_reference_1_1")) return false;
    type_reference_1_1_0(builder_, level_ + 1);
    return true;
  }

  // ARROW [type_union]
  private static boolean type_reference_1_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_reference_1_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ARROW);
    result_ = result_ && type_reference_1_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [type_union]
  private static boolean type_reference_1_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_reference_1_1_0_1")) return false;
    type_union(builder_, level_ + 1);
    return true;
  }

  // ARROW [type_union]
  private static boolean type_reference_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_reference_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ARROW);
    result_ = result_ && type_reference_2_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [type_union]
  private static boolean type_reference_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_reference_2_1")) return false;
    type_union(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // STAR type_path [type_arguments] [QUESTION]
  //                       | type_path macro_interpolation [QUESTION]
  //                       | type_path LPAREN NLS IDENTIFIER COLON type_reference (NLS COMMA NLS IDENTIFIER COLON type_reference)* [NLS COMMA] NLS RPAREN [QUESTION]
  //                       | type_path [type_arguments] [QUESTION] [DOT CLASS] [QUESTION] (STAR | DOUBLE_STAR)* type_index_args* [QUESTION]
  //                       | SELF STAR [QUESTION]
  //                       | SELF STAR [QUESTION]
  //                       | SELF [QUESTION]
  //                       | TYPEOF LPAREN NLS expression (COMMA NLS expression)* NLS RPAREN [QUESTION]
  //                       | LPAREN type_reference (COMMA type_reference)* RPAREN [QUESTION]
  //                       | LBRACE NLS IDENTIFIER COLON type_reference (NLS COMMA NLS IDENTIFIER COLON type_reference)* NLS RBRACE [QUESTION] (STAR | DOUBLE_STAR)*
  //                       | LBRACE NLS type_reference (NLS COMMA NLS type_reference)* NLS RBRACE [QUESTION] (STAR | DOUBLE_STAR)*
  //                       | macro_interpolation (DOT (CLASS | IDENTIFIER | CONSTANT))* [QUESTION]
  //                       | macro_interpolation [QUESTION]
  //                       | IDENTIFIER
  static boolean type_single(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_single_0(builder_, level_ + 1);
    if (!result_) result_ = type_single_1(builder_, level_ + 1);
    if (!result_) result_ = type_single_2(builder_, level_ + 1);
    if (!result_) result_ = type_single_3(builder_, level_ + 1);
    if (!result_) result_ = type_single_4(builder_, level_ + 1);
    if (!result_) result_ = type_single_5(builder_, level_ + 1);
    if (!result_) result_ = type_single_6(builder_, level_ + 1);
    if (!result_) result_ = type_single_7(builder_, level_ + 1);
    if (!result_) result_ = type_single_8(builder_, level_ + 1);
    if (!result_) result_ = type_single_9(builder_, level_ + 1);
    if (!result_) result_ = type_single_10(builder_, level_ + 1);
    if (!result_) result_ = type_single_11(builder_, level_ + 1);
    if (!result_) result_ = type_single_12(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, IDENTIFIER);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // STAR type_path [type_arguments] [QUESTION]
  private static boolean type_single_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, STAR);
    result_ = result_ && type_path(builder_, level_ + 1);
    result_ = result_ && type_single_0_2(builder_, level_ + 1);
    result_ = result_ && type_single_0_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [type_arguments]
  private static boolean type_single_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_0_2")) return false;
    type_arguments(builder_, level_ + 1);
    return true;
  }

  // [QUESTION]
  private static boolean type_single_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_0_3")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // type_path macro_interpolation [QUESTION]
  private static boolean type_single_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_path(builder_, level_ + 1);
    result_ = result_ && macro_interpolation(builder_, level_ + 1);
    result_ = result_ && type_single_1_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [QUESTION]
  private static boolean type_single_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_1_2")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // type_path LPAREN NLS IDENTIFIER COLON type_reference (NLS COMMA NLS IDENTIFIER COLON type_reference)* [NLS COMMA] NLS RPAREN [QUESTION]
  private static boolean type_single_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_path(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeTokens(builder_, 0, IDENTIFIER, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && type_single_2_6(builder_, level_ + 1);
    result_ = result_ && type_single_2_7(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    result_ = result_ && type_single_2_10(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS COMMA NLS IDENTIFIER COLON type_reference)*
  private static boolean type_single_2_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_2_6")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_single_2_6_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_single_2_6", pos_)) break;
    }
    return true;
  }

  // NLS COMMA NLS IDENTIFIER COLON type_reference
  private static boolean type_single_2_6_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_2_6_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeTokens(builder_, 0, IDENTIFIER, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [NLS COMMA]
  private static boolean type_single_2_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_2_7")) return false;
    type_single_2_7_0(builder_, level_ + 1);
    return true;
  }

  // NLS COMMA
  private static boolean type_single_2_7_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_2_7_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [QUESTION]
  private static boolean type_single_2_10(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_2_10")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // type_path [type_arguments] [QUESTION] [DOT CLASS] [QUESTION] (STAR | DOUBLE_STAR)* type_index_args* [QUESTION]
  private static boolean type_single_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_path(builder_, level_ + 1);
    result_ = result_ && type_single_3_1(builder_, level_ + 1);
    result_ = result_ && type_single_3_2(builder_, level_ + 1);
    result_ = result_ && type_single_3_3(builder_, level_ + 1);
    result_ = result_ && type_single_3_4(builder_, level_ + 1);
    result_ = result_ && type_single_3_5(builder_, level_ + 1);
    result_ = result_ && type_single_3_6(builder_, level_ + 1);
    result_ = result_ && type_single_3_7(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [type_arguments]
  private static boolean type_single_3_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_3_1")) return false;
    type_arguments(builder_, level_ + 1);
    return true;
  }

  // [QUESTION]
  private static boolean type_single_3_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_3_2")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // [DOT CLASS]
  private static boolean type_single_3_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_3_3")) return false;
    parseTokens(builder_, 0, DOT, CLASS);
    return true;
  }

  // [QUESTION]
  private static boolean type_single_3_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_3_4")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // (STAR | DOUBLE_STAR)*
  private static boolean type_single_3_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_3_5")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_single_3_5_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_single_3_5", pos_)) break;
    }
    return true;
  }

  // STAR | DOUBLE_STAR
  private static boolean type_single_3_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_3_5_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR);
    return result_;
  }

  // type_index_args*
  private static boolean type_single_3_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_3_6")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_index_args(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_single_3_6", pos_)) break;
    }
    return true;
  }

  // [QUESTION]
  private static boolean type_single_3_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_3_7")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // SELF STAR [QUESTION]
  private static boolean type_single_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, SELF, STAR);
    result_ = result_ && type_single_4_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [QUESTION]
  private static boolean type_single_4_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_4_2")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // SELF STAR [QUESTION]
  private static boolean type_single_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_5")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, SELF, STAR);
    result_ = result_ && type_single_5_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [QUESTION]
  private static boolean type_single_5_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_5_2")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // SELF [QUESTION]
  private static boolean type_single_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_6")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, SELF);
    result_ = result_ && type_single_6_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [QUESTION]
  private static boolean type_single_6_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_6_1")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // TYPEOF LPAREN NLS expression (COMMA NLS expression)* NLS RPAREN [QUESTION]
  private static boolean type_single_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_7")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, TYPEOF, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    result_ = result_ && type_single_7_4(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    result_ = result_ && type_single_7_7(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA NLS expression)*
  private static boolean type_single_7_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_7_4")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_single_7_4_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_single_7_4", pos_)) break;
    }
    return true;
  }

  // COMMA NLS expression
  private static boolean type_single_7_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_7_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [QUESTION]
  private static boolean type_single_7_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_7_7")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // LPAREN type_reference (COMMA type_reference)* RPAREN [QUESTION]
  private static boolean type_single_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_8")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && type_single_8_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    result_ = result_ && type_single_8_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA type_reference)*
  private static boolean type_single_8_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_8_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_single_8_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_single_8_2", pos_)) break;
    }
    return true;
  }

  // COMMA type_reference
  private static boolean type_single_8_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_8_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [QUESTION]
  private static boolean type_single_8_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_8_4")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // LBRACE NLS IDENTIFIER COLON type_reference (NLS COMMA NLS IDENTIFIER COLON type_reference)* NLS RBRACE [QUESTION] (STAR | DOUBLE_STAR)*
  private static boolean type_single_9(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_9")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACE);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeTokens(builder_, 0, IDENTIFIER, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && type_single_9_5(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACE);
    result_ = result_ && type_single_9_8(builder_, level_ + 1);
    result_ = result_ && type_single_9_9(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS COMMA NLS IDENTIFIER COLON type_reference)*
  private static boolean type_single_9_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_9_5")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_single_9_5_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_single_9_5", pos_)) break;
    }
    return true;
  }

  // NLS COMMA NLS IDENTIFIER COLON type_reference
  private static boolean type_single_9_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_9_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeTokens(builder_, 0, IDENTIFIER, COLON);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [QUESTION]
  private static boolean type_single_9_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_9_8")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // (STAR | DOUBLE_STAR)*
  private static boolean type_single_9_9(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_9_9")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_single_9_9_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_single_9_9", pos_)) break;
    }
    return true;
  }

  // STAR | DOUBLE_STAR
  private static boolean type_single_9_9_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_9_9_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR);
    return result_;
  }

  // LBRACE NLS type_reference (NLS COMMA NLS type_reference)* NLS RBRACE [QUESTION] (STAR | DOUBLE_STAR)*
  private static boolean type_single_10(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_10")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LBRACE);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    result_ = result_ && type_single_10_3(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RBRACE);
    result_ = result_ && type_single_10_6(builder_, level_ + 1);
    result_ = result_ && type_single_10_7(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (NLS COMMA NLS type_reference)*
  private static boolean type_single_10_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_10_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_single_10_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_single_10_3", pos_)) break;
    }
    return true;
  }

  // NLS COMMA NLS type_reference
  private static boolean type_single_10_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_10_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [QUESTION]
  private static boolean type_single_10_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_10_6")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // (STAR | DOUBLE_STAR)*
  private static boolean type_single_10_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_10_7")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_single_10_7_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_single_10_7", pos_)) break;
    }
    return true;
  }

  // STAR | DOUBLE_STAR
  private static boolean type_single_10_7_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_10_7_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, DOUBLE_STAR);
    return result_;
  }

  // macro_interpolation (DOT (CLASS | IDENTIFIER | CONSTANT))* [QUESTION]
  private static boolean type_single_11(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_11")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_interpolation(builder_, level_ + 1);
    result_ = result_ && type_single_11_1(builder_, level_ + 1);
    result_ = result_ && type_single_11_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (DOT (CLASS | IDENTIFIER | CONSTANT))*
  private static boolean type_single_11_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_11_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_single_11_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_single_11_1", pos_)) break;
    }
    return true;
  }

  // DOT (CLASS | IDENTIFIER | CONSTANT)
  private static boolean type_single_11_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_11_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DOT);
    result_ = result_ && type_single_11_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // CLASS | IDENTIFIER | CONSTANT
  private static boolean type_single_11_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_11_1_0_1")) return false;
    boolean result_;
    result_ = consumeToken(builder_, CLASS);
    if (!result_) result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    return result_;
  }

  // [QUESTION]
  private static boolean type_single_11_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_11_2")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  // macro_interpolation [QUESTION]
  private static boolean type_single_12(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_12")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = macro_interpolation(builder_, level_ + 1);
    result_ = result_ && type_single_12_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [QUESTION]
  private static boolean type_single_12_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_single_12_1")) return false;
    consumeToken(builder_, QUESTION);
    return true;
  }

  /* ********************************************************** */
  // type_single (PIPE NLS type_single)*
  static boolean type_union(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_union")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_single(builder_, level_ + 1);
    result_ = result_ && type_union_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (PIPE NLS type_single)*
  private static boolean type_union_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_union_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_union_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_union_1", pos_)) break;
    }
    return true;
  }

  // PIPE NLS type_single
  private static boolean type_union_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_union_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, PIPE);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && type_single(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // TYPEOF LPAREN NLS expression (COMMA NLS expression)* NLS RPAREN
  public static boolean typeof_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "typeof_expression")) return false;
    if (!nextTokenIs(builder_, TYPEOF)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, TYPEOF_EXPRESSION, null);
    result_ = consumeTokens(builder_, 1, TYPEOF, LPAREN);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, NLS(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, expression(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, typeof_expression_4(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, NLS(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, RPAREN) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // (COMMA NLS expression)*
  private static boolean typeof_expression_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "typeof_expression_4")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!typeof_expression_4_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "typeof_expression_4", pos_)) break;
    }
    return true;
  }

  // COMMA NLS expression
  private static boolean typeof_expression_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "typeof_expression_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (PLUS | MINUS | UNARY_PLUS | UNARY_MINUS | TILDE | AMPERSAND | STAR | CARET | WRAP_NEG) unary_expression
  //                            | postfix_expression
  static boolean unary_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "unary_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = unary_expression_0(builder_, level_ + 1);
    if (!result_) result_ = postfix_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (PLUS | MINUS | UNARY_PLUS | UNARY_MINUS | TILDE | AMPERSAND | STAR | CARET | WRAP_NEG) unary_expression
  private static boolean unary_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "unary_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = unary_expression_0_0(builder_, level_ + 1);
    result_ = result_ && unary_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // PLUS | MINUS | UNARY_PLUS | UNARY_MINUS | TILDE | AMPERSAND | STAR | CARET | WRAP_NEG
  private static boolean unary_expression_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "unary_expression_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, PLUS);
    if (!result_) result_ = consumeToken(builder_, MINUS);
    if (!result_) result_ = consumeToken(builder_, UNARY_PLUS);
    if (!result_) result_ = consumeToken(builder_, UNARY_MINUS);
    if (!result_) result_ = consumeToken(builder_, TILDE);
    if (!result_) result_ = consumeToken(builder_, AMPERSAND);
    if (!result_) result_ = consumeToken(builder_, STAR);
    if (!result_) result_ = consumeToken(builder_, CARET);
    if (!result_) result_ = consumeToken(builder_, WRAP_NEG);
    return result_;
  }

  /* ********************************************************** */
  // UNINITIALIZED [type_reference]
  public static boolean uninitialized_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "uninitialized_expression")) return false;
    if (!nextTokenIs(builder_, UNINITIALIZED)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, UNINITIALIZED_EXPRESSION, null);
    result_ = consumeToken(builder_, UNINITIALIZED);
    pinned_ = result_; // pin = 1
    result_ = result_ && uninitialized_expression_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [type_reference]
  private static boolean uninitialized_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "uninitialized_expression_1")) return false;
    type_reference(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // UNLESS condition then_clause statement_list [else_clause] END
  public static boolean unless_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "unless_statement")) return false;
    if (!nextTokenIs(builder_, UNLESS)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, UNLESS_STATEMENT, null);
    result_ = consumeToken(builder_, UNLESS);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, condition(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, then_clause(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, statement_list(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, unless_statement_4(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, END) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [else_clause]
  private static boolean unless_statement_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "unless_statement_4")) return false;
    else_clause(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // UNTIL condition then_clause statement_list END
  public static boolean until_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "until_statement")) return false;
    if (!nextTokenIs(builder_, UNTIL)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, UNTIL_STATEMENT, null);
    result_ = consumeToken(builder_, UNTIL);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, condition(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, then_clause(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, statement_list(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, END) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // instance_var_access | class_var_access | GLOBAL_VAR | IDENTIFIER macro_interpolation | IDENTIFIER | OF | UNION | TYPE | OUT | fresh_var
  static boolean variable(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "variable")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = instance_var_access(builder_, level_ + 1);
    if (!result_) result_ = class_var_access(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, GLOBAL_VAR);
    if (!result_) result_ = variable_3(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, OF);
    if (!result_) result_ = consumeToken(builder_, UNION);
    if (!result_) result_ = consumeToken(builder_, TYPE);
    if (!result_) result_ = consumeToken(builder_, OUT);
    if (!result_) result_ = fresh_var(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // IDENTIFIER macro_interpolation
  private static boolean variable_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "variable_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, IDENTIFIER);
    result_ = result_ && macro_interpolation(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // GLOBAL_VAR | CONSTANT | IDENTIFIER macro_interpolation | IDENTIFIER | OF | WHEN | UNION | TYPE | RECORD | OUT | SELF | IS_A | NIL_QUESTION | RESPONDS_TO | VERBATIM | fresh_var
  public static boolean variable_reference(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "variable_reference")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, VARIABLE_REFERENCE, "<variable reference>");
    result_ = consumeToken(builder_, GLOBAL_VAR);
    if (!result_) result_ = consumeToken(builder_, CONSTANT);
    if (!result_) result_ = variable_reference_2(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, OF);
    if (!result_) result_ = consumeToken(builder_, WHEN);
    if (!result_) result_ = consumeToken(builder_, UNION);
    if (!result_) result_ = consumeToken(builder_, TYPE);
    if (!result_) result_ = consumeToken(builder_, RECORD);
    if (!result_) result_ = consumeToken(builder_, OUT);
    if (!result_) result_ = consumeToken(builder_, SELF);
    if (!result_) result_ = consumeToken(builder_, IS_A);
    if (!result_) result_ = consumeToken(builder_, NIL_QUESTION);
    if (!result_) result_ = consumeToken(builder_, RESPONDS_TO);
    if (!result_) result_ = consumeToken(builder_, VERBATIM);
    if (!result_) result_ = fresh_var(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // IDENTIFIER macro_interpolation
  private static boolean variable_reference_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "variable_reference_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, IDENTIFIER);
    result_ = result_ && macro_interpolation(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (PRIVATE | PROTECTED) (method_definition | macro_definition | class_definition | module_definition | struct_definition | enum_definition | record_definition | alias_definition | constant_assignment | property_macro | abstract_method_definition | statement)
  //                       | (PRIVATE | PROTECTED) SELF DOT IDENTIFIER [call_args | bare_argument_list] [block]
  //                       | (PRIVATE | PROTECTED) &NEWLINE
  public static boolean visibility_modifier(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "visibility_modifier")) return false;
    if (!nextTokenIs(builder_, "<visibility modifier>", PRIVATE, PROTECTED)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, VISIBILITY_MODIFIER, "<visibility modifier>");
    result_ = visibility_modifier_0(builder_, level_ + 1);
    if (!result_) result_ = visibility_modifier_1(builder_, level_ + 1);
    if (!result_) result_ = visibility_modifier_2(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (PRIVATE | PROTECTED) (method_definition | macro_definition | class_definition | module_definition | struct_definition | enum_definition | record_definition | alias_definition | constant_assignment | property_macro | abstract_method_definition | statement)
  private static boolean visibility_modifier_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "visibility_modifier_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = visibility_modifier_0_0(builder_, level_ + 1);
    result_ = result_ && visibility_modifier_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // PRIVATE | PROTECTED
  private static boolean visibility_modifier_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "visibility_modifier_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, PRIVATE);
    if (!result_) result_ = consumeToken(builder_, PROTECTED);
    return result_;
  }

  // method_definition | macro_definition | class_definition | module_definition | struct_definition | enum_definition | record_definition | alias_definition | constant_assignment | property_macro | abstract_method_definition | statement
  private static boolean visibility_modifier_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "visibility_modifier_0_1")) return false;
    boolean result_;
    result_ = method_definition(builder_, level_ + 1);
    if (!result_) result_ = macro_definition(builder_, level_ + 1);
    if (!result_) result_ = class_definition(builder_, level_ + 1);
    if (!result_) result_ = module_definition(builder_, level_ + 1);
    if (!result_) result_ = struct_definition(builder_, level_ + 1);
    if (!result_) result_ = enum_definition(builder_, level_ + 1);
    if (!result_) result_ = record_definition(builder_, level_ + 1);
    if (!result_) result_ = alias_definition(builder_, level_ + 1);
    if (!result_) result_ = constant_assignment(builder_, level_ + 1);
    if (!result_) result_ = property_macro(builder_, level_ + 1);
    if (!result_) result_ = abstract_method_definition(builder_, level_ + 1);
    if (!result_) result_ = statement(builder_, level_ + 1);
    return result_;
  }

  // (PRIVATE | PROTECTED) SELF DOT IDENTIFIER [call_args | bare_argument_list] [block]
  private static boolean visibility_modifier_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "visibility_modifier_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = visibility_modifier_1_0(builder_, level_ + 1);
    result_ = result_ && consumeTokens(builder_, 0, SELF, DOT, IDENTIFIER);
    result_ = result_ && visibility_modifier_1_4(builder_, level_ + 1);
    result_ = result_ && visibility_modifier_1_5(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // PRIVATE | PROTECTED
  private static boolean visibility_modifier_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "visibility_modifier_1_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, PRIVATE);
    if (!result_) result_ = consumeToken(builder_, PROTECTED);
    return result_;
  }

  // [call_args | bare_argument_list]
  private static boolean visibility_modifier_1_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "visibility_modifier_1_4")) return false;
    visibility_modifier_1_4_0(builder_, level_ + 1);
    return true;
  }

  // call_args | bare_argument_list
  private static boolean visibility_modifier_1_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "visibility_modifier_1_4_0")) return false;
    boolean result_;
    result_ = call_args(builder_, level_ + 1);
    if (!result_) result_ = bare_argument_list(builder_, level_ + 1);
    return result_;
  }

  // [block]
  private static boolean visibility_modifier_1_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "visibility_modifier_1_5")) return false;
    block(builder_, level_ + 1);
    return true;
  }

  // (PRIVATE | PROTECTED) &NEWLINE
  private static boolean visibility_modifier_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "visibility_modifier_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = visibility_modifier_2_0(builder_, level_ + 1);
    result_ = result_ && visibility_modifier_2_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // PRIVATE | PROTECTED
  private static boolean visibility_modifier_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "visibility_modifier_2_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, PRIVATE);
    if (!result_) result_ = consumeToken(builder_, PROTECTED);
    return result_;
  }

  // &NEWLINE
  private static boolean visibility_modifier_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "visibility_modifier_2_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = consumeToken(builder_, NEWLINE);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // WHEN case_pattern_list then_clause statement_list
  public static boolean when_clause(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "when_clause")) return false;
    if (!nextTokenIs(builder_, WHEN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, WHEN);
    result_ = result_ && case_pattern_list(builder_, level_ + 1);
    result_ = result_ && then_clause(builder_, level_ + 1);
    result_ = result_ && statement_list(builder_, level_ + 1);
    exit_section_(builder_, marker_, WHEN_CLAUSE, result_);
    return result_;
  }

  /* ********************************************************** */
  // WHILE condition then_clause statement_list END
  public static boolean while_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "while_statement")) return false;
    if (!nextTokenIs(builder_, WHILE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, WHILE_STATEMENT, null);
    result_ = consumeToken(builder_, WHILE);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, condition(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, then_clause(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, statement_list(builder_, level_ + 1)) && result_;
    result_ = pinned_ && consumeToken(builder_, END) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // WITH expression YIELD
  public static boolean with_yield_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "with_yield_statement")) return false;
    if (!nextTokenIs(builder_, WITH)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, WITH_YIELD_STATEMENT, null);
    result_ = consumeToken(builder_, WITH);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, expression(builder_, level_ + 1));
    result_ = pinned_ && consumeToken(builder_, YIELD) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // and_bitwise_expression (CARET NLS and_bitwise_expression)*
  static boolean xor_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "xor_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = and_bitwise_expression(builder_, level_ + 1);
    result_ = result_ && xor_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (CARET NLS and_bitwise_expression)*
  private static boolean xor_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "xor_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!xor_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "xor_expression_1", pos_)) break;
    }
    return true;
  }

  // CARET NLS and_bitwise_expression
  private static boolean xor_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "xor_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, CARET);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && and_bitwise_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // YIELD &(bare_expression COMMA) bare_expression (COMMA NLS bare_expression)+
  //                                   | yield_expression
  static boolean yield_bare_multiarg(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_bare_multiarg")) return false;
    if (!nextTokenIs(builder_, YIELD)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = yield_bare_multiarg_0(builder_, level_ + 1);
    if (!result_) result_ = yield_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // YIELD &(bare_expression COMMA) bare_expression (COMMA NLS bare_expression)+
  private static boolean yield_bare_multiarg_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_bare_multiarg_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, YIELD);
    result_ = result_ && yield_bare_multiarg_0_1(builder_, level_ + 1);
    result_ = result_ && bare_expression(builder_, level_ + 1);
    result_ = result_ && yield_bare_multiarg_0_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &(bare_expression COMMA)
  private static boolean yield_bare_multiarg_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_bare_multiarg_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = yield_bare_multiarg_0_1_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // bare_expression COMMA
  private static boolean yield_bare_multiarg_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_bare_multiarg_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = bare_expression(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (COMMA NLS bare_expression)+
  private static boolean yield_bare_multiarg_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_bare_multiarg_0_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = yield_bare_multiarg_0_3_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!yield_bare_multiarg_0_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "yield_bare_multiarg_0_3", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // COMMA NLS bare_expression
  private static boolean yield_bare_multiarg_0_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_bare_multiarg_0_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && bare_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // YIELD [LPAREN NLS argument_list NLS RPAREN | !(IF | UNLESS | WHILE | UNTIL | RESCUE) expression (COMMA NLS expression)*] [(OR_OR | AND_AND) NLS expression] [postfix_modifier]
  public static boolean yield_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_expression")) return false;
    if (!nextTokenIs(builder_, YIELD)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, YIELD_EXPRESSION, null);
    result_ = consumeToken(builder_, YIELD);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, yield_expression_1(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, yield_expression_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && yield_expression_3(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [LPAREN NLS argument_list NLS RPAREN | !(IF | UNLESS | WHILE | UNTIL | RESCUE) expression (COMMA NLS expression)*]
  private static boolean yield_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_expression_1")) return false;
    yield_expression_1_0(builder_, level_ + 1);
    return true;
  }

  // LPAREN NLS argument_list NLS RPAREN | !(IF | UNLESS | WHILE | UNTIL | RESCUE) expression (COMMA NLS expression)*
  private static boolean yield_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = yield_expression_1_0_0(builder_, level_ + 1);
    if (!result_) result_ = yield_expression_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // LPAREN NLS argument_list NLS RPAREN
  private static boolean yield_expression_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_expression_1_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && argument_list(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !(IF | UNLESS | WHILE | UNTIL | RESCUE) expression (COMMA NLS expression)*
  private static boolean yield_expression_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_expression_1_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = yield_expression_1_0_1_0(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    result_ = result_ && yield_expression_1_0_1_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // !(IF | UNLESS | WHILE | UNTIL | RESCUE)
  private static boolean yield_expression_1_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_expression_1_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NOT_);
    result_ = !yield_expression_1_0_1_0_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // IF | UNLESS | WHILE | UNTIL | RESCUE
  private static boolean yield_expression_1_0_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_expression_1_0_1_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, IF);
    if (!result_) result_ = consumeToken(builder_, UNLESS);
    if (!result_) result_ = consumeToken(builder_, WHILE);
    if (!result_) result_ = consumeToken(builder_, UNTIL);
    if (!result_) result_ = consumeToken(builder_, RESCUE);
    return result_;
  }

  // (COMMA NLS expression)*
  private static boolean yield_expression_1_0_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_expression_1_0_1_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!yield_expression_1_0_1_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "yield_expression_1_0_1_2", pos_)) break;
    }
    return true;
  }

  // COMMA NLS expression
  private static boolean yield_expression_1_0_1_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_expression_1_0_1_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [(OR_OR | AND_AND) NLS expression]
  private static boolean yield_expression_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_expression_2")) return false;
    yield_expression_2_0(builder_, level_ + 1);
    return true;
  }

  // (OR_OR | AND_AND) NLS expression
  private static boolean yield_expression_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_expression_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = yield_expression_2_0_0(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // OR_OR | AND_AND
  private static boolean yield_expression_2_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_expression_2_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, OR_OR);
    if (!result_) result_ = consumeToken(builder_, AND_AND);
    return result_;
  }

  // [postfix_modifier]
  private static boolean yield_expression_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_expression_3")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // YIELD LPAREN NLS argument_list NLS RPAREN
  static boolean yield_paren_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_paren_expression")) return false;
    if (!nextTokenIs(builder_, YIELD)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, YIELD, LPAREN);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && argument_list(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // YIELD [LPAREN argument_list_macro RPAREN | bare_argument_list] [(OR_OR | AND_AND) NLS expression] [postfix_modifier]
  public static boolean yield_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_statement")) return false;
    if (!nextTokenIs(builder_, YIELD)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, YIELD_STATEMENT, null);
    result_ = consumeToken(builder_, YIELD);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, yield_statement_1(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, yield_statement_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && yield_statement_3(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [LPAREN argument_list_macro RPAREN | bare_argument_list]
  private static boolean yield_statement_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_statement_1")) return false;
    yield_statement_1_0(builder_, level_ + 1);
    return true;
  }

  // LPAREN argument_list_macro RPAREN | bare_argument_list
  private static boolean yield_statement_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_statement_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = yield_statement_1_0_0(builder_, level_ + 1);
    if (!result_) result_ = bare_argument_list(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // LPAREN argument_list_macro RPAREN
  private static boolean yield_statement_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_statement_1_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LPAREN);
    result_ = result_ && argument_list_macro(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RPAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [(OR_OR | AND_AND) NLS expression]
  private static boolean yield_statement_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_statement_2")) return false;
    yield_statement_2_0(builder_, level_ + 1);
    return true;
  }

  // (OR_OR | AND_AND) NLS expression
  private static boolean yield_statement_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_statement_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = yield_statement_2_0_0(builder_, level_ + 1);
    result_ = result_ && NLS(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // OR_OR | AND_AND
  private static boolean yield_statement_2_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_statement_2_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, OR_OR);
    if (!result_) result_ = consumeToken(builder_, AND_AND);
    return result_;
  }

  // [postfix_modifier]
  private static boolean yield_statement_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "yield_statement_3")) return false;
    postfix_modifier(builder_, level_ + 1);
    return true;
  }

}
