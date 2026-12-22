import lib.*

// 02e with the interfaces in another assembly.
class Narrow<V : Vec> : Result<V> { private lateinit var value: V; override val id: Int get() = 7 }

class Impl<T> : Spec<T> { override fun <V : Vec> make(conv: Conv<T, V>): Narrow<V> = Narrow() }

fun main() {
    check("covariant generic override", 7) { val s: Spec<Int> = Impl<Int>(); s.make(IntConv).id }
    finish()
}
