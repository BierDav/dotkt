import kotlin.coroutines.*

suspend fun pause() {}

suspend fun find(): Int {
    repeat(3) { if (it == 1) return 7 }
    pause()
    return 0
}

fun main() {
    ::find.startCoroutine(Continuation(EmptyCoroutineContext) { println(it.getOrThrow()) })
}
