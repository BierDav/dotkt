object Registry {
    val first = "a"
    val all = listAll()
}

fun listAll(): List<String> = listOf(Registry.first)

fun main() {
    println(Registry.all)
}
