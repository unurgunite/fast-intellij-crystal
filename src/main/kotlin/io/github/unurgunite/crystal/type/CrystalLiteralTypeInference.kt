package io.github.unurgunite.crystal.type

import com.intellij.psi.PsiElement
import io.github.unurgunite.crystal.psi.CrystalExpression
import io.github.unurgunite.crystal.psi.CrystalTypes
import io.github.unurgunite.crystal.type.CrystalExpressionTypeResolver

/**
 * Type inference for Crystal literal shapes: scalar literals (strings, chars,
 * symbols, booleans, nil, numbers) and collection literals (arrays, hashes, tuples).
 */
object CrystalLiteralTypeInference {
    // Shortest quoted char literal: `'x'` (quote + char + quote).
    private const val MIN_QUOTED_CHAR_LENGTH = 3

    /** Scalar literal type name, or null when [expr] is not a literal. */
    fun inferFromLiteral(expr: PsiElement): String? {
        val text = expr.text.trim()
        inferQuotedLiteralType(text)?.let { return it }
        inferKeywordLiteralType(text)?.let { return it }
        return inferNumericLiteralType(text)
    }

    /** Array/hash/tuple literal shapes, via PSI first and text fallback second. */
    fun inferFromCollectionShape(expr: PsiElement): List<String>? {
        val text = expr.text.trim()

        // Typed brace literal (`HTTP::Headers{"a" => "b"}`, `Tuple(..){..}`): the
        // type path wins over the braced literal's inferred Hash/Tuple shape.
        typedBraceLiteralType(expr, text)?.let { return listOf(it) }

        // Array literal
        if (text.startsWith("[")) return listOf("Array")

        // Hash / tuple literal: extract from CrystalExpression wrapper
        if (expr is CrystalExpression) {
            inferFromCrystalExpressionShape(expr)?.let { return it }
        }

        return inferFromBracedShape(text)
    }

    /** Qualified constant path at the head of a braced literal, e.g. `HTTP::Headers`. */
    private val QUALIFIED_CONSTANT_PATH = Regex("""^(?:::)?[A-Z]\w*(?:::[A-Z]\w*)*$""")

    /**
     * `Type{...}` is a custom literal of `Type`, not `Hash`/`Tuple`. Only a
     * braced literal (hash/tuple) directly after a constant path qualifies;
     * `Type[...]` is an index call and never reaches this shape.
     */
    private fun typedBraceLiteralType(
        expr: PsiElement,
        text: String,
    ): String? {
        val brace = text.indexOf('{')
        if (brace <= 0) return null
        val path = text.substring(0, brace).trim().removePrefix("::")
        if (!QUALIFIED_CONSTANT_PATH.matches(path)) return null
        val hasBracedLiteral =
            expr.node.getChildren(null).any {
                it.elementType == CrystalTypes.HASH_LITERAL || it.elementType == CrystalTypes.TUPLE_LITERAL
            }
        return if (hasBracedLiteral) path else null
    }

    /** String, char and symbol literals (quote-prefixed shapes). */
    private fun inferQuotedLiteralType(text: String): String? =
        when {
            // Full-match only: `"4567".to_i` starts with a quote but is a
            // call, not a literal — startsWith stole its type as String.
            text.matches(Regex("\"(?:[^\"\\\\]|\\\\.)*\"")) -> "String"

            text.startsWith("'") && text.endsWith("'") && text.length >= MIN_QUOTED_CHAR_LENGTH -> "Char"

            text.matches(Regex(":[a-zA-Z_]\\w*[?!]?")) -> "Symbol"

            else -> null
        }

    /** Boolean and nil keyword literals. */
    private fun inferKeywordLiteralType(text: String): String? =
        when (text) {
            "true", "false" -> "Bool"
            "nil" -> "Nil"
            else -> null
        }

    /** Integer and float literals, including `_suffix` variants. */
    private fun inferNumericLiteralType(text: String): String? =
        when {
            // Full match only: a substring test (`contains("_f32")`) read any
            // call whose argument carried a suffix as a float literal, so
            // `Array(Float32).new(n, 0.0_f32)` was typed Float64.
            text.matches(FLOAT_SUFFIX_LITERAL) -> resolveFloatLiteralType(text)

            text.matches(Regex("""-?\d[\d_]*\.\d[\d_]*([eE][+-]?\d+)?""")) -> resolveFloatLiteralType(text)

            text.matches(Regex("""-?\d[\d_]*(?:_?[iu](?:8|16|32|64|128))?""")) -> resolveIntegerLiteralType(text)

            else -> null
        }

    /** `0.0_f32`, `1_f64`, `1e3_f32` — a number whose suffix is the whole tail. */
    private val FLOAT_SUFFIX_LITERAL = Regex("""-?\d[\d_]*(?:\.\d[\d_]*)?(?:[eE][+-]?\d+)?_f(?:32|64)""")

    /** Hash/tuple shapes from a `CrystalExpression` wrapper's literal lists. */
    private fun inferFromCrystalExpressionShape(expr: CrystalExpression): List<String>? {
        val hashLiterals = expr.hashLiteralList
        if (hashLiterals.isNotEmpty()) {
            val resolved = CrystalExpressionTypeResolver.resolveType(hashLiterals[0])
            if (resolved != null) return listOf(resolved.typeName)
            return listOf("Hash")
        }
        val tupleLiterals = expr.tupleLiteralList
        if (tupleLiterals.isNotEmpty()) {
            val resolved = CrystalExpressionTypeResolver.resolveType(tupleLiterals[0])
            if (resolved != null) return listOf(resolved.typeName)
            return listOf("Tuple")
        }
        return null
    }

    /** Fallback text-based detection for `{...}` hash/tuple shapes. */
    private fun inferFromBracedShape(text: String): List<String>? {
        if (!text.startsWith("{")) return null
        if (text.contains("=>") || text.contains(Regex("\\w+:"))) return listOf("Hash")
        return listOf("Tuple")
    }

    private fun resolveIntegerLiteralType(text: String): String {
        val lower = text.lowercase().replace("_", "")
        return when {
            lower.endsWith("i8") -> "Int8"
            lower.endsWith("i16") -> "Int16"
            lower.endsWith("i32") -> "Int32"
            lower.endsWith("i64") -> "Int64"
            lower.endsWith("i128") -> "Int128"
            lower.endsWith("u8") -> "UInt8"
            lower.endsWith("u16") -> "UInt16"
            lower.endsWith("u32") -> "UInt32"
            lower.endsWith("u64") -> "UInt64"
            lower.endsWith("u128") -> "UInt128"
            else -> "Int32"
        }
    }

    private fun resolveFloatLiteralType(text: String): String {
        val lower = text.lowercase().replace("_", "")
        return when {
            lower.endsWith("f32") -> "Float32"
            lower.endsWith("f64") -> "Float64"
            else -> "Float64"
        }
    }
}
