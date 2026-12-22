class Status(val code: Int) {
    companion object {
        val Ok = Status(200)
        val NotFound = Status(404)
        val all = listAll()
    }
}

fun listAll(): List<Status> = listOf(Status.Ok, Status.NotFound)

fun main() {
    println(Status.all.map { it.code })
}
