fun main() {
    val a = listOf(1, 2)
    val b = listOf(1)
    println(a.map { it + 1 }.containsAll(b.map { it + 1 }))
}
