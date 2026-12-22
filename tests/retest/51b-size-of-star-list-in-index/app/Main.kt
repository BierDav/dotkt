// The size of a star-projected list inside an index: `unscoped CIR type 'System.Type'`, probably bug 25 in another place.
fun read(l: List<Int>, r: List<String>): Any? = listOf(1, 2, 3)[run { val x: List<*> = l; x.size - 1 }]

fun main() {
    check("read", 3) { read(listOf(1, 2, 3), listOf("a")) }
    finish()
}
