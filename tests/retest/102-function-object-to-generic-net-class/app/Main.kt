// An object of a class that implements a function type, passed where a generic .NET class declares a parameter of type T.
import Probe.Box
import Probe.Kind
import Probe.Plain

class Successor : (Int) -> Int { override fun invoke(p1: Int): Int = p1 + 1 }
typealias F = (Int) -> Int

fun main() {
    val key = Successor()
    check("method", "T") { Box<F>().Method(key) }
    check("constructor", "T") { Box<F>(key).Constructed() }
    check("property", "T") { val box = Box<F>(); box.Property = key; box.Set }
    check("generic method", "T") { Kind.Of<F>(key) }
    check("copied by .NET", 1) { Box<F>().Copied(key) }
    val function: F = key
    check("control: through a val of the function type", "T") { Box<F>().Method(function) }
    check("control: copied through a val", 1) { Box<F>().Copied(function) }
    check("control: lambda", "T") { Box<F>().Method { it + 1 } }
    check("control: parameter of a delegate type", 5) { Plain.Call(key) }
    finish()
}
