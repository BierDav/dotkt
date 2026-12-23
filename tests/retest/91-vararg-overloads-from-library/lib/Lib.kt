package lib

fun <T> keep(vararg keys: String, value: T): T = value
fun <T> keep(vararg keys: Int, value: T): T = value
