// CharSequence as a type argument: InvalidCastException, String -> dotkt$CharSequence, when the generic function is a member or in
// another assembly. `contains` returns false instead.
class Tool { fun <X> id(x: X): X = x }
fun <X> id(x: X): X = x

fun member(tool: Tool, text: CharSequence): CharSequence = tool.id(text)
fun topLevel(text: CharSequence): CharSequence = id(text)
fun string(tool: Tool, text: String): CharSequence = tool.id(text)

fun main() {
    val text: CharSequence = "x"
    val maybe: CharSequence? = text
    val list: List<CharSequence> = listOf(text, "yy")
    val map: MutableMap<Int, CharSequence> = HashMap(); map[1] = text
    check("member function", "x") { member(Tool(), "x").toString() }
    check("1 to text", 1) { (1 to text).second.length }
    check("requireNotNull", 1) { requireNotNull(maybe).length }
    check("by lazy", 1) { val z by lazy { text }; z.length }
    check("map.getValue", 1) { map.getValue(1).length }
    check("list + text", 3) { (list + text).size }
    check("filter", 1) { list.filter { it.length > 1 }.size }
    check("sortedBy", 1) { list.sortedBy { it.length }[0].length }
    check("contains", true) { list.contains(text) }
    check("control: top-level function in this project", "x") { topLevel("x").toString() }
    check("control: static type String", "x") { string(Tool(), "x").toString() }
    check("control: list[0], map[1]", 2) { list[0].length + map[1]!!.length }
    check("control: for, map", "3[1, 2]") { var n = 0; for (x in list) n += x.length; "$n" + list.map { it.length } }
    finish()
}
