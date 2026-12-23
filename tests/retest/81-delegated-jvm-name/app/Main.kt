import kotlin.jvm.JvmName

interface Driver {
    @Suppress("INAPPLICABLE_JVM_NAME")
    @get:JvmName("hasPool")
    val hasPool: Boolean get() = false
}

class Real : Driver { override val hasPool: Boolean get() = true }


fun main() {
    val d = object : Driver by Real() {}
    check("delegated property with @get:JvmName", true) { d.hasPool }
    finish()
}
