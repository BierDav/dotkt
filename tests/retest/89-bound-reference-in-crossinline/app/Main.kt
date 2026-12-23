// A bound function reference written in the argument of a crossinline parameter that the inline function calls inside an object: build error.
class Door(private val name: String) { fun open(visitor: String): String = "$name opens for $visitor" }
interface Later { fun run(): String }
inline fun later(crossinline block: () -> String): Later = object : Later { override fun run(): String = block() }

fun main() {
    val door = Door("front")
    check("bound reference in the argument", "front opens for Ann") { later { "Ann".let(door::open) }.run() }
    finish()
}
