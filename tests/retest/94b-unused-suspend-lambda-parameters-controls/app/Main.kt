import kotlin.coroutines.*

// What is right in place of 94.
fun <T> result(block: suspend () -> T): T { var r: Result<T>? = null; block.startCoroutine(Continuation(EmptyCoroutineContext) { r = it }); return r!!.getOrThrow() }
suspend fun <A, B, C, R> combine(a: A, b: B, c: C, transform: suspend (A, B, C) -> R): R = transform(a, b, c)
fun <A, B, R> plain(a: A, b: B, transform: (A, B) -> R): R = transform(a, b)

fun main() {
    check("with names", "called") { result { combine("a", listOf(1), 2L) { a, b, c -> "called" } } }
    check("the same type", "called") { result { combine("a", "b", "c") { _, _, _ -> "called" } } }
    check("one unused", 5) { result { combine("a", 5, 2L) { a, b, _ -> b } } }
    check("a lambda that does not suspend", "called") { plain("a", 1) { _, _ -> "called" } }
    finish()
}
