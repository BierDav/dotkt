import System.Threading.ManualResetEventSlim
import System.Threading.ThreadPool
import kotlin.coroutines.*
import kotlin.coroutines.intrinsics.*

val resumed = ManualResetEventSlim(false)
val suspended = ManualResetEventSlim(false)
val done = ManualResetEventSlim(false)

suspend fun work() {
    try {
        suspendCoroutineUninterceptedOrReturn<Unit> { c ->
            ThreadPool.QueueUserWorkItem({ _ -> c.resume(Unit) })
            resumed.Wait()     // the other thread is already past this suspension point
            COROUTINE_SUSPENDED
        }
        resumed.Set()
        suspended.Wait()       // startCoroutine has returned on the first thread
    } finally {
        println("finally")
    }
}

fun main() {
    ::work.startCoroutine(Continuation(EmptyCoroutineContext) { done.Set() })
    suspended.Set()
    done.Wait()
    println("done")
}
