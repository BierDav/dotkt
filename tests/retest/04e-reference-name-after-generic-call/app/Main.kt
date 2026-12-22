// `.name` of a function reference that went through a generic call: build error.
var on = true
fun top(x: Int): Int = x + 1

fun main() {
    check("takeIf", "top") { ::top.takeIf { on }?.name }
    check("let", "top") { ::top.let { it }.name }
    finish()
}
