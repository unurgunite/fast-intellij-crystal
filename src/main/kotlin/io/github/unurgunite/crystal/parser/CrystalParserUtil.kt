package io.github.unurgunite.crystal.parser

import com.intellij.lang.PsiBuilder
import com.intellij.lang.parser.GeneratedParserUtilBase
import io.github.unurgunite.crystal.lexer.CrystalTokenTypes
import io.github.unurgunite.crystal.psi.CrystalTypes

/**
 * Parser base for external grammar rules that need more than a token check.
 *
 * GrammarKit static-imports this class into the generated parser and takes the
 * parser helpers (`enter_section_`, `recursion_guard_`, ...) from it.
 */
abstract class CrystalParserUtil : GeneratedParserUtilBase() {
    companion object {
        /**
         * Succeeds only when the current `{{` token touches the previous token with no
         * whitespace. Crystal splices a method name only when the parts are glued
         * (`build_{{name}}2`); a spaced `{{...}}` after a method name is an ordinary
         * argument, so `obj.new {{x}}, 1` must not read `new {{x}}` as the callee.
         * GrammarKit skips whitespace between rules, so no BNF guard can see the gap;
         * the raw token stream can.
         */
        @JvmStatic
        fun parseGluedInterpolation(
            builder: PsiBuilder,
            level: Int,
        ): Boolean {
            if (!recursion_guard_(builder, level, "parseGluedInterpolation")) return false
            if (builder.rawLookup(0) != CrystalTypes.MACRO_INTERPOLATION_BEGIN) return false
            return builder.rawLookup(-1) != CrystalTokenTypes.WHITE_SPACE
        }

        /**
         * Succeeds only when the current `[` is separated from the previous token by
         * whitespace. Crystal reads `foo.bar[0]` as an index into the call result and
         * `foo.bar [0]` as a call with an array-literal argument; GrammarKit skips
         * whitespace, so the raw token stream has to tell them apart.
         */
        @JvmStatic
        fun parseSpacedBracket(
            builder: PsiBuilder,
            level: Int,
        ): Boolean {
            if (!recursion_guard_(builder, level, "parseSpacedBracket")) return false
            if (builder.rawLookup(0) != CrystalTypes.LBRACKET) return false
            if (builder.rawLookup(-1) != CrystalTokenTypes.WHITE_SPACE) return false
            builder.advanceLexer()
            return true
        }

        /**
         * Succeeds only when the current `:` token touches the previous token with no
         * whitespace. Crystal named arguments require `name: value` (no gap before the
         * colon); `foo bar : 1` is not a named argument. This also keeps ternary branches
         * like `a ? b c : d` from reading `c :` as a named argument and swallowing the
         * ternary colon.
         */
        @JvmStatic
        fun parseGluedColon(
            builder: PsiBuilder,
            level: Int,
        ): Boolean {
            if (!recursion_guard_(builder, level, "parseGluedColon")) return false
            if (builder.rawLookup(0) != CrystalTypes.COLON) return false
            if (builder.rawLookup(-1) == CrystalTokenTypes.WHITE_SPACE) return false
            builder.advanceLexer()
            return true
        }

        /** Succeeds at end of input; used as an allowed ternary terminator. */
        @JvmStatic
        fun parseEndOfFile(
            builder: PsiBuilder,
            level: Int,
        ): Boolean {
            if (!recursion_guard_(builder, level, "parseEndOfFile")) return false
            return builder.eof()
        }
    }
}
