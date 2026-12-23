import kotlin.coroutines.*

// 55 with a reference to an extension function, as in `flow.map(Name::loud)`: build error.
class Name(val text: String)
fun Name.loud(): String = text.uppercase()
suspend fun <T, R> convert(value: T, action: suspend (T) -> R): R = action(value)
fun <T> result(block: suspend () -> T): T { var r: T? = null; block.startCoroutine(Continuation(EmptyCoroutineContext) { r = it.getOrThrow() }); return r!! }

fun main() {
    check("extension function", "ANN") { result { convert(Name("ann"), Name::loud) } }
    finish()
}
