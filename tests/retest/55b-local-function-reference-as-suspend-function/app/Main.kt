import kotlin.coroutines.*

// 55 with a reference to a local function that uses a variable: build error, `'local' references undeclared local`.
fun start(block: suspend () -> Unit) = block.startCoroutine(Continuation(EmptyCoroutineContext) { it.getOrThrow() })

fun main() {
    var count = 0
    fun once() { count++ }
    val plain: () -> Unit = ::once
    check("control: as an ordinary function", 1) { plain(); count }
    check("as a suspend function", 2) { start(::once); count }
    finish()
}
