package lib

abstract class Body {
    open val length: Long? get() = null
    open val flag: Boolean? get() = null
    open val name: String? get() = null
    open fun size(): Int? = null
}
interface HasLength { val length: Long? }
fun lengthOf(body: Body): Long? = body.length
