// A nullable number from `x?.genericCall()`. Wrong when x is a parameter or a local val (`direct`, `typedVal`), and for any
// other x when it is the result of an inlined lambda (`inlined`, and `size`, which is like Mutex.withLock).
// A random number, 0 or null instead of the value; `size` gives InvalidProgramException on x64.
import kotlin.coroutines.*

fun <T> runSuspend(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}

suspend fun pause() {}

suspend inline fun <T> locked(action: () -> T): T {
    pause()
    return try { action() } finally { }
}

val index = mapOf("v" to mapOf("a" to 5L))

suspend fun size(v: String, n: String): Long? = locked { index[v]?.get(n) }

suspend fun viaVal(v: String, n: String): Long? = locked { val r: Long? = index[v]?.get(n); r }

fun direct(m: Map<String, Long>?): Long? = m?.get("a")

fun typedVal(m: Map<String, Long>?): Long? { val r: Long? = m?.get("a"); return r }

fun workaround(m: Map<String, Long>?): Long? = if (m == null) null else m["a"]

val sizes: Map<String, Long>? = mapOf("a" to 5L)

fun inlined(): Long? = run { sizes?.get("a") }

fun main() {
    check("parameter", 5L) { direct(mapOf("a" to 5L)) }
    check("parameter, through a typed val", 5L) { typedVal(mapOf("a" to 5L)) }
    check("property, result of an inlined lambda", 5L) { inlined() }
    check("control: if instead of ?.", 5L) { workaround(mapOf("a" to 5L)) }
    check("value", 5L) { runSuspend { size("v", "a") } }
    check("null", null) { runSuspend { size("w", "a") } }
    check("control: not a parameter or val, through a val", 5L) { runSuspend { viaVal("v", "a") } }
    finish()
}
