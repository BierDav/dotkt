// A suspend lambda written in the argument of a crossinline parameter that the inline function calls inside an object: build error.
import kotlin.coroutines.*
interface Handle { fun close() }
private val log = ArrayList<String>()
fun later(f: suspend () -> Unit) { f.startCoroutine(Continuation(EmptyCoroutineContext) { it.getOrThrow() }) }
inline fun handle(crossinline f: () -> Unit): Handle = object : Handle { override fun close() { f() } }

fun inside(s: String): Handle = handle { later { log.add(s) } }
fun before(s: String): Handle { val job: suspend () -> Unit = { log.add(s) }; return handle { later(job) } }
fun plain(s: String): Handle = handle { listOf(s).forEach { log.add(it) } }

fun main() {
    check("suspend lambda in the argument", listOf("a")) { log.clear(); inside("a").close(); log.toList() }
    check("control: made before the call", listOf("b")) { log.clear(); before("b").close(); log.toList() }
    check("control: a plain lambda in the argument", listOf("c")) { log.clear(); plain("c").close(); log.toList() }
    finish()
}
