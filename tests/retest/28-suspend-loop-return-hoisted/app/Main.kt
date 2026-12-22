// In a function that suspends, an expression with `return` or `throw` inside a `for` over a range or an array runs once
// before the loop. Silently wrong when it does not use the loop variable; 28b has the build error for when it does.
import kotlin.coroutines.*

suspend fun pause() {}
fun items() = ArrayDeque(listOf("a", "b", "c"))

suspend fun elvisReturn(): String {
    val q = items(); var s = ""
    for (i in 1..3) { val next = q.removeFirstOrNull() ?: return "empty"; s += next }
    pause()
    return s
}

suspend fun elvisThrow(): String {
    val q = items(); var s = ""
    for (i in 1..3) { val next = q.removeFirstOrNull() ?: throw IllegalStateException(); s += next }
    pause()
    return s
}

suspend fun noIterations(count: Int, name: String?): String {
    for (i in 1..count) { val n = name ?: return "missing"; println(n) }
    pause()
    return "ok"
}

suspend fun overArray(name: String?): String {
    for (x in IntArray(0)) { val n = name ?: return "missing"; println(n) }
    pause()
    return "ok"
}

suspend fun overList(): String {
    val q = items(); var s = ""
    for (i in listOf(1, 2, 3)) { val next = q.removeFirstOrNull() ?: return "empty"; s += next }
    pause()
    return s
}

suspend fun suspendsInLoop(): String {
    val q = items(); var s = ""
    for (i in 1..3) { val next = q.removeFirstOrNull() ?: return "empty"; s += next; pause() }
    return s
}

fun result(block: suspend () -> String): String {
    var r = "none"
    block.startCoroutine(Continuation(EmptyCoroutineContext) { r = it.getOrElse { e -> "threw" } })
    return r
}

fun main() {
    check("?: return", "abc") { result { elvisReturn() } }
    check("?: throw", "abc") { result { elvisThrow() } }
    check("no iterations", "ok") { result { noIterations(0, null) } }
    check("empty array", "ok") { result { overArray(null) } }
    check("control: list", "abc") { result { overList() } }
    check("control: suspends in the loop", "abc") { result { suspendsInLoop() } }
    finish()
}
