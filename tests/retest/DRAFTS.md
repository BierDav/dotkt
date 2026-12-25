# The reports of 23 December 2026

Posted on tmyt/dotkt; the last column below has the issues. Every program was run as it is written here, with `drafts.py` in this folder, on 0.9.37, 0.9.41, 0.9.42-beta1 and on tmyt/dotkt
main at c9c40800a (2026-12-23, packed from source), and on the JVM (Kotlin 2.5.0) where it needs nothing of .NET. "All" under Versions means these four.
macOS arm64. Each program is a console project with `<Project Sdk="DotKt.Sdk/…">` and `net10.0`. `// lib/…` starts a file of a second Kotlin project that it references, `// net/…` a file of a C# project.
"Table" is the number in [README.md](README.md), which has more cases and what is known about the cause.

| # | Bug | Effect | Regression | Table | Issue |
|---|---|---|---|---|---|
| 1 | `sorted()`, `maxOf` and `binarySearch` order strings by the culture, not by their characters | **silent** |  | 72 | #2708 |
| 2 | A property that narrows `Long?` to `Long` is ignored when the base class is in another assembly | **silent** | since 0.9.38 | 70 | #2709 |
| 3 | `e is IndexOutOfBoundsException` is false for the exception of a list or a string | **silent** |  | 74 | #2710 |
| 4 | Two references to the same method of the same object are not equal, so a listener can't be removed | **silent** |  | 83 | #2711 |
| 5 | A reified function that is called with `T = Int?` passes `Int?` on where Kotlin infers `Int` | **silent** |  | 71 | #2712 |
| 6 | `it is Int && it < 14` is always false when the static type is `Comparable<*>` | **silent** |  | 87 | #2713 |
| 7 | A `for` loop over a list that changes goes on instead of throwing, and can run forever | **silent** |  | 75 | #2714 |
| 8 | An object that implements a function type is not converted when a generic .NET class takes it as `T` | **silent** |  | 102 | #2715 |
| 9 | `x in 1..9` throws when `x` is null | exception | since 0.9.38 | 68 | #2716 |
| 10 | A suspend lambda with two unused parameters throws `InvalidCastException` | exception |  | 94 | #2721; fixed in 0.9.42 (#2755) |
| 11 | A reference to a member of a private nested class throws `TypeAccessException` or `MethodAccessException` | exception |  | 95 and 9c | #2722 |
| 12 | A default argument that uses something internal of its library fails for callers in another assembly | exception or build error |  | 96, 96b and 6 | #2723 |
| 13 | `CharSequence` as a type argument: `(1 to text).second` throws `InvalidCastException` | exception, partly **silent** | on main | 40, 40b, 40c, 40d, and what is left of 54 and 57 | #2707 |
| 14 | `remove` with an element of another type throws instead of returning `false` | exception |  | 76 | #2724 |
| 15 | An inline function that ignores the result of its lambda: `InvalidProgramException` when the lambda ends in an `if` with a `Unit` branch | exception |  | 78 | #2725 |
| 16 | A `var` that is assigned again and read in a local function is cast to the wrong type | exception |  | 77 | #2726 |
| 17 | `.name` of a function reference doesn't build, or throws | build error or exception |  | 4 | #2727 |
| 18 | A class that implements `MutableMap.MutableEntry<String, V>` can't be loaded | exception |  | 23 | #2728 |
| 19 | A function with `<T : Int?>` can't be called | exception |  | 32 | #2729 |
| 20 | `local?.Value` on a `ThreadLocal<Int>` throws when `local` is null | exception |  | 31 | #2730 |
| 21 | A function value passed as `Function<*>` throws `InvalidCastException` | exception |  | 44 | #2731 |
| 22 | An object that implements a function type can't be a key or value in a subclass of a .NET dictionary | exception |  | 101 | #2732 |
| 23 | NativeAOT: the name of an enum entry and the companion of a class are not found, so serializers aren't either | exception, NativeAOT only |  | 97 and 98 | #2733 |
| 24 | `ArrayList<ArrayList<Int>>()` doesn't build | build error | since 0.9.38 | 82 | #2717 |
| 25 | "inline splice: cannot splice": four arguments that a `crossinline` parameter doesn't take when it is used inside an object or a lambda | build error |  | 88, 89, 90 and 9a | #2734 |
| 26 | The argument of a `crossinline` parameter reads a `T` of a generic class from another assembly: "unresolved CIR type generic parameter" | build error |  | 93, probably also 9b | #2735 |
| 27 | `flow.map { }` in a generic class, on a flow of `T?`, doesn't build | build error |  | 84 | #2736 |
| 28 | A call of an overloaded generic function with a `vararg`, from another assembly, doesn't build | build error | yes | 91 | #2718 |
| 29 | A reference to a local function that has a default argument: "undeclared local" | build error |  | 92c | #2737 |
| 30 | A lambda in a `catch` block reads the exception, and the block makes a suspend call: "undeclared local" | build error |  | 64 | #2738 |
| 31 | A class narrows a property that its base class, in another assembly, only inherits from an interface: "do not form one unique CLR Property shape" | build error |  | 69 | #2739 |
| 32 | `remove` on an own interface that extends `MutableSet` doesn't build | build error | since 0.9.38 | 73 | #2719 |
| 33 | A class that extends `AbstractList<T?>` doesn't build | build error | since 0.9.38 | 80 | #2720 |
| 34 | `Array(n) { suspendCall() }` in a suspend function doesn't build | build error |  | 79 | #2740 |
| 35 | An `object` expression in a property of a generic class, with an `if` in its superclass argument, doesn't build | build error |  | 86 | #2741 |
| 36 | A `crossinline` suspend lambda inside another one, in a function with two type parameters, doesn't build | build error |  | 65 | #2742 |
| 37 | `break` in the condition of a `do … while` doesn't build | build error |  | 38 | #2743 |
| 38 | `buffer[0] += 2` on a `stackBuffer` stops kotc | build error |  | 52 | #2744 |
| 39 | Multiplatform: a member that only the `actual` class declares is demanded from an `expect` subclass | build error |  | 5 | #2745 |
| 40 | `@get:JvmName` on a property of an interface stops the build | build error |  | 81 | #2746 |
| 41 | A local function in a `for` loop doesn't build | build error |  | 67 | #2747 |
| 42 | A public field of a generic .NET class is read through the wrong type when the type argument is a function | IL only | yes | 100 | #2748 |
| 43 | NativeAOT: `reverse`, `removeLast`, `removeAll { }` and `asReversed` on a `MutableList<*>` throw | exception, NativeAOT only |  | 103 | #2774, left over from #2671; fixed on main (#2846), not in 0.9.42 |
| 44 | An `ArrayList` or a set doesn't find a `CharSequence` that it contains | **silent** |  | 104 and what is left of 40 | #2775, left over from #2707; fixed in 0.9.42 (#2777) |

# Wrong result without an error

## 1. `sorted()`, `maxOf` and `binarySearch` order strings by the culture, not by their characters

Table 72.

```kotlin
fun main() {
    println(listOf("a", "B", "c", "D").sorted())
    println(maxOf("a", "B"))
    println(listOf("B", "D", "a", "c").binarySearch("D"))
}
```

**Expected:** `[B, D, a, c]`, `a`, `1`

**Actual:** `[a, B, c, D]`, `B`, `1`

Everything that goes through `Comparable<String>` does this: `sortedBy`, `compareBy`, `compareValues`, `in "A".."z"`, a generic `a < b`. `"B" < "a"` and `"a".compareTo("B")` are right, so the two disagree in one program. A binary search in a list that is sorted by characters can miss an element, and `"a\u200b"` counts as equal to `"a"`.

**Versions:** all.

**Workaround:** `<InvariantGlobalization>true</InvariantGlobalization>` in the project of the app.

**Cause** (from reading the code): `clrErasedCompareTo` in `ComparisonsClr.kt` calls `String.CompareTo(object)`, which uses the current culture.

## 2. A property that narrows `Long?` to `Long` is ignored when the base class is in another assembly

Table 70. Regression: right on 0.9.37, wrong since 0.9.38.

```kotlin
import lib.*

class Text : Body() {
    override val length: Long = 3
}

fun main() {
    println(lengthOf(Text()))
}
// lib/Lib.kt
package lib

abstract class Body {
    open val length: Long? get() = null
}

fun lengthOf(body: Body): Long? = body.length
```

**Expected:** `3`

**Actual:** `null`

The base class's value is used wherever the object has the base type. The same with `Int` and `Boolean`, with functions (`fun size(): Int` over `Int?`), constructor properties and object expressions. `String` over `String?`, an interface as the base, and one assembly are right.

**Versions:** 0.9.41, 0.9.42-beta1, main. The first merge that has it is #2341 (78ac4d8df).

**Workaround:** keep the nullable type, `override val length: Long? = 3`.

## 3. `e is IndexOutOfBoundsException` is false for the exception of a list or a string

Table 74.

```kotlin
fun kind(e: Throwable?): String = when (e) {
    is IllegalArgumentException -> "argument"
    is IndexOutOfBoundsException -> "index"
    else -> "other"
}

fun main() {
    println(kind(runCatching { mutableListOf("a")[7] }.exceptionOrNull()))
    println(kind(runCatching { "abc".substring(7) }.exceptionOrNull()))
}
```

**Expected:** `index`, `index`

**Actual:** `argument`, `argument`

.NET throws an `ArgumentOutOfRangeException`. `catch (e: IndexOutOfBoundsException)` accepts it, `is` doesn't. It is also an `ArgumentException`, so `is IllegalArgumentException` is true, and a `catch (e: IllegalArgumentException)` that stands first takes it. The exceptions of arrays and of `"abc"[7]` are right.

**Versions:** all.

**Workaround:** use `catch (e: IndexOutOfBoundsException)`, before any `catch` of `IllegalArgumentException`.

## 4. Two references to the same method of the same object are not equal, so a listener can't be removed

Table 83.

```kotlin
class Screen {
    fun refresh() {}
}

fun main() {
    val listeners = mutableListOf<() -> Unit>()
    val screen = Screen()
    listeners.add(screen::refresh)
    listeners.remove(screen::refresh)
    println(listeners.size)
}
```

**Expected:** `0`

**Actual:** `1`

**Versions:** all.

**Workaround:** keep the reference: `val listener: () -> Unit = screen::refresh`, and pass that both times.

## 5. A reified function that is called with `T = Int?` passes `Int?` on where Kotlin infers `Int`

Table 71.

```kotlin
inline fun <reified U : Any> kind(value: U?): String = when (U::class) {
    Int::class -> "Int"
    String::class -> "String"
    else -> "other"
}

inline fun <reified T> outer(value: T): String = kind(value)

fun main() {
    println(outer<String?>("a"))
    println(outer<Int?>(1))
}
```

**Expected:** `String`, `Int`

**Actual:** `String`, `other`

**Versions:** all.

**Workaround:** check for null first and call it with the type argument `Int`.

**Cause** (seen in the BIR): Kotlin infers `T & Any` for `U`. kotc writes `T`, so `U` becomes `Nullable<int>`.

## 6. `it is Int && it < 14` is always false when the static type is `Comparable<*>`

Table 87.

```kotlin
fun main() {
    val small = listOf(1, 20, "a").filter { it is Int && it < 14 }
    println(small)
}
```

**Expected:** `[1]`

**Actual:** `[]`

`Comparable<*> & Any` is what Kotlin infers for a list of numbers and strings. `==` after the check is right, and so is everything with a list of `Any`.

**Versions:** all.

**Workaround:** `listOf<Any>(…)`, or `(it as Int) < 14` after the check.

## 7. A `for` loop over a list that changes goes on instead of throwing, and can run forever

Table 75.

```kotlin
fun main() {
    val list = mutableListOf(1, 2, 3)
    try {
        for (x in list) {
            if (list.size > 9) break
            list.add(x)
        }
        println("no exception, ${list.size} elements")
    } catch (e: ConcurrentModificationException) {
        println("ConcurrentModificationException")
    }
}
```

**Expected:** `ConcurrentModificationException`

**Actual:** `no exception, 10 elements`

Without the `break` the loop never ends. Removing an element makes the loop skip others. `list.forEach { list.add(it) }` throws .NET's `InvalidOperationException`, which `catch (e: ConcurrentModificationException)` doesn't take. Sets and maps are right. The JVM doesn't promise this exception either, but its lists always throw it here.

**Versions:** all.

**Workaround:** loop over a copy, `for (x in list.toList())`.

**Cause** (from reading the code): `ArrayListIterator` in `TypeAliasesClr.kt` has no modification count.

## 8. An object that implements a function type is not converted when a generic .NET class takes it as `T`

Table 102.

```kotlin
class Next : (Int) -> Int {
    override fun invoke(p1: Int): Int = p1 + 1
}

fun main() {
    println(net.Box<(Int) -> Int>().Check { it + 1 })
    println(net.Box<(Int) -> Int>().Check(Next()))
}
// net/Box.cs
namespace net;

public class Box<T>
{
    public string Check(T value) => typeof(T).IsInstanceOfType(value) ? "a T" : "not a T";
}
```

**Expected:** `a T`, `a T`

**Actual:** `a T`, `not a T`

The .NET class gets a `Next` where it expects a `Func<int, int>`. The call succeeds. The error comes later, when the class or its caller uses the value: `ArrayTypeMismatchException`, `InvalidCastException`, or none. Constructors and properties of type `T` do the same. A generic .NET method, a parameter of a delegate type and a lambda are right. #2636 is about star projections and erased collections; its fix, #2652, didn't change this when it was tested (0ea59b1da).

**Versions:** all. On 0.9.37 a property of type `T` is right.

**Workaround:** `val f: (Int) -> Int = Next()`, then pass `f`.

## 44. An `ArrayList` or a set doesn't find a `CharSequence` that it contains

Table 104 and what is left of 40. Left over from #2707, which is closed.

```kotlin
fun main() {
    val text: CharSequence = "abc"
    println(arrayListOf(text).contains(text))
    println(setOf(text, text).size)
}
```

**Expected:** `true`, `1`

**Actual:** `False`, `2`, without an error

With `text: CharSequence = "abc"` also:

| Code | Expected | Actual |
|---|---|---|
| `listOf(text, "x").contains(text)`, `setOf(text).contains(text)`, `hashSetOf(text).contains(text)` | `true` | `false` |
| `mutableListOf(text).remove(text)` | `true` | `false` |
| `arrayListOf(text).lastIndexOf(text)`, `mutableListOf(text).indexOf("abc")` | `0` | `-1` |
| `listOf(text, text).distinct().size` | `1` | `2` |
| `arrayListOf(text) == arrayListOf(text)` | `true` | `false` |

`arrayOf(text).contains(text)` is `false` too, but right when the array is in a variable first. Also right are `listOf(text)` with a single element, `List<Any>`, and keys and values of maps.

In a project that has a `CharSequence` class of its own, the same object is found, but an equal string isn't: `arrayListOf(text).contains("abc")` is `false`.

**Versions:** 0.9.37, 0.9.41 and main e74684daa (osx-arm64; the last two also linux-x64). On 0.9.41 and main 4b9d5b8e0 `setOf(text)` and `listOf(text)` threw the `InvalidCastException` of #2707.

**Workaround:** a `List<String>` or `Set<String>`, with `text.toString()`.

# Exception at run time

## 9. `x in 1..9` throws when `x` is null

Table 68. Regression: right on 0.9.37, wrong since 0.9.38.

```kotlin
fun main() {
    val x: Int? = null
    println(if (x in 1..9) "in" else "not in")
}
```

**Expected:** `not in`

**Actual:** `System.InvalidOperationException: Nullable object must have a value.`

The same with `!in`, `until`, `Long?`, `Char?`, a range in a variable and `when` branches, so also `text.getOrNull(i) in 'a'..'z'` behind the end of a text. `step`, `downTo` and lists are right.

**Versions:** 0.9.41, 0.9.42-beta1, main. The first merge that has it is #2473 (52fe46fcf).

**Workaround:** `x != null && x in 1..9`.

**Cause** (seen in the CIR): bir2cir reads `.Value` of the argument, although the parameter of `contains` is nullable.

## 10. A suspend lambda with two unused parameters throws `InvalidCastException`

Table 94.

```kotlin
import kotlin.coroutines.*

suspend fun each(name: String, count: Int, action: suspend (String, Int) -> String): String = action(name, count)

fun main() {
    val block: suspend () -> Unit = { println(each("a", 1) { _, _ -> "called" }) }
    block.startCoroutine(Continuation(EmptyCoroutineContext) { it.getOrThrow() })
}
```

**Expected:** `called`

**Actual:** `System.InvalidCastException: Unable to cast object of type 'System.Int32' to type 'System.String'.`

`combine(a, b, c) { _, _, _ -> … }` of kotlinx.coroutines is the usual place. One unused parameter, unused parameters of the same type, and a lambda that isn't `suspend` are right.

**Versions:** all.

**Workaround:** give the parameters names.

**Cause** (seen in the BIR): every unused parameter is called `<unused var>`. The class of the lambda finds its parameters by name, so all of them get the last value.

## 11. A reference to a member of a private nested class throws `TypeAccessException` or `MethodAccessException`

Table 95 and 9c.

```kotlin
class Search {
    private class Hit(val url: String)
    private val hits = listOf(Hit("first"), Hit("second"))

    fun urls(): List<String> = hits.map(Hit::url)
}

fun main() {
    println(Search().urls())
}
```

**Expected:** `[first, second]`

**Actual:** `System.TypeAccessException: Attempt by method 'dotkt$MainKt$PropertyFunctionAdapter0.invoke(System.Object)' to access type 'Search+Hit' failed.`

A reference to the constructor fails too:

```kotlin
class Search {
    private class Hit(val url: String)

    fun first(): String = listOf("first").map(::Hit)[0].url
}

fun main() {
    println(Search().first())
}
```

**Expected:** `first`

**Actual:** `System.MethodAccessException: Attempt by method 'MainKt.dotkt:ctorref:0(System.Object)' to access method 'Search+Hit..ctor(System.String)' failed.`

**Versions:** all.

**Workaround:** a lambda, `hits.map { it.url }`.

**Cause:** the code for the reference is put into the class of the file, or a class next to it, outside `Search`.

## 12. A default argument that uses something internal of its library fails for callers in another assembly

Table 96, 96b and 6. The default is evaluated in the calling assembly, which may not use the library's internal declarations. Depending on what the default uses, the call throws or the caller doesn't build.

```kotlin
import lib.*

fun main() {
    println(greeting())
}
// lib/Lib.kt
package lib

internal object Defaults {
    val greeting = "hello"
}

fun greeting(text: String = Defaults.greeting): String = text
```

**Expected:** `hello`

**Actual:** `System.FieldAccessException: Attempt by method 'MainKt.main()' to access field 'lib.Defaults.INSTANCE' failed.`

A private object and an internal class do the same. With Compose, a class or an ordinary function that has a default `content: @Composable () -> Unit = { … }` is affected, because the compiler plugin keeps such a lambda in an internal object.

A reference to an internal function doesn't build:

```kotlin
import lib.*

fun main() {
    println(Speaker().say("you"))
}
// lib/Lib.kt
package lib

internal fun shout(text: String) = text.uppercase()

class Speaker(val say: (String) -> String = ::shout)
```

**Expected:** `YOU`

**Actual:** `ilemit: MainKt.__dflt$lambda$5 [callStatic]: ilemit: no member of the target reference set matches lib!…::shout(…)`

Nor does an internal companion:

```kotlin
import lib.*

fun main() {
    println(next())
}
// lib/Lib.kt
package lib

class Marker(val id: Int) {
    internal companion object {
        internal val FIRST = Marker(42)
    }
}

fun next(marker: Marker = Marker.FIRST): Int = marker.id + 1
```

**Expected:** `43`

**Actual:** `bir2cir: companionValue survived CLR companion use binding: owner=lib.Marker semantic=lib.Marker+$Companion`

A call of an internal function and an internal top-level value are right as defaults. #819 (closed) was the same for protected fields.

**Versions:** all.

**Workaround:** in the library, an internal function that returns the value, `text: String = defaultGreeting()`. For the caller: pass the argument.

## 13. `CharSequence` as a type argument: `(1 to text).second` throws `InvalidCastException`

Table 40, 40b, 40c, 40d, and what is left of 54 and 57.

```kotlin
fun main() {
    val text: CharSequence = "abc"
    println((1 to text).second.length)
}
```

**Expected:** `3`

**Actual:** `System.InvalidCastException: Unable to cast object of type 'System.String' to type 'dotkt$CharSequence'.`

A string goes through the `T` of a generic function or class and isn't a `dotkt$CharSequence` when it comes out.

**New on main:** an ordinary generic function of the same project fails too. It is right on 0.9.37, 0.9.41 and 0.9.42-beta1, so no release has this yet. It came with #2682 (1e1b1a974); with the merge before that it is right.

```kotlin
fun <T> same(value: T): T = value

fun main() {
    val text: CharSequence = "abc"
    println(same(text).length)
}
```

**Expected:** `3`

**Actual on main:** the same `InvalidCastException`

Also:

| Code, with `text: CharSequence` and `list: List<CharSequence>` | Result |
|---|---|
| `list.contains(text)` | `false`, without an error |
| `map.getValue(1)`, `requireNotNull(maybe)`, `val z by lazy { text }`, a generic member function | `InvalidCastException` |
| `list.filter { … }` | `ArgumentException` |
| `suspend fun <T> same(value: T)`, called as `same<CharSequence>("abc")` | `InvalidCastException` |
| `start<CharSequence> { "abc" }`, where `start` takes a `suspend () -> T`, in a project with its own `CharSequence` class | `InvalidCastException` |

`list[0]`, `map[1]` and `for` are right. #2658 fixed the direct uses. #1200 would probably solve this one.

**Versions:** all, except for the second program. `requireNotNull` and `lazy` are right on 0.9.37.

**Workaround:** `text.toString()`.

## 14. `remove` with an element of another type throws instead of returning `false`

Table 76.

```kotlin
fun main() {
    val numbers = mutableListOf(1, 2)
    println(if (numbers.remove("x" as Any?)) "removed" else "not removed")
}
```

**Expected:** `not removed`

**Actual:** `System.ArgumentException: Object of type 'System.String' cannot be converted to type 'System.Int32'.`

The same for `map.keys` and `map.entries`; `map.entries.remove(null as Any?)` throws a `NullReferenceException`. `contains` is right.

**Versions:** all.

**Workaround:** `numbers.removeAll { it == x }`.

**Cause:** `starProjectionInvoke` passes the element on without checking its type.

## 15. An inline function that ignores the result of its lambda: `InvalidProgramException` when the lambda ends in an `if` with a `Unit` branch

Table 78.

```kotlin
inline fun discard(block: () -> Any?) { block() }

fun touch() = println("touched")

fun main() {
    val flag = false
    discard { if (flag) "unused" else touch() }
}
```

**Expected:** `touched`

**Actual:** `System.InvalidProgramException: Common Language Runtime detected an invalid program.`

ILVerify reports a `StackUnderflow`. Without the `if`, or with `val result = block()` in the inline function, it is right. #701 (closed) was about a `Unit` result that is passed on.

**Versions:** all.

**Workaround:** end the lambda with `Unit`.

## 16. A `var` that is assigned again and read in a local function is cast to the wrong type

Table 77.

```kotlin
class Box<E>(val items: MutableList<E>) {
    fun put(element: E): Int { items.add(element); return items.size }
}

val SHARED = Box<Any?>(mutableListOf())

@Suppress("UNCHECKED_CAST")
fun <E> box(): Box<E> = SHARED as Box<E>

fun main() {
    var box = box<String>()
    fun put(): Int = box.put("x")
    println(put())
    box = box()
}
```

**Expected:** `1`

**Actual:** `` System.InvalidCastException: Unable to cast object of type 'Box`2[System.Object,System.Object]' to type 'Box`2[System.String,System.String]'. ``

Shared empty collections are made this way, `EMPTY as Collection<E>`. A lambda in place of the local function, a `val` and a field are right.

**Versions:** all.

**Workaround:** a lambda in place of the local function.

**Cause** (seen in the CIR): the local function gets the variable by reference as `Box<String>`, elsewhere it is `Box$star`.

## 17. `.name` of a function reference doesn't build, or throws

Table 4.

```kotlin
fun open(x: Int) = x

fun main() {
    println(::open.name)
}
```

**Expected:** `open`

**Actual:** `bir2cir: inherited call 'name' selects a declaring application outside its receiver hierarchy`

With the reference in a parameter it builds and throws:

```kotlin
import kotlin.reflect.KFunction

fun open() {}

fun name(f: KFunction<Unit>) = f.name

fun main() {
    println(name(::open))
}
```

**Expected:** `open`

**Actual:** `` System.InvalidCastException: Unable to cast object of type 'System.Func`1[System.Object]' to type 'kotlin.reflect.KCallable$star'. ``

The name of a property reference is right.

**Versions:** all.

**Workaround:** the name as a string.

## 18. A class that implements `MutableMap.MutableEntry<String, V>` can't be loaded

Table 23.

```kotlin
class Entry<V>(override val key: String, override var value: V) : MutableMap.MutableEntry<String, V> {
    override fun setValue(newValue: V): V { val old = value; value = newValue; return old }
}

fun main() {
    println(Entry("a", 1).key)
}
```

**Expected:** `a`

**Actual:** `` System.TypeLoadException: Method 'get_key' in type 'Entry`2' from assembly 'app, …' does not have an implementation. ``

With two generic arguments, `Entry<K, V> : MutableMap.MutableEntry<K, V>`, and with `Map.Entry<String, V>` it is right.

**Versions:** all.

**Workaround:** make both type arguments generic.

## 19. A function with `<T : Int?>` can't be called

Table 32.

```kotlin
fun <T : Int?> same(value: T): T = value

fun main() {
    println(same(5))
}
```

**Expected:** `5`

**Actual:** `System.Security.VerificationException: Method MainKt.same: type argument 'System.Int32' violates the constraint of type parameter 'T'.`

The same with an `Int?` argument and with `<T : Level?>` for a plain enum. `<T : Int>` and `<T : Number?>` are right.

**Versions:** all.

**Workaround:** `Int?` in place of `T`.

## 20. `local?.Value` on a `ThreadLocal<Int>` throws when `local` is null

Table 31.

```kotlin
import System.Threading.ThreadLocal

fun value(local: ThreadLocal<Int>?): Int? = local?.Value

fun main() {
    println(value(null))
}
```

**Expected:** `null`

**Actual:** `System.NullReferenceException: Object reference not set to an instance of an object.`

`AsyncLocal<Int>` does the same. The two have a getter that returns `[MaybeNull] T`. 18 other getters and methods of .NET are right.

**Versions:** all.

**Workaround:** `if (local == null) null else local.Value`.

## 21. A function value passed as `Function<*>` throws `InvalidCastException`

Table 44.

```kotlin
fun accept(f: Function<*>) = "ok"

fun main() {
    println(accept { x: Int -> x + 1 })
}
```

**Expected:** `ok`

**Actual:** `` System.InvalidCastException: Unable to cast object of type 'System.Func`2[System.Object,System.Object]' to type 'kotlin.Function$star'. ``

**Versions:** all.

**Workaround:** a parameter of type `Any`.

## 22. An object that implements a function type can't be a key or value in a subclass of a .NET dictionary

Table 101.

```kotlin
class Next : (Int) -> Int {
    override fun invoke(p1: Int): Int = p1 + 1
}

@Suppress("UNCHECKED_CAST")
fun main() {
    val map = net.Derived<(Int) -> Int, Int>() as Any as MutableMap<(Int) -> Int, Int>
    val key = Next()
    map[key] = 7
    println(map[key])
}
// net/Derived.cs
namespace net;

public class Derived<K, V> : System.Collections.Generic.Dictionary<K, V> { }
```

**Expected:** `7`

**Actual:** `` System.ArgumentException: The value "Next" is not of type "System.Func`2[System.Object,System.Object]" and cannot be used in this generic collection. ``

`map[key]` and `containsKey` find nothing when the entry is there. Subclasses of `OrderedDictionary`, `ConcurrentDictionary`, `SortedDictionary`, `SortedList` and `ReadOnlyDictionary` do the same. .NET's own classes are part of #2636. The open #2652 solves those and leaves subclasses as they are.

**Versions:** all.

**Workaround:** `val f: (Int) -> Int = key`, then `Add(f, 7)` on the .NET class, or a lambda.

## 23. NativeAOT: the name of an enum entry and the companion of a class are not found, so serializers aren't either

<!-- NativeAOT -->
Table 97 and 98. Right with the JIT.

```kotlin
enum class Tone(val hue: Int) { WARM(30), COLD(210) }

fun name(value: Enum<*>) = value.name

fun main() {
    println(Tone.COLD.name)
    println(name(Tone.COLD))
}
```

**Expected:** `COLD`, `COLD`

**Actual:** `COLD`, then `System.InvalidOperationException: Missing enum 0 field`

```kotlin
import kotlin.reflect.full.companionObjectInstance

class Song { companion object { override fun toString() = "the companion of Song" } }

fun main() {
    println(Song::class.companionObjectInstance)
}
```

**Expected:** `the companion of Song`

**Actual:** `System.NullReferenceException` in `EnumRuntimeKt.companionSingleton`

`EnumRuntime.kt` looks both up as fields by name, and NativeAOT drops the metadata of fields that nothing names. The first happens with enums that have a constructor parameter, also for `.ordinal` and through `T : Enum<T>`.

The second stops `Json.encodeToString(song)` and `Json.decodeFromString<List<Song>>(…)`: every serializer that is looked up by its type. On 0.9.41 that lookup first fails with "`MethodInfo.MakeGenericMethod()` is not compatible with AOT compilation", and with roots for that it reaches this one.

**Versions:** all. The serializers were run on 0.9.41 with DotKtX.Serialization 0.1.0; no published version can be used with main.

**Workaround:** an rd.xml with `<Type Name="Tone" Dynamic="Required All" />` for every such enum and every companion (the types that `KotlinEnumRuntimeApiAttribute` and `KotlinCompanionInstanceAttribute` name), or passing the serializer, `Json.encodeToString(Song.serializer(), song)`.

## 43. NativeAOT: `reverse`, `removeLast`, `removeAll { }` and `asReversed` on a `MutableList<*>` throw

<!-- NativeAOT -->
Table 103. Right with the JIT.

```kotlin
fun letters(): MutableList<*> = mutableListOf("a", "b", "c")

fun main() {
    println(letters().removeLast())
}
```

**Expected:** `c`

**Actual:** `` System.NotSupportedException: 'MainKt+dotkt$captured$0.Invoke[System.String,System.Object](System.Object)' is missing native code. MethodInfo.MakeGenericMethod() is not compatible with AOT compilation. ``

`list.reverse()`, `list.removeAll { it == "b" }` and `list.asReversed()` do the same, and `list.reverse()` is right when the static type is `MutableList<String>`. What is missing is generated in the program itself, so `<TrimmerRootAssembly Include="DotKt.Stdlib" />` doesn't help. #2671 fixed the other collection operations.

**Versions:** 0.9.37, 0.9.41 and main 4b9d5b8e0 (osx-arm64), and main e74684daa (linux-x64). 4b9d5b8e0 also on linux-x64 with ILCompiler 11.0.1. On 0.9.37 the message is `Missing star-projection method MainKt+dotkt$captured$0.Invoke …`.

**Workaround:** `(list as MutableList<Any?>).removeLast()`.

# Build errors

## 24. `ArrayList<ArrayList<Int>>()` doesn't build

Table 82. Regression: right on 0.9.37, wrong since 0.9.38.

```kotlin
fun main() {
    val rows = ArrayList<ArrayList<Int>>()
    rows.add(arrayListOf(1))
    println(rows[0][0])
}
```

**Expected:** `1`

**Actual:** `bir2cir: Alias 'kotlin.collections.ArrayList' application has 1 physical arguments; its declaration frame requires 3`

`ArrayList<MutableList<Int>>()`, `mutableListOf<ArrayList<Int>>()` and `HashMap<String, ArrayList<…>>()` build.

**Versions:** 0.9.41, 0.9.42-beta1, main.

**Workaround:** `ArrayList<MutableList<Int>>()`.

## 25. "inline splice: cannot splice": four arguments that a `crossinline` parameter doesn't take when it is used inside an object or a lambda

Table 88, 89, 90 and 9a. In all of them the inline function doesn't call its parameter itself, but in an object or lambda that it creates, as `onDispose { }` of Compose does. A plain lambda works. They stop in the same step of bir2cir with a different `reason`, so they may need more than one fix.

**A suspend lambda in the argument**

```kotlin
import kotlin.coroutines.*

interface Handle { fun close() }

inline fun handle(crossinline onClose: () -> Unit): Handle = object : Handle { override fun close() { onClose() } }

fun launch(block: suspend () -> Unit) = block.startCoroutine(Continuation(EmptyCoroutineContext) { it.getOrThrow() })

fun main() {
    handle { launch { println("closed") } }.close()
}
```

**Expected:** `closed`

**Actual:** `bir2cir: inline splice: cannot splice MainKt.handle (pc=1 ga=0): lambda param '__inls5$onClose' in a non-invoke position could not be materialized […] [reason=MC:unmaterializable-nested]`

**Workaround:** create the suspend lambda before the call.

**A bound reference in the argument**

```kotlin
class Door(private val name: String) { fun open(visitor: String) = "$name opens for $visitor" }

interface Later { fun run(): String }

inline fun later(crossinline block: () -> String): Later = object : Later { override fun run(): String = block() }

fun main() {
    val door = Door("front")
    println(later { "Ann".let(door::open) }.run())
}
```

**Expected:** `front opens for Ann`

**Actual:** the same with `[reason=MC:stray-local]`

**Workaround:** a lambda, `"Ann".let { door.open(it) }`.

**A value that a local function captured, in a lambda of that function**

```kotlin
interface Later { fun run(): String }

inline fun later(crossinline block: () -> String): Later = object : Later { override fun run(): String = block() }

fun call(make: () -> Later): String = make().run()

fun greet(greeting: String): String {
    fun one(): String = call { later { greeting } }
    return one()
}

fun main() {
    println(greet("hello"))
}
```

**Expected:** `hello`

**Actual:** the same with `[reason=MC:this-outside-synthclass]`

**Workaround:** a copy in the local function, `val own = greeting`.

**A lambda that captures, through a suspend inline function of a library**

```kotlin
import lib.*
import kotlin.coroutines.*

inline fun finish(slot: Slot, crossinline ready: () -> Boolean) {
    ready()
    slot.result = Unit
}

suspend inline fun wait(crossinline ready: () -> Boolean) {
    while (ready()) suspendSlot { finish(it, ready) }
}

suspend fun work() { var n = 0; wait { n++ < 3 }; println(n) }

fun main() {
    ::work.startCoroutine(Continuation(EmptyCoroutineContext) { it.getOrThrow() })
}
// lib/Lib.kt
package lib

import kotlin.coroutines.intrinsics.*

class Slot { var result: Any? = COROUTINE_SUSPENDED }

suspend inline fun suspendSlot(crossinline block: (Slot) -> Unit): Unit =
    suspendCoroutineUninterceptedOrReturn { val slot = Slot(); block(slot); slot.result }
```

**Expected:** `5`

**Actual:** `bir2cir: inline splice: cannot splice lib.LibKt.suspendSlot (pc=1 ga=0): […] [reason=MC:stray-local]`

`suspendCancellableCoroutine` has this shape.

**Workaround:** call `suspendSlot` from a function that isn't inline.

**Versions** (all four)**:** all.

## 26. The argument of a `crossinline` parameter reads a `T` of a generic class from another assembly: "unresolved CIR type generic parameter"

Table 93, probably also 9b.

```kotlin
import lib.*

interface Later { fun run(): String }

inline fun later(crossinline block: () -> String): Later = object : Later { override fun run(): String = block() }

fun main() {
    val cell = Cell("text")
    println(later { cell.value }.run())
}
// lib/Lib.kt
package lib

class Cell<T>(val value: T)
```

**Expected:** `text`

**Actual:** `ilemit: Main.kt:7: MainKt.main [newBoundDelegate]: unresolved CIR type generic parameter at index 1; bir2cir must provide the exact CLR generic-parameter frame`

`onDispose { state.value }` in Compose is the usual place. With a class of the same assembly it builds. #557 (closed) was the same for constructors.

**Versions:** all.

**Workaround:** `val read = { cell.value }`, then `later { read() }`.

**Cause** (seen in the CIR): the call to `value` names the declared return type `T`, which belongs to `Cell`. The step that moves the argument into a class of its own takes it for a type parameter of the surrounding code.

## 27. `flow.map { }` in a generic class, on a flow of `T?`, doesn't build

<!-- Package: DotKtX.Coroutines * -->
Table 84.

```kotlin
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.runBlocking

class Bus<T : Any>(first: T?) {
    val latest = MutableStateFlow(first).map { it }
}

fun main() {
    println(runBlocking { Bus("a").latest.first() })
}
```

**Expected:** `a`

**Actual:** `bir2cir: Source generic index 4 does not belong to frame of arity 3`

Also in a function of the class, with `mapNotNull`, and with a type that contains `T?`, such as `Pair<Int, T?>`. With `T` it builds.

**Versions:** all, each with the DotKtX.Coroutines that belongs to it.

**Workaround:** `flow { source.collect { emit(it) } }`.

## 28. A call of an overloaded generic function with a `vararg`, from another assembly, doesn't build

Table 91. Regression: right on 0.9.37.

```kotlin
import lib.keep

fun main() {
    println(keep("a", "b", value = "made"))
}
// lib/Lib.kt
package lib

fun <T> keep(vararg keys: String, value: T): T = value
fun <T> keep(vararg keys: Int, value: T): T = value
```

**Expected:** `made`

**Actual:** `bir2cir: Main.kt:3:1: main [callStatic lib.LibKt.keep]: frontend declaration identity '…' selects 'lib.LibKt.keep' but neither its semantic parameter signature (…) nor its physical parameter signature (…) validates the call signature ({System.Array}, …)`

`rememberSerializable` and `produceState` with five or more keys of Compose are of this kind. The overload with `Int`, functions that aren't generic, and a function without an overload build. #2592 and #2554 (closed) were the same check for function types.

**Versions:** 0.9.41, 0.9.42-beta1, main.

**Workaround:** a function of your own that does the same.

**Cause** (confirmed): the right function is already selected, and `TryDeclarationIdentityMethod` in `ReferenceMetadataIndex.cs` refuses it, because the call names the `vararg` as `System.Array`. Without this check the program builds and prints `made`.

## 29. A reference to a local function that has a default argument: "undeclared local"

Table 92c.

```kotlin
fun ask(answer: (String) -> String): String = answer("Ann")

fun greet(greeting: String): String {
    fun one(name: String, end: String = "!") = "$greeting $name$end"
    return ask(::one)
}

fun main() {
    println(greet("hello"))
}
```

**Expected:** `hello Ann!`

**Actual:** `bir2cir: MainKt.dotkt:mref:0: sanity: 'local' references undeclared local 'greeting' (no matching var/param in scope)`

The function has to read a value of the outer function. Up to 0.9.42-beta1, a lambda that leaves out an argument failed in the same way when the default value reads the outer function (`first: String = greeting`); #2698 solved that on main.

**Versions:** all.

**Workaround:** a lambda, `ask { one(it) }`.

## 30. A lambda in a `catch` block reads the exception, and the block makes a suspend call: "undeclared local"

Table 64.

```kotlin
import kotlin.coroutines.*

suspend fun <T> within(block: suspend () -> T): T = block()

suspend fun message(): String =
    try { error("failed") } catch (e: Exception) { within { "" + e.message } }

fun main() {
    val block: suspend () -> Unit = { println(message()) }
    block.startCoroutine(Continuation(EmptyCoroutineContext) { it.getOrThrow() })
}
```

**Expected:** `failed`

**Actual:** `bir2cir: MainKt_message$sm.invokeSuspend: sanity: 'local' references undeclared local 'dotkt$local0' (no matching var/param in scope)`

`catch (e: Exception) { withContext(Dispatchers.Main) { show(e.message) } }` is the usual place. In a suspend lambda, in place of the function `message`, it builds.

**Versions:** all.

**Workaround:** `val c = e` first, and `c` in the lambda.

## 31. A class narrows a property that its base class, in another assembly, only inherits from an interface: "do not form one unique CLR Property shape"

Table 69.

```kotlin
import lib.*

class SmallConfig : Config()
class Small(override val config: SmallConfig) : ServiceBase()

fun main() {
    println(Small(SmallConfig()).config.name)
}
// lib/Lib.kt
package lib

open class Config { val name = "base" }
interface Service { val config: Config }
abstract class ServiceBase : Service
```

**Expected:** `base`

**Actual:** `bir2cir: property override bridges do not form one unique CLR Property shape: owner=Small, property=config, accessor=get, …`

Functions, a class that implements the interface itself, and one assembly build. #1658 (closed) has the same message for a default getter in a generic interface.

**Versions:** all.

**Workaround:** a local abstract class in between that declares the property with the old type.

## 32. `remove` on an own interface that extends `MutableSet` doesn't build

Table 73. Regression: right on 0.9.37, wrong since 0.9.38.

```kotlin
interface Bag<E> : MutableSet<E>

class RealBag<E>(private val items: MutableSet<E>) : Bag<E>, MutableSet<E> by items

class Box<T>(val value: T)

fun main() {
    val bag: Bag<Box<Int>> = RealBag(mutableSetOf())
    val box = Box(1)
    bag.add(box)
    bag.remove(box)
    println(bag.size)
}
```

**Expected:** `0`

**Actual:** `bir2cir: Main.cir.json: bound call 'Bag$star.Remove' carries no selected declaration; its producer must record the declaration it selected`

`MutableList` and `MutableCollection` as the base and `clear()` do the same. It needs a generic class of the project as the element. `add`, `contains` and `MutableMap` build.

**Versions:** 0.9.41, 0.9.42-beta1, main. The first merge that has it is #2512 (2a73e0302).

**Workaround:** `(bag as MutableSet<Box<Int>>).remove(box)`.

## 33. A class that extends `AbstractList<T?>` doesn't build

Table 80. Regression: right on 0.9.37, wrong since 0.9.38.

```kotlin
class Padded<T>(val items: List<T>) : AbstractList<T?>() {
    override val size: Int get() = items.size + 1
    override fun get(index: Int): T? = if (index == 0) null else items[index - 1]
}

fun main() {
    println(Padded(listOf("a"))[1])
}
```

**Expected:** `a`

**Actual:** `` bir2cir: external base MethodImpl 'kotlin.collections.AbstractList`2.get' disagrees with its selected CLR name 'get_Item' ``

`AbstractList<T>` builds.

**Versions:** 0.9.41, 0.9.42-beta1, main.

**Workaround:** delegation, `class Padded<T>(items: List<T>) : List<T?> by listOf<T?>(null) + items`, or a class in between that extends `AbstractList<E>`, implements `size` and `get` itself, and is extended as `Base<T?>`.

## 34. `Array(n) { suspendCall() }` in a suspend function doesn't build

Table 79.

```kotlin
import kotlin.coroutines.*

suspend fun value(): Int = 5

suspend fun values(): Array<Int> = Array(2) { value() }

fun main() {
    val block: suspend () -> Unit = { println(values().size) }
    block.startCoroutine(Continuation(EmptyCoroutineContext) { it.getOrThrow() })
}
```

**Expected:** `2`

**Actual:** `bir2cir: Unconsumed lowering fact on BirCallStatic`

#2678 (closed) had the same message for a generic suspend override. #2704, which solved that, doesn't change this.

**Versions:** all.

**Workaround:** `List(2) { value() }.toTypedArray()`.

## 35. An `object` expression in a property of a generic class, with an `if` in its superclass argument, doesn't build

Table 86.

```kotlin
abstract class Base<T : Any>(val first: T?)

class Items<T : Any>(list: List<T>) {
    private val view = object : Base<T>(if (list.isEmpty()) null else list[0]) {}
    fun first() = view.first
}

fun main() {
    println(Items(listOf("a", "b")).first())
}
```

**Expected:** `a`

**Actual:** `ilemit: unscoped CIR type 'dotkt$obj0' names no TypeDef of 'app'. […]`

**Versions:** all.

**Workaround:** a named inner class.

## 36. A `crossinline` suspend lambda inside another one, in a function with two type parameters, doesn't build

Table 65.

```kotlin
import kotlin.coroutines.*

suspend fun <T> within(block: suspend () -> T): T = block()

suspend inline fun <T> cross(crossinline f: suspend () -> T): T = within { f() }

suspend fun <A, B> second(a: List<A>, b: List<B>): String = cross { cross { "" + b[0] } }

fun main() {
    val block: suspend () -> Unit = { println(second(listOf(1), listOf("b"))) }
    block.startCoroutine(Continuation(EmptyCoroutineContext) { it.getOrThrow() })
}
```

**Expected:** `b`

**Actual:** `bir2cir: inline splice: cannot splice MainKt.cross (pc=1 ga=2): […] [reason=MSC:nested-capture-type-conflict]`

It builds when the inner lambda uses both type parameters, or when the function has only one. #2668 (open) is about a member of a generic class, builds, and throws.

**Versions:** all.

**Workaround:** a function that isn't inline for the outer lambda.

## 37. `break` in the condition of a `do … while` doesn't build

Table 38.

```kotlin
fun next(n: Int): Int? = if (n < 3) n else null

fun main() {
    var n = 0
    do { n++ } while ((next(n) ?: break) < 10)
    println(n)
}
```

**Expected:** `3`

**Actual:** `bir2cir: Sequence contains no matching element`

`continue` does the same.

**Versions:** all.

**Workaround:** `break` in the body.

## 38. `buffer[0] += 2` on a `stackBuffer` stops kotc

Table 52.

```kotlin
import kotlin.clr.stackBuffer

fun main() {
    println(stackBuffer<Int, Int>(1) { it[0] = 1; it[0] += 2; it[0] })
}
```

**Expected:** `3`

**Actual:** `kotc : error : BIR emit crashed for Main.kt: IllegalArgumentException: Instance call on Fqn(name=kotlin.clr.StackBuffer, …) has no selection`

**Versions:** all.

**Workaround:** `it[0] = it[0] + 2`.

## 39. Multiplatform: a member that only the `actual` class declares is demanded from an `expect` subclass

Table 5. The project uses `DotKt.Sdk.Mpp`, with `Base.kt` in `common/`.

```kotlin
fun main() {
    println(Leaf(7).payload)
}
// Base.clr.kt
actual sealed class Base actual constructor() {
    abstract val payload: Int
}

actual class Leaf actual constructor(private val value: Int) : Base() {
    override val payload: Int get() = value
}
// common/Base.kt
expect sealed class Base()

expect class Leaf(value: Int) : Base
```

**Expected:** `7`

**Actual:** `common/Base.kt(3,8): error ABSTRACT_CLASS_MEMBER_NOT_IMPLEMENTED: class 'Leaf' is not abstract and does not implement abstract base class member: …`

The common code is checked against the actual class. Compose's `RenderEffect` and `BlurEffect` are written this way.

**Versions:** all.

**Workaround:** make the member of the actual class `open`, with a body that throws.

## 40. `@get:JvmName` on a property of an interface stops the build

Table 81.

```kotlin
import kotlin.jvm.JvmName

interface Driver {
    @Suppress("INAPPLICABLE_JVM_NAME")
    @get:JvmName("hasPool")
    val hasPool: String
}

class Real : Driver { override val hasPool = "yes" }

fun main() {
    val driver: Driver = Real()
    println(driver.hasPool)
}
```

**Expected:** `yes`

**Actual:** `bir2cir: @ClrName on 'Driver.hasPool' cannot be applied independently because the declaration has no independent physical-name allocation (for example, an open/override family or a local implementation artifact); complete slot-wide explicit-name propagation is not supported`

The refusal is deliberate, but the annotation only matters on the JVM, and common code of libraries has it. Ignoring it there would be enough.

**Versions:** all.

**Workaround:** leave the annotation out.

## 41. A local function in a `for` loop doesn't build

Table 67.

```kotlin
fun main() {
    for (i in 0 until 3) {
        fun twice(x: Int): Int { val y = x * 2; return y }
        println(twice(i))
    }
}
```

**Expected:** `0`, `2`, `4`

**Actual:** `bir2cir: Duplicate local function identity: local0`

kotc emits the body of the loop twice. #2675 was the same for an `object` expression, and #2699, which solved that, doesn't change this. `while` and `repeat` build.

**Versions:** all.

**Workaround:** a lambda, or a function outside the loop.

# Correct result, wrong IL

## 42. A public field of a generic .NET class is read through the wrong type when the type argument is a function

Table 100. Regression: right on 0.9.37. Only a tool that checks IL notices.

```kotlin
fun main() {
    println(net.Holder<(Int) -> Int>().Name)
}
// net/Holder.cs
namespace net;

public class Holder<T> { public readonly string Name = "held"; }
```

**Expected:** `held`, and IL that ILVerify accepts

**Actual:** `held`, and ILVerify reports ``StackUnexpected: found Holder`1<Func`2<object, object>>, expected Holder`1<Func`2<int, int>>``

**Versions:** 0.9.41, 0.9.42-beta1, main.

**Workaround:** none needed.

# Not drafted

| Table | Why |
|---|---|
| 1, 2, 3, 7, 8, 10, 12, 14, 15, 16, 17 to 17f, 19, 20, 21, 22, 22b, 24, 24b, 25, 26, 27, 28, 28b, 29, 33, 33b, 35, 37, 39, 41, 42, 43, 46, 48, 49, 51, 54, 55, 55b, 55c, 58, 60, 60b, 63, 66, 92 | right on main now. 25, 51, 35 and 42 never had an issue |
| 18, 30, 45, 47, 50, 56, 59, 61, AOT | open issues: #2669, #2670, #2636, #2635, #2635, #2678, #2667, #2668, #2671 |
| 11 | `True` and `4` as text: by design |
| 34, 34b, 34c | `===` on boxed enums is `false` for the same entry, so `compareAndSet` never succeeds. Silent, but in `docs/dotkt-semantics.md` (5a-bis) and planned in #1202 |
| 53 | the enum part is right now. That a `UIntArray` is an `IntArray` is documented, #1241 |
| 62, 62b | `arrayOfNulls<Int>(n) as Array<Int>` throws, so also `combine(listOf(flows)) { … }` with a value type. Documented ("Nullable arrays"). It could be solved in DotKtX.Coroutines |
| 85 | `type.qualifiedName` is `Outer+Inner` for a nested class when `type` is a variable. Silent, but documented (5g) |
| 45b | an object that implements a function type isn't the same object when it is read from a collection: a limit of the chosen representation |
| 36 | needs code that the compiler rejects |
| 26b, 33c, 61b | can't be run on main, because no published Compose or DotKtX.Coroutines fits it. 26b had #2633, 33c and 61b are controls. 17c, 30 and 34c couldn't be run there either, but have an issue or are documented |
