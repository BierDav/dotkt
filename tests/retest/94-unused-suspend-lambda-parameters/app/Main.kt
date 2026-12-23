import kotlin.coroutines.*

// A suspend lambda with two or more unused parameters of different types, as in `combine(songs, account, count) { _, _, _ -> … }`: InvalidCastException when it is called.
fun <T> result(block: suspend () -> T): T { var r: Result<T>? = null; block.startCoroutine(Continuation(EmptyCoroutineContext) { r = it }); return r!!.getOrThrow() }
suspend fun <A, B, C, R> combine(a: A, b: B, c: C, transform: suspend (A, B, C) -> R): R = transform(a, b, c)
suspend fun each(name: String, count: Int, action: suspend (String, Int) -> String): String = action(name, count)

fun main() {
    check("three unused", "called") { result { combine("a", listOf(1), 2L) { _, _, _ -> "called" } } }
    check("the first is read", 5) { result { combine(5, "a", listOf(1)) { first, _, _ -> first } } }
    check("the last is read", 5) { result { combine("a", listOf(1), 5) { _, _, last -> last } } }
    check("not generic", "called") { result { each("a", 1) { _, _ -> "called" } } }
    finish()
}
