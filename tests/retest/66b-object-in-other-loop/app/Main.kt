// Controls for 66: the same object works in other loops, and in a `for` loop without a branch in it.
interface Listener { fun changed(value: Int) }

fun listener(log: MutableList<Int>) = object : Listener { override fun changed(value: Int) { if (value > 0) log.add(value) } }

fun main() {
    check("while", listOf(1)) {
        val log = mutableListOf<Int>(); var i = 0
        while (i < 2) { val l = object : Listener { override fun changed(value: Int) { if (value > 0) log.add(value) } }; l.changed(i); i++ }
        log
    }
    check("repeat", listOf(1)) {
        val log = mutableListOf<Int>()
        repeat(2) { val l = object : Listener { override fun changed(value: Int) { if (value > 0) log.add(value) } }; l.changed(it) }
        log
    }
    check("for, no branch", listOf(0, 1)) {
        val log = mutableListOf<Int>()
        for (i in 0 until 2) { val l = object : Listener { override fun changed(value: Int) { log.add(value) } }; l.changed(i) }
        log
    }
    check("for, object from a function", listOf(1)) {
        val log = mutableListOf<Int>()
        for (i in 0 until 2) listener(log).changed(i)
        log
    }
    finish()
}
