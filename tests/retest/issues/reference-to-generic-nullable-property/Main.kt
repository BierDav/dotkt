class Box<T>(val value: T?)

fun main() {
    println(listOf(Box(3)).map(Box<Int>::value))
}
