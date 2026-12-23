import kotlin.coroutines.*

suspend fun value(): Int = suspendCoroutine { it.resume(5) }
suspend fun array() = Array(2) { value() }

fun main() {
    var values: List<Int>? = null
    ::array.startCoroutine(Continuation(EmptyCoroutineContext) { values = it.getOrThrow().toList() })
    check("Array with suspend initializer", listOf(5, 5)) { values }
    finish()
}
