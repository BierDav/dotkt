// A covariant override of a generic interface method, whose narrowed return class has a lateinit property of its own
// type parameter: TypeLoadException "Method 'make' in type 'Impl`1' ... does not have an implementation"
// (Compose AnimationCore, SpringSpec.vectorize). `private var value: V? = null` instead of lateinit works.
interface Vec
class Vec1(val v: Int) : Vec
interface Conv<T, V : Vec> { val to: (T) -> V }
object IntConv : Conv<Int, Vec1> { override val to: (Int) -> Vec1 = { Vec1(it) } }

interface Result<V : Vec> { val id: Int }
class Narrow<V : Vec> : Result<V> { private lateinit var value: V; override val id: Int get() = 7 }

interface Spec<T> { fun <V : Vec> make(conv: Conv<T, V>): Result<V> }
class Impl<T> : Spec<T> { override fun <V : Vec> make(conv: Conv<T, V>): Narrow<V> = Narrow() }

fun main() {
    check("covariant generic override", 7) { val s: Spec<Int> = Impl<Int>(); s.make(IntConv).id }
    finish()
}
