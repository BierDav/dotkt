import kotlin.coroutines.*
import kotlinx.coroutines.*

// 0.9.37 ilemit: "unresolved CIR type generic parameter at index 1" (ktor ByteChannel.sleepWhile, upstream shape).
interface Task { val continuation: Continuation<Unit> }
class Read(override val continuation: Continuation<Unit>) : Task
class Write(override val continuation: Continuation<Unit>) : Task

class Channel {
    var ready = false
    var slot: Task? = null
    private inline fun <reified Expected : Task> resumeSlot() {
        val current = slot
        if (current is Expected) { slot = null; current.continuation.resume(Unit) }
    }
    private inline fun <reified TaskType : Task> trySuspend(task: TaskType, crossinline shouldSleep: () -> Boolean) {
        slot = task
        ready = true
        if (!shouldSleep()) resumeSlot<TaskType>()
    }
    private suspend inline fun <reified TaskType : Task> sleepWhile(
        crossinline createTask: (Continuation<Unit>) -> TaskType,
        crossinline shouldSleep: () -> Boolean
    ) {
        while (shouldSleep()) {
            suspendCancellableCoroutine { continuation -> trySuspend(createTask(continuation), shouldSleep) }
        }
    }
    suspend fun awaitRead(): Boolean { sleepWhile({ Read(it) }) { !ready }; return slot == null }
    suspend fun awaitWrite(): Boolean { sleepWhile({ Write(it) }) { !ready }; return slot == null }
}

fun main() {
    check("reified inline suspend, Read", true) { runBlocking { Channel().awaitRead() } }
    check("reified inline suspend, Write", true) { runBlocking { Channel().awaitWrite() } }
    finish()
}
