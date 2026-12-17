// Stdlib-only coroutines on the .NET 8 runtime: sequence {} generators, suspend functions with
// suspendCoroutine/startCoroutine, and a tiny run loop that resumes continuations from a queue.
import kotlin.coroutines.*

val queue = ArrayDeque<() -> Unit>()

suspend fun yieldToLoop(): Unit = suspendCoroutine { cont -> queue.addLast { cont.resume(Unit) } }

suspend fun worker(name: String, steps: Int, log: MutableList<String>): Int {
    var total = 0
    for (i in 1..steps) {
        log.add("$name$i")
        total += i
        yieldToLoop()
    }
    return total
}

fun launch(block: suspend () -> Int, onDone: (Int) -> Unit) {
    block.startCoroutine(Continuation(EmptyCoroutineContext) { r -> onDone(r.getOrThrow()) })
}

fun main() {
    val fib = sequence {
        var a = 0; var b = 1
        while (true) { yield(a); val t = a + b; a = b; b = t }
    }
    val first = fib.take(10).toList()
    println("fib=$first")
    check(first == listOf(0, 1, 1, 2, 3, 5, 8, 13, 21, 34))

    val log = mutableListOf<String>()
    val results = mutableListOf<Int>()
    launch({ worker("a", 3, log) }) { results.add(it) }
    launch({ worker("b", 2, log) }) { results.add(it) }
    while (queue.isNotEmpty()) queue.removeFirst()()
    println("log=$log results=$results")
    check(log == listOf("a1", "b1", "a2", "b2", "a3"))
    check(results == listOf(3, 6))
    println("OK coroutines on .NET ${System.Environment.Version}")
}
