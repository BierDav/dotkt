// `level!!.ordinal` and comparisons with `level!!` read Nullable<Level>.hasValue instead of the ordinal: always 1.
enum class Level { DEBUG, INFO, WARN, ERROR }
class Box(val level: Level?)

fun direct(l: Level?): Int = l!!.ordinal
fun property(b: Box): Int = b.level!!.ordinal
fun fromMap(m: Map<String, Level>): Int = m["a"]!!.ordinal
fun greater(l: Level?): Boolean = l!! > Level.INFO
fun compared(l: Level?): Int = Level.ERROR.compareTo(l!!)
fun imported(m: LazyThreadSafetyMode?): Int = m!!.ordinal
fun viaVal(l: Level?): Int { val n = l!!; return n.ordinal }
fun smartCast(l: Level?): Int = if (l == null) -1 else l.ordinal

fun main() {
    check("!!.ordinal", 2) { direct(Level.WARN) }
    check("property!!.ordinal", 2) { property(Box(Level.WARN)) }
    check("map[k]!!.ordinal", 2) { fromMap(mapOf("a" to Level.WARN)) }
    check("!! > INFO", true) { greater(Level.WARN) }
    check("compareTo(x!!)", 1) { compared(Level.WARN) }
    check("enum from another assembly", LazyThreadSafetyMode.NONE.ordinal) { imported(LazyThreadSafetyMode.NONE) }
    check("control: through a val", 2) { viaVal(Level.WARN) }
    check("control: smart cast", 2) { smartCast(Level.WARN) }
    finish()
}
