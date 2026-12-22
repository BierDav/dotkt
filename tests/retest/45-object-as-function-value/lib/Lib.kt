package lib
abstract class Store<T : Any> { abstract fun <K : T> accept(value: K, action: (K) -> Any?): Any? }
class PlainStore<T : Any> : Store<T>() { override fun <K : T> accept(value: K, action: (K) -> Any?): Any? = action(value) }
fun openStore(): Store<*> = PlainStore<String>()
class Cell<T>(var value: T)
fun <T> pass(value: T): T = value
