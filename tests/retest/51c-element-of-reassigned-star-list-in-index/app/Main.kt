// An element of a star-projected list that is assigned again, inside an index: `unscoped CIR type 'System.Type'`, probably bug 25 in another place.
fun read(l: List<Int>, r: List<String>): Any? = listOf(1, 2)[run { var x: List<*> = r; x = l; x[0] as Int }]

fun main() {
    check("read", 2) { read(listOf(1, 2, 3), listOf("a")) }
    finish()
}
