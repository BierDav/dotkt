// A default argument of a generic function that reads a star-projected list by index: kotc stops with `Captured Type does not have a
// classifier`.
fun <T> first(input: MutableList<T>, value: Any? = run { val x: MutableList<*> = input; x[0] }): Any? = value

fun main() {
    check("Int", 8) { first(mutableListOf(8)) }
    check("String", "a") { first(mutableListOf("a")) }
    finish()
}
