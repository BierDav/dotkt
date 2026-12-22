// A star-projected list that is assigned under a condition in an argument: build error, `unscoped CIR type 'System.Type'`. Probably bug 25 in another place.
fun f(l: List<Int>, r: List<*>, c: Boolean): Int = maxOf(l.size - 3, run { var x: List<*> = l; if (c) x = r; x.size - 1 })

fun main() {
    check("value", 0) { f(listOf(1, 2, 3), listOf("a"), true) }
    finish()
}
