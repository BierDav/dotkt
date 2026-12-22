// A spread argument with a suspend call behind it: build error, `unscoped CIR type 'System.Collections.Generic.IEnumerable'`1`.
import kotlin.coroutines.*

suspend fun later(x: String): String = x
fun join(vararg x: String): String = x.joinToString("")
suspend fun spreadFirst(): String = join("a", *arrayOf("b"), later("c"))
suspend fun number(x: Int): Int = x
fun sum(vararg x: Int): Int = x.sum()
suspend fun numbers(): Int = sum(1, *intArrayOf(2), number(3))
suspend fun list(): String = listOf("a", *arrayOf("b"), later("c")).joinToString("")
suspend fun spreadLast(): String = join(later("a"), *arrayOf("b"))
suspend fun inVal(): String { val c = later("c"); return join("a", *arrayOf("b"), c) }

fun <T> run(block: suspend () -> T): Any? {
    var result: Any? = "not finished"
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it.getOrThrow() })
    return result
}

fun main() {
    check("spread before a suspend call", "abc") { run { spreadFirst() } }
    check("IntArray", 6) { run { numbers() } }
    check("listOf", "abc") { run { list() } }
    check("control: spread after it", "ab") { run { spreadLast() } }
    check("control: value in a val", "abc") { run { inVal() } }
    finish()
}
