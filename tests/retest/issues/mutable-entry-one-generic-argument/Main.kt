class Entry<V>(override val key: String, private var current: V) : MutableMap.MutableEntry<String, V> {
    override val value: V get() = current
    override fun setValue(newValue: V): V { val old = current; current = newValue; return old }
}

fun main() {
    val entry = Entry("a", 1)
    println(entry.key)
}
