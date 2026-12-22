// 0.9.37 bir2cir: "local inner construction ... has no exact existential owner" (coil LruMutableMap).
private class Outer<K : Any, V : Any>(private val d: MutableMap<K, V>) : MutableMap<K, V> by d {
    override val entries: MutableSet<MutableMap.MutableEntry<K, V>>
        get() = d.entries.mapTo(mutableSetOf(), ::Entry)
    private inner class Entry(private val e: MutableMap.MutableEntry<K, V>) : MutableMap.MutableEntry<K, V> by e
}

fun main() {
    check("::InnerEntry over a delegated generic interface", 1) { Outer(mutableMapOf("a" to 1)).entries.first().value }
    finish()
}
