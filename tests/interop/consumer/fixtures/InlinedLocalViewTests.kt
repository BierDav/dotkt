import ForeignStar.Factory
import NUnit.Framework.TestAttribute
import NUnit.Framework.Legacy.ClassicAssert.AreEqual as assertEquals
import System.Collections.Generic.List as NetList

private inline fun <T> genericFirst(items: NetList<T>, crossinline prefix: () -> String): () -> String = {
    val view: NetList<*> = items
    prefix() + view.Count
}

private fun describe(items: List<*>): () -> String = inlinedDescription(items) { "items " }

class InlinedLocalViewTests {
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
}
