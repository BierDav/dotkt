// A block of suspendCoroutineUninterceptedOrReturn reads a local after another thread has resumed the coroutine and gone on
// to the next iteration. It gets the next iteration's value: the local lives in a field that both threads share.
import System.Threading.ManualResetEventSlim
import System.Threading.ThreadPool
import kotlin.coroutines.*
import kotlin.coroutines.intrinsics.*

class Order {
    val next = ManualResetEventSlim(false)
    val left = ManualResetEventSlim(false)
    val done = ManualResetEventSlim(false)
    var seen = ""
    var after = ""
}

// Resume on another thread and wait until that thread is in the next iteration; the block then reads its local.
fun overlap(o: Order, c: Continuation<Unit>) {
    ThreadPool.QueueUserWorkItem({ _ -> c.resume(Unit) })
    o.next.Wait(5000)
}

fun leave(o: Order) { o.next.Set(); o.left.Wait(5000) }

suspend fun range(o: Order) {
    for (i in 0..1) {
        if (i == 1) { leave(o); break }
        suspendCoroutineUninterceptedOrReturn<Unit> { c -> overlap(o, c); o.seen = "$i"; COROUTINE_SUSPENDED }
    }
}

suspend fun usedLater(o: Order) {
    for (name in listOf("0", "1")) {
        if (name == "1") { leave(o); break }
        suspendCoroutineUninterceptedOrReturn<Unit> { c -> overlap(o, c); o.seen = name; COROUTINE_SUSPENDED }
        o.after = name
    }
}

suspend fun notUsedLater(o: Order) {
    for (name in listOf("0", "1")) {
        if (name == "1") { leave(o); break }
        suspendCoroutineUninterceptedOrReturn<Unit> { c -> overlap(o, c); o.seen = name; COROUTINE_SUSPENDED }
    }
}

// suspendCoroutine holds an early resume back until the block has finished, so the next iteration cannot run meanwhile
suspend fun safe(o: Order) {
    for (i in 0..1) {
        if (i == 1) { leave(o); break }
        suspendCoroutine<Unit> { c ->
            ThreadPool.QueueUserWorkItem({ _ -> c.resume(Unit) })
            o.seen = if (o.next.Wait(500)) "next iteration ran" else "$i"
        }
    }
}

fun run(block: suspend (Order) -> Unit): String {
    val o = Order()
    val start: suspend () -> Unit = { block(o) }
    start.startCoroutine(Continuation(EmptyCoroutineContext) { o.done.Set() })
    o.left.Set()
    o.done.Wait(10000)
    return o.seen
}

fun main() {
    check("counter of a range loop", "0") { run { range(it) } }
    check("list element, also used after the suspension", "0") { run { usedLater(it) } }
    check("control: list element, not used after it", "0") { run { notUsedLater(it) } }
    check("control: suspendCoroutine", "0") { run { safe(it) } }
    finish()
}
