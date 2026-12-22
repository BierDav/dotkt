import kotlin.coroutines.*
import kotlinx.coroutines.*

// ktor ByteChannel.sleepWhile/trySuspend/resumeSlot in the upstream shape, with only suspendCancellableCoroutine moved
// to a helper (09a) and lambdas for Slot::Read (09c). 0.9.37 ilemit: "unresolved CIR type generic parameter at index 1".
class Ref<T>(var value: T) {
    fun compareAndSet(expect: T, update: T): Boolean = if (value === expect) { value = update; true } else false
}

class Channel {
    private val suspensionSlot = Ref<Slot>(Slot.Empty)
    private var size = 0L

    suspend fun awaitContent(min: Long): Long { sleepWhile({ Slot.Read(it) }) { size++ < min }; return size }
    suspend fun flush(min: Long): Long { sleepWhile({ Slot.Write(it) }) { size++ < min }; return size }

    private suspend fun suspendCancellable(block: (CancellableContinuation<Unit>) -> Unit) { suspendCancellableCoroutine(block) }

    private suspend inline fun <reified TaskType : Slot.Task> sleepWhile(
        crossinline createTask: (Continuation<Unit>) -> TaskType,
        crossinline shouldSleep: () -> Boolean
    ) {
        while (shouldSleep()) {
            suspendCancellable { continuation -> trySuspend<TaskType>(createTask(continuation), shouldSleep) }
        }
    }

    private inline fun <reified Expected : Slot.Task> resumeSlot() {
        val current = suspensionSlot.value
        if (current is Expected && suspensionSlot.compareAndSet(current, Slot.Empty)) current.resume()
    }

    private inline fun <reified TaskType : Slot.Task> trySuspend(slot: TaskType, crossinline shouldSleep: () -> Boolean) {
        val previous = suspensionSlot.value
        if (previous !is Slot.Closed) {
            if (!suspensionSlot.compareAndSet(previous, slot)) { slot.resume(); return }
        }
        when (previous) {
            is TaskType -> previous.resume(IllegalStateException(slot.taskName()))
            is Slot.Task -> previous.resume()
            is Slot.Closed -> { slot.resume(previous.cause); return }
            Slot.Empty -> {}
        }
        if (!shouldSleep()) resumeSlot<TaskType>() else resumeSlot<Slot.Task>()
    }

    private sealed interface Slot {
        data object Empty : Slot
        data class Closed(val cause: Throwable?) : Slot
        sealed interface Task : Slot {
            val continuation: Continuation<Unit>
            fun taskName(): String
            fun resume() = continuation.resumeWith(Result.success(Unit))
            fun resume(throwable: Throwable? = null) =
                continuation.resumeWith(throwable?.let { Result.failure(it) } ?: Result.success(Unit))
        }
        class Read(override val continuation: Continuation<Unit>) : Task { override fun taskName() = "read" }
        class Write(override val continuation: Continuation<Unit>) : Task { override fun taskName() = "write" }
    }
}

fun main() {
    check("awaitContent", 5L) { runBlocking { Channel().awaitContent(3L) } }
    check("flush", 5L) { runBlocking { Channel().flush(3L) } }
    finish()
}
