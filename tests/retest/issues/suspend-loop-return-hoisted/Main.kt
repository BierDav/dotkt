import kotlin.coroutines.*

suspend fun pause() {}

val queue = ArrayDeque(listOf("a", "b", "c"))

suspend fun drain(): String {
    for (i in 1..3) {
        val next = queue.removeFirstOrNull() ?: return "empty"
        println(next)
    }
    pause()
    return "ok"
}

fun main() {
    ::drain.startCoroutine(Continuation(EmptyCoroutineContext) { println(it.getOrThrow()) })
}
