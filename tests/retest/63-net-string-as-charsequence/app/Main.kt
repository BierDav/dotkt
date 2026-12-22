import net.Server
import net.Annotated

// A string that a .NET member without nullable annotations returns, passed directly to a CharSequence parameter.
private fun lengthOf(s: CharSequence): Int = s.length
private fun returned(server: Server): CharSequence = server.Text("a b")

fun main() {
    val server = Server(); val good = Annotated()
    check("split", listOf("a", "b")) { server.Text("a b").split(" ") }
    check("isBlank", false) { server.Text("a").isBlank() }
    check("isNotEmpty", true) { server.Text("a").isNotEmpty() }
    check("isNullOrEmpty", false) { server.Text("a").isNullOrEmpty() }
    check("lines", 1) { server.Text("a").lines().size }
    check("contains(String)", true) { server.Text("a").contains("a") }
    check("contains(Char)", true) { server.Text("a").contains('a') }
    check("startsWith(Char)", true) { server.Text("a").startsWith('a') }
    check("trim()", "a") { server.Text(" a").trim() }
    check("trim(Char)", "a") { server.Text("xa").trim('x') }
    check("any { }", true) { server.Text("a").any { it == 'a' } }
    check("Regex.matches", true) { Regex("a").matches(server.Text("a")) }
    check("Regex.replace", "b") { Regex("a").replace(server.Text("a"), "b") }
    check("append", "a") { StringBuilder().append(server.Text("a")).toString() }
    check("own CharSequence parameter", 1) { lengthOf(server.Text("a")) }
    check("returned as CharSequence", 3) { returned(server).length }
    check("val c: CharSequence", 1) { val c: CharSequence = server.Text("a"); c.length }
    check("static method", false) { Server.Name().isBlank() }
    check("property", false) { server.Title.isBlank() }
    check("field", false) { server.Label.isBlank() }
    check("val without a type", false) { val s = server.Text("a"); s.isBlank() }
    check("in an if", false) { (if (server.Title == "") "" else server.Text("a")).isBlank() }
    check("?.isBlank()", false) { server.Text("a")?.isBlank() }
    check("(x ?: \"\").isBlank()", false) { (server.Text("a") ?: "").isBlank() }
    check("!!.isBlank()", false) { server.Text("a")!!.isBlank() }
    check("control: val s: String", false) { val s: String = server.Text("a"); s.isBlank() }
    check("control: toString()", false) { server.Text("a").toString().isBlank() }
    check("control: with nullable annotations", listOf("a", "b")) { good.Text("a b").split(" ") }
    finish()
}
