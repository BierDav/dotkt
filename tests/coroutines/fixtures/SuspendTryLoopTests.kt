// Entering a protected region again must evaluate its suspend calls again, whether the previous evaluation returned
// synchronously, resumed, or threw. Every shape runs with a callee that completes synchronously and one that suspends.
// Loops are bounded, so that a call which is not evaluated again fails its assertion instead of looping forever.
import NUnit.Framework.TestAttribute
import NUnit.Framework.Legacy.ClassicAssert.AreEqual as assertEquals
import System.OperationCanceledException
import System.Threading.CancellationToken
import System.Threading.Tasks.Task
import dotkt.support.SuspendOperandCrossModuleBox
import dotkt.support.blockOn
import dotkt.support.suspendOperandCrossModuleAdd
import dotkt.support.suspendOperandCrossModuleFirst
import dotkt.support.suspendOperandCrossModuleRelay
import kotlin.coroutines.cancellation.CancellationException
import kotlin.coroutines.intrinsics.suspendCoroutineUninterceptedOrReturn
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

private class TryLoopSource(private val suspends: Boolean) {
    var calls = 0

    suspend fun next(): Int {
        val call = calls++
        if (suspends) Task.Delay(1).await()
        return call
    }

    // Odd calls fail, before or after the suspension.
    suspend fun nextOrFail(failFirst: Boolean = false): Int {
        val call = calls++
        if (failFirst && call % 2 == 1) throw IllegalStateException("$call")
        if (suspends) Task.Delay(1).await()
        if (call % 2 == 1) throw IllegalStateException("$call")
        return call
    }

    suspend fun <T> select(values: List<T>): T = values[next()]
}

private fun forBothCallees(expected: String, body: suspend (TryLoopSource, MutableList<Any?>) -> Unit) {
    for (suspends in listOf(false, true)) {
        val source = TryLoopSource(suspends)
        val out = mutableListOf<Any?>()
        blockOn { body(source, out) }
        assertEquals(expected, out.joinToString(",") + " calls=" + source.calls, "suspends=$suspends")
    }
}

private suspend fun tryLoopNamed(source: TryLoopSource, out: MutableList<Any?>) {
    for (index in 0 until 3) {
        try { out.add(source.next()) } catch (_: IllegalStateException) { out.add("caught") }
    }
}

private suspend fun tryLoopReturn(source: TryLoopSource, out: MutableList<Any?>): Int {
    for (attempt in 0 until 5) {
        try {
            val value = source.next()
            if (value == 0) continue
            if (value == 2) return value * 10
            out.add(value)
        } finally {
            out.add("f")
        }
    }
    return -1
}

private suspend fun <T> tryLoopGeneric(source: TryLoopSource, values: List<T>): List<T> {
    val out = mutableListOf<T>()
    for (index in values.indices) {
        try { out.add(source.select(values)) } finally { }
    }
    return out
}

private class TryLoopResource(private val out: MutableList<Any?>) : AutoCloseable {
    override fun close() { out.add("closed") }
}

private class TryLoopLock(private val source: TryLoopSource, private val out: MutableList<Any?>) {
    private var held = false

    suspend fun lock() {
        source.next()
        check(!held)
        held = true
    }

    fun unlock() {
        held = false
        out.add("unlocked")
    }
}

private suspend inline fun <T> TryLoopLock.withLock(action: () -> T): T {
    lock()
    return try { action() } finally { unlock() }
}

class SuspendTryLoopTests {
    @TestAttribute
    fun everyLoopFormCallsAgain() {
        val expected = "0,1,2 calls=3"
        forBothCallees(expected) { source, out -> tryLoopNamed(source, out) }
        forBothCallees(expected) { source, out ->
            for (index in 0 until 3) try { out.add(source.next()) } finally { }
        }
        forBothCallees(expected) { source, out ->
            for (item in listOf("a", "b", "c")) try { out.add(source.next()) } catch (_: IllegalStateException) { }
        }
        forBothCallees(expected) { source, out ->
            for (item in intArrayOf(7, 8, 9)) try { out.add(source.next()) } catch (_: IllegalStateException) { }
        }
        forBothCallees(expected) { source, out ->
            while (out.size < 3) try { out.add(source.next()) } catch (_: IllegalStateException) { }
        }
        forBothCallees(expected) { source, out ->
            do { try { out.add(source.next()) } catch (_: IllegalStateException) { } } while (out.size < 3)
        }
        forBothCallees(expected) { source, out ->
            repeat(3) { try { out.add(source.next()) } catch (_: IllegalStateException) { } }
        }
    }

    @TestAttribute
    fun nestedLoopsAndTriesCallAgain() {
        forBothCallees("0,1,i,2,3,i,o,4,5,i,6,7,i,o calls=8") { source, out ->
            for (outer in 0 until 2) {
                try {
                    for (inner in 0 until 2) {
                        try { out.add(source.next()); out.add(source.next()) } finally { out.add("i") }
                    }
                } finally { out.add("o") }
            }
        }
        // The outer region also suspends on its own, before and after the inner one.
        forBothCallees("0,1,2,3,4,5 calls=6") { source, out ->
            repeat(2) {
                try {
                    out.add(source.next())
                    try { out.add(source.next()) } catch (_: IllegalStateException) { }
                    out.add(source.next())
                } catch (_: IllegalStateException) { }
            }
        }
    }

    @TestAttribute
    fun failedCallIsRetried() {
        // The callee fails before it returns to the caller, so the call has no resume of its own.
        for (failFirst in listOf(true, false)) {
            forBothCallees("0,e1,2,e3 calls=4") { source, out ->
                for (attempt in 0 until 4) {
                    try { out.add(source.nextOrFail(failFirst)) } catch (failure: IllegalStateException) { out.add("e" + failure.message) }
                }
            }
            // The failure leaves the inner region and is handled by the outer one.
            forBothCallees("0,f,f,e1,2,f,f,e3 calls=4") { source, out ->
                for (attempt in 0 until 4) {
                    try {
                        try { out.add(source.nextOrFail(failFirst)) } finally { out.add("f") }
                    } catch (failure: IllegalStateException) { out.add("e" + failure.message) }
                }
            }
        }
    }

    @TestAttribute
    fun suspendingHandlersAndCleanupsCallAgain() {
        forBothCallees("0,f1,2,f3 calls=4") { source, out ->
            repeat(2) { try { out.add(source.next()) } finally { out.add("f" + source.next()) } }
        }
        forBothCallees("0,c1,2,f3,4,c5,6,f7 calls=8") { source, out ->
            repeat(2) {
                try {
                    out.add(source.next())
                    throw IllegalStateException("body")
                } catch (_: IllegalStateException) {
                    out.add("c" + source.next())
                    try { out.add(source.next()) } catch (_: IllegalStateException) { }
                } finally {
                    out.add("f" + source.next())
                }
            }
        }
    }

    @TestAttribute
    fun jumpsOutOfTheRegionCallAgain() {
        forBothCallees("f,1,f,f,20 calls=3") { source, out -> out.add(tryLoopReturn(source, out)) }
        forBothCallees("f,1,f,f,3,f,4,f,5,f calls=6") { source, out ->
            outer@ for (outer in 0 until 2) {
                for (attempt in 0 until 5) {
                    try {
                        val value = source.next()
                        if (value == 0) continue
                        if (value == 2) continue@outer
                        out.add(value)
                        if (value == 5) break@outer
                    } finally { out.add("f") }
                }
            }
        }
    }

    @TestAttribute
    fun runCatchingCallsAgain() {
        forBothCallees("0,e1,2,e3 calls=4") { source, out ->
            repeat(4) {
                runCatching { source.nextOrFail() }.onSuccess { out.add(it) }.onFailure { out.add("e" + it.message) }
            }
        }
    }

    @TestAttribute
    fun genericAndValueResultsAreNotReused() {
        for (suspends in listOf(false, true)) {
            assertEquals(listOf("a", "b"), blockOn { tryLoopGeneric(TryLoopSource(suspends), listOf("a", "b")) })
            assertEquals(listOf(1.5, 2.5), blockOn { tryLoopGeneric(TryLoopSource(suspends), listOf(1.5, 2.5)) })
            assertEquals(listOf(1L, null, 3L), blockOn { tryLoopGeneric(TryLoopSource(suspends), listOf(1L, null, 3L)) })
        }
        forBothCallees("6 calls=3") { source, out ->
            var sum = 0L
            for (index in 0 until 3) sum += try { source.select(listOf(1L, 2L, 3L)) } catch (_: IllegalStateException) { 100L }
            out.add(sum)
        }
    }

    @TestAttribute
    fun awaitAndContinuationIntrinsicsRunAgain() {
        blockOn {
            val out = mutableListOf<Int>()
            var calls = 0
            for (index in 0 until 3) try {
                val call = calls++
                out.add(Task.Delay(1).ContinueWith<Int> { call }.await())
                out.add(Task.FromResult(10 + call).await())
            } catch (_: IllegalStateException) { }
            assertEquals(listOf(0, 10, 1, 11, 2, 12), out)
        }
        blockOn {
            val out = mutableListOf<Int>()
            var calls = 0
            for (index in 0 until 3) try {
                out.add(suspendCoroutine { it.resume(calls++) })
                out.add(suspendCoroutineUninterceptedOrReturn { calls++ })
            } catch (_: IllegalStateException) { }
            assertEquals(listOf(0, 1, 2, 3, 4, 5), out)
        }
    }

    @TestAttribute
    fun cancellationLeavesTheLoopOnce() {
        forBothCallees("0,f,f,cancelled calls=2") { source, out ->
            try {
                for (attempt in 0 until 5) {
                    try {
                        val value = source.next()
                        if (value == 1) throw CancellationException("stop")
                        out.add(value)
                    } catch (_: IllegalArgumentException) {
                        out.add("wrong")
                    } finally { out.add("f") }
                }
            } catch (_: CancellationException) { out.add("cancelled") }
        }
        blockOn {
            var cancelled = 0
            for (index in 0 until 3) {
                try { Task.Delay(1000, CancellationToken(true)).await() } catch (_: OperationCanceledException) { cancelled++ }
            }
            assertEquals(3, cancelled)
        }
    }

    @TestAttribute
    fun sequenceBuildersYieldAgain() {
        val out = mutableListOf<Any?>()
        val numbers = sequence {
            for (index in 0 until 3) {
                try { yield(index) } finally { out.add("f") }
            }
            for (index in 3 until 5) {
                try { yield(index); yieldAll(listOf(index * 10, index * 11)) } finally { out.add("f") }
            }
        }
        for (number in numbers) out.add(number)
        assertEquals("0,f,1,f,2,f,3,30,33,f,4,40,44,f", out.joinToString(","))

        val values = iterator {
            for (index in 0 until 3) {
                try {
                    yield(index)
                    if (index == 1) throw IllegalStateException("stop")
                } catch (_: IllegalStateException) { yield(-1) }
            }
        }
        assertEquals("0,1,-1,2", values.asSequence().joinToString(","))
    }

    @TestAttribute
    fun resourceAndLockHelpersCallAgain() {
        forBothCallees("closed,0,closed,1,closed,2 calls=3") { source, out ->
            repeat(3) { out.add(TryLoopResource(out).use { source.next() }) }
        }
        // Each round calls once to take the lock and once while it is held.
        forBothCallees("unlocked,1,unlocked,3,unlocked,5 calls=6") { source, out ->
            val lock = TryLoopLock(source, out)
            repeat(3) { out.add(lock.withLock { source.next() }) }
        }
    }

    @TestAttribute
    fun calleeFromAnotherAssemblyCallsAgain() {
        blockOn {
            val out = mutableListOf<Any?>()
            val box = SuspendOperandCrossModuleBox(100)
            for (index in 0 until 3) try { out.add(suspendOperandCrossModuleRelay(index)) } finally { }
            for (index in 0 until 3) try { out.add(suspendOperandCrossModuleAdd(index, 10)) } finally { }
            for (index in 0 until 3) try { out.add(suspendOperandCrossModuleFirst("s$index", 0)) } finally { }
            for (index in 0 until 3) try { out.add(box.add(index, 20)) } finally { }
            for (index in 0 until 3) try { out.add(box.first(index.toLong(), 0)) } finally { }
            assertEquals("0,1,2,10,11,12,s0,s1,s2,120,121,122,0,1,2", out.joinToString(","))
        }
    }
}
