// 02e with a second trigger: the return class passes its type parameter to a generic function. Declaring the interface's
// return type (Result<V>) on the override works, with either trigger.
interface Vec { fun make(): Vec; fun size(): Int }
@Suppress("UNCHECKED_CAST") fun <T : Vec> T.fresh(): T = make() as T
class Vec1(val v: Int) : Vec { override fun make(): Vec = Vec1(0); override fun size(): Int = 1 }
interface Conv<T, V : Vec> { val to: (T) -> V }
object IntConv : Conv<Int, Vec1> { override val to: (Int) -> Vec1 = { Vec1(it) } }

interface Result<V : Vec> { val id: Int }
class Narrow<V : Vec> : Result<V> { fun f(d: V): V = d.fresh(); override val id: Int get() = 7 }

interface Spec<T> { fun <V : Vec> make(conv: Conv<T, V>): Result<V> }
class Impl<T> : Spec<T> { override fun <V : Vec> make(conv: Conv<T, V>): Narrow<V> = Narrow() }
class WideReturn<T> : Spec<T> { override fun <V : Vec> make(conv: Conv<T, V>): Result<V> = Narrow() }

fun main() {
    check("control: override declares the wide return type", 7) { val s: Spec<Int> = WideReturn<Int>(); s.make(IntConv).id }
    check("covariant generic override", 7) { val s: Spec<Int> = Impl<Int>(); s.make(IntConv).id }
    finish()
}
