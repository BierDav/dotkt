enum class Tone(val hue: Int) { WARM(30), COLD(210) }
enum class Plain { FIRST, SECOND }

fun nameOf(value: Enum<*>) = value.name
fun <T : Enum<T>> position(value: T) = value.ordinal
fun <T : Comparable<T>> larger(a: T, b: T) = if (a > b) a else b

// Right with the JIT. Under NativeAOT (aot.sh) an enum with constructor parameters can't find its fields.
fun main() {
    check("name", "WARM") { Tone.WARM.name }
    check("ordinal", 1) { Tone.COLD.ordinal }
    check("name of an Enum<*>", "COLD") { nameOf(Tone.COLD) }
    check("ordinal of a T", 1) { position(Tone.COLD) }
    check("text", "WARM") { "${Tone.WARM}" }
    check("compared", true) { Tone.WARM < Tone.COLD }
    check("compared as T", Tone.COLD) { larger(Tone.WARM, Tone.COLD) }
    check("sorted", listOf(Tone.WARM, Tone.COLD)) { listOf(Tone.COLD, Tone.WARM).sorted() }
    check("key of a map", 5) { mapOf(Tone.WARM to 5)[Tone.WARM] }
    check("when", "cold") { val tone = Tone.entries[1]; when (tone) { Tone.WARM -> "warm"; Tone.COLD -> "cold" } }
    check("entries", 2) { Tone.entries.size }
    check("valueOf", Tone.COLD) { Tone.valueOf("COLD") }
    check("enumValueOf", Tone.COLD) { enumValueOf<Tone>("COLD") }
    check("own property", 210) { Tone.COLD.hue }
    check("plain enum, name", "SECOND") { nameOf(Plain.SECOND) }
    check("plain enum, ordinal", 1) { position(Plain.SECOND) }
    finish()
}
