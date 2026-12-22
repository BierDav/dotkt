// A map key with an early return: build error, `unscoped CIR type 'System.Type'`. Probably bug 25 in another place.
fun f(m: Map<String, Int>, s: String?): Int? = m[s ?: return null]

fun main() {
    check("value", 1) { f(mapOf("a" to 1), "a") }
    finish()
}
