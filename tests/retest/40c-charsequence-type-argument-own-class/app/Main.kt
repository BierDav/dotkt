import kotlin.coroutines.*

// 40 with a String and an explicit type argument. A suspend function fails in every project, an ordinary one only when a class of the
// project implements CharSequence, as here.
fun <T> start(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}
fun <T> id(value: T): T = value
suspend fun <T> idS(value: T): T = value
suspend fun <T> each(value: T, f: suspend (T) -> Int): Int = f(value)

class Own(private val s: String) : CharSequence {
    override val length get() = s.length
    override fun get(index: Int) = s[index]
    override fun subSequence(startIndex: Int, endIndex: Int): CharSequence = Own(s.substring(startIndex, endIndex))
}

fun main() {
    check("suspend, idS<CharSequence>(\"abc\")", 3) { start { idS<CharSequence>("abc").length } }
    check("suspend lambda with a CharSequence parameter, T = CharSequence", 3) { start { each<CharSequence>("abc") { it.length } } }
    check("ordinary, id<CharSequence>(\"abc\")", 3) { id<CharSequence>("abc").length }
    finish()
}
