package lib

open class Config { val name = "base" }
interface Service { val config: Config }
abstract class ServiceBase(val label: String) : Service
