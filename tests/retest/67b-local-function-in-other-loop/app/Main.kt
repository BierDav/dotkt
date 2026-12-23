// Controls for 67.
fun whileLoop(): Int {
    var sum = 0; var i = 0
    while (i < 3) {
        fun twice(x: Int): Int { val y = x * 2; return y }
        sum += twice(i++)
    }
    return sum
}

fun array(): Int {
    var sum = 0
    for (i in intArrayOf(0, 1, 2)) {
        fun twice(x: Int): Int { val y = x * 2; return y }
        sum += twice(i)
    }
    return sum
}

fun lambda(): Int {
    var sum = 0
    for (i in 0 until 3) {
        val twice = { x: Int -> val y = x * 2; y }
        sum += twice(i)
    }
    return sum
}

fun main() {
    check("while", 6) { whileLoop() }
    check("for over an array", 6) { array() }
    check("lambda in a for loop", 6) { lambda() }
    finish()
}
