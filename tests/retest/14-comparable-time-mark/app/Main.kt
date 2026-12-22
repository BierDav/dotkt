// New on 0.9.41 (0.9.37 builds it): bir2cir "The selected reference declaration kotlin.Comparable`1.compareTo(T) has no
// shipped counterpart". ComparableTimeMark overrides compareTo with a default body. Blocks kotlinx-datetime (Clock.kt).
import kotlin.time.*
import kotlin.time.Duration.Companion.seconds
private class Mark(private val at: Duration) : ComparableTimeMark {
    override fun elapsedNow(): Duration = 10.seconds - at
    override fun plus(duration: Duration): ComparableTimeMark = Mark(at + duration)
    override fun minus(duration: Duration): ComparableTimeMark = Mark(at - duration)
    override fun minus(other: ComparableTimeMark): Duration = at - (other as Mark).at
    override fun equals(other: Any?): Boolean = other is Mark && other.at == at
    override fun hashCode(): Int = at.hashCode()
}
fun main() {
    check("ComparableTimeMark.compareTo", true) { Mark(2.seconds) > Mark(1.seconds) }
    finish()
}
