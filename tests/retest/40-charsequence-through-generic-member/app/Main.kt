// A generic member function called with a CharSequence that holds a String: InvalidCastException, String -> dotkt$CharSequence.
class Tool { fun <X> id(x: X): X = x }
fun <X> id(x: X): X = x

fun member(tool: Tool, text: CharSequence): CharSequence = tool.id(text)
fun topLevel(text: CharSequence): CharSequence = id(text)
fun string(tool: Tool, text: String): CharSequence = tool.id(text)

fun main() {
    check("member function", "x") { member(Tool(), "x").toString() }
    check("control: top-level function", "x") { topLevel("x").toString() }
    check("control: static type String", "x") { string(Tool(), "x").toString() }
    finish()
}
