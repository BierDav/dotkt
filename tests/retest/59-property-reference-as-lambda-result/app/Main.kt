import kotlin.coroutines.*

// A property reference as the result of a suspend lambda, where a function type is expected: `val f: (Item) -> Int = start { Item::size }`.
fun <T> start(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}
suspend fun <T> within(block: suspend () -> T): T = block()
fun <T> call(block: () -> T): T = block()
class Item(val size: Int, var text: String) { fun twice() = size * 2 }
val top = 5

fun ordinary(): (Item) -> Int = start { Item::size }
fun mutable(): (Item) -> String = start { Item::text }
fun bound(item: Item): () -> Int = start { item::size }
fun topLevel(): () -> Int = start { ::top }
suspend fun last(): (Item) -> Int = within { Item::size }
suspend fun inVal(): Int { val f: (Item) -> Int = within { Item::size }; return f(Item(3, "")) }
suspend fun lastBound(item: Item): () -> Int = within { item::size }
suspend fun typed(): (Item) -> Int = within<(Item) -> Int> { Item::size }
suspend fun method(): (Item) -> Int = within { Item::twice }
fun plain(): (Item) -> Int = call { Item::size }

fun main() {
    val item = Item(3, "abc")
    check("fun f(): (Item) -> Int = start { Item::size }", 3) { ordinary()(item) }
    check("a var", "abc") { mutable()(item) }
    check("item::size", 3) { bound(item)() }
    check("::top", 5) { topLevel()() }
    check("suspend fun f(): (Item) -> Int = within { Item::size }", 3) { start { last()(item) } }
    check("val f: (Item) -> Int = within { Item::size }", 3) { start { inVal() } }
    check("suspend, item::size", 3) { start { lastBound(item)() } }
    check("control: within<(Item) -> Int> { Item::size }", 3) { start { typed()(item) } }
    check("control: a function reference", 6) { start { method()(item) } }
    check("control: an ordinary lambda", 3) { plain()(item) }
    check("control: as an argument", listOf(3)) { listOf(item).map(start { Item::size }) }
    finish()
}
