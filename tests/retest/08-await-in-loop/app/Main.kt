import kotlinx.coroutines.*
import System.Net.HttpListener
import System.Net.HttpListenerContext
import System.Net.Http.HttpClient
import System.Threading.Tasks.TaskCompletionSource1

// 0.9.37 (ktor smoke server): GetContextAsync().await() in a loop returned the first context again and again.
private fun paths(port: Int, next: suspend (HttpListener) -> HttpListenerContext): String {
    val listener = HttpListener()
    val url = "http://127.0.0.1:" + port + "/"
    listener.Prefixes!!.Add(url)
    listener.Start()
    val client = HttpClient()
    val seen = StringBuilder()
    try {
        runBlocking {
            withTimeout(20_000L) {
                var i = 0
                while (i < 3) {
                    val response = client.GetAsync(url + "r" + i)
                    val context = next(listener)
                    seen.append(context.Request!!.RawUrl).append(' ')
                    context.Response!!.Close()
                    response.await()
                    i++
                }
            }
        }
    } finally { listener.Close() }
    return seen.toString().trim()
}

private suspend fun direct(port: Int): String {
    val listener = HttpListener()
    val url = "http://127.0.0.1:" + port + "/"
    listener.Prefixes!!.Add(url)
    listener.Start()
    val client = HttpClient()
    val seen = StringBuilder()
    try {
        coroutineScope {
            var i = 0
            while (isActive && i < 3) {
                val response = client.GetAsync(url + "r" + i)
                val context = listener.GetContextAsync()!!.await()
                launch { seen.append(context.Request!!.RawUrl).append(' '); context.Response!!.Close() }
                response.await()
                i++
            }
        }
    } finally { listener.Close() }
    return seen.toString().trim()
}

private suspend fun taskLoop(): List<Int> {
    val out = mutableListOf<Int>()
    val sources = List(3) { TaskCompletionSource1<Int>() }
    coroutineScope {
        launch { for (i in 0 until 3) { delay(5); sources[i].SetResult(i * 10) } }
        while (out.size < 3) { val v = sources[out.size].Task!!.await(); out.add(v) }
    }
    return out
}

fun main() {
    check("pending Task<Int> in a loop, await()", listOf(0, 10, 20)) { runBlocking { taskLoop() } }
    check("GetContextAsync().Result", "/r0 /r1 /r2") { paths(18431) { it.GetContextAsync()!!.Result!! } }
    check("GetContextAsync().await(), suspend lambda", "/r0 /r1 /r2") { paths(18432) { it.GetContextAsync()!!.await() } }
    check("GetContextAsync().await(), in the loop with launch", "/r0 /r1 /r2") { runBlocking { withTimeout(20_000L) { direct(18433) } } }
    finish()
}
