import repro.*

fun main() {
    check("actual-only abstract member", 7) { val b: Base = Leaf(7); b.payload }
    finish()
}
