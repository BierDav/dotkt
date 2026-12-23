// A lambda calls a local function without its default argument, and the default reads a value of the outer function: build error.
fun ask(answer: (String) -> String): String = answer("Ann")

fun greet(greeting: String): String {
    fun one(name: String, first: String = greeting): String = "$first $name"
    return ask { one(it) }
}

fun main() {
    check("the default in a lambda", "hello Ann") { greet("hello") }
    finish()
}
