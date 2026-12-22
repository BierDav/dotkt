# Retest of the DotKt 0.9.37 port bugs on 0.9.41

PRELIMINARY (first local runs, macOS arm64, .NET 10.0.15). `run.sh <repro> [sdk]` builds and runs one repro; the
`retest` workflow runs each as its own job. "Control" is the same repro on 0.9.37: a repro that also passes there does
not show the original bug, so its bug is "not reproduced", not "fixed".

| Bug | Repro | 0.9.37 control | 0.9.41 |
|---|---|---|---|
| 1 Int+Long compared with Int | 01a, 01b | broken | **still broken**, InvalidCastException Int64 -> Int32 (Double/Int is fixed) |
| 2 Generic bridge (vectorize) | 02a-02d | passes | not reproduced yet |
| 3 Extension property on CharSequence | 03a, 03b | build error | **worse: builds, then returns garbage or crashes with AccessViolationException** |
| 4 `.name` on a function reference | 04a, 04b, 04c | broken | **still broken** (direct, local variable, parameter); property references work |
| 5 expect subclass, actual-only abstract member | 05 | broken | **still broken** |
| 6 Default argument reads an internal companion | 06 | broken | **still broken** |
| 7 LocalDateTime.parse | - | - | running |
| 8 GetContextAsync().await() in a loop | 08 | passes | not reproduced yet |
| 9 suspendCancellableCoroutine splice | 09a, 09b | broken | **still broken** |
| 9 Reified closure in a suspend function | 09d | passes | not reproduced yet |
| 9 Constructor reference to a private nested class | 09c | broken | **still broken**, MethodAccessException |
| 10 callsInPlace / missing return across assemblies | 10b, 10c | broken | **fixed** |
| 10 Missing return inside one assembly | 10a | passes | not reproduced yet |
| 11 Boolean/Double text | 11 | True, 4 | True, 4 (documented behaviour) |
| extra: `::InnerClass` over a delegated generic interface (coil) | 12 | broken | **fixed** |
| extra: `coroutineContext[CompanionKey]` inference (Compose) | 13 | passes | passes |
