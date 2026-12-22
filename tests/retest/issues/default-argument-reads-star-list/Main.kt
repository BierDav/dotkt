fun <T> describe(name: T, items: MutableList<*>, size: Int = items.size): String = "$name: $size"

fun main() {
    println(describe("a", mutableListOf(8)))
}
