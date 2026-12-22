class Text(val s: String) : CharSequence {
    override val length get() = s.length
    override fun get(index: Int) = s[index]
    override fun subSequence(startIndex: Int, endIndex: Int): CharSequence = s.substring(startIndex, endIndex)
}

fun <T> call(block: () -> T): T = block()

fun main() {
    val name: String? = null
    val text = call<CharSequence> { name ?: return@call "abc" }
    println(text.length)
}
