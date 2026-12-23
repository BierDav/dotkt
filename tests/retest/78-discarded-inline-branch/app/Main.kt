// The inline call discards the result. One arm calls a function returning Unit.
inline fun discard(block: () -> Any?) { block() }
inline fun keep(block: () -> Any?) { val result = block() }
private var calls = 0
fun touch() { calls++ }

fun branch(flag: Boolean) { discard { if (flag) "unused" else touch() } }
fun stored(flag: Boolean) { keep { if (flag) "unused" else touch() } }
fun explicit(flag: Boolean) { discard { if (flag) "unused" else touch(); Unit } }
fun ordinary() { discard { touch() } }

fun main() {
    check("discarded inline branch", 1) { calls = 0; branch(false); calls }
    check("control: stored", 1) { calls = 0; stored(false); calls }
    check("control: trailing Unit", 1) { calls = 0; explicit(false); calls }
    check("control: no branch", 1) { calls = 0; ordinary(); calls }
    finish()
}
