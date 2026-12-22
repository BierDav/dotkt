class Fields(val a: Int?, val b: Int?) {
    fun first(): Int? = a ?: b
    fun text(): String = "${a ?: "none"}"
}

fun main() {
    println(Fields(null, null).text())
    println(Fields(null, 2).first())
}
