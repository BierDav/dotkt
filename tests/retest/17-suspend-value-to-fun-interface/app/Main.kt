import kotlin.coroutines.*

// A suspend function VALUE converted to a Kotlin fun interface. InvalidCastException to the interface at run time.
// With the interface in another assembly it does not build (17b).
private fun <T> runSuspend(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}

fun interface Collector<in T> { suspend fun emit(value: T) }
private suspend fun produce(collector: Collector<Int>) { collector.emit(1); collector.emit(2) }

private suspend fun viaParameter(handler: suspend (Int) -> Unit) = produce(handler)
private suspend fun viaLambda(handler: suspend (Int) -> Unit) = produce { handler(it) }

fun interface Plain<in T> { fun emit(value: T) }
private fun producePlain(collector: Plain<Int>) { collector.emit(1); collector.emit(2) }
private fun plainViaParameter(handler: (Int) -> Unit) = producePlain(handler)

fun main() {
    val plain = mutableListOf<Int>()
    check("function value as a fun interface, not suspend", listOf(1, 2)) { plainViaParameter { plain.add(it) }; plain }
    val control = mutableListOf<Int>()
    check("control: through a lambda", listOf(1, 2)) { runSuspend { viaLambda { control.add(it) } }; control }
    val seen = mutableListOf<Int>()
    check("suspend function value as a fun interface", listOf(1, 2)) { runSuspend { viaParameter { seen.add(it) } }; seen }
    finish()
}
