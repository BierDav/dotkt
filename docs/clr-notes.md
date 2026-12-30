# CLR notes: running DotKt output on Samsung Tizen TVs (workstream dotkt-net8)

Branch `clr/net8` of BierDav/dotkt. CI: `.github/workflows/net8.yml`. Packages are published to the rolling
prerelease `ci-clr-net8`.

## Which .NET does a Tizen 9 TV run? (read this first)

The program brief assumed that Tizen 9 / TizenFX 12 means .NET 8. The sources say otherwise:

| Tizen | TizenFX API | TFM (Samsung/TizenFX README) |
|---|---|---|
| 8.0 | 11 | `net6.0-tizen8.0` |
| **9.0** | **12** | **`net6.0-tizen9.0`** |
| 10.0 | 13 | `net6.0-tizen10.0` |
| 10.1 | 14 | `net8.0-tizen10.1` |
| 11.0 | 15 | `net8.0-tizen11.0` |

Community reports from Tizen 9 TVs (S90D, ARMv7, kernel 5.4) show the device runtime as **.NET 6.0.9**. Apps
start through `/usr/bin/dotnet-loader` (or `dotnet-launcher-inhouse`). `/usr/bin/dotnet` is a small Samsung launcher,
not the upstream host. Nothing found shows .NET 8 on Tizen 9 TVs.

Why it matters: an assembly compiled against the net8.0 reference pack references `System.Runtime, Version=8.0.0.0`.
A .NET 6 runtime refuses to load it (`FileLoadException`) before any code runs. So:

- **net8.0** (this branch, published) covers Tizen 10.1+ devices and is the base for the options below.
- **net6.0** is what a Tizen 9 TPK built against TizenFX 12 needs. The CI has an experimental `net6.0` leg that
  builds the stdlib against the net6 reference pack and records what still breaks (see "net6 blockers").
- Verify on a real TV before committing to either: run `dotnet-loader`'s app, then log `Environment.Version`
  and `RuntimeInformation.FrameworkDescription` from a tiny C# TPK.

## What changed for net8.0

- `packaging/DotKt.Sdk/Sdk/Sdk.props`: `DotKtSupportedTargetFrameworkVersion` is now `v8.0;v9.0;v10.0;v11.0`. A
  `<TargetFramework>net8.0</TargetFramework>` (also platform-qualified, e.g. `net8.0-tizen10.1`) passes
  `DOTKTSDK001`. `tests/packaged-sdk/net11/run.sh` now uses net7.0 as its rejected TFM.
- `scripts/lib.sh`: the stdlib build is driven by `DOTKT_TFM` (default `net10.0`). The moniker and runtime version
  are derived from it (`DOTKT_TFM=net8.0` gives `.NETCoreApp,Version=v8.0` and `8.0.0`). The framework reference set,
  and so the projected framework KLIBs and the stdlib's assembly references, come from
  `packs/Microsoft.NETCore.App.Ref/<ver>/ref/$DOTKT_TFM`.
- Version-gated stdlib sources, picked up by `collect_stdlib_sources`:
  - `libraries/stdlib/clr-net<N>/` is compiled only when the target is net<N> or later.
  - `libraries/stdlib/clr-pre-net<N>/` is compiled only below net<N> (the fallbacks).
- .NET 9+ BCL APIs found in the stdlib, with what was done about each:
  - `System.Collections.Generic.OrderedDictionary<K,V>` (`ClrNativeOrderedMap`, `Map.toClrOrderedDictionary()`)
    moved to `clr-net9`. It does not exist below net9.
  - `System.Array.CreateInstanceFromArrayType` (used by `arrayOfNulls(reference, n)` and `Array.copyOf`) is now
    `dotktCreateArrayLike`. On net9+ it stays the AOT-safe intrinsic (`clr-net9`). Below net9 it is
    `Array.CreateInstance(arrayType.GetElementType()!!, n)` (`clr-pre-net9`).
- The compiler (bir2cir, ilemit) hardcodes none of these APIs. ilemit already takes the target framework from the
  reference set and the moniker, not from its own net10 host. The tools still build and run on .NET 10. Only the
  *outputs* target net8.
- `scripts/pack-nuget.sh` and the `DotKt.Stdlib` nuspec put the dll at `lib/$DOTKT_TFM`. A net8.0 stdlib lands at
  `lib/net8.0`, which NuGet also picks for net9, net10 and net11 apps, so one package serves all of them.

## net6 blockers (for a Tizen 9 / API12 TPK)

APIs that appear in .NET 7 (missing on .NET 6), bound with `@ClrIntrinsic`:

- `System.Double.Hypot`, `System.Double.ExpM1`, `System.Double.LogP1`, and the same three on `System.Single`
  (`kotlin/util/MathClr.kt`). They are `@InlineOnly`, so the BCL call is emitted into *user* IL. A gated
  `clr-pre-net7` source set would replace them with Kotlin bodies: `exp(x)-1` / `ln(1+x)` is what .NET's own
  `ExpM1` / `LogP1` do, and hypot needs scaling.
- `System.Diagnostics.Stopwatch.GetElapsedTime(long)` (`kotlin/time/MonoTimeSourceClr.kt`). The fallback is
  `(GetTimestamp() - start) * TimeSpan.TicksPerSecond / Stopwatch.Frequency`.
- The `net6.0` CI leg also reports anything the frontend or ilemit reject when given the net6 reference pack
  (generic math interfaces such as `INumber<T>` and `IParsable`, static abstract interface members, and so on).
  Check that leg's `make pack` logs.

## Alternatives for running on a Tizen 9 TV

### A. Framework-dependent TPK on the device runtime (the main route)

The TPK carries the app's IL (DotKt output plus `DotKt.Stdlib.dll`) and native `.so` files (skiko) for P/Invoke.
It runs on the TV's own CoreCLR, the same way Avalonia's Tizen backend and flutter-tizen do. This needs the stdlib
and every DotKtX package built for the device's TFM: net6.0 on Tizen 9, net8.0 on Tizen 10.1+. Low risk, with no
runtime duplication. **Recommended.** The net8 work here is a strict prerequisite, and the net6 gap is a handful
of math and time fallbacks plus whatever the net6 CI leg reports.

### B. Self-contained .NET 10 inside the TPK

Not viable in practice:

- Tizen .NET apps are not started by a `dotnet` host that reads `runtimeconfig.json`. `dotnet-loader` is a
  preloaded *candidate process*: the system CoreCLR is already initialised (TPA = the device's framework plus
  TizenFX) before the app's assembly is chosen. A TPK cannot swap in its own `libcoreclr.so`.
- A second CoreCLR inside the same process (loading `libhostfxr`/`libcoreclr` 10 from the TPK and calling
  `coreclr_initialize`) is unsupported. Two PALs install signal handlers and claim the same process-wide state, so
  it would crash at random.
- A native executable as the TPK entry point (so it could host its own runtime) needs Samsung partner
  privileges, which third parties don't have.
- Size: a trimmed linux-arm .NET 10 runtime is roughly 30–70 MB per TPK.

Samsung did advertise self-contained apps in the 2017 Tizen .NET preview, but nothing current shows a TV launcher
that honours it.

### C. NativeAOT (linux-arm, 32-bit) `.so` loaded through P/Invoke from a .NET 6/8 runner

Technically viable, and the best fallback if A stalls on the device runtime:

- NativeAOT has supported `linux-arm` since .NET 9: `runtime.linux-arm.Microsoft.DotNet.ILCompiler` is on nuget.org
  for 9.0.0 through 11.0.x. `dotnet publish -r linux-arm -p:PublishAot=true -p:NativeLib=Shared` gives a
  self-contained `.so` with its own GC and runtime, exporting `[UnmanagedCallersOnly]` entry points.
- Loading a NativeAOT shared library into a process that already runs CoreCLR is a supported setup. It is an
  ordinary native library, and unlike option B it does not touch CoreCLR's PAL. The TPK's small C# runner (built
  against TizenFX 12, net6.0-tizen9.0) owns the window, GL surface and remote keys, and P/Invokes into
  `libapp.so`: init, frame, key and resize callbacks. Skiko's `libskiko.so` is linked or P/Invoked from inside
  the AOT image.
- Constraints:
  - Glibc baseline: cross-compile against a rootfs with glibc older than or equal to the TV's. Tizen 9 ships
    glibc 2.3x; confirm on the device.
  - Everything in the Kotlin/DotKt world must be trimming- and AOT-safe. The DotKt stdlib uses reflection
    (`ReflectionRuntime`, `Type.GetMethod`), `Array.CreateInstance`, and `MakeGenericType`-style paths; these
    need `DynamicDependency`/`DynamicallyAccessedMembers` annotations or must be avoided.
  - Compose's runtime has no `Reflection.Emit`, so it is not a problem.
  - Calls across the boundary are C-ABI only. Callbacks into the C# runner go through function pointers.
  - On ARMv7 the image is roughly 10–25 MB.
- Status: not yet tried in CI. Next step: an `aot-arm` job that publishes `tests/net8/hello` with
  `-p:PublishAot=true -r linux-arm`, cross-built in the `mcr.microsoft.com/dotnet/sdk:10.0` image plus an arm
  rootfs, and runs it under qemu.

**Ranking:** A on the device's TFM (net6 for Tizen 9, net8 for 10.1+), then C, with B ruled out.

## CI and verification

`.github/workflows/net8.yml`, triggered on push to `clr/net8` and on `workflow_dispatch`:

1. Pack job, a matrix over `net8.0` (published) and `net6.0` (experimental, `continue-on-error`). It bumps every
   version pin to `<prefix>-bierdav.<run>`, then runs `make pack` with `DOTKT_TFM` set. It then builds
   `tests/net8/hello` (collections, strings, data classes, BCL interop) and `tests/net8/coroutines` (`sequence {}`,
   `suspendCoroutine`/`startCoroutine` with a hand-written run loop). Both target that TFM and run on that .NET
   runtime on x64. The samples check `Environment.Version` and `AppContext.TargetFrameworkName`.
2. `arm32` job: runs the same dlls in `mcr.microsoft.com/dotnet/runtime:{8,6}.0` with `--platform linux/arm/v7`
   under qemu.
3. Publishes the net8.0 nupkgs plus a `VERSION` file to the release `ci-clr-net8`. Old assets are replaced.

## Consuming the packages (other workstreams)

```bash
mkdir -p dotkt-feed
gh release download ci-clr-net8 -R BierDav/dotkt -p '*.nupkg' -p VERSION -D dotkt-feed
DOTKT_VERSION=$(cat dotkt-feed/VERSION)    # e.g. 0.9.37-bierdav.3
```

- `nuget.config`: add `dotkt-feed` as a local source (map `DotKt.*` to it). `DotKtX.*` still comes from
  `https://dotkt.utatane.dev/nuget/index.json`.
- `global.json`: `"msbuild-sdks": { "DotKt.Sdk": "$DOTKT_VERSION", "DotKt.Sdk.Mpp": "$DOTKT_VERSION" }`.
- Project: `<TargetFramework>net8.0</TargetFramework>`. Libraries can multi-target `net8.0;net10.0`.
- Caveat: libraries already published for net10 (`DotKtX.Coroutines`, `DotKtX.AtomicFU` 0.9.14,
  `DotKtX.Compose*`) have only `lib/net10.0`. NuGet refuses them for a net8.0 app (NU1202). They must be rebuilt
  with this SDK for net8.0, which is a plain `TargetFramework` change, since they reference `DotKt.Stdlib` from
  this package set.
