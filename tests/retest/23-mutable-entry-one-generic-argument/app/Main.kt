// MutableMap.MutableEntry with one fixed and one generic type argument.
class Entry<V>(override val key: String, private var current: V) : MutableMap.MutableEntry<String, V> {
    override val value: V get() = current
    override fun setValue(newValue: V): V { val old = current; current = newValue; return old }
}

class Both<K, V>(override val key: K, private var current: V) : MutableMap.MutableEntry<K, V> {
    override val value: V get() = current
    override fun setValue(newValue: V): V { val old = current; current = newValue; return old }
}
class ReadOnly<V>(override val key: String, override val value: V) : Map.Entry<String, V>

fun main() {
    check("control: both generic", "a") { Both("a", 1).key }
    check("control: read-only entry", "a") { ReadOnly("a", 1).key }
    check("one generic argument", "a") { Entry("a", 1).key }
    finish()
}
