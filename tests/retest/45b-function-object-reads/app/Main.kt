// An object of a class that implements a function type, read back from a collection, and passed to a .NET slot of a function type.
// A known limit, as on main: a collection of functions holds delegates, and a read returns the delegate instead of the object.
import System.Collections.Generic.List as NetList
import System.Collections.Generic.Dictionary

class Length : (String) -> Any? { override fun invoke(p1: String): Any? = p1.length }
typealias F = (String) -> Any?

fun main() {
    val f = Length()
    val list: List<*> = listOf<F>(f)
    check("list[0] === object", true) { list[0] === f }
    check("contains", true) { list.contains(f) }
    check("indexOf", 0) { list.indexOf(f) }
    check("equal maps", true) { mapOf<String, F>("a" to f) == mapOf<String, Any>("a" to f) }
    check(".NET list", 3) { val l = NetList<F>(); l.Add(f); l[0]("abc") }
    check(".NET dictionary", 3) { val d = Dictionary<String, F>(); d.Add("a", f); d["a"]("abc") }
    check("control: .NET list, through a val of the function type", 3) { val g: F = f; val l = NetList<F>(); l.Add(g); l[0]("abc") }
    check("control: lambda", 3) { val l = NetList<F>(); l.Add { it.length }; l[0]("abc") }
    finish()
}
