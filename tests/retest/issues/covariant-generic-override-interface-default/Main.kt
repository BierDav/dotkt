interface Bound
class Item : Bound
interface Converter<V : Bound> { fun convert(value: Int): V }
object IntConverter : Converter<Item> { override fun convert(value: Int) = Item() }

interface Result<V : Bound> { val id: Int }
class Narrow<V : Bound> : Result<V> {
    private lateinit var value: V
    override val id: Int get() = 7
}

interface Factory { fun <V : Bound> make(converter: Converter<V>): Result<V> }
interface NarrowFactory : Factory {
    override fun <V : Bound> make(converter: Converter<V>): Narrow<V> = Narrow()
}
class Impl : NarrowFactory

fun main() {
    val factory: Factory = Impl()
    println(factory.make(IntConverter).id)
}
