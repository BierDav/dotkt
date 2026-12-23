import lib.*

fun <T> own(vararg keys: String, value: T): T = value
fun <T> own(vararg keys: Int, value: T): T = value

// What builds in place of 91.
fun main() {
    check("no overload", "made") { alone("a", value = "made") }
    check("an array in place of the vararg", "made") { array(arrayOf("a"), value = "made") }
    check("no vararg", "made") { plain("a", value = "made") }
    check("not generic", "made") { text("a", value = "made") }
    check("the overloads in the same assembly", "made") { own("a", value = "made") }
    check("the overload with Int keys", "made") { keep(1, value = "made") }
    finish()
}
