import ForeignStar.Factory
import ForeignStar.IRead
import MutableListInterop.DualMutableList
import MutableListInterop.RawMutableList
import NUnit.Framework.TestAttribute
import NUnit.Framework.Legacy.ClassicAssert.AreEqual as assertEquals
import System.Collections.Generic.List as NetList

private inline fun <T> genericFirst(items: NetList<T>, crossinline prefix: () -> String): () -> String = {
    val view: NetList<*> = items
    prefix() + view.Count
}

private fun describe(items: List<*>): () -> String = inlinedDescription(items) { "items " }

private open class DelegatedView(val view: IRead<*> = Factory.DualRead().StringView(), val result: Any? = view.ReadView())

private class DerivedView : DelegatedView()

private class SelfDelegatedView(val view: IRead<*> = Factory.DualRead().IntView(), val result: Any? = view.ReadView(), size: Int) {
    constructor() : this(size = 1)
}

private fun itemAtNestedIndex(data: MutableList<*>, input: MutableList<Int>, other: MutableList<*>, change: Boolean): Any? =
    data[run {
        var items: MutableList<*> = input
        if (change) items = other
        (items[0] as Int) - 7
    }]

private fun <T> removeFirst(input: MutableList<T>, removed: Any? = run {
    val star: MutableList<*> = input
    star.removeAt(0)
}): Any? = removed

class StarProjectedLocalTests {
    @TestAttribute
    fun eachInlinedCopyReadsItsOwnClosedView() {
        val dual = Factory.DualRead()
        val text = inlinedReader(dual.StringView()) { "text " }
        val number = inlinedReader(dual.IntView()) { "number " }
        assertEquals("text string-view", text())
        assertEquals("number 42", number())
    }

    @TestAttribute
    fun inlinedCopyDoesNotReadTheGenericDeclarationsView() {
        val numbers = NetList<Int>()
        numbers.Add(1)
        assertEquals("count 1", genericFirst(numbers) { "count " }())
        assertEquals("count 1", inlinedCounter(numbers) { "count " }())
        assertEquals("count 0", inlinedCounter(NetList<String>()) { "count " }())
    }

    @TestAttribute
    fun inlinedCopyKeepsTheTypeOfItsOwnLocal() {
        assertEquals("items [1, 2]", describe(listOf(1, 2))())
        assertEquals("Hello Ada", inlinedDescription(InlinedName("Ada")) { "Hello" }())
    }

    @TestAttribute
    fun constructorDelegationReadsTheViewsOfItsDefaultArguments() {
        assertEquals("string-view", DelegatedView().result)
        assertEquals("string-view", DerivedView().result)
        assertEquals(42, SelfDelegatedView().result)
    }

    @TestAttribute
    fun reassignedLocalInsideAnIndexHasNoFixedView() {
        val raw = (RawMutableList() as Any) as MutableList<*>
        assertEquals("second", itemAtNestedIndex(mutableListOf("first", "second"), mutableListOf(8), raw, false))
        assertEquals("first", itemAtNestedIndex(mutableListOf("first", "second"), mutableListOf(8), raw, true))
    }

    @TestAttribute
    @Suppress("UNCHECKED_CAST")
    fun eachUseOfADefaultArgumentHasItsOwnView() {
        assertEquals(7, removeFirst((DualMutableList() as Any) as MutableList<Int>))
        assertEquals("a", removeFirst((DualMutableList() as Any) as MutableList<Any?>))
    }
}
