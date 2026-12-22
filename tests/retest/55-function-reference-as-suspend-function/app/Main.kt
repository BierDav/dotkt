import kotlin.coroutines.*

// A function reference, or a function value that does not suspend, where a suspend function is expected: `flow.onEach(meter::update)`.
// Kotlin converts it; here the call throws `NotImplementedError: … the suspend function value is not a coroutine state machine`.
fun start(block: suspend () -> Unit) = block.startCoroutine(Continuation(EmptyCoroutineContext) { it.getOrThrow() })
suspend fun <T> each(value: T, action: suspend (T) -> Unit) = action(value)
suspend fun <T, R> convert(value: T, action: suspend (T) -> R): R = action(value)

class Meter { var sum = 0; fun update(value: Int) { sum += value }; suspend fun load(value: Int) { sum += value } }
class Item(val number: Int)
fun next(value: Int): Int = value + 1
suspend fun nextLater(value: Int): Int = value + 1
fun <T> result(block: suspend () -> T): T { var r: T? = null; start { r = block() }; return r!! }

fun main() {
    check("member reference", 1) { val m = Meter(); start { each(1, m::update) }; m.sum }
    check("top-level function", 2) { result { convert(1, ::next) } }
    check("constructor reference", 1) { result { convert(1, ::Item) }.number }
    check("variable of the suspend type", 1) { val m = Meter(); val f: suspend (Int) -> Unit = m::update; start { f(1) }; m.sum }
    check("function value", 1) { val m = Meter(); val f: (Int) -> Unit = { m.update(it) }; start { each(1, f) }; m.sum }
    check("started directly", 1) { val m = Meter(); fun once() { m.update(1) }; start(::once); m.sum }
    check("control: reference to a suspend function", 1) { val m = Meter(); start { each(1, m::load) }; m.sum }
    check("control: top-level suspend function", 2) { result { convert(1, ::nextLater) } }
    check("control: lambda", 1) { val m = Meter(); start { each(1) { m.update(it) } }; m.sum }
    finish()
}
