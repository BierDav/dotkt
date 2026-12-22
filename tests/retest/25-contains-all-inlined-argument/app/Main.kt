// containsAll with an argument that an inline function computes: ilemit "unscoped CIR type 'System.Type'".
fun main() {
    val a = listOf(1, 2)
    val b = listOf(1)
    check("containsAll(map { })", true) { a.map { it + 1 }.containsAll(b.map { it + 1 }) }
    finish()
}
