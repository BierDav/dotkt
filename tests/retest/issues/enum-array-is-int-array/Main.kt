enum class Level { A, B }

fun show(x: Any): String = when (x) {
    is IntArray -> x.contentToString()
    is Array<*> -> x.contentToString()
    else -> x.toString()
}

fun main() {
    val levels: Any = arrayOf(Level.A, Level.B)
    println(show(levels))
    println((levels as? IntArray)?.size)

    val unsigned: Any = uintArrayOf(4000000000u)
    println(unsigned is IntArray)
}
