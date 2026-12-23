// A reified function passes its T = Int? on to `<reified U : Any> f(value: U?)`: U has to be Int, but it is Int? there.
inline fun <reified U : Any> kind(value: U?): String = when (U::class) {
    Int::class -> "Int"
    Boolean::class -> "Boolean"
    String::class -> "String"
    else -> "other"
}
inline fun <reified T> outer(value: T): String = kind(value)
fun nullable(): Int? = 1

fun main() {
    check("Int?", "Int") { outer<Int?>(1) }
    check("Boolean?", "Boolean") { outer<Boolean?>(true) }
    check("control: Int", "Int") { outer<Int>(1) }
    check("control: String?", "String") { outer<String?>("x") }
    check("control: direct call", "Int") { kind(nullable()) }
    finish()
}
