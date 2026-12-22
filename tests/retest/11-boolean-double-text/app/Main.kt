// Documented in docs/user/kotlin-on-clr-differences.md; this only records what the SDK prints. PASS = Kotlin/JVM text.
data class Seg(val start: Double)

fun main() {
    val flag = true
    check("Boolean template", "true") { "$flag" }
    check("Boolean.toString()", "true") { flag.toString() }
    check("Double template", "4.0") { "${4.0}" }
    check("Float.toString()", "1.0") { 1f.toString() }
    check("collection", "[false, 2.0]") { listOf<Any>(false, 2.0).toString() }
    check("data class", "Seg(start=0.0)") { Seg(0.0).toString() }
    finish()
}
