// 0.9.37: MethodAccessException, the reference became a top-level method outside the private class's owner (ktor Slot::Read).
class Channel {
    private fun make(create: (Int) -> Slot.Task): Int = create(5).value
    private inline fun makeInline(create: (Int) -> Slot.Task): Int = create(6).value
    fun viaReference(): Int = make(Slot::Read)
    fun viaInlineReference(): Int = makeInline(Slot::Read)
    fun viaLambda(): Int = make { Slot.Read(it) }

    private sealed interface Slot {
        sealed interface Task : Slot { val value: Int }
        class Read(override val value: Int) : Task
    }
}

fun main() {
    check("lambda (control)", 5) { Channel().viaLambda() }
    check("constructor reference", 5) { Channel().viaReference() }
    check("constructor reference, inlined", 6) { Channel().viaInlineReference() }
    finish()
}
