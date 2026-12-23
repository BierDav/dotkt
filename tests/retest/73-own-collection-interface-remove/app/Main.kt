// `remove` on an own interface that extends MutableSet, with a generic class as the element: the build stops.
interface Bag<E> : MutableSet<E>
class RealBag<E> : AbstractMutableSet<E>(), Bag<E> {
    private val items = LinkedHashSet<E>()
    override fun add(element: E): Boolean = items.add(element)
    override fun iterator(): MutableIterator<E> = items.iterator()
    override val size: Int get() = items.size
}
class Box<T>(val value: T)

fun main() {
    val bag: Bag<Box<Int>> = RealBag()
    val box = Box(1)
    bag.add(box)
    check("remove", true) { bag.remove(box) }
    check("size", 0) { bag.size }
    finish()
}
