import kotlinx.coroutines.*
import System.Threading.Tasks.TaskCompletionSource1

// 08b without HTTP: await() of a Task inside try/catch in a loop. Every variant is bounded, so a wrong loop fails
// instead of hanging. The task source hands out tasks that are still pending when they are awaited.
private class Source(private val scope: CoroutineScope, private val limit: Int = 3) {
    var calls = 0
    fun next(): System.Threading.Tasks.Task1<Int> {
        val n = calls++
        val source = TaskCompletionSource1<Int>()
        scope.launch(Dispatchers.Default) { delay(5); if (n < limit) source.SetResult(n) else source.SetException(System.InvalidOperationException("closed")) }
        return source.Task!!
    }
}

private fun run(body: suspend CoroutineScope.(Source, MutableList<Int>) -> Unit): String = runBlocking {
    val out = mutableListOf<Int>()
    val source = Source(this)
    val ended = withTimeoutOrNull(3_000L) { body(source, out); true }
    "$out calls=${source.calls} ended=${if (ended == true) "yes" else "no"}"
}

fun main() {
    val ok = "[0, 1, 2] calls=4 ended=yes"
    check("try value, catch break", ok) { run { s, out -> while (out.size < 9) { val v = try { s.next().await() } catch (_: Throwable) { break }; out.add(v) } } }
    check("try value, catch break, isActive", ok) { run { s, out -> while (isActive && out.size < 9) { val v = try { s.next().await() } catch (_: Throwable) { break }; out.add(v) } } }
    check("try around the body", ok) { run { s, out -> while (out.size < 9) { try { out.add(s.next().await()) } catch (_: Throwable) { break } } } }
    check("try value, catch null", ok) { run { s, out -> while (out.size < 9) { val v = try { s.next().await() } catch (_: Throwable) { null } ?: break; out.add(v) } } }
    check("runCatching", ok) { run { s, out -> while (out.size < 9) { val v = runCatching { s.next().await() }.getOrNull() ?: break; out.add(v) } } }
    check("try outside the loop", ok) { run { s, out -> try { while (out.size < 9) { val v = s.next().await(); out.add(v) } } catch (_: Throwable) { } } }
    check("no await in try (control)", "[0, 1, 2] calls=0 ended=yes") { run { _, out -> while (true) { val v = try { if (out.size == 3) throw IllegalStateException(); out.size } catch (_: Throwable) { break }; out.add(v) } } }
    finish()
}
