import lib.*

// Int over Int? in a class whose base class is in another assembly: whoever has the base type gets the base class's value.
class Mine : Body() {
    override val length: Long = 3
    override val flag: Boolean = true
    override fun size(): Int = 4
    override val name: String = "n"
}
class Same : Body() { override val length: Long? = 6 }
class Param(override val length: Long) : Body()
class Direct(override val length: Long) : HasLength

fun main() {
    val body: Body = Mine()
    check("Long over Long?", 3L) { body.length }
    check("read in the library", 3L) { lengthOf(body) }
    check("Boolean over Boolean?", true) { body.flag }
    check("fun Int over Int?", 4) { body.size() }
    check("constructor property", 9L) { lengthOf(Param(9)) }
    check("object expression", 11L) { lengthOf(object : Body() { override val length: Long = 11 }) }
    check("control: String over String?", "n") { body.name }
    check("control: same type", 6L) { lengthOf(Same()) }
    check("control: interface", 1L) { (Direct(1) as HasLength).length }
    check("control: own type", 3L) { Mine().length }
    finish()
}
