import kotlin.coroutines.*
import lib.*

// 09a with the standard library only. The inline suspend function must come from another assembly (control: 09f-suspendCoroutine).
private fun <T> runSuspend(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}

private inline fun complete(slot: Slot<Unit>, crossinline condition: () -> Boolean) {
    condition()
    slot.resume(Unit)
}
private suspend inline fun waitWhile(crossinline condition: () -> Boolean) {
    while (condition()) {
        suspendSlot { slot -> complete(slot, condition) }
    }
}
private suspend fun count(): Int { var n = 0; waitWhile { n++ < 3 }; return n }

fun main() {
    check("imported suspend inline fun with a capturing lambda in an inline suspend fun", 5) { runSuspend { count() } }
    finish()
}
