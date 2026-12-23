// What builds in place of 90.
interface Later { fun run(): String }
inline fun later(crossinline block: () -> String): Later = object : Later { override fun run(): String = block() }
fun outer(make: () -> Later): String = make().run()

fun direct(greeting: String): String {
    fun one(name: String): String = later { "$greeting $name" }.run()
    return one("Ann")
}
fun copied(greeting: String): String {
    fun one(name: String): String { val own = greeting; return outer { later { "$own $name" } } }
    return one("Bob")
}
fun copiedInside(greeting: String): String {
    fun one(name: String): String = outer { val own = greeting; later { "$own $name" } }
    return one("Cem")
}
fun parameter(greeting: String): String {
    fun one(own: String, name: String): String = outer { later { "$own $name" } }
    return one(greeting, "Dan")
}
fun lambda(greeting: String): String {
    val one = { name: String -> outer { later { "$greeting $name" } } }
    return one("Eve")
}

fun main() {
    check("without a lambda between them", "hello Ann") { direct("hello") }
    check("a copy in the local function", "hello Bob") { copied("hello") }
    check("a copy in the lambda", "hello Cem") { copiedInside("hello") }
    check("the value as a parameter", "hello Dan") { parameter("hello") }
    check("a lambda in place of the local function", "hello Eve") { lambda("hello") }
    finish()
}
