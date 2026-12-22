// A list index with a try: build error, `unscoped CIR type 'System.Type'`. Probably bug 25 in another place.
fun f(l: List<String>, s: String): String = l[try { s.toInt() } catch (e: Exception) { 0 }]

fun main() {
    check("value", "b") { f(listOf("a", "b"), "1") }
    finish()
}
