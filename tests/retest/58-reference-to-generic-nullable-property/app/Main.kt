// A reference to a property of type T? when T is a value type, Box<Int>::value: TypeLoadException.
class Box<T>(val value: T?, val sure: T)
class Late<T : Any> { var v: T? = null }
class Two<A, B>(val a: A?, val b: B?)
enum class Color { RED }
interface Has<T> { val value: T? }
class HasInt : Has<Int> { override val value: Int? = 3 }
val <T> List<T>.head: T? get() = if (isEmpty()) null else this[0]

fun mapInt() = listOf(Box(3, 1)).map(Box<Int>::value)
fun mapLong() = listOf(Box(3L, 1L)).map(Box<Long>::value)
fun mapBoolean() = listOf(Box(true, true)).map(Box<Boolean>::value)
fun mapEnum() = listOf(Box(Color.RED, Color.RED)).map(Box<Color>::value)
fun asFunction(): Int? { val f: (Box<Int>) -> Int? = Box<Int>::value; return f(Box(3, 1)) }
fun sorted() = listOf(Box(2, 1), Box(1, 1)).sortedBy(Box<Int>::value).map { it.value }
fun get() = Box<Int>::value.get(Box(3, 1))
fun name() = Box<Int>::value.name
fun variable() = listOf(Late<Int>().apply { v = 3 }).map(Late<Int>::v)
fun second() = listOf(Two("a", 3)).map(Two<String, Int>::b)
fun viaInterface() = listOf<Has<Int>>(HasInt()).map(Has<Int>::value)
fun extension() = listOf(listOf(3)).map(List<Int>::head)
fun text() = listOf(Box("a", "b")).map(Box<String>::value)
fun notNull() = listOf(Box(3, 1)).map(Box<Int>::sure)
fun first() = listOf(Two("a", 3)).map(Two<String, Int>::a)
fun nullableArgument() = listOf(Box<Int?>(3, 1)).map(Box<Int?>::value)
fun <T> generic(box: Box<T>) = listOf(box).map(Box<T>::value)
fun bound(): Int? { val f: () -> Int? = Box(3, 1)::value; return f() }
fun lambda() = listOf(Box(3, 1)).map { it.value }

fun main() {
    check("list.map(Box<Int>::value)", listOf<Int?>(3)) { mapInt() }
    check("Long", listOf<Long?>(3L)) { mapLong() }
    check("Boolean", listOf<Boolean?>(true)) { mapBoolean() }
    check("an enum", listOf<Color?>(Color.RED)) { mapEnum() }
    check("val f: (Box<Int>) -> Int?", 3) { asFunction() }
    check("sortedBy(Box<Int>::value)", listOf<Int?>(1, 2)) { sorted() }
    check(".get(box)", 3) { get() }
    check(".name", "value") { name() }
    check("var v: T?", listOf<Int?>(3)) { variable() }
    check("Two<String, Int>::b", listOf<Int?>(3)) { second() }
    check("in an interface", listOf<Int?>(3)) { viaInterface() }
    check("extension property, List<Int>::head", listOf<Int?>(3)) { extension() }
    check("Box<Int?>::value", listOf<Int?>(3)) { nullableArgument() }
    check("control: Box<T>::value in a generic function", listOf<Int?>(3)) { generic(Box(3, 1)) }
    check("control: Box<String>::value", listOf<String?>("a")) { text() }
    check("control: Two<String, Int>::a", listOf<String?>("a")) { first() }
    check("control: a property of type T", listOf(1)) { notNull() }
    check("control: Box(3, 1)::value", 3) { bound() }
    check("control: lambda", listOf<Int?>(3)) { lambda() }
    finish()
}
