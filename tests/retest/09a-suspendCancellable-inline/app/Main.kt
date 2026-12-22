import kotlin.coroutines.*
import kotlinx.coroutines.*

// 0.9.37 bir2cir: "inline splice: ... lambda param '__inls11$block' in a non-invoke position ... MC:stray-local".
class Channel {
    var ready = false
    var resumed = 0
    private inline fun trySuspend(continuation: Continuation<Unit>, crossinline shouldSleep: () -> Boolean) {
        if (shouldSleep()) { ready = true; resumed++ }
        continuation.resume(Unit)
    }
    private suspend inline fun sleepWhile(crossinline shouldSleep: () -> Boolean) {
        while (shouldSleep()) {
            suspendCancellableCoroutine { continuation -> trySuspend(continuation, shouldSleep) }
        }
    }
    suspend fun await(): Int { sleepWhile { !ready }; return resumed }
}

fun main() {
    check("suspendCancellableCoroutine in an inline suspend fun", 1) { runBlocking { Channel().await() } }
    finish()
}
