fun letters(): MutableList<*> = mutableListOf("a", "b", "c")

// Right with the JIT. Under NativeAOT (aot.sh) the first four throw: a generated generic method is called by reflection and has no native code.
@Suppress("UNCHECKED_CAST")
fun main() {
    check("removeLast", "c") { letters().removeLast() }
    check("reverse", "[c, b, a]") { letters().also { it.reverse() }.toString() }
    check("removeAll", "[a, c]") { letters().also { list -> list.removeAll { it == "b" } }.toString() }
    check("asReversed", "[c, b, a]") { letters().asReversed().toString() }
    check("control: MutableList<String>", "[c, b, a]") { mutableListOf("a", "b", "c").also { it.reverse() }.toString() }
    check("control: as MutableList<Any?>", "c") { (letters() as MutableList<Any?>).removeLast() }
    finish()
}
