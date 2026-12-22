val sizes: Map<String, Long>? = mapOf("a" to 5L)

fun plain(): Long? = sizes?.get("a")
fun viaRun(): Long? = run { sizes?.get("a") }

fun main() {
    println(plain())
    println(viaRun())
}
