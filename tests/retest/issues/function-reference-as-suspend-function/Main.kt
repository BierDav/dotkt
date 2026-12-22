import kotlin.coroutines.*

fun start(block: suspend () -> Unit) = block.startCoroutine(Continuation(EmptyCoroutineContext) { it.getOrThrow() })
suspend fun <T> each(value: T, action: suspend (T) -> Unit) = action(value)
class Meter { var sum = 0; fun update(value: Int) { sum += value } }

fun main() {
    val meter = Meter()
    start { each(1, meter::update) }
    println(meter.sum)
}
