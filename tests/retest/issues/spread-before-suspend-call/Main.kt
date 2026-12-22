import kotlin.coroutines.*

suspend fun fetch(): String = "c"
fun join(vararg parts: String): String = parts.joinToString("")

suspend fun build(list: Array<String>): String = join("a", *list, fetch())

fun main() {
    val block: suspend () -> String = { build(arrayOf("b")) }
    block.startCoroutine(Continuation(EmptyCoroutineContext) { println(it.getOrThrow()) })
}
