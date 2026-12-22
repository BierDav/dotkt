import skia.*

fun main() {
    check("Int property on CharSequence", 3) { "abc".simple }
    check("Sequence property on CharSequence", listOf(97, 98)) { "ab".codePoints.toList() }
    check("IntArray property on CharSequence", 2) { "ab".codePointsAsIntArray.size }
    check("StringBuilder receiver", 2) { StringBuilder("ab").codePointsAsIntArray.size }
    finish()
}
