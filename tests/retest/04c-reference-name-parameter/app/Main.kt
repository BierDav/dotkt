import kotlin.reflect.KCallable
import kotlin.reflect.KFunction

interface Builder { fun hour() }
fun nameOf(f: KFunction<*>) = f.name
fun nameOfCallable(f: KCallable<*>) = f.name

fun main() {
    check("name through a KFunction parameter", "hour") { nameOf(Builder::hour) }
    check("name through a KCallable parameter", "hour") { nameOfCallable(Builder::hour) }
    finish()
}
