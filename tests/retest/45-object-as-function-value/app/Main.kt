// An object of a class that implements a function type, in a star-projected member of a library and in generic slots.
// The claims of BierDav/dotkt#12.
import lib.*
import System.Collections.Generic.List as NetList

class Length : (String) -> Any? { override fun invoke(p1: String): Any? = p1.length }

@Suppress("UNCHECKED_CAST")
fun main() {
    val store = openStore() as Store<String>
    val f = Length()
    val list: List<*> = listOf<(String) -> Any?>(f)
    check("star-projected member of a library", 3) { store.accept("abc", f) }
    check(".NET list", 3) { val l = NetList<(String) -> Any?>(); l.Add(f); l[0]("abc") }
    check("list[0] === object", true) { list[0] === f }
    check("contains", true) { list.contains(f) }
    check("remove", true) { mutableListOf<(String) -> Any?>(f).remove(f) }
    check("control: lambda", 3) { store.accept("abc") { it.length } }
    finish()
}
