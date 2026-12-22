// An object of a class that implements a function type, where it is passed on, stored or copied. 45b has the reads.
// The claims of BierDav/dotkt#12.
import lib.*
import System.Collections.Generic.Queue
import System.Runtime.CompilerServices.StrongBox

class Length : (String) -> Any? { override fun invoke(p1: String): Any? = p1.length }
typealias F = (String) -> Any?

@Suppress("UNCHECKED_CAST")
fun main() {
    val store = openStore() as Store<String>
    val f = Length()
    check("star-projected member of a library", 3) { store.accept("abc", f) }
    check("generic function of a library", 3) { pass<F>(f)("abc") }
    check("constructor and property of a library", 3) { val c = Cell<F>(f); c.value = f; c.value("abc") }
    check("constructor and field of a .NET class", 3) { val b = StrongBox<F>(f); b.Value = f; b.Value!!("abc") }
    check("write through an erased list", 3) { val l = mutableListOf<F>({ 0 }); (l as MutableList<Any?>)[0] = f; l[0]("abc") }
    check("write through an erased map", 3) { val m = mutableMapOf<String, F>(); (m as MutableMap<String, Any?>)["a"] = f; m["a"]!!("abc") }
    check("copy of a list", 3) { listOf<F>(f).toMutableList()[0]("abc") }
    check("copy of a queue", 3) { val q = Queue<F>(); q.Enqueue(f as F); ArrayList<F>(q as Collection<F>)[0]("abc") }
    check("copy of a queue of the class", 3) { val q = Queue<Length>(); q.Enqueue(f); ArrayList<F>(q as Collection<F>)[0]("abc") }
    check("toTypedArray", 3) { listOf<F>(f).toTypedArray()[0]("abc") }
    check("addAll(index, …)", 3) { val l = mutableListOf<F>({ 0 }); l.addAll(0, listOf(f)); l[0]("abc") }
    check("MutableList.remove", true) { mutableListOf<F>(f).remove(f) }
    check("MutableSet.remove", true) { mutableSetOf<F>(f).remove(f) }
    check("MutableCollection.remove", true) { val c: MutableCollection<F> = mutableListOf<F>(f); c.remove(f) }
    check("control: lambda", 3) { store.accept("abc") { it.length } }
    finish()
}
