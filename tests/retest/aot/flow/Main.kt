import kotlinx.coroutines.flow.*

data class Holder(val data: Map<String, Any?>?)

fun run(case: String): Any? = when (case) {
    "flow-update" -> { val f = MutableStateFlow(mapOf<String, Long>()); f.update { it + ("a" to 1L) }; f.update { it + ("a" to 1L) }; f.value }
    "flow-value" -> { val f = MutableStateFlow(mapOf("a" to 1L)); f.value = mapOf("a" to 1L); f.value }
    "flow-set" -> { val f = MutableStateFlow(setOf<String>()); f.update { it + "a" }; f.update { it + "a" }; f.value }
    "data-class" -> Holder(mapOf("a" to 1)) == Holder(mapOf("a" to 1))
    else -> "?"
}
fun main(args: Array<String>) { println(run(args[0])) }
