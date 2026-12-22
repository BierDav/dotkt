class Tool {
    fun <T> id(value: T): T = value
}

fun show(name: String, block: () -> Any?) =
    println(name + ": " + try { block() } catch (e: Exception) { e.message })

fun main() {
    val text: CharSequence = "abc"
    val list: List<CharSequence> = listOf(text, "x")
    show("member function") { Tool().id(text).length }
    show("to") { (1 to text).second.length }
    show("requireNotNull") { requireNotNull(text).length }
    show("filter") { list.filter { it.length > 1 }.size }
    show("contains") { list.contains(text) }
}
