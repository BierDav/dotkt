// A companion property whose initializer calls a function that reads the companion. Kotlin/JVM prints both codes.
class Status(val code: Int) {
    companion object {
        val Ok = Status(200)
        val NotFound = Status(404)
        val all = listAll()
    }
}

fun listAll(): List<Status> = listOf(Status.Ok, Status.NotFound)

object Registry { val first = "a"; val all = listRegistry() }
fun listRegistry(): List<String> = listOf(Registry.first)

fun main() {
    check("companion", listOf(200, 404)) { Status.all.map { it.code } }
    check("object", listOf("a")) { Registry.all }
    finish()
}
