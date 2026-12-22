// A list index with a condition that is a statement: build error, `unscoped CIR type 'System.Type'`. Probably bug 25 in another place.
fun f(l: List<Int>, c: Boolean): Int = l[run { var n = 0; if (c) n = 1; n }]

fun main() {
    check("value", 2) { f(listOf(1, 2), true) }
    finish()
}
