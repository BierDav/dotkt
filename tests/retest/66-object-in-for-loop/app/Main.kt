// An object expression in a `for` loop, with an `if`, `when` or loop in one of its methods: the build stops.
interface Listener { fun changed(value: Int) }

fun notifyAll(log: MutableList<Int>) {
    for (i in 0 until 2) {
        val listener = object : Listener {
            override fun changed(value: Int) {
                if (value > 0) log.add(value)
            }
        }
        listener.changed(i)
    }
}

fun main() {
    check("object with an if in a for loop", listOf(1)) { mutableListOf<Int>().also { notifyAll(it) } }
    finish()
}
