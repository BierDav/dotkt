// Primitive arithmetic whose LEFT operand is narrower than its result, used directly as a comparison operand.
// 0.9.37: InvalidCastException, for example Double -> Int32 for `x >= 4 * y` (MaterialKolor) and Int64 -> Int32 (okio).
fun plusIntLong_gt(a: Int, b: Long, c: Long) = a + b > c
fun plusIntLong_ge(a: Int, b: Long, c: Long) = a + b >= c
fun plusIntLong_lt(a: Int, b: Long, c: Long) = a + b < c
fun plusIntLong_le(a: Int, b: Long, c: Long) = a + b <= c
fun plusIntLong_eq(a: Int, b: Long, c: Long) = a + b == c
fun plusIntLong_ne(a: Int, b: Long, c: Long) = a + b != c
fun plusIntLong_right(a: Int, b: Long, c: Long) = c >= a + b
fun timesIntDouble_gt(a: Int, b: Double, c: Double) = a * b > c
fun timesIntDouble_ge(a: Int, b: Double, c: Double) = a * b >= c
fun timesIntDouble_lt(a: Int, b: Double, c: Double) = a * b < c
fun timesIntDouble_le(a: Int, b: Double, c: Double) = a * b <= c
fun timesIntDouble_eq(a: Int, b: Double, c: Double) = a * b == c
fun timesIntDouble_ne(a: Int, b: Double, c: Double) = a * b != c
fun timesIntDouble_right(a: Int, b: Double, c: Double) = c >= a * b
fun timesIntFloat_gt(a: Int, b: Float, c: Float) = a * b > c
fun timesIntFloat_ge(a: Int, b: Float, c: Float) = a * b >= c
fun timesIntFloat_lt(a: Int, b: Float, c: Float) = a * b < c
fun timesIntFloat_le(a: Int, b: Float, c: Float) = a * b <= c
fun timesIntFloat_eq(a: Int, b: Float, c: Float) = a * b == c
fun timesIntFloat_ne(a: Int, b: Float, c: Float) = a * b != c
fun timesIntFloat_right(a: Int, b: Float, c: Float) = c >= a * b
fun timesFloatDouble_gt(a: Float, b: Double, c: Double) = a * b > c
fun timesFloatDouble_ge(a: Float, b: Double, c: Double) = a * b >= c
fun timesFloatDouble_lt(a: Float, b: Double, c: Double) = a * b < c
fun timesFloatDouble_le(a: Float, b: Double, c: Double) = a * b <= c
fun timesFloatDouble_eq(a: Float, b: Double, c: Double) = a * b == c
fun timesFloatDouble_ne(a: Float, b: Double, c: Double) = a * b != c
fun timesFloatDouble_right(a: Float, b: Double, c: Double) = c >= a * b
fun timesLongDouble_gt(a: Long, b: Double, c: Double) = a * b > c
fun timesLongDouble_ge(a: Long, b: Double, c: Double) = a * b >= c
fun timesLongDouble_lt(a: Long, b: Double, c: Double) = a * b < c
fun timesLongDouble_le(a: Long, b: Double, c: Double) = a * b <= c
fun timesLongDouble_eq(a: Long, b: Double, c: Double) = a * b == c
fun timesLongDouble_ne(a: Long, b: Double, c: Double) = a * b != c
fun timesLongDouble_right(a: Long, b: Double, c: Double) = c >= a * b
fun plusShortInt_gt(a: Short, b: Int, c: Int) = a + b > c
fun plusShortInt_ge(a: Short, b: Int, c: Int) = a + b >= c
fun plusShortInt_lt(a: Short, b: Int, c: Int) = a + b < c
fun plusShortInt_le(a: Short, b: Int, c: Int) = a + b <= c
fun plusShortInt_eq(a: Short, b: Int, c: Int) = a + b == c
fun plusShortInt_ne(a: Short, b: Int, c: Int) = a + b != c
fun plusShortInt_right(a: Short, b: Int, c: Int) = c >= a + b
fun timesByteInt_gt(a: Byte, b: Int, c: Int) = a * b > c
fun timesByteInt_ge(a: Byte, b: Int, c: Int) = a * b >= c
fun timesByteInt_lt(a: Byte, b: Int, c: Int) = a * b < c
fun timesByteInt_le(a: Byte, b: Int, c: Int) = a * b <= c
fun timesByteInt_eq(a: Byte, b: Int, c: Int) = a * b == c
fun timesByteInt_ne(a: Byte, b: Int, c: Int) = a * b != c
fun timesByteInt_right(a: Byte, b: Int, c: Int) = c >= a * b
fun minusIntLong_gt(a: Int, b: Long, c: Long) = a - b > c
fun minusIntLong_ge(a: Int, b: Long, c: Long) = a - b >= c
fun minusIntLong_lt(a: Int, b: Long, c: Long) = a - b < c
fun minusIntLong_le(a: Int, b: Long, c: Long) = a - b <= c
fun minusIntLong_eq(a: Int, b: Long, c: Long) = a - b == c
fun minusIntLong_ne(a: Int, b: Long, c: Long) = a - b != c
fun minusIntLong_right(a: Int, b: Long, c: Long) = c >= a - b
fun divIntDouble_gt(a: Int, b: Double, c: Double) = a / b > c
fun divIntDouble_ge(a: Int, b: Double, c: Double) = a / b >= c
fun divIntDouble_lt(a: Int, b: Double, c: Double) = a / b < c
fun divIntDouble_le(a: Int, b: Double, c: Double) = a / b <= c
fun divIntDouble_eq(a: Int, b: Double, c: Double) = a / b == c
fun divIntDouble_ne(a: Int, b: Double, c: Double) = a / b != c
fun divIntDouble_right(a: Int, b: Double, c: Double) = c >= a / b
fun remIntLong_gt(a: Int, b: Long, c: Long) = a % b > c
fun remIntLong_ge(a: Int, b: Long, c: Long) = a % b >= c
fun remIntLong_lt(a: Int, b: Long, c: Long) = a % b < c
fun remIntLong_le(a: Int, b: Long, c: Long) = a % b <= c
fun remIntLong_eq(a: Int, b: Long, c: Long) = a % b == c
fun remIntLong_ne(a: Int, b: Long, c: Long) = a % b != c
fun remIntLong_right(a: Int, b: Long, c: Long) = c >= a % b

// Forms that are said to work: the wider operand on the left, a val for the result, a plain mixed comparison.
fun widerLeft(a: Double, b: Int, c: Double) = c >= a * b
fun throughVal(a: Int, b: Double, c: Double): Boolean { val p = a * b; return c >= p }
fun plainMixed(a: Double, b: Int) = a >= b
fun converted(a: Int, b: Double, c: Double) = c >= a.toDouble() * b
// Other consumers of the same operand type.
fun inWhen(a: Int, b: Long): String = when { a + b > 4L -> "big"; else -> "small" }
fun nested(a: Int, b: Long, c: Int) = (a + b) * c > 9L
fun inRange(a: Int, b: Long) = a + b in 1L..9L
fun compareToCall(a: Int, b: Long, c: Long) = (a + b).compareTo(c)
fun boxed(a: Int, b: Long): Any = a + b
fun template(a: Int, b: Long) = "${a + b}"
fun nullable(a: Int, b: Long, c: Long?) = a + b == c

fun main() {
    check("Int + Long > Long", false) { plusIntLong_gt(2, 3L, 5L) }
    check("Int + Long >= Long", true) { plusIntLong_ge(2, 3L, 5L) }
    check("Int + Long < Long", false) { plusIntLong_lt(2, 3L, 5L) }
    check("Int + Long <= Long", true) { plusIntLong_le(2, 3L, 5L) }
    check("Int + Long == Long", true) { plusIntLong_eq(2, 3L, 5L) }
    check("Int + Long != Long", false) { plusIntLong_ne(2, 3L, 5L) }
    check("Long >= Int + Long", true) { plusIntLong_right(2, 3L, 5L) }
    check("Int * Double > Double", false) { timesIntDouble_gt(2, 2.5, 5.0) }
    check("Int * Double >= Double", true) { timesIntDouble_ge(2, 2.5, 5.0) }
    check("Int * Double < Double", false) { timesIntDouble_lt(2, 2.5, 5.0) }
    check("Int * Double <= Double", true) { timesIntDouble_le(2, 2.5, 5.0) }
    check("Int * Double == Double", true) { timesIntDouble_eq(2, 2.5, 5.0) }
    check("Int * Double != Double", false) { timesIntDouble_ne(2, 2.5, 5.0) }
    check("Double >= Int * Double", true) { timesIntDouble_right(2, 2.5, 5.0) }
    check("Int * Float > Float", false) { timesIntFloat_gt(2, 2.5f, 5f) }
    check("Int * Float >= Float", true) { timesIntFloat_ge(2, 2.5f, 5f) }
    check("Int * Float < Float", false) { timesIntFloat_lt(2, 2.5f, 5f) }
    check("Int * Float <= Float", true) { timesIntFloat_le(2, 2.5f, 5f) }
    check("Int * Float == Float", true) { timesIntFloat_eq(2, 2.5f, 5f) }
    check("Int * Float != Float", false) { timesIntFloat_ne(2, 2.5f, 5f) }
    check("Float >= Int * Float", true) { timesIntFloat_right(2, 2.5f, 5f) }
    check("Float * Double > Double", false) { timesFloatDouble_gt(2f, 2.5, 5.0) }
    check("Float * Double >= Double", true) { timesFloatDouble_ge(2f, 2.5, 5.0) }
    check("Float * Double < Double", false) { timesFloatDouble_lt(2f, 2.5, 5.0) }
    check("Float * Double <= Double", true) { timesFloatDouble_le(2f, 2.5, 5.0) }
    check("Float * Double == Double", true) { timesFloatDouble_eq(2f, 2.5, 5.0) }
    check("Float * Double != Double", false) { timesFloatDouble_ne(2f, 2.5, 5.0) }
    check("Double >= Float * Double", true) { timesFloatDouble_right(2f, 2.5, 5.0) }
    check("Long * Double > Double", false) { timesLongDouble_gt(2L, 2.5, 5.0) }
    check("Long * Double >= Double", true) { timesLongDouble_ge(2L, 2.5, 5.0) }
    check("Long * Double < Double", false) { timesLongDouble_lt(2L, 2.5, 5.0) }
    check("Long * Double <= Double", true) { timesLongDouble_le(2L, 2.5, 5.0) }
    check("Long * Double == Double", true) { timesLongDouble_eq(2L, 2.5, 5.0) }
    check("Long * Double != Double", false) { timesLongDouble_ne(2L, 2.5, 5.0) }
    check("Double >= Long * Double", true) { timesLongDouble_right(2L, 2.5, 5.0) }
    check("Short + Int > Int", false) { plusShortInt_gt(2, 3, 5) }
    check("Short + Int >= Int", true) { plusShortInt_ge(2, 3, 5) }
    check("Short + Int < Int", false) { plusShortInt_lt(2, 3, 5) }
    check("Short + Int <= Int", true) { plusShortInt_le(2, 3, 5) }
    check("Short + Int == Int", true) { plusShortInt_eq(2, 3, 5) }
    check("Short + Int != Int", false) { plusShortInt_ne(2, 3, 5) }
    check("Int >= Short + Int", true) { plusShortInt_right(2, 3, 5) }
    check("Byte * Int > Int", false) { timesByteInt_gt(1, 5, 5) }
    check("Byte * Int >= Int", true) { timesByteInt_ge(1, 5, 5) }
    check("Byte * Int < Int", false) { timesByteInt_lt(1, 5, 5) }
    check("Byte * Int <= Int", true) { timesByteInt_le(1, 5, 5) }
    check("Byte * Int == Int", true) { timesByteInt_eq(1, 5, 5) }
    check("Byte * Int != Int", false) { timesByteInt_ne(1, 5, 5) }
    check("Int >= Byte * Int", true) { timesByteInt_right(1, 5, 5) }
    check("Int - Long > Long", false) { minusIntLong_gt(8, 3L, 5L) }
    check("Int - Long >= Long", true) { minusIntLong_ge(8, 3L, 5L) }
    check("Int - Long < Long", false) { minusIntLong_lt(8, 3L, 5L) }
    check("Int - Long <= Long", true) { minusIntLong_le(8, 3L, 5L) }
    check("Int - Long == Long", true) { minusIntLong_eq(8, 3L, 5L) }
    check("Int - Long != Long", false) { minusIntLong_ne(8, 3L, 5L) }
    check("Long >= Int - Long", true) { minusIntLong_right(8, 3L, 5L) }
    check("Int / Double > Double", false) { divIntDouble_gt(10, 2.0, 5.0) }
    check("Int / Double >= Double", true) { divIntDouble_ge(10, 2.0, 5.0) }
    check("Int / Double < Double", false) { divIntDouble_lt(10, 2.0, 5.0) }
    check("Int / Double <= Double", true) { divIntDouble_le(10, 2.0, 5.0) }
    check("Int / Double == Double", true) { divIntDouble_eq(10, 2.0, 5.0) }
    check("Int / Double != Double", false) { divIntDouble_ne(10, 2.0, 5.0) }
    check("Double >= Int / Double", true) { divIntDouble_right(10, 2.0, 5.0) }
    check("Int % Long > Long", false) { remIntLong_gt(11, 6L, 5L) }
    check("Int % Long >= Long", true) { remIntLong_ge(11, 6L, 5L) }
    check("Int % Long < Long", false) { remIntLong_lt(11, 6L, 5L) }
    check("Int % Long <= Long", true) { remIntLong_le(11, 6L, 5L) }
    check("Int % Long == Long", true) { remIntLong_eq(11, 6L, 5L) }
    check("Int % Long != Long", false) { remIntLong_ne(11, 6L, 5L) }
    check("Long >= Int % Long", true) { remIntLong_right(11, 6L, 5L) }
    check("control: wider operand on the left", true) { widerLeft(2.5, 2, 5.0) }
    check("control: through a val", true) { throughVal(2, 2.5, 5.0) }
    check("control: Double >= Int", true) { plainMixed(5.0, 5) }
    check("control: explicit toDouble()", true) { converted(2, 2.5, 5.0) }
    check("when branch", "big") { inWhen(2, 3L) }
    check("nested arithmetic", true) { nested(2, 3L, 2) }
    check("in range", true) { inRange(2, 3L) }
    check("compareTo call", 0) { compareToCall(2, 3L, 5L) }
    check("boxed", 5L) { boxed(2, 3L) }
    check("template", "5") { template(2, 3L) }
    check("== nullable", true) { nullable(2, 3L, 5L) }
    finish()
}
