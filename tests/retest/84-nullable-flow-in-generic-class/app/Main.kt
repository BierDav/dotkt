import kotlinx.coroutines.flow.*
class Bus<T : Any>(initial: T? = null) {
    private val state = MutableStateFlow(Pair(0, initial))
    val flow = state.mapNotNull { it.second }
}

fun main() {
    check("mapNotNull on a generic property", "a") { kotlinx.coroutines.runBlocking { Bus("a").flow.first() } }
    finish()
}
