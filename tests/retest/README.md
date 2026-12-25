# DotKt bugs hit by the ports: status on 0.9.41

Each directory is one small project that builds and runs on its own. A repro prints `PASS`/`FAIL` per check.

    tests/retest/run.sh <repro> [sdk]        # default 0.9.41; needs .NET 10 and Java 21

The whole table against another SDK, next to 0.9.41 (a version, a directory with packages, or a CI run with `ci-nuget-feed`):

    tests/retest/all.sh 0.9.41 build:5        # here; build:<n> = patched packages, run:<id> = packages of a verify run
    gh workflow run retest-packages.yml -R BierDav/dotkt --ref clr/retest-0.9.41 -f packages=build:5     # x64 and arm64

The `retest` workflow runs every repro as its own job on released 0.9.41 (red = bug still there) and on upstream main
(f8eb23398, packed from source). "0.9.37" is the control: a repro that passes there would not show the original bug.
The last column compares the published beta with 0.9.41, see [below](#0942-beta1).

| # | Bug | Repro | 0.9.37 | 0.9.41 | main | 0.9.42-beta1 |
|---|---|---|---|---|---|---|
| 1 | Arithmetic with a narrower left operand, compared directly (tmyt/dotkt#2631) | 01a, 01c, 01d | broken | **broken** | **broken** | unchanged |
| 2 | Covariant generic override (vectorize), see below for the trigger | 02e, 02g, 02h, 02f (across assemblies) | broken | **broken** | **broken** | unchanged |
| 3 | Extension property on `CharSequence` | 03a, 03b | build error | **broken, worse: garbage or crash** | **broken** | unchanged |
| 4 | `.name` on a function reference: direct, local, parameter, after a generic call (tmyt/dotkt#2727) | 04a, 04b, 04c, 04e | broken | **broken** | **broken** | unchanged |
| 5 | expect subclass checked against an actual-only abstract member (tmyt/dotkt#2745) | 05 | broken | **broken** | **broken** | unchanged |
| 6 | Default argument reads another assembly's internal companion (tmyt/dotkt#2723) | 06 | broken | **broken** | **broken** | unchanged |
| 7 | `Int? ?: Int?`, `"${intOrNull ?: "??"}"` (LocalDateTime.parse) (tmyt/dotkt#2632) | 07 | broken | **broken** | **broken** | unchanged |
| 8 | Suspend call in `try` in a loop runs once (GetContextAsync loop) (tmyt/dotkt#2624) | 08e, 08d, 08c | broken | **broken** | **broken** | **fixed** |
| 9a | Imported inline suspend fun with a capturing lambda (suspendCancellableCoroutine) (tmyt/dotkt#2734) | 09f, 09a | broken | **broken** | **broken** | unchanged |
| 9b | Inline suspend fun, lambda reads an imported generic class's property (sleepWhile) | 09g | broken | **broken** | **broken** | unchanged |
| 9c | Constructor reference to a private nested class (tmyt/dotkt#2722) | 09c | broken | **broken** | **broken** | unchanged |
| 10 | `callsInPlace` and "missing return" across assemblies | 10b, 10c | broken | fixed | fixed | fixed |
| 11 | `True`, `4` as text | 11 | by design | by design | by design | by design |
| 12 | `::InnerClass` over a delegated generic interface (coil) | 12 | broken | fixed | fixed | fixed |
| 14 | Class implementing `ComparableTimeMark` | 14 | works | **broken, regression** | **broken** | **fixed** |
| 15 | Discarded `T?` result of a suspend lambda (`runBlocking { withTimeoutOrNull … }`) | 15 | broken | **broken** | **broken** | unchanged |
| 16 | `s.substring(n)` passed directly to a stdlib function that takes a `CharSequence` | 16 | broken | **broken** | **broken** | unchanged |
| 17 | Function value or function reference (not a lambda literal) converted to a Kotlin `fun interface`: `flow.collect(meter::update)`, `sortedWith(::byLength)` | 17, 17b, 17d, 17e, 17f | broken | **broken** | **broken** | unchanged |
| 17c | A lambda converted to a `fun interface` with a `@Composable` method (`TextFieldDecorator`, every `BasicTextField`): bug 17 in code from the Compose plugin | 17c | broken | **broken** | BLOCKED | unchanged |
| 18 | Generic interface method with function-typed parameters and stack arguments, x64 JIT only | 18 | broken | **broken** | **broken** | unchanged |
| 19 | `try { return block() } finally {}` in an inline function, inlined into a suspend lambda | 19 | broken | **broken** | **broken** | unchanged |
| 20 | Suspend lambda, or reference to a suspend function, in the arguments of `this(...)` or a superclass constructor, also `object : Base({ … })` | 20 | broken | **broken** | **broken** | unchanged |
| 21 | `for` over a .NET type that is `IEnumerable<KeyValuePair<K, V>>` | 21 | works | **broken, regression** | **broken** | **fixed** |
| 22 | Initializer of an `object` or companion runs code that reads the same object, also in a default argument (every `AnimatedContent`) | 22 | broken | **broken** | **broken** | unchanged |
| 22b | A lambda of an inline function in the initializer of a companion or an object calls a function of it, which reads one of its properties: `val all = names.map { entry(it) }` | 22b | broken | **broken** | **broken** | unchanged |
| 23 | Class implementing `MutableMap.MutableEntry<String, V>`, one argument fixed and one generic (tmyt/dotkt#2728) | 23 | broken | **broken** | **broken** | unchanged |
| 24 | `x?.genericCall()` that returns a nullable number or Boolean (`map?.get(k)`), see below for the rule (tmyt/dotkt#2632) | 24 | broken | **broken** | **broken** | unchanged |
| 24b | The same with a nullable function value: `f?.invoke(3)` that returns `Int?` or `Long?` (tmyt/dotkt#2632) | 24b | broken | **broken** | **broken** | unchanged |
| 25 | `a.containsAll(b.map { … })`: an argument computed by an inline function | 25 | works | **broken, regression** | **broken** | unchanged |
| 26 | `nullableEnum!!.ordinal` and comparisons with it, always 1 (tmyt/dotkt#2633) | 26 | broken | **broken** | **broken** | unchanged |
| 26b | The same in code from the Compose plugin: enum parameters that are nullable or have a default (tmyt/dotkt#2633) | 26b | not run | **broken** | BLOCKED | unchanged |
| 27 | `finally` skipped or run twice when another thread resumes the coroutine very early (tmyt/dotkt#2634) | 27 | broken | **broken** | **broken** | unchanged |
| 28 | Suspend function: `?: return`, `?: throw`, `!!` in a `for` over a range or an array run once, before the loop (tmyt/dotkt#2637) | 28 | broken | **broken** | **broken** | unchanged |
| 28b | The same when the expression uses the loop variable (also `repeat { … return … }`): build error (tmyt/dotkt#2637) | 28b | broken | **broken** | **broken** | unchanged |
| 29 | `x as? SomeEnum`, also for .NET enums | 29 | broken | **broken** | **broken** | unchanged |
| 30 | `@Serializable class C<T : Bound>`: the generated serializer has no bound | 30 | not run | **broken** | BLOCKED | unchanged |
| 31 | `x?.Value` on a .NET getter that returns `[MaybeNull] T`, with a primitive `T` (`ThreadLocal<Int>`, `AsyncLocal<Int>`) (tmyt/dotkt#2730) | 31 | broken | **broken** | **broken** | unchanged |
| 32 | Any call of a function with `<T : Int?>` or `<T : SomeEnum?>` (tmyt/dotkt#2729) | 32 | broken | **broken** | **broken** | unchanged |
| 33 | A `suspendCoroutineUninterceptedOrReturn` block reads a local after another thread has resumed the coroutine | 33; control 33c | broken | **broken** | **broken** | unchanged |
| 33b | `await()` on a struct awaiter that reads its own fields after scheduling the continuation | 33b | broken | **broken** | **broken** | unchanged |
| 34 | `===` with a nullable enum or number: true for different values, false for the same entry | 34 | broken | **broken** | **broken** | unchanged |
| 34b | `===` with an enum as `Any` or generic `T`: false for the same entry; `AtomicReference.compareAndSet` on it never succeeds, `update` never ends | 34b | broken | **broken** | **broken** | unchanged |
| 34c | The same in Compose: `PausedComposition.resume` always throws; atomicfu `compareAndSet` and `update` | 34c | not run | **broken** | BLOCKED | unchanged for atomicfu; `resume` passes with our Compose sources, which work around it |
| 35 | `i as? Int` when `i` is already an `Int?` (ends the process, exit code 139) or an `Int` | 35 | broken | **broken** | **broken** | unchanged |
| 36 | `.name` and `.ordinal` of a nullable enum that is null, without a check (compiler plugins, suppressed errors) | 36 | broken | **broken** | **broken** | unchanged |
| 37 | A local function that writes a captured `var`, called with a suspend call in an argument | 37 | broken | **broken** | **broken** | unchanged |
| 38 | `break` or `continue` in the condition of a `do … while` (tmyt/dotkt#2743) | 38 | broken | **broken** | **broken** | unchanged |
| 39 | A spread argument with a suspend call behind it, `f("a", *list, fetch())` | 39 | works | **broken, regression** | **broken** | unchanged |
| 40 | `CharSequence` as a type argument: `1 to text`, `map.getValue(k)`, `list.filter { }`, member `tool.id(text)`; `list.contains(text)` is false; a suspend `f<CharSequence>("abc")` (40b), any generic function when the project has its own `CharSequence` class (40c) (tmyt/dotkt#2707) | 40; 40b, 40c | broken | **broken** | **broken** | unchanged |
| 40d | A `CharSequence` through an ordinary generic function of the same project, `same(text).length` (tmyt/dotkt#2707) | 40d | works | works | **broken at 8cdcff085, new** | works |
| 41 | A local `List<*>` `var` that is assigned again is read as its first value's type | 41 | not run | works | not run | unchanged |
| 42 | `stackBuffer { }` as a later operand of an expression | 42 | not run | **broken** | not run | unchanged |
| 43 | A nullable Kotlin function passed to a .NET delegate parameter: build error | 43a, 43b | build error | **broken** | **broken** | unchanged |
| 44 | Any function value passed to a parameter `Function<*>` or `Function<*>?` (tmyt/dotkt#2731) | 44 | broken | **broken** | **broken** | unchanged |
| 45 | An object of a class that implements a function type: passed to star-projected members, erased writes, `remove` (tmyt/dotkt#2636) | 45 | partly: star-projected members work | **broken, regression** | **broken** | unchanged |
| 45b | The same object read from a collection (`list[0] === f`, `contains`, equal maps) or passed to `List<F>.Add` of .NET; a known limit | 45b | broken | **broken** | **broken** | unchanged |
| 46 | A function value that a generic call returns as `T?`, passed on directly: `call(f.takeIf { on })` (tmyt/dotkt#2639) | 46 | broken, but a setter works | **broken** | **broken** | unchanged |
| 47 | A local is taken for another one with the same generated name: build error (tmyt/dotkt#2635) | 47 | build error | **broken** | **broken** | unchanged |
| 48 | `size`, `isEmpty()` and `[i]` through `List<T>` use reflection on every call: about 900 bytes (tmyt/dotkt#2638) | 48 | broken | **broken** | **broken** | unchanged |
| 49 | A default argument that uses a `MutableList<*>` or `MutableMap<String, *>`, in a function or class with a type parameter: kotc stops | 49 | works | **broken, regression** | **broken** | unchanged |
| 50 | A star-projected local of a .NET list with two list types or none, initialized by a cast, captured, or assigned in a local function | 50 | broken | **broken** | **broken** | unchanged |
| 51 | An index or `contains` argument on a `List` with an early return, a condition, `try` or an inlined call: `list[i ?: return null]`, `list[list.count { … }]`; build error | 51a–51d, 51f, 51i–51k; controls 51e, 51g, 51h, 51l | works | **broken, regression** | **broken** | unchanged |
| 52 | `buffer[i] += x` and `buffer[i]++` on a `stackBuffer`: kotc stops (tmyt/dotkt#2744) | 52 | build error | **broken** | **broken** | unchanged |
| 53 | `is IntArray` and `as? IntArray` accept an array of enums; an array of unsigned numbers counts as the signed one | 53 | broken | **broken** | **broken** | unchanged |
| 54 | A suspend lambda that ends in a generic result `T?`, in a function with another return type: `withContext(io) { map[key] } != null`; the same fault as 15 and 19; 54b: `f<CharSequence> { "abc" }` in a project with its own `CharSequence` class | 54, 54b | broken | **broken** | **broken** | unchanged |
| 55 | A reference to an ordinary function as a suspend function: `flow.onEach(meter::update)`; 55b: to a local function, 55c: to an extension function, build error | 55, 55b, 55c | broken | **broken** | **broken** | unchanged |
| 56 | A suspend override, `open` member or interface default with its own type parameter that makes a suspend call and uses `T?`, builds a `List<T>`, or drops a generic result `T`: build error | 56; controls 56b | build error | **broken** | **broken** | unchanged |
| 57 | `x ?: return@f "abc"` in a lambda that returns `CharSequence`, in a project with its own `CharSequence` class | 57 | broken | **broken** | **broken** | unchanged |
| 58 | Reference to a property of type `T?` for a value type: `list.map(Box<Int>::value)` | 58 | works | **broken, regression** | **broken** | unchanged |
| 59 | A property reference as the result of a suspend lambda, used as a function: `val f: (Item) -> Int = start { Item::size }` | 59 | broken | **broken** | **broken** | unchanged |
| 60 | A suspend function value with a `CharSequence` parameter: a `StringBuilder` as the argument; 60b: also a `String`, in a project with its own `CharSequence` class | 60, 60b | broken; 60b works | **broken; 60b regression** | **broken** | unchanged |
| 61 | A suspend inline function with a `crossinline` suspend lambda, in a generic member of a generic class, when the lambda uses a value of both type parameters | 61; control 61b | broken | **broken** | **broken** | unchanged |
| 62 | `arrayOfNulls<Int>(n) as Array<Int>`, so also `combine(listOf(flows)) { array -> … }` with a value type | 62; 62b without coroutines | broken | **broken** | **broken** | unchanged |
| 63 | A string from a .NET member without nullable annotations, passed directly to a stdlib function that takes a `CharSequence`: `server.Text().split(" ")` | 63 | broken | **broken** | **broken** | unchanged |
| 64 | A lambda in a `catch` block of a suspend function reads the exception, and the block makes a suspend call: `catch (e: Exception) { withContext(main) { show(e.message) } }`: build error (tmyt/dotkt#2738) | 64 | build error | **broken** | **broken** | unchanged |
| 65 | A `crossinline` suspend lambda inside another one, in a function with two type parameters, when the inner one uses only one of them: build error (tmyt/dotkt#2742) | 65 | build error | **broken** | **broken** | unchanged |
| 66 | An `object` expression in a `for` loop, with an `if`, `when` or loop in one of its methods: build error | 66; controls 66b | build error | **broken** | not run | unchanged |
| 67 | A local function in a `for` loop over a range or a list, also a reference to one: build error (tmyt/dotkt#2747) | 67; controls 67b | build error | **build error** | **build error** | unchanged |
| 68 | `x in 1..9` with a nullable `x` that is null, also `!in`, `until`, a range in a variable, `when` branches and `text.getOrNull(i) in 'a'..'z'`: an exception instead of false (tmyt/dotkt#2716) | 68 | works | **broken, regression** | **broken, regression** | unchanged |
| 69 | A class narrows the type of a property that its base class, in another assembly, only inherits from an interface: build error (tmyt/dotkt#2739) | 69 | build error | **build error** | **build error** | unchanged |
| 70 | `override val length: Long` over `Long?` of a class in another assembly, also `Int`, `Boolean`, functions and object expressions: with the base type, callers get the base class's value (tmyt/dotkt#2709) | 70 | works | **broken, regression** | **broken, regression** | unchanged |
| 71 | A reified function passes its type argument `Int?` on to `<reified U : Any> f(value: U?)`: there `U::class == Int::class` is false (tmyt/dotkt#2712) | 71 | broken | **broken** | **broken** | unchanged |
| 72 | Strings compared as `Comparable`: `sorted`, `sortedBy`, `compareBy`, `maxOf`, `binarySearch`, `in "a".."z"` use the order of the culture (`a B c D`), not of the characters (`B D a c`) (tmyt/dotkt#2708) | 72 | broken | **broken** | **broken** | unchanged |
| 73 | `remove` or `clear` on an own interface that extends `MutableSet`, `MutableList` or `MutableCollection`, with an own generic class as the element: build error (tmyt/dotkt#2719) | 73; controls 73b | works | **build error, regression** | **build error, regression** | unchanged |
| 74 | `e is IndexOutOfBoundsException` is false for the exception of a list or of `substring`, `catch` is right; and `catch (e: IllegalArgumentException)` takes it (tmyt/dotkt#2710) | 74 | broken | **broken** | **broken** | unchanged |
| 75 | A list that changes while a `for` loop runs over it: no `ConcurrentModificationException`, the loop goes on; `forEach` throws an `InvalidOperationException` (tmyt/dotkt#2714) | 75 | broken | **broken** | **broken** | unchanged |
| 76 | `remove` with an element that the collection cannot contain, also an own `Map.Entry` in a copy of `map.entries`: an exception instead of false (tmyt/dotkt#2724) | 76 | broken | **broken** | **broken** | unchanged |
| 77 | A `var` that is assigned twice and read in a local function, with an object that was created for another type argument (a shared empty collection): `InvalidCastException` (tmyt/dotkt#2726) | 77 | broken | **broken** | **broken** | unchanged |
| 78 | An inline function discards a lambda result of type `Any?` and one arm of the final `if` calls a function returning `Unit` (tmyt/dotkt#2725) | 78 | broken | **broken** | **broken** | unchanged |
| 79 | `Array(n) { suspendCall() }` in a suspend function: build error (tmyt/dotkt#2740) | 79 | build error | **build error** | **build error** | not run |
| 80 | `class S<T> : AbstractList<T?>()`, a list of nullable elements in a class of its own: build error (tmyt/dotkt#2720) | 80 | works | **build error, regression** | **build error, regression** | not run |
| 81 | `object : Driver by driver` for an interface whose property carries `@get:JvmName`: build error (tmyt/dotkt#2746) | 81 | build error | **build error** | **build error** | not run |
| 82 | `ArrayList<ArrayList<Int>>()`, any list of lists that is created with its type arguments: build error (tmyt/dotkt#2717) | 82 | works | **build error, regression** | **build error, regression** | not run |
| 83 | `list.remove(::receive)` after `list.add(::receive)`: two references to the same method of the same object are not equal, so nothing is removed (tmyt/dotkt#2711) | 83 | broken | **broken** | **broken** | not run |
| 84 | `flow.mapNotNull { it.second }` in the initializer of a generic class whose flow holds `T?`: build error (tmyt/dotkt#2736) | 84 | build error | **build error** | **build error** | not run |
| 85 | `qualifiedName` of a nested class, asked of a `KClass` in a variable: `Outer+Inner`, not `Outer.Inner` | 85 | broken | **broken** | **broken** | not run |
| 86 | An object expression in a property of a generic class, whose superclass argument is an `if` over the class's constructor parameter: build error (tmyt/dotkt#2741) | 86 | build error | **build error** | **build error** | not run |
| 87 | `c is Int && c < 14` with `c: Comparable<*>`, also the element type of `listOf(1, "a")`: the comparison is always false (tmyt/dotkt#2713) | 87 | broken | **broken** | **broken** | not run |
| 88 | A suspend lambda written in the argument of a `crossinline` parameter that the inline function calls in an object or a lambda, as in `onDispose { scope.launch { … } }`: build error (tmyt/dotkt#2734) | 88; controls 88b | build error | **build error** | **build error** | not run |
| 89 | A bound function reference (`door::open`) written in the argument of a `crossinline` parameter that the inline function calls in an object, as in `onDispose { entry?.let(states::detach) }`: build error (tmyt/dotkt#2734) | 89; controls 89b | build error | **build error** | **build error** | not run |
| 90 | A value captured by a local function, used in the argument of a `crossinline` parameter, inside a lambda of that function: `fun one() = outer { later { "$greeting" } }`: build error (tmyt/dotkt#2734) | 90; controls 90b | build error | **build error** | **build error** | not run |
| 91 | A generic function of another assembly with a `vararg` of objects and an overload that differs in the `vararg`'s type, as in Compose's `rememberSerializable`: build error at the call (tmyt/dotkt#2718) | 91; controls 91b | works | **build error, regression** | **build error, regression** | not run |
| 92 | A lambda calls a local function without its default argument, and the default reads a value of the outer function; 92c: a reference `::one` to a local function that has a default argument and reads such a value: build error (92c: tmyt/dotkt#2737) | 92, 92c; controls 92b | build error | **build error** | **build error** | not run |
| 93 | The argument of a `crossinline` parameter reads a member that returns `T` of a generic class from another assembly, as in `onDispose { state.value }`: build error (tmyt/dotkt#2735) | 93; controls 93b | build error | **build error** | **build error** | not run |
| 94 | A suspend lambda with two or more unused parameters of different types, `combine(songs, account, count) { _, _, _ -> … }`: no error at build time, `InvalidCastException` when it is called (tmyt/dotkt#2721, right on 0.9.42, also with a receiver and in `combine`) | 94; controls 94b | broken | **broken** | **broken** | not run |
| 95 | A reference to a property or function of a private nested class, passed to a function: `hits.map(Hit::url)`: no error at build time, `TypeAccessException` when it is called; relative of 9c (tmyt/dotkt#2722) | 95; controls 95b | broken | **broken** | **broken** | not run |
| 96 | A default argument that uses an internal or private object, or an internal class, of its own library, called from another assembly: `class Greeter(val greet: (String) -> String = Defaults.greet)`, `Greeter()`: no error at build time, `FieldAccessException` or `MethodAccessException` at the call; 96b: a reference to an internal function as the default: build error; relative of 6 (tmyt/dotkt#2723) | 96, 96b; controls 96c | broken | **broken** | **broken** | not run |
| 97 | NativeAOT: `.name` and `.ordinal` of an enum with constructor parameters, read through `Enum<*>` or a type parameter `T : Enum<T>` (tmyt/dotkt#2733) | 97 (`aot.sh`); right with the JIT | not run | **broken** | **broken** | not run |
| 98 | NativeAOT: every serializer that is looked up by its type, `Json.encodeToString(song)`, `Json.decodeFromString<List<Song>>(…)` (tmyt/dotkt#2733) | 98 (`aot.sh`); right with the JIT | not run | **broken** | blocked | not run |
| 100 | A public field of a generic .NET class whose type argument is a function type (`Holder<(Int) -> Int>().Name`): right result, but IL that ILVerify rejects (tmyt/dotkt#2748) | 100 | works | **broken, regression** | **broken, regression** | unchanged |
| 101 | A function object used as a key or value in a subclass of a .NET dictionary can throw on assignment or go missing on lookup (tmyt/dotkt#2732) | 101 (`aot.sh` for NativeAOT) | broken | **broken** | **broken** | unchanged |
| 102 | A function object passed directly to a `T` parameter, constructor or property of a generic .NET class (`Box<(Int) -> Int>().Method(key)`): the class gets the object where it expects a delegate, without an error at the call (tmyt/dotkt#2715) | 102 | partly: the property works | **broken** | **broken** | unchanged |
| 103 | NativeAOT: `removeLast`, `reverse`, `removeAll { }` and `asReversed` on a `MutableList<*>` (tmyt/dotkt#2774, left over from tmyt/dotkt#2671) | 103 (`aot.sh`); right with the JIT | **broken** | **broken** | **broken at 4b9d5b8e0 and e74684daa** | not run |
| 104 | A `CharSequence` in an `ArrayList` or a set isn't found by `contains`, `indexOf` and `remove`, and `setOf(text, text)` and `distinct()` keep it twice (tmyt/dotkt#2775, left over from tmyt/dotkt#2707; draft 44 is right on 0.9.42) | 104 | **broken** | **broken** | **broken at e74684daa** | not run |
| AOT | Sorting, `HashSet.contains`, `foldRight`, `removeAll {}` and others under NativeAOT, without extra roots | `aot-collections/` | not run | **broken** | **broken** | unchanged |

**Main at 906a90695** (23 December, https://github.com/BierDav/dotkt/actions/runs/51389374445, Linux x64) is right in 1 to 3, 7, 8, 10, 12, 14 to 17 except 17c, 19, 21, 22, 24 to 29 except 26b, 33, 33b, 35, 37, 39, 41 to 43, 46, 48, 49,
51, 54, 55, 58, 60, 63, 92 (not 92c) and the enum part of 53. 17, 22, 43, 55 and 92 came with the last three merges, after 8cdcff085. The next two bring 66 (b67bae906) and 20 (7cfd0022a). Everything else is unchanged, except 40d, which came with tmyt/dotkt#2682 (1e1b1a974; every merge since 995a52260 was packed and run, https://github.com/BierDav/dotkt/actions/runs/51386626623). The bugs that had no upstream issue were reported on 23 December as tmyt/dotkt#2707 to tmyt/dotkt#2748. Their texts are in [DRAFTS.md](DRAFTS.md); `drafts.py` runs the programs, and `recheck.py` tells
which of them the newest main solves. On c9c40800a all of them still fail.

The published DotKtX.Coroutines 0.9.19 cannot be read by a toolchain packed from main (`dll2klib: trusted
[KotlinClrBindingAttribute] must annotate ...`), so 08c, 08d and 09a are `BLOCKED` there. 08e and 09f are the same bugs with the
standard library only. 18 passes on arm64 on every version; run it with an x64 runtime (CI does).

Reported, not reproduced here: kotc stops with `Captured Type does not have a classifier` for a star-projected member in a default
argument (16 shapes work on main). A suspend function that returns a nullable enum of its own module: ILVerify reports
`TaskCompletionSource<E>` where `TaskCompletionSource<E?>` is expected, but 15 calls give the right result.

Reported by the ktor port, not reproduced here: `Unconsumed lowering fact on BirCallInstance` for `::suspendMember` of a
generic class (four shapes work; 56 has the same message), and `unresolved CIR type generic parameter` for a lambda in a lambda from a reified inline
function inside a suspend function (four shapes work; possibly 09g).

The ktor notes' other cases: Int/Long in a captured closure is bug 1. The "missing return" inside one assembly was the
cross-assembly case (kotlinx-io calls an inline function of its bytestring assembly). `coroutineContext[CompanionKey]`
inference works on both versions.

## Open bugs by risk

Ordered by how likely ordinary Kotlin code is to hit them **without an error**. The order is an estimate, not a measurement.

| Rank | Bug | Typical code | What happens |
|---|---|---|---|
| 1 | 8 | a retry or poll loop: `while (…) { try { fetch() } catch … }` | the call runs once, later rounds reuse its result |
| 2 | 24 | `fun f(m: Map<String, Long>?) = m?.get(k)`, `list?.firstOrNull()` | random number, `null` or 0; some forms throw on x64 |
| 3 | 72 | `names.sorted()`, `sortedBy { it.title }`, `keys.binarySearch(word)` | another order; a search in a list that is sorted by characters misses entries |
| 4 | 28 | `for (i in 1..n) { val x = next() ?: return … }` or `next()!!` in a suspend function | the expression runs once, or runs although the loop is empty |
| 5 | 26b, 26 | a composable with `level: Level = Level.INFO`; `level!!.ordinal`, `level!! > Level.INFO` | the composable is not updated; the ordinal is always 1 |
| 6 | 7 | `"${count ?: "?"}"`, `val x: Any = a ?: "none"` | random text or a cut number; `Int? ?: Int?` throws |
| 7 | 70 | a class of the app that overrides `Long?` of a library with `Long`: `contentLength` of a request body | the library sees null |
| 8 | 27 | any `try { suspendCall() } finally { … }` with threads | `finally` runs twice (13 of 180,000 runs) or is skipped (seen only when forced) |
| 9 | 1 | `x >= 4 * y` with an `Int` on the left of a wider number | comparisons throw; before a suspend call in an argument list the value is cut silently |
| 10 | 74 | `if (e is IndexOutOfBoundsException)`, `when (e) { is … }` | the branch is not taken |
| 11 | 83 | `source.addListener(::onChange)`, later `source.removeListener(::onChange)` | the listener stays, is called on and keeps its object alive |
| 12 | 34, 34b | `if (state === State.Loading)` with `state: State?`, `map[key] === State.Loading`; `AtomicReference(State.Loading).update { … }` | always false; between two nullable enums always true; `update` never returns |
| 13 | 75 | `for (x in list) list.add(…)`, a list that two threads use | the loop skips elements or never ends |
| 14 | 37 | a local `fun add(x: T) { count++ }` in a suspend function, called as `add(fetch())` | the write is lost |
| 15 | 53 | `when (x) { is IntArray -> …; is Array<*> -> … }` with an `Array<Level>` in `x` | takes the first branch and shows `[0, 1]` instead of `[A, B]` |
| 16 | 71 | `settings[key] = value` in a reified function called with `Int?` | the type is not recognised |
| 17 | 87 | `if (x is Int && x < 10)` over a list of numbers and texts | the branch is not taken |
| 18 | 85 | a class name as a key or in a log: `value::class.qualifiedName` | another text for nested classes, so a stored key doesn't match the other platforms' |
| 19 | 3 | an extension property on `CharSequence` | garbage or a crash |

These stop with an exception at run time: 68 (null in a range), 22b, 76, 77, 101, 102 (often later, inside the .NET class), 57 to 63, 54, 15 and 19 (value of a suspend lambda; 54 is by far the most common of them), 55 (function reference as a suspend
function), 22 (object read in its own initializer), 94 (unused parameters of a suspend lambda), 95 (reference to a member of a private
class), 96 (default argument with an internal object of a library), 16
(`substring` as `CharSequence`), 17 and 17c (function value, or `@Composable`
lambda, as `fun interface`), 2 (generic override), 4 (`::f.name`), 29 (`as? SomeEnum`), 30 (serializer of a class with a
bounded type parameter), 31, 32, 40, 9c, 23, 18 (x64 only). 35 ends the process. These stop the build: 67, 69, 73, 79 to 82, 84, 86, 88 to 93, 96b, 28b, 56, 25, 21, 39, 14, 9a, 9b, 20, 38, 6, 5. 28b is by far the most common of them.

100 only matters to ILVerify. 33 and 33b are silent, but ordinary code is unlikely to hit them: `suspendCoroutine` and `suspendCancellableCoroutine` are safe.

## Errors, workarounds and likely code

`B` = `toolchain/bir2cir`, `K` = `toolchain/kotc/src/main/kotlin/kotc/backend`. Locations are from reading the 0.9.41
sources and the dumped IR; the compiler was not changed. "Confirmed" means that the code or IR shows the fault directly.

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
   `a ?: b` with an `Int?` and a `Long` cuts the `Long` down to 32 bits.
   *Workaround:* `if (a != null) a else b`. *Code (confirmed):* `K/BirEmitterControlFlow.kt:436`, the elvis conditional has no
   result type, so `ilemit`'s `EmitCond` cannot convert the branches.
8. **Silently wrong:** the second iteration skips the call and reuses the first result, even when nothing suspends;
   `runCatching` too. *Workaround:* move the whole `try` into its own suspend function. *Code (confirmed):*
   `B/Lowering/Coroutines/SuspendColdLowering/SuspendColdLowering.Source.Engine.cs:212`, a `try` starts with a jump on
   `dotkt$sm$label`, which nothing resets after a resume. Fixed in 0.9.42-beta1.
9. a: `inline splice: cannot splice ... MC:stray-local`, `B/Lowering/Closures/InlineExpansion/InlineExpansion.Materialization.cs:80`;
   *workaround:* call it from a function that is not inline. b: `unresolved CIR type generic parameter at index 1`, same file, line 21:
   the `dotkt$inlmat…$Closure` keeps a type argument of the inlined frame (confirmed in the CIR); *workaround:* make the
   helper not inline. c: `MethodAccessException` on the private constructor, `K/BirEmitterLifts.kt:678` lifts the factory to
   the file class; *workaround:* a lambda.
14. `'kotlin.Comparable`1 ... compareTo(T)' has no shipped counterpart`, `B/Metadata/ReferenceMetadataIndex/ReferenceMetadataIndex.cs:2416`
    (an alias helper that became static is refused as the slot's twin). *Workaround:* leave the class out.
    Fixed in 0.9.42-beta1.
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
    An object of a class that implements a function type gives `EntryPointNotFoundException`. 17c: *workaround:* `object : …`.
18. `TypeLoadException: Could not load TypeSpec from assembly`. *Workaround:* fewer parameters, so that all fit in registers.
    *Code (confirmed):* the `modopt` that `B/Binding/Identity/FunctionSignatureIdentity.cs:141` puts on function-typed
    parameters. It names an open generic type such as `Func<string, R>`. Removing only those modifiers from the compiled
    assembly makes the same run pass.
19. Same error, cause and workaround as 15. `return try { block() } finally {}` in the inline function works too.
20. `Unconsumed executable lowering node`, raised in `B/IR/Generated/TypedCirProjection.Generated.cs:104`. *Workaround* (from the
    ktor port)*:* a top-level `val`, or a top-level function that returns the lambda. *Code (from reading it; fits all 16 shapes tried):*
    `B/Lowering/Coroutines/SuspendLambdaLowering.Source.cs:25` visits a constructor's `Body`, not its `ThisArgs` and `BaseArgs`.
21. `target assembly owner 'System.Runtime' for type 'KeyValuePair`2' matched 0 compile references`, raised in
    `toolchain/ilemit/TargetReferenceUniverse.cs:75`. *Workaround:*
    `val e = x.GetEnumerator(); while ((e as System.Collections.IEnumerator).MoveNext()) { … e.Current … }`. *Code:* the lookup
    compares with the simple assembly name but receives the full display name (confirmed by the message). The full name
    probably comes from `B/Lowering/Collections/ProjectedNativeIterator.cs`, which is new since 0.9.37.
22. `TypeInitializationException` with a `NullReferenceException` inside, on first use. Kotlin/JVM 2.5.0 runs the same program
    correctly. *Workaround:* pass the object as an argument or receiver. *Code (confirmed in the CIR):* the static `INSTANCE`
    field is set to `new X()`, and that constructor runs the initializers (`K/BirEmitterDeclarations.kt:2341`).
22b. The same exceptions and the same cause as 22; it is in the table on its own because nothing in the code names the object. A direct call, `init` and an
    ordinary class are right. *Workaround:* a plain call per element, or `by lazy`.
23. `TypeLoadException: Method 'get_key' in type 'Entry`2' ... does not have an implementation`. *Workaround:* make both type
    arguments generic. *Code:* the class has a bridge for `Map.Entry.get_key` but none for `MutableEntry` (seen in the CIR). In
    bug 2 no bridge is generated at all, so this is probably a separate fault in the same area.
24. A random number, `null` or 0, or `InvalidProgramException` on x64. When x itself is a nullable number, the process can
    crash (rc 139). The rule: when x is a parameter or a local `val`, the result is wrong almost everywhere, also in a
    `val` with a declared type. For any other x (property, `var`, call) it is wrong only as the result of an inlined
    lambda. *Workaround:* `if (m == null) null else m["a"]`. *Code (confirmed: with the type added to the BIR by hand, all
    90 combinations of receiver and context are right, 32 were wrong before):* `K/BirEmitterControlFlow.kt:414` and `:419`
    build the conditional without a result type, like the elvis in 7. `bindOnce` makes no temporary for a parameter or a
    `val`, so nothing with a type surrounds that conditional.
25. `unscoped CIR type 'System.Type' names no TypeDef of 'app'`. *Workaround:* put the argument in a `val`. *Code:*
    `TypedPhysicalOperandNormalization.Spill` moves a class reference into a temporary; *confirmed:* with the assembly
    `System.Runtime` added to that type in the CIR by hand, 51c is right. The type probably comes from `B/IR/BirNodeType.cs:60`.
26. `conv.i4` is applied to the whole `Nullable<Level>`, which reads `hasValue`. *Workaround:* `val l = level!!;
    l.ordinal`. None for 26b in the composable. *Code:* `K/BirEmitterCalls.kt:1327` and `:1446` emit the receiver without
    reading its value first, as `recvExpr` does for primitives. *Confirmed:* with a `nullableValue` node put around the
    operand in the BIR by hand, 26 and 26b are right.
27. Both threads use the field `$suspending` of the state machine. *Workaround:* none. *Code (confirmed: with a local
    variable put into the CIR by hand, 27 is right and the unforced test has 0 errors in 180,000 runs):*
    `B/Lowering/Coroutines/SuspendColdLowering/SuspendColdLowering.Source.Engine.cs:89` and `:230`,
    `SuspendColdLowering.Calls.Source.cs:57`, `SuspendColdLowering.Await.Source.cs:109`.
28. Only when the function suspends somewhere, but not in that loop. An inlined `require(…)` moves too. `for` over a
    `List`, `while`, and a separate `if (x == null) return` are right. 28b: `load unknown var __inls2$dotkt$local…`, or
    with `?: continue` `bir2cir: Sequence contains no matching element`. *Workaround:* separate statements or a `while`
    loop. *Code (confirmed: right with the statements moved back into the loop by hand):*
    `SuspendColdLowering.Source.Engine.cs:199` rewrites the whole loop with the statement list around it as output, and
    lines 273 and 283 add the body's statements to that list.
29. `InvalidProgramException`; ILVerify: found `Level`, expected `Int32`. *Workaround:* `if (a is Level) a else null`. *Code
    (confirmed by the enum fix lane: right with only this node changed to `safeCastValue` by hand):* `SAFE_CAST` in
    `K/BirEmitterExpressions.kt` emits `isInstRef`, the form for references. bir2cir should choose, because kotc does not know
    which enums become CLR enums and which become classes.
30. `TypeLoadException: ... violates the constraint of type parameter 'T'` from `C.serializer(...)`, also with `with = …`. A
    `Comparable` bound works. *Workaround:* call the custom serializer directly, or leave out the bound. *Code (confirmed):*
    the official serialization plugin leaves the bound out of `serializer()`; the JVM erases it, DotKt passes it on to the CLR.
    With the bound added to the BIR by hand both forms work, but `serializer<C<X>>()` still fails in the library's lookup.
31. `NullReferenceException` when x is null. Of 20 .NET getters and methods tested on 0.9.41 only `ThreadLocal<Int>.Value` and
    `AsyncLocal<Int>.Value` fail. Right: `Lazy`, `Task.Result`, collections, `Stream`, `HttpResponseMessage`, `ContentLength`,
    `Process`, `WebSocket.State`. *Workaround:* `if (x == null) null else x.Value`. *Code (reported, not confirmed here):*
    `K/BirEmitterTypes.kt:497`, `ValueJoinNullWidening.cs:58`.
32. `VerificationException: type argument 'System.Int32' violates the constraint of type parameter 'T'`, with an `Int` and with
    `Int?`. `T : Int` and `T : Number?` work. *Workaround:* use `Int?` instead of `T`. *Code (reported, not confirmed here):*
    `NullableRepresentationMaterialization.Parameters.cs:114`.
33. **Silently wrong**, but only for a local that is also needed after the suspension, such as the counter of a range loop.
    *Workaround:* read the local before passing on the continuation. *Code (from reading it):* such a local is a field of the
    state machine, and the block uses that field: `B/Lowering/Coroutines/SuspendColdLowering/SuspendColdLowering.Intrinsics.Source.cs:54`
    puts the block into `invokeSuspend`, and `SuspendColdLowering.Source.Engine.cs:266` turns the read into a field read.
    `suspendCoroutine`, `suspendCancellableCoroutine` (33c) and its internal form for channels and flows are safe: they hold an early
    resume or cancel back until the block has finished. No block in the standard library, coroutines, ktor, coil, koin, haze, PowerSync,
    SQLDelight or Compose reads a local after the hand-over that can still change; those in loops or with a `var` were checked by reading.
    33b: the awaiter is kept in a field too and `OnCompleted` is called on it (`SuspendColdLowering.Await.Source.cs:94` and `:184`); C# calls
    it on a local copy. If `OnCompleted` writes a field, it changes the awaiter of the next round, so the result can be wrong too. The
    struct awaiters of .NET 10 (`Task`, `ValueTask`, `ConfigureAwait`, `Yield`) read their fields before they register the continuation.
    33 and 33b do not depend on `$suspending` (27).
34. **Silently wrong.** `!==` too. Right: two enums that are both not nullable, also in a suspend lambda and with a captured `var`,
    and comparisons with `null`. *Workaround:* `==`. *Code (from reading it):* `LowerIdentity` in
    `B/Lowering/Values/TypedPhysicalValueCoercion.cs:1565` compares two `Nullable<Level>` with `==`, which only sees whether both
    have a value, and boxes the sides when their types differ. 34b: the same function compares two references, and each conversion
    of a CLR enum to `object` creates a new box; `AtomicReference<T>` compares with `===`. Only enums that become a CLR enum: a
    constructor parameter, function, property, interface or entry body avoids it, a companion object does not. `Any === Any` is
    an accepted deviation in `docs/dotkt-semantics.md` (5a-bis); nullable enums and `compareAndSet` are not mentioned there.
    Numbers: Kotlin/JVM does not promise a result for equal boxed numbers and `compareAndSet(1000, …)` fails there too, but
    `update` on an `AtomicReference<Int>` or `<Boolean>` ends on the JVM and never does here.
    34c, only from reading, not run: the prefetch of lazy lists in Compose composes items through the same `resume`.
35. The process ends with an access violation, exit code 139, also for null and for `Int? as? Long`. `Int as? Int` throws a
    `NullReferenceException`. `Any? as? Int` works. PR BierDav/dotkt#7 does not fix it. *Workaround:* leave out the cast. *Code
    (confirmed: right with the operand boxed in the CIR by hand):* `ilemit/Emitter.ClrInterop.cs:14` tests a value that is not
    boxed with `isinst`. The fix for 29 needs this too: with `safeCastValue` alone, `Level? as? Level` ends with 139.
36. Returns "null" and 0 instead of an exception. An enum that becomes a class throws, as Kotlin/JVM does.
37. **Silently wrong**, also when the write goes through a second local function, when the argument calls a suspend function value, when
    the suspend call does not suspend, and in every round of a loop. Lambdas, local suspend functions,
    reads, named arguments with the suspend call first, and a variable that a lambda captures too are right. *Workaround:* put the argument in a `val` first. *Code (confirmed:
    right with the copy removed from the CIR by hand):* `B/Lowering/Coroutines/SuspendOperandPlan.Source.cs:258` moves the
    earlier operands into fields before a suspension and copies the variable, which the local function receives by reference.
38. `bir2cir: Sequence contains no matching element`. *Workaround:* `break` in the body.
39. `ilemit: unscoped CIR type 'System.Collections.Generic.IEnumerable'`1`, for strings and primitives, also in `listOf` and with an
    `IntArray`. Elements of a class type, and `try` or `?: return` instead of the suspend call, work. *Workaround:* put the suspend
    call in a `val` first. *Code (confirmed: right with the assembly added in the CIR by hand):*
    `B/Lowering/Values/ValueElementIterableCoercion.cs:41` makes the type without an assembly, and a state-machine field gets it.
40. `InvalidCastException: String -> dotkt$CharSequence`, in ordinary and suspend functions; `contains` is **silently wrong**.
    `requireNotNull(text)` and `by lazy { text }` work on 0.9.37. A top-level generic function in the same project, `list[0]`,
    `map[k]`, `for` over a list and inline functions work. *Workaround:* `text.toString()`. *Code (confirmed for the member
    function by changing the cast in the CIR by hand):* the type argument is the interface `dotkt$CharSequence`, the value a
    `System.String`, which does not implement it.

41 is not a bug of a released DotKt: a fix in builds 1 to 5 of the patched packages (0.9.42-bierdav.N) causes it. It is here to check
the next builds. The same for 42 with an early exit in a suspend function; the other cases of 42 fail on 0.9.41 too.

43. `bir2cir: SAM conversion has no projected CLR delegate target or operand`. A function that is not nullable works.
    *Workaround:* `{ after?.invoke(it) }`, or an `if` with one call per branch. *Code (from reading it):* `ClosureSynthesis.TypedMaterialized.cs:85`
    accepts only a `TypeNode.Fqn` as target, which a nullable type probably is not.
44. `InvalidCastException: Func -> kotlin.Function$star`, also for a lambda and a value that is not nullable. *Workaround:* `Any`.
49. `IllegalStateException: Captured Type does not have a classifier` in kotc. Right: no type parameter, `List<*>`, `ArrayList<*>`, or an
    argument at the call, which are also the *workarounds*. *Code (from the trace, by the reviewer of BierDav/dotkt#13):* `BirEmitterCallPlan.kt:176`.
50. `Ambiguous projected view System.Collections.Generic.IList`1`, or an `InvalidCastException` when a local function assigns the
    variable. Ordinary Kotlin lists are right in every shape.
51. The error and the cause of 25: `unscoped CIR type 'System.Type'`. A `MutableList`, a map key and an ordinary call work.
    *Workaround:* put the index in a `val` first.
52. `IllegalArgumentException: Instance call on … kotlin.clr.StackBuffer … has no selection`. *Workaround:* `b[0] = b[0] + 2`.
53. **Silently wrong.** .NET allows the cast from an enum array to `int[]` and from `uint[]` to `int[]`. *Workaround:* test
    `is Array<*>` before `is IntArray`; `contentDeepToString` does and is right. That a `BooleanArray` or `IntArray` is an
    `Array<*>`, and that an `Array<Int>` is an `IntArray`, follows from the storage rule in `docs/dotkt-semantics.md`.
54. `InvalidCastException` to the enclosing function's return type, or `NullReferenceException` when the result is null and that type
    is a primitive. *Workaround* and *code:* see 15. The lambda's own return type is in `BirNewSuspendLambda.SuspendRet`, which the
    pass does not use. Unchanged on main at a14aa08d.
55. `NotImplementedError: … the suspend function value is not a coroutine state machine`. References to suspend functions, function
    values and lambdas work. *Workaround:* a lambda. *Code (from reading it):* `K/BirEmitterLifts.kt:734` asks whether the referenced
    function is suspend, not whether a suspend function is expected. 55b gives one of two build errors, inside or outside a lambda.
    55c, `flow.map(Name::loud)`: `Delegate slot parameter count differs from its construction`, without a file name; on 0.9.37 `newDelegate target … resolves to 0 exact local methods`. The
    generated method has no parameter, but its body reads `p0`, the receiver. Found in Metrolist's `HomeViewModel.kt`; the same on main 995a52260 and with the ten fixes.
56. `Unconsumed lowering fact on BirCallStatic` or `BirCallInstance`. The Compose port's `suspend-nullable-generic-try` is the same.
    *Workaround:* `within<Any?> { … } as T?`; for a list, an `ArrayList<Any?>` returned `as List<T>`. A generic helper does not
    help. *Code (from reading it):* `B/Lowering/Generics/NullableBodyDispatch.Typed.cs` creates `$nullableBody$N` without
    `Mods.Suspend` and calls it without `SuspendCall`. Unchanged on main at a14aa08d and in build 6.

57. `InvalidCastException: String -> dotkt$CharSequence`. An ordinary `return@f "abc"`, functions and inline lambdas are right.
    *Workaround:* `if (x == null) return@f "abc"`. *Code:* `B/Lowering/Values/StringCharSequenceBridge.Source.cs:325` converts the value of
    `BirReturn`, not of `BirReturnExpression`.
58. `TypeLoadException: Method 'invoke' in type '…PropRef0' … does not have an implementation`, already when the function that contains the
    reference starts. `Box<String>::value`, a bound reference and `Box<T>::value` are right. *Workaround:* `{ it.value }`. *Code (confirmed
    in the CIR):* `invoke` returns `Nullable<int>`, the interface wants `object`. 0.9.37 adds a bridge for `get` and one for `invoke`, 0.9.41 only the one for `get`.
59. `InvalidCastException: Func -> KProperty1$star`; with a suspend call `suspension buried in an unsupported 'newClosure'`. *Workaround:* the
    type argument, `start<(Item) -> Int> { Item::size }`. *Code:* `B/Binding/Properties/PropertyReferenceFunctionLowering.Source.cs:237` probably takes the call for the reference itself.
60. `InvalidCastException: StringBuilder -> String`, or `-> dotkt$CharSequence` in 60b. *Workaround:* put the argument in a `val c: CharSequence` first.
    *Code:* `StringCharSequenceBridge.Source.cs:307` converts the arguments of `BirDelegateInvoke`; a call of a suspend function value is probably another node.
61. `InvalidCastException` between the two types, for nested lambdas also `TypeLoadException`; with two equal types it is right. The flow operators
    `map`, `filter` and `transform` are right (61b). *Workaround:* a type parameter less, or no `crossinline`. *Code:* not found.
62. `InvalidCastException: Object[] -> Int32[]`. `Array<Int>` is an `int[]`, `Array<Int?>` an `object[]`. No cast converts one to the other (`docs/dotkt-semantics.md`,
    nullable arrays), so this may be deliberate. `combine(a, b) { x, y -> }` with up to five flows is right. *Workaround:* a list of `Flow<Any>`.
63. `EntryPointNotFoundException`. With `#nullable enable` in the C# code it is right, also `?.` and `?: ""`. *Workaround:* `val s: String = …`; without the type
    it still fails. *Code:* `SelectCharSequenceConversion` in `StringCharSequenceBridge.cs:95` accepts `String` and `String?`, not the platform type. For a
    `StringBuilder` it does. Whether 16 has the same cause is open.
64. `sanity: 'local' references undeclared local`. Also with an ordinary lambda. A `try` inside a suspend lambda is right. *Workaround:* `val c = e` first.
    *Code (from reading it):* `EmitHoistedTry` in `B/Lowering/Coroutines/SuspendColdLowering/SuspendColdLowering.Source.Normalize.cs:140` moves the
    block behind the `try` and renames the exception; the lambda's capture probably keeps the old name.
65. `inline splice: cannot splice … [reason=MSC:nested-capture-type-conflict]`. Not 61: it needs no class, and stops the build. In a member of a generic
    class the same code builds and throws like 61. *Workaround:* a suspend function that is not inline for the outer lambda. *Code (from reading
    it):* `B/Lowering/Closures/InlineExpansion/InlineExpansion.Suspend.cs:111` compares the capture types of the two lambdas; the inner one
    probably numbers its type parameters on its own.

66. `conflicting type declarations for 'dotkt$obj0'`; on 0.9.37 `duplicate declaration identity … in nullable-witness analysis`. Not with
    `while`, `repeat`, or an `if` that is a value. A call of an inline function in the method, `formats.map { }`, is enough. *Workaround:* create the object in a function of its own. *Code (confirmed in the BIR):*
    `K/BirEmitterControlFlow.kt:165` emits the loop body twice, and the two copies differ in the `id` of their labels, which
    `Equivalent` in `B/Binding/Identity/DeclarationSelectionCustody.cs` does not allow for.

67. `Duplicate local function identity: local1`. Not with `while`, over an array, or with a lambda. *Workaround:* a function outside the loop, or a lambda.
    *Code (confirmed in the BIR):* like 66, `K/BirEmitterControlFlow.kt` emits the loop body twice; `NullableRepresentationDemand.Typed.cs:269` stops at the second copy.
68. `InvalidOperationException: Nullable object must have a value`. `step`, `downTo`, lists and own `contains` functions are right. *Workaround:*
    `x != null && x in 1..9`. *Code (confirmed in the CIR):* bir2cir reads `.Value` of the argument, although the parameter of the standard library's `contains` is nullable.
69. `property override bridges do not form one unique CLR Property shape`. Functions, a class that implements the interface itself, and one assembly are right.
    *Workaround:* a local abstract class in between that declares the property with the old type. *Code:* not found.
70. Silent. `String` over `String?`, the same type, interfaces and one assembly are right. *Workaround:* override with the nullable type, `override val length: Long?`.
    *Code:* not found; probably no bridge for the base class's slot, `B/Lowering/Generics/KotlinOverrideSlotBridge/`.
71. Silent, or the `else` branch throws. `String?` and a direct call are right. *Workaround:* check for null first and call with the type argument `Int`. *Code (confirmed in
    the BIR):* Kotlin infers `T & Any`, kotc emits `T` as the type argument, so `U` becomes `Nullable<int>`.
72. Silent. `<`, `compareTo` and `String.CASE_INSENSITIVE_ORDER` are right. "a\u200b" and "a" even count as equal. *Workaround:* `<InvariantGlobalization>true</InvariantGlobalization>` in the
    project of the app: every check passes with it. *Code (from reading it):* `Comparable` is `System.IComparable`, and `clrErasedCompareTo` in
    `libraries/stdlib/clr/kotlin/ComparisonsClr.kt:54` calls `String.CompareTo(object)`, which compares by the culture.
73. `bound call 'Bag$star.Remove' carries no selected declaration`; with an interface that extends only `MutableCollection`, `ICollection`1.Remove … accepts 0 declarations`.
    `add`, `contains` and `MutableMap` are right. *Workaround:* `(bag as MutableSet<Box<Int>>).remove(box)`. *Code:* raised in `B/Binding/Identity/DeclarationSelectionCustody.cs:348`.
74. .NET lists and strings throw `ArgumentOutOfRangeException`, a subclass of `ArgumentException`, which is Kotlin's `IllegalArgumentException`. *Workaround:* check the
    index first, or catch it. *Code (from reading it):* `B/Lowering/ControlFlow/CatchClauseWidening.Source.cs:6` accepts both classes for a `catch`; nothing does it for `is`.
75. Sets and maps are right. *Workaround:* loop over `list.toList()`. *Code (from reading it):* `ArrayListIterator` in `libraries/stdlib/clr/kotlin/collections/TypeAliasesClr.kt:104` has no
    modification count; `forEach` uses the .NET enumerator, whose exception nobody translates.
76. `ArgumentException: Object of type 'System.String' cannot be converted to type 'System.Int32'`, for null `NullReferenceException`. `contains` is right. *Workaround:*
    `removeAll { it == x }`. *Code:* thrown in `starProjectionInvoke`, which passes the element on without checking its type.
77. A lambda, a `val`, a field and a parameter are right. *Workaround:* a lambda in place of the local function. *Code (confirmed in the CIR):* the local function gets the
    variable by reference as `Box<String>`, so its value is cast to that type; elsewhere it is `Box$star`.
    The [review build of #2651](https://github.com/BierDav/dotkt/actions/runs/51281551438) (ea0a9acfd) still fails the first check. Its CIR
    casts the initializer to `Box<String>` before the call. The caller reassigns the local after the call and the local function only reads it.
    Both controls pass, including the `val` whose type stays `Box$star`.
78. `System.InvalidProgramException` before the branch runs. ILVerify reports `StackUnderflow`. The JVM executes `touch()` once.
    *Workaround:* store the lambda result in a local variable, or end the lambda with `Unit`. A call without the conditional also works.
    Related to tmyt/dotkt#701, which passes a Unit result directly to another function. Here the inline function discards the result.
    Found in the test support for quackjs.

22b and 67 to 78 come from quackjs, innertubex, multiplatform-settings, kotlinx.collections.immutable and glyphmind (`clr/` on `clr/dotkt` of BierDav/Metrolist). Every program passes on the JVM
(Kotlin 2.5.0). The column "main" means upstream main 228634090 with the ten fixes (51685f0b2) for them; build 6 and main 995a52260 give the same.
88 comes from there too; its column "main" means 995a52260.
The regressions 68, 70 and 73 start with 0.9.38. Each merge between v0.9.37 and v0.9.38 was packed and run (`bisect.yml` on `probe/bisect-0.9.38`), and these brought them in:
68 with tmyt/dotkt#2473 (52fe46fcf), 70 with tmyt/dotkt#2341 (78ac4d8df), 73 with tmyt/dotkt#2512 (2a73e0302). The merge before each one is right.

79. `bir2cir: Unconsumed lowering fact on BirCallStatic`. *Workaround:* `List(n) { … }.toTypedArray()` or a loop. *Code:* not looked for.
80. `external base MethodImpl 'kotlin.collections.AbstractList`2.get' disagrees with its selected CLR name 'get_Item'`. `AbstractList<T>` is right. *Workaround:* a class in between,
    `B<E> : AbstractList<E>()` and `S<T> : B<T?>()`. *Code:* not looked for.
81. `@ClrName on 'dotkt$obj1.hasPool' cannot be applied independently because the declaration has no independent physical-name allocation`. *Workaround:* leave the annotation out;
    it only matters on the JVM. *Code:* not looked for.
82. `Alias 'kotlin.collections.ArrayList' application has 1 physical arguments; its declaration frame requires 3`. *Workaround:* `MutableList<MutableList<Event<T>>>`. *Code:* not looked for.
83. Silent. A reference that is kept in a `val` is equal to itself. *Workaround:* `private val callback: () -> Unit = ::receive`, and pass that both times. *Code:* not looked for.
84. `Source generic index 3 does not belong to frame of arity 2`. Also `map`. *Workaround:* `flow { source.collect { … } }`. *Code:* not looked for.
85. Silent. The literal `Outer.Inner::class.qualifiedName` and `simpleName` are right. *Workaround:* `.replace('+', '.')`. *Code:* not looked for.
86. `ilemit: unscoped CIR type 'dotkt$obj1' names no TypeDef of 'app'`. *Workaround:* a named inner class. *Code:* not looked for.
87. Silent. `==` and a value of type `Any` are right. *Workaround:* `(c as Int) < 14` after the check, or a value of type `Any`. *Code:* not looked for.

79 to 87 come from Room 3, androidx.paging and Quay's database (`clr/room` of BierDav/dotktx.compose). Every program passes on the JVM (Kotlin 2.5.0). The column "main" means upstream
main 995a52260; build 6 gives the same. The regressions 80 and 82 start with 0.9.38.

88. `inline splice: cannot splice MainKt.handle: lambda param … in a non-invoke position could not be materialized [reason=MC:unmaterializable-nested]`. A plain lambda in the same place builds,
    and so does a suspend lambda when the inline function calls the parameter directly. *Workaround:* make the suspend lambda before the call, or start it in a function of its own.
    *Code:* `HasUnmaterializableNested` in `InlineExpansion.Captures.cs` gives up on every suspend lambda in the argument. Found in the reorderable library, which Metrolist uses.
89. `inline splice: cannot splice MainKt.later: lambda param … in a non-invoke position could not be materialized [reason=MC:stray-local]`, inside another closure
    `[reason=MC:this-outside-synthclass]`. A lambda, a reference made before the call and a reference to a property build, and so does an inline function that calls the
    parameter itself. *Workaround:* a lambda, `entry?.let { states.detach(it) }`. Found in Metrolist's `MobileApp.kt`. "main" is 995a52260, also with the ten fixes. No issue has it.
90. `inline splice: cannot splice MainKt.later: lambda param … in a non-invoke position could not be materialized [reason=MC:this-outside-synthclass]`. Without the lambda in between, with the
    value as a parameter, or with a lambda in place of the local function it builds. *Workaround:* a copy in the local function, `val own = greeting`. Found behind 89 in the same place of
    `MobileApp.kt`. "main" as for 89. *Code:* not looked for.
91. `frontend declaration identity '…' selects 'lib.LibKt.keep' but neither its semantic parameter signature … nor its physical parameter signature … validates the call signature ({System.Array}, …)`.
    The two functions in the caller's own assembly, a function without an overload, an array parameter in place of the `vararg`, functions that aren't generic, and the overload with `Int` keys build.
    *Workaround:* a function of your own that does the same, or one without the overload. *Code:* DotKt has already selected the right method, and `TryDeclarationIdentityMethod` in
    `ReferenceMetadataIndex.cs` then refuses it, because the call states the `vararg` as `System.Array`. With this check turned off the program builds and prints the right result. The check only runs
    when there is an overload. Same check as in tmyt/dotkt#2592 and tmyt/dotkt#2554 (both closed), which were about function types. Found in Metrolist's `NavigationState.kt`, and in
    `PlayerProgressSlider.kt` and `PlayerTrackPresentation.kt` through `produceState` with five keys and more. "main" as for 89.
92. `MainKt.dotkt:lambda:0: sanity: 'local' references undeclared local 'greeting'`, for 92c `dotkt:mref:0`. The lambda doesn't get the value, because it doesn't read it itself: with the argument given, or
    when the lambda reads the value too, it builds. A direct call and a call in an inline function's lambda build. 92c fails also when the default is a constant and only the body reads the value.
    *Workaround:* give the argument, or for 92c a lambda that does. *Code:* not looked for. Found while looking for another error in Metrolist, which has the function (`HistoryStats.kt`) but calls it
    only in inline functions' lambdas. "main" as for 89. No issue has it.
93. `ilemit: … [newBoundDelegate]: unresolved CIR type generic parameter at index 0; bir2cir must provide the exact CLR generic-parameter frame`. With a class of the same assembly or of the standard
    library, a member with another return type, a property that is only written, or when the inline function calls the parameter itself, it builds. *Workaround:* `val save = { … }; onDispose { save() }`, or
    a function that reads it. *Code (seen in the CIR):* the call to `value` names the declared return type `T`, a parameter of the class `State`. The step that moves the argument into a class of its own takes
    it for one of the surrounding function: the class becomes generic and is created with a type argument that doesn't exist there. With `object` in its place the assembly is written. tmyt/dotkt#557
    (closed) was the same for constructors. Found in Metrolist's `LibraryContent.kt` and `RemoteApiHost.kt`. "main" as for 89.
94. With names, `{ songs, account, count -> … }`, it is right, and so is a lambda that doesn't suspend. *Workaround:* names. *Code (seen in the BIR):* every unused parameter is called `<unused var>`, and the
    class of the lambda finds its parameters by name, so each of them gets the value of the last one. With value types it can also store a wrong value without an error; nothing reads it.
    ILVerify names the places: `create: found List, expected string`. Found that way in Metrolist's `ScrobbleManager.kt`, `YouTubePlaybackReporter.kt` and `HistoryStats.kt`. "main" as for 89. No issue has it.
95. `Attempt by method 'dotkt$MainKt$PropertyFunctionAdapter0.invoke(System.Object)' to access type 'Search+Hit' failed`: the adapter is a class of the file, outside `Search`. A lambda, a bound reference,
    `Hit::url.get(hit)`, an internal class and a private class of the file are right. *Workaround:* a lambda. ILVerify names the places: `Type is not visible`. Found that way in Metrolist's
    `MusicVideoLyricsRetimer.kt`. "main" as for 89.
96. `Attempt by method 'MainKt.main()' to access field 'lib.Defaults.INSTANCE' failed`: the default is evaluated in the calling assembly, and the library's internal types are not visible there. An internal
    function, an internal top-level value and a lambda that calls one are right as defaults (0.9.37 stopped at the top-level value), and so is every call inside the library. With Compose, every default
    `content: @Composable () -> Unit = { … }` of a class or an ordinary function is such an object (`ComposableSingletons$…`); composable functions evaluate their defaults themselves and are right. 96b:
    `ilemit: MainKt.__dflt$lambda$5 [callStatic]: … no member of the target reference set matches lib!…::shout`. *Workaround in the library:* let an internal function return the value,
    `= defaultGreet()`; for the caller: pass the argument. *Code (not examined):* `DefaultArgSplice.cs` in bir2cir. tmyt/dotkt#819 (closed) was the same for protected fields. Found with Metrolist's
    `SharedSettingsHost`. "main" as for 89.
97. `Missing enum 0 field` (the name), `Missing enum 1 field` (the ordinal). `Tone.WARM.name` itself, comparing, sorting, `when`, a map key, `valueOf`, the text and plain enums are right. *Code (read):*
    `richEnumInstanceField` in the stdlib's `EnumRuntime.kt` looks for the field by the name that an attribute gives, and NativeAOT keeps no metadata of fields that nothing names. *Workaround:* an rd.xml with
    `<Type Name="Tone" Dynamic="Required All" />` for every enum with the attribute `KotlinEnumRuntimeApiAttribute`; with it all 16 checks pass. dotktx's `AotRoots` doesn't write these lines. Stopped every
    settings page of Metrolist. NativeAOT was run on macOS arm64 with .NET 10 and, for Metrolist, 11.0.1.
98. Two steps fail. First `…dotkt$captured$6.Invoke[Song](System.Object)' is missing native code. MethodInfo.MakeGenericMethod() is not compatible with AOT compilation`, as in the row AOT; `AotRoots` cures
    that. Then a `NullReferenceException` in `companionSingleton` (`EnumRuntime.kt`): it reads the field `$INSTANCE` of the companion by name, the same cause as 97. *Workaround:* pass the serializer,
    `Json.encodeToString(Song.serializer(), song)`, or both kinds of roots: `AotRoots`, and `Dynamic="Required All"` for every type that a `KotlinCompanionInstanceAttribute` names; then all 8 checks pass.
    Stopped the pages of Metrolist that save state. On main the published serialization package can't be read.
100. `StackUnexpected: found Holder<Func<object, object>>, expected Holder<Func<int, int>>`, for reads and writes. The object is created with the erased function type, but the field is referenced in the
    class with the exact one. The program runs correctly, so the repro looks at its own field references. With `String` as the type argument they are right. *Workaround:* none needed; a method or
    property of the .NET class is right. *Code (from reading it):* ilemit takes the class from `OwnerType` of the field access, so bir2cir probably leaves it unerased. Found by the review test of
    tmyt/dotkt#2652, whose gate runs ILVerify.
101. Writes throw `ArgumentException` and lookups return `null` or `false`. A lambda works. Ordinary .NET dictionaries are bug 45.
    All 11 checks for subclasses fail on main 995a52260 and still fail with the revision of tmyt/dotkt#2652 at 0ea59b1da, including under NativeAOT.
    A subclass can implement any raw `IDictionary` operation over separate storage. Binding the method to a delegate to identify inherited slots
    gave different results on .NET 10, .NET 11 and NativeAOT. The fix therefore converts only for exact types. Frozen dictionaries also use subclasses.
    *Workaround* Use `val f: (Int) -> Int = key`, then `Add(f, 7)` on the .NET class, or use a lambda.
    *Code* See `forwardsToMapSlots` in `libraries/stdlib/clr/kotlin/collections/ClrNativeMapAccess.kt` at 0ea59b1da.
102. The call itself succeeds, so the wrong object is inside a `T` slot. The error comes later or not at all: `Dictionary.Keys.CopyTo` in the .NET class throws `ArrayTypeMismatchException`, and
    calling a value stored with `Dictionary.Add` throws `InvalidCastException`. `List.Add` of an object is in 45b, probably with the same cause. ILVerify reports each such call: `found Successor, expected Func<object, object>`.
    A generic .NET method (`Kind.Of<F>(key)`), a parameter of a delegate type and a lambda are right. The revision of tmyt/dotkt#2652 at 0ea59b1da doesn't change this. The property is wrong since 0.9.41 at the latest;
    0.9.37 converts it. *Workaround:* `val f: (Int) -> Int = key`, then pass `f`. *Code:* not looked for. Found with a review program for tmyt/dotkt#2652, whose `Stores<T>.Keys(T key)` failed.

100 to 102 were found while fixing tmyt/dotkt#2652. "main" means upstream main 995a52260, NativeAOT was run with .NET 10 on macOS arm64.

66 fails in build 6 too. 57 to 61 and 63 are the same on main at a14aa08d and in build 6; so is 62b on main and 62 in build 6. 61, 64 and 65 are the same on
main at ad8e25344 (0.9.42-beta1) and in build 6. In 60b, 0.9.37 is right.

### 0.9.42-beta1

Published packages against 0.9.41, every entry, comparing the text of every check: Linux x64 (all), macOS arm64 (entries that
start with 0, 2 and 3, and 383 smaller programs). **Nothing is worse. Fixed: 8, 14 and 21** (tmyt/dotkt#2624, #2625, #2626), nothing else.
kotlinx-datetime no longer has to leave out its `ComparableTimeMark` class. The programs in `issues/`, the failures of both real libraries below and the 46,789 NativeAOT results (Linux x64) are the same as on 0.9.41 too.

- Packages built with 0.9.41 cannot be used with the beta. The only signs are `unresolved reference 'kotlinx'` (or `'androidx'`) and the
  NuGet warning NU1608. `run.sh` takes DotKtX.Coroutines 0.9.20-beta1 for it. 17c, 26b, 30 and 34c
  need Compose or serialization, which have no published package for the beta: they ran with packages built by
  `retest-libraries.yml` (AtomicFU, serialization and Compose from BierDav, nothing published).
- 27 (`finally`, tmyt/dotkt#2634) is as frequent as before for the same number of suspensions: 115 of 45,000 runs of twenty `try` blocks in a row
  skipped a `finally` on 0.9.41, 132 on the beta (busy arm64 machine). But a loop with `try { suspendCall() } finally { … }` now really suspends in
  every round, so it is exposed for the first time: 91 of 45,000 loops of twenty rounds skipped one, 0 on 0.9.41.

- Libraries, with only the versions changed: AtomicFU and serialization build and pass their tests. All 66 modules of Compose (dotktx.compose
  01b5c1c) build, every type loads and every method compiles; 23 of 24 test steps pass. `navigation3-smoke` stops in `entry<Home> { … }`:
  `ComposableLambdaImpl cannot be converted to Func`4` in `starProjectionConstruct`, which is 45 (tmyt/dotkt#2636).

**The ten fixes** (tmyt/dotkt#2646 to #2655 together, branch `integration/0.9.42-beta1-ten`, e8e603284) against the beta, Linux x64, every entry:
https://github.com/BierDav/dotkt/actions/runs/51263055898. Fixed: 01a, 01c, 01d, 07, 15, 19, 24, 24b, 25, 26, 27, 28, 28b, 42, 45, 46, 47, 48, 51 (every shape) and 54;
partly 36 (1 of 4 checks still fails) and 50 (4 of 15). Everything else that ran is unchanged.

- Seven entries do not build there, and that says nothing about the fixes. DotKtX.Coroutines 0.9.20-beta1 is built with the unmodified standard
  library: 33c and 62 stop with `referenced frontend declaration identity '…' has no trusted physical binding`, 61b with
  `Physical declaration identity '…' selects 0 runtime declarations`. 17c, 26b, 30 and 34c have no Compose or serialization package.
  Libraries have to be rebuilt with the ten.
- The two `real /` jobs of that run failed because they got `run:…` as SDK version. They are skipped for such packages now.

**Patched build 6** (0.9.42-bierdav.6) against 0.9.41, Linux x64: nothing is worse. Fixed besides what build 5 fixes: 45, 25, 51
with every shape (51a–51l) and one check of 50 (a variable assigned in a local function). The regressions of build 5 are gone: 41,
42 (also right where 0.9.41 is not) and the copy of a `Queue`. 45b fails as on 0.9.41, which is intended. Still broken: 2 to 6, 9,
14 to 23, 29 to 40, 43, 44, 49, 50, 52 to 56, and `.name` in 36. NativeAOT collections: the same 46,789 results as with 0.9.41 on the
JIT and with every choice of roots; none differs from the JIT with AotRoots (9c15b8bb). `contains`, `in` and `containsAll` on a
`HashSet` throw `Missing projected member Contains` without roots for every element type. macOS arm64: all entries that build 6 fixes pass.

**Patched build 5** (0.9.42-bierdav.5) against 0.9.41, measured with the packages of each fix alone. Linux x64;
macOS arm64 gives the same for 10–42 except 18 and one check of 24, which fail on x64 only, and was not run for 1–9:

| Fixed | By |
|---|---|
| 1a, 1c, 1d | BierDav/dotkt#6 |
| 7, 24, 24b | #7 |
| 8c, 8d, 8e | #5 (and #9, which contains it) |
| 26, 26b, `.ordinal` in 36 | #11 |
| 27 | #9 |
| 28, 28b | #8 |
| 45b, and 45 without `remove`, which needs a newer commit of the PR (cf833df6c) | #12 |
| 46 | #14 |
| 47 | #13 |
| 48 | #10 |

Worse: 41 (#13, fixed in 57a4fadee), 42 with an early exit (#8), and in 45 the copy of a `Queue` (#12, fixed in 04f5bd787 according
to the PR, not run here). All other entries are unchanged, also 43, 44 and 49 to 53. NativeAOT collections: exactly the same cases
fail as with 0.9.41.

45b passes on build 5. PR #12 gives up those reads from 382098b77 on, because they broke programs that work on main. *Workaround* for `List<F>.Add(f)`: `val g: F = f; list.Add(g)`.

By design: `String.hashCode()` is .NET's, with another value in every process (tmyt/dotkt#167), so also the hash of a data class, `Pair`, list or map with a string in it.
Code that stores such a hash, as Metrolist does for its translations, does not find it again. The hashes of `Boolean` and `Char` have other values than on the JVM.

By design: `r is String` is true for a `StringBuilder` that went through a `CharSequence`, because that takes a snapshot as a
string (`docs/dotkt-semantics.md`, 5b). A .NET struct receiver that its own argument changes, `s.AddDays(run { s = …; 1.0 })`,
uses the new `s`; that is probably deliberate, because such a receiver is passed by address.
**NativeAOT.** `aot-collections/` runs 43,616 combinations of operation, static type and collection on the JIT and as a NativeAOT
program, and 524 programs with a single operation. ILCompiler 11.0.1, macOS arm64 and Linux x64. Without roots 3,840 of the first
43,616 throw (0.9.41; on main the same ones in an earlier set of 42,008), none gives a wrong value. Three causes: members of iterator and set interfaces that
are looked up by name are trimmed; sorting closes a generic helper at run time; so do some calls on `MutableList<*>`. With
`TrimmerRootAssembly DotKt.Stdlib` 651 are left, with AotRoots 171, with AotRoots of BierDav/dotktx.compose.tizen#9 none.

    tests/retest/aot-collections/run.sh build 0.9.41 work && tests/retest/aot-collections/run.sh all work osx-arm64 none

Not a DotKt bug: with ilc 11.0.0, a NativeAOT program that creates maps can stop with SIGTRAP. It is dotnet/runtime#136073,
fixed in ilc 11.0.1; a C# program without DotKt does it too. Crashes with 11.0.0 on linux-x64 and osx-arm64, with 0.9.41 and
main, also in `MutableStateFlow.update` (only run with 0.9.41); no crash with 10.0.15 or 11.0.1. `aot/` has the programs and the `aot` CI job runs them.

Not a compiler bug, not checked here: `Any::class.serializer()` in DotKtX.Serialization 0.1.0 is reported to return the
serializer of `Nothing` instead of failing.

`issues/` has one minimal program per bug for bug reports. `issues.sh <sdk>` runs them exactly as they are.

## Real code

`real/` builds the actual libraries at pinned commits: Compose AnimationCore (bug 2: `SpringSpec`, `TweenSpec` and
`KeyframesSpec` have no `vectorize` on 0.9.41) and kotlinx-datetime (bug 14, then bug 7 in `LocalDateTime.parse`).

`tools/find-dotkt-bugs.py` (from the libs lane) finds affected sources for bugs 1, 7, 8, 16, 17, 28, 34 and 37 in BIR. Checked against
the repros here: it reports every failing site, plus a few that happen to work.

`tools/check-il.py <output directory>...` runs ILVerify on everything that DotKt compiled there and lists the methods with
wrong code, wrong values first. It finds bugs 2, 3, 7, 24 and 26. Bugs 1, 8, 27, 28, 33, 34, 34b and 37 are
valid IL and stay invisible. ILVerify reports 35 and 36.

The rule `lost` in that script (ktor, `clr/scripts/find-dotkt-bugs.py`, BierDav/ktor#1, 960ae2e0d) finds bug 37, also through a second
local function and with a suspend function value. In a program with 33 shapes it reports the 17 that fail and no other.
