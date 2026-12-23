// A `var` whose object was created with another type argument, as the shared empty collection does, and a local function that reads it.
interface Source<out E> { fun box(): Box<@UnsafeVariance E> }
interface Box<E> { fun put(element: E): Int }
class RealBox<E>(source: RealSource<E>) : Box<E> {
    private val items = source.items.toMutableList()
    override fun put(element: E): Int { items.add(element); return items.size }
}
class RealSource<E>(val items: List<E>) : Source<E> { override fun box(): Box<E> = RealBox(this) }
val EMPTY = RealSource<Nothing>(emptyList())
fun <E> emptySource(): Source<E> = EMPTY

fun localFunction(): Int {
    var box = emptySource<String>().box()
    fun put(): Int { return box.put("x") }
    val size = put()
    box = emptySource<String>().box()
    return size
}
fun lambda(): Int {
    var box = emptySource<String>().box()
    val put = { box.put("x") }
    val size = put()
    box = emptySource<String>().box()
    return size
}
fun notReassigned(): Int {
    val box = emptySource<String>().box()
    fun put(): Int { return box.put("x") }
    return put()
}

fun main() {
    check("var in a local function", 1) { localFunction() }
    check("control: var in a lambda", 1) { lambda() }
    check("control: val in a local function", 1) { notReassigned() }
    finish()
}
