import lib.*

// The argument of a crossinline parameter reads a member that returns T of a generic class from another assembly, as in `onDispose { state.value }`: build error.
interface Later { fun run(): String }
inline fun later(crossinline block: () -> String): Later = object : Later { override fun run(): String = block() }

fun screen(cell: Cell<String>): String = later { cell.value }.run()

fun main() {
    check("the property", "text") { screen(Cell("text")) }
    finish()
}
