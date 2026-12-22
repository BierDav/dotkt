import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlin.coroutines.*

// Control for 61: the operators of kotlinx.coroutines are inline functions with a crossinline suspend lambda too, and are right.
class Store<A>(private val a: A, private val items: Flow<A>) {
    fun numbers(from: Flow<Int>): Flow<Int> = from.map { it + 1 }
    fun texts(from: Flow<Int>): Flow<String> = from.map { "$a $it" }
    fun wrapped(): Flow<Pair<A, Int>> = items.map { it to 1 }
    fun lengths(): Flow<Int> = items.map { it.toString().length }
    fun large(from: Flow<Int>): Flow<Int> = from.filter { it > 1 }
    fun some(from: Flow<Int>): Flow<String> = from.mapNotNull { if (it > 1) "$a $it" else null }
    fun transformed(from: Flow<Int>): Flow<String> = from.transform { emit("$a $it") }
    fun <C> generic(from: Flow<C>): Flow<Pair<A, C>> = from.map { a to it }
    fun combined(from: Flow<Int>): Flow<String> = combine(items, from) { x, y -> "$x $y" }
    suspend fun mapFirst(from: Flow<Int>): String = "" + from.map { a to it }.first()
    suspend fun callback(n: Int): String = "" + suspendCancellableCoroutine { it.resume(n) }
    suspend fun callback2(n: Int): String = "" + suspendCoroutine { it.resume(n) }
    suspend fun collected(from: Flow<Int>): Int { var sum = 0; from.collect { sum += it }; return sum }
}

fun main() {
    val store = Store("a", flowOf("a", "b")); val n = flowOf(1, 2)
    check("map, Int to Int", listOf(2, 3)) { runBlocking { store.numbers(n).toList() } }
    check("map, Int to String", listOf("a 1", "a 2")) { runBlocking { store.texts(n).toList() } }
    check("map, A to Pair", listOf("a" to 1, "b" to 1)) { runBlocking { store.wrapped().toList() } }
    check("map, A to Int", listOf(1, 1)) { runBlocking { store.lengths().toList() } }
    check("filter", listOf(2)) { runBlocking { store.large(n).toList() } }
    check("mapNotNull", listOf("a 2")) { runBlocking { store.some(n).toList() } }
    check("transform", listOf("a 1", "a 2")) { runBlocking { store.transformed(n).toList() } }
    check("map in a generic member", listOf("a" to 1, "a" to 2)) { runBlocking { store.generic(n).toList() } }
    check("combine", "b 2") { runBlocking { store.combined(n).last() } }
    check("map and first in a suspend function", "(a, 1)") { runBlocking { store.mapFirst(n) } }
    check("suspendCancellableCoroutine", "3") { runBlocking { store.callback(3) } }
    check("suspendCoroutine", "3") { runBlocking { store.callback2(3) } }
    check("collect", 3) { runBlocking { store.collected(n) } }
    finish()
}
