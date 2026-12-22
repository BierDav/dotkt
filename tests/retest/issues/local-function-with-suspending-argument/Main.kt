import kotlin.coroutines.*

suspend fun fetch(): String = "text"

suspend fun direct(): Int {
    var count = 0
    fun add(text: String) { count++ }
    add(fetch())
    return count
}

suspend fun throughAnother(): Int {
    var count = 0
    fun inner() { count++ }
    fun add(text: String) { inner() }
    add(fetch())
    return count
}

suspend fun functionValue(load: suspend () -> String): Int {
    var count = 0
    fun add(text: String) { count++ }
    add(load())
    return count
}

fun main() {
    val work: suspend () -> String = { "${direct()} ${throughAnother()} ${functionValue { fetch() }}" }
    work.startCoroutine(Continuation(EmptyCoroutineContext) { println(it.getOrThrow()) })
}
