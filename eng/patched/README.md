# Temporary patched DotKt packages

DotKt @sdk-published@ with fixes that upstream has not released yet, and tmyt's DotKtX libraries rebuilt with it. Unofficial
and temporary: once upstream releases the fixes, consumers go back by changing version numbers and one feed.

## Versions

All packages of build N end in `-bierdav.N`. Use one N everywhere.

| Package | This build | Published version it replaces |
|---|---|---|
| `DotKt.Sdk`, `.Sdk.Mpp`, `.Toolchain`, `.Stdlib`, `.Templates` | `@sdk@` | @sdk-published@ |
| `DotKtX.AtomicFU` | `@atomicfu@` | @atomicfu-published@ |
| `DotKtX.Coroutines` | `@coroutines@` | @coroutines-published@ |
| `DotKtX.AndroidX.Annotation`, `.Collection`, `.Compose.Runtime`, `.Compose.Runtime.Annotation` | `@compose@` | @compose-published@ |
| `DotKtX.Serialization.Core`, `.Json` | `@serialization@` | @serialization-published@ |
| `DotKtX.AndroidX.Compose.Compiler` | not rebuilt; 2.4.21 from upstream's feed | |

These versions satisfy a dependency on the published version and sort below the next upstream release and its release
candidates, as in `0.9.41` < `0.9.42-bierdav.1` < `0.9.42-rc1` < `0.9.42`. A fourth number (`0.9.41.1`) is not possible:
the assembly version is the package version plus `.0`.

DotKt 0.9.x has no stable binary interface. The packages depend on the exact `DotKt.Stdlib` they were built with, so
**every Kotlin library in an application must be rebuilt with the same build**, and the upstream packages above must
not be mixed in. A leftover shows up as NU1107, NU1605 or NU1608 on restore.

## Use it

1. Download one build into a folder. The packages are assets of the release
   [`ci-clr-patched-sdk`](https://github.com/BierDav/dotkt/releases/tag/ci-clr-patched-sdk); published packages are
   never replaced or removed.

   ```bash
   gh release download ci-clr-patched-sdk -R BierDav/dotkt -D patched-feed -p '*-bierdav.@build@.nupkg'
   ```

   Without `gh`: `https://github.com/BierDav/dotkt/releases/download/ci-clr-patched-sdk/<id>.<version>.nupkg`.
2. Add the folder to `NuGet.config` and keep the other sources. The path is relative to that file, and the folder
   must exist. Don't commit it.

   ```xml
   <add key="patched" value="patched-feed" />
   ```

   If the file has a `packageSourceMapping`, also map `DotKt.*` and `DotKtX.*` to `patched`, beside the existing entries.
3. In `global.json`, set `DotKt.Sdk` and `DotKt.Sdk.Mpp`. They select the matching toolchain and standard library.
   Change `Sdk="DotKt.Sdk/<version>"` attributes and a `DotKtVersion` property too, if there are any.
4. Set the versions of the `DotKtX.*` references, and rebuild every Kotlin library with a new version of its own.
   NuGet caches by version, so the same version must never have different content.

## Known limits

These worked in build 5 and behave as in upstream 0.9.41 again since build 6. Build 5 changed them for every program, and
that broke others. They concern an object of a class that implements a function type, such as
`class Plus(val n: Int) : (Int) -> Int`; lambdas are not affected.

- Passing the object directly to a .NET collection of functions: `List.Add(obj)` and `Queue.Enqueue(obj)` throw
  ArrayTypeMismatchException. `Dictionary.Add("a", obj)` stores it, but calling `dict["a"]` throws InvalidCastException.
  Use a variable of the function type: `val f: (Int) -> Int = obj; list.Add(f)`.
- A function read through `List<*>` is the delegate and not the object: `(list as List<*>)[0] === obj` is `false`, and
  its `toString()` is that of the delegate. Calling it works.
- `list.contains(obj)` is `false` and `list.indexOf(obj)` is -1 on a `MutableList<(Int) -> Int>`.
- Two maps whose values are equal objects of such a class are not equal.

## Go back

When upstream has released the fixes: set the versions in steps 3 and 4 to the upstream ones, remove the `patched`
source and its mapping, delete the folder, and rebuild. Nothing else depends on this build. Afterwards the branches
`clr/patched*`, the tags `patched-*` and the release can be deleted, as can `clr/patched` in
BierDav/dotktx.{atomicfu,coroutines,compose,serialization}.

## Make a new build

`branches.txt` on branch `clr/patched-packaging` lists the base and what is merged onto it. That branch also holds this
guide and the workflows; it is merged last, like any fix.

```bash
python3 eng/patched/build.py           # try the merge
python3 eng/patched/build.py --push    # new build number: push, run the full gate, publish
```

- Every branch becomes one merge commit. The script adds up the raised test counts and keeps both sides where two
  branches insert tests at the same place. Other conflicts are decided in `resolutions.txt`; it stops at a new one.
- `verify` runs the complete gate. The libraries build and run their own tests beside it. `consumer/` is an application
  that uses all of them. Nothing is published unless the gate succeeds
  and that application runs.
- Don't edit the resulting branch. Each build starts from the base again; its commit is tagged `patched-<version>`.

When upstream releases a part of the fixes, try `--base v0.9.42 --without <branches it contains>`. Then change the base
and the branches in `branches.txt` (a `fix/` branch is written for upstream's main and can fit better than its
backport), and the commits in `libraries.txt` to tmyt's releases for that DotKt version. The
versions follow: a build on 0.9.42 is `0.9.43-bierdav.N` on branch `clr/patched-0.9.42`.
