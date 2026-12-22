import System.Net.Http.HttpRequestMessage

fun main() {
    val headers = HttpRequestMessage().Headers
    headers.Add("A", "1")
    for (entry in headers) println(entry.Key)
}
