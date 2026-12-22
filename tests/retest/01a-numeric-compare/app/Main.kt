// 0.9.37: InvalidCastException Int64 -> Int32 / Double -> Int32 (okio Buffer.readUtf8, MaterialKolor).
fun gt(pos: Int, count: Long, limit: Int) = pos + count > limit
fun ge(distance: Double, previous: Int) = distance >= 4 * previous
fun ltLongInt(a: Long, b: Int) = a < b
fun ltIntLong(a: Int, b: Long) = a < b
fun cmpIntDouble(a: Int, b: Double) = a.compareTo(b)
fun cmpFloatLong(a: Float, b: Long) = a.compareTo(b)
fun ltByteLong(a: Byte, b: Long) = a < b

fun main() {
    check("Int+Long > Int", false) { gt(0, 9L, 13) }
    check("Int+Long > Int, beyond Int range", true) { gt(0, 3_000_000_000L, Int.MAX_VALUE) }
    check("Double >= Int", true) { ge(8.0, 2) }
    check("Double >= Int, false", false) { ge(7.5, 2) }
    check("Long < Int", true) { ltLongInt(1L, 2) }
    check("Int < Long", true) { ltIntLong(1, 3_000_000_000L) }
    check("Int.compareTo(Double)", -1) { cmpIntDouble(1, 1.5) }
    check("Float.compareTo(Long)", 1) { cmpFloatLong(2.5f, 2L) }
    check("Byte < Long", true) { ltByteLong(1, 2L) }
    finish()
}
