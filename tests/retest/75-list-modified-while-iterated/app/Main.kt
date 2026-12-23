// A list that changes while a `for` loop runs over it: a ConcurrentModificationException on the JVM. Here the loop goes on, for `add` without an end.
class Endless : RuntimeException()
fun result(f: () -> Any?): String =
    try { f(); "no exception" } catch (e: ConcurrentModificationException) { "caught" } catch (e: Endless) { "endless" } catch (e: Exception) { "not caught" }

fun main() {
    check("add in a for loop", "caught") { result { val list = mutableListOf(1, 2, 3); for (i in list) { if (list.size > 99) throw Endless(); list.add(i) } } }
    check("remove in a for loop", "caught") { result { val list = mutableListOf(1, 2, 3, 4); for (i in list) if (i == 1) list.remove(i) } }
    check("iterator", "caught") { result { val list = mutableListOf(1, 2); val i = list.iterator(); i.next(); list.add(3); i.next() } }
    check("forEach", "caught") { result { val list = mutableListOf(1, 2, 3); list.forEach { list.add(it) } } }
    check("control: set", "caught") { result { val set = mutableSetOf(1, 2, 3); for (i in set) set.add(i + 100) } }
    check("control: map", "caught") { result { val map = mutableMapOf(1 to 1, 2 to 2); for (key in map.keys) map[key + 100] = 0 } }
    finish()
}
