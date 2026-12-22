import kotlin.coroutines.*

// 56 in the shapes that work on 0.9.41: not virtual, not suspend, no T? with a suspend call, or the type parameter on the class.
fun <T> start(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}
suspend fun <T> within(block: suspend () -> T): T = block()

suspend fun <T : Any> topLevel(read: () -> T): T? = within { read() }
fun <T> here(block: () -> T): T = block()
interface Store {
    suspend fun <T : Any> plain(read: () -> T): T?
    suspend fun <T> same(read: suspend () -> T): T
    suspend fun <T : Any> after(read: () -> T): T?
    suspend fun <T : Any> get(read: () -> T): T
    suspend fun <T : Any> viaAny(read: () -> T): T?
    fun <T : Any> ordinary(read: () -> T): T?
}
class Memory : Store {
    suspend fun <T : Any> member(read: () -> T): T? = within { read() }
    suspend fun <T : Any> all(read: () -> T): List<T> = within { listOf(read()) }
    override suspend fun <T : Any> plain(read: () -> T): T? = read()
    override suspend fun <T> same(read: suspend () -> T): T = within(read)
    override suspend fun <T : Any> after(read: () -> T): T? { within { }; return read() }
    override suspend fun <T : Any> get(read: () -> T): T = plain(read) ?: throw IllegalStateException()
    @Suppress("UNCHECKED_CAST")
    override suspend fun <T : Any> viaAny(read: () -> T): T? = within<Any?> { read() } as T?
    override fun <T : Any> ordinary(read: () -> T): T? = here { read() }
}
interface Typed<T : Any> { suspend fun find(read: () -> T): T? }
class TypedMemory<T : Any> : Typed<T> { override suspend fun find(read: () -> T): T? = within { read() } }

fun main() {
    val m = Memory()
    check("top-level function", 7) { start { topLevel { 7 } } }
    check("final member", 7) { start { m.member { 7 } } }
    check("final member, List<T>", listOf("x")) { start { m.all { "x" } } }
    check("override without a suspend call", 7) { start { m.plain { 7 } } }
    check("override that returns T", 7) { start { m.same { 7 } } }
    check("suspend call before the result", "x") { start { m.after { "x" } } }
    check("?: throw", 7) { start { m.get { 7 } } }
    check("through Any?", 7) { start { m.viaAny { 7 } } }
    check("override that is not suspend", 7) { m.ordinary { 7 } }
    check("type parameter on the class", 7) { start { TypedMemory<Int>().find { 7 } } }
    finish()
}
