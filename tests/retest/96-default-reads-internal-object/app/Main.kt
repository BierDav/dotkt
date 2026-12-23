import lib.*

// The default arguments are evaluated here, in the calling assembly, which may not read the library's internal types.
fun main() {
    check("constructor, lambda from an internal object", "hello you") { Greeter().greet("you") }
    check("function, text from an internal object", "hello") { greeting() }
    check("private object", 7) { fromPrivateObject() }
    check("internal class", 3) { fromInternalClass() }
    finish()
}
