# DotKt bugs hit by the ports: status on 0.9.41

Each directory is one small project that builds and runs on its own. A repro prints `PASS`/`FAIL` per check.

    tests/retest/run.sh <repro> [sdk]        # default 0.9.41; needs .NET 10 and Java 21

The `retest` workflow runs every repro as its own job on released 0.9.41 (red = bug still there) and on upstream main
(f8eb23398, packed from source). "0.9.37" is the control: a repro that passes there would not show the original bug.

| # | Bug | Repro | 0.9.37 | 0.9.41 | main |
|---|---|---|---|---|---|
| 1 | Arithmetic with a narrower left operand, compared directly | 01a, 01c, 01d | broken | **broken** | **broken** |
| 2 | Covariant generic override (vectorize), see below for the trigger | 02e, 02g, 02h, 02f (across assemblies) | broken | **broken** | **broken** |
| 3 | Extension property on `CharSequence` | 03a, 03b | build error | **broken, worse: garbage or crash** | **broken** |
| 4 | `.name` on a function reference: direct, local, parameter | 04a, 04b, 04c | broken | **broken** | **broken** |
| 5 | expect subclass checked against an actual-only abstract member | 05 | broken | **broken** | **broken** |
| 6 | Default argument reads another assembly's internal companion | 06 | broken | **broken** | **broken** |
| 7 | `Int? ?: Int?`, `"${intOrNull ?: "??"}"` (LocalDateTime.parse) | 07 | broken | **broken** | **broken** |
| 8 | Suspend call in `try` in a loop runs once (GetContextAsync loop) | 08e, 08d, 08c | broken | **broken** | **broken** |
| 9a | Imported inline suspend fun with a capturing lambda (suspendCancellableCoroutine) | 09f, 09a | broken | **broken** | **broken** |
| 9b | Inline suspend fun, lambda reads an imported generic class's property (sleepWhile) | 09g | broken | **broken** | **broken** |
| 9c | Constructor reference to a private nested class | 09c | broken | **broken** | **broken** |
| 10 | `callsInPlace` and "missing return" across assemblies | 10b, 10c | broken | fixed | fixed |
| 11 | `True`, `4` as text | 11 | by design | by design | by design |
| 12 | `::InnerClass` over a delegated generic interface (coil) | 12 | broken | fixed | fixed |
| 14 | Class implementing `ComparableTimeMark` | 14 | works | **broken, regression** | **broken** |
| 15 | Discarded `T?` result of a suspend lambda (`runBlocking { withTimeoutOrNull … }`) | 15 | broken | **broken** | **broken** |
| 16 | `s.substring(n)` passed directly to a stdlib function that takes a `CharSequence` | 16 | broken | **broken** | **broken** |
| 17 | Function value (not a lambda literal) converted to a Kotlin `fun interface` | 17, 17b | broken | **broken** | **broken** |
| 18 | Generic interface method with function-typed parameters and stack arguments, x64 JIT only | 18 | broken | **broken** | **broken** |
| 19 | `try { return block() } finally {}` in an inline function, inlined into a suspend lambda | 19 | broken | **broken** | **broken** |
| 20 | Suspend lambda in the arguments of `this(...)` or `super(...)` | 20 | broken | **broken** | **broken** |
| 21 | `for` over a .NET type that is `IEnumerable<KeyValuePair<K, V>>` | 21 | works | **broken, regression** | **broken** |
| 22 | Initializer of an `object` or companion calls a function that reads the same object | 22 | broken | **broken** | **broken** |
| 23 | Class implementing `MutableMap.MutableEntry<String, V>`, one argument fixed and one generic | 23 | broken | **broken** | **broken** |

The published DotKtX.Coroutines 0.9.19 cannot be read by a toolchain packed from main (`dll2klib: trusted
[KotlinClrBindingAttribute] must annotate ...`), so 08c, 08d and 09a are `BLOCKED` there. 08e and 09f are the same bugs with the
standard library only. 18 passes on arm64 on every version; run it with an x64 runtime (CI does).

Reported by the ktor port, not reproduced here: `Unconsumed lowering fact on BirCallInstance` for `::suspendMember` of a
generic class (four shapes work), and `unresolved CIR type generic parameter` for a lambda in a lambda from a reified inline
function inside a suspend function (four shapes work; possibly 09g).

The ktor notes' other cases: Int/Long in a captured closure is bug 1. The "missing return" inside one assembly was the
cross-assembly case (kotlinx-io calls an inline function of its bytestring assembly). `coroutineContext[CompanionKey]`
inference works on both versions.

## Errors, workarounds and likely code

`B` = `toolchain/bir2cir`, `K` = `toolchain/kotc/src/main/kotlin/kotc/backend`. Locations are from reading the 0.9.41
sources and the dumped IR; no fix was tried. "Confirmed" means that the code or IR shows the fault directly.

1. `InvalidCastException: Int64 -> Int32`. `> >= < <= == !=`, either side, for `+ - * / %` with Int, Long or Float on
   the left. Byte, Short and Char are fine, so is the arithmetic inside an if, inlined call or longer sum.
   *Workaround:* wider operand first, a `val`, or `.toLong()`. *Code (confirmed):* `B/IR/BirNodeType.cs:46`, a binary
   operation gets its left operand's type; used by `TypedCompareOperand` in `B/Lowering/Values/PrimitiveOperatorLowering.Typed.cs`.
2. `TypeLoadException: Method 'make' in type 'Impl`1' ... does not have an implementation`. Triggers: the narrowed return class
   has a `lateinit var x: V` (02e) or passes its `V` to another generic function (02g). It also happens when the override is a
   default method of an interface (02h), and ILVerify does not report that one. *Workaround:* declare the interface's
   return type on the override. AnimationCore needs four: `TweenSpec`, `SpringSpec` and `KeyframesSpec` in `AnimationSpec.kt`,
   and `FloatAnimationSpec`. With them its smoke test passes on 0.9.41. *Code:* the `dotkt$covar$` bridges are missing from
   the CIR although the BIR overrides are right (confirmed). Candidate filter in
   `B/Lowering/Generics/CovariantInterfaceReturnBridge.Source.cs`; probably `NullableRepresentationMaterialization` (runs
   earlier, `B/Program.cs:608`) has already changed the implementation's types but not the slot's.
3. Garbage value or `AccessViolationException`; ILVerify: found `dotkt$StringCharSequence`, expected `string`. Public and
   private properties too. *Workaround:* a function instead of a property. *Code:* `B/Lowering/Values/CharSeqStringLowering.Source.cs`
   lowers the getter's parameter to string, while `StringCharSequenceBridge.Source.cs` still wraps the argument.
4. `inherited call 'name' selects a declaring application outside its receiver hierarchy`; through a parameter
   `InvalidCastException: Func -> KCallable$star`. *Workaround:* a string literal. *Code:* `B/Binding/Interop/InheritedMemberOwnerBinding.Source.cs:104`.
   Function references are plain delegates and implement no `KCallable`. BierDav/dotkt#4 is still needed for the direct
   form, needs a rebase onto 0.9.41, and does not cover 04b and 04c.
5. `ABSTRACT_CLASS_MEMBER_NOT_IMPLEMENTED`. *Workaround:* make the actual-only member `open` with a throwing body.
   *Code:* the session setup in `K/../pipeline/ClrAppFrontendPipelinePhase.kt:162` (common sources resolve against actuals).
6. `companionValue survived CLR companion use binding`. *Workaround:* make the companion and its value public.
   *Code:* `B/Lowering/Values/CompanionRepresentationLowering.Typed.cs:13` is where it stops.
7. `InvalidProgramException`, or garbage text; ILVerify: found `Int32`, expected `Nullable<int32>` or `string`.
   *Workaround:* `if (a != null) a else b`. *Code (confirmed):* `K/BirEmitterControlFlow.kt:436`, the elvis conditional has no
   result type, so `ilemit`'s `EmitCond` cannot convert the branches.
8. **Silently wrong:** the second iteration skips the call and reuses the first result, even when nothing suspends;
   `runCatching` too. *Workaround:* move the whole `try` into its own suspend function. *Code (confirmed):*
   `B/Lowering/Coroutines/SuspendColdLowering/SuspendColdLowering.Source.Engine.cs:212`, a `try` starts with a jump on
   `dotkt$sm$label`, which nothing resets after a resume.
9. a: `inline splice: cannot splice ... MC:stray-local`, `B/Lowering/Closures/InlineExpansion/InlineExpansion.Materialization.cs:80`;
   *workaround:* call it from a function that is not inline. b: `unresolved CIR type generic parameter at index 1`, same file, line 21:
   the `dotkt$inlmat…$Closure` keeps a type argument of the inlined frame (confirmed in the CIR); *workaround:* make the
   helper not inline. c: `MethodAccessException` on the private constructor, `K/BirEmitterLifts.kt:678` lifts the factory to
   the file class; *workaround:* a lambda.
14. `'kotlin.Comparable`1 ... compareTo(T)' has no shipped counterpart`, `B/Metadata/ReferenceMetadataIndex/ReferenceMetadataIndex.cs:2416`
    (an alias helper that became static is refused as the slot's twin). *Workaround:* leave the class out.
15. `InvalidCastException` to the *enclosing* function's return type. *Workaround:* put the result in a `val` inside the
    lambda. *Code (confirmed):* `B/Lowering/Generics/NullableTvErasureCallRealign/NullableTvErasureCallRealign.SourceUses.cs:116`
    visits a suspend lambda's body with the enclosing method's context, so its `return` (line 255) is converted to that
    method's return type.
16. `EntryPointNotFoundException`. *Workaround:* `substring(n, s.length)` or a `val`. *Code:* one-argument `substring` is a
    `@ClrIntrinsic` (`libraries/stdlib/clr/kotlin/text/StringsClr.kt:277`); its result probably misses the
    `StringCharSequenceBridge` wrap. Related to bug 3, but the opposite mistake: a missing wrap, not an extra one.
17. `InvalidCastException: Func -> Plain$star`; with an imported interface `SAM conversion has no projected CLR delegate
    target or operand`. *Workaround:* a lambda, `{ handler(it) }`. *Code (confirmed):* `samConversion` in `K/BirEmitterLifts.kt`
    returns a value that is not a lambda unchanged, and treats an imported Kotlin interface as a .NET delegate.
18. `TypeLoadException: Could not load TypeSpec from assembly`. *Workaround:* fewer parameters, so that all fit in registers.
    *Code (confirmed):* the `modopt` that `B/Binding/Identity/FunctionSignatureIdentity.cs:141` puts on function-typed
    parameters. It names an open generic type such as `Func<string, R>`. Removing only those modifiers from the compiled
    assembly makes the same run pass.
19. Same error, cause and workaround as 15. `return try { block() } finally {}` in the inline function works too.
20. `Unconsumed executable lowering node`, raised in `B/IR/Generated/TypedCirProjection.Generated.cs:104`. *Workaround* (from the
    ktor port)*:* a top-level `val`. *Code:* the suspend lambda lowering probably does not visit constructor delegation arguments.
21. `target assembly owner 'System.Runtime' for type 'KeyValuePair`2' matched 0 compile references`, raised in
    `toolchain/ilemit/TargetReferenceUniverse.cs:75`. *Workaround:*
    `val e = x.GetEnumerator(); while ((e as System.Collections.IEnumerator).MoveNext()) { … e.Current … }`. *Code:* the lookup
    compares with the simple assembly name but receives the full display name (confirmed by the message). The full name
    probably comes from `B/Lowering/Collections/ProjectedNativeIterator.cs`, which is new since 0.9.37.
22. `TypeInitializationException` with a `NullReferenceException` inside, on first use. Kotlin/JVM 2.5.0 runs the same program
    correctly. *Workaround:* pass the object as an argument or receiver. *Code (confirmed in the CIR):* the static `INSTANCE`
    field is set to `new X()`, and that constructor runs the initializers (`K/BirEmitterDeclarations.kt:2341`).
23. `TypeLoadException: Method 'get_key' in type 'Entry`2' ... does not have an implementation`. *Workaround:* make both type
    arguments generic. *Code:* the class has a bridge for `Map.Entry.get_key` but none for `MutableEntry` (seen in the CIR). In
    bug 2 no bridge is generated at all, so this is probably a separate fault in the same area.

Not a compiler bug, not checked here: `Any::class.serializer()` in DotKtX.Serialization 0.1.0 is reported to return the
serializer of `Nothing` instead of failing.

`issues/` has one minimal program per bug for bug reports. `issues.sh <sdk>` runs them exactly as they are.

## Real code

`real/` builds the actual libraries at pinned commits: Compose AnimationCore (bug 2: `SpringSpec`, `TweenSpec` and
`KeyframesSpec` have no `vectorize` on 0.9.41) and kotlinx-datetime (bug 14, then bug 7 in `LocalDateTime.parse`).

`tools/find-dotkt-bugs.py` (from the libs lane) finds affected sources for bugs 1, 7, 8, 16 and 17 in JSON BIR. Checked against
the repros here: it reports every failing site, plus a few that happen to work.
