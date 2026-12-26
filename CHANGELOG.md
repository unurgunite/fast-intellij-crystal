# Changelog

All notable changes to Fast Crystal for JetBrains IDEs will be documented in this file.

## [1.10.0] — Unreleased

### Fixed

- **The parser accepts valid constructs the inspections flagged** — grammar and lexer fixes cover named-argument keys and spacing, bare-call argument shapes, ternary and postfix expressions, macro interpolation in names and type paths, heredoc bodies inside lists, percent-literal escapes, keyword-named identifiers and macro-body blocks, so argument-count, type-check and unused-variable inspections stop reporting false errors on real projects.

## [1.9.0] — Unreleased

### Fixed

- **Inspections stop flagging valid code** — grammar fixes for dot-call binary operands and constant indexing, typed brace literal types, alias and namespace-aware type/method resolution, and a stub-version bump for stale-index mismatches tighten argument-count, type-check and unused-variable findings on real projects.

## [1.8.0] — Unreleased

### Fixed

- **Type checking no longer reports valid code** — alias scope, tuple indexing, named-tuple sugar and unknown generic bases are tightened so the inspections stop flagging code the compiler accepts.

## [1.7.0] — Unreleased

### Fixed

- **A union alias parameter is compared by its body** — a parameter declared with an alias whose body is a union, `alias Value = Nil | String | Hash(String, Value)`, rejected the hash and array literals the alias accepts: the alias name reached the compatibility rules as an opaque name, and alias expansion only handled a *leading* alias in a qualified name (`HK::Controller`). Every top-level alias member of a parameter type is expanded now, resolved from the file that declares the parameter; a name declared in several files is left unexpanded rather than guessed.

- **A parameter behind macro control keeps its marker** — a parameter list may hold macro control (`{% if flag?(:mt) %} delay : Int32 = 0, {% end %} &blk : ->`). The marker that opens a parameter (`*`, `**`, `&`) then has a `{% ... %}` node in front of it, so reading the first child missed it: a block parameter became a required positional one and a call that passes a block reported a missing argument named after it, while a splat parameter stopped absorbing extra arguments. The marker is now read past macro control and whitespace.

- **A splat argument is not matched as one positional value** — `brush(:solid, *color, 0.5)` compared the whole tuple against the first parameter (`expected Float64, got {Float64, Float64, Float64}`) and then checked every later argument at the wrong position. Argument checking stops at the first splat or double splat: what it expands to is unknown, so neither it nor the arguments behind it are matched by position.

- **A bare call's return type is not taken from another file** — a project-wide name lookup answered with whichever same-named definition came first, and when that one carried no return type, a single annotated definition elsewhere decided the type and typed the caller's local, so an array literal built from it came out `Array(Nil)`. A definition in the call's own file still wins; a name defined only elsewhere resolves only when nothing about it is unknown, and stays unknown otherwise.

- **A class-level predicate property parses with a default** — `class_getter? ready = false`, and the `class_property?` / `class_setter?` forms, failed at the `=`: the grammar listed the class-level property macros without their `?` forms, so the declaration stopped there. The `?` forms are accepted now.

## [1.6.0] — 2026-12-07

### Fixed

- **A brace value's trailing call is parsed again** — `post("x", body: {...}.to_json)` orphaned the `.`: a named argument's brace value had no postfix tail, so the call after the literal fell outside the argument.

- **A multi-line index argument is parsed again** — `enc(Bytes[\n  0x89, 0x50,\n])` failed at the closing bracket; a newline before `]` and a trailing comma in the range list are accepted now.

- **A parenthesised brace argument counts as an argument** — `expand({glob})` was read as a block body, so the call looked like it had no positional arguments and was reported as missing a required parameter.

- **A zero-argument `new` is valid for a `param`-declaring job** — the `param` macro always also emits `def initialize; end`, so `Job.new` is legal Crystal and the missing value is a runtime error. Unknown named arguments and excess arguments are still reported, and a lone class with `param` declarations still requires them.

- **A paren-less command's callee counts as a read** — `(a & mask) == (b & mask)` reported both variables as never used: `a & 1` parses as a paren-less command with a block-pass argument, and its callee was not recorded as a reference.

- **A ternary and an operator are typed by their branches, not by a nested call** — `name = "-" == token.char_at(1) ? token[2..] : token[-1..]` was typed `Char` and `thing.size > 1` was typed `Int32`. A compound shape now decides before any nested dot-call, and a ternary whose branches do not resolve stays unknown.

- **A label-sugar brace literal is a `NamedTuple`** — `{event: "paused"}` was typed `Hash(Symbol, String)` and mismatched every `String | NamedTuple` parameter. Fat-arrow literals remain `Hash(K, V)`.

## [1.5.0] — 2026-12-04

### Fixed

- **A stale stub index crashed type checking with `UpToDateStubIndexMismatch`.** The inspection read a method's header off the PSI (`getTypePath()` goes through `PsiTreeUtil.getChildOfType`), which forces IntelliJ to build the AST of a stub-backed element. When the stored stub tree had been built by an older parser, that reconciliation failed and the whole highlighting pass ended with `Stub count (14) doesn't match stubbed node length (25)` — reported on `spec/support/fake_api_server.cr` of a real project. Two things were wrong: the 1.4.0 grammar rewrites (heredoc pairing, bare-call arguments, `record(` lexing) move or drop methods inside a mis-parsed file, and the stub version stayed at 4, so indexes built by those builds were never discarded; and the lookups had drifted away from their own rule of never touching the AST for a StubIndex hit (`getEnclosingClassName` was stub-only, then the `def Type.new` reopening fix read `typePath` off the AST again). The stub version is now 5, which discards stale stub trees and rebuilds them with the current parser.

- **A method's signature, return type, receiver and header type now live in its stub.** `getParameterSignature`, `getReturnType` and `isStaticMethod` each loaded the method's AST, so any `StubIndex` hit on a file whose stub tree disagreed with its text threw the same assertion from a different frame — fixing only the reported one left the inspection reproducible. All four facts are written at index time and read back from the stub, which also removes a parse from the cross-file path: checking `.new` arguments and completing a project method no longer materializes the candidate's tree.

- **A parameterised receiver lost its generic arguments when the class name was trimmed.** Receiver names are cut down to their short form so an unqualified namespace still matches, but the cut was made on the last `::` of the whole rendered type, so generic arguments were pressed through the same trim: a set of namespaced entities collapsed into `Entity)` — a name no class answers to, with a stray closing paren attached. The trimmed name then matched nothing and the call was typed from an unrelated definition, which surfaced as a mismatch on the enclosing argument. Only the head before the first `(` is trimmed now, and generic arguments keep whatever namespace they were written with.

- **A hash literal whose values differed in type rendered its key type twice.** Entry types are collected per slot and joined into a union when they disagree, so `{"a" => "b", "c" => 10}` became `Hash(String | String, String | Int32)`: a duplicate union in the key slot is a type nothing can satisfy, so a literal that a `Hash(String, String | Int32)` parameter accepts was reported as a mismatch. Each slot now lists an entry type once.

- **A bare call could take its return type from an unrelated file.** A call whose name exists in the call's own file and also as an unrelated definition elsewhere resolved by project-wide name lookup, which answered with whichever annotated definition came first: a helper returning `String` in the calling file was shadowed by a same-named `: Nil` method in another library, the assigned variable was typed `Nil`, and every later use of it mismatched. A definition in the call's own file now wins; a name that only exists elsewhere is still resolved as before, and a name that is genuinely ambiguous across files is left unknown rather than guessed.

- **A ternary was typed as its condition.** When neither branch could be resolved, the expression resolver descended to the ternary's first child, which is the condition, so `flag(x) ? LIMIT : TABLE[0]` came out `Bool` and mismatched the `String` parameter it was passed to. A ternary whose branches do not resolve now answers unknown, and a ternary with one wrong branch still reports that mismatch.

- **An unresolved dot-call was typed as its receiver.** A method with no annotated return type anywhere in the index — a hash's `keys`, for instance — left the call unresolved, and the compound fallback then descended to the receiver, so the whole `Hash(String, String)` was reported against an `Array(String)` parameter. An unresolvable dot-call now answers unknown instead, while fixed shapes (`size` → `Int32`) and fixed conversions (`to_s` → `String`) keep their types.

- **A `NamedTuple` element access reported the whole record.** `target[:attempt]` returned `NamedTuple(attempt: Int32, ...)`, so passing the member to an `Int32` parameter was reported as a mismatch whose `got` type was the entire struct. A symbol index now selects the member's declared type; an integer index into a record is not handled yet and is documented as such rather than guessed.

- **A `_f32` or `_f64` suffix anywhere inside a call marked the whole call a float literal.** The literal check searched the expression text for the suffix instead of matching a number, so `Array(Float32).new(size, 0.0_f32)` was itself read as a Float64 literal and the variable assigned from it became Float64 — although the expression resolver answered `Array(Float32)` for the same call, and the same constructor with a single argument typed correctly. Suffixed literals are matched as whole numbers now, so a real `0.0_f32` stays Float32 and a call that merely contains one is no longer a literal.

- **A variable written in a loop body and read by the loop condition was reported unused.** Reads were modelled for blocks and procs — both of which may run zero times, so their bodies count as reads — but a `while`/`until` condition is re-evaluated after the body, which makes a body write read on the next iteration: `cursor = start + needle.size` inside `while start = script.index(needle, cursor)` is consumed by the next pass. The dataflow now treats a body write whose name the loop condition reads as live, while a write the condition never reads is still reported.

## [1.4.0] — 2026-11-19

### Fixed

- **Two heredocs sharing one delimiter were satisfied by a single end marker.** `{<<-ONE, <<-ONE` needs one `ONE` line per opener, but the check accepted any later marker with that name, so the second heredoc was never reported as unclosed although the code does not compile. Only the oldest open heredoc can be closed by a marker, and one whose name does not match it stays body text, so the pairing now follows the order the lexer uses and every remaining opener is reported.

- **A heredoc body shallower than its own closing line went unchecked.** `<<-` strips exactly the indentation of the closing line, so a body line that starts further left than that does not compile — but the check only ran when the parsed literal happened to own both the closing line and the body. A heredoc whose body arrives after the caller's closer (`foo(<<-TXT)` … `)`), inside a brace literal, or as the second of two openers on one line was never measured. Heredocs are now paired with their closing lines in document order and every body line is checked, and the report names the offending line the way the compiler does. Blank lines stay exempt, and a tab counts as one character, both matching the compiler.

- **The later of two heredocs opened on one line claimed the earlier one's body.** The text after `{<<-PRE, <<-POST` belongs to `PRE`, but nothing inside it says so, so the last literal absorbed that body together with its end marker and `POST`'s own body was left hanging off the enclosing list. The lexer now marks an opener that still has another body pending before it, and such a literal stays empty while both bodies settle in the list, each with its own end marker.

- **Two heredocs opened on one line shared a single end marker, and a heredoc argument mis-parsed when its caller closed on a later line.** `{<<-PRE.lines, <<-POST.lines` … `}` kept one delimiter for both openers, so the first body ran on until the second marker and the first heredoc was reported as missing its end. The body also attached only after the closing bracket, which is right only when that bracket shares the opener's line: with the body in between (`eq(<<-TXT.lines` … `)`), the closing bracket was reported missing on the body's last line. Pending openers are now queued so each body ends at its own marker, and every list that can close below a heredoc accepts bodies on both sides of its closer.

- **A self-referential assignment froze highlighting.** `m = m.copy_with id: 1` asks for the type of `m` in order to compute the type of `m`, and one such line re-resolves every assignment to that name, so each additional line multiplied the work — four lines took 4 s, six 27 s, ten 348 s, and a file with seventeen never finished highlighting while the analysis thread sat at 100% CPU. The depth caps could not help, because the fan-out regrows at every level. A name that is already being resolved no longer re-enters, which also stops two variables referring to each other; ordinary reassignment still collects every candidate type.

- **A macro interpolation after a dot-call name was read as part of the name.** `SizedBuffer.new {{flag?(:windows) ? 4 : 2}}, out.verbosity, false` reported a parse error at the comma and the call lost its arguments: a method name may be glued to an interpolation (`build_{{name}}2`), but that reading was accepted at any distance, so `new {{...}}` became one callee name and the remaining arguments were left dangling. The glued reading now requires the `{{` to touch the name, so a spaced interpolation stays an argument while glued names keep working.
- **A typed label with a default ended the call early in a bare call.** `routes rules, path : Regex? = nil` broke: the `?` belongs to the type, so the `=` after it marks the start of the default value, but the type-only arm treated `=` as "not a type" and handed the label's value to the expression arm, which stopped after the type name and left the `?` dangling. Every following argument then mis-parsed and the call was reported with the wrong arity. A bare typed label now ends on any assign operator, mirroring what the parenthesized form already did.
- **A brace literal followed by a call was treated as a block body.** `JSON.parse({...}.to_json)` passed an argument that the inspection did not count: the leading `{` made it look like a `do ... end` block, so arity accounting skipped it and the call was reported as missing a required argument. A trailing dot-call makes the braces the receiver of that call, so the argument is now counted as positional. `File.write(path, {...})` spanning several lines keeps working.

## [1.3.1] — 2026-11-15

### Changed

- **Inspection-export findings are written down instead of shipped as raw XML.** A run of the three inspections over a large project left machine output in `docs/reports/`: absolute paths into that project, plus an unrelated IDE settings dump. The exports are now ignored by git and their findings recorded in `docs/reports/inspection-export-triage.md`, split into what is already fixed and pinned by a test, and what is open — with the reason each open item is open.
- **A specialised type now fits a parameter written with its namespace.** `App::Metadata` refused an `App::Metadata(Int32)` argument because generic bases were compared by exact text, so `Metadata(Int32)` and `App::Metadata` looked like different classes. One side being unqualified is now resolved against the other's trailing segment; two differently-namespaced names still stay apart. `Other::Metadata(Int32)` is still not accepted for `App::Metadata(Int32)`.
- **A parameterised type is recognized as its bare class**, so `App::Metadata(Int32)` satisfies a `metadata : App::Metadata` parameter and the type argument is still compared when the parameter states one.
- **The overload candidate cache now belongs to the project instead of the process.** It was a static map with no size limit that held PSI elements, so it kept parsed files alive after their project was closed, and it was cleared wholesale on any PSI change — which during on-the-fly analysis meant it almost always missed. It is now a project `CachedValue` invalidated on the same modification count, dropped together with the project.
- **Type-alias targets are memoized per project and file.** Every qualified type reference in a file used to walk the alias index, and a file-owned alias shadows a same-named one from a dependency, so the memo is keyed by both.
- **Call return-type lookups are memoized per project**, so analysing one file no longer gets slower as the project grows. Each bare call used to query the project-wide method index and materialize every same-named overload, so the cost of one file scaled with the number of same-named methods anywhere in the project: reading one name went from 100 µs with a single defining file to 1187 µs with a thousand, and a call-dense 74-line file ended up taking 96 seconds per highlighting pass once indexing was warm. Both the name lookup and the receiver-class lookup now cache the resulting type string, never PSI, so the memo cannot pin elements or go stale.
- **The Marketplace description no longer calls the plugin an early beta.** The README stopped saying so some releases ago; the plugin descriptor every IDE and store page renders still did, which reads as a warning rather than an introduction. The issue link stays, without the framing that finding a bug is expected.

## [1.3.0] — 2026-11-14

### Fixed

- **A range operator was parsed as a bare command**: `a...b` became a command whose right operand was a bare argument, because the binary-operator lookahead covered only arithmetic operators. The left operand never got a reference, so a variable read only inside a range was reported as unused. Binary, prefix and postfix forms are covered; the first attempt broke the open slice form (`line[offset..]`) and needed an operand-agnostic lookahead.
- **An unresolvable call was typed as its receiver**: a `Proc#call` reported the Proc, an `as:`-typed query reported the query object, and a container `size` reported the container. Unknown return types now stay unknown instead of becoming a guess.
- **An indexed expression reported its container**: `row[0]` on a tuple reported the tuple, and the same for arrays, slices and sets. An index now resolves to the element type, including a negative index.
- **A lowercase DOT-call was checked against every same-named method**: the dot-call info carried only the receiver's text, never the receiver itself, so unrelated classes defining the same method name became candidates. It is now filtered by the receiver's inferred class.
- **A union receiver was checked against its first member only**: a call on `Reader | Writer` was resolved as `Reader`, so a method belonging to any later member was skipped instead of verified. Candidates are now kept when any member of the union owns them.
- **`A.new` without parentheses was typed as unknown**: the class-instantiation pattern is matched against the call's text, but the argument-less form parses as an expression with a dot-call fragment rather than a call, so it never reached that pattern. The instance type is now the receiver's class, namespace intact (`UI::Widget`).
- **Empty reports from five inspections were not evidence they worked**: they reported nothing on a large project, which turned out to be a clean project rather than a defect. Each of the five now has a minimal case that must fire; `CrystalColonSpacingInspection` had no test at all.

### Changed

- **Stub-index lookups honour configured exclusions**: all 26 call sites use `ProjectAndLibrariesScope` instead of `allScope`, so a directory the user excluded is no longer searched behind their back. Directories the user added to the project keep their highlighting, navigation and inspections unchanged.
- **Method candidates are cached per project and dropped on any PSI change**, removing a repeated uncached StubIndex query from the hot path of both the type-check and argument-count inspections.
- **2026.3 is inside the supported range**: `untilBuild` moves from `262.*` to `263.*`. The pin outlived its reason — it existed because 263 renamed `DapBreakpointsDescription`'s constructor, which 1.2.2 resolves reflectively. Verified Compatible on IU-263.7307.200 and RM-263.7307.205.

## [1.2.2] — 2026-11-13

### Fixed

- **IntelliJ IDEA 2026.3 rejected the plugin as binary incompatible**: 263.7307.200 replaced `DapBreakpointsDescription(sourceBreakpointType, exceptionBreakpointType)` with a three-argument constructor whose extra `functionBreakpointType` is nullable and defaults to `null`, and dropped the two-argument one. Compiling against either signature left the other release line with an `invokespecial` to a constructor that no longer exists — the verifier reported `Method not found` / `Invocation of unresolved constructor`, and a debug session on 2026.3 would have thrown `NoSuchMethodError`. The constructor is now resolved at runtime, so the compiled code references neither signature and 2026.1, 2026.2 and 2026.3 all work from one artifact.
- **RubyMine 2026.2 reported 19 binary-compatibility problems**: 2026.2 moved `intellij.platform.smRunner` out of the core libraries into the bundled `intellij.testRunner.plugin` bundle, so declaring the module alone left the SM test-runner classes (`TestConsoleProperties`, `sm.runner.events.*`, `BaseTestsOutputConsoleView`) unresolved there. That bundle does not exist on 2026.1, where the module still ships in core, so it is declared as an optional dependency with a config file instead of a mandatory one. `verifyPlugin` is now `Compatible` on 2026.1 and 2026.2, IDEA Ultimate and RubyMine both.
- **README stated debugger setup that does not work**: `lldb-dap` is located by a fixed list of directories, not through `PATH`, so the documented "add it to your PATH" advice left the debugger silently disabled. The README now lists the directories the plugin actually checks, plus the two features it had never documented (Implement Members, inlay hints).

### Changed

- **Documentation trimmed to what is maintained**: the unimplemented ECR design sketch and the single-file `decision-log/` were removed; the Code Style decision moved into `ARCHITECTURE.md`'s invariants. The README was rewritten around claims verified against `plugin.xml` and the registering classes, and `TODO.md` dropped three items that had shipped in 1.1.0/1.2.1.

## [1.2.1] — 2026-11-13

### Fixed

- **Release notes and source comments name no third-party project**: the 1.2.1 entries and the explanatory comments that came with them described the real projects the fixes were found in, including file paths. They now state the failing shape in Crystal instead. The internal work-in-progress notes were removed from the repository.
- **RubyMine compatibility (Marketplace verification)**: test-runner classes from `intellij.platform.smRunner` are declared as a plugin dependency (were resolved transitively on IDEA but missing on RubyMine — 14 binary-compatibility problems on RM-262). A residual 19 problems on RM-262 remained in this release and are fixed in 1.2.2.
- **Scheduled-for-removal and deprecated API usages**: run-marker `Info` constructor, `prepareEditorForWrite`, blocking `runReadAction`, legacy `MarkdownParser` entry-point, debugger session APIs, override-only `navigate` delegation.
- **Local verification matrix covers RubyMine**: `verifyPlugin` now checks IU Ultimate + RubyMine release builds, so RubyMine-only breakage can no longer stay green locally.
- **CI keeps verifier reports on every run**: the per-IDE verification reports (same content as the Marketplace verification-results page) are uploaded as an artifact, so a Marketplace failure maps locally without re-running the verifier.
- **Top-level helper no longer shadows a qualified receiver's method**: a `private def assert_compiles(code, *, line)` wrapper in a spec file was matched against `Specs::Methods.assert_compiles code, line: line, preamble: "..."`, reporting `preamble`/`postamble` as unknown named arguments (24 + 15 problems). An ownerless def now only answers unqualified calls in its own file.
- **Regex-literal highlighting no longer freezes on generated route tables** (a generated route table of ~25 KB literals): a fixture is two ~25 KB regex literals, and the annotator ran nine full `findAll` passes over each and emitted one annotation per match (4 199 group matches on a single line), stalling analysis indefinitely. Sub-pattern coloring is now one combined linear scan, and emission is capped at 2 000 annotations per literal — a machine-generated table past that stays plain-highlighted. Covered by a regression test on a 25 KB literal.
- **A brace block on a paren-less call is a block, not a hash argument** (`spawn { }`, `n.times { spawn { } }`): the bare-argument list munched `{ }` as an empty hash literal (and `{ x }` as a tuple literal), so `CrystalEmptyCollection` reported a phantom empty-hash error and the `block` arm never ran. The bare-command rules now defer to `block` when `{` opens the argument position. Covered by parser and inspection regression tests.
- **Macro configuration-block entries are no longer arity-checked against unrelated stdlib methods** (a `properties do line_number 1 end` configuration block): the entry name resolved to `XML::Node#line_number : Int64?` and every property line reported a bogus excess argument. A bare call nested in the block of a macro-driven call is now skipped, since that macro generates the real method from text the entry never matches.
- **A nilable or parenthesised-union type no longer reports a bogus mismatch**: `Tuple(String, String)?` was compared with the `?` still attached to the base, so it never matched `Tuple(String, String)`, and an overload parameter written `(Char | String)` kept its parens and matched no member. Both shapes now reduce to the type they name.
- **A write at the end of a block counts as read by the next iteration**: a tokenizer resets a scratch variable after a `case` inside `run do ... end` (`issue = start_token = nil`), and the next yielded item reads it, so every such reset was reported as a dead store. A write inside a block is now live when the same name is read at or before it in that block. A block that really overwrites a value twice still reports.
- **Deeply nested `do`-blocks parse to the end**: the parser definition capped grammar-kit's recursion level at 200, and since that budget is charged per rule call — every `statement` alternative is a rule of its own — a builder-style file with seven nested `foo.object do` blocks holding `foo.field(...)` calls ran past it and stopped parsing mid-body with `unmatched input`. The rest of the file went unanalysed, which surfaced downstream as phantom argument-count and type errors. The cap is now 10 000 (still far below any runaway parse), and a redundant block arm in the receiver-op rule was removed, cutting about a third of the parse time on such files.
- **A macro interpolation keeps its postfix modifier** (`{{ " : x".id if type }}`): `expression` carries no postfix modifier on its own, so the interpolation rule never matched and the whole macro body stopped at the newline before it — every call inside the macro lost its parse. The rule now accepts an optional modifier before the closing delimiter.
- **A bodyless `self` block parameter parses** (`def initialize(source, &on_call : Call, self ->)`): `self` is a parameter-name keyword and `->` is not, so the generic named parameter alternatives committed on `self` and stranded the arrow, breaking the whole signature. The parameter rule now has an explicit `self ->` arm ahead of the named alternatives.
- **A string continued with a trailing backslash keeps parsing**: JFlex's `.` does not match a line terminator, so the catch-all escape rule could not consume a `\` at the end of a line. The backslash came back as an error token, the literal was split in two, and the enclosing call lost its parse — a multi-line `description "..."` inside a DSL block reported a bogus argument error. String, regex, command and symbol literals now accept a backslash-newline escape.
- **A method name spliced by `&.` parses**: `&.{{ name }}(...)` — a generated visitor guard — put the interpolation after `&.`, and that form goes through the implicit-object-call rule, whose segment list had no `macro_interpolation` arm (only `dot_call_access` did), so the whole enclosing macro method body failed to parse. The segment list now accepts the interpolation, matching the dot-call rule.
- **Heredocs lex as arguments, literals and blocks**: a `<<-TEXT` / `<<~TEXT` body opening in argument position was not recognised as a here-document, so the literal split across lines and the enclosing call lost its parse.
- **`**opts` parses as a bare call argument**: a double-splat on a paren-less call was rejected, breaking the whole statement that contained it.
- **Assignment-style call arguments parse**: an argument written `name: value` in a bare call list is now accepted instead of ending the argument list early.
- **A brace block with a lone expression is a block body**: `foo { bar }` was read as a tuple literal argument, so the block arm never ran and downstream inspections reported phantom type errors.
- **Arguments after a brace block on a dot call are kept**: `receiver.method { ... }, next_argument` dropped everything after the closing brace.
- **An index on a leading-`::` constant parses as a bare argument**: `::Foo[...]` in a paren-less argument position ended the argument list.
- **A qualified constant path no longer swallows its arguments**: arguments following `A::B` were parsed as part of the path instead of as separate call arguments.
- **Tuples are accepted where `Indexable(T)` is expected**: a tuple argument was reported as a type mismatch against an `Indexable(T)` parameter, though every tuple is one.
- **Aliases and qualified receivers resolve**: a type alias in a receiver position and a receiver written with its full namespace now resolve to the methods they name, instead of falling back to a same-named match or to nothing.
- **Qualified receivers match against short owner names**: `A::B#method` is found by a receiver typed `B`, which previously only matched the fully qualified name.
- **Self-referential generics are accepted**: a type whose generic element refers to the enclosing type matched nothing, so every such signature reported a bogus mismatch.
- **Reopening parameter macros are treated per reopening**: each reopening's parameter macro now describes its own constructor instead of matching a sibling reopening's parameters.
- **Macro controls scope variables only when they wrap the body**: a macro control used as a statement no longer hides variables declared after it, which had produced unused-variable false positives.
- **Attribute writes are not unused variables**: an assignment to `@ivar` / `self.attr` was reported as a dead store.
- **A block variable stays readable after reassignment**: reassigning a variable inside a block no longer makes the earlier read look dead.
- **Variables stay alive across blocks that may not run**: a value assigned in a conditional block and read afterwards is no longer reported as unused.
- **Relative and ambiguous parent resolution**: a parent written relative to a nested namespace, and a parent name shared by several types, no longer resolve to the wrong class or report spurious member errors.
- **No same-named method guessing for typed receivers**: on a receiver with a known type, a method not declared on that type is no longer satisfied by an unrelated same-named method elsewhere, which had masked real typos.
- **`def Type.new` reopenings are no longer offered to unrelated constructors**: a custom constructor defined on one type no longer answers `new` calls on another.
- **Generic receivers, DSL setters and spec hooks no longer report argument-count errors**: calls through a generic type parameter, setters generated by a DSL macro, and `before_each`-style spec hooks were arity-checked against the wrong candidate.
- **Every inspection has a description**: each registered inspection now ships an HTML description, so the settings UI no longer shows a missing-description warning.
- **Whole-tree parser sweep harness committed**: a fixture-driven sweep over complete files catches truncated parses that a hand-written snippet misses.

## [1.2.0] — 2026-10-14

### Fixed

- **Named tuple with nullable types as call argument** (`query_all(..., as: {Int64, String?})`): tuple types containing `?`-suffixed members parsed as broken expression fragments (`... expected, got ','`). Covered by regression test.
- **`@[...]` annotations before `def` inside class bodies** (`@[ARTA::Get("")]`): error reported at `@`. Covered by regression test.
- **Nested `%()` literals inside string interpolation** (`%([#{... %(...) ...}])`): inner `%(` lexed as `PERCENT LPAREN`, trailing `#{...}` swallowed into `LINE_COMMENT`. `%`-family rules mirrored into `INTERPOLATION`, nested `#{`, percent state stacked. Covered by lexer regression tests.
- **`::`-rooted namespace paths resolve from root** (`::DB::Database` inside `module DB`): leading `::` no longer resolves to the shadowing local type. Shard sources (`lib/`) are not indexed yet — such targets resolve to null, no false jump. Shard indexing is planned for v1.3.0.

## [1.1.0] — 2026-09-18

### Added

- **Implement Members (Code → Generate)** — new `generation/` package with
  `CrystalImplementMethodsHandler` registered via
  `com.intellij.codeInsight.implementMethod`: discovers unimplemented
  `abstract def` methods across the ancestor chain (superclass + includes,
  nearest-concrete-wins, name + arity identity) and generates stubs raising
  `NotImplementedError` with copied signatures (params, return type, forall).
  Macro-generated names are skipped. Covered by
  `CrystalImplementMembersTest` (11 tests).
- **Inlay Hints (Settings → Editor → Inlay Hints → Crystal)** — new `inlay/`
  package with `CrystalInlayHintsProvider` on the declarative (stateless)
  API: inferred local-variable types render as `: Type` after unannotated
  assignments (`x = 1` → `: Int32`), reusing `CrystalTypeInference`. Skips
  annotated names, `@ivar`s, `Nil`, and nested RHS assignments. Covered by
  `CrystalInlayHintsTest` (11 tests, incl. factory wiring).

### Removed

- **Thin `completion/` delegates** — `LookupBuilders.getParameterSignature` /
  `getReturnType` / `extractParameterName` and
  `RecordCompletion.findRecordDefinition` / `extractRecordFields` forwarded to
  `type/` verbatim with zero outside callers; deleted, internal call sites use
  `CrystalMethodLookup` / `CrystalRecordLookup` / `psi.util` directly.

### Fixed

- **Stub index version 2 → 3 (forces full reindex)** — live indexing could
  fail with `UpToDateStubIndexMismatch: Stub count (7) doesn't match stubbed
  node length (12)` (e.g. `io/delimited.cr`) when the index held stubs built
  by an older parser or from older file bytes. Same-file parsing is
  deterministic (verified: 30/30 identical 12-node parses), so the fix is a
  stub-version bump that discards stale stubs and rebuilds them with the
  current parser. Rule going forward: bump `getStubVersion()` on any
  grammar/lexer change that alters the stub tree shape.
- **Resolve-path freezes on big files** — type inference re-walked the whole
  file for assignments on every (recursive) call, so Ctrl+click on e.g.
  `name.starts_with?` in `path.cr` drowned the IDE in nested file walks
  ("Resolving reference" + memory blowup). Assignments are now indexed once
  per file version (`CrystalAssignmentIndex`, `CachedValuesManager` +
  `MODIFICATION_COUNT`); the same caching was applied to `record` lookup
  (runs on every `.new`) and heredoc end-delimiter search (runs on every
  heredoc start; also fixed: an end delimiter *before* the start no longer
  falsely satisfies the check).
- **Stdlib type completion buried past the lookup cap** — unprioritized type
  lookups drowned among thousands of indexed symbols, so `String`/`Int32`/
  `Nil`/`self` vanished from empty-prefix completion on machines with an
  indexed stdlib while CI (small ambient index) stayed green. Type lookups
  are now explicitly prioritized (stdlib basics 60, project types 55, free
  text 15 — own scope items still win).
- **Go to Definition on calls through ivar-aliased locals** — `name = @name`
  (the `path.cr` shape, `@name` typed by `initialize(@name : String)`) left
  the local untyped, so `name.starts_with?(...)` never resolved and `@name`
  itself had no type either. New `CrystalInstanceVarTypeInference` indexes
  `@`-shorthand parameters and property declarations once per file version
  (qualified `Type#ivar` keys) with `@ivar = expr` assignments as fallback;
  both DOT-call receivers and the expression resolver consult it. Covered by
  inference tests (shorthand param, property, assignment, plain-param guard)
  and resolve tests landing in `string.cr`.

### Changed

- **CI can no longer stay green on broken tests** — `Test` tasks never serve
  results from the build cache (`outputs.cacheIf { false }`: outcomes depend
  on ambient StubIndex slices and the installed toolchain, which the cache
  cannot see), and a new test-count guard step fails the job when fewer than
  500 tests actually ran or any failure/error is present. Covered by
  environment-independent priority regression tests (provider-level priority
  asserts + a synthetic 700-class flooded-index fixture test).
- **Plugin verification pinned to released IDEs** — added the missing
  `pluginVerifier()` dependency (without it `verifyPlugin` fails with
  "executable not found") and pinned `ides.select` to
  `IntellijIdeaUltimate` / `RELEASE` / `sinceBuild 261`. The default
  `recommended()` set also pulls EAP builds (263-EAP), whose platform APIs
  legitimately differ from the release the plugin compiles against
  (`intellijIdea 2026.1.3`) — e.g. the `DapBreakpointsDescription`
  constructor, unresolved on 263-EAP while 261/262 verify Compatible.

## [1.0.1] — 2026-09-17

### Fixed

- **Stdlib-graph CI green on fresh runners** — the `stdlib*` Gradle tasks
  skipped `prepareTestSandbox`, so on runners without a warm build cache the
  IntelliJ test framework booted against an empty plugin sandbox and died
  with `ClassNotFoundException: CrystalFileType` before the first test ran.
  The tasks now depend on `prepareTestSandbox` like the `test` task does.
  Also fixed: IntelliJ Platform Gradle plugin build services break the
  configuration cache, so the stdlib-graph workflow runs with
  `--no-configuration-cache`, and now uploads JUnit/HTML diagnostics on
  failure instead of leaving a truncated console log.

### Changed

- **Docs follow the new package layout** — `README.md` Architecture section
  names the `type/` kernel and `editor/` package; all five mermaid diagrams
  re-rendered (`architecture` now shows the one-way `type/` ← consumers graph
  and the `run/` → `debugger/` service edge; `completion`/`inspections`
  nodes point at `type/` classes; `spec-run` shows the
  `CrystalDebugStateFactory` service; stale warmup node removed from
  `resolution`).

## [1.0.0] — 2026-09-13

### Fixed

- **Lint toolchain fixed and zero-findings** — detekt `2.0.0-alpha.4` →
  `2.0.0-alpha.6`, Gradle wrapper 9.4.1 → 9.6.1, ktlint pinned to 1.8.0
  explicitly in both spotless blocks (was unpinned, drifted between
  machines). All 10 findings fixed by extraction, not suppression:
  non-method DOT-call matchers (`matchFunInLibBody`, `matchMemberInTypeBody`
  + `matchFieldLeaf`, `matchEnumConstantInTypeBody`,
  `matchEnumValueReceiver` + `enumQualifiedName`/`matchQualifiedEnumConstant`)
  moved to file level; `resolveClassMember` fallback extracted to
  `resolveNonMethodMember`; dead `findLibBodyInIndex` stub deleted;
  `crystalUnderscore` → new `CrystalNameUtils`; scan key emission
  (`addSymbol`/`addMethodSymbol`/`addGenKeys`/`directlyInType`/`parseDefSig`)
  → new `CrystalStdlibScanKeys`.
- **Test-suite trim (945 → 958, all green)** — `StdlibGraphToolTest` (1072
  lines, 0 asserts, diagnostic dump) excluded from `test`, stays runnable via
  the manual `stdlibParseErrors`/`stdlibBuildGraph`/`stdlibStructure`/
  `stdlibCheckFile` tasks; `CrystalCrossFileGotoTest` (5),
  `CrystalSyntaxHighlighterFactoryTest` (1), `CrystalNavigationItemTest` (3)
  merged into neighbouring files and deleted; 4 `CrystalProvidersTest` cases
  duplicating the completion pipeline removed (pipeline assertions in
  `CrystalCompletionTypeAnnotationTest` strengthened instead). New coverage
  for previously indirect-only code: `CrystalDotCallReceiverTest` (8),
  `CrystalLocalScopeResolveTest` (5), `CrystalStdlibFileResolveTest` (7),
  `crystalUnderscore` moved to `CrystalPsiUtilsTest` (+4 edge cases), union
  members + depth-budget `inferTypeList` tests (2).
- **Architecture waves 0–3 (all package cycles dead)** — wave 0: 4 unused
  cross-package imports removed. Wave 1: `editor/` (13 files) + rehomed
  `TodoIndexer`→`highlighting`, `TemplateContextType`→`editor`,
  `SpecSourceRootConfigurator`→`project`, `StdlibCacheWarmup`→`sdk`,
  `SingleQuoteStringInspection`→`inspections` (+12 `plugin.xml` FQNs).
  Wave 2: `psi/{references,stdlib,util}` + `navigation/{parameterinfo}`
  (ivar cluster merged into `psi/`; 2 `parameterInfo` FQNs fixed).
  Wave 3: leaf `type/` kernel (inference, resolvers, call-shape model,
  `MethodLookup`, `RecordLookup`, `psi.util.extractParameterName`);
  `completion/` keeps thin delegates; `run↔debugger` via the
  `CrystalDebugStateFactory` application service. Dependency direction is now
  one-way (`type/` ← `completion/`/`inspections`/`psi/`/`navigation/`;
  `psi/` never imports `navigation/`). `ARCHITECTURE.md` module map updated.
- **Docs restructure (no more mixed-genre `docs/specs/`)** — `specs/` holds
  living behavior only (10 specs + `README.md` index); test conventions →
  `docs/TESTING.md` (stale count fixed, suite/golden layout documented); wave
  9/10 → `docs/reports/` marked historical (open-gaps list flagged for
  recheck); code-style decision → `docs/decision-log/`; ECR language tutorial
  deleted (incl. a stray German intro), IDE design sketch preserved in
  `docs/proposals/` as UNIMPLEMENTED; stale implementation plans rewritten to
  pure behavior (string-interpolation matrix, type-inference
  Implemented-vs-roadmap, find-usages split out of block-highlighting,
  hover/completion namespace overlap deduped). `CONTRIBUTING.md` cites tracked
  docs instead of untracked `AGENTS.md`; BNF wave comments point at
  `reports/`; `ARCHITECTURE.md` index updated. BNF change is comment-only —
  generated parser byte-identical.
- **Stdlib parse breaks wave 10 (85 → 2 files, 2172 files)** — macro-heavy
  shapes, all verified legal with crystal 1.21.0: `**`/`<<`/`>>`/`//` in
  string interpolation (xml.cr); macro-split def signatures via
  `method_variant_header` (indexable/mutable.cr `map!`); `do`/`end` +
  keywords + NEWLINE in `{{ }}`/`#{}` (`{{ x.map do ... end.splat }}`,
  `{{ if ... else ... end }}`); heredoc inside `{% %}` as flat tokens
  (`{% raise <<-TXT }}`); escaped `\{%`/`\{{` as body text (big_int.cr,
  llvm.cr, ecr/macros.cr); comma-transparent macro controls in lists
  (`{% begin %} [...] {% end %}`, `yield({...})`); expression-before-tokens
  in `macro_array_tail` (`ENV["B"]`); postfix modifier on multi-assign
  (`a, b = b, a if c`); `{{...}}*` splat params; unclosed-macro fallback
  rule (macro TEXT with `{{...}}` params). Ten regression goldens, all with
  zero `PsiErrorElement`. The two files still reporting are EOF-at-length
  artifacts proven pre-existing on the pre-wave-10 HEAD. Details in `docs/reports/wave-10-grammar.md`.

### Added

- **Test coverage marathon (+281 tests, 717 → 998)** — every previously untested subsystem now has
  fixture or unit tests: Go to Class/Symbol contributors, instance-variable finder and references
  searcher, all four completion providers, run-configuration producer/factories/options round-trip,
  `CrystalRunState` command-line building, DAP debug args and runner routing, folding builder,
  structure view, brace matcher, commenter, code-block support, single-quote inspection, syntax
  highlighter mappings and factory, RegExp host, type-compatibility matrix, SDK detector, stdlib
  resolver/library provider, settings persistence, rename guards, navigation items, file type/icons,
  spec-test locator and line markers, definition finder, structure-view factory, spec command-line
  building, lldb-dap candidate lookup, real `crystal tool format` round-trips, SM console
  properties wiring, and project-generator helpers. Weak tests with zero assertions were
  rewritten with real assertions. (`./gradlew test` runs 906; 92 parser goldens run separately.)
- **Shared `CrystalCommandLine` helper** — argument splitting and `KEY=VALUE` env parsing used by
  run, spec and debug states, extracted from three duplicated inline implementations (no behavior
  change). `CrystalTestRunState.buildCommandLine`, `CrystalDebugAdapterDescriptor.findLldbDapCandidate`
  and `CrystalFormattingService.formatStdin` extracted the same way for testability.
- **CI runs parser goldens as a non-blocking step** — `CrystalParserTest` is excluded from the
  default `./gradlew test` (environment-flaky on JDK 21, see TODO.md) and runs via
  `./gradlew test -PgoldenOnly=true` with `continue-on-error` plus a known-flaky-set warning.

### Fixed

- **RegExp key namespace collision crashed `verifyPlugin`** — six highlighter keys were registered
  under the platform-owned `REGEXP.*` external names with different fallbacks, so whichever side
  initialized second died in `TextAttributesKey.mergeKeys` (order-dependent: green locally, red in
  CI's `buildSearchableOptions`). Keys now live in `CRYSTAL_REGEXP.*` with identical fallbacks,
  plus a reflection-based regression test pinning the `CRYSTAL_` namespace.
- **Plugin renamed to "Fast Crystal"** — the IDE rejects descriptors whose
  `<name>` contains the word "Plugin" ("Invalid plugin descriptor"), so local
  installs from disk failed to load. The `TemplateWordInPluginName` verifier
  mute is removed along with the old name.
- **Removed dead lexer stub builder** — the 286-line `CrystalStubBuilder` and its
  `languageStubDefinition` registration were never invoked by the platform (verified with
  a file-write probe: zero calls during stub indexing; stubs come from `DefaultStubBuilder`).
  Also fixed the stale `CrystalDotCallReference` comment that credited the builder with
  skipping stdlib files.
- **Stale `HighlightErrorFilter` test case** — `def foo(bar,)` parses cleanly (trailing commas are
  legal per the `TrailingCommas` golden), so the unhandled-error test asserted on zero error
  elements. Switched to `def foo(,)`, which genuinely produces one `PsiErrorElement` passing
  through the filter. The filter itself was innocent.
- **`findSpecName` never found spec names** — strings parse as `STRING_EXPRESSION` composites, never
  as bare `STRING_LITERAL` siblings, so single-spec configs were always named `spec: line N` instead
  of `spec: <name>`. Now resolves via `CrystalStringExpression`.
- **`workingDirectory` fallback was dead** — the `project.basePath` fallback never fired because the
  stored default is `""`, not null. Blank is now treated as unset.
- **`CrystalTestLocator` threw on out-of-range lines** — `getLineStartOffset(line - 1)` is now clamped
  to the document instead of throwing.
- **`CrystalNamesValidator` accepted invalid names** — setter `=` suffix was rejected while interior
  `?`/`!` (e.g. `a?b`, `@foo?`) was accepted. Now a single trailing `?`/`!`/`=` is allowed, interior
  markers are not.
- **`isUnderContentRoot` compares on directory boundaries** — `/proj-other/spec` is no longer
  misdetected as living under the `/proj` content root (plain `startsWith` matched the prefix),
  which would have made the spec-root configurator register a folder outside the module.
- **`CrystalInstanceVarFinder` missed assignments and property declarations** — `@x = 1` parses as
  `ASSIGNMENT > INSTANCE_VAR_ACCESS` (the leaf check never fired) and `@size : Int32` parses as
  `PROPERTY_DECLARATION > INSTANCE_VAR_ACCESS` (the direct-token lookup missed). Both now recognized,
  so Go to Definition on `@name` resolves again.

### Changed

- **Replace deprecated `DefaultLiveTemplatesProvider`** — replaced the deprecated `DefaultLiveTemplatesProvider` class-based implementation with the declarative `<defaultLiveTemplates file="..."/>` extension point, aligning with current IntelliJ Platform API conventions.
- **Replace deprecated `supportsPossessiveQuantifiers()`** — updated `CrystalRegExpLanguageHost` to use the new `supportsPossessiveQuantifiers(RegExpElement)` overload, replacing the deprecated no-args version.
- **Replace deprecated `FileChooserDescriptorFactory.createSingleFileDescriptor()`** — migrated to `singleFile()` and `singleFile().withExtensionFilter()` across settings, project wizard, and run configuration.
- **Replace deprecated `addBrowseFolderListener(title, desc, project, descriptor)`** — migrated to `TextBrowseFolderListener(descriptor.withTitle(...).withDescription(...), project)` pattern.
- **Replace deprecated `ReadAction.run()`** — migrated to `ReadAction.runBlocking()` in Find Usages handler.
- **Replace deprecated `GeneratorPeerImpl.getComponent()`** — moved panel construction logic into `getComponent(TextFieldWithBrowseButton, Runnable)`.
- **Remove code style settings page** — `crystal tool format` is the canonical Crystal formatter with zero configurable options; a Code Style page with inert settings would mislead users. Removed the `langCodeStyleSettingsProvider` EP registration, `CrystalCodeStyleSettingsProvider`, and all associated tests and specs. The `CrystalFormattingService` (Ctrl+Alt+L → `crystal tool format`) remains unchanged.

### Fixed

- **Go to Definition / Completion broke for the entire standard library** — `additionalLibraryRootsProvider` (which loads the Crystal stdlib as an indexed `SyntheticLibrary` so stdlib PSI/types resolve and navigation works) had been disabled to stop an infinite workspace-model save loop. The loop was caused by `CrystalStdlibLibraryProvider.isCrystalProject()` reading the workspace model (`ModuleManager`/`ModuleRootManager`) from inside `getAdditionalProjectLibraries`, which the platform invokes under the write-intent lock — re-entering the model caused the loop. The provider now detects Crystal projects with model-free checks only (`shard.yml` / a `.cr` child in the project base path) and returns a stable, correctly `equals`/`hashCode`-ed `SyntheticLibrary`, so stdlib navigation is restored without the loop.
- **Stdlib Go to Definition landed on whitespace / unresolved for indented and nested definitions** — the bounded stdlib text-scan (`buildStdlibData`) recorded each definition's offset at the *whole-match* start (the leading whitespace of the line, because the regex begins with `^\s*`) instead of the *name identifier* start, so `materialize` (`findElementAt`) returned a `PsiWhiteSpaceImpl` (or a keyword) rather than the definition. It also keyed nested types wrong: `struct Info` inside `class File` was stored as `Info::Info` instead of `File::Info`, so qualified navigation (`File::Info`, `File::Type`, …) missed entirely. Offsets now use the captured name group's start, and the namespace stack stores full qualified names (`File::Info`), so `File::Info` resolves to `struct Info` in `file/info.cr` and indented methods/enums/structs resolve to their real definition.
- **Stdlib background cache crashed / blocked the IDE** — the stdlib symbol cache is built by walking all ~2154 stdlib files and parsing each one. `buildStdlibData` now wraps each file's `PsiManager.findFile` + PSI walk in its own short `ReadAction`, so it never holds a multi-minute read lock (which previously starved indexer writes and hung the IDE on the first Ctrl+Click). The background warmup (`CrystalStdlibCacheWarmup`) now runs on a dedicated low-priority daemon thread so it never freezes the UI.
- **False "Unterminated char literal" on `'-'` / `'0'` inside string interpolation** — the lexer's interpolation/macro-interpolation/macro-control states did not recognize `CHAR_LITERAL`, so valid char literals inside `"...#{...}"` were emitted as `BAD_CHARACTER` and flagged by `CrystalSingleQuoteStringInspection`. Added `CHAR_LITERAL` recognition to all three interpolation states.
- **Parse errors on `case result = ... in ...`** — Crystal's pattern-matching `case <expr> in <pattern>` syntax (with an assignment in the case head) was not accepted. `case_statement` now accepts `[assignment | expression]` as the head, matching `case x = compute in Tuple(Int32, Bool)`.
- **Find Usages / Go to Definition for project constants** — `DEFAULT_CREATE_PERMISSIONS`, `Math::PI`, etc. were not valid Find Usages targets and could not be navigated to. `CrystalConstantAssignment` is now a `CrystalNamedElement` backed by a `CrystalConstantAssignmentStub`, indexed via a new `CrystalConstantIndex`, and resolved by `CrystalReference` + the stdlib cache. (Stdlib constants continue to resolve via the bounded stdlib cache; project constants resolve via the index.)
- **Go to Definition for instance calls on an untyped receiver** — `rule.auto_fixable?` (where `rule` is an untyped parameter) now navigates to the project method definition. `CrystalDotCallReference` falls back to a project-scoped name-only lookup (via `CrystalMethodIndex`, which contains only project methods since stdlib files are not stubbed) when the receiver type is unknown. This enables local navigation without the cross-project/stdlib false positives the strict design otherwise forbids.
- **Block parameter rename/reference resolution** — block parameters (e.g. `|ola|` in `each do |ola| ... end`) are now resolved as references, so Rename (from definition or usage site), Go to Definition, and Find Usages work and stay in sync across the block body. Previously they were only highlighted (Annotator) and suggested (Completion) but had no reference link, so renaming one occurrence did not rename the other. Fixed by teaching `CrystalReference.resolveLocal()` to check `CrystalBlock.parameterList`, mirroring the existing method/macro parameter resolution.

- **Instance/class variable `@` completion** — typing `@` (or `@@`) inside a method now suggests all instance (`@name`) and class (`@@name`) variables of the enclosing class, and the auto-popup appears as the sigil is typed. Previously a bare `@`/`@@` produced no suggestions because the lexer emits a standalone `AT` token and the default prefix matcher ignored the sigil; variables defined in a different method (e.g. `initialize`) were also missing because collection was limited to the current method. Fixed by a sigil-aware prefix matcher, file-level class variable collection (walks all file children including raw `INSTANCE_VAR`/`CLASS_VAR` tokens from error-recovery parse states), nested-class isolation, and auto-popup triggering via `TypedHandlerDelegate.checkAutoPopup`.

- **Stdlib constant navigation (uppercase / non-home-file)** — `DEFAULT_CREATE_PERMISSIONS` and `Math::PI` now resolve into the stdlib. The bounded stdlib fallback scan was previously gated to lowercase method names only, so constants (which have no canonical home file, e.g. `DEFAULT_CREATE_PERMISSIONS` lives in `file.cr`; or live in a subdirectory, e.g. `Math::PI` in `math/math.cr`) were skipped. The fallback now runs for any precise per-file miss.

- **Argument-count inspection for bare commands** — `greet "Hans"` (bare command call) now triggers the missing-required-argument check. Bare commands (`CrystalBareCommandExpression`) were not dispatched to the inspection, so required-argument errors on bare calls were silently missed.

- **Stdlib type aliases resolve even when their file has a localized parse error** — `Bytes` (alias of `Slice(UInt8)` in `slice.cr`) and similar aliases/enums/classes now navigate correctly. Previously a single unsupported construct elsewhere in a large stdlib file (e.g. `raise Foo` as a `||` operand, which the grammar cannot represent without risking an exponential backtracking freeze) cascaded into a parse error that hid every definition after it, so the alias node was never produced. `buildStdlibData` now runs a tolerant text-based pass over each stdlib file's raw text, discovering top-level `alias`/`class`/`struct`/`module`/`enum`/`lib`/SCREAMING_SNAKE constant definitions and mapping them to the PSI leaf at that offset. This fills only the keys the PSI walk missed, never overriding a correctly-parsed result.

- **`require "..."` navigation** — Ctrl+Click / Ctrl+B on a `require` path now jumps to the target `.cr` file. Resolution mirrors Crystal's require expansion: relative requires (`require "./foo"`, `require "../x/y"`) resolve against the requiring file's directory; bare requires (`require "json"`, `require "compiler/crystal/syntax"`) are searched in the project's own `src/` and root, then installed shards (`lib/<shard>/src`, handling both `src/<rest>.cr` and `src/<shard>/<rest>.cr` layouts), then the Crystal standard library. Candidates tried per base are `p.cr`, `p/index.cr`, and `p/<last-segment>.cr`.

- **Return-type annotation navigation** — the type in a method's return annotation (`def foo : String`) is now a navigable reference (clicking `String` jumps to the `String` class; `def foo : Bytes` jumps to the `Bytes` alias). Previously the type-path reference was suppressed whenever the type_path's grandparent was a named definition (e.g. the enclosing `def`), which incorrectly hid return-type and supertype-clause types. Only the definition's own name (parent is a `CrystalNamedElement`, e.g. `class Foo`, `alias Bytes`) is still suppressed to avoid self-references.

- **Whole-stdlib parse coverage** — reduced parse errors across the full Crystal standard library (2154 files) from ~509 to ~226 files by closing the following grammar gaps:
  - **C-binding `lib` blocks** — untyped C-function parameters (`fun strerror_r(Int, Char*, SizeT)`), string external aliases (`fun ceil_f32 = "llvm.ceil.f32"(...)`), and C type aliases (`type DIR = Void`) now parse.
  - **C function-pointer aliases** — `alias Handler = WCHAR*, WCHAR*, UInt -> Int` (multiple types plus an arrow return) now parse.
  - **`record` definitions** — `record X, a, b do ... end` (block body) and `private record ...` / `private enum ...` / `protected getter ...` (visibility modifiers) now parse.
  - **Property macros** — `getter`/`setter`/`property` and their `?`/`!`/`class_*` variants (e.g. `getter host : Type = default`, `protected getter cache : Hash(...)`) now parse as a dedicated `property_macro` rule instead of bare command calls. Instance-variable Go to Definition was updated to recognize `CrystalPropertyMacro` so `@name` still resolves to a `getter name` declaration.
  - **Proc/function types** — `(Int32 -> Void)` in parameter and return positions parse via the existing `type_reference ::= type_union [ARROW type_union]` rule (the redundant `proc_type` rule was removed).
  - **Multi-alternative unions** — `alias X = A | B | C | D` in parameters/struct members no longer exhaust GrammarKit's fixed `MAX_RECURSION_LEVEL`, by making `type_union` a flat `type_union_member` chain (constant recursion depth) while keeping tuple/named-tuple shapes via the full `type_reference`.
  - **Chained and conditional assignments** — `a = b = c`, `return unless last = other.value.@tail`, and `x = &.as(IO)` (shorthand block with a type-cast argument) now parse.
  - **Type-cast shorthands** — `.as(T)` / `.as?(T)` / `.is_a?(T)` accept a *type* argument (e.g. `.as(self*)`, `.as(self*?)`), so pointer types like `self*` parse; `SELF STAR` is accepted as a type.
  - **Setter via macro interpolation** — `def {{name}}=(value)` (macro-generated setter name) and single-line `def` without an explicit `end` (valid only inside macro bodies) now parse by making the method body optional.
  - **Symbols with `?`/`!`/`[]`/`()`** — `:pos=`, `:closed?`, `:[]`, `:()` now lex as `SYMBOL`.

- **Misc parse coverage (stdlib sweep)** — closed the remaining high-frequency parse gaps, taking whole-stdlib files-with-errors from ~226 down to ~138:
  - **`record` with `do` body / nested `def`** — `record X, a : T do ... end` now parses (the `do` block and any `def`/`macro` inside it were previously unparsed). `record` with no body (`record RecursiveDirectories`) still parses.
  - **`def`/`macro` as a statement** — a `def`/`macro` inside a `do` block, `record` body, or other statement position now parses (previously only top-level/class-member `def` was accepted).
  - **Multi-value `return`/`break`/`next` and multi-arg `yield`** — `return a, b`, `break x, y`, `yield a, b, c` now parse (tuple-style returns / multiple yield args).
  - **`property`/`getter`/`setter` with keyword or parenthesized names** — `property next : T` (`next` is a reserved word used as a property name in the stdlib) and `getter(event_loop : T) do ... end` (name wrapped in parens) now parse.
  - **Shorthand blocks with args/operators** — `&.method { |x| ... }` (shorthand block taking a block) and `&.=== '0'` / `&.unsafe_each { ... }` (operator/regular method shorthand) now parse, fixing many `each`/`map`/`synchronize` call sites.
  - **`Type.new` type-as-receiver** — `Hash(K, V).new`, `Pointer(T*).malloc`, `Container(U).new`, `Pair(B, A).new` now parse. New `type_receiver_expression` rule (`type_path type_arguments &DOT`) lets a generic type be a method-call receiver; the `&DOT` lookahead keeps an ordinary call `Foo(x)` from being misread as a type.
  - **`fun name = external(params)`** — C-binding `fun set_dll = LLVMSetDLL(global : ValueRef, x : Int32)` already parsed correctly inside `lib` (confirmed); no grammar change needed.
  - **Leading-`::` namespace values in bare named arguments** — `getsockopt optname, 0, level: ::Socket::Protocol::TCP` (socket.cr) now parses. The bare-expression tower has no leading-`::` primary, so a new `named_bare_value ::= namespace_access bare_postfix_op* | bare_expression` alternative accepts it after the `name COLON` anchor (the anchor makes stealing `CONSTANT::...` tails impossible — verified: `NamespaceAccess::Inner.inner_method`, `IO::Memory.new`, `"#{Foo::Bar.method}"` keep their expression shape; a positional alternative was tried first and regressed all three). Chains ride `bare_postfix_op*` (flat `NAMESPACE_ACCESS` siblings, same as expression context). New `BareNamespaceValue` golden test; whole-stdlib currently 118 files / 134 errors across 2172 files.
  - **`record` without `do` no longer eats the enclosing definition's `end`** — `record EndOfRequest` inside `module HTTP` consumed the module's `end` (the DO-less `class_body END` alternative matched an empty body + outer `end`), breaking all of http/common.cr past that point. The body now requires `DO` (verified with the real compiler: a DO-less indented `def` after a record is a separate top-level method — `R.new(5).foo` fails with "undefined method 'foo' for R"). Extended `RecordWithDoBlock` golden.
  - **Keywords as names** — keyword call labels (`for: STDIN` — process.cr), `of`/`for` as parameter names (`def self.map(values, of = nil, &)`, `def f(for dst_io : IO)`), `of` as a local/condition target (`if of = node.of`), and `|when|` block params now parse. `named_argument` and `parameter` (via new `param_name`) accept `keyword_as_record_field`; `variable`/`variable_reference` accept `OF`/`WHEN`. A `!WHEN` guard on `statement` keeps `variable_reference`'s new `WHEN` from swallowing the next `when` clause (`when 0 then @x` broke with `got 'then'`). New `KeywordAsName` golden test.
  - **Operator and special method names** — `def !~` (object.cr), ``def ` `` backtick name (process.cr, via `afterDef` lexer state mirroring the `def %` rule), `def annotation` (annotatable.cr, added to `keyword_as_method`), and wrapping `def &{{op.id}}` (primitives.cr, `AMPERSAND macro_interpolation` + `operator_method_name` before `keyword_as_method` in `method_name` per the PEG longer-first rule — bare `&` matched first and left `{{...}}` dangling). New `OperatorMethodNames` golden test.
  - **Shorthand `&.` with keyword methods** — `a.try(&.def)`, `list.map(&.def)`, `try(&.when)`, `try(&.annotation(x))` now parse (`implicit_object_call` uses the full `keyword_as_method` set instead of the old ad-hoc list; verified `foo .{{x}}`/`foo(&.{{x}})` are real syntax errors, so `macro_interpolation` was deliberately dropped from the name set — it had let the bare tower steal `{{a}}.{{b}}` chains). New `ShorthandKeywordMethods` golden.
  - **`union`/`type` as identifiers** — `union.union_types`, bare `union patterns` call, `type` as a local now parse (`UNION`/`TYPE` in `variable`/`variable_reference` + `UNION` as a bare-command callee; single tokens, fail fast elsewhere). New `UnionTypeAsIdentifier` golden.
  - **`include`/`extend` inside `lib`** — `include NodeCommon` in `lib LibXML2` structs now parses (`include_statement | extend_statement` in `lib_member`; distinct leading tokens, no order hazard). New `LibIncludeExtend` golden.
  - **Macro-generated members** — `{{ name.id.upcase }} = {{ i }}` enum members (`enum_constant` accepts `macro_interpolation`) and `fun {{ "foo".id }}(...)` names (`interpolated_name` may start with interpolation; `top_level_fun` uses it; lib `fun` already did). Both verified legal only in macro context — the grammar accepts the union. New `MacroGeneratedMembers` golden.
  - **`{% for a, b in ... %}` multi-target loops + clause bodies** — `for_statement` takes `(COMMA IDENTIFIER)*` and a `for_body` (`statement_list | (when_clause | in_clause | macro_control)+`) so `{% for %}`-generated `in`/`when` branches (token.cr, tracing.cr) parse. New `MacroForMultiTarget` golden.
  - **`@{{ivar}}` / `other.@{{ivar}}`** — new `DOT AT macro_interpolation` alternative in `dot_call_access` (struct.cr; verified `a.@b = 1`/`a.@b(1)` are syntax errors, so no ASSIGN/args tail there). New `IvarInterpolationAccess` golden.
  - **Macro-suffixed method segments** — `LibLLVM.build_{{name}}2(...)` via `interpolated_method_segment` (first in the DOT name set, longer than bare IDENTIFIER). New `InterpolatedMethodSegment` golden.
  - **`return`/`break`/`next` with assignment values** — `return @last = make_fun(...)` (call.cr): the value position tries `assignment` before `expression` in all six statement/expression forms (fails fast without `=`, no shape change). New `ReturnAssignValue` golden.
  - **`!`/`!!` on comparison RHS** — `!!a != !!b`, `a == !b` (restrictions.cr): comparison RHS reaches `not_expression` instead of `range_expression` (both towers; verified no golden shape change — `!=`/`==` RHS with leading `!` previously dangled). New `NotComparisonRhs` golden.
  - **Chained DOT-call assignment** — `point.x_ptr.value = 5.0` via a greedy first alternative in `assignment` (`assignable_head` = receiver + ONE no-args DOT segment + explicit DOT + name + rest + value; plain `a.b = v` keeps its shape through the old alternative — verified by probes). New `ChainedDotAssign` golden.
  - **`rescue` modifier in parens** — `(Process.run(...) rescue nil)` (link.cr): `grouped_expression` takes an optional `RESCUE expression` (narrower than full `postfix_modifier` so `(x) if y` keeps its shape). New `GroupedRescueModifier` golden.
  - **Static/named type indexes** — `UInt8[16]`, `UInt8[LibC::MAX_PATH]`, `NamedTuple(time: Time)` as types via `type_index_args`/`type_index_arg` (`INTEGER | CONSTANT !DOUBLE_COLON | type_reference`; single bare CONSTANT keeps the old raw shape — `Char[SS_SIZE]` golden preserved). New `TypeIndexArgs` golden.
  - **Index misc shapes** — `[] of Int32, T ->` two-type proc arrays stay open (documented gap); `1f32` suffix floats lex as FLOAT_LITERAL (`{DEC_INT} "f" (32|64)`); `$GLOBAL` lexes in INTERPOLATION; `{{ {a: 1} }}`, `{{ (t = 1) ? t : 2 }}`, `{{ list.empty? }}`, `{% x = s.gsub(/a/, "b") %}` need `=`/`{`/`}`/`{{`/`{%`/`^`/`~` tokens in MACRO_INTERPOLATION (added; `<=`-style `{{ @type <= T }}` stays open — needs LTE/GTE tokens). New `IndexMiscShapes` + `MacroInterpTokens` goldens.
  - **`responds_to?` as a plain callee** — `responds_to?(:infinite?)` via RESPONDS_TO in both call-expression callee sets. New `RespondsToCall` golden.
  - **`getter(:sym)` symbol args** — `getter(:break) { ... }` (ast.cr): `SYMBOL_LITERAL` in `bare_property_arg`.
  - **Known open gaps (verified legal, need deeper work)** — named args in index (`a[0, foo: 1]`), ternary in index (`a[b ? c : d]` — `range_expression` commits on `b`), space-call paren-first (`foo (1), 2`), bare-in-bare first arg (`exec new_request method, ...`), `union`-call with dot args, `case` without `when` over macro branches, `{% for %}` directly in case (illegal bare form vs legal `{% begin %}`-wrapped form).
  - Whole-stdlib: 118 files / 134 errors → 85 files / 95 errors across 2172 files.



- **External `lib` definitions navigate** — `LibC` (and other `lib LibC` declarations) now resolve to the external-lib definition, captured by the tolerant stdlib text scan (the `lib` keyword is included alongside `class`/`struct`/`module`/`enum`).

- **Instance-variable resolution to getter/setter/property macros** — `@name` now navigates to `getter name : String` (and `setter`/`property`). The instance-var finder only recognized parenthesized method calls, not bare commands, so macro declarations were missed.

- **Stdlib parse errors on `record` macros, `lib` constants, `{% ... %}` as RHS, and `::`-qualified calls** — these previously produced top-level parse failures that emptied the file's StubIndex and broke every definition inside. `record Name(T), field : Type = default` is now parsed as a `record_definition` (so `array.cr`, `hash.cr`, `string.cr`, etc. parse cleanly); `lib LibC` blocks now accept `CONSTANT = value` constant assignments and `CONSTANT`-named fields; `{% if ... %}` / `{% ... %}` are now valid expression-level (constant/assignment RHS) constructs; `type_reference` array sizes now accept `CONSTANT` (e.g. `Char[TLS_SIZE]`); and `::method(...)` / `::method arg` (`::`-prefixed method calls and bare commands) are now accepted. The existing `record` features (constructor arg-count/type checks, `new` completion, parameter info, Go-to-`new`, `.new` reference, and documentation) were re-routed to read fields from the new `CrystalRecordDefinition` PSI.

- **Union & receiver type inference** — `CrystalTypeInference.inferType` now returns the full union annotation (`Int32 | Nil`) instead of only the first member, via a new `inferTypeList` that returns every candidate type (union members and receiver-derived types). `CrystalDotCallReference`, `CrystalCompletionContributor`, `CrystalExpressionTypeResolver`, and `CrystalDocumentationProvider` now resolve across all union member types, so a union-typed receiver (`x : Apfel | Banane`) resolves `x.foo` to the method on each member rather than just the first. Receiver-method chains (`x = obj.foo`) propagate the inferred receiver type into the method-return lookup.

- **Stale stdlib PSI no longer crashes Go to Definition** — when the shared project reparses a stdlib file, cached stdlib PSI can become a detached cross-provider element that throws `PsiInvalidElementAccessException` on access. `resolveStdlibSymbol` / `resolveStdlibMethod` and the `CrystalClassIndex` / method / constant lookups now detect and drop such unusable elements and re-resolve a live one (rebuilding the bounded stdlib scan at most once per project), instead of returning a broken element.

- **Namespaced stdlib class navigation** — `Crystal::ASTNode`, `IO::FileDescriptor`, `Crystal::System::Dir`, and other qualified stdlib classes now resolve. The bounded stdlib scan previously keyed classes only by simple name, so any `A::B` reference missed. It now keys classes by full qualified name, and the DOT-call reference prefers the qualified name when resolving a `Receiver.method` call so nested classes land in the right file.

- **Stdlib enum-constant navigation** — `File::MatchOptions::DotFiles` / `DotFiles` now resolve to the enum member definition in `file.cr`. Enum constants (`CrystalEnumConstant`) are collected during the stdlib scan and keyed by simple and full qualified name.

- **Wrong-file navigation for bare method calls** — a bare `exists?` call inside `class File` now navigates to `File.exists?` (`file.cr:233`) instead of `Dir.exists?` (`dir.cr:254`). `CrystalReference.resolve()` now prefers, for bare method-call references whose project index misses, the stdlib method defined on the call site's enclosing class.

 - **Wrong-file navigation for namespace-receiver calls** — `Crystal::System::Dir.info` and `Crystal::System::File.exists?` now navigate to the platform implementation (`crystal/system/unix/dir.cr`, `crystal/system/unix/file.cr`) instead of a same-named simple class. `resolveStdlibMethod` now accepts a fully-qualified receiver class and consults the bounded stdlib scan's `Class#method` keys as a fallback so subfile-defined nested-class methods resolve.

 - **Parse error on `def %(other)` (modulo operator)** — `%` immediately after `def`/`macro` is the modulo operator, not a percent literal. The lexer now uses an `afterDef` state flag (with `yypushback(1)`) to return `PERCENT` in that position, so `def %(other)` and similar operator definitions parse instead of failing and emptying the file's navigation index (e.g. `float.cr`).

 - **`out` parameter / argument modifier** — `def foo(out @x : Int32)` and lib calls like `LibGMP.mpf_init(out @mpf)` now parse. `out` was added to `param_prefix` and to `argument` / `bare_argument` (accepting both `out name` and `out @instance_var`).

 - **Annotation navigation (`@[Deprecated]`, `@[Flags]`, `@[Link]`)** — annotation definitions are now collected by the stdlib symbol scan (and the tolerant text scan), so Ctrl+Click on `@[Flags]` / `@[Deprecated]` / `@[Link]` jumps to the annotation definition in `annotations.cr` instead of resolving to `null` or a coincidental same-named class/enum.

 - **Kernel builtin navigation (`raise`, etc.) jumps to the wrong file** — `raise` (and other top-level kernel methods) now resolve to their canonical definition (e.g. `raise.cr`) instead of the first scanned private `def raise` (e.g. `csv/lexer.cr:148`). The stdlib scan prefers top-level definitions for bare method names, and the tolerant text scan captures column-0 `def` builtins even when their file has an unrelated parse error.

 - **Every segment of a qualified type path is now navigable (`IO::Class::FileDescriptor`)** — `CrystalTypePathMixin` now emits one reference per `::` segment, each keyed by its cumulative qualified name (`IO`, `IO::Class`, `IO::Class::FileDescriptor`) and resolved independently, so Ctrl+Click on any segment jumps to the right definition. (Previously only the first segment was navigable.)

  - **Qualified method definitions and `!`/`?` method-name suffixes now parse** — `def Float64.new!`, `def Foo.bar?`, `def Int32.+(other)`, and similar definitions previously failed to parse (the grammar only allowed `def self.method`), which both produced parse errors and left those methods unindexed for navigation. `method_name` now accepts `type_path DOT ...` receivers and `!`/`?` suffixes, fixing `float.cr` (`def Float64.new!`, `def Float64.new!(value) : Float64`) and many other stdlib files.

  - **`def Type.name(params) : ReturnType` with parens + return type now parses** — follow-up to the qualified-definitions fix above: `def Float64.new!(value) : Float64` still errored (`got ':'`). Root cause was PEG shadowing inside `method_name`: the bare `CONSTANT` alternative matched `Float64` before the longer `type_path DOT ...` alternative was tried, so the definition parsed as a method named `Float64` with `.new!(value)` swallowed as an implicit-object-call body, and the trailing ` : Float64` return annotation had nowhere to attach. The `type_path DOT ...` alternative now precedes bare `CONSTANT` (longer match first, per the PEG rule). `float.cr` went from 1 parse error to 0. New parser test `TypeReceiverDef` (type receivers, qualified `Foo::Bar`, bare uppercase `def Foo`, `def self.qux`).

  - **Index stall fixed: ternary expressions no longer parse exponentially** — the 95-99% "Analyzing project" hang is gone at its root. `expression`/`bare_expression` each had three alternatives sharing one prefix (`or_expression [QUESTION [expression COLON expression]]`), so every expression node was parsed up to 3× (O(3^depth) on nesting). A 2.5KB file nesting a hash in a `do` block in a hash took 191s to parse, and the project index around it 709s; the same file now parses in 94ms. Single-alternative rules with an optional ternary tail; all 91 parser goldens unchanged (tree shape preserved).

  - **StackOverflowError in BackgroundHighlighter fixed (infinite type-inference recursion)** — opening `printer.cr` (and any file with a self-referential assignment like `x = x.to_s`) killed the highlighter/EDT with `resolveType → inferTypeList → inferFromAssignmentList → inferTypeFromExpressionList → resolveType → …`. The `depth` budget in `inferTypeList` never accumulated because every `resolveType` bridge call restarted at depth 0. `CrystalExpressionTypeResolver.resolveType` now carries a ThreadLocal recursion budget (bails to `null` past 16 levels); self/mutually-referential variables simply infer as unknown. Regression tests `testSelfReferentialAssignmentTerminates` / `testMutuallyReferentialAssignmentsTerminate`.

 - **`type_path` call expressions now parse (`float.cr:179`)** — `Float::Printer::Hexfile(self, UInt32).to_f(str) { nil }` (a `::`-qualified call with arguments) previously errored with `got '('`. `method_call_expression` now accepts a `type_path` receiver with call args and an optional block.

  - **Stdlib reference resolution no longer freezes the IDE on every keypress** — the stdlib symbol cache previously PSI-parsed all ~2154 stdlib files (≈71s) into a `PsiElement` map and cached those elements. On any reparse the cached elements went stale, forcing a 71s rebuild that surfaced as a long "Resolving reference" window on every keystroke. The cache now performs a **text-based scan** (regex over raw file text, no PSI parse — sub-second) storing stable `(relativePath, offset)` locations; the `PsiElement` is materialized fresh from the current VFS on each resolve, so it can never go stale and the rebuild disappears (first scan ≈0.9s, cached resolves ≈14ms).

  - **Stdlib symbol table keys methods under their enclosing class (and expands `getter`/`setter`/`property`)** — a text-scan bug popped the namespace stack on *every* `end` (including method bodies), so any method defined after the first `def` in a class (e.g. `String#upcase`, `Array#size`) was attributed to the wrong or no namespace and could not be resolved. The scan now tracks open/close *kinds*, popping the namespace only on a type-def's closing `end`/`}`. It also expands `getter`/`setter`/`property` macro calls into their generated reader/writer method names, so `Array#size`, `Hash#keys`, etc. resolve. Whole-stdlib dot-call resolution rose from 81% to 83% (actionable unresolved dropped 13%→11%; symbol table 21.5k→24.7k entries).

  - **Go to Definition for `self` and literal/expression dot-call receivers** — `self.method` (both instance and class methods) and literal/expression receivers (`"x".upcase`, `[1,2,3].size`, `{}.keys`) now resolve via `CrystalDotCallReference.findReceiver`. It recognizes the `self` keyword (resolving to the enclosing type) and infers the receiver type for literals/expressions via `CrystalExpressionTypeResolver`, stripping generics (`Array(Int32)` → `Array`) so the class name matches the symbol-table key.

  - **Stdlib parse-health massively improved (825 → 509 files with errors; 1683 → 598 errors)** — a batch of grammar fixes closed the dominant parse-error clusters in the standard library so Go to Definition/completion work across far more system files (especially C-binding `lib` blocks). Changes:
    - `lib` external functions (`fun`) now accept annotation usage (`@[ReturnsTwice] fun`), stdcall name decoration (`fun MessageBox@16`), aliasing (`fun chown = __posix_chown(...)`), keyword names (`fun select(...)`), PascalCase/CONSTANT names (`fun LocalFree(...)`), and macro-interpolated names/aliases (`fun initialize_{{name}}_target_info = LLVMInitialize{{target.id}}TargetInfo`).
    - `{% ... %}` macro-control and `{{ ... }}` interpolation are now valid inside `lib` blocks and as `fun`/type names.
    - Command syntax (`foo a, b`) is now accepted as a general expression (was statement-only), fixing `reader = check_char reader, char` and thousands of similar calls inside assignments/arguments.
    - `dot_call_access` now allows `.@ivar` / `.@@cvar` instance/class-variable access.
    - Type names (class/module/struct/enum/alias/record) accept macro-interpolated segments (`module {{mod.id}}`).
    - All compound assignment operators (`||=`, `&&=`, `^=`, `**=`, `//=`, `<<=`, `>>=`, `%=`, `&=`, `|=`) are now parsed.
    - `delegate` and other macro-generated members remain partially unsupported (lexical edge cases around backtick `||` and symbol `=` suffixes); tracked as known residual gaps.

  - **New whole-stdlib structure extractor (`testBuildStructureJson`)** — emits `stdlib-graph/structure.json`: a per-file map of every type (class/module/struct/enum/lib/alias/record/annotation), method (`def`/`fun`) with its owning type, and call site with resolution against the stdlib symbol table. Call status is `resolved` / `unresolved` / `na` (macro-generated noise). Parse errors per file are merged in from `parse_errors.tsv`. Companion summary in `structure_summary.txt`. Across all 2154 files it reports 6909 types, 22093 methods, 101827 calls (86% resolved). This gives a browsable, file-by-file view of which object/method is defined where and where each call resolves.

## [0.1.17] — 2026-07-05

### Enhancements

- **Keyword block highlighting** — cursor on `if`, `else`, `elsif`, `end`, `begin`, `rescue`, `ensure`, `case`, `when`, `def`, `class`, `module`, etc. now highlights all related structural keywords of the enclosing block (e.g. `if`/`elsif`/`else`/`end`). Uses IntelliJ's `CodeBlockSupportHandler` extension point with `AbstractCodeBlockSupportHandler` and a declarative TokenSet-based tree structure for reliable multi-marker highlighting.
- **Variable hover type info** — hovering over a variable (definition or usage) now shows the inferred type in a two-line popup: `String (Variable)` / `my_variable`. Works for local variables, instance variables (`@var`), and in method arguments (`puts x`, `foo(x)`). Uses `CrystalTypeInference` for type resolution.
- **Numeric type linking** — integer types (`Int32`, `Int8`, `UInt64`, etc.) and float types (`Float32`, `Float64`) are now linked to their parent type documentation (`Int` or `Float`) in hover popups, since they don't have individual documentation pages.
- **Hash/tuple type inference** — hash literals (`{"a" => 1}` → `Hash(String, Int32)`) and tuple literals (`{1, "hi"}` → `Tuple(Int32, String)`) now show detailed type parameters in hover popups.
- **Array type deduplication** — mixed arrays like `[1, 2, 3, "lol"]` now show `Array(Int32 | String)` instead of `Array(Int32 | Int32 | Int32 | String)`.
- **Ternary type inference** — ternary expressions (`true ? 1 : nil` → `Int32 | Nil`) now correctly infer types for variable hover, including complex conditions (`true == true ? 123 : "lol"`).
- **Method return type inference from body** — methods without an explicit return type annotation now have their return type inferred from `return` statements and implicit last-expression returns. E.g. `def foo; return "hi"; end` infers `String`, `def bar(x : Int32); x + 1; end` infers `Int32`. Used by variable hover to show the correct type when the variable holds a method's return value.

### Bug Fixes

- **Fix false argument count with operators in call arguments** — `write_to_second_line(cmd + ".ps1", %Q{text})` no longer falsely reports "Missing required argument(s): 'line'" when the first argument contains a binary operator with a literal (e.g. `+ ".ps1"`, `* 2`, `/ 3`). The `binary_op_lookahead` rule now covers all expression-starting token types, preventing the parser from misinterpreting `var + ".ext"` inside parenthesized calls as a bare method call that greedily consumes subsequent arguments.
- **Fix false "Value assigned never used" with conditional reassignment** — `x = ""; if cond; x = "v"; end; puts x` no longer falsely reports the first assignment as unused. The inspection now recognizes that assignments inside conditional branches may not execute, making the initial value a fallback. Applies to `if`, `unless`, `while`, `until`, `for`, `case`, `select`, and `begin+rescue` constructs.
- **Fix false positive "Too many arguments" on parameter variables** — using a parameter variable in a binary expression (e.g. `count + 87` inside `def dance(count : Int32)`) no longer falsely reports "Too many arguments" because the inspection now checks if the method name resolves to a local variable or parameter before validating argument count against StubIndex methods
- **Fix `::` namespace not recognized inside string interpolation** — `#{Foo::Bar.method}` and `{{ RvmCli::Tools.config }}` no longer cause parse errors; the lexer now produces `DOUBLE_COLON` tokens inside `INTERPOLATION` and `MACRO_INTERPOLATION` states
- **Fix range with omitted start in bracket access** — `arr[..2]`, `arr[...2]`, `arr[1..]`, `arr[..]` etc. now parse correctly; `range_expression` and `bare_range_expression` now allow the left-hand side to be omitted
- **Fix Parameter Info (Ctrl+P) for DOT-calls after method calls** — `puts Tesa.hika<caret>` and `puts Tesa.hika <caret>` now show `hika`'s parameters instead of `puts`'s; the Quick-Check for DOT-call method names now runs before the generic args-holder lookup, and `findMethodNameInLeaves` iterates backwards to find the correct method name when multiple identifiers are present
- **Fix type checking for bare DOT-call arguments** — `puts Foo.bar 123` where `bar` expects `String` now correctly marks `123` as type mismatch; `bare_postfix_op` now allows `bare_argument_list` in addition to `call_args` for DOT-calls, matching `postfix_op` behavior
- **Fix Go to Definition (Ctrl+B) freezing on top-level bare method calls** — `sahne` after `def sahne(bonbon : String) … end` no longer hangs the IDE for 40+ seconds with a "Resolving reference..." popup; `CrystalReference.resolveLocal()` now stops walking up the PSI tree at the containing file boundary instead of climbing into `PsiDirectory` and lazily parsing every sibling file (including `.sh` build scripts via the Shell plugin). `findAssignmentWithName()` also gains a defensive `PsiFile`/`PsiDirectory` guard so a future regression cannot cascade across the project tree. The diagnostic `CRYSTAL RESOLVE #N` logging introduced for this investigation has been removed.
- **Hover documentation for DOT-call methods** — hovering over (or pressing Ctrl+Q on) `Apfel.tanzen`, `a.essen`, or `Senf.new` now shows the target method's signature and doc comment, just like for top-level calls such as `sahne`. `CrystalDocumentationProvider.getCustomDocumentationElement` now falls back to `CrystalGotoDeclarationHandler.getGotoDeclarationTargets` when no `PsiReference` is available on the context element.
- **Unified DOT-call resolution via `CrystalDotCallReference`** — DOT-call identifiers (`Apfel.tanzen`, `a.essen`) now have a real `PsiReference` backed by the new `dot_call_access` BNF rule. The reference resolves via `CrystalMethodByClassIndex` + `CrystalTypeInference` for instance methods. When the receiver type is unknown, resolution returns `null` (no name-only guessing, no false positives). This also gives DOT-call method names proper identifier highlighting in the editor.
- **Parameter hover popups** — hovering over a parameter name (e.g. `bonbon` in `def butter(bonbon : String)` or in the method body `return bonbon`) now shows a parameter-specific popup with type (hyperlinked) and name, instead of the enclosing method's popup. Untyped parameters show `Any` with a runtime evaluation note.
- **Definition hover popups** — hovering over a definition name (e.g. `butter` in `def butter`, `Foo` in `class Foo`) now shows the documentation popup, matching the behavior at call sites.
- **Namespace access Go to Definition and hover** — hovering over intermediate namespace segments (e.g. `Inner` in `Outer::Inner.method`) now shows the class popup and supports Go to Definition. The new `namespace_access` BNF rule creates a real PSI composite with `CrystalNamespaceReference` that reconstructs the full path and resolves via `CrystalClassIndex`. Supports `::Foo` (leading), `A::B` (nested), and `A::B::C` (multi-level) patterns.
- **Disambiguation for nested classes with same name** — `Foo::Sub.space` now correctly resolves to `Foo::Sub`'s `space` method, not `Bar::Sub`'s. References filter candidates by comparing the full qualified name chain (built via `CrystalPsiUtils.buildQualifiedName`) against the expected path. Completion of `Foo::<caret>` shows only types nested inside `Foo` via the new `CrystalClassByEnclosingIndex`. Completion of `Foo::Sub.<caret>` shows only methods from `Foo::Sub`, filtering out methods from other classes with the same simple name.
- **Auto-completion popup for `::`** — typing `::` after a CONSTANT (e.g. `Foo::<caret>`) now triggers the completion popup automatically, matching the behavior of `.` for method completion. No Ctrl+Space needed.
- **Fix postfix `?` after bracket access on method calls** — `RvmCli::Tools.config["default"]?` now parses correctly as a postfix `?` operator. The `expression` and `bare_expression` rules now try the ternary operator first, then fall back to postfix `?`, preventing `?` from being consumed as a postfix operator when a ternary is intended.
- **Fix rescue clause parsing for typed rescue** — `rescue JSON::ParseException`, `rescue SomeError | OtherError`, and `rescue e : SomeError | OtherError` now parse correctly. The `rescue_clause` BNF rule now uses a `rescue_spec` sub-rule that handles all Crystal rescue clause forms: bare, variable binding, typed, variable + type, and union types.
- **Fix implicit object bracket access (`&.[]`)** — `&.[1]`, `&.[]`, `&.[]?`, `&.[1, 2]`, `&.[0..1]`, and `&.[0] = 99` now parse correctly. The `implicit_object_call` BNF rule now supports `DOT LBRACKET argument_list RBRACKET [QUESTION] [assign_op expression]` for bracket-style implicit object calls. `bare_primary_expression` now includes `implicit_object_call` and `bare_argument` now supports `AMPERSAND bare_expression`, enabling `&.method` and `&.[]` as bare arguments (e.g. `match.try &.[1]`).
- **Fix string interpolation in percent literals** — `%(hello #{name})`, `%Q(hello #{name})`, `%r(pattern #{name})`, and `%x(echo #{name})` now correctly parse `#{expression}` as Crystal code with proper `STRING_INTERPOLATION_BEGIN`/`STRING_INTERPOLATION_END` tokens and full PSI tree structure. The `PERCENT_LITERAL` lexer state now has a `#{` rule that transitions to the `INTERPOLATION` state (guarded by a `percentInterpolation` flag). Non-interpolating forms (`%q`, `%w`, `%i`) remain unaffected. `percent_literal_content` in the parser now includes `STRING_INTERPOLATION_BEGIN expression STRING_INTERPOLATION_END`.
- **Fix string interpolation in regex literals** — `/hello #{name}/` and `/pattern #{expr}/i` now correctly parse `#{expression}` as Crystal code. New `REGEX` lexer state handles `#{` → `INTERPOLATION` transitions, escape sequences, and closing `/` with flags. `regex_expression` in the parser now supports `REGEX_BEGIN (content | interpolation)* REGEX_END`.
- **Fix string interpolation in backtick command literals** — `` `echo #{name}` `` and `` `cmd #{arg1} #{arg2}` `` now correctly parse `#{expression}` as Crystal code. New `BACKTICK` lexer state handles `#{` → `INTERPOLATION` transitions, escape sequences, newlines, and closing backtick. `command_expression` in the parser now supports `COMMAND_BEGIN (content | interpolation)* COMMAND_END`. Non-interpolating `%x(...)` literals remain unaffected via existing `percentInterpolation` flag.
- **Type-path Go to Definition for qualified types** — `IO::FileDescriptor` in a `class Foo < IO::FileDescriptor` superclass clause (and any `type_path` reference such as `Bytes` or `MatchOptions::DotFiles`) now navigates to the correct qualified class. `CrystalTypePathMixin` now produces a reference spanning the whole type-path and using the full qualified name (e.g. `IO::FileDescriptor`) instead of only the last segment — so clicking either `IO` or `FileDescriptor` lands on `IO::FileDescriptor`, not the bare `IO` class.
- **Grammar: `return`/`break`/`next` as expressions** — `x || return nil`, `yield || break`, and similar short-circuit expressions whose operand is a control-flow keyword now parse. Added `return_expression`/`break_expression`/`next_expression` rules used in expression (not only statement) position.
- **Grammar: `super`/`previous_def` with a trailing block** — `super { |x| ... }` and `previous_def { ... }` (no parenthesized args) now parse correctly; `method_call_expression` gained a `(SUPER | PREVIOUS_DEF) block` alternative.

### Changed

- **Improved documentation hover format for DOT-call methods and class types** — hovering on `Tesa.hika` now displays `Tesa` (hyperlinked, blue) on the first line and `hika(params) : ReturnType` on the second line, with parameter and return types themselves hyperlinked to their class documentation (e.g. clicking `Foo` opens `Foo`'s class doc in the same popup). Hovering on a class itself (`class Tesa < Object`) links the superclass; a class's own name is not self-linked. Top-level methods show `Object` as the enclosing class (matching RubyMine's Ruby convention). Clicking any link in the popup replaces the popup content with the linked element's documentation via `getDocumentationElementForLink`. Non-resolvable type names render as plain text.
- **Remove FileTypeIndex fallback from Go to Definition** — removed the project-wide `.cr` file scan that caused 90+ second delays on right-click/hover; StubIndex is now the only lookup mechanism for definition resolution

## [0.1.16] — 2026-06-25

### Added

- **Colon spacing inspection** — reports missing space after `:` in type annotations (e.g. `x:Int32` → warning)
- **`@param` shorthand support** — `@param` in method bodies is recognized for completion, type inference, and inspections
- **Record macro support** — `record Config, host : String, port : Int32` works for completion, parameter info (`Ctrl+P`), and argument inspections
- **Type checking for record macro parameters** — validates argument types against record parameters in inspections
- **Parameter completion priority boost** — parameters appear higher in the completion popup with bold styling
- **Keywords as method/macro names** — `macro require(...)`, `def if(...)`, `def self.require(...)` etc. now parse correctly; all Crystal keywords are valid as method names
- **Annotation definitions inside module/class bodies** — `annotation GeneratedWrapper ... end` inside `module`/`class` now parses correctly
- **Global namespace prefix in expressions** — `::Bytes.new(...)`, `::Foo::Bar.new(x)` etc. now parse correctly
- **Overloaded methods in completion** — multiple overloads of the same method (e.g. `ENV.fetch` with 3 different signatures) now appear as separate entries in the code completion popup, each showing its parameter signature

### Bug Fixes

- **Fix rename prefix handling for instance/class variables** — renaming `@var` to `@new_name` or `@@var` to `@@new_name` (with explicit prefix) now correctly preserves the variable type instead of creating wrong prefixes (`@@` for instance vars or corrupted names for class vars)
- **Fix macro body depth tracking for postfix control flow** — `if`/`unless`/`while`/`until` used as postfix modifiers (e.g. `return x if condition`) no longer cause the macro body `end` detection to be off-by-one, which broke parsing of code after macros containing postfix control flow
- **Fix type check and parameter info for DOT-calls on constants** — `ENV.fetch("PER_PAGE", "25").to_i` no longer shows false positive type mismatch; both type check inspection and `Ctrl+P` parameter info now filter methods by the receiver's class/module, preventing stdlib calls from showing params of unrelated user-defined overloads
- **Fix false positive "Unknown named argument" on class constructor DOT-calls** — `::Bytes.new(ptr, length, read_only: true)` no longer falsely reports `read_only` as unknown; both argument count and type check inspections now filter by receiver class/module for DOT-calls
- **Fix `case ... end.tap do` parse error** — `case`/`when`/`end` followed by a method call with block (e.g. `.tap do`) now parses correctly; `case_statement` is now processed through `expression_statement` to support postfix method calls with blocks
- **Fix `?`/`!` suffix after macro interpolation** — `{{ expr }}?` and `{{ expr }}!` (Crystal method name suffixes) now parse correctly; the lexer consumes `?`/`!` immediately following `}}` as part of the interpolation end token
- **Fix multi-level pointer types in lib bindings** — `BaseInfo***`, `UInt8**` etc. (arbitrary pointer depth) in `fun` parameter types now parse correctly; type suffix now allows multiple `*`/`**` tokens
- **Fix postfix modifier after compound assignment** — `@data[key] += 1 if condition` now parses correctly; `expression_statement` now allows `postfix_modifier` after `expression_assign_suffix`
- **Fix greedy IDENTIFIER consumption in argument and bare_argument rules** — `Vector2D.new(x * scalar, y * scalar)` now correctly parses as two separate arguments; binary expressions like `x * scalar` inside calls are no longer misparsed as bare method calls with binary args
- **Fix splat prefix detection in argument extraction** — only the first child node is checked for splat prefix, preventing false positives on wrapped arguments
- **Fix record macro parameter priority** — record macro parameters are now checked before class `initialize` in inspections, preventing false "wrong argument type" errors
- **Fix colon spacing inspection scope** — only scans within method definitions, not the entire file body
- **Fix binary `+`/`-` parsed as bare method arguments** — `+`/`-` followed by an identifier no longer parsed as bare method call arguments
- **Fix Go to Definition on `.new`** — `Senf.new` now jumps to the correct target following Crystal's constructor resolution order (`def self.new` → `record` → `def initialize`), instead of showing every `new` method project-wide

### Changed

- **Method lookup elements use PSI object identity** — `LookupElementBuilder.create(method)` replaces `LookupElementBuilder.create(name)`, enabling IntelliJ to distinguish overloaded methods with the same name
- **Force Re-index button fixed** — now properly removes the library before re-adding it, ensuring stale stub index data is cleared before fresh indexing
- **Force Re-index shows progress** — background progress bar in status bar with "Removing old index..." / "Indexing..." states, plus balloon notification on completion

### Bug Fixes

- **Fix operator method name resolution** — `def self.[]?` etc. now parse correctly; operator method names (`[]`, `[]?`, `[]=`) are composed from tokens when no IDENTIFIER is found
- **Fix ENV.fetch completion** — all stdlib methods inside `module ENV` are now indexed; the BNF fix for `def self.[]?` prevents cascading parse failures that previously skipped all subsequent methods in `env.cr`

## [0.1.15] — 2026-06-14

### Changed

- **Parameter info (Ctrl+P) for `ClassName.new`** — now shows `initialize` method parameters when calling `new` on a class
- **Type check for `ClassName.new`** — argument type validation now works for `new` calls, resolving to `initialize` parameters

### Bug Fixes

- **Fix `new` resolution using wrong class** — `findTypeByName` now prefers the class from the current file when multiple classes with the same name exist in the project

## [0.1.13] — 2026-06-14

### Added

- **Code folding for multi-line arrays and hashes** — `[...]` and `{...}` blocks spanning multiple lines can now be collapsed, matching RubyMine behavior
- **Improved code folding for all block constructs** — keyword and signature remain visible when collapsed, placeholder shows ` ... end` (or `[ ... ]` / `{ ... }` for arrays/hashes), matching RubyMine behavior
- Supported: `if`/`unless`/`while`/`until` (with condition), `def` (with name + params), `class`/`module`/`struct`/`enum` (with name), `begin`, `do`, `case`/`for`, `macro`, `lib`, `annotation`, `verbatim do`

### Changed

- **Suppress completion after numeric literals** — typing a number (e.g. `a = 1`) no longer triggers variable/method suggestions, matching RubyMine behavior

### Bug Fixes

- **Fix nil-safe index (`?`) breaking parser** — `item["states"]?` inside `each do`/`if` blocks no longer causes false parse errors; the bracket access was incorrectly parsed as a method call with array literal

## [0.1.12] — 2026-06-12

### Changed

- **Minimum IDE version** — raised `sinceBuild` from 251 to 261 (IntelliJ 2026.1+) to match the target platform

## [0.1.11] — 2026-06-12

### Bug Fixes

- **Improved debugger compatibility on Windows** — added Windows-specific lldb-dap binary discovery, `.exe` suffix for compiled binaries, and fixed formatter path handling for Windows

## [0.1.9] — 2026-06-12

### Bug Fixes

- **Windows support for debugger** — patched `crystal_formatters.py` to run on Windows, enabling the debugger on Windows as well

## [0.1.6] — 2026-06-08

First official release of the Crystal Language Plugin. This is an early beta (Proof of Concept) providing comprehensive Crystal language support for JetBrains IDEs without requiring an external language server.

### Parser

- **GrammarKit BNF parser** — full Crystal syntax coverage including classes, modules, structs, enums, methods, macros, control flow, and expressions
- **Generics** — variadic generics (`*T`), default types (`T = Int32`), bounded generics, and `forall` constraints
- **Macros** — full macro body parsing with `{% %}` / `{{ }}` / `{% for %}`, hooks (`inherited`, `included`, `extended`, `finished`, `method_added`, `method_missing`), fresh variables (`%fresh_var`), and `verbatim` blocks
- **Union types** — type annotations (`Int32 | String`) and union type resolution in expressions
- **Proc/Lambda** — types (`-> Int32`, `Proc(Int32, String)`) and literals (`->{ }`, `->(x) { }`)
- **Pattern matching** — `case...in` with tuple destructuring (`in {x, y}`), pin operator (`^var`), and guard clauses (`in pattern if cond`)
- **Lib bindings** — `fun`, `union`, `enum`, external variables (`$errno`), varargs, and top-level `fun`
- **Annotations** — usage parsing (`@[Deprecated]`, `@[JSON::Serializable]`), multiple annotations on parameters
- **Operators** — wrapping operators (`&+`, `&-`, `&*`, `&**`), ternary (`? :`), suffix if/unless/while, `responds_to?`, `is_a?`, `nil?`
- **String handling** — interpolation as nested expressions, heredocs, percent literals (`%w[]`, `%i[]`, `%x()`), regex
- **Parameters** — type restrictions, default values, splat (`*args`), double splat (`**kwargs`), external parameter names (`def move(to destination : String)`), block-pass (`&block`)
- **Other** — `asm` blocks, named tuples, `select` statement (concurrency), `with...yield` blocks, `pointerof`, `offsetof`, `uninitialized`, `loop do`, `previous_def`, `out` parameters
- **Error-tolerant** — pin/recovery rules ensure the parser works with incomplete code while typing

### Syntax Highlighting

- **60+ keywords** — all Crystal keywords including reserved words, pseudo-variables (`self`, `typeof`, `_`), and special literals
- **Operators** — full operator support including compound assignment, range, bitwise, and comparison operators
- **Strings** — syntax highlighting with interpolation support
- **Heredocs** — highlighted as multi-line string constructs
- **Percent literals** — `%w[]`, `%i[]`, `%r()`, `%x()`, `%q()`, `%Q()` with correct delimiter matching
- **Symbols** — `:symbol` and `:"string symbol"` highlighting
- **Regex** — `/pattern/` with character classes and quantifiers
- **Annotations** — `@[Annotation]` syntax highlighting
- **Macros** — `{% %}` and `{{ }}` highlighted differently from regular code

### Semantic Highlighting

- **PSI annotator** — visually distinguishes variables, methods, types, parameters, and macro fresh vars
- **Instance variables** — `@name` styled differently from local variables
- **Class variables** — `@@name` with distinct styling
- **Constants** — recognized and highlighted as types

### Code Intelligence

#### Navigation

- **Go to Definition** (Ctrl+B / Ctrl+Click) — jump to class, module, struct, enum, method, and variable declarations across the entire project
- **Go to Symbol** (Ctrl+Alt+Shift+N) — find any symbol in the project via StubIndex
- **Go to Class** (Ctrl+N) — find classes, modules, structs, enums
- **Find Usages** (Alt+F7) — locate all references to methods, classes, instance variables (`@name`), and class variables (`@@name`)
- **Structure View** — PSI-based tree showing classes, modules, methods, macros, constants, and nested definitions
- **Parameter Info** (Ctrl+P) — method signatures at call sites; supports parenthesized calls, bare calls, dot-calls, class method calls, and overloads; works correctly with cursor after comma

#### Code Completion

- **Dot-completion** — context-aware suggestions on classes (static methods) and variables (instance methods via type inference)
- **Free-text completion** — classes, methods, locals, and stdlib types
- **Type completion** — after `:` in annotations, inside generics (`Array(<caret>)`), and in union types (`String | <caret>`)
- **Stdlib types** — built-in Crystal standard library types included in completions

#### Type Inference

- **Basic type deduction** — variable type inferred from assignment (`x = Klasse.new`) and parameter annotations (`x : Type`)
- **Instance variable type** — inferred from `@name` declarations in the class

### Code Quality

- **Type checking** — validates argument types against method parameter annotations; supports numeric autocasting, union types, nilable types, overloads, named args, splat skip
- **Argument count validation** — reports missing required arguments and excess arguments; supports named args, splat/double-splat, block params, default values, overloads, DOT-calls, bare calls
- **Unused variable detection** — warns on local variables that are assigned but never read; supports reassignment analysis, compound assignments, underscore-prefix convention, variables in method call expressions, and string interpolation
- **Lib fun type annotation** — reports missing type annotations in lib function definitions (ERROR level)

### Editor Features

- **Code Formatting** (Ctrl+Alt+L) — delegates to `crystal tool format` via stdin/stdout; no configuration needed
- **Rename Refactoring** (Shift+F6) — in-place rename with preview dialog and automatic compiler verification (`crystal build --no-codegen`)
- **Smart Enter** — automatically inserts `end` after def/class/module/if/do/unless/rescue and handles correct indentation
- **Code Folding** — collapse methods, classes, blocks, comments, and heredocs
- **Brace Matching** — highlights matching pairs for parentheses, brackets, braces, and do/end
- **TODO Indexing** — Crystal TODO/FIXME comments appear in the TODO tool window
- **Live Templates** — 21 code snippets for common Crystal patterns (def, class, module, struct, spec, describe, it, context, etc.)

### Run & Debug

#### Run Configurations

- **Crystal Run** — run Crystal programs with configurable arguments, environment variables, and working directory
- **Crystal Build** — compile with custom flags (release, static, target, etc.)
- **Crystal Spec** — run specs with file/line targeting and tag filters

#### Test Runner

- **SMTRunner integration** — connected to IntelliJ's test UI for familiar test execution experience
- **Gutter run icons** — run individual specs directly from `describe` and `it` blocks
- **Single-test execution** — via `file:line` targeting for precise test isolation
- **Real-time output** — live parsing of Crystal verbose output with pass/fail/error/pending states
- **Re-run failed tests** — one-click re-execution of failed specs
- **Folder-level running** — run all specs in a directory recursively
- **Navigate to source** — double-click on test node to jump to source location
- **Failure propagation** — parent suites marked as failed when children fail
- **Per-test timing** — execution duration from JUnit XML output
- **Duplicate test names** — handles multiple tests with the same name in different describe blocks

#### Debugger

- **LLDB DAP integration** — full debugging via Debug Adapter Protocol
- **Breakpoints** — set breakpoints with hit counts and conditions
- **Stepping** — step over / into / out of code
- **Variable inspection** — locals, instance variables, globals
- **Expression evaluation** — evaluate expressions during debugging
- **Crystal formatters** — bundled LLDB type formatters for readable variable display
- **Debug both** — supports debugging both `crystal run` and `crystal spec` targets

### Infrastructure

- **StubIndex** — project-wide index for classes and methods (instant navigation even in large projects)
- **Generated files committed** — standard convention for GrammarKit plugins to ensure reproducible builds
- **Error-tolerant parsing** — parser works with incomplete code while typing

### Requirements

- **IntelliJ Platform** 2026.1 or later
- **Crystal** installed and available in PATH (for formatting, compiler verification, and running programs)
- **lldb-dap** (optional) — required for debugging; install via your system package manager

### Compatibility

- **JetBrains IDEs** — IntelliJ IDEA, RubyMine, WebStorm, CLion, and other JetBrains IDEs
- **Incompatible with** — legacy Crystal plugin (`net.kenro.ji.jin.intellij.crystal-2`)

---

*This changelog follows [Keep a Changelog](https://keepachangelog.com/) format.*
