// `i as? Int` when i is already an `Int?`: the process ends with an access violation.
fun fromAny(i: Any?): Int? = i as? Int
fun plain(i: Int?): Int? = i?.minus(1)
fun cast(i: Int?): Int? = i as? Int
fun notNullable(i: Int): Int? = i as? Int
fun castAndCall(i: Int?): Int? = (i as? Int)?.minus(1)

fun main() {
    check("control: Any? as? Int", 5) { fromAny(5) }
    check("control: i?.minus(1)", 4) { plain(5) }
    check("Int as? Int", 5) { notNullable(5) }
    check("Int? as? Int, null", null) { cast(null) }
    check("Int? as? Int", 5) { cast(5) }
    check("(i as? Int)?.minus(1)", 4) { castAndCall(5) }
    finish()
}
