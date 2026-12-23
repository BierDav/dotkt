// What builds in place of 92 and 92c.
fun ask(answer: (String) -> String): String = answer("Ann")

fun allArguments(greeting: String): String {
    fun one(name: String, first: String = greeting): String = "$first $name"
    return ask { one(it, "hi") }
}
fun mentioned(greeting: String): String {
    fun one(name: String, first: String = greeting): String = "$first $name"
    return ask { greeting + " and " + one(it) }
}
fun direct(greeting: String): String {
    fun one(name: String, first: String = greeting): String = "$first $name"
    return one("Bob")
}
fun inline(greeting: String): String {
    fun one(name: String, first: String = greeting): String = "$first $name"
    return "Cem".let { one(it) }
}
fun constant(greeting: String): String {
    fun one(name: String, end: String = "!"): String = "$greeting $name$end"
    return ask { one(it) }
}
fun referenceWithoutCapture(): String {
    fun one(name: String, first: String = "hi"): String = "$first $name"
    return ask(::one)
}
fun referenceWithoutDefault(greeting: String): String {
    fun one(name: String): String = "$greeting $name"
    return ask(::one)
}

fun main() {
    check("the argument is given", "hi Ann") { allArguments("hello") }
    check("the lambda reads the value too", "hello and hello Ann") { mentioned("hello") }
    check("a direct call", "hello Bob") { direct("hello") }
    check("in an inline function's lambda", "hello Cem") { inline("hello") }
    check("the value is read in the body, the default is a constant", "hello Ann!") { constant("hello") }
    check("a reference, nothing captured", "hi Ann") { referenceWithoutCapture() }
    check("a reference, no default", "hello Ann") { referenceWithoutDefault("hello") }
    finish()
}
