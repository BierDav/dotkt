// A composable is skipped when only an enum parameter changes that is nullable or has a default. The Compose compiler
// plugin generates `if (x == null) -1 else x.ordinal` without a cast on x: bug 26 in generated code.
import androidx.compose.runtime.*
import kotlin.coroutines.EmptyCoroutineContext

val seen = ArrayList<String>()

enum class Level { DEBUG, INFO, WARN }

@Composable fun Plain(level: Level) { seen.add("plain $level") }
@Composable fun Nullable(level: Level?) { seen.add("nullable $level") }
@Composable fun WithDefault(level: Level = Level.INFO) { seen.add("default $level") }

fun content(level: Level): @Composable () -> Unit = { Plain(level); Nullable(level); WithDefault(level) }

class NoApplier : AbstractApplier<Unit>(Unit) {
    override fun insertTopDown(index: Int, instance: Unit) {}
    override fun insertBottomUp(index: Int, instance: Unit) {}
    override fun remove(index: Int, count: Int) {}
    override fun move(from: Int, to: Int, count: Int) {}
    override fun onClear() {}
}

fun main() {
    val composition = Composition(NoApplier(), Recomposer(EmptyCoroutineContext))
    for (level in Level.entries) composition.setContent(content(level))
    fun levels(kind: String) = seen.filter { it.startsWith(kind) }.map { it.substringAfter(' ') }
    check("nullable", listOf("DEBUG", "INFO", "WARN")) { levels("nullable") }
    check("with a default", listOf("DEBUG", "INFO", "WARN")) { levels("default") }
    check("control: neither", listOf("DEBUG", "INFO", "WARN")) { levels("plain") }
    finish()
}
