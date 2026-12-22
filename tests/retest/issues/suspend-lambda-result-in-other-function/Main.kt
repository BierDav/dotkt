import kotlin.coroutines.*

// like withContext
suspend fun <T> within(block: suspend () -> T): T = block()

suspend fun isKnown(names: Map<String, String>): Boolean = within { names["a"] } != null

fun main() {
    val block: suspend () -> Unit = { println(isKnown(mapOf("a" to "x"))) }
    block.startCoroutine(Continuation(EmptyCoroutineContext) { it.getOrThrow() })
}
