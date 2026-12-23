// An object expression in a property of a generic class, with a superclass constructor argument that reads the class's own
// constructor parameter: build error, `unscoped CIR type 'dotkt$obj0' names no TypeDef`. A named inner class works.
abstract class Base<T : Any>(val start: Int, val seed: T?) { abstract fun size(): Int }
class Items<T : Any>(private val list: List<T>) {
    private val presenter = object : Base<T>(start = 1, seed = if (list.isEmpty()) null else list.first()) {
        override fun size() = start + list.size
    }
    fun size() = presenter.size()
    fun seed() = presenter.seed
}

fun main() {
    check("size", 3) { Items(listOf("a", "b")).size() }
    check("seed", "a") { Items(listOf("a", "b")).seed() }
    finish()
}
