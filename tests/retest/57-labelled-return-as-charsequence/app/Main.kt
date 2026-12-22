import kotlin.coroutines.*

// In a project with a class that implements CharSequence: a labelled return used as an expression, `x ?: return@f "abc"`, in a lambda
// that returns CharSequence, returns the String without the conversion.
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
fun <T> call(block: () -> T): T = block()
fun orElse(x: String?): CharSequence { val y: String = x ?: return "abc"; return y }

fun main() {
    val none: String? = null
    check("x ?: return@call \"abc\"", 3) { call<CharSequence> { none ?: return@call "abc" }.length }
    check("when … else return@call", 3) { call<CharSequence> { when (none) { null -> return@call "abc"; else -> none } }.length }
    check("suspend lambda", 3) { start<CharSequence> { none ?: return@start "abc" }.length }
    check("control: if (…) return@call", 3) { call<CharSequence> { if (none == null) return@call "abc"; none }.length }
    check("control: last expression", 3) { call<CharSequence> { "abc" }.length }
    check("control: val f: () -> CharSequence", 3) { val f: () -> CharSequence = f@{ none ?: return@f "abc" }; f().length }
    check("control: in a function", 3) { orElse(null).length }
    check("control: returns an Own", 3) { call<CharSequence> { none ?: return@call Own("abc") }.length }
    finish()
}
