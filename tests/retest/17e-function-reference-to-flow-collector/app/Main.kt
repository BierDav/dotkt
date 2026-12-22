import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking

// The common case of 17d: flow.collect(meter::update).
class Meter { var sum = 0; fun update(value: Int) { sum += value } }

fun main() {
    val meter = Meter()
    check("flow.collect(meter::update)", 6) { runBlocking { flowOf(1, 2, 3).collect(meter::update) }; meter.sum }
    check("control: through a lambda", 12) { runBlocking { flowOf(1, 2, 3).collect { meter.update(it) } }; meter.sum }
    finish()
}
