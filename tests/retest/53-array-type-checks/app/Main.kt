// An array of enums counts as an IntArray, and an array of unsigned numbers as the signed one, because .NET allows these casts.
// Not checked, because docs/dotkt-semantics.md describes it: `IntArray is Array<*>` is true and Array<Int> has the storage of IntArray.
enum class Level { A, B }

fun show(x: Any?): String = when (x) {
    is IntArray -> x.contentToString()
    is Array<*> -> x.contentToString()
    else -> "other"
}
fun arrayFirst(x: Any?): String = when (x) {
    is Array<*> -> x.contentToString()
    is IntArray -> x.contentToString()
    else -> "other"
}

@OptIn(ExperimentalUnsignedTypes::class)
fun main() {
    val levels: Any = arrayOf(Level.A, Level.B)
    check("when with IntArray first", "[A, B]") { show(levels) }
    check("Level.entries.toTypedArray()", "[A, B]") { show(Level.entries.toTypedArray()) }
    check("as? IntArray", true) { (levels as? IntArray) == null }
    check("UIntArray is IntArray", false) { val x: Any = uintArrayOf(4000000000u); x is IntArray }
    check("control: when with Array<*> first", "[A, B]") { arrayFirst(levels) }
    check("control: IntArray", "[7]") { show(intArrayOf(7)) }
    finish()
}
