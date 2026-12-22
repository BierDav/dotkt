import kotlin.coroutines.*

fun start(block: suspend () -> Unit) = block.startCoroutine(Continuation(EmptyCoroutineContext) { it.getOrThrow() })

class Server(val load: suspend () -> String) { constructor(text: String) : this({ text }) }

fun main() {
    start { println(Server("x").load()) }
}
