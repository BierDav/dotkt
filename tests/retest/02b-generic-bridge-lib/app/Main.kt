import anim.*

// 0.9.37 (Compose AnimationCore): TypeLoadException: Method vectorize in type SpringSpec`1 does not have an implementation.
object FloatConverter : TwoWayConverter<Float, AnimationVector1D> { override val convertToVector: (Float) -> AnimationVector1D = { AnimationVector1D(it) } }

fun main() {
    check("SpringSpec, grandparent slot", false) { val s: AnimationSpec<Float> = SpringSpec<Float>(); s.vectorize(FloatConverter).isInfinite }
    check("SpringSpec, parent slot", false) { val s: FiniteAnimationSpec<Float> = SpringSpec<Float>(visibilityThreshold = 1f); s.vectorize(FloatConverter).isInfinite }
    check("SpringSpec, own", 1500f) { SpringSpec<Float>().vectorize(FloatConverter).stiffness }
    check("TweenSpec, great-grandparent slot", false) { val s: AnimationSpec<Float> = TweenSpec<Float>(); s.vectorize(FloatConverter).isInfinite }
    check("TweenSpec, parent slot", 300) { val s: DurationBasedAnimationSpec<Float> = TweenSpec<Float>(); s.vectorize(FloatConverter).durationMillis }
    finish()
}
