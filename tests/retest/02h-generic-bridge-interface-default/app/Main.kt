// 02e with the covariant override as a default method of an interface (Compose FloatAnimationSpec). ILVerify does not
// report this one; it only fails when Impl is loaded.
interface Vec
class Vec1(val v: Int) : Vec
interface Conv<T, V : Vec> { val to: (T) -> V }
object IntConv : Conv<Int, Vec1> { override val to: (Int) -> Vec1 = { Vec1(it) } }

interface Result<V : Vec> { val id: Int }
class Narrow<V : Vec> : Result<V> { private lateinit var value: V; override val id: Int get() = 7 }

interface Spec<T> { fun <V : Vec> make(conv: Conv<T, V>): Result<V> }
interface IntSpec : Spec<Int> { override fun <V : Vec> make(conv: Conv<Int, V>): Narrow<V> = Narrow() }
class Impl : IntSpec

fun main() {
    check("covariant generic override", 7) { val s: Spec<Int> = Impl(); s.make(IntConv).id }
    finish()
}
