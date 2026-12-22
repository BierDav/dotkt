fun interface Sink { fun emit(value: Int) }
fun produce(sink: Sink) = sink.emit(1)

fun viaLambda(handler: (Int) -> Unit) = produce { handler(it) }
fun viaValue(handler: (Int) -> Unit) = produce(handler)

fun main() {
    viaLambda { println(it) }
    viaValue { println(it) }
}
