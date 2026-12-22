class Status(val code: Int) {
    companion object {
        val Ok = Status(200)
        val NotFound = Status(404)
        val all = listAll(this)
    }
}

fun listAll(statuses: Status.Companion): List<Status> = listOf(statuses.Ok, statuses.NotFound)

fun main() {
    println(Status.all.map { it.code })
}
