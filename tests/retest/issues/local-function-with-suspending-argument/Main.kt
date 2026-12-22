import kotlin.coroutines.*

suspend fun fetch(): String = "text"

suspend fun work(): Int {
    var count = 0
    fun add(text: String) { count++ }
    add(fetch())
    return count
}

fun main() {
    ::work.startCoroutine(Continuation(EmptyCoroutineContext) { println(it.getOrThrow()) })
}
