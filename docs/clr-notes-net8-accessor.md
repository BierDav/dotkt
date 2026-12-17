# .NET 8: [UnsafeAccessor] on generic owners (wave 2, w2-dotkt-net8-accessor)

Analysis only — no code change landed in the 9-minute wave-2 window. Branch `clr/net8-accessor` (from `clr/net8`).

## Symptom
On .NET 8 (Tizen TizenFX 12), DotKt output throws
`BadImageFormatException: Invalid usage of UnsafeAccessorAttribute` in `kotlin.collections.ArrayDeque..ctor`.
.NET 8 supports `[UnsafeAccessor]` only on non-generic owners; generic owner/method support (re-declared
type parameters on a generic holder) is .NET 9+.

## Where it is produced
Not in ilemit — ilemit only emits CIR `extern` (bodyless) methods as-is:
- `toolchain/ilemit/Emitter.Assembly.cs:285` (bodyless extern = caller-side UnsafeAccessor),
  `Emitter.Bodies.cs:435`, `Emitter.Expressions.cs:715` (field-projection accessors).

The decision is in bir2cir:
- `toolchain/bir2cir/Binding/Interop/UnsafeAccessorLowering/UnsafeAccessorLowering.cs` — header comment: when
  ownership lowering moves a frontend-valid caller into another CLR TypeDef/assembly and direct access becomes
  illegal, put a private extern `[UnsafeAccessor]` on the caller. Owner generic params are re-declared on a
  *synthesized generic holder* (`UnsafeAccessorLowering.Source.Builders.cs:62`) — this is the .NET-9-only shape.
- Kinds: methods `…Source.Methods.cs` (method/ctor/delegate), fields `…Source.Fields.cs`, super calls
  `…Source.Super.cs`.
- Also referenced by `NullableTvErasureCallRealign.Unsafe.Source.cs`, `FBoundStarProjectionErasure/ProjectedCallableEntries.cs`,
  `DeclarationIdentityBinding.Local.Source.cs:183`, `DeclarationSignatureIdentity.Source.cs:27`.
- kotc side carrying the generic frames into BIR: `kotc/backend/BirEmitterCalls.kt`, `BirEmitterExpressions.kt`,
  `BirEmitterDeclarations.kt`.

## Proposed fix (target framework < 9, owner or method generic)
Likely (not verified) most such edges are **same-assembly** (ArrayDeque's ctor touching private members of its own nested/companion
types after ownership lowering moved code between TypeDefs). Options, cheapest first:
1. **Same assembly → widen instead of accessor.** In `UnsafeAccessorLowering`, when `TargetFramework < net9` and
   the target is local (`…has no selected local MethodDef/FieldDef` paths already distinguish local vs referenced)
   and the owner or method is generic, change the target's CIL accessibility to `assembly` (internal) and emit a
   direct `call`/`ldfld`/`newobj` instead of an extern. Not verified that Kotlin
   visibility metadata stays correct after the CLR access widens (contradicts the "No target declaration is widened" invariant, so gate it on net<9 only).
2. **Cross assembly, generic owner** → emit `[assembly: IgnoresAccessChecksTo("<target>")]` on the caller assembly
   and a direct reference. Reportedly CoreCLR honors an `IgnoresAccessChecksToAttribute` the caller defines (matched by name);
   not verified on .NET 8 here. Needs a polyfill attribute type emitted into the assembly (like
   `tests/special/native-enum-order/fixture/InternalPolyfill.cs`).
3. Non-generic owners keep `[UnsafeAccessor]` (works on .NET 8).

Checked: bir2cir and kotc have **no** target-framework input today (no TargetFramework/net9 reference in
`toolchain/bir2cir` or `toolchain/kotc/src`); only ilemit writes `TargetFrameworkAttribute`
(`Emitter.Assembly.cs:68`). The stdlib split (`libraries/stdlib/clr-net9` vs `clr-pre-net9`) is a source-set
switch. So the fix first needs a new bir2cir option (e.g. `--target-framework-major`) passed from the SDK.

## The 3 net9+ APIs
- `OrderedDictionary<,>`: `libraries/stdlib/clr-net9/kotlin/collections/OrderedMapClr.kt:17`
  (`toClrOrderedDictionary`) — already split into `clr-net9`; only tests under `tests/interop/**` use it on net9.
- `Array.CreateInstanceFromArrayType`: replaced below net9 by
  `libraries/stdlib/clr-pre-net9/kotlin/collections/ArrayFactoryClr.kt` (done on `clr/net8`).
- `Delegate.HasSingleTarget`: `libraries/stdlib/clr/DotKt/Runtime/CompilerServices/NominalFunction.kt:69`
  (`@ClrIntrinsic("get_HasSingleTarget")`) — still in the shared `clr` stdlib; needs a pre-net9 version,
  e.g. `GetInvocationList().Length == 1` (allocates) or `Delegate.Target`/`Method` comparison.

## Next steps
Implement option 1 in `UnsafeAccessorLowering` gated on TFM < 9, add a `tests/ir/lowering` case for a generic
owner on net8, and a pre-net9 `NominalFunction.hasSingleTarget`.
