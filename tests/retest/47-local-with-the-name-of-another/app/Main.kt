// bir2cir takes a local for another one with the same generated name: build error. The first claim of BierDav/dotkt#13.
import System.Collections.Generic.List as NetList

inline fun <T> counter(items: NetList<T>, crossinline label: () -> String): () -> String = {
    val view: NetList<*> = items
    label() + view.Count
}

fun main() {
    check("Int", "count 0") { counter(NetList<Int>()) { "count " }() }
    check("String", "count 1") { val l = NetList<String>(); l.Add("a"); counter(l) { "count " }() }
    finish()
}
