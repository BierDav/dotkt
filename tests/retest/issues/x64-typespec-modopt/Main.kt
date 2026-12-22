interface Driver {
    fun <R> query(id: Int?, sql: String, mapper: (String) -> R, count: Int, binder: (() -> Unit)?): R
}
class Impl : Driver {
    override fun <R> query(id: Int?, sql: String, mapper: (String) -> R, count: Int, binder: (() -> Unit)?): R = mapper(sql)
}

fun main() {
    val driver: Driver = Impl()
    println(driver.query<String>(1, "x", { it }, 0, null))
}
