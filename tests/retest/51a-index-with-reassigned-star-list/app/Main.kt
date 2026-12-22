// A list index in which a star-projected local is assigned under a condition: build error, `unscoped CIR type 'System.Type'`. Probably bug 25 in another place.
fun f(l: List<Int>, r: List<*>, c: Boolean): Any? = listOf(1)[run { var x: List<*> = l; if (c) x = r; x.size - 1 }]

fun main() {
    check("value", 1) { f(listOf(1, 2, 3), listOf("a"), true) }
    finish()
}
