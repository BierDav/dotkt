import kotlin.time.*
import kotlin.time.Duration.Companion.seconds

class Mark(private val at: Duration) : ComparableTimeMark {
    override fun elapsedNow(): Duration = 10.seconds - at
    override fun plus(duration: Duration): ComparableTimeMark = Mark(at + duration)
    override fun minus(duration: Duration): ComparableTimeMark = Mark(at - duration)
    override fun minus(other: ComparableTimeMark): Duration = at - (other as Mark).at
    override fun equals(other: Any?): Boolean = other is Mark && other.at == at
    override fun hashCode(): Int = at.hashCode()
}

fun main() {
    println(Mark(2.seconds) > Mark(1.seconds))
}
