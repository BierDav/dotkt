# CLR notes: what Quay's own Kotlin hits in DotKt

Workstream `dotkt-quay-scout`. Corpus: `tests/quay-corpus` (Quay's stdlib/coroutines-only common sources,
copied unchanged; see its `SOURCES.md`). CI: `.github/workflows/quay-corpus.yml` builds it with the published
SDK 0.9.37 and with the SDK packed from this branch, runs it, and diffs the transcript against the same sources
on the JVM (kotlinc 2.4.21 + kotlinx-coroutines 1.11.0).

## Result

All 15 Quay files compile unchanged with DotKt 0.9.37 + DotKtX.Coroutines 0.9.16 and behave like the JVM:
value classes, sealed interfaces with `data object`s, enums with `entries`, data class `copy`/`toString`,
`Regex`, `compareBy` chains, `groupBy`/`minWithOrNull`, `generateSequence`, `ByteArray`/`IntArray` bit math
(SHA-1 in `ProgressSlotId`), `Array<BooleanArray>` (QR encoder, byte-identical matrices), `kotlin.time`,
`StateFlow.update`/`first`, `CompletableDeferred`, `CoroutineStart.UNDISPATCHED`, `CancellationException`
rethrow, suspend `fun interface`-style APIs, `suspend fun main`, and structured concurrency in `TvPairing`.

No compiler crash, no ILVerify-type runtime failure, no wrong control flow was found in this corpus.

## Divergence 1 — Boolean and Double text (by design upstream, a hazard for Quay's libraries)

DotKt renders `Boolean`/`Double`/`Float` with .NET formatting everywhere Kotlin builds text: string templates,
`toString()`, data class `toString`, collection/`Pair` `toString`, `StringBuilder.append`. This is documented
(`docs/dotkt-semantics.md` "Kotlin does not specify the string form of Boolean/Double", and
`docs/user/kotlin-on-clr-differences.md`), so it is not a bug in DotKt's own terms. Repro:
`tests/quay-repros/formatting` (expected JVM output in the file).

```kotlin
data class Seg(val start: Double)
val flag = true
println("$flag ${listOf(false)} ${Seg(0.0)} ${1.0f} ${Pair(true, 2.0)}")
// JVM: true [false] Seg(start=0.0) 1.0 (true, 2.0)
// CLR: True [False] Seg(start=0) 1 (True, 2)      (verified with published SDK 0.9.37)
```

Why it matters for the Quay port (more than for Quay's own code, which formats numbers explicitly):

- **kotlinx.serialization** writes JSON booleans with `value.toString()` (`JsonToStringWriter.print(Boolean)`,
  `Composer.print`): on DotKt that emits `True`/`False`, which is **invalid JSON**. Doubles become `4` instead of
  `4.0` (valid JSON, but round-trips as an integer literal). The serialization port must print booleans
  as literal `"true"`/`"false"` and doubles through a Kotlin-compatible formatter.
- **ktor** query/form parameters built from templates (`"watched=$watched"`) would send `True`.
- Any cache key, file name, or hash input built from a template with a Boolean/Double differs from the JVM
  (none found in the current corpus: `ProgressSlotId`/`syncOperationId` only template Strings and Ints).

Options, not done in this time box: an opt-in SDK property (e.g. `DotKtKotlinPrimitiveText=true`) that makes
`CirConcat` (ilemit `EmitConcat`, currently `String.Concat(object[])`) and the primitive `toString` intrinsics
route Boolean/Double/Float parts through Kotlin-compatible helpers in DotKt.Stdlib. Collection `toString` is
compiled into the stdlib, so a per-app flag would not reach it; it would have to be a stdlib-wide choice.

The CI compare step therefore diffs twice: a strict diff (informational) and a gating diff that folds only this
documented divergence (`true`→`True`, `0.0`→`0`).

## Other stdlib text paths probed (published SDK 0.9.37, local run)

Same as the JVM: `Duration.toString` (`1.5s, 1m 30s, 0s, 3.25s`), `Instant.toString`/`parse`,
`String.toDouble`/`toDoubleOrNull`, `Double.toLong` saturation, `roundToInt`, `Int.toString(radix)`, `NaN`,
`Infinity`. Only the divergence above shows up: `-0.0` prints `-0`, and `StringBuilder.append(1.0)` /
`append(true)` give `1` / `True`.

## Open: the corpus does not build with the SDK packed from this fork's `main`

CI run 50060912578 (commit "fix the JsonPrimitive stub"): `clr / published` (SDK 0.9.37) builds and runs the corpus,
`clr / local` (`make pack` of `main`, far ahead of 0.9.37: the unreleased #2390 declaration-selection rework,
"an operand that carries no selection now fails compilation") fails in "Build the corpus". The log could not be
read (GitHub REST/Actions API rate-limited for the shared account); the workflow now writes the first build errors
as check annotations so they are readable through GraphQL. Likely candidates: the unreleased compiler rejecting
`DotKtX.Coroutines` 0.9.16 metadata (built with 0.9.37), or a #2390 regression on Quay's code. Next step: read the
annotations of the `clr / local` check on the newest head and reduce.

## Related: DotKt 0.9.37 bugs found by the ktor port

BierDav/ktor branch `clr/dotkt`, `clr/docs/clr-notes.md`, has six repros: false "missing return" after an inline
call whose lambdas always return; `callsInPlace` contracts lost across assemblies; `suspendCancellableCoroutine` with
a capturing lambda in an inline suspend fun; "unresolved CIR type generic parameter" for a closure in a reified
inline suspend fun; Int+Long captured compare → `InvalidCastException`; constructor reference to a private nested
class → `MethodAccessException`. None of them shows up in this corpus.

## Not covered yet

Files needing ktor, kotlinx.io, kotlinx.serialization (real), koin, PowerSync/SQLDelight or Compose
(`QuayApiClient`, `ConnectEvents`, `HlsDownloads`, `StreamCache`, `QuayConnect`, every screen) wait for those ports.
