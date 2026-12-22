import System.Threading.ManualResetEventSlim
import System.Threading.ThreadPool
import kotlin.coroutines.*
import kotlin.coroutines.intrinsics.*

val nextIteration = ManualResetEventSlim(false)
val suspended = ManualResetEventSlim(false)
val done = ManualResetEventSlim(false)

suspend fun work() {
    for (i in 0..1) {
        if (i == 1) {
            nextIteration.Set()
            suspended.Wait()
            break
        }
        suspendCoroutineUninterceptedOrReturn<Unit> { c ->
            ThreadPool.QueueUserWorkItem({ _ -> c.resume(Unit) })
            nextIteration.Wait()   // the other thread is already in the next iteration
            println(i)
            COROUTINE_SUSPENDED
        }
    }
}

fun main() {
    ::work.startCoroutine(Continuation(EmptyCoroutineContext) { done.Set() })
    suspended.Set()
    done.Wait()
}
