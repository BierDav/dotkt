# Generic-method covariant bridges through two interface levels (wave 2, w2-dotkt-vectorize)

Status: **analysis + repro only, no fix, not verified by a build** (the 9-minute wave-2 time box ran out).

## Symptom
AnimationCore (compose v1.13.0) `SpringSpec<T>` fails to load:
`TypeLoadException: Method 'vectorize' in type SpringSpec`1 does not have an implementation`.

Shape (repro: `tests/repros/generic-bridges/Repro.kt`):
- `AnimationSpec<T>.vectorize<V>(TwoWayConverter<T,V>): VectorizedAnimationSpec<V>` (grandparent slot)
- `FiniteAnimationSpec<T> : AnimationSpec<T>` overrides it abstractly, return narrowed to `VectorizedFiniteAnimationSpec<V>`
- `SpringSpec<T> : FiniteAnimationSpec<T>` overrides, return narrowed again to `VectorizedSpringSpec<V>`

The CLR needs a MethodImpl (or same-signature virtual) in `SpringSpec`1` for **both** interface slots, each with
its own return type. The missing one is almost certainly the grandparent `AnimationSpec`1::vectorize``1` slot.

## Where the bridge is made
`toolchain/bir2cir/Lowering/Generics/CovariantInterfaceReturnBridge.Source.cs`, loop around lines 78-140
(per implemented interface application, per slot, find the one implementing method, emit a bridge + `BirMethodImpl`
via `MethodImplDescriptor` ~line 407; ilemit writes it in `toolchain/ilemit/Emitter.MethodImpl.cs`).

Candidate filter (line ~106):
```
(slotId != null && application.Args is not { Length: > 0 }
        && method.SignatureOverrideDeclarations.OrEmpty().Contains(slotId)
    || method.Overrides.OrEmpty().Any(SelectsSlot))
```
Hypothesis (most likely root cause):
1. For a **generic** interface application (`AnimationSpec<T>` has Args), the first branch
   (`SignatureOverrideDeclarations`, which includes transitive overridden declarations) is disabled by
   `application.Args is not { Length: > 0 }`.
2. So the slot is only matched through `method.Overrides` edges with `SelectsLocalMethodSlot`
   (`SupertypeGraph.cs:118`), which compares `edge.(Physical)DeclarationId == slotId`. Kotlin records only the
   **direct** overridden symbol (`FiniteAnimationSpec.vectorize`) for `SpringSpec.vectorize`, so for the
   `AnimationSpec<T>` slot `candidates.Length == 0` -> `continue` -> no bridge, no MethodImpl.
3. `FiniteAnimationSpec` cannot supply it either: it is an interface and its override is abstract
   (`owner.Kind == "interface" && method.Abstract` is excluded), so no default-interface bridge exists.
4. Non-generic classes/interfaces go through branch 1 and work, which matches "single-file repros pass"
   when they lack a type parameter on the interfaces. Method arity (`<V>`) only adds the extra
   `SameSourceMethodTypeParameterShape` check; it is probably not the cause on its own.

## Suggested fix (untested)
In the candidate filter, for generic applications also accept a method whose transitive override chain reaches
`slotId` *through the selected application*: walk `method.Overrides` -> overridden declaration's own `Overrides`
(the intermediate interface's abstract `vectorize`), substituting the intermediate interface's type arguments
(`FiniteAnimationSpec<T>` -> `AnimationSpec<T>`) and checking `SelectsLocalApplication` against `application`.
Alternatively, when an abstract interface override narrows the return (FiniteAnimationSpec), emit a
default-interface bridge for the grandparent slot in that interface (`AnimationSpec::vectorize` -> calls
`FiniteAnimationSpec::vectorize`), which fixes every implementor at once and also cross-assembly implementors.

## Next steps
1. Build the repro with kotc + ilemit, `monodis`/`ildasm` SpringSpec`1, confirm which MethodImpl is missing.
2. Add the transitive-edge check above; run only the generics/bridge test category.

## Open question for step 2 (checked last, not resolved)
kotc's `toolchain/kotc/src/main/kotlin/kotc/backend/BirEmitterDeclarations.kt:340-362` walks `overriddenSymbols`
transitively (`consider(it.owner)`) for some edges, so the `Overrides` list *may* already carry the grandparent
`AnimationSpec.vectorize`. If it does, the hypothesis above is wrong at step 2 and the miss is instead in
`SelectsLocalApplication` (`SupertypeGraph.cs:123`): for the grandparent edge `SourceOverrideApplication` is
`AnimationSpec<T>` as seen *from FiniteAnimationSpec*, and the projection check (`RepresentsSelectedApplication`)
may not map it to SpringSpec's `AnimationSpec<T>` application. Dump the BIR of the repro (`Overrides` of
`SpringSpec.vectorize`) to choose between the two.
