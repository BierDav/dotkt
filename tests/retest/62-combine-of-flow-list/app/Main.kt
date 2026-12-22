import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

// combine(listOf(flows)) { array -> … } and combine(a, b, c, d, e, f) { array -> … }, inline functions with a reified T, for a T that is
// not a reference type.
fun main() {
    val n = flowOf(1, 2); val s = flowOf("a", "b")
    check("list, Int, size", 2) { runBlocking { combine(listOf(n, n)) { it.size }.last() } }
    check("list, Int, sum", 4) { runBlocking { combine(listOf(n, n)) { it.sum() }.last() } }
    check("vararg, Int", 12) { runBlocking { combine(n, n, n, n, n, n) { it.sum() }.last() } }
    check("list, Boolean", true) { runBlocking { combine(listOf(flowOf(true), flowOf(true))) { all -> all.all { it } }.last() } }
    check("list, Any", 2) { runBlocking { combine(listOf<Flow<Any>>(n, s)) { it.size }.last() } }
    check("vararg, Int and String", "2b2b2b") { runBlocking { combine(n, s, n, s, n, s) { it.joinToString("") }.last() } }
    check("control: list, String", "bb") { runBlocking { combine(listOf(s, s)) { it.joinToString("") }.last() } }
    check("control: two flows", 4) { runBlocking { combine(n, n) { a, b -> a + b }.last() } }
    finish()
}
