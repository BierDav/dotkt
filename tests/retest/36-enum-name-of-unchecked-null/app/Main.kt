// `x.name` and `x.ordinal` of a nullable enum that is null: "null" and 0 instead of an exception. The Kotlin compiler rejects
// this code; only a compiler plugin or a suppressed error produces it.
@file:Suppress("UNSAFE_CALL")

enum class Level { A, B }
enum class Weighted(val weight: Int) { A(1), B(2) }

fun outcome(f: () -> Any?): String = try { "returned " + f() } catch (e: NullPointerException) { "threw" }
fun name(x: Level?): String = x.name
fun ordinal(x: Level?): Int = x.ordinal
fun weighted(x: Weighted?): String = x.name

fun main() {
    check("name of null", "threw") { outcome { name(null) } }
    check("ordinal of null", "threw") { outcome { ordinal(null) } }
    check("control: name of B", "returned B") { outcome { name(Level.B) } }
    check("control: an enum that is a class", "threw") { outcome { weighted(null) } }
    finish()
}
