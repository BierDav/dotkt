@file:OptIn(kotlin.concurrent.atomics.ExperimentalAtomicApi::class)
import kotlin.concurrent.atomics.AtomicReference

enum class Level { LOW, HIGH }

fun nullable(a: Level?, b: Level?) = a === b
fun isHigh(a: Level?) = a === Level.HIGH
fun number(a: Int?, b: Int?) = a === b
fun <T> generic(a: T, b: T) = a === b
fun any(a: Any, b: Any) = a === b

fun main() {
    println(nullable(Level.LOW, Level.HIGH))
    println(isHigh(Level.HIGH))
    println(AtomicReference(Level.LOW).compareAndSet(Level.LOW, Level.HIGH))
    println(number(5, 6))
    println(generic(Level.HIGH, Level.HIGH))
    println(any(Level.HIGH, Level.HIGH))
}
