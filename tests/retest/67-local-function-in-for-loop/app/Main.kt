// A local function in a `for` loop over a range: the build stops. `while` and `repeat` are right.
fun sum(): Int {
    var sum = 0
    for (i in 0 until 3) {
        fun twice(x: Int): Int { val y = x * 2; return y }
        sum += twice(i)
    }
    return sum
}

fun main() {
    check("local function in a for loop", 6) { sum() }
    finish()
}
