// stackBuffer { } as a later operand of an expression: InvalidProgramException, because `localloc` needs an empty stack. Released
// 0.9.41 has it in ordinary functions and, without an early exit inside, in suspend functions. Builds 1 to 5 of the patched packages
// have it also with an early exit in a suspend function.
import kotlin.clr.stackBuffer
import kotlin.coroutines.*

class Total(var value: Int) { fun add(n: Int): Total { value = value * 100 + n; return this } }

fun ordinary(value: Int?): Int = Total(4).add(stackBuffer<Int, Int>(1) { it[0] = value ?: throw IllegalStateException("empty"); it[0] }).value
suspend fun pause() = suspendCoroutine<Unit> { it.resume(Unit) }
suspend fun early(value: Int?): Int {
    pause()
    val total = Total(4).add(stackBuffer<Int, Int>(1) { it[0] = value ?: throw IllegalStateException("empty"); it[0] }).value
    pause()
    return total
}
suspend fun notNull(value: Int?): Int { pause(); return Total(4).add(stackBuffer<Int, Int>(1) { it[0] = value!!; it[0] }).value }
suspend fun plain(value: Int): Int { pause(); return Total(4).add(stackBuffer<Int, Int>(1) { it[0] = value; it[0] }).value }

fun <T> run(block: suspend () -> T): Any? {
    var result: Any? = "not finished"
    block.startCoroutine(Continuation(EmptyCoroutineContext) { r -> result = r.getOrElse { it.message } })
    return result
}

fun main() {
    check("value", 405) { run { early(5) } }
    check("early exit", "empty") { run { early(null) } }
    check("value!!", 405) { run { notNull(5) } }
    check("suspend function, no early exit", 405) { run { plain(5) } }
    check("not a suspend function", 405) { ordinary(5) }
    check("control: first operand", 5) { stackBuffer<Int, Int>(1) { it[0] = 5; it[0] } }
    finish()
}
