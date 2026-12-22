import kotlin.coroutines.*

fun <T> start(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}

class Item(val size: Int)

fun selector(): (Item) -> Int = start { Item::size }

fun main() {
    println(selector()(Item(3)))
}
