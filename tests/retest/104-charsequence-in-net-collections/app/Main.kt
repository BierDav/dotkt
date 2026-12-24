// A CharSequence that is in an ArrayList or a set isn't found there. Left over from tmyt/dotkt#2707. With a CharSequence class of its own in the project, the same object is found, but not an equal one.
fun main() {
    val text: CharSequence = "abc"
    check("ArrayList.contains", true) { arrayListOf(text).contains(text) }
    check("List of two, contains", true) { listOf(text, "x").contains(text) }
    check("Set.contains", true) { setOf(text).contains(text) }
    check("HashSet.contains", true) { hashSetOf(text).contains(text) }
    check("remove", true) { mutableListOf(text).remove(text) }
    check("lastIndexOf", 0) { arrayListOf(text).lastIndexOf(text) }
    check("a set keeps it once", 1) { setOf(text, text).size }
    check("distinct", 1) { listOf(text, text).distinct().size }
    check("equal lists", true) { arrayListOf(text) == arrayListOf(text) }
    check("Array.contains", true) { arrayOf(text).contains(text) }
    check("an equal string", true) { arrayListOf(text).contains("abc") }
    check("control: listOf(one).contains", true) { listOf(text).contains(text) }
    check("control: array in a variable", true) { val array = arrayOf(text); array.contains(text) }
    check("control: key of a map", 1) { mapOf(text to 1)[text] }
    check("control: List<String>", true) { arrayListOf(text.toString()).contains(text.toString()) }
    finish()
}
