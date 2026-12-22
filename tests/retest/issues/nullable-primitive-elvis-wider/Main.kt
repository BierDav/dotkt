fun pick(a: Int?, b: Long): Any = a ?: b

fun main() {
    println(pick(null, 4294967296L)) // expected 4294967296, prints 0
}
