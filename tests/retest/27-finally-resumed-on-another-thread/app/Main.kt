// `finally` is skipped when another thread resumes the coroutine before the suspending thread has left invokeSuspend:
// both use the state machine's `$suspending` field. The events force the order that is rare otherwise.
import System.Threading.ManualResetEventSlim
import System.Threading.ThreadPool
import kotlin.coroutines.*
import kotlin.coroutines.intrinsics.*

class Order {
    val resumed = ManualResetEventSlim(false)
    val suspended = ManualResetEventSlim(false)
    val done = ManualResetEventSlim(false)
    var finallyRuns = 0
    var held = false
}

suspend fun once(o: Order) {
    try {
        suspendCoroutineUninterceptedOrReturn<Unit> { c ->
            ThreadPool.QueueUserWorkItem({ _ -> c.resume(Unit) })
            o.resumed.Wait(5000)
            COROUTINE_SUSPENDED
        }
        o.resumed.Set()
        o.suspended.Wait(5000)
    } finally { o.finallyRuns++ }
}

suspend fun lock(o: Order) {
    o.held = true
    try {
        suspendCoroutineUninterceptedOrReturn<Unit> { c ->
            ThreadPool.QueueUserWorkItem({ _ -> c.resume(Unit) })
            o.resumed.Wait(5000)
            COROUTINE_SUSPENDED
        }
        o.resumed.Set()
        o.suspended.Wait(5000)
    } finally { o.held = false }
}

fun run(block: suspend (Order) -> Unit): Order {
    val o = Order()
    val start: suspend () -> Unit = { block(o) }
    start.startCoroutine(Continuation(EmptyCoroutineContext) { o.done.Set() })
    o.suspended.Set()
    o.done.Wait(10000)
    return o
}

fun main() {
    check("finally runs once", 1) { run { once(it) }.finallyRuns }
    check("lock released", false) { run { lock(it) }.held }
    finish()
}
