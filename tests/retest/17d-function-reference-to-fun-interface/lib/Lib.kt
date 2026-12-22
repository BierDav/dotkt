package lib

fun interface Collector<in T> { suspend fun emit(value: T) }
interface Stream<out T> { suspend fun collect(collector: Collector<T>) }
class Two : Stream<Int> { override suspend fun collect(collector: Collector<Int>) { collector.emit(1); collector.emit(2) } }
