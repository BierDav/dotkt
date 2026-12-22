import kotlin.coroutines.*
import lib.*

// An inline suspend function whose lambda reads a property of a generic class from ANOTHER assembly. ilemit: "unresolved CIR
// type generic parameter at index 1" (ktor ByteChannel.sleepWhile over AtomicFU's AtomicRef). It builds when Box is local.

private fun <T> runSuspend(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}

class Waiter {
    private val token = Box<String?>(null)
    private var n = 0

    suspend fun await(): Int { waitWhile { n++ < 3 && token.value == null }; return n }

    private suspend inline fun waitWhile(crossinline condition: () -> Boolean) {
        while (condition()) {
            suspendVia { continuation -> start(continuation, condition) }
        }
    }
    private inline fun start(continuation: Continuation<Unit>, crossinline condition: () -> Boolean) {
        condition()
        continuation.resume(Unit)
    }
    private suspend fun suspendVia(block: (Continuation<Unit>) -> Unit) { suspendCoroutine(block) }
}

fun main() {
    check("inline suspend fun", 5) { runSuspend { Waiter().await() } }
    finish()
}
