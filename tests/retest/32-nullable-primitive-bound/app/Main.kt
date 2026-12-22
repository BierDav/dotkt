// A function with `T : Int?` called with an Int: VerificationException, because the bound becomes a `Nullable<int>` constraint
// that `int` does not meet.
fun <T : Int?> same(t: T): T = t
fun <T : Int?> choose(a: Int?, t: T): Int? = a ?: t
fun <T : Int> notNull(t: T): T = t
fun <T : Number?> number(t: T): T = t

fun main() {
    check("T : Int?", 5) { same(5) }
    check("T : Int?, null", null) { same<Int?>(null) }
    check("a ?: t", 5) { choose(null, 5) }
    check("control: T : Int", 5) { notNull(5) }
    check("control: T : Number?", 5) { number(5) }
    finish()
}
