fun interface Sink { fun emit(value: Int) }
fun produce(sink: Sink) = sink.emit(1)

class Meter { var sum = 0; fun update(value: Int) { sum += value } }

fun main() {
    val meter = Meter()
    produce(meter::update)
    println(meter.sum)
}
