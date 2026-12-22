// Like 43a, with the result of a generic call as the argument.
import Net.Api

var on = true
val next: (Int) -> Int = { it + 1 }

fun main() {
    check("takeIf", 2) { Api.Call(next.takeIf { on }) }
    check("firstOrNull", 2) { Api.Call(listOf(next).firstOrNull()) }
    check("control: not nullable", 2) { Api.Call(next) }
    finish()
}
