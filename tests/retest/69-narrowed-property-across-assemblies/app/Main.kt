import lib.*

// The class narrows a property that the library's abstract class only inherits from its interface: the build stops.
class SmallConfig : Config() { val limit = 1 }
class Small(override val config: SmallConfig) : ServiceBase("s")

fun main() {
    val service: Service = Small(SmallConfig())
    check("through the interface", "base") { service.config.name }
    check("own type", 1) { Small(SmallConfig()).config.limit }
    finish()
}
