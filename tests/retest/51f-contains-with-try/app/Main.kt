// The argument of contains with a try: build error, `unscoped CIR type 'System.Type'`. Probably bug 25 in another place.
fun f(l: List<Int>, s: String): Boolean = l.contains(try { s.toInt() } catch (e: Exception) { 0 })

fun main() {
    check("value", true) { f(listOf(1, 2), "1") }
    finish()
}
