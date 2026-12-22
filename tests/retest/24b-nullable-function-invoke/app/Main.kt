// Bug 24 with a nullable function value: `f?.invoke(3)` whose result is a nullable number gives a random number or null.
fun accept(f: ((Int) -> Int?)?): Int? = f?.invoke(3)
fun acceptLong(f: ((Int) -> Long?)?): Long? = f?.invoke(3)
fun acceptInt(f: ((Int) -> Int)?): Int? = f?.invoke(3)
fun acceptString(f: ((Int) -> String?)?): String? = f?.invoke(3)
fun acceptIf(f: ((Int) -> Int?)?): Int? = if (f == null) null else f(3)

fun main() {
    check("result Int?", 10) { accept { it + 7 } }
    check("result Long?", 10L) { acceptLong { it + 7L } }
    check("control: function returns null", null) { accept { null } }
    check("control: no function", null) { accept(null) }
    check("control: result Int", 10) { acceptInt { it + 7 } }
    check("control: result String?", "10") { acceptString { "" + (it + 7) } }
    check("control: if instead of ?.", 10) { acceptIf { it + 7 } }
    finish()
}
