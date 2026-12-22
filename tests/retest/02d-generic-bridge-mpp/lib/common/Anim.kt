package anim

interface AnimationVector
class AnimationVector1D(var v: Float) : AnimationVector
interface TwoWayConverter<T, V : AnimationVector> { val convertToVector: (T) -> V }
interface VectorizedAnimationSpec<V : AnimationVector> { val isInfinite: Boolean }
interface VectorizedFiniteAnimationSpec<V : AnimationVector> : VectorizedAnimationSpec<V> { override val isInfinite: Boolean get() = false }
interface VectorizedDurationBasedAnimationSpec<V : AnimationVector> : VectorizedFiniteAnimationSpec<V> { val durationMillis: Int }

interface AnimationSpec<T> {
    fun <V : AnimationVector> vectorize(converter: TwoWayConverter<T, V>): VectorizedAnimationSpec<V>
}
interface FiniteAnimationSpec<T> : AnimationSpec<T> {
    override fun <V : AnimationVector> vectorize(converter: TwoWayConverter<T, V>): VectorizedFiniteAnimationSpec<V>
}
interface DurationBasedAnimationSpec<T> : FiniteAnimationSpec<T> {
    override fun <V : AnimationVector> vectorize(converter: TwoWayConverter<T, V>): VectorizedDurationBasedAnimationSpec<V>
}

class VectorizedSpringSpec<V : AnimationVector>(val dampingRatio: Float, val stiffness: Float, val threshold: V?) : VectorizedFiniteAnimationSpec<V>
class VectorizedTweenSpec<V : AnimationVector>(override val durationMillis: Int) : VectorizedDurationBasedAnimationSpec<V>

class SpringSpec<T>(val dampingRatio: Float = 1f, val stiffness: Float = 1500f, val visibilityThreshold: T? = null) :
    FiniteAnimationSpec<T> {
    override fun <V : AnimationVector> vectorize(converter: TwoWayConverter<T, V>): VectorizedSpringSpec<V> =
        VectorizedSpringSpec(dampingRatio, stiffness, converter.convert(visibilityThreshold))
}
class TweenSpec<T>(val durationMillis: Int = 300) : DurationBasedAnimationSpec<T> {
    override fun <V : AnimationVector> vectorize(converter: TwoWayConverter<T, V>): VectorizedTweenSpec<V> = VectorizedTweenSpec(durationMillis)
}
private fun <T, V : AnimationVector> TwoWayConverter<T, V>.convert(data: T?): V? = if (data == null) null else convertToVector(data)

expect fun platformName(): String
