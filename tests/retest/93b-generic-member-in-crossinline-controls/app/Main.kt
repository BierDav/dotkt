import lib.*

// What builds in place of 93.
interface Later { fun run(): String }
inline fun later(crossinline block: () -> String): Later = object : Later { override fun run(): String = block() }
inline fun now(crossinline block: () -> String): String = block()
class Own<T>(val value: T)

fun before(cell: Cell<String>): String { val read = { cell.value }; return later { read() }.run() }
fun direct(cell: Cell<String>): String = now { cell.value }
fun notT(cell: Cell<String>): String = later { cell.size().toString() }.run()
fun written(cell: Cell<String>): String { later { cell.value = "new"; "" }.run(); return cell.value }
fun notGeneric(text: Text): String = later { text.value }.run()
fun ownClass(own: Own<String>): String = later { own.value }.run()
fun standard(pair: Pair<String, Int>): String = later { pair.first }.run()
fun function(cell: Cell<String>): String = later { valueOf(cell) }.run()

fun main() {
    check("a lambda made before the call", "text") { before(Cell("text")) }
    check("the inline function calls the parameter itself", "text") { direct(Cell("text")) }
    check("a member with another return type", "4") { notT(Cell("text")) }
    check("the property is only written", "new") { written(Cell("text")) }
    check("a class that isn't generic", "text") { notGeneric(Text("text")) }
    check("a class of the same assembly", "text") { ownClass(Own("text")) }
    check("a class of the standard library", "text") { standard("text" to 1) }
    check("a generic function that reads it", "text") { function(Cell("text")) }
    finish()
}
