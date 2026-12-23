import lib.*

fun main() {
    check("reference to an internal function", "YOU") { Speaker().say("you") }
    finish()
}
