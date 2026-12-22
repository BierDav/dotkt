fun pick(list: List<String>, text: String): String? =
    list[text.toIntOrNull() ?: return null]

fun main() {
    println(pick(listOf("a", "b"), "1"))
}
