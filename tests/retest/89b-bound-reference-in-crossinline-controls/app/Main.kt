// What builds in place of 89.
class Door(val name: String) { fun open(visitor: String): String = "$name opens for $visitor" }
interface Later { fun run(): String }
inline fun later(crossinline block: () -> String): Later = object : Later { override fun run(): String = block() }
inline fun now(crossinline block: () -> String): String = block()

fun main() {
    val door = Door("front")
    check("a lambda", "front opens for Ann") { later { "Ann".let { door.open(it) } }.run() }
    check("the reference made before the call", "front opens for Bob") { val open = door::open; later { "Bob".let(open) }.run() }
    check("a reference to a property", "front") { later { val name = door::name; name() }.run() }
    check("the inline function calls the parameter itself", "front opens for Eve") { now { "Eve".let(door::open) } }
    finish()
}
