enum class Level { A, B }

fun show(x: Any): String = when (x) {
    is IntArray -> x.contentToString()
    is Array<*> -> x.contentToString()
    else -> x.toString()
}

fun main() {
    println(show(arrayOf(Level.A, Level.B)))
}
