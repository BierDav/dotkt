import kotlin.coroutines.*

// A function reference passed as a fun interface of the same program, and as a Comparator.
fun interface Sink { fun emit(value: Int): Any? }
fun produce(sink: Sink): Any? = sink.emit(1)
fun interface UnitSink { fun emit(value: Int) }
fun produceUnit(sink: UnitSink) = sink.emit(1)
fun interface SuspendSink { suspend fun emit(value: Int) }
suspend fun produceSuspend(sink: SuspendSink) = sink.emit(1)

class Meter { var sum = 0; fun update(value: Int) { sum += value } }
class Item(val number: Int)
fun next(value: Int): Int = value + 1
fun byLength(a: String, b: String): Int = a.length - b.length

fun main() {
    check("member reference", 1) { val m = Meter(); produceUnit(m::update); m.sum }
    check("top-level function", 2) { produce(::next) }
    check("constructor reference", 1) { (produce(::Item) as Item).number }
    check("suspend fun interface", 1) {
        val m = Meter(); val block: suspend () -> Unit = { produceSuspend(m::update) }
        block.startCoroutine(Continuation(EmptyCoroutineContext) { it.getOrThrow() }); m.sum
    }
    check("sortedWith(::byLength)", listOf("a", "bb", "ccc")) { listOf("ccc", "a", "bb").sortedWith(::byLength) }
    check("sortedWith(function value)", listOf("a", "bb", "ccc")) { val f: (String, String) -> Int = { a, b -> a.length - b.length }; listOf("ccc", "a", "bb").sortedWith(f) }
    check("control: sortedWith { }", listOf("a", "bb", "ccc")) { listOf("ccc", "a", "bb").sortedWith { a, b -> byLength(a, b) } }
    finish()
}
