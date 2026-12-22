fun size(m: Map<String, Long>?): Long? = m?.get("a")

fun main() {
    println(size(mapOf("a" to 5L)))
}
