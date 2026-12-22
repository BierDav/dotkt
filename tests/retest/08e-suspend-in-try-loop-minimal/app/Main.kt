import kotlin.coroutines.*

// 08d with the standard library only. Expected: three calls. Actual: one call, and its result three times.
private fun <T> runSuspend(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}

private var calls = 0
private suspend fun next(): Int = calls++
private suspend fun loop(): List<Int> {
    val out = mutableListOf<Int>()
    for (i in 0 until 3) {
        try { out.add(next()) } catch (e: Exception) { }
    }
    return out
}

fun main() {
    check("suspend call in try in a loop", listOf(0, 1, 2)) { runSuspend { loop() } }
    check("number of calls", 3) { calls }
    finish()
}
