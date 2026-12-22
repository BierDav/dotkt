import kotlin.coroutines.*

// A suspend lambda in the arguments of this(...) or super(...).
private fun <T> runSuspend(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}

open class Base(val load: suspend () -> String)
class ViaSuper(text: String) : Base({ text })
class ViaThis(val load: suspend () -> String) { constructor(text: String) : this({ text }) }

fun main() {
    check("super(...)", "x") { val r = runSuspend { ViaSuper("x").load() }; r }
    check("this(...)", "x") { val r = runSuspend { ViaThis("x").load() }; r }
    finish()
}
