enum class Level { A, B, C }
value class VLong(val n: Long)
value class VStr(val s: String)
class Box<T>(val item: T?) { var slot: T? = item; fun get(): T? = item; fun orElse(d: T): T = item ?: d; fun <R> map(f: (T?) -> R): R = f(item) }
fun <T> libId(x: T?): T? = x
inline fun <T> libRun(f: () -> T): T = f()
inline fun <K, V> libGet(m: Map<K, V>?, k: K): V? = m?.get(k)
inline fun <T> T?.libOr(f: () -> T): T = this ?: f()
fun show(x: Any?): String = when (x) {
    null -> "null"
    is Boolean -> if (x) "Boolean:true" else "Boolean:false"
    is Byte -> "Byte:" + x.toInt(); is Short -> "Short:" + x.toInt(); is Int -> "Int:" + x; is Long -> "Long:" + x
    is Float -> "Float:" + x.toBits(); is Double -> "Double:" + x.toBits(); is Char -> "Char:" + x.code
    is UByte -> "UByte:" + x.toLong(); is UShort -> "UShort:" + x.toLong(); is UInt -> "UInt:" + x.toLong(); is ULong -> "ULong:" + x.toLong()
    is Level -> "Level:" + x.name; is VLong -> "VLong:" + x.n; is VStr -> "VStr:" + x.s; is String -> "String:" + x
    is List<*> -> x.map { show(it) }.toString()
    else -> "?" + x.toString()
}
fun check(name: String, f: () -> Any?) {
    val r = try { show(f()) } catch (e: Throwable) { "THROWS " + (e::class.simpleName ?: "?") }
    println(name + " = " + r)
}
