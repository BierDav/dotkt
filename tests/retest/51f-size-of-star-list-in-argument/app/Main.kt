// The size of a star-projected list that is assigned again, in the argument of a call, not inside an index: `unscoped CIR type 'System.Type'`, probably bug 25 in another place.
fun read(l: List<Int>, r: List<String>): Any? = maxOf(l[0], run { var x: List<*> = l; x = r; x.size - 1 })

fun main() {
    check("read", 1) { read(listOf(1, 2, 3), listOf("a")) }
    finish()
}
