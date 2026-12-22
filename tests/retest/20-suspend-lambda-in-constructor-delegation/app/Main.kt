import kotlin.coroutines.*

// A suspend lambda or a reference to a suspend function in the arguments of this(...) or of a superclass constructor. Ordinary
// lambdas, property initializers, default arguments and enum entries are right.
private fun <T> runSuspend(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}

fun <T> same(value: T): T = value
class Source(val text: String) { suspend fun load() = text }
open class Base(val load: suspend () -> String)
class ViaSuper(text: String) : Base({ text })
class Fixed : Base({ "fixed" })
class ViaThis(val load: suspend () -> String) {
    constructor(text: String) : this({ text })
    constructor(number: Int) : this({ "constant" })
    constructor(source: Source) : this(source::load)
    constructor(flag: Boolean) : this(same<suspend () -> String>({ "$flag" }))
}
object Single : Base({ "object" })

fun main() {
    check("super(...)", "x") { val r = runSuspend { ViaSuper("x").load() }; r }
    check("super(...), nothing captured", "fixed") { val r = runSuspend { Fixed().load() }; r }
    check("this(...)", "x") { val r = runSuspend { ViaThis("x").load() }; r }
    check("this(...), nothing captured", "constant") { val r = runSuspend { ViaThis(1).load() }; r }
    check("this(source::load)", "x") { val r = runSuspend { ViaThis(Source("x")).load() }; r }
    check("inside a call", "true") { val r = runSuspend { ViaThis(true).load().lowercase() }; r }
    check("object declaration", "object") { val r = runSuspend { Single.load() }; r }
    check("object expression", "x") { val text = "x"; val r = runSuspend { object : Base({ text }) {}.load() }; r }
    finish()
}
