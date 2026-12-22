// A function value that a generic call returns as `T?`, passed on directly: InvalidCastException. The claims of BierDav/dotkt#14.
fun call(f: ((Int) -> Int)?): Int? = f?.invoke(1)
fun text(f: ((String) -> String?)?): String? = f?.invoke("a")
class Holder(var f: ((Int) -> Int)?)

fun main() {
    val next: (Int) -> Int = { it + 1 }
    val add: (String) -> String? = { it + "b" }
    val on = true
    check("takeIf", 2) { call(next.takeIf { on }) }
    check("firstOrNull", 2) { call(listOf(next).firstOrNull()) }
    check("map[key]", 2) { call(mapOf("a" to next)["a"]) }
    check("String", "ab") { text(add.takeIf { on }) }
    check("constructor", 2) { call(Holder(next.takeIf { on }).f) }
    check("setter", 2) { val h = Holder(null); h.f = next.takeIf { on }; call(h.f) }
    check("null", null) { call(next.takeIf { !on }) }
    check("control: through a val", 2) { val kept = next.takeIf { on }; call(kept) }
    finish()
}
