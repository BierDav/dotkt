fun eq(a: Any?, b: Any?) = a == b
class Own(private val content: Map<String, Int>) : Map<String, Int> by content
class OwnAbstract(private val content: Map<String, Int>) : AbstractMap<String, Int>() { override val entries: Set<Map.Entry<String, Int>> get() = content.entries }
fun run(case: String): Any? = when (case) {
    "map-string-int" -> eq(mapOf("a" to 1, "b" to 2), mapOf("a" to 1, "b" to 2))
    "map-string-string" -> eq(mapOf("a" to "x"), mapOf("a" to "x"))
    "map-int-int" -> eq(mapOf(1 to 1), mapOf(1 to 1))
    "map-int-string" -> eq(mapOf(1 to "x"), mapOf(1 to "x"))
    "map-typed" -> mapOf("a" to 1) == mapOf("a" to 1)
    "map-empty" -> eq(mutableMapOf<String, Int>(), mutableMapOf<String, Int>())
    "emptyMap" -> eq(emptyMap<String, Int>(), emptyMap<String, Int>())
    "emptyMap-hash" -> eq(emptyMap<String, Int>(), mutableMapOf<String, Int>())
    "hashMap" -> eq(hashMapOf("a" to 1), hashMapOf("a" to 1))
    "buildMap" -> eq(buildMap { put("a", 1) }, buildMap { put("a", 1) })
    "toMap" -> eq(listOf("a" to 1).toMap(), listOf("a" to 1).toMap())
    "own" -> eq(mapOf("a" to 1), Own(mapOf("a" to 1)))
    "own-abstract" -> eq(OwnAbstract(mapOf("a" to 1)), OwnAbstract(mapOf("a" to 1)))
    "map-hashCode" -> mapOf("a" to 1).hashCode()
    "map-anyHash" -> (mapOf("a" to 1) as Any).hashCode()
    "map-differ" -> eq(mapOf("a" to 1), mapOf("a" to 2))
    "map-size" -> mapOf("a" to 1, "b" to 2).size
    "map-star-size" -> (mapOf("a" to 1, "b" to 2) as Any as Map<*, *>).size
    "map-toString" -> mapOf("a" to 1).toString()
    "list" -> eq(listOf(1, 2), listOf(1, 2))
    "list-hash" -> listOf("a").hashCode()
    "arrayList" -> eq(arrayListOf("a"), arrayListOf("a"))
    "set" -> eq(setOf(1, 2), setOf(1, 2))
    "set-string" -> eq(setOf("a", "b"), setOf("a", "b"))
    "hashSet" -> eq(hashSetOf("a"), hashSetOf("a"))
    "set-hash" -> setOf("a").hashCode()
    "keys" -> eq(mapOf("a" to 1).keys, setOf("a"))
    "entries" -> eq(mapOf("a" to 1).entries, mapOf("a" to 1).entries)
    "values" -> eq(mapOf("a" to 1).values.toList(), listOf(1))
    "list-of-maps" -> eq(listOf(mapOf("a" to 1)), listOf(mapOf("a" to 1)))
    else -> "?"
}
fun main(args: Array<String>) { println(run(args[0])) }
