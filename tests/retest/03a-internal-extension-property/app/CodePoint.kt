package skia

// 0.9.37 ilemit: "method org.jetbrains.skia.CodePointKt.get_codePoints not found" (skiko CodePoint.kt).
internal val CharSequence.codePoints
    get() = codePointsAt(0)

internal fun CharSequence.codePointsAt(index: Int) = sequence {
    var current = index
    while (current < length) { yield(this@codePointsAt[current].code); current++ }
}

internal val CharSequence.codePointsAsIntArray: IntArray
    get() = codePoints.toList().toIntArray()

internal val CharSequence.simple: Int get() = length
