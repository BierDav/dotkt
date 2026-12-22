import kotlin.coroutines.*

// 15 with the standard library only.
private fun <T> runSuspend(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}

private suspend fun <T> orNull(block: suspend () -> T): T? = block()
private fun enclosing(): String { runSuspend { orNull { 1 } }; return "x" }
private fun viaVal(): String { runSuspend { val r = orNull { 1 }; r }; return "x" }

fun main() {
    check("discarded T? result", "x") { enclosing() }
    check("control: through a val", "x") { viaVal() }
    finish()
}
