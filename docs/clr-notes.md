# CLR notes: Kotlin 2.4.21 → 2.5.0 frontend bump (workstream `dotkt-kotlin25`)

Branch `clr/kotlin-2.5.0` of BierDav/dotkt, PR BierDav/dotkt#1. Follows
`docs/kotlin-frontend-bump-playbook.md`; upstream tracking issue tmyt/dotkt#2329.

## Preflight (step 0)

- `org.jetbrains.kotlin:kotlin-compiler-embeddable:2.5.0` exists on Maven Central and still bundles
  `org/jetbrains/kotlin/cli/metadata` (6 entries, down from 38 in 2.4.0 — the classes kotc needs compile).
- The Gradle 8.14 wrapper accepts the Kotlin 2.5.0 Gradle plugin. Running Gradle locally needs a JDK the
  wrapper can parse: with JBR `25.0.4.1` as `JAVA_HOME` Gradle 8.14 fails with the bare message `25.0.4.1`;
  a JDK 24 (or 21) works.

## Version pins changed (step 2)

| File | Pin |
|---|---|
| `toolchain/kotc/build.gradle.kts` | Kotlin Gradle plugin + `kotlin-compiler-embeddable` 2.5.0 |
| `packaging/DotKt.Versions.props` | `DotKtKotlinVersion` 2.5.0 (package version `+kotlin-2.5.0`) |
| `packaging/DotKt.Toolchain/buildShared/DotKt.Toolchain.public.props` | default `DotKtKotlinVersion` 2.5.0 |
| `toolchain/dll2klib/Program.cs` | KLIB manifest `compiler_version=2.5.0` |
| `tests/stdlib-common-upstream/*` | `EXPECTED_VERSION`, manifests renamed to `*-v2.5.0.sha256` |

`DotKtKotlinVersion` must stay the bare Kotlin version: `DotKtX.AndroidX.Compose.Compiler.targets`
(dotktx.compose) errors unless it equals the Compose compiler plugin version, which follows Kotlin
(`kotlin-compose-compiler-plugin-embeddable:2.5.0`). The same applies to the kotlinx.serialization plugin.
So DotKtX.Compose packages must be rebuilt with the 2.5.0 Compose plugin before they work on this SDK.

## Compiler API breaks fixed in kotc (step 3)

All found by compiling kotc against 2.5.0; each is a small, local port.

1. `LanguageFeature.CompanionBlocksAndExtensions` was split into `CompanionBlocks` and
   `CompanionExtensions` (the latter requires the former). kotc enables both as the CLR platform
   capability (`ClrCliPipeline.kt`) and strips both from user `-XXLanguage` (`Main.kt`).
2. `convertToIrAndActualize(specialAnnotationsProvider = …)` → `createSpecialAnnotationsProvider:
   ((IrModuleFragment) -> IrSpecialAnnotationsProvider)?`. kotc passes `::JvmIrSpecialAnnotationSymbolProvider`,
   which keeps it paired with `JvmIrTypeSystemContext` (that context builds its own provider from
   `irBuiltIns.moduleFragment`) — the playbook's step-5 pairing rule.
3. **The IR interpreter (`org.jetbrains.kotlin.ir.interpreter.*`) is gone from the compiler.** kotc used it to
   fold explicit CLR enum constant arguments. Replaced with 2.5.0's
   `org.jetbrains.kotlin.backend.common.ir.evaluation.evaluate`, which folds exactly
   `FirExpressionEvaluator`'s constant language (literals, const-property reads, compile-time builtin
   operators, `KCallable.name`, `Enum.name`). Only a full `IrConst` counts; an `IrComposite` (folded but with
   side effects) is not a constant. Behavioral watch item: the old `OnlyBuiltins` mode and the new evaluator
   should accept the same set; verify with the explicit-CLR-enum samples.
4. `prepareIncrementalCompilationContextAndLibrariesScope(…, incrementalExcludesScope)` →
   `prepareIncrementalCompilationContextAndLibrariesClasspath(configuration, projectEnvironment)` returning a
   `JvmClasspath`; `FirJvmSessionFactory.Context` now takes a `FirJavaInterop` (kotc passes `NoJavaInterop`,
   like upstream's metadata frontend).
5. `additionalProvidersForMetadataLibrarySessionsInHmppMode` lambdas gained two parameters (raw regular and
   friend dependency paths); kotc ignores them, as upstream's metadata path does.
6. `FirVisibilityChecker.canSeeProtectedMemberOf(…)` lost the `isVariableOrNamedFunction`/`isSyntheticProperty`
   arguments; it derives them from the symbol.
7. `parseModuleHeader` returns a nullable `KlibMetadataProtoBuf.Header`; a KLIB without a header contributes
   no package fragments.
8. `ConeTypeParameterLookupTag.typeParameterSymbol` became an extension in `fir.resolve`; kotc only needed the
   name, so it uses `lookupTag.name`.

### Re-diff of the forked upstream glue (2.4.21 → 2.5.0 originals)

| kotc file | Upstream original | 2.5.0 delta | Effect on kotc |
|---|---|---|---|
| `ClrMetadataKlibPipeline.kt` | `fir/pipeline/Fir2KlibMetadataSerializer.kt` | none | the const-value serializer (playbook step 4) is unchanged |
| `ClrArrayDiagnostics.kt` | `DiagnosticComponentsFactory.kt` | none | — |
| `ClrAppFrontendPipelinePhase.kt` | `MetadataFrontendPipelinePhase.kt`, `FirSessionConstructionUtils.kt` | classpath API, `NoJavaInterop`, light-tree flag → `parserMode` (kotc is PSI-only), `createLibrarySession` returns `Unit`, single sessions set `isCommon = metadataCompilationMode` explicitly | ported; the explicit `isCommon` equals the old `platform.isCommon()` default for kotc's common platform, so no behavior change |
| `ClrNativeSessions.kt` | `FirSessionConstructionUtils.kt` (native/klib) | HMPP provider supplier binds lib/friend paths | ported (extra args ignored) |
| `ClrKlibStringTables.kt` | `MetadataLibraryBasedSymbolProvider.kt` | fragment cache moved to `SoftReference<CachedPackageFragment>` | caching only; no semantic change to adopt |

The "2.4.21" provenance comments in these files are left for the doc/pin sweep after green.

## Stdlib refresh (step 7)

- `libraries/stdlib/common` replaced verbatim from v2.5.0 (commit `9e595e8c`): 14 files changed, no files
  added or removed. Code changes: new `const val TAU` (common, no actual needed); the rest is generated-code
  and KDoc churn.
- Restored-original files that changed upstream and were replaced verbatim: `Maps.kt`, `Sets.kt`,
  `SequenceBuilder.kt` (`@BuilderInference` removed), `Standard.kt` (`returnsResultOf(block)` contracts),
  `Uuid.kt` (`parse`/`random` stable since 2.5, `@WasExperimental`), `StringBuilder.kt`
  (`append(Any?)` overload deprecated to error), `Ranges.kt`.
- Unchanged pin: lines 1–120 of `jvm/src/kotlin/util/UnsignedJVM.kt` hash identically in v2.5.0.

- `libraries/stdlib/{src,unsigned/src}`: per-file 3-way merge (base v2.4.21 `9180ce6a`, theirs v2.5.0
  `9e595e8c`, `git merge-file`) of the 26 upstream-changed files — **all merged cleanly, no conflicts**. This is
  what removes the `@BuilderInference` uses: 2.5.0 makes that annotation a deprecation *error*, and
  `Collections.kt` (`buildList`) was the first stdlib compile failure.
- 11 files new in v2.5.0 added verbatim (`kotlin.text.unicode.CodePoint*`, `util/Boolean.kt`,
  `internal/throwNoWhenBranchMatchedException.kt`, `annotations/{WillBecomeValue,ExperimentalValueClassesApi,
  ExperimentalCollectionLiteralsApi}.kt`).
- New `expect`s and their CLR actuals (`libraries/stdlib/clr/…`):
  - `kotlin.text.unicode` iteration (`codePointAt/Before/Count`, `offsetByCodePoints`): verbatim from upstream
    `common-non-jvm` (pure Kotlin).
  - `kotlin.text.unicode` properties and casing: **exact for BMP code points only.** The CLR Unicode tables are
    still the Kotlin 2.4.21 Char-keyed data, so supplementary code points throw `NotImplementedError` (with
    the code point and API named) instead of returning wrong answers. `isWhitespace`/`isISOControl` are exact
    (no such code points outside the BMP).
  - `internal expect val defaultRandom: Random` replaces `expect fun defaultPlatformRandom()`.
  - `throwNoWhenBranchMatchedException` (new compiler-referenced helper), from native-wasm.
- 2.5.0's `Sequence.kt` uses collection literals (still preview): stdlib self-builds now pass
  `-Xcollection-literals` (in `STDLIB_OPTIN`, `scripts/lib.sh`), app builds do not.
- Verified locally (`nix shell nixpkgs#dotnet-sdk_10 … make stdlib-klib`): the stdlib frontend KLIB builds
  with the 2.5.0 frontend. kotc's own unit tests: 37/37 pass (`./gradlew :kotc:test`).

Remaining stdlib work:

- **Unicode tables** for full-range code points (unblocks supplementary `CodePoint` properties/casing).
- **Unicode casing tables** (`unicode-casing-v2.4.21.json`, `check-unicode-casing.py`) still pin the 2.4.21
  revision. Every generated table in `native-wasm/src/generated` has a new blob in v2.5.0; refresh them with
  the JSON, blob ids and focused casing tests together (see `tests/stdlib-common-upstream/README.md`).
- **Const baking (playbook step 4)** not yet verified empirically (`Int.MIN_VALUE`,
  `Double.POSITIVE_INFINITY` app round trip). `Fir2KlibMetadataSerializer` is unchanged in 2.5.0, so the risk is
  low, but the gate must confirm it.
- **Other platform-specific upstream dirs** (`jvm/`, `native-wasm/`, `common-non-jvm/`) were only consulted for
  the new actuals; changed behavior in existing CLR adaptations of them has not been reviewed.
- Doc/pin sweep (README, CHANGELOG, CLAUDE.md, `docs/design-dll2klib.md`, `docs/dotkt-semantics.md`,
  `scripts/lib.sh` comment, `tests/special/dll2klib-e2e/run.sh` comment) deliberately left until the gate is
  green, per the playbook.

## BLOCKER: Fir2Ir now always emits rich callable references (KT-86453)

The stdlib *reference DLL* stage (`make stdlib-ref`: kotc → BIR) fails with 31 errors of one kind:

```
error: the .NET backend does not support this expression yet: the IR node IrRichFunctionReferenceImpl has no .NET lowering
error: … IrRichPropertyReferenceImpl has no .NET lowering
```

They hit unchanged code too (`text/Strings.kt`, `text/Indent.kt`, `time/Instant.kt`, `time/TimeSources.kt`,
`coroutines/CoroutineContextImpl.kt`, generated `_Sequences.kt`, CLR's `RegexClr.kt` and `ClrEventPolicy.kt`).

Root cause: in 2.4.21 `CallAndReferenceGenerator` produced `IrRichFunctionReference`/`IrRichPropertyReference`
only for references with context parameters (`// TODO(KT-86453) drop else branch and always generate rich
reference`). 2.5.0 resolved KT-86453: **every** callable reference (`::f`, `A::b`, adapted references,
`String::length`) is now a rich reference straight out of Fir2Ir. kotc's emitter dispatches only on the legacy
`IrFunctionReference`/`IrPropertyReference` (`BirEmitterExpressions.kt:727-752`, `functionRef`, `propertyRef`,
`adapterRef`, `boundExtFnRef`, `BirEmitterLocalFunctionRefs.kt`, `BirEmitter.kt:1139` materialization,
`BirEmitterLifts.kt:239` capture analysis), so it has no lowering for them.

Minimal repro (any callable reference):

```kotlin
fun main() { val f: (String) -> Int = String::length; println(f("abc")) }
```

Fix options (next step, needs design, not a patch):
1. **Lower rich references natively** (preferred, matches upstream's direction): a rich reference is a lambda
   whose `invokeFunction` takes `boundValues` first — emit it through the existing `lambda(IrFunctionExpression)`
   closure path, keeping `reflectionTargetSymbol` for `KCallable` metadata (name, `callableReference` equality,
   `KProperty` get/set). Then delete the legacy-shape-only code paths once green.
2. A kotc-side pre-pass converting rich references back to the legacy shape (as 2.4.21 Fir2Ir produced them)
   before BIR emission. Smaller diff, but it reimplements code upstream just deleted and will keep drifting.

Either way the capture analysis (`BirEmitterLifts.kt` around 224-239 and 1878-1920) and the inline-lambda
detection in `BirEmitterInline.kt` (`a is IrFunctionExpression`) must learn the new node, because inline
functions taking `::ref` arguments are common in the stdlib.

## Gate status

- Local (verified): kotc compiles against 2.5.0; `./gradlew :kotc:test` 37/37 pass; `make stdlib-klib` builds
  the stdlib frontend KLIB; `make stdlib-ref` fails on the rich-reference blocker above.
- GitHub Actions `verify` on the PR: runs 1–2 (pre-fix commits) failed in `prerequisites`; later runs were still
  queued behind other workstreams when this was written, and the Actions API was rate-limited for this account,
  so their logs could not be read. Expect `prerequisites` to fail at `make stdlib` with the blocker above until
  rich references are lowered.
