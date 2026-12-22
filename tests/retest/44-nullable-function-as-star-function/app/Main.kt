// A nullable function value passed to a parameter of type `Function<*>?`: InvalidCastException.
var on = true
val next: (Int) -> Int = { it + 1 }
fun star(f: Function<*>?): Boolean = f != null
fun plain(f: Function<*>): String = "ok"
fun any(f: Any?): Boolean = f != null

fun main() {
    val maybe: ((Int) -> Int)? = next
    check("takeIf", true) { star(next.takeIf { on }) }
    check("takeIf, null", false) { star(next.takeIf { !on }) }
    check("firstOrNull", true) { star(listOf(next).firstOrNull()) }
    check("nullable variable", true) { star(maybe) }
    check("not nullable", true) { star(next) }
    check("lambda", true) { star { x: Int -> x + 1 } }
    check("Function<*>, not nullable", "ok") { plain(next) }
    check("takeIf, through a val", true) { val f = next.takeIf { on }; star(f) }
    check("control: takeIf to Any?", true) { any(next.takeIf { on }) }
    finish()
}
