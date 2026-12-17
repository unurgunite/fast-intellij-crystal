package io.github.unurgunite.crystal.type

/**
 * Determines whether an argument type is compatible with a parameter type,
 * considering Crystal's type system rules including union types, nilable types,
 * and numeric autocasting.
 */
object CrystalTypeCompatibility {
    /** All known built-in types where we can confidently detect mismatches. */
    private val KNOWN_BUILTINS =
        setOf(
            "Int8",
            "Int16",
            "Int32",
            "Int64",
            "Int128",
            "UInt8",
            "UInt16",
            "UInt32",
            "UInt64",
            "UInt128",
            "Float32",
            "Float64",
            "String",
            "Char",
            "Bool",
            "Nil",
            "Symbol",
            "Regex",
        )

    /**
     * Builtin containers and core types whose generic base we can compare
     * confidently. Any other base name could be an include, a superclass or a
     * type alias, so a generic of that name against a different bare name is
     * never reported as a definite mismatch.
     */
    private val KNOWN_GENERIC_BASES =
        setOf(
            "Array",
            "Hash",
            "Set",
            "Tuple",
            "NamedTuple",
            "Slice",
            "StaticArray",
            "Deque",
            "Range",
            "Iterator",
            "Enumerable",
            "Indexable",
            "Proc",
            "Path",
            "Time",
        )

    /** True when [name]'s base is a known builtin or core container. */
    internal fun isKnownTypeBase(name: String): Boolean {
        val short = name.trim().removePrefix("::").substringAfterLast("::")
        return short in KNOWN_BUILTINS || short in KNOWN_GENERIC_BASES
    }

    /**
     * Modules that are not invariant containers: an `Array` and a `Tuple` both
     * satisfy `Enumerable(T)` and `Indexable(T)`, so element types must not be
     * compared by the generic invariance rule.
     */
    private val NON_INVARIANT_MODULES = setOf("Enumerable", "Indexable")

    /** The `self` type: unresolvable here, so never a definite mismatch. */
    private const val SELF_TYPE = "self"

    /** All numeric types (integers + floats). */
    private val NUMERIC_TYPES =
        setOf(
            "Int8",
            "Int16",
            "Int32",
            "Int64",
            "Int128",
            "UInt8",
            "UInt16",
            "UInt32",
            "UInt64",
            "UInt128",
            "Float32",
            "Float64",
        )

    /**
     * Numeric autocast hierarchy: which suffixed types can be implicitly widened.
     * Crystal allows lossless widening (no precision loss).
     * Int → Float is NOT allowed (precision loss).
     */
    private val NUMERIC_AUTOCAST: Map<String, Set<String>> =
        mapOf(
            "Int8" to setOf("Int16", "Int32", "Int64", "Int128"),
            "Int16" to setOf("Int32", "Int64", "Int128"),
            "Int32" to setOf("Int64", "Int128"),
            "Int64" to setOf("Int128"),
            "UInt8" to setOf("UInt16", "UInt32", "UInt64", "UInt128", "Int16", "Int32", "Int64", "Int128"),
            "UInt16" to setOf("UInt32", "UInt64", "UInt128", "Int32", "Int64", "Int128"),
            "UInt32" to setOf("UInt64", "UInt128", "Int64", "Int128"),
            "UInt64" to setOf("UInt128", "Int128"),
            "Float32" to setOf("Float64"),
        )

    /**
     * Checks if an argument type is compatible with a parameter type.
     *
     * @param argType The resolved type of the argument
     * @param paramType The declared type of the parameter (from type annotation)
     * @param isUnsuffixedNumericLiteral If true, the argument is a numeric literal without suffix
     *        (Crystal autocasts these to any numeric type that can hold the value)
     * @return true if compatible, false if definite mismatch
     */
    fun isCompatible(
        argType: String,
        paramType: String,
        isUnsuffixedNumericLiteral: Boolean = false,
    ): Boolean {
        val normalizedArg = normalizeType(argType)
        val normalizedParam = normalizeType(paramType)

        return when {
            // Exact match
            normalizedArg == normalizedParam -> {
                true
            }

            // `_` wildcard (`value : _`), the `Enumerable`/`Indexable` modules
            // and the `self` type fit any argument: an Array passed to
            // `Enumerable(T)` is valid Crystal, so element types must not be
            // compared by Array's invariance rule; `self` (`x : self`,
            // `Array#reverse!`) is not tracked here at all.
            acceptsAnyType(normalizedParam) -> {
                true
            }

            // Union argument (`String | Hash(String, String)` from overload
            // union): fits when ANY member fits — the call may take any
            // branch at runtime. Checked before generic/nilable branches so
            // a fitting member wins over a mismatching first member.
            // Depth-aware split: naive split("|") would cut inside generic
            // parens (`Hash(K | L, V | W)` → `Hash(K`, `L, V`, `W)`).
            // Single-member result (all `|` nested) is not a union at all —
            // fall through to generic handling instead of self-recursing.
            unionMembers(normalizedArg).isNotEmpty() -> {
                unionMembers(normalizedArg).any { isCompatible(it.trim(), normalizedParam, isUnsuffixedNumericLiteral) }
            }

            // Nilability on either side: a nilable argument still fits when
            // its non-Nil member does; a nilable parameter is `Type | Nil`.
            normalizedArg.endsWith("?") || normalizedParam.endsWith("?") -> {
                compatibleNilable(normalizedArg, normalizedParam, isUnsuffixedNumericLiteral)
            }

            // Union "Type1 | Type2 | ...": any member may match.
            // Same single-member guard as the argument side.
            unionMembers(normalizedParam).isNotEmpty() -> {
                unionMembers(normalizedParam).any { isCompatible(normalizedArg, it.trim(), isUnsuffixedNumericLiteral) }
            }

            // Both numeric: literal autocast, or lossless widening.
            normalizedArg in NUMERIC_TYPES && normalizedParam in NUMERIC_TYPES -> {
                isUnsuffixedNumericLiteral || NUMERIC_AUTOCAST[normalizedArg]?.contains(normalizedParam) == true
            }

            // Generic shapes: both, or neither, must be generic
            normalizedParam.contains("(") || normalizedArg.contains("(") -> {
                isCompatibleGeneric(normalizedArg, normalizedParam, isUnsuffixedNumericLiteral)
            }

            // A known-collection argument against an invariant `Array`/`Hash`/
            // `Set` parameter is a definite mismatch; anything unknown could be
            // a superclass, alias or generic, so never report those.
            else -> {
                !(normalizedParam in KNOWN_BUILTINS && normalizedArg in KNOWN_BUILTINS)
            }
        }
    }

    /**
     * `_` wildcard (`value : _`), the `Enumerable`/`Indexable` modules and the
     * `self` type accept any argument: an Array passed to `Enumerable(T)` is
     * valid Crystal, so element types must not be compared by Array's
     * invariance rule; `self` (`x : self`, `Array#reverse!`) is not tracked.
     */
    private fun acceptsAnyType(normalizedParam: String): Boolean =
        normalizedParam == "_" ||
            normalizedParam == SELF_TYPE ||
            normalizedParam in NON_INVARIANT_MODULES ||
            NON_INVARIANT_MODULES.any { normalizedParam.startsWith("$it(") }

    /**
     * At least one side is nilable. A nilable argument is `Type | Nil`, so only
     * its non-Nil member has to fit -- otherwise the `?` stays glued to the base
     * and `Tuple(..)?` never matches `Tuple(..)`.
     */
    private fun compatibleNilable(
        argType: String,
        normalizedParam: String,
        isUnsuffixedNumericLiteral: Boolean,
    ): Boolean {
        if (!normalizedParam.endsWith("?")) {
            return isCompatible(argType.dropLast(1).trim(), normalizedParam, isUnsuffixedNumericLiteral)
        }
        // `Nil` always fits a nilable parameter; otherwise recurse on the base,
        // so autocast still applies (`Int8` fits `Int32?`).
        val baseType = normalizedParam.dropLast(1).trim()
        if (argType == "Nil" || argType == baseType) return true
        return isCompatible(argType, baseType, isUnsuffixedNumericLiteral)
    }

    /**
     * Generic check: `Array(Int32)` vs `Array(Int32)`, `Hash(String, Int32)` etc.
     * Same base with pairwise-compatible args fits; mismatched shapes never fit.
     * Unbound type variables (`K`, `V`, `T` from `Hash(K, V)`, `Array(T)`)
     * fit anything — they are placeholders the definition never constrains,
     * not concrete types to mismatch against.
     */
    private fun isCompatibleGeneric(
        argType: String,
        normalizedParam: String,
        isUnsuffixedNumericLiteral: Boolean,
    ): Boolean {
        val paramHasArgs = normalizedParam.contains("(")
        val argHasArgs = argType.contains("(")
        // Bare generic against parameterized (`Hash` vs `Hash(String, String)`
        // with the same base): unparameterized means "args unknown", never a
        // definite mismatch — same leniency as unknown types elsewhere.
        // Alias-aware (`Bytes` vs `Slice(UInt8)`). A bare side that is a
        // KNOWN alias expands first (`Bytes` → `Slice(UInt8)`), so concrete
        // mismatches (`Slice(String)` vs `Bytes`) still fail; a truly
        // unknown bare side (`Hash`) stays lenient.
        if (paramHasArgs != argHasArgs) {
            return BareGenericCheck.check(argType, normalizedParam, isUnsuffixedNumericLiteral)
        }
        val paramBase = normalizedParam.substringBefore("(").trim()
        val argBase = argType.substringBefore("(").trim()
        if (!sameGenericBase(paramBase, argBase)) return false
        val paramInner = extractGenericTypeArgs(normalizedParam)
        val argInner = extractGenericTypeArgs(argType)
        if (paramInner.size != argInner.size) return false
        return paramInner.zip(argInner).all { (p, a) ->
            isUnboundTypeVariable(p) || isUnboundTypeVariable(a) || a.trim() == "self" ||
                isCompatible(a, p, isUnsuffixedNumericLiteral)
        }
    }

    /**
     * Known generic alias bases (`Bytes` is `Slice(UInt8)` in stdlib):
     * `Slice(T)` fits `Bytes` when the slice arg fits `UInt8`.
     * Internal: shared with BareGenericCheck.
     */
    internal val GENERIC_ALIAS_BASES = mapOf("Bytes" to "Slice")

    /** True for equal bases modulo known aliases. Internal: shared with BareGenericCheck. */
    internal fun sameGenericBase(
        paramBase: String,
        argBase: String,
    ): Boolean {
        if (paramBase == argBase) return true
        // A parameter written with its namespace and an argument written
        // without it (or the reverse) are the same class: `App::Metadata`
        // accepts `Metadata(Int32)`. Compared on the last segment only, so
        // `Other::Metadata` still differs from `App::Metadata`.
        if (isSameClassByNamespace(paramBase, argBase)) return true
        if (GENERIC_ALIAS_BASES[paramBase] == argBase) return true
        if (GENERIC_ALIAS_BASES[argBase] == paramBase) return true
        return false
    }

    /**
     * True when one name is unqualified and the other's trailing segments
     * spell it out: `Metadata` vs `App::Metadata` yes. Two *differently*
     * qualified names are never the same class here (`App::Metadata` vs
     * `Other::Metadata` no), and neither is a suffix that is not the whole
     * short name (`Metadata` vs `App::MetadataExtra` no).
     *
     * Only one side may be qualified — without the file's import list there
     * is no way to prove two different namespaces are the same class, and a
     * wrong "compatible" hides a real mismatch.
     */
    private fun isSameClassByNamespace(
        a: String,
        b: String,
    ): Boolean {
        if (a.isEmpty() || b.isEmpty()) return false
        val aParts = a.split("::")
        val bParts = b.split("::")
        if (aParts.size == 1 && bParts.size == 1) return a == b
        if (aParts.size > 1 && bParts.size > 1) return aParts == bParts
        val short = if (aParts.size == 1) aParts else bParts
        val qualified = if (aParts.size == 1) bParts else aParts
        if (short.size != 1) return false
        return qualified.last() == short.last()
    }

    /**
     * True for unbound generic placeholders: single uppercase name (`K`,
     * `V`, `T`) or `Type`-suffixed variables. A union whose every member
     * is a placeholder (`K | L` from stdlib `Hash#merge : Hash(K | L, ...)`)
     * also qualifies — no concrete type constrains that slot.
     * Concrete types (`String`, `Int32`, `Hash(...)`) never qualify —
     * only bare variables do.
     */
    internal fun isUnboundTypeVariable(name: String): Boolean {
        val trimmed = name.trim()
        if (trimmed.length == 1 && trimmed[0].isUpperCase()) return true
        if (trimmed.length == 2 && trimmed[0].isUpperCase() && trimmed[1].isDigit()) return true
        val members = unionMembers(trimmed)
        if (members.isNotEmpty() && members.all { isUnboundTypeVariable(it) }) return true
        return false
    }

    /**
     * Normalizes a type string by trimming whitespace and handling common patterns.
     *
     * Crystal shorthand type aliases that expand to union types.
     */
    private val TYPE_ALIASES =
        mapOf(
            "Int" to "Int8 | Int16 | Int32 | Int64 | Int128",
            "UInt" to "UInt8 | UInt16 | UInt32 | UInt64 | UInt128",
            "Float" to "Float32 | Float64",
            "Number" to "Int8 | Int16 | Int32 | Int64 | Int128 | UInt8 | UInt16 | UInt32 | UInt64 | UInt128 | Float32 | Float64",
        )

    private fun normalizeType(type: String): String {
        // Leading `::` is semantically void (`::Set(String)` == `Set(String)`).
        // A parenthesised union (`(Char | String)`, from an overload whose
        // parameter is written that way) is the same type without the parens;
        // leaving them on makes every member comparison fail.
        // The outermost `(` must close at the very last character; a generic's
        // own parens close early, so `Array(Int32)` keeps them.
        fun wrapsWhole(text: String): Boolean {
            if (!text.startsWith("(") || !text.endsWith(")")) return false
            var depth = 0
            for (i in text.indices) {
                if (text[i] == '(') depth++
                if (text[i] == ')') depth--
                if (depth == 0) return i == text.lastIndex
            }
            return false
        }
        var trimmed = type.trim().removePrefix("::")
        while (wrapsWhole(trimmed)) {
            trimmed = trimmed.substring(1, trimmed.lastIndex).trim()
        }
        // `{A, B}` is sugar for `Tuple(A, B)` and `{a: A}` for `NamedTuple(a: A)`:
        // a brace literal resolves to one of those while the parameter says `{...}`.
        if (trimmed.length > 1 && trimmed.startsWith("{") && trimmed.endsWith("}")) {
            val inner = trimmed.substring(1, trimmed.length - 1)
            val base = if (inner.contains(':')) "NamedTuple" else "Tuple"
            return "$base($inner)"
        }
        return TYPE_ALIASES[trimmed] ?: trimmed
    }

    /**
     * Extracts generic type arguments from a type like "Array(Int32)" → ["Int32"]
     * or "Hash(String, Int32)" → ["String", "Int32"].
     * Handles nested parens by tracking depth.
     */
    internal fun extractGenericTypeArgs(type: String): List<String> {
        val openIdx = type.indexOf('(')
        val closeIdx = type.lastIndexOf(')')
        if (openIdx < 0 || closeIdx < 0 || closeIdx <= openIdx) return emptyList()
        val inner = type.substring(openIdx + 1, closeIdx)
        // Split by comma, respecting nested parens
        val result = mutableListOf<String>()
        var depth = 0
        var start = 0
        for (i in inner.indices) {
            when (inner[i]) {
                '(', '{' -> {
                    depth++
                }

                ')', '}' -> {
                    depth--
                }

                ',' -> {
                    if (depth == 0) {
                        result.add(inner.substring(start, i).trim())
                        start = i + 1
                    }
                }
            }
        }
        result.add(inner.substring(start).trim())
        return result
    }

    /**
     * Returns the set of expected types for error messages.
     * For union types, returns all members.
     */
    fun describeExpectedType(paramType: String): String {
        val normalized = normalizeType(paramType)
        if (normalized.endsWith("?")) {
            return "${normalized.dropLast(1).trim()} | Nil"
        }
        return normalized
    }
}

/**
 * Bare generic against parameterized (`Hash` vs `Hash(String, String)`).
 * Separate object: keeps isCompatibleGeneric under ReturnCount budget.
 * Known aliases expand first (`Bytes` → `Slice(UInt8)`); otherwise
 * same-base means "args unknown" (lenient), different bases mismatch.
 */
internal object BareGenericCheck {
    fun check(
        argType: String,
        normalizedParam: String,
        isUnsuffixedNumericLiteral: Boolean,
    ): Boolean {
        // `self` (`Array#reverse!`, `Hash#values` return it) is not tracked by
        // the resolver, so it is never a definite mismatch — neither as the
        // whole argument nor as a generic element. An element-`self` argument
        // (`Array(self)` from `Enumerable#reduce`, `Hash(String, self)` from
        // `Hash#reduce`) has no known shape at all.
        val trimmedArg = argType.trim()
        if (trimmedArg == "self" || (
                trimmedArg.contains("(") &&
                    CrystalTypeCompatibility.extractGenericTypeArgs(trimmedArg).any { it.trim() == "self" }
            )
        ) {
            return true
        }
        expandKnownAlias(argType)?.let {
            return CrystalTypeCompatibility.isCompatible(it, normalizedParam, isUnsuffixedNumericLiteral)
        }
        expandKnownAlias(normalizedParam)?.let {
            return CrystalTypeCompatibility.isCompatible(argType, it, isUnsuffixedNumericLiteral)
        }
        val paramBase = normalizedParam.substringBefore("(").trim()
        val argBase = argType.substringBefore("(").trim()
        if (!CrystalTypeCompatibility.sameGenericBase(paramBase, argBase)) {
            // A placeholder accepts any argument; a generic against an
            // unrelated unknown name could be an include or subtype
            // (`View(T)` fits `ViewBase`), so stay lenient there too.
            return CrystalTypeCompatibility.isUnboundTypeVariable(normalizedParam) ||
                (
                    !CrystalTypeCompatibility.isKnownTypeBase(paramBase) &&
                        !CrystalTypeCompatibility.isKnownTypeBase(argBase)
                )
        }
        return paramBase.firstOrNull()?.isUpperCase() == true
    }

    private fun expandKnownAlias(typeText: String): String? {
        val trimmed = typeText.trim()
        if (trimmed.contains("(")) return null
        return GENERIC_ALIAS_EXPANSIONS[trimmed]
    }

    private val GENERIC_ALIAS_EXPANSIONS = mapOf("Bytes" to "Slice(UInt8)")
}

/**
 * Top-level union members, or an empty list when [typeText] is not a real
 * (multi-member) union. A `|` nested inside generic parens
 * (`Hash(K | L, V | W)`) is not a split point -- splitting it would make the
 * union branches recurse on a single unsplit member.
 */
private fun unionMembers(typeText: String): List<String> {
    if (!typeText.contains("|")) return emptyList()
    val members = CrystalMethodReturnTypeInference.splitTypeNames(typeText)
    return if (members.size > 1) members else emptyList()
}
