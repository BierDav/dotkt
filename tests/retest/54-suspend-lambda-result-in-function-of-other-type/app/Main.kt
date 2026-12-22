import kotlin.coroutines.*

// A suspend lambda whose last expression is a generic result T?, inside a function with another return type: the result is cast to
// the return type of that function. `within` stands for withContext. The same fault as 15 and 19.
fun <T> start(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}
suspend fun <T> within(block: suspend () -> T): T = block()

class Box<T>(private val value: T?, val sure: T) { fun get(): T? = value; suspend fun load(): T? = value }

suspend fun inList(box: Box<String>): List<String?> = listOf(within { box.get() })
suspend fun suspending(box: Box<String>): List<String?> = listOf(within { box.load() })
suspend fun <T> generic(box: Box<T>): List<T?> = listOf(within { box.get() })
suspend fun length(box: Box<String>): Int = within { box.get() }!!.length
suspend fun known(map: Map<String, String>): Boolean = within { map["a"] } != null
suspend fun mapNumber(map: Map<String, Int>): String = "n " + within { map["a"] }
suspend fun firstLength(list: List<String>): Int = within { list.firstOrNull() }?.length ?: 0
suspend fun mapped(boxes: List<Box<String>>): List<String?> = boxes.map { within { it.get() } }
suspend fun branch(box: Box<String>, on: Boolean): Int = within { if (on) box.get() else null }?.length ?: 0
suspend fun labelled(box: Box<String>): Int = within { return@within box.get() }?.length ?: 0
suspend fun explicit(box: Box<String>): Int = within<String?> { box.get() }?.length ?: 0
suspend fun viaVal(box: Box<String>): Int = within { val v = box.get(); v }?.length ?: 0
suspend fun viaTypedVal(box: Box<String>): Int = within { val v: String? = box.get(); v }?.length ?: 0
suspend fun isNull(map: Map<String, String>): Boolean = within { map["none"] } == null
suspend fun unit(box: Box<String>, out: MutableList<Any?>) { out.add(within { box.get() }) }
suspend fun any(box: Box<String>): Any = within { box.get() } ?: "null"
suspend fun same(box: Box<String>): String? = within { box.get() }
suspend fun sure(box: Box<String>): Int = within { box.sure }.length
suspend fun elvis(box: Box<String>): Int = within { box.get() ?: "" }.length
suspend fun number(box: Box<Int>): String = "n " + within { box.get() }
fun ordinary(box: Box<String>): Int = run2 { box.get() }!!.length
fun <T> run2(block: () -> T): T = block()
class Holder(box: Box<String>) { val length: Int = start { box.get() }!!.length; val text: String? = start { box.get() } }
val Box<String>.size: Int get() = start { get() }!!.length

fun main() {
    val box = Box("abc", "abc"); val map = mapOf("a" to "abc")
    check("listOf(within { box.get() })", listOf("abc")) { start { suspending(box) } }
    check("the member does not suspend", listOf("abc")) { start { inList(box) } }
    check("generic function", listOf("abc")) { start { generic(box) } }
    check("Int function", 3) { start { length(box) } }
    check("Boolean function, map[key] != null", true) { start { known(map) } }
    check("String function, map of numbers", "n 1") { start { mapNumber(mapOf("a" to 1)) } }
    check("firstOrNull", 3) { start { firstLength(listOf("abc")) } }
    check("inside list.map { }", listOf("abc")) { start { mapped(listOf(box)) } }
    check("if in the lambda", 3) { start { branch(box, true) } }
    check("return@label", 3) { start { labelled(box) } }
    check("explicit type argument", 3) { start { explicit(box) } }
    check("String function, Box<Int>", "n 1") { start { number(Box(1, 1)) } }
    check("property initializer", 3) { Holder(box).length }
    check("property getter", 3) { box.size }
    check("control: through a val", 3) { start { viaVal(box) } }
    check("control: through a typed val", 3) { start { viaTypedVal(box) } }
    check("control: result is null", true) { start { isNull(map) } }
    check("control: Unit function", listOf<Any?>("abc")) { val l = mutableListOf<Any?>(); start { unit(box, l) }; l }
    check("control: Any function", "abc") { start { any(box) } }
    check("control: function of the same type", "abc") { start { same(box) } }
    check("control: T, not nullable", 3) { start { sure(box) } }
    check("control: ?: in the lambda", 3) { start { elvis(box) } }
    check("control: ordinary lambda", 3) { ordinary(box) }
    finish()
}
