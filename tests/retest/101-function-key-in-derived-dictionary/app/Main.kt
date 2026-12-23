import Probe.*

class Successor : (Int) -> Int { override fun invoke(p1: Int): Int = p1 + 1 }

@Suppress("UNCHECKED_CAST")
fun keys(name: String, native: Any) = check("key in $name", "1, 7, found, 7, 0") {
    val key = Successor(); val map = native as MutableMap<(Int) -> Int, Int>
    map[key] = 7
    "${map.size}, ${map[key]}, ${if (map.containsKey(key)) "found" else "missing"}, ${map.remove(key)}, ${map.size}"
}

@Suppress("UNCHECKED_CAST")
fun values(name: String, native: Any) = check("value in $name", "1, 5") {
    val map = native as MutableMap<Int, (Int) -> Int>
    map[1] = Successor()
    "${map.size}, ${map[1]!!(4)}"
}

@Suppress("UNCHECKED_CAST")
fun main() {
    keys("Dictionary", OfDictionary<(Int) -> Int, Int>()); values("Dictionary", OfDictionary<Int, (Int) -> Int>())
    keys("OrderedDictionary", OfOrdered<(Int) -> Int, Int>()); values("OrderedDictionary", OfOrdered<Int, (Int) -> Int>())
    keys("ConcurrentDictionary", OfConcurrent<(Int) -> Int, Int>()); values("ConcurrentDictionary", OfConcurrent<Int, (Int) -> Int>())
    keys("SortedDictionary", OfSorted<(Int) -> Int, Int>()); values("SortedDictionary", OfSorted<Int, (Int) -> Int>())
    keys("SortedList", OfSortedList<(Int) -> Int, Int>()); values("SortedList", OfSortedList<Int, (Int) -> Int>())
    val key = Successor(); val function: (Int) -> Int = key
    val inner = System.Collections.Generic.Dictionary<(Int) -> Int, Int>(); inner.Add(function, 7)
    val readOnly = OfReadOnly<(Int) -> Int, Int>(inner) as Map<(Int) -> Int, Int>
    check("key in ReadOnlyDictionary", "7, found") { "${readOnly[key]}, ${if (readOnly.containsKey(key)) "found" else "missing"}" }
    finish()
}
