// Function values that a suspend lambda returns as T?, in functions of other types.
import kotlin.coroutines.*

fun <T> start(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}
suspend fun <T> within(block: suspend () -> T): T = block()
class Box<T>(val item: T?) { fun get(): T? = item }

val functions: Map<String, (Int) -> Int> = mapOf("inc" to { it + 1 }, "dbl" to { it * 2 })
val texts: Map<String, (String) -> String> = mapOf("up" to { it + "!" })
val pairs: Map<String, (Int, Int) -> Int> = mapOf("sum" to { a, b -> a + b })
val suspending: Map<String, suspend (Int) -> Int> = mapOf("inc" to { it + 1 })
val names = listOf("a", "b")

fun apply1(f: ((Int) -> Int)?, x: Int): String = if (f == null) "none" else "" + f(x)
fun applyText(f: ((String) -> String)?): String = if (f == null) "none" else f("x")
class Holder(val f: ((Int) -> Int)?) { var g: ((Int) -> Int)? = null }

fun toBoolean(key: String): Boolean = start { functions[key] } != null
fun toInt(key: String): Int = start { functions[key] }!!(1)
fun toText(key: String): String = apply1(start { functions[key] }, 3)
fun toList(key: String): List<String> = listOf(apply1(start { functions[key] }, 4), applyText(start { texts["up"] }))
fun toUnit(out: StringBuilder) { out.append(apply1(start { functions["inc"] }, 5)) }
fun toFunction(): (Int) -> Int { val name = start { names.firstOrNull() }; return if (name == "a") functions["dbl"]!! else functions["inc"]!! }
fun toOtherFunction(): (String) -> String { val f = start { functions["inc"] }; return { it + f!!(1) } }
fun takeIfOutside(flag: Boolean): Int { val f: (Int) -> Int = { it + 10 }; return start { f.takeIf { flag } }?.let { it(1) } ?: -1 }
fun takeIfInside(flag: Boolean): String { val f: (Int) -> Int = { it + 10 }; return start { apply1(f.takeIf { flag }, 1) } }
fun directInside(key: String): Int = start { apply1(functions[key], 7) }.length
fun holder(key: String): String { val h = Holder(start { functions[key] }); h.g = start { functions["dbl"] }; return apply1(h.f, 1) + apply1(h.g, 5) }
fun holderInside(key: String): Boolean = start { val h = Holder(functions[key]); h.g = functions["dbl"]; apply1(h.f, 1) + apply1(h.g, 5) } == "210"
fun twoArguments(): String = start { pairs["sum"] }!!(2, 3).toString()
fun box(): Boolean { val b = Box<(Int) -> Int>({ it - 1 }); return start { b.get() }!!(1) == 0 }
fun <T> generic(value: T): List<T?> { val f = start { functions["inc"] }; return if (f!!(1) == 2) listOf(value, null) else listOf() }
fun <T> genericResult(item: T, other: Box<T>): Int { val r = start { other.get() }; return if (r == item) 1 else 0 }
fun nested(): Double = start { start { functions["dbl"] }!!(start { functions["inc"] }!!(1)) }.toDouble() + 0.5
fun ordinaryInside(): String = start { listOf("inc", "dbl").map { key -> functions[key] }.map { apply1(it, 6) } }.joinToString("/")
fun labelled(flag: Boolean): Long = start { if (flag) return@start functions["inc"]; functions["dbl"] }!!(20).toLong()
val getter: Int get() = start { functions["dbl"] }!!(8)
class Made(key: String) { val text: String = apply1(start { functions[key] }, 9); constructor(n: Int) : this(if (n > 0) "inc" else "dbl") }
suspend fun suspendBoolean(key: String): Boolean = within { functions[key] } != null
suspend fun suspendInt(key: String): Int = within { functions[key] }!!(1) + within { suspending["inc"] }!!(1)
suspend fun suspendRelay(flag: Boolean): String { val f: (Int) -> Int = { it * 7 }; return apply1(within { within { f.takeIf { flag } } }, 3) }

var number = 0
fun show(value: () -> Any?) {
    number++
    val text = try { val v = value(); if (v is Boolean) (if (v) "yes" else "no") else "" + v } catch (e: Throwable) { "THROWS " + e.message }
    println("case $number: " + text)
}

fun main() {
    show { toBoolean("inc") }; show { toBoolean("none") }; show { toInt("inc") }; show { toText("dbl") }; show { toText("none") }
    show { toList("inc") }; show { val b = StringBuilder(); toUnit(b); b.toString() }; show { toFunction()(21) }; show { toOtherFunction()("n") }
    show { takeIfOutside(true) }; show { takeIfOutside(false) }; show { takeIfInside(true) }; show { takeIfInside(false) }
    show { directInside("inc") }; show { directInside("none") }; show { holder("inc") }; show { holder("none") }; show { holderInside("inc") }
    show { twoArguments() }; show { box() }; show { generic("v") }; show { generic(3) }; show { genericResult("s", Box("s")) }; show { genericResult(4, Box(5)) }
    show { nested() }; show { ordinaryInside() }; show { labelled(true) }; show { labelled(false) }; show { getter }; show { Made("inc").text }; show { Made(0).text }
    show { start { suspendBoolean("inc") } }; show { start { suspendBoolean("none") } }; show { start { suspendInt("dbl") } }; show { start { suspendRelay(true) } }; show { start { suspendRelay(false) } }
}
