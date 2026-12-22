// A nullable Kotlin function value passed to a .NET delegate parameter: build error, `SAM conversion has no projected CLR delegate
// target or operand`.
import Net.Api

val next: (Int) -> Int = { it + 1 }
fun plain(f: (Int) -> Int): Int = Api.Call(f)
fun nullable(f: ((Int) -> Int)?): Int = Api.Call(f)

fun main() {
    check("nullable function", 2) { nullable(next) }
    check("null", -1) { nullable(null) }
    check("control: not nullable", 2) { plain(next) }
    finish()
}
