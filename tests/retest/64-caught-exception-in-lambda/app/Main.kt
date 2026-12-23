import kotlin.coroutines.*

// In a suspend function: a lambda in a catch block reads the caught exception, and the catch block makes a suspend call. Build error:
// 'local' references undeclared local. `within` stands for withContext.
fun <T> start(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}
suspend fun <T> within(block: suspend () -> T): T = block()

suspend fun message(): String = try { error("x") } catch (e: Exception) { within { "" + e.message } }
suspend fun ordinaryLambda(): String = try { error("x") } catch (e: Exception) { val text = { "" + e.message }; within { text() } }

suspend fun viaVal(): String = try { error("x") } catch (e: Exception) { val c = e; within { "" + c.message } }
suspend fun notInLambda(): String = try { error("x") } catch (e: Exception) { "" + e.message + within { "a" } }
fun inSuspendLambda(): String = start { try { error("x") } catch (e: Exception) { within { "" + e.message } } }

fun main() {
    check("catch (e) { within { e.message } }", "x") { start { message() } }
    check("an ordinary lambda, and a suspend call", "x") { start { ordinaryLambda() } }
    check("control: val c = e", "x") { start { viaVal() } }
    check("control: not in a lambda", "xa") { start { notInLambda() } }
    check("control: try in a suspend lambda", "x") { inSuspendLambda() }
    finish()
}
