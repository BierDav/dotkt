import System.Net.Http.HttpRequestMessage

// for over a .NET type that is IEnumerable<KeyValuePair<K, V>>.
fun main() {
    check("for over HttpHeaders", "A") {
        val headers = HttpRequestMessage().Headers
        headers.Add("A", "1")
        var names = ""
        for (entry in headers) names += entry.Key
        names
    }
    finish()
}
