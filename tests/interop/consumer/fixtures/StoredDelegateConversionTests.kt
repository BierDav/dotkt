import NUnit.Framework.TestAttribute
import NUnit.Framework.Legacy.ClassicAssert.AreEqual as assertEquals
import System.Threading.ThreadStart
import System.Threading.SendOrPostCallback
import Delegobj.ArityCb1
import Cbk.Transform
import Cbk.GenericResult
import CbkUnit.NullaryResult
import StoredCallbacks.Legacy
import kotlin.coroutines.*

private fun storedThreadStart(callback: () -> Unit): ThreadStart = ThreadStart(callback)
private fun <F : () -> Unit> boundedThreadStart(callback: F): ThreadStart = ThreadStart(callback)
private val storedPropertyValue: Int get() = 27
private fun <T> storedGenericCallback(callback: (T) -> Unit): ArityCb1<T> = ArityCb1<T>(callback)
private fun <T> storedGenericResult(callback: (T) -> Any?): GenericResult<T> = GenericResult<T>(callback)
private inline fun inlineStoredCallback(noinline callback: () -> Unit) = ThreadStart(callback)
private fun consumeStoredCallback(prefix: Int, callback: ThreadStart) { check(prefix == 1); callback() }

private class SuspendedCallbackSource {
    var reads = 0
    var pending: Continuation<() -> Unit>? = null
    suspend fun next(): () -> Unit = suspendCoroutine { continuation ->
        reads++
        pending = continuation
    }
}

private class StoredCallbackSource(val callback: () -> Unit) {
    var reads = 0
    fun next(): () -> Unit {
        reads++
        return callback
    }
}

class StoredDelegateConversionTests {
    @TestAttribute
    fun inlineAndTryOperandsKeepTheirConversion() {
        var calls = 0
        val callback: () -> Unit = { calls++ }
        ThreadStart(run { callback })()
        inlineStoredCallback(callback)()
        var order = ""
        fun leading(): Int { order += "first"; return 1 }
        consumeStoredCallback(leading(), ThreadStart(try {
            order += ":second"
            callback
        } catch (_: Exception) { callback }))
        assertEquals("first:second", order)
        assertEquals(3, calls)
    }

    @TestAttribute
    fun conversionWaitsForSuspendedOperandAndDoesNotInvokeIt() {
        val source = SuspendedCallbackSource()
        var completed = false
        var failure: Throwable? = null
        var converted: ThreadStart? = null
        val block: suspend () -> Unit = {
            converted = ThreadStart(source.next())
            completed = true
        }
        block.startCoroutine(object : Continuation<Unit> {
            override val context = EmptyCoroutineContext
            override fun resumeWith(result: Result<Unit>) { failure = result.exceptionOrNull() }
        })
        assertEquals(1, source.reads)
        assertEquals(false, completed)
        var calls = 0
        source.pending!!.resume { calls++ }
        failure?.let { throw it }
        assertEquals(true, completed)
        assertEquals(0, calls)
        converted!!()
        assertEquals(1, calls)
        assertEquals(1, source.reads)
    }

    @TestAttribute
    fun storedFunctionReturnValuesKeepTheirRepresentation() {
        val format: (Int) -> String = { "value=$it" }
        assertEquals("value=11", Transform(format)(11))
        val box: (Int) -> Any? = { it + 1 }
        assertEquals(12, storedGenericResult(box)(11))
        val identity: (String) -> Any? = { it }
        assertEquals("text", storedGenericResult(identity)("text"))
        val property = ::storedPropertyValue
        assertEquals(27, NullaryResult(property)())
    }

    @TestAttribute
    fun storedFunctionCreatesNominalDelegateWithoutInvokingIt() {
        var calls = 0
        val callback: () -> Unit = { calls++ }
        val converted = storedThreadStart(callback)
        assertEquals(0, calls)
        converted()
        converted()
        assertEquals(2, calls)
        boundedThreadStart(callback)()
        assertEquals(3, calls)
    }

    @TestAttribute
    fun conversionEvaluatesOperandOnceAndForwardsArguments() {
        var calls = 0
        val source = StoredCallbackSource { calls++ }
        val converted = ThreadStart(source.next())
        assertEquals(1, source.reads)
        assertEquals(0, calls)
        converted()
        ThreadStart(source.callback)()
        assertEquals(2, calls)
        assertEquals(1, source.reads)
        var seen: Any? = "before"
        val callback: (Any?) -> Unit = { seen = it }
        val post = SendOrPostCallback(callback)
        post(19)
        assertEquals(19, seen)
        post(null)
        assertEquals(null, seen)
        Legacy.Calls = 0
        val legacy = ThreadStart(Legacy.GetAction()::invoke)
        assertEquals(0, Legacy.Calls)
        legacy()
        assertEquals(1, Legacy.Calls)
    }

    @TestAttribute
    fun genericStoredFunctionsPreserveValueAndReferenceArguments() {
        var number = 0
        val increment: (Int) -> Unit = { number += it }
        storedGenericCallback(increment)(7)
        assertEquals(7, number)
        ArityCb1<Int>(increment)(5)
        assertEquals(12, number)
        var text = ""
        val append: (String) -> Unit = { text += it }
        storedGenericCallback(append)("value")
        assertEquals("value", text)
        ArityCb1<String>(append)("!")
        assertEquals("value!", text)
    }

    private class Successor : (Int) -> Int { override fun invoke(p1: Int): Int = p1 + 1 }
    private fun <T> append(list: MutableList<T>, value: T) { list.add(value) }

    @TestAttribute
    fun nativeGenericSlotsAcceptFunctionObjects() {
        val successor = Successor()
        val function: (Int) -> Int = successor
        val lambda: (Int) -> Int = { it + 2 }
        val list = System.Collections.Generic.List<(Int) -> Int>()
        list.Add(successor)
        list.Add(lambda)
        append(list as MutableList<(Int) -> Int>, successor)
        check(list[0](1) == 2 && list[1](1) == 3 && list[2](1) == 2)
        check((list[0] as Any) === successor && list[1] === lambda)
        list[1] = successor
        check(list[1](1) == 2)
        val view: List<*> = list as List<*>
        check(view[0] === successor && view.iterator().next() === successor && view.contains(successor))
        check(view == listOf<Any>(successor, successor, successor))
        val values = System.Collections.Generic.Dictionary<String, (Int) -> Int>()
        values.Add("a", successor)
        values["b"] = successor
        check(values["a"](1) == 2 && values["b"](1) == 2)
        val keys = System.Collections.Generic.Dictionary<(Int) -> Int, Int>()
        val map = keys as MutableMap<(Int) -> Int, Int>
        map[successor] = 1
        map[function] = 2
        check(map.size == 1 && map[successor] == 2 && map.containsKey(function))
        check(map.remove(successor) == 2 && map.isEmpty())
        val task = System.Threading.Tasks.TaskCompletionSource1<(Int) -> Int>()
        task.SetResult(successor)
        check(task.Task.Result(1) == 2)
    }

    private fun <K, V> firstKey(map: Map<K, V>): K = map.keys.first()
    private fun <K, V> replace(map: MutableMap<K, V>, key: K, value: V): V? = map.put(key, value)

    @TestAttribute
    fun nativeDictionariesReadFunctionObjectsBack() {
        val successor = Successor()
        val function: (Int) -> Int = successor
        val values = System.Collections.Generic.Dictionary<String, (Int) -> Int>()
        values.Add("a", successor)
        val star: Map<*, *> = values as Map<*, *>
        check(star["a"] === successor && star.values.first() === successor && star.entries.first().value === successor)
        check(star.containsValue(successor))
        val keys = System.Collections.Generic.Dictionary<(Int) -> Int, Int>() as MutableMap<(Int) -> Int, Int>
        keys[function] = 1
        val starKeys: Map<*, *> = keys
        check(starKeys.keys.first() === successor && starKeys.entries.first().key === successor && starKeys[successor] == 1)
        check(firstKey(keys)(1) == 2)
        // Equal maps have equal hash codes, whether a side stores the object or its delegate.
        val objects = System.Collections.Generic.Dictionary<String, Any>()
        objects.Add("a", successor)
        val plain: Map<*, *> = objects as Map<*, *>
        check(star == plain && plain == star && star.hashCode() == plain.hashCode() && hashMapOf(star to 7)[plain] == 7)
        val plainKeys: Map<*, *> = mapOf<Any, Int>(successor to 1)
        check(starKeys == plainKeys && plainKeys == starKeys && starKeys.hashCode() == plainKeys.hashCode())
        val previous = replace(values as MutableMap<String, (Int) -> Int>, "a") { it + 2 }
        check((previous as Any?) === successor && previous!!(1) == 2 && values["a"](1) == 3)
    }

    private fun <T> copy(source: Collection<T>): MutableList<T> = ArrayList(source)

    // These .NET classes have no ICollection<T>, so a copy reads them element by element.
    @TestAttribute
    fun nativeCollectionsCopyFunctionObjectsIntoTypedSlots() {
        val successor = Successor()
        val function: (Int) -> Int = successor
        val queue = System.Collections.Generic.Queue<(Int) -> Int>()
        val stack = System.Collections.Generic.Stack<(Int) -> Int>()
        val concurrent = System.Collections.Concurrent.ConcurrentQueue<(Int) -> Int>()
        queue.Enqueue(function)
        stack.Push(function)
        concurrent.Enqueue(function)
        for (source in listOf(queue as Collection<(Int) -> Int>, stack as Collection<(Int) -> Int>, concurrent as Collection<(Int) -> Int>)) {
            check(ArrayList(source)[0](1) == 2 && copy(source)[0](1) == 2)
            check(source.toMutableList()[0](1) == 2 && source.shuffled()[0](1) == 2)
            check(HashSet(source).contains(function) && LinkedHashSet(source).single()(1) == 2)
            check(source.toTypedArray()[0](1) == 2)
            // A slot of type Any holds the object itself.
            check(ArrayList<Any>(source)[0] === successor && HashSet<Any>(source).contains(successor))
        }
        val lambda: (Int) -> Int = { it + 2 }
        val mixed = System.Collections.Generic.Queue<((Int) -> Int)?>()
        mixed.Enqueue(null)
        mixed.Enqueue(lambda)
        mixed.Enqueue(function)
        val copied = ArrayList(mixed as Collection<((Int) -> Int)?>)
        check(copied[0] == null && copied[1] === lambda && copied[2]!!(1) == 2)
        val star: System.Collections.Generic.Queue<*> = queue
        check(star.Peek() === successor && star.Dequeue() === successor)
    }

    private class Equal(val number: Int) : (Int) -> Int {
        override fun invoke(p1: Int): Int = p1 + number
        override fun equals(other: Any?): Boolean = other is Equal && other.number == number
        override fun hashCode(): Int = number
        override fun toString(): String = "Equal $number"
    }
    private fun keyed(number: Int, value: String): Any {
        val map = System.Collections.Generic.Dictionary<(Int) -> Int, String>()
        map.Add(Equal(number), value)
        return map
    }

    @TestAttribute
    fun nativeDictionariesCompareEqualFunctionObjectKeysSymmetrically() {
        val native = keyed(1, "a")
        val kotlin: Any = hashMapOf<Any, String>(Equal(1) to "a")
        check(native == kotlin && kotlin == native && native == keyed(1, "a"))
        check(native != keyed(1, "b") && native != keyed(2, "a"))
        check(linkedSetOf(native, kotlin).size == 1 && linkedSetOf(kotlin, native).size == 1)
        check(native.toString() == "{Equal 1=a}" && listOf(listOf<(Int) -> Int>(Equal(1))).toString() == "[[Equal 1]]")
    }

    @TestAttribute
    fun explicitDelegateCastDoesNotConvertAFunctionObject() {
        val value: Any = Successor()
        val failed = try { value as System.Func2<Int, Int>; false } catch (_: ClassCastException) { true }
        check(failed)
    }
}
