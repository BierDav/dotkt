// A reference to a local function that has a default argument and reads a value of the outer function: build error.
fun ask(answer: (String) -> String): String = answer("Ann")

fun greet(greeting: String): String {
    fun one(name: String, end: String = "!"): String = "$greeting $name$end"
    return ask(::one)
}

fun main() {
    check("the reference", "hello Ann!") { greet("hello") }
    finish()
}
