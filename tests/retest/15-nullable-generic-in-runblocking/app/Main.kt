// runBlocking whose lambda ends in a call of a generic suspend function returning T?, for example withTimeoutOrNull:
// the result is cast to the return type of the ENCLOSING function (InvalidCastException Int32 -> String).
import kotlinx.coroutines.*
private suspend fun <T> genericOrNull(block: suspend () -> T): T? = block()
private suspend fun <T> generic(block: suspend () -> T): T = block()
private suspend fun plainInt(): Int { delay(1); return 1 }
private fun a1(): String { runBlocking { withTimeoutOrNull(3_000L) { 1 } }; return "x" }
private fun a2(): String { runBlocking { withTimeout(3_000L) { 1 } }; return "x" }
private fun a3(): String { runBlocking { genericOrNull { 1 } }; return "x" }
private fun a4(): String { runBlocking { generic { 1 } }; return "x" }
private fun a5(): String { runBlocking { plainInt() }; return "x" }
private fun a6(): String { runBlocking { val r = withTimeoutOrNull(3_000L) { 1 }; r }; return "x" }
private fun a7(): String { runBlocking { coroutineScope { 1 } }; return "x" }
private fun a8(): String { runBlocking { withContext(Dispatchers.Default) { 1 } }; return "x" }
private fun a9(): Long { runBlocking { withTimeoutOrNull(3_000L) { 1 } }; return 7L }
private fun b1() { runBlocking { withTimeoutOrNull(3_000L) { 1 } } }
private fun b2(): Int? = runBlocking { withTimeoutOrNull(3_000L) { 1 } }
fun main() {
    check("withTimeoutOrNull", "x") { a1() }
    check("withTimeout", "x") { a2() }
    check("own generic, T?", "x") { a3() }
    check("own generic, T", "x") { a4() }
    check("not generic", "x") { a5() }
    check("through a val", "x") { a6() }
    check("coroutineScope", "x") { a7() }
    check("withContext", "x") { a8() }
    check("enclosing returns Long", 7L) { a9() }
    check("enclosing returns Unit", Unit) { b1() }
    check("result returned", 1) { b2() }
    finish()
}
