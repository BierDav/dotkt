package lib

fun <T> alone(vararg keys: String, value: T): T = value

fun <T> array(keys: Array<String>, value: T): T = value
fun <T> array(keys: Array<Int>, value: T): T = value

fun <T> plain(key: String, value: T): T = value
fun <T> plain(key: Int, value: T): T = value

fun text(vararg keys: String, value: String): String = value
fun text(vararg keys: Int, value: String): String = value

fun <T> keep(vararg keys: String, value: T): T = value
fun <T> keep(vararg keys: Int, value: T): T = value
