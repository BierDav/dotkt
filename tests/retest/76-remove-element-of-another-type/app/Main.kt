// `remove` with an element that the collection cannot contain is false in Kotlin.
class MyEntry(override val key: String, override val value: Int) : Map.Entry<String, Int> {
    override fun hashCode(): Int = key.hashCode() xor value.hashCode()
    override fun equals(other: Any?): Boolean = other is Map.Entry<*, *> && key == other.key && value == other.value
}

fun main() {
    val map = mutableMapOf("a" to 1, "b" to 2)
    check("list", false) { mutableListOf(1, 2).remove("x" as Any?) }
    check("keys", false) { map.keys.remove(1 as Any?) }
    check("entries", false) { map.entries.remove("x" as Any?) }
    check("entries, null", false) { map.entries.remove(null as Any?) }
    check("copy of the entries, own entry", true) { map.entries.toMutableSet().remove(MyEntry("a", 1) as Map.Entry<String, Int>) }
    check("control: entries, own entry", true) { map.entries.remove(MyEntry("b", 2) as Map.Entry<String, Int>) }
    check("control: contains", false) { mutableSetOf("a").contains(1 as Any?) }
    check("control: list, null", false) { mutableListOf(1, 2).remove(null as Any?) }
    finish()
}
