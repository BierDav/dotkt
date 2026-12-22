import kotlin.reflect.KFunction

interface Builder { fun hour() }

fun main() {
    val f = Builder::hour
    check("name through a local", "hour") { f.name }
    finish()
}
