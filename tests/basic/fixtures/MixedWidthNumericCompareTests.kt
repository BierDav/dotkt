import NUnit.Framework.TestAttribute
import NUnit.Framework.Legacy.ClassicAssert.AreEqual as assertEquals

// Repro (DotKt 0.9.37): mixed-width numeric comparisons throw InvalidCastException at runtime
// (Int64 -> Int32, Double -> Int32). See docs/clr-notes-numeric-casts.md.
private fun gt(pos: Int, count: Long, limit: Int) = pos + count > limit
private fun ge(distance: Double, previous: Int) = distance >= 4 * previous
private fun ltLongInt(a: Long, b: Int) = a < b
private fun ltIntLong(a: Int, b: Long) = a < b
private fun cmpIntDouble(a: Int, b: Double) = a.compareTo(b)

class MixedWidthNumericCompareTests {
    @TestAttribute
    fun intPlusLongComparedToInt() {
        assertEquals(true, gt(1, 5L, 3))
        assertEquals(false, gt(1, 1L, 3))
        assertEquals(true, gt(0, 3_000_000_000L, Int.MAX_VALUE))
    }

    @TestAttribute
    fun doubleComparedToInt() {
        assertEquals(true, ge(8.0, 2))
        assertEquals(false, ge(7.5, 2))
    }

    @TestAttribute
    fun longIntBothDirections() {
        assertEquals(true, ltLongInt(1L, 2))
        assertEquals(true, ltIntLong(1, 3_000_000_000L))
        assertEquals(-1, cmpIntDouble(1, 1.5))
    }
}
