// The awaiter lives in a field of the state machine. The next iteration, on another thread, overwrites it while OnCompleted
// still runs on it. C# calls OnCompleted on a local copy.
import Steps.Step
import System.Threading.ManualResetEventSlim
import kotlin.coroutines.*

suspend fun steps() { for (i in 0..1) Step(i).await() }

fun main() {
    check("await in Kotlin", "0 then 0") {
        val done = ManualResetEventSlim(false)
        Step.Reset()
        ::steps.startCoroutine(Continuation(EmptyCoroutineContext) { done.Set() })
        done.Wait(15000)
        Step.Seen
    }
    check("control: await in C#", "0 then 0") { Step.Reset(); Step.CSharp().Wait(); Step.Seen }
    finish()
}
