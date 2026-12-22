// Bug 28 when the moved expression uses the loop variable: ilemit "load unknown var".
import kotlin.coroutines.*

suspend fun pause() {}

suspend fun inRepeat(): Int {
    repeat(3) { if (it == 1) return 7 }
    pause()
    return 0
}

suspend fun elvis(): String {
    val names = mapOf(1 to "a", 2 to "b"); var s = ""
    for (i in 1..3) { val name = names[i] ?: return "$s, no $i"; s += name }
    pause()
    return s
}

suspend fun tryAndFinally(): Int {
    try { repeat(2) { return 7 }; pause() } finally { pause() }
    return 0
}

fun result(block: suspend () -> Any?): Any? {
    var r: Any? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { r = it.getOrElse { e -> e } })
    return r
}

fun main() {
    check("return from repeat", 7) { result { inRepeat() } }
    check("?: return", "ab, no 3") { result { elvis() } }
    check("return in try with a suspending finally", 7) { result { tryAndFinally() } }
    finish()
}
