// `item < 14` after `item is Int`, when the type of `item` is the common supertype of Int and String (Comparable<*>).
class Loader<V : Any>(val list: List<V>) { fun count(predicate: (item: V) -> Boolean) = list.count { predicate(it) } }
fun mixed() = Loader(listOf(1, 13, 14, 18, "sep"))

fun main() {
    check("!is Int || <", 3) { mixed().count { item -> item !is Int || item < 14 } }
    check("is Int && >", 2) { mixed().count { item -> item is Int && item > 13 } }
    check("is Int && ==", 1) { mixed().count { item -> item is Int && item + 1 == 14 } }
    check("Comparable<*>", true) { val c: Comparable<*> = 5; c is Int && c < 14 }
    check("control: Any", 3) { listOf<Any>(1, 13, 14, 18, "sep").count { it !is Int || it < 14 } }
    finish()
}
