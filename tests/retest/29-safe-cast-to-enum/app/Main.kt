// `x as? SomeEnum`: InvalidProgramException. An enum is a value type in .NET, but gets the code for references.
enum class Level { A, B }

fun level(a: Any?): Level? = a as? Level
fun day(a: Any?): System.DayOfWeek? = a as? System.DayOfWeek
fun workaround(a: Any?): Level? = if (a is Level) a else null
fun number(a: Any?): Int? = a as? Int

fun main() {
    check("enum", Level.B) { level(Level.B) }
    check("another type", null) { level("x") }
    check(".NET enum", System.DayOfWeek.Friday) { day(System.DayOfWeek.Friday) }
    check("control: is", Level.B) { workaround(Level.B) }
    check("control: Int", 5) { number(5) }
    finish()
}
