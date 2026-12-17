# Mixed-width numeric comparison casts (wave 2, w2-dotkt-numeric-cast)

Status: **repro only, no fix yet** (time box: 9 minutes, no local build ran).

## Repro

`tests/basic/fixtures/MixedWidthNumericCompareTests.kt`:

```kotlin
fun gt(pos: Int, count: Long, limit: Int) = pos + count > limit      // InvalidCastException Int64 -> Int32
fun ge(distance: Double, previous: Int) = distance >= 4 * previous    // InvalidCastException Double -> Int32
```

Seen downstream in BierDav/coil (`clr/tests/LongIntCompareRepro`), BierDav/ktor, BierDav/MaterialKolor.
The fixture has not been run yet; run it with the Basic test category in CI.

## Where to look

- kotc (`toolchain/kotc/src/main/kotlin/kotc/backend/BirEmitterCalls.kt`, the `name == "compareTo"` block
  near line 1253): a primitive `x.compareTo(y)` is NOT lowered in kotc. It emits the plain member call
  `callInstance kotlin.<Prim>.compareTo`. The comment there says bir2cir maps a primitive owner to
  `clrInstance System.<Prim>.CompareTo`. `a > b` on primitives is FIR `compareTo(...) > 0` (or an
  `IrBuiltIns.greater*` intrinsic per operand type).
- bir2cir: the primitive-compareTo → `System.<Prim>.CompareTo` routing (search `Program.cs` near line 1034
  and `Lowering/Values/ComparableRepresentationLowering.cs`).
- ilemit: `toolchain/ilemit/Emitter.Expressions.cs` (CompareTo on generic receivers near line 181).

## Hypothesis

Kotlin's primitive `compareTo` has one overload per operand type (`Int.compareTo(Long)`,
`Long.compareTo(Int)`, `Double.compareTo(Int)` and so on). The routing to the CLR picks
`System.<ReceiverPrim>.CompareTo` by the **receiver** type only. Either:

1. it binds `System.Int32.CompareTo(Int32)` and then converts or unboxes the Long/Double argument as Int32
   (an `unbox.any int32` on a boxed Int64 gives exactly `InvalidCastException: Int64 -> Int32`), or
2. it binds `CompareTo(object)`, boxes the argument, and the CLR's own type check fails.

Fix direction: when the receiver and argument primitive types differ, widen both to the common Kotlin type
(Int/Long → Long, any integer and Float/Double → Double, as Kotlin's overloads specify) with `conv.i8`/`conv.r8`
before the call, or emit a plain `clt`/`cgt` on the widened values. Do this in bir2cir where the
primitive-owner routing happens, so kotc stays pure. Also check the `IrBuiltIns.greater/less*` intrinsic
path in kotc. It receives operands whose types the frontend already widened (`pos + count` is Long and
`limit` is Int, so FIR emits `Long.compareTo(Int)`). The bug can also be a missing implicit `toLong()` on
`limit` if kotc trusts the intrinsic's declared parameter type.

## Added finding (14:53)

`libraries/stdlib/clr/builtins/Primitives.kt`: `kotlin.Long` is `@ClrTypeAlias("System.Int64")`, and
the cross-width overloads are **bodyless** (for example `Long.compareTo(other: Int): Int` at line 1241, and
the same for Int/Double/…). So every `Long.compareTo(Int)` / `Double.compareTo(Int)` /
`Int.compareTo(Long)` depends on bir2cir binding it to a BCL member of the receiver's alias.
`System.Int64` has only `CompareTo(Int64)` and `CompareTo(Object)`. A selection by name and receiver
gives one of these:
- `CompareTo(Object)` with a boxed Int32. The CLR throws `ArgumentException` here, so this is the less
  likely case.
- `CompareTo(Int64)` with the Int32 argument passed through a BirCast (`Convert` in
  `ComparableRepresentationLowering.Helper` builds `BirCast(argumentType, other)`). If that cast lowers to
  `unbox.any` on a boxed value, the result is exactly `InvalidCastException`.

The cheapest fix is in the stdlib, not the compiler: give the cross-width overloads real Kotlin bodies
that widen first. This keeps the compiler pure.

```kotlin
public actual operator fun compareTo(other: Int): Int = compareTo(other.toLong())     // in Long
public actual operator fun compareTo(other: Long): Int = toLong().compareTo(other)    // in Int
public actual operator fun compareTo(other: Int): Int = compareTo(other.toDouble())   // in Double
```

Check first that bir2cir prefers a declaration body over the alias binding for these members. Next
step: build `tests/basic` with only the new fixture and dump the CIR for `gt` (`--dump-cir`) to see which
`CompareTo` overload bir2cir binds.
