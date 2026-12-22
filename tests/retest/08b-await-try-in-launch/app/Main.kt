import kotlinx.coroutines.*
import System.Net.HttpListener
import System.Net.HttpListenerContext
import System.Net.Http.HttpClient
import System.Net.IPAddress
import System.Net.IPEndPoint
import System.Net.Sockets.TcpListener

// The accept loop of ktor's clr/tests/dotnet-http-smoke. 0.9.37: GetContextAsync().await() returned the first context
// again and again. The variants separate await() from .Result, and the try/catch from the loop.
private suspend fun respond(context: HttpListenerContext) {
    val bytes = "hello".encodeToByteArray().asUByteArray()
    val response = context.Response!!
    response.ContentLength64 = bytes.size.toLong()
    val out = response.OutputStream!!
    out.WriteAsync(bytes, 0, bytes.size)!!.await()
    out.FlushAsync()!!.await()
    response.Close()
}

private fun freePort(): Int {
    val probe = TcpListener(IPAddress.Loopback, 0)
    probe.Start()
    val port = (probe.LocalEndpoint as IPEndPoint).Port
    probe.Stop()
    return port
}

private fun serve(loop: suspend CoroutineScope.(HttpListener, (HttpListenerContext) -> Boolean) -> Unit): String = runBlocking {
    val port = freePort()
    val listener = HttpListener()
    val url = "http://127.0.0.1:" + port + "/"
    listener.Prefixes!!.Add(url)
    listener.Start()
    val seen = mutableListOf<String>()
    // Stops after 10 deliveries, so a repeated context cannot flood.
    val server = launch(Dispatchers.Default) {
        // Closing the listener fails the pending GetContextAsync; that is expected.
        try { loop(listener) { seen.add(it.Request!!.RawUrl!!); seen.size < 10 } } catch (_: Throwable) { }
    }
    val client = HttpClient()
    try {
        withTimeout(8_000L) { for (i in 0 until 3) client.GetStringAsync(url + "r" + i)!!.await() }
    } catch (e: Throwable) { seen.add("client: " + e::class.simpleName) }
    server.cancel()
    listener.Close()
    seen.joinToString(" ")
}

fun main() {
    val all = "/r0 /r1 /r2"
    check(".Result", all) { serve { l, more -> while (isActive) { val c = try { l.GetContextAsync()!!.Result!! } catch (_: Throwable) { break }; if (!more(c)) break; launch { respond(c) } } } }
    check("await(), no try", all) { serve { l, more -> while (isActive) { val c = l.GetContextAsync()!!.await(); if (!more(c)) break; launch { respond(c) } } } }
    check("await() in try/catch-break", all) { serve { l, more -> while (isActive) { val c = try { l.GetContextAsync()!!.await() } catch (_: Throwable) { break }; if (!more(c)) break; launch { respond(c) } } } }
    check("await() in try, launch with try", all) { serve { l, more -> while (isActive) { val c = try { l.GetContextAsync()!!.await() } catch (_: Throwable) { break }; if (!more(c)) break; launch { try { respond(c) } catch (_: Throwable) { } } } } }
    finish()
}
