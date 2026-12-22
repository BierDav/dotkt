package roundtrip.nullableconditionals

class NullableCell<T>(val item: T?) {
    fun read(): T? = item
}

inline fun safeSize(sizes: Map<String, Long>?): Long? = sizes?.get("a")
inline fun <V> safeValue(values: Map<String, V>?): V? = values?.get("a")
inline fun eitherNumber(first: Int?, second: Long): Any = first ?: second
inline fun eitherFlag(first: Boolean?, second: Boolean?): Boolean? = first ?: second
fun safeSizeCompiled(sizes: Map<String, Long>?): Long? = sizes?.get("a")
fun eitherNumberCompiled(first: Int?, second: Long): Any = first ?: second
