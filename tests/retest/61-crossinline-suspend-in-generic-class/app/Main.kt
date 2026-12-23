import kotlin.coroutines.*

// A suspend inline function with a crossinline suspend lambda, called in a generic member of a generic class. When the lambda uses a
// value of the class's type parameter and one of the member's, one is cast to the type of the other.
fun <T> start(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}
suspend fun <T> within(block: suspend () -> T): T = block()
suspend inline fun <T> cross(crossinline f: suspend () -> T): T = within { f() }
suspend inline fun <T> direct(f: suspend () -> T): T = f()
inline fun <T> crossOrdinary(crossinline f: () -> T): T { val g = { f() }; return g() }
class Box<T>(private val v: T) { fun get(): T = v }

class Owner<A>(val a: A) {
    suspend fun <C> both(c: C): String = "" + cross { a to c }
    suspend fun <C> swapped(c: C): String = "" + cross { c to a }
    suspend fun <C> inner(c: C): String = "" + cross { within { a to c } }
    suspend fun <C> nested(box: Box<C>): String = "" + cross { val c = box.get(); within { a to c } }
    suspend fun <C> twoInner(x: Box<A>, y: Box<C>): String = cross { val p = cross { x.get() }; val q = cross { y.get() }; "$p $q" }
    suspend fun <C> onlyC(c: C): String = "" + cross { c to 1 }
    suspend fun <C> viaBox(box: Box<C>): String = "" + cross { a to box.get() }
    suspend fun member(n: Int): String = "" + cross { a to n }
    suspend fun <C> notInline(c: C): String = "" + within { a to c }
    suspend fun <C> notCross(c: C): String = "" + direct { a to c }
    suspend fun <C> callback(c: C): String = "" + suspendCoroutine { it.resume(a to c) }
    fun <C> ordinary(c: C): String = "" + crossOrdinary { a to c }
}
suspend fun <A, C> function(a: A, c: C): String = "" + cross { a to c }

fun main() {
    val owner = Owner("a"); val box = Box(7)
    check("cross { a to c }", "(a, 7)") { start { owner.both(7) } }
    check("cross { c to a }", "(7, a)") { start { owner.swapped(7) } }
    check("cross { within { a to c } }", "(a, 7)") { start { owner.inner(7) } }
    check("cross { val c = box.get(); within { a to c } }", "(a, 7)") { start { owner.nested(box) } }
    check("cross { a to box.get() }", "(a, 7)") { start { owner.viaBox(box) } }
    check("cross { cross { x.get() }; cross { y.get() } }", "a 7") { start { owner.twoInner(Box("a"), box) } }
    check("control: cross { c to 1 }", "(7, 1)") { start { owner.onlyC(7) } }
    check("control: a member without a type parameter", "(a, 7)") { start { owner.member(7) } }
    check("control: not inline", "(a, 7)") { start { owner.notInline(7) } }
    check("control: inline without crossinline", "(a, 7)") { start { owner.notCross(7) } }
    check("control: ordinary lambda", "(a, 7)") { owner.ordinary(7) }
    check("control: suspendCoroutine", "(a, 7)") { start { owner.callback(7) } }
    check("control: generic function outside a class", "(a, 7)") { start { function("a", 7) } }
    check("control: both String", "(a, b)") { start { owner.both("b") } }
    finish()
}
