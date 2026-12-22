import kotlin.coroutines.*
import lib.*

// 17 with the fun interface in another assembly, as in kotlinx.coroutines' flow.collect(handler).
private fun <T> runSuspend(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}

private suspend fun <T> forward(stream: Stream<T>, handler: suspend (T) -> Unit) = stream.collect(handler)

fun main() {
    val seen = mutableListOf<Int>()
    check("suspend function value as an imported fun interface", listOf(1, 2)) { runSuspend { forward(Two()) { seen.add(it) } }; seen }
    finish()
}
