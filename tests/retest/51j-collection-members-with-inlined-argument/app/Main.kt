// 51 with the other members of a read-only collection. The argument is an inlined call. All right on 0.9.37.
class Item(val uri: String)
fun sameItems(a: List<Item>, b: List<Item>): Boolean = a.map { it.uri }.containsAll(b.map { it.uri }) && b.map { it.uri }.containsAll(a.map { it.uri })

fun main() {
    val a = listOf(1, 2)
    check("containsAll in both directions", true) { sameItems(listOf(Item("a"), Item("b")), listOf(Item("b"), Item("a"))) }
    check("containsAll, different", false) { sameItems(listOf(Item("a")), listOf(Item("b"))) }
    check("contains", true) { a.contains(a.count { it == 1 }) }
    check("in", true) { a.count { it == 1 } in a }
    check("Collection.contains", true) { (a as Collection<Int>).contains(a.count { it == 1 }) }
    check("indexOf", 0) { a.indexOf(a.count { it == 1 }) }
    check("lastIndexOf", 0) { a.lastIndexOf(a.count { it == 1 }) }
    check("subList", listOf(1)) { a.subList(0, a.count { it == 1 }) }
    check("listIterator", 2) { a.listIterator(a.count { it == 1 }).next() }
    check("Set.contains", true) { a.toSet().contains(a.count { it == 1 }) }
    check("Set.containsAll", true) { a.toSet().containsAll(a.map { it }) }
    check("MutableList.containsAll", true) { a.toMutableList().containsAll(a.map { it }) }
    finish()
}
