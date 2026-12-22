enum class Level { DEBUG, INFO, WARN }

fun ordinalOf(level: Level?): Int = level!!.ordinal

fun main() {
    println(ordinalOf(Level.WARN))
}
