// The index is computed by an inline function with a lambda. Same error as 51c.
fun f(own: List<Int>): Int = own[own.count { it == 1 }]

fun main() {
    check("value", 2) { f(listOf(1, 2)) }
    finish()
}
