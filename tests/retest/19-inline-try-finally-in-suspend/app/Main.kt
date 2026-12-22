import kotlin.coroutines.*

// An inline function that returns from inside try/finally, inlined into a suspend lambda.
private fun <T> runSuspend(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}

private suspend fun one(): Int = 1
private inline fun <T> guarded(block: () -> T): T { try { return block() } finally { } }
private inline fun <T> guardedExpression(block: () -> T): T = try { block() } finally { }

private fun inLambda(): String { val r = runSuspend { guarded { one() } }; return "$r" }
private fun inLambdaNoSuspension(): String { val r = runSuspend { guarded { 1 } }; return "$r" }
private fun inLambdaViaVal(): String { val r = runSuspend { val v = guarded { one() }; v }; return "$r" }
private fun inLambdaExpression(): String { val r = runSuspend { guardedExpression { one() } }; return "$r" }
private fun inLambdaDiscarded(): String { runSuspend { guarded { one() }; Unit }; return "1" }
private suspend fun named(): Int = guarded { one() }
private fun inNamed(): String { val r = runSuspend { named() }; return "$r" }
private fun notSuspend(): String { val f = { guarded { 1 } }; return "${f()}" }

fun main() {
    check("suspend lambda", "1") { inLambda() }
    check("suspend lambda, block does not suspend", "1") { inLambdaNoSuspension() }
    check("suspend lambda, through a val", "1") { inLambdaViaVal() }
    check("suspend lambda, result discarded", "1") { inLambdaDiscarded() }
    check("named suspend function", "1") { inNamed() }
    check("control: try as expression", "1") { inLambdaExpression() }
    check("control: ordinary lambda", "1") { notSuspend() }
    finish()
}
