class Receiver {
    private fun receive() {}
    fun register(list: MutableList<() -> Unit>) { list.add(::receive) }
    fun unregister(list: MutableList<() -> Unit>) = list.remove(::receive)
}

fun main() {
    val callbacks = mutableListOf<() -> Unit>()
    val receiver = Receiver()
    receiver.register(callbacks)
    check("different receiver", false) { Receiver().unregister(callbacks) }
    check("same receiver", true) { receiver.unregister(callbacks) }
    check("unregistered", 0) { callbacks.size }
    finish()
}
