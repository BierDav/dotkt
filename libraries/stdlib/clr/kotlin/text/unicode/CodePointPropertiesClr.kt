/*
 * CLR actuals for Kotlin 2.5.0's kotlin.text.unicode code-point properties.
 * Shape follows upstream common-non-jvm/src/kotlin/text/unicode/CodePointProperties.kt (Apache-2.0).
 *
 * The CLR stdlib still carries the Kotlin 2.4.21 (BMP-only, Char-keyed) Unicode tables. Basic-plane code points
 * delegate to the existing Char classification; supplementary code points fail loudly until the tables are
 * refreshed to v2.5.0's full-range data (docs/clr-notes.md, "Remaining stdlib work").
 */

package kotlin.text.unicode

@OptIn(ExperimentalUnicodeApi::class)
private fun CodePoint.bmp(api: String): Char {
    if (!isBasic) throw NotImplementedError(
        "CodePoint.$api for supplementary code point U+${code.toString(16).uppercase()} needs the Kotlin 2.5.0 Unicode tables on CLR"
    )
    return code.toChar()
}

@SinceKotlin("2.5")
@ExperimentalUnicodeApi
public actual val CodePoint.category: CharCategory
    get() = bmp("category").category

@SinceKotlin("2.5")
@ExperimentalUnicodeApi
public actual fun CodePoint.isDefined(): Boolean = bmp("isDefined").isDefined()

@SinceKotlin("2.5")
@ExperimentalUnicodeApi
public actual fun CodePoint.isDigit(): Boolean = bmp("isDigit").isDigit()

@SinceKotlin("2.5")
@ExperimentalUnicodeApi
public actual fun CodePoint.isLetter(): Boolean = bmp("isLetter").isLetter()

@SinceKotlin("2.5")
@ExperimentalUnicodeApi
public actual fun CodePoint.isLetterOrDigit(): Boolean = bmp("isLetterOrDigit").isLetterOrDigit()

@SinceKotlin("2.5")
@ExperimentalUnicodeApi
public actual fun CodePoint.isISOControl(): Boolean = isBasic && code.toChar().isISOControl()

@SinceKotlin("2.5")
@ExperimentalUnicodeApi
public actual fun CodePoint.isLowerCase(): Boolean = bmp("isLowerCase").isLowerCase()

@SinceKotlin("2.5")
@ExperimentalUnicodeApi
public actual fun CodePoint.isUpperCase(): Boolean = bmp("isUpperCase").isUpperCase()

@SinceKotlin("2.5")
@ExperimentalUnicodeApi
public actual fun CodePoint.isTitleCase(): Boolean = bmp("isTitleCase").isTitleCase()

@SinceKotlin("2.5")
@ExperimentalUnicodeApi
public actual fun CodePoint.isWhitespace(): Boolean =
    // Unicode assigns no White_Space code points outside the BMP.
    isBasic && code.toChar().isWhitespace()
