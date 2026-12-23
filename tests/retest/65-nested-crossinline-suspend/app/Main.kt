import kotlin.coroutines.*

// A suspend inline function with a crossinline suspend lambda, called inside a lambda of the same kind, in a function with two type
// parameters, when the inner lambda uses only one of them. Build error: nested-capture-type-conflict.
fun <T> start(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}
suspend fun <T> within(block: suspend () -> T): T = block()
suspend inline fun <T> cross(crossinline f: suspend () -> T): T = within { f() }
class Box<T>(private val v: T) { fun get(): T = v }

suspend fun <A, B> two(a: Box<A>, b: Box<B>): String = cross { val p = cross { a.get() }; val q = cross { b.get() }; "$p $q" }
suspend fun <A, B> onlyOne(a: Box<A>, b: Box<B>): String = cross { cross { "" + b.get() } }

suspend fun <A, B> both(a: Box<A>, b: Box<B>): String = cross { cross { "${a.get()} ${b.get()}" } }
suspend fun <A, B> outerNotInline(a: Box<A>, b: Box<B>): String = within { val p = cross { a.get() }; val q = cross { b.get() }; "$p $q" }
suspend fun <A> oneParameter(a: Box<A>, b: Box<A>): String = cross { val p = cross { a.get() }; val q = cross { b.get() }; "$p $q" }

fun main() {
    val a = Box("a"); val b = Box(7)
    check("cross { cross { a.get() }; cross { b.get() } }", "a 7") { start { two(a, b) } }
    check("cross { cross { b.get() } }", "7") { start { onlyOne(a, b) } }
    check("control: the inner lambda uses both", "a 7") { start { both(a, b) } }
    check("control: the outer one not inline", "a 7") { start { outerNotInline(a, b) } }
    check("control: one type parameter", "a a") { start { oneParameter(a, a) } }
    finish()
}
