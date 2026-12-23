import kotlin.reflect.KClass

class Outer { class Inner; interface Other { class Third } }
fun nameOf(type: KClass<*>) = type.qualifiedName

fun main() {
    check("literal", "Outer.Inner") { Outer.Inner::class.qualifiedName }
    check("KClass in a parameter", "Outer.Inner") { nameOf(Outer.Inner::class) }
    check("KClass of a value", "Outer.Other.Third") { val v: Any = Outer.Other.Third(); v::class.qualifiedName }
    check("simple name", "Inner") { nameOf(Outer.Inner::class).let { Outer.Inner::class.simpleName } }
    finish()
}
