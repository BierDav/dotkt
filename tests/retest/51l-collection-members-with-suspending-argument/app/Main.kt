import kotlin.coroutines.*

// 51 for every member with a suspend call in the argument. The first call suspends and is resumed by main.
val a: List<Int> = listOf(1, 2)
val s: Set<Int> = setOf(1, 2)
val m: MutableList<Int> = mutableListOf(1, 2)
val map: Map<Int, Int> = mapOf(1 to 2)

var waiting: Continuation<Unit>? = null
suspend fun fetch(n: Int): Int { suspendCoroutine<Unit> { waiting = it }; return n }
fun run(block: suspend () -> Any?): Any? {
    var result: Result<Any?>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    while (result == null) { val w = waiting!!; waiting = null; w.resume(Unit) }
    return result!!.getOrThrow()
}

suspend fun g0(n: Int): Any? = a[fetch(1)]
suspend fun g1(n: Int): Any? = a[(if (n == 1) fetch(1) else null) ?: return null]
suspend fun g2(n: Int): Any? = a.contains(fetch(1))
suspend fun g3(n: Int): Any? = a.contains((if (n == 1) fetch(1) else null) ?: return null)
suspend fun g4(n: Int): Any? = (fetch(1)) in a
suspend fun g5(n: Int): Any? = ((if (n == 1) fetch(1) else null) ?: return null) in a
suspend fun g6(n: Int): Any? = a.indexOf(fetch(1))
suspend fun g7(n: Int): Any? = a.indexOf((if (n == 1) fetch(1) else null) ?: return null)
suspend fun g8(n: Int): Any? = a.lastIndexOf(fetch(1))
suspend fun g9(n: Int): Any? = a.lastIndexOf((if (n == 1) fetch(1) else null) ?: return null)
suspend fun g10(n: Int): Any? = a.subList(0, fetch(1))
suspend fun g11(n: Int): Any? = a.subList(0, (if (n == 1) fetch(1) else null) ?: return null)
suspend fun g12(n: Int): Any? = a.listIterator(fetch(1)).next()
suspend fun g13(n: Int): Any? = a.listIterator((if (n == 1) fetch(1) else null) ?: return null).next()
suspend fun g14(n: Int): Any? = (a as Collection<Int>).contains(fetch(1))
suspend fun g15(n: Int): Any? = (a as Collection<Int>).contains((if (n == 1) fetch(1) else null) ?: return null)
suspend fun g16(n: Int): Any? = s.contains(fetch(1))
suspend fun g17(n: Int): Any? = s.contains((if (n == 1) fetch(1) else null) ?: return null)
suspend fun g18(n: Int): Any? = a.getOrNull(fetch(1))
suspend fun g19(n: Int): Any? = a.getOrNull((if (n == 1) fetch(1) else null) ?: return null)
suspend fun g20(n: Int): Any? = m[fetch(1)]
suspend fun g21(n: Int): Any? = m[(if (n == 1) fetch(1) else null) ?: return null]
suspend fun g22(n: Int): Any? = m.contains(fetch(1))
suspend fun g23(n: Int): Any? = m.contains((if (n == 1) fetch(1) else null) ?: return null)
suspend fun g24(n: Int): Any? = m.indexOf(fetch(1))
suspend fun g25(n: Int): Any? = m.indexOf((if (n == 1) fetch(1) else null) ?: return null)
suspend fun g26(n: Int): Any? = map[fetch(1)]
suspend fun g27(n: Int): Any? = map[(if (n == 1) fetch(1) else null) ?: return null]
suspend fun g28(n: Int): Any? = map.containsKey(fetch(1))
suspend fun g29(n: Int): Any? = map.containsKey((if (n == 1) fetch(1) else null) ?: return null)

fun main() {
    check("get, suspend call", 2 as Any?) { run { g0(1) } }
    check("get, suspend call and early return", 2 as Any?) { run { g1(1) } }
    check("contains, suspend call", true as Any?) { run { g2(1) } }
    check("contains, suspend call and early return", true as Any?) { run { g3(1) } }
    check("in, suspend call", true as Any?) { run { g4(1) } }
    check("in, suspend call and early return", true as Any?) { run { g5(1) } }
    check("indexOf, suspend call", 0 as Any?) { run { g6(1) } }
    check("indexOf, suspend call and early return", 0 as Any?) { run { g7(1) } }
    check("lastIndexOf, suspend call", 0 as Any?) { run { g8(1) } }
    check("lastIndexOf, suspend call and early return", 0 as Any?) { run { g9(1) } }
    check("subList, suspend call", listOf(1) as Any?) { run { g10(1) } }
    check("subList, suspend call and early return", listOf(1) as Any?) { run { g11(1) } }
    check("listIterator, suspend call", 2 as Any?) { run { g12(1) } }
    check("listIterator, suspend call and early return", 2 as Any?) { run { g13(1) } }
    check("Collection.contains, suspend call", true as Any?) { run { g14(1) } }
    check("Collection.contains, suspend call and early return", true as Any?) { run { g15(1) } }
    check("Set.contains, suspend call", true as Any?) { run { g16(1) } }
    check("Set.contains, suspend call and early return", true as Any?) { run { g17(1) } }
    check("getOrNull, suspend call", 2 as Any?) { run { g18(1) } }
    check("getOrNull, suspend call and early return", 2 as Any?) { run { g19(1) } }
    check("MutableList get, suspend call", 2 as Any?) { run { g20(1) } }
    check("MutableList get, suspend call and early return", 2 as Any?) { run { g21(1) } }
    check("MutableList.contains, suspend call", true as Any?) { run { g22(1) } }
    check("MutableList.contains, suspend call and early return", true as Any?) { run { g23(1) } }
    check("MutableList.indexOf, suspend call", 0 as Any?) { run { g24(1) } }
    check("MutableList.indexOf, suspend call and early return", 0 as Any?) { run { g25(1) } }
    check("Map get, suspend call", 2 as Any?) { run { g26(1) } }
    check("Map get, suspend call and early return", 2 as Any?) { run { g27(1) } }
    check("Map.containsKey, suspend call", true as Any?) { run { g28(1) } }
    check("Map.containsKey, suspend call and early return", true as Any?) { run { g29(1) } }
    finish()
}
