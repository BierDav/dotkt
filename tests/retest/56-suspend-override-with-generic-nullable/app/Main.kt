import kotlin.coroutines.*

// A suspend function with its own type parameter in a virtual slot (override, open, interface default) that uses T? or List<T> and
// makes a suspend call: build error, `Unconsumed lowering fact on BirCallStatic` or `BirCallInstance`. 56b has the shapes that work.
fun <T> start(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}
suspend fun <T> within(block: suspend () -> T): T = block()

interface Store {
    suspend fun <T : Any> find(read: () -> T): T?
    suspend fun <T : Any> first(read: () -> T): T?
    suspend fun <T : Any> all(read: () -> T): List<T>
    suspend fun <T> orNull(read: suspend () -> T): T?
    suspend fun <R> each(action: suspend () -> R)
    suspend fun <T : Any> later(read: () -> T): T? = within { read() }
}
class Memory : Store {
    override suspend fun <T : Any> find(read: () -> T): T? = within { read() }
    override suspend fun <T : Any> first(read: () -> T): T? = findNow(read)
    override suspend fun <T : Any> all(read: () -> T): List<T> { val list = mutableListOf<T>(); within { list.add(read()); Unit }; return list }
    override suspend fun <T> orNull(read: suspend () -> T): T? = try { within(read) } catch (e: IllegalStateException) { null }
    override suspend fun <R> each(action: suspend () -> R) { within { action() } }
    private suspend fun <T : Any> findNow(read: () -> T): T? = within { read() }
}
open class Base { open suspend fun <T : Any> find(read: () -> T): T? = within { read() } }

fun main() {
    val m = Memory()
    check("override", "x") { start { m.find { "x" } } }
    check("override, Int", 7) { start { m.find { 7 } } }
    check("through a private member", "x") { start { m.first { "x" } } }
    check("List<T>", listOf(7)) { start { m.all { 7 } } }
    check("try", "x") { start { m.orNull { "x" } } }
    check("try, null", true) { start { m.orNull<Int> { throw IllegalStateException() } } == null }
    check("result not used", 7) { var n = 0; start { m.each { n = 7; n } }; n }
    check("default in the interface", 7) { start { m.later { 7 } } }
    check("open member", "x") { start { Base().find { "x" } } }
    finish()
}
