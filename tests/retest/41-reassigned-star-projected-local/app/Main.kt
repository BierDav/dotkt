// A local `List<*>` that is assigned again is read through the view of its first value: an exception, or the wrong list.
// Not in released 0.9.41: an error in builds 1 to 5 of the patched packages. The shapes are those of the tests in 57a4fadee.
import Raw.RawList

fun raw(): MutableList<*> = (RawList() as Any) as MutableList<*>

fun insideIndex(data: MutableList<*>, input: MutableList<Int>, other: MutableList<*>, change: Boolean): Any? =
    data[run {
        var items: MutableList<*> = input
        if (change) items = other
        (items[0] as Int) - 7
    }]
fun statement(input: MutableList<Int>, other: MutableList<*>, change: Boolean): Any? {
    var items: MutableList<*> = input
    if (change) items = other
    return items[0]
}
fun readOnly(input: List<Int>, other: List<*>): Any? { var items: List<*> = input; items = other; return items[0] }
fun inRun(input: List<Int>, other: List<*>, change: Boolean): Any? = run { var items: List<*> = input; if (change) items = other; items[0] }
fun inLoop(lists: List<List<*>>): String { var text = ""; var items: List<*> = listOf(0); for (next in lists) { text += items[0]; items = next }; return text + items[0] }
fun <T> removeFirst(input: MutableList<T>, removed: Any? = run { val star: MutableList<*> = input; star.removeAt(0) }): Any? = removed

fun main() {
    val data = mutableListOf("first", "second")
    check("inside an index, list without generic interface", "first") { insideIndex(data, mutableListOf(8), raw(), true) }
    check("inside an index, list of another type", "first") { insideIndex(data, mutableListOf(8), mutableListOf<Any>(7), true) }
    check("statement, list without generic interface", 7) { statement(mutableListOf(8), raw(), true) }
    check("statement, list of another type", "a") { statement(mutableListOf(8), mutableListOf("a"), true) }
    check("read-only list", "a") { readOnly(listOf(8), listOf("a")) }
    check("in run { }", "a") { inRun(listOf(8), listOf("a"), true) }
    check("in a loop", "0a1") { inLoop(listOf(listOf("a"), listOf(1))) }
    check("default argument, first call", 7) { removeFirst(mutableListOf(7)) }
    check("default argument, another type", "a") { removeFirst(mutableListOf("a")) }
    check("control: not assigned again", "second") { insideIndex(data, mutableListOf(8), raw(), false) }
    finish()
}
