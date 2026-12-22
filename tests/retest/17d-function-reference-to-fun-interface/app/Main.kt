import kotlin.coroutines.*
import lib.*

// A function reference passed as a fun interface of another assembly. 17b has the same with a function value.
class Meter { var sum = 0; fun update(value: Int) { sum += value } }

fun main() {
    val meter = Meter()
    val block: suspend () -> Unit = { Two().collect(meter::update) }
    check("member reference as an imported fun interface", 3) {
        block.startCoroutine(Continuation(EmptyCoroutineContext) { it.getOrThrow() }); meter.sum
    }
    finish()
}
