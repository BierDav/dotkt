// The size of a star-projected collection that is assigned again, inside an index: `unscoped CIR type 'System.Type'`, probably bug 25 in another place.
fun read(l: List<Int>, r: List<String>): Any? = listOf(1)[run { var x: Collection<*> = l; x = r; x.size - 1 }]

fun main() {
    check("read", 1) { read(listOf(1, 2, 3), listOf("a")) }
    finish()
}
