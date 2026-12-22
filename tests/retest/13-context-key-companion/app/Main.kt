import kotlin.coroutines.*
import kotlinx.coroutines.*

// 0.9.37 kotc: "cannot infer type for type parameter 'E'" at coroutineContext[InfiniteAnimationPolicy] (Compose AnimationCore).
interface Policy : CoroutineContext.Element {
    val scale: Float
    override val key: CoroutineContext.Key<*> get() = Policy
    companion object Key : CoroutineContext.Key<Policy>
}
class Fixed(override val scale: Float) : Policy

suspend fun current(): Float = coroutineContext[Policy]?.scale ?: 1f
val CoroutineContext.scale: Float get() = this[Policy]?.scale ?: 1f

fun main() {
    check("coroutineContext[Companion key]", 2f) { runBlocking(Fixed(2f)) { current() } }
    check("this[Companion key]", 3f) { Fixed(3f).scale }
    finish()
}
