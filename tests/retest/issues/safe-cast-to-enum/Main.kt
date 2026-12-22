enum class Level { A, B }

fun level(a: Any?): Level? = a as? Level

fun main() {
    println(level(Level.B))
}
