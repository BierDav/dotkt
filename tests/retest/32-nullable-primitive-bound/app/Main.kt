// A function with `T : Int?` called with an Int: VerificationException, because the bound becomes a `Nullable<int>` constraint
// that `int` does not meet. The same with an enum that becomes a CLR enum.
enum class Level { A, B }
enum class Weighted(val weight: Int) { A(1), B(2) }
fun <T : Int?> same(t: T): T = t
fun <T : Int?> choose(a: Int?, t: T): Int? = a ?: t
fun <T : Level?> level(t: T): T = t
fun <T : Level> levelNotNull(t: T): T = t
fun <T : Weighted?> weighted(t: T): T = t
fun <T : Int> notNull(t: T): T = t
fun <T : Number?> number(t: T): T = t

fun main() {
    check("T : Int?", 5) { same(5) }
    check("T : Int?, null", null) { same<Int?>(null) }
    check("a ?: t", 5) { choose(null, 5) }
    check("T : Level?", Level.B) { level(Level.B) }
    check("T : Level?, null", null) { level<Level?>(null) }
    check("control: T : Level", Level.B) { levelNotNull(Level.B) }
    check("control: T : Weighted?, an enum that is a class", Weighted.B) { weighted(Weighted.B) }
    check("control: T : Int", 5) { notNull(5) }
    check("control: T : Number?", 5) { number(5) }
    finish()
}
