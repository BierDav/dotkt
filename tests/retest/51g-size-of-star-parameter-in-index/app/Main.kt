// The size of a list that is star-projected without a local, inside an index: `unscoped CIR type 'System.Type'`, probably bug 25 in another place.
fun read(l: List<Int>, r: List<String>): Any? = listOf(1)[run { (r as List<*>).size - 1 }]

fun main() {
    check("read", 1) { read(listOf(1, 2, 3), listOf("a")) }
    finish()
}
