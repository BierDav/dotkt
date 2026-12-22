// A local function that writes a captured `var` loses the write when an argument contains a suspend call. Before the suspension the
// arguments are copied into fields; so is the variable, and the function then changes the copy.
import kotlin.coroutines.*

var pending: (() -> Unit)? = null
suspend fun ready(text: String): String = text
suspend fun later(text: String): String { suspendCoroutine<Unit> { c -> pending = { c.resume(Unit) } }; return text }

fun <T> run(block: suspend () -> T): Any? {
    var result: Any? = "not finished"
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it.getOrThrow() })
    while (pending != null) { val next = pending!!; pending = null; next() }
    return result
}

suspend fun direct(): Int { var n = 0; fun add(text: String) { n++ }; add(ready("a")); return n }
suspend fun suspended(): Int { var n = 0; fun add(text: String) { n++ }; add(later("a")); return n }
suspend fun secondArgument(): Int { var n = 0; fun add(a: String, b: String) { n++ }; add("x", ready("a")); return n }
suspend fun template(): Int { var n = 0; fun add(text: String) { n++ }; add("a ${ready("b")}"); return n }
suspend fun receiver(): Int { var n = 0; fun String.add() { n++ }; ready("a").add(); return n }
suspend fun loop(): Int { var n = 0; fun add(text: String) { n++ }; for (i in 1..3) add(ready("a")); return n }

suspend fun throughAnother(): Int { var n = 0; fun inner() { n++ }; fun add(text: String) { inner() }; add(ready("a")); return n }
suspend fun functionValue(f: suspend () -> String): Int { var n = 0; fun add(text: String) { n++ }; add(f()); return n }

suspend fun named(): Int { var n = 0; fun add(a: String, b: String) { n++ }; add(b = ready("a"), a = "x"); return n }
suspend fun inVal(): Int { var n = 0; fun add(text: String) { n++ }; val a = ready("a"); add(a); return n }
suspend fun lambda(): Int { var n = 0; val add = { text: String -> n++; Unit }; add(ready("a")); return n }
suspend fun reads(): Int { var n = 0; fun get(text: String): Int { return n }; return get(ready("a").also { n = 7 }) }
suspend fun suspendFunction(): Int { var n = 0; suspend fun add(text: String) { ready(text); n++ }; add(ready("a")); return n }
suspend fun alsoInLambda(): Int { var n = 0; fun add(text: String) { n++ }; val other = { n++ }; add(ready("a")); other(); return n }

fun main() {
    check("suspend call that returns directly", 1) { run { direct() } }
    check("suspend call that suspends", 1) { run { suspended() } }
    check("second argument", 1) { run { secondArgument() } }
    check("string template", 1) { run { template() } }
    check("receiver", 1) { run { receiver() } }
    check("loop", 3) { run { loop() } }
    check("suspend lambda", 1) { run { var n = 0; fun add(text: String) { n++ }; add(ready("a")); n } }
    check("write through another local function", 1) { run { throughAnother() } }
    check("call of a suspend function value", 1) { run { functionValue { ready("a") } } }
    check("control: named arguments, suspend call first", 1) { run { named() } }
    check("control: argument in a val", 1) { run { inVal() } }
    check("control: lambda", 1) { run { lambda() } }
    check("control: only reads", 7) { run { reads() } }
    check("control: local suspend function", 1) { run { suspendFunction() } }
    check("control: a lambda captures it too", 2) { run { alsoInLambda() } }
    finish()
}
