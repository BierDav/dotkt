// JVM prints:  true [false] Seg(start=0.0) 1.0 (true, 2.0)
// DotKt prints: True [False] Seg(start=0) 1 (True, 2)   (by design, docs/dotkt-semantics.md)
data class Seg(val start: Double)

fun main() {
    val flag = true
    println("$flag ${listOf(false)} ${Seg(0.0)} ${1.0f} ${Pair(true, 2.0)}")
}
