import kotlin.coroutines.*

fun <T> runSuspend(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}

suspend fun <T> orNull(block: suspend () -> T): T? = block()

fun enclosing(): String {
    runSuspend { orNull { 1 } }
    return "x"
}

fun main() {
    println(enclosing())
}
