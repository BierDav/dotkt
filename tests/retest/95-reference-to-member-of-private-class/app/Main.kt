// A reference to a member of a private nested class, passed to a function: TypeAccessException when it is called.
class Search {
    private class Hit(val url: String, val rank: Int) { fun short(): String = url.take(1) }
    private val hits = listOf(Hit("second", 2), Hit("first", 1))

    fun urls(): List<String> = hits.map(Hit::url)
    fun sorted(): List<String> = hits.sortedBy(Hit::rank).map { it.url }
    fun short(): List<String> = hits.map(Hit::short)
}

fun main() {
    check("a property", listOf("second", "first")) { Search().urls() }
    check("a property in sortedBy", listOf("first", "second")) { Search().sorted() }
    check("a function", listOf("s", "f")) { Search().short() }
    finish()
}
