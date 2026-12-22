// `buffer[i] += x` on a stackBuffer: kotc stops with `Instance call on … kotlin.clr.StackBuffer … has no selection`.
import kotlin.clr.stackBuffer

fun main() {
    check("control: plain assignment", 3) { stackBuffer<Int, Int>(2) { b -> b[0] = 1; b[0] = b[0] + 2; b[0] } }
    check("+=", 3) { stackBuffer<Int, Int>(2) { b -> b[0] = 1; b[0] += 2; b[0] } }
    finish()
}
