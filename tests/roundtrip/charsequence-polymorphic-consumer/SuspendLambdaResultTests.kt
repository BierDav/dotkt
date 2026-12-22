package roundtriptests.charsequencepolymorphic

import NUnit.Framework.TestAttribute
import kotlin.coroutines.*

private class SuspendedText(private val text: String) : CharSequence {
    override val length: Int get() = text.length
    override fun get(index: Int): Char = text[index]
    override fun subSequence(startIndex: Int, endIndex: Int): CharSequence = SuspendedText(text.substring(startIndex, endIndex))
}
private fun <T> complete(block: suspend () -> T): T {
    var result: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it })
    return result!!.getOrThrow()
}
private fun stringInSequence(): CharSequence { val text = complete { "abc" }; check(text.uppercase() == "ABC"); return SuspendedText(text) }
private fun sequenceInNumber(): Int = complete<CharSequence> { "abcd" }.length
private fun ownSequenceInString(): String { val text = complete<CharSequence> { SuspendedText("ab") }; return "" + text.length + text[1] }

class SuspendLambdaResultTests {
    @TestAttribute
    fun onlyTheResultTypeOfTheLambdaAdaptsItsString() {
        check(stringInSequence().length == 3)
        check(sequenceInNumber() == 4)
        check(ownSequenceInString() == "2b")
    }
}
