import kotlin.coroutines.*

fun <T> runSuspend(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}

suspend fun pause() {}

suspend inline fun <T> locked(action: () -> T): T {
    pause()
    return try { action() } finally { }
}

val index = mapOf("v" to mapOf("a" to 5L))

suspend fun size(v: String, n: String): Long? = locked { index[v]?.get(n) }

fun main() {
    println(runSuspend { size("v", "a") })
    println(runSuspend { size("w", "a") })
}
