class Event<T>(val v: T)
class Holder<T : Any>(val lists: ArrayList<ArrayList<Event<T>>>)

fun main() {
    val lists = ArrayList<ArrayList<Event<Int>>>()
    lists.add(arrayListOf(Event(3)))
    check("nested ArrayList", 3) { Holder(lists).lists[0][0].v }
    finish()
}
