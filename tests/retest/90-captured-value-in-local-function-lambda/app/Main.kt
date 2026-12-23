// A lambda in a local function, and in it the argument of a crossinline parameter that uses a value the local function captured: build error.
interface Later { fun run(): String }
inline fun later(crossinline block: () -> String): Later = object : Later { override fun run(): String = block() }
fun outer(make: () -> Later): String = make().run()

fun greet(greeting: String): String {
    fun one(name: String): String = outer { later { "$greeting $name" } }
    return one("Ann")
}

fun main() {
    check("the captured value in the argument", "hello Ann") { greet("hello") }
    finish()
}
