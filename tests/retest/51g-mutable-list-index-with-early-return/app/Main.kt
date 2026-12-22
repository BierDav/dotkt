// The index of a mutable list with an early return: build error, `unscoped CIR type 'System.Type'`. Probably bug 25 in another place.
fun f(l: MutableList<String>, s: String): String? = l[s.toIntOrNull() ?: return null]

fun main() {
    check("value", "b") { f(mutableListOf("a", "b"), "1") }
    finish()
}
