// Kotlin orders strings by their characters: "B" < "a". Everything that goes through Comparable orders them by the culture.
fun <T : Comparable<T>> less(a: T, b: T): Boolean = a < b

fun main() {
    val letters = listOf("a", "B", "c", "D")
    val ordered = listOf("B", "D", "a", "c")
    check("sorted", "B D a c") { letters.sorted().joinToString(" ") }
    check("sortedBy", "B D a c") { letters.sortedBy { it }.joinToString(" ") }
    check("sortedWith(compareBy)", "B D a c") { letters.sortedWith(compareBy { it }).joinToString(" ") }
    check("array sort", "B D a c") { letters.toTypedArray().also { it.sort() }.joinToString(" ") }
    check("maxOrNull", "c") { letters.maxOrNull() }
    check("minOf", "B") { minOf("a", "B") }
    check("in a range", true) { "B" in "A".."a" }
    check("compareValues", true) { compareValues("a", "B") > 0 }
    check("generic <", true) { less("B", "a") }
    check("binarySearch", "0 1 2 3") { ordered.map { ordered.binarySearch(it) }.joinToString(" ") }
    check("different strings are not equal", false) { compareValues("a\u200b", "a") == 0 }
    check("control: <", true) { "B" < "a" }
    check("control: compareTo", true) { "a".compareTo("B") > 0 }
    finish()
}
