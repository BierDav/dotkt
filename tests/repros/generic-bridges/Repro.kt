// Repro for TypeLoadException "Method 'vectorize' in type SpringSpec`1 does not have an implementation"
// (AnimationCore, compose-multiplatform-core v1.13.0). NOT yet run locally (time box); build with kotc as one
// assembly, then load SpringSpec<Float> (e.g. call main()).
package repro

interface AnimationVector
class AnimationVector1D(var v: Float) : AnimationVector
interface TwoWayConverter<T, V : AnimationVector> { val convertToVector: (T) -> V }
interface VectorizedAnimationSpec<V : AnimationVector> { val isInfinite: Boolean }
interface VectorizedFiniteAnimationSpec<V : AnimationVector> : VectorizedAnimationSpec<V> { override val isInfinite: Boolean get() = false }
class VectorizedSpringSpec<V : AnimationVector>(val dampingRatio: Float = 1f, val stiffness: Float = 1500f) : VectorizedFiniteAnimationSpec<V>

interface AnimationSpec<T> {
    fun <V : AnimationVector> vectorize(converter: TwoWayConverter<T, V>): VectorizedAnimationSpec<V>
}
interface FiniteAnimationSpec<T> : AnimationSpec<T> {
    override fun <V : AnimationVector> vectorize(converter: TwoWayConverter<T, V>): VectorizedFiniteAnimationSpec<V>
}
class SpringSpec<T>(val dampingRatio: Float = 1f, val stiffness: Float = 1500f, val visibilityThreshold: T? = null) :
    FiniteAnimationSpec<T> {
    override fun <V : AnimationVector> vectorize(converter: TwoWayConverter<T, V>): VectorizedSpringSpec<V> =
        VectorizedSpringSpec(dampingRatio, stiffness)
}

fun main() {
    val conv = object : TwoWayConverter<Float, AnimationVector1D> { override val convertToVector = { f: Float -> AnimationVector1D(f) } }
    val spec: AnimationSpec<Float> = SpringSpec<Float>()
    println(spec.vectorize(conv).isInfinite)                      // grand-interface slot
    println((spec as FiniteAnimationSpec<Float>).vectorize(conv).isInfinite) // parent-interface slot
}
