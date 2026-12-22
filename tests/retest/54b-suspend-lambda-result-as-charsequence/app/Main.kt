import kotlin.coroutines.*

// In a project with a class that implements CharSequence: a String that a suspend lambda returns as CharSequence is not converted.
class Own(private val s: String) : CharSequence {
    override val length get() = s.length
    override fun get(index: Int) = s[index]
    override fun subSequence(startIndex: Int, endIndex: Int): CharSequence = Own(s.substring(startIndex, endIndex))
}
fun <T> start(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}
suspend fun <T> within(block: suspend () -> T): T = block()

fun main() {
    check("start<CharSequence> { \"abc\" }", 3) { start<CharSequence> { "abc" }.length }
    check("return@start", 3) { start<CharSequence> { return@start "abc" }.length }
    check("within<CharSequence>", 3) { start { within<CharSequence> { "abc" }.length } }
    check("control: val f: suspend () -> CharSequence", 3) { val f: suspend () -> CharSequence = { "abc" }; start { f().length } }
    check("control: returns an Own", 3) { start<CharSequence> { Own("abc") }.length }
    finish()
}
