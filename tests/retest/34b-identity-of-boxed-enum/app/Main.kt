// An enum entry is one object in Kotlin. An enum that DotKt compiles to a CLR enum gets a new box each time it becomes `Any` or a
// generic `T`, so there it is not identical to itself. AtomicReference<T> compares with `===`: compareAndSet never succeeds, and
// `update`, a loop around it, never ends (the transform stops it here after 1000 tries).
@file:OptIn(kotlin.concurrent.atomics.ExperimentalAtomicApi::class)
import kotlin.concurrent.atomics.*

enum class Level { A, B }
enum class Companion { A, B; companion object { val first = A } }
enum class Parameter(val n: Int) { A(1), B(2) }

fun anyAny(a: Any, b: Any) = a === b
fun <T> generic(a: T, b: T) = a === b
fun <T> notGeneric(a: T, b: T) = a !== b
fun levelAny(a: Level, b: Any) = a === b
fun <T> levelGeneric(a: Level, b: T) = a === b
fun itself(a: Any): Boolean { val b = a; return a === b }
fun limit(): () -> Unit { var n = 0; return { if (++n > 1000) throw IllegalStateException("no success after 1000 tries") } }

fun main() {
    check("Any === Any", true) { anyAny(Level.A, Level.A) }
    check("T === T", true) { generic(Level.A, Level.A) }
    check("T !== T", false) { notGeneric(Level.A, Level.A) }
    check("Level === Any", true) { levelAny(Level.A, Level.A) }
    check("Level === T", true) { levelGeneric(Level.A, Level.A) }
    check("map[key] === Level.A", true) { mapOf("k" to Level.A)["k"] === Level.A }
    check("enum with a companion object", true) { generic(Companion.A, Companion.A) }
    check("compareAndSet", true) { AtomicReference(Level.A).compareAndSet(Level.A, Level.B) }
    check("compareAndSet(load(), …)", true) { val r = AtomicReference(Level.A); r.compareAndSet(r.load(), Level.B) }
    check("update", "B") { val r = AtomicReference(Level.A); val l = limit(); r.update { l(); Level.B }; r.load().toString() }
    // Not promised by the language, but it is the loop's own value that comes back, so it ends on Kotlin/JVM for every number.
    check("update of a Boolean", "true") { val r = AtomicReference(false); val l = limit(); r.update { l(); !it }; r.load().toString().lowercase() }
    check("update of an Int", "1001") { val r = AtomicReference(1000); val l = limit(); r.update { l(); it + 1 }; r.load().toString() }
    check("control: different entries, Any", false) { anyAny(Level.A, Level.B) }
    check("control: different entries, T", false) { generic(Level.A, Level.B) }
    check("control: the same variable", true) { itself(Level.A) }
    check("control: enum with a constructor parameter", true) { generic(Parameter.A, Parameter.A) }
    check("control: compareAndSet, constructor parameter", true) { AtomicReference(Parameter.A).compareAndSet(Parameter.A, Parameter.B) }
    check("control: compareAndSet, wrong expected value", false) { AtomicReference(Level.A).compareAndSet(Level.B, Level.B) }
    check("control: update of a String", "ab") { val r = AtomicReference("a"); val l = limit(); r.update { l(); it + "b" }; r.load() }
    finish()
}
