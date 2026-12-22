import kotlin.coroutines.*

fun <T> start(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}

fun main() {
    val length: suspend (CharSequence) -> Int = { it.length }
    println(start { length(StringBuilder("abc")) })
}
