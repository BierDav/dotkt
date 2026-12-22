import kotlin.coroutines.*
import kotlinx.coroutines.*
import kotlinx.coroutines.sync.*

// A suspend call inside try inside a loop: from the second iteration on, the call is skipped and the first result is
// used again (08c). No .NET Task here, so the bug is in the compiler's state machine, not in DotKtX.Coroutines' await().
private var calls = 0
private suspend fun next(): Int { val n = calls++; delay(1); return n }                  // really suspends
private suspend fun nextNoSuspend(): Int = calls++                                       // never suspends
private suspend fun nextRaw(): Int = suspendCoroutine { c -> val n = calls++; CoroutineScope(Dispatchers.Default).launch { c.resume(n) } }

private fun drive(body: suspend CoroutineScope.(MutableList<Int>) -> Unit): String {
    calls = 0
    val out = mutableListOf<Int>()
    val ended = runBlocking { val e = withTimeoutOrNull(3_000L) { body(out); true }; e }   // through a val: repro 15
    if (ended == null) out.add(-99)
    return "$out calls=$calls"
}

fun main() {
    val ok = "[0, 1, 2] calls=3"
    check("control: no try", ok) { drive { out -> repeat(3) { out.add(next()) } } }
    check("control: try outside the loop", ok) { drive { out -> try { repeat(3) { out.add(next()) } } finally { } } }
    check("control: call moved to a function with the try", ok) { drive { out -> repeat(3) { out.add(guarded()) } } }
    check("control: never suspends", ok) { drive { out -> for (i in 0 until 3) try { out.add(nextNoSuspend()) } catch (_: Throwable) { } } }
    check("try/catch in for", ok) { drive { out -> for (i in 0 until 3) try { out.add(next()) } catch (_: Throwable) { } } }
    check("try/catch in while", ok) { drive { out -> while (out.size < 3) try { out.add(next()) } catch (_: Throwable) { } } }
    check("try/finally in for", ok) { drive { out -> for (i in 0 until 3) try { out.add(next()) } finally { } } }
    check("try/catch in repeat", ok) { drive { out -> repeat(3) { try { out.add(next()) } catch (_: Throwable) { } } } }
    check("suspendCoroutine in try", ok) { drive { out -> for (i in 0 until 3) try { out.add(nextRaw()) } catch (_: Throwable) { } } }
    check("runCatching", ok) { drive { out -> repeat(3) { runCatching { next() }.onSuccess { out.add(it) } } } }
    check("Mutex.withLock", ok) { val m = Mutex(); drive { out -> repeat(3) { m.withLock { out.add(next()) } } } }
    check("two calls in one try", "[0, 1, 2, 3] calls=4") { drive { out -> for (i in 0 until 2) try { out.add(next()); out.add(next()) } catch (_: Throwable) { } } }
    check("suspend call after the try", "[0, 1, 2, 3] calls=4") { drive { out -> for (i in 0 until 2) { try { out.add(next()) } catch (_: Throwable) { }; out.add(next()) } } }
    check("named suspend fun", ok) { drive { out -> loop(out) } }
    finish()
}

private suspend fun guarded(): Int = try { next() } catch (_: Throwable) { -1 }
private suspend fun loop(out: MutableList<Int>) { for (i in 0 until 3) try { out.add(next()) } catch (_: Throwable) { } }
