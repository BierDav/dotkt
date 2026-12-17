/*
 * CLR actuals for Kotlin 2.5.0's kotlin.text.unicode code-point casing.
 * Shape follows upstream native-wasm/common-non-jvm CodePointCasing.kt (Apache-2.0); supplementary code points
 * fail loudly until the CLR Unicode tables are refreshed to v2.5.0 (see CodePointPropertiesClr.kt).
 */

package kotlin.text.unicode

@OptIn(ExperimentalUnicodeApi::class)
private fun CodePoint.bmpForCasing(api: String): Char {
    if (!isBasic) throw NotImplementedError(
        "CodePoint.$api for supplementary code point U+${code.toString(16).uppercase()} needs the Kotlin 2.5.0 Unicode tables on CLR"
    )
    return code.toChar()
}

@SinceKotlin("2.5")
@ExperimentalUnicodeApi
public actual fun CodePoint.lowercase(): String = bmpForCasing("lowercase").lowercase()

@SinceKotlin("2.5")
@ExperimentalUnicodeApi
public actual fun CodePoint.lowercaseCodePoint(): CodePoint = bmpForCasing("lowercaseCodePoint").lowercaseChar().toCodePoint()

@SinceKotlin("2.5")
@ExperimentalUnicodeApi
public actual fun CodePoint.uppercase(): String = bmpForCasing("uppercase").uppercase()

@SinceKotlin("2.5")
@ExperimentalUnicodeApi
public actual fun CodePoint.uppercaseCodePoint(): CodePoint = bmpForCasing("uppercaseCodePoint").uppercaseChar().toCodePoint()

@SinceKotlin("2.5")
@ExperimentalUnicodeApi
public actual fun CodePoint.titlecaseCodePoint(): CodePoint = bmpForCasing("titlecaseCodePoint").titlecaseChar().toCodePoint()
