enum class Level { LOW, HIGH }

fun same(a: Level?, b: Level?) = a === b
fun isHigh(a: Level?) = a === Level.HIGH
fun sameNumber(a: Int?, b: Int?) = a === b

fun main() {
    println(same(Level.LOW, Level.HIGH))
    println(isHigh(Level.HIGH))
    println(sameNumber(5, 6))
}
