import kotlin.coroutines.*

fun <T> start(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}

suspend fun <T> within(block: suspend () -> T): T = block()
suspend inline fun <T> cross(crossinline block: suspend () -> T): T = within { block() }

class Owner<A>(val a: A) {
    suspend fun <B> text(b: B): String = cross { a to b }.toString()
}

fun main() {
    println(start { Owner("a").text(7) })
}
