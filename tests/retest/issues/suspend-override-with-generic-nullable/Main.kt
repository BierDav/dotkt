import kotlin.coroutines.*

// like withContext
suspend fun <T> within(block: suspend () -> T): T = block()

interface Store {
    suspend fun <T : Any> find(read: () -> T): T?
}

class Memory : Store {
    override suspend fun <T : Any> find(read: () -> T): T? = within { read() }
}

fun main() {
    val block: suspend () -> Unit = { println(Memory().find { "x" }) }
    block.startCoroutine(Continuation(EmptyCoroutineContext) { it.getOrThrow() })
}
