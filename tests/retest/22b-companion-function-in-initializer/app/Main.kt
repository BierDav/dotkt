// A lambda of an inline function in the initializer of a companion or an object calls a function of it, which reads one of its properties.
class Table {
    companion object {
        val base = "b"
        val all = listOf("x", "y").map { entry(it) }
        private fun entry(name: String): String = base + name
    }
}

class Direct {
    companion object {
        val base = "b"
        val one = entry("x")
        private fun entry(name: String): String = base + name
    }
}

object Single {
    val base = "b"
    val all = listOf("x", "y").map { entry(it) }
    private fun entry(name: String): String = base + name
}

fun main() {
    check("companion, inlined lambda", listOf("bx", "by")) { Table.all }
    check("control: companion, plain call", "bx") { Direct.one }
    check("object, inlined lambda", listOf("bx", "by")) { Single.all }
    finish()
}
