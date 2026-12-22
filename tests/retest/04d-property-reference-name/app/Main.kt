import kotlin.reflect.KProperty1

class Time(val hour: Int)
fun nameOf(p: KProperty1<*, *>) = p.name

fun main() {
    check("Type::property.name", "hour") { Time::hour.name }
    val p = Time::hour
    check("property name through a local", "hour") { p.name }
    check("property name through a parameter", "hour") { nameOf(Time::hour) }
    finish()
}
