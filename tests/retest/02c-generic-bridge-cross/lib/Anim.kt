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
