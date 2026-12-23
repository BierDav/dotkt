// `x in 1..9` with an x that is null must be false.
fun int(x: Int?): Boolean = x in 1..9
fun long(x: Long?): Boolean = x in 1L..9L
fun char(x: Char?): Boolean = x in 'a'..'z'
fun not(x: Int?): Boolean = x !in 1..9
fun until(x: Int?): Boolean = x in 0 until 9
fun variable(x: Int?): Boolean { val range = 1..9; return x in range }
fun next(text: String, i: Int): Boolean = text.getOrNull(i) in 'a'..'z'

fun main() {
    check("Int?", false) { int(null) }
    check("Long?", false) { long(null) }
    check("Char?", false) { char(null) }
    check("!in", true) { not(null) }
    check("until", false) { until(null) }
    check("range in a variable", false) { variable(null) }
    check("getOrNull past the end", false) { next("ab", 2) }
    check("control: not null", true) { int(3) && next("ab", 1) && !int(10) }
    check("control: list", false) { val x: Int? = null; x in listOf(1, 2) }
    finish()
}
