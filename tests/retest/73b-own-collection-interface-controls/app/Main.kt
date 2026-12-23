// Controls for 73: another element type, or the type of the standard library.
interface Bag<E> : MutableSet<E>
class RealBag<E> : AbstractMutableSet<E>(), Bag<E> {
    private val items = LinkedHashSet<E>()
    override fun add(element: E): Boolean = items.add(element)
    override fun iterator(): MutableIterator<E> = items.iterator()
    override val size: Int get() = items.size
}
class Box<T>(val value: T)

fun main() {
    check("String element", true) { val bag: Bag<String> = RealBag(); bag.add("a"); bag.remove("a") }
    check("List element", true) { val bag: Bag<List<Int>> = RealBag(); bag.add(listOf(1)); bag.remove(listOf(1)) }
    check("as MutableSet", true) { val bag: MutableSet<Box<Int>> = RealBag(); val box = Box(1); bag.add(box); bag.remove(box) }
    finish()
}
