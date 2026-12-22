// Uses every rebuilt library in one program. The Mutex rounds look for a `finally` in the coroutines library that is
// skipped or runs twice when another thread resumes the coroutine: the lock stays locked, or two coroutines hold it.
import androidx.collection.mutableIntListOf
import androidx.compose.runtime.AbstractApplier
import androidx.compose.runtime.BroadcastFrameClock
import androidx.compose.runtime.Composition
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Recomposer
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlin.clr.stackBuffer
import kotlinx.atomicfu.atomic
import kotlinx.coroutines.*
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class Item(val name: String, val size: Long? = null)

class NoNodes : AbstractApplier<Unit>(Unit) {
    override fun insertTopDown(index: Int, instance: Unit) {}
    override fun insertBottomUp(index: Int, instance: Unit) {}
    override fun remove(index: Int, count: Int) {}
    override fun move(from: Int, to: Int, count: Int) {}
    override fun onClear() {}
}

val lock = Mutex()
val sizes = mutableMapOf("v" to mutableMapOf("a" to 5L))
suspend fun size(volume: String, name: String): Long? = lock.withLock { sizes[volume]?.get(name) }

suspend fun lastOpened(own: List<Int>, opened: List<Int>, value: Int): Int { yield(); return own[opened.count { it == value } - 1] }
fun sum(first: Int, second: Int): Int = first + second
suspend fun stackOperands(value: Int): Int {
    yield()
    return sum(value, stackBuffer<Int, Int>(1) { it[0] = value; it[0] }) +
        sum(value, stackBuffer<Int, Int>(1) { it[0] = if (value < 0) throw IllegalArgumentException() else value; it[0] })
}

fun libraries() {
    // Shapes that a build refused or miscompiled before: an operand with a condition or an early exit in it.
    val own = listOf(1, 2)
    check(own[own.count { it == 1 }] == 2)
    check(runBlocking { lastOpened(own, listOf(5, 5, 6), 5) } == 2)
    check(runBlocking { stackOperands(3) } == 12)

    val item = Item("a", 5L)
    check(Json.decodeFromString<Item>(Json.encodeToString(item)) == item)
    check(mutableIntListOf(1, 2, 3).sumOf { it } == 6)
    check(runBlocking { size("v", "a") } == 5L && runBlocking { size("w", "a") } == null)

    val seen = mutableListOf<Int>()
    runBlocking {
        val clock = BroadcastFrameClock()
        withContext(clock) {
            val recomposer = Recomposer(coroutineContext)
            val running = launch { recomposer.runRecomposeAndApplyChanges() }
            val composition = Composition(NoNodes(), recomposer)
            composition.setContent {
                var count by remember { mutableStateOf(0) }
                seen.add(count)
                LaunchedEffect(Unit) { count = 1 }
            }
            withTimeout(10000) { while (seen.last() != 1) { yield(); clock.sendFrame(0L); androidx.compose.runtime.snapshots.Snapshot.sendApplyNotifications() } }
            composition.dispose()
            recomposer.cancel()
            running.join()
        }
    }
    check(seen == listOf(0, 1)) { "composed $seen" }
    println("PASS libraries")
}

fun androidx.collection.IntList.sumOf(value: (Int) -> Int): Int { var sum = 0; forEach { sum += value(it) }; return sum }

suspend fun contended(mutex: Mutex, inside: kotlinx.atomicfu.AtomicInt, overlaps: kotlinx.atomicfu.AtomicInt, turn: Int) {
    mutex.withLock {
        if (inside.incrementAndGet() != 1) overlaps.incrementAndGet()
        if (turn % 2 == 0) withContext(Dispatchers.Default) { yield() } else yield()
        inside.decrementAndGet()
    }
}

fun mutex(seconds: Int): Boolean {
    val started = atomic(0)
    val finished = atomic(0)
    val inside = atomic(0)
    val overlaps = atomic(0)
    var problem = ""
    var rounds = 0
    val stop = System.DateTime.UtcNow.AddSeconds(seconds.toDouble())
    while (problem == "" && System.DateTime.UtcNow < stop) {
        rounds++
        val mutex = Mutex()
        val completed = runBlocking {
            withTimeoutOrNull(15000) {
                coroutineScope {
                    repeat(40) {
                        launch(Dispatchers.Default) {
                            repeat(10) { turn ->
                                started.incrementAndGet()
                                try { contended(mutex, inside, overlaps, turn) } finally { finished.incrementAndGet() }
                            }
                        }
                    }
                }
                val cancelled = List(40) { launch(Dispatchers.Default) { while (true) { mutex.withLock { yield() }; delay(1) } } }
                delay(3)
                cancelled.forEach { it.cancel() }
                cancelled.joinAll()
                true
            }
        }
        if (completed == null) problem = "hang"
        else if (mutex.isLocked) problem = "left locked"
        else if (overlaps.value != 0) problem = "held twice"
        else if (started.value != finished.value) problem = "finally ran ${finished.value} times for ${started.value}"
    }
    println((if (problem == "") "PASS" else "FAIL") + " mutex: $rounds rounds $problem")
    return problem == ""
}

fun main(args: Array<String>) {
    libraries()
    if (!mutex(args[0].toInt())) System.Environment.Exit(1)
}
