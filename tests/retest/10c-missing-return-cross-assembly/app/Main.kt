import lib.*

// kotlinx-io's own inline helpers live in another assembly than ktor's callers.
fun read(): Int { readHead { return it + 1 } }

fun main() {
    check("lambda always returns, imported contract", 10) { read() }
    finish()
}
