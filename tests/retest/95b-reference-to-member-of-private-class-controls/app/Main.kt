// What is right in place of 95.
private class Top(val url: String)
class Search {
    private class Hit(val url: String)
    internal class Shown(val url: String)

    fun lambda(): List<String> = listOf(Hit("a")).map { it.url }
    fun bound(): String { val hit = Hit("a"); val url: () -> String = hit::url; return url() }
    fun get(): String { val url = Hit::url; return url.get(Hit("a")) }
    fun internal(): List<String> = listOf(Shown("a")).map(Shown::url)
}

fun main() {
    check("a lambda", listOf("a")) { Search().lambda() }
    check("a bound reference", "a") { Search().bound() }
    check("get on the reference", "a") { Search().get() }
    check("an internal class", listOf("a")) { Search().internal() }
    check("a private class of the file", listOf("a")) { listOf(Top("a")).map(Top::url) }
    finish()
}
