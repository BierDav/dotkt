fun show(name: String, operation: () -> Any?) {
    println(name + ": " + try { operation() } catch (e: Throwable) { e })
}

fun main() {
    val names = listOf("b", "a", "c")
    show("sortedBy") { names.sortedBy { it } }
    show("last") { names.last { it != "c" } }
    show("foldRight") { names.foldRight("") { name, text -> text + name } }
    show("in") { "a" in hashSetOf("a", "b") }
    show("keys") { mutableMapOf("a" to 1, "b" to 2).also { map -> map.keys.removeAll { it == "a" } } }
}
