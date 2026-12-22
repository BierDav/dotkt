package lib

interface Vec
class Vec1(val v: Int) : Vec
interface Conv<T, V : Vec> { val to: (T) -> V }
object IntConv : Conv<Int, Vec1> { override val to: (Int) -> Vec1 = { Vec1(it) } }

interface Result<V : Vec> { val id: Int }
interface Spec<T> { fun <V : Vec> make(conv: Conv<T, V>): Result<V> }
