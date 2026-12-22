// 34b in a published library: PausedComposition keeps its state, an enum, in an atomicfu AtomicRef and moves it on with
// compareAndSet. That never succeeds, so resume() throws and nothing is composed.
import androidx.compose.runtime.*
import kotlinx.atomicfu.atomic
import kotlinx.atomicfu.update
import kotlinx.coroutines.Dispatchers

enum class Level { A, B }

class Nodes : AbstractApplier<MutableList<Any>>(mutableListOf()) {
    override fun insertTopDown(index: Int, instance: MutableList<Any>) { current.add(index, instance) }
    override fun insertBottomUp(index: Int, instance: MutableList<Any>) {}
    override fun remove(index: Int, count: Int) {}
    override fun move(from: Int, to: Int, count: Int) {}
    override fun onClear() { root.clear() }
}

@Composable fun Content() { ComposeNode<MutableList<Any>, Nodes>(factory = { mutableListOf() }, update = {}) }
fun limit(): () -> Unit { var n = 0; return { if (++n > 1000) throw IllegalStateException("no success after 1000 tries") } }

val level = atomic(Level.A)
val updated = atomic(Level.A)

fun main() {
    check("atomicfu compareAndSet", true) { level.compareAndSet(Level.A, Level.B) }
    check("atomicfu update", "B") { val l = limit(); updated.update { l(); Level.B }; updated.value.toString() }
    val recomposer = Recomposer(Dispatchers.Unconfined)
    check("control: ordinary composition, nodes", 1) { val n = Nodes(); Composition(n, recomposer).setContent { Content() }; n.root.size }
    val nodes = Nodes()
    val paused = PausableComposition(nodes, recomposer).setPausableContent { Content() }
    check("resume", true) { paused.resume { false } }
    check("apply, nodes", 1) { paused.apply(); nodes.root.size }
    finish()
}
