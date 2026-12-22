// 0.9.37 bir2cir: "declaring type 'kotlin.reflect.KFunction`1' of get_name has 1 metadata parameter(s)..." (kotlinx-datetime).
interface Builder { fun hour() }
class Impl : Builder { override fun hour() {} }
fun top(x: Int) = x

fun main() {
    check("Type::member.name", "hour") { Builder::hour.name }
    check("in a template", "hour()") { "${Builder::hour.name}()" }
    check("::top.name", "top") { ::top.name }
    check("bound::member.name", "hour") { Impl()::hour.name }
    finish()
}
