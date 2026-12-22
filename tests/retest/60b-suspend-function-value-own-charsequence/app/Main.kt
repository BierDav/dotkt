import kotlin.coroutines.*

// A suspend function value with a CharSequence parameter: the argument is not converted. With a StringBuilder it fails in every project,
// with a String only when a class of the project implements CharSequence, as here.
fun <T> start(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}
suspend fun lengthOf(s: CharSequence) = s.length
class Reader(val read: suspend (CharSequence) -> Int)

class Own(private val s: String) : CharSequence {
    override val length get() = s.length
    override fun get(index: Int) = s[index]
    override fun subSequence(startIndex: Int, endIndex: Int): CharSequence = Own(s.substring(startIndex, endIndex))
}

fun main() {
    val builder = StringBuilder("abc"); val h: suspend (CharSequence) -> Int = { it.length }; val plain: (CharSequence) -> Int = { it.length }
    check("h(builder)", 3) { start { h(builder) } }
    check("h(\"abc\")", 3) { start { h("abc") } }
    check("CharSequence?", 3) { val f: suspend (CharSequence?) -> Int = { it?.length ?: 0 }; start { f(builder) } }
    check("two parameters", 4) { val f: suspend (Int, CharSequence) -> Int = { n, s -> n + s.length }; start { f(1, builder) } }
    check("receiver", 3) { val f: suspend CharSequence.() -> Int = { length }; start { builder.f() } }
    check("function reference", 3) { val f: suspend (CharSequence) -> Int = ::lengthOf; start { f(builder) } }
    check("function reference, String", 3) { val f: suspend (CharSequence) -> Int = ::lengthOf; start { f("abc") } }
    check("property of a class", 3) { start { Reader { it.length }.read(builder) } }
    check("val c: CharSequence = builder; h(c)", 3) { val c: CharSequence = builder; start { h(c) } }
    check("val c: CharSequence = \"abc\"; h(c)", 3) { val c: CharSequence = "abc"; start { h(c) } }
    check("control: ordinary function value", 3) { plain(builder) }
    check("control: suspend function", 3) { start { lengthOf(builder) } }
    finish()
}
