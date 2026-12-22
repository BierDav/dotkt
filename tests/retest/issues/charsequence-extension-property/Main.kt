val CharSequence.size: Int get() = length
fun CharSequence.sizeFun(): Int = length

fun main() {
    println("abc".sizeFun())
    println("abc".size)
}
