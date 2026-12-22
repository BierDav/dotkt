// Bug 7 reduced. ILVerify on DotKtX.Kotlinx.DateTime.dll (0.9.37): PathStackUnexpected in IncompleteLocalTime.toLocalTime()
// ("found Int32, expected Nullable<int32>") and in the Incomplete*.toString() methods ("found Int32, expected string").
// One class per shape: the JIT rejects each method on its own (InvalidProgramException).
class Fields(var hour: Int? = null, var hourOfAmPm: Int? = null, var pm: Boolean? = null) {
    // IncompleteLocalTime.toLocalTime(), unchanged in shape
    fun toHour(): Int {
        val hour: Int = hour?.let { hour ->
            hourOfAmPm?.let { require((hour + 11) % 12 + 1 == it) { "inconsistent" } }
            hour
        } ?: hourOfAmPm?.let { h ->
            pm?.let { pm -> h.let { if (it == 12) 0 else it } + if (pm) 12 else 0 }
        } ?: throw IllegalStateException("missing hour")
        return hour
    }
    fun letLetThrow(): Int = hour?.let { it } ?: hourOfAmPm?.let { h -> pm?.let { p -> if (p) h + 12 else h } } ?: throw IllegalStateException("missing")
    fun nestedLet(): Int? = hourOfAmPm?.let { h -> pm?.let { p -> if (p) h + 12 else h } }
    fun letOrLet(): Int? = hour?.let { it } ?: hourOfAmPm?.let { it }
    fun letOrNested(): Int? = hour?.let { it } ?: hourOfAmPm?.let { h -> pm?.let { h } }
    fun plainElvis(): Int? = hour ?: hourOfAmPm
    fun template(): String = "${hour ?: "??"}"
    fun mixed(): Any = hour ?: "??"
    fun templateIf(): String = "${if (hour != null) hour else "??"}"
    fun templateLet(): String = "${hour?.let { it + 1 } ?: "??"}"
}

fun pick(a: Int?, b: Long): Any = a ?: b

fun main() {
    val a = Fields(hour = 14, hourOfAmPm = 2, pm = true)
    val b = Fields(hourOfAmPm = 2, pm = true)
    check("toLocalTime shape, first branch", 14) { a.toHour() }
    check("toLocalTime shape, second branch", 14) { b.toHour() }
    check("let ?: let-let ?: throw", 14) { b.letLetThrow() }
    check("let-let", 14) { b.nestedLet() }
    check("let ?: let", 14) { a.letOrLet() }
    check("let ?: let-let", 2) { b.letOrNested() }
    check("Int? ?: Int?", 2) { b.plainElvis() }
    check("template Int? ?: String, value", "14") { a.template() }
    check("template Int? ?: String, null", "??") { b.template() }
    check("Int? ?: String as Any", 14) { a.mixed() }
    check("template if/else", "14") { a.templateIf() }
    check("template let ?: String", "15") { a.templateLet() }
    check("Int? ?: Long as Any", 4294967296L) { pick(null, 4294967296L) }
    finish()
}
