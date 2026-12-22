// A nullable number from `map[k]?.get(n)`, returned through a suspend inline function with try/finally, like
// kotlinx.coroutines' Mutex.withLock. InvalidProgramException on x64, silently 0 on arm64.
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

suspend fun viaVal(v: String, n: String): Long? = locked { val r: Long? = index[v]?.get(n); r }

fun main() {
    check("value", 5L) { runSuspend { size("v", "a") } }
    check("null", null) { runSuspend { size("w", "a") } }
    check("control: through a val", 5L) { runSuspend { viaVal("v", "a") } }
    finish()
}
