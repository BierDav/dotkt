import kotlin.coroutines.*

fun <T> runSuspend(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}

inline fun <T> guarded(block: () -> T): T { try { return block() } finally { } }

fun enclosing(): String {
    val r = runSuspend { guarded { 1 } }
    return "$r"
}

fun main() {
    println(enclosing())
}
