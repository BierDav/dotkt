// 0.9.37: the same bug through a captured Int in a closure of a suspend function (ktor ByteChannel.awaitContent).
import kotlinx.coroutines.*

class Channel {
    private var flushed = 0
    private val buffered: Long get() = 2L
    private inline fun countWhile(shouldSleep: () -> Boolean): Int { var n = 0; while (shouldSleep()) { n++; flushed++ }; return n }
    private fun countWhileValue(shouldSleep: () -> Boolean): Int { var n = 0; while (shouldSleep()) { n++; flushed++ }; return n }
    suspend fun inlined(min: Int): Int { yield(); return countWhile { flushed + buffered < min } }
    suspend fun closure(min: Int): Int { yield(); return countWhileValue { flushed + buffered < min } }
}

fun main() {
    check("captured Int, inline lambda", 3) { runBlocking { Channel().inlined(5) } }
    check("captured Int, closure", 3) { runBlocking { Channel().closure(5) } }
    finish()
}
