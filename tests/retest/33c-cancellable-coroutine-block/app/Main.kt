// Control for 33: the block of suspendCancellableCoroutine reads its locals after another thread has resumed the continuation.
// The next iteration must not start before the block has finished.
import System.Threading.ManualResetEventSlim
import System.Threading.ThreadPool
import kotlinx.coroutines.*

class Trace { var next = ManualResetEventSlim(false); var log = ""; var last = -1 }

// Hand the continuation to another thread, wait until it has used it, and give the next iteration 200 ms to start.
fun handOver(t: Trace, c: CancellableContinuation<Unit>): Boolean {
    val used = ManualResetEventSlim(false)
    ThreadPool.QueueUserWorkItem({ _ -> c.resumeWith(Result.success(Unit)); used.Set() })
    used.Wait(5000)
    return t.next.Wait(200)
}

suspend fun plain(t: Trace) {
    for (i in 0..3) {
        val local = 10 + i
        t.next.Set()
        suspendCancellableCoroutine<Unit> { c -> t.next = ManualResetEventSlim(false); val early = handOver(t, c); t.log += "$local$early " }
        t.last = local
    }
}

fun run(dispatcher: CoroutineDispatcher, block: suspend (Trace) -> Unit): String {
    val t = Trace()
    runBlocking { withContext(dispatcher) { block(t) } }
    return t.log
}

fun main() {
    val expected = "10False 11False 12False 13False "
    for ((name, d) in listOf("Default" to Dispatchers.Default, "Unconfined" to Dispatchers.Unconfined)) {
        check("suspendCancellableCoroutine, resumed, $name", expected) { run(d) { plain(it) } }
    }
    finish()
}
