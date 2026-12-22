package lib
abstract class Store<T : Any> { abstract fun <K : T> accept(value: K, action: (K) -> Any?): Any? }
class PlainStore<T : Any> : Store<T>() { override fun <K : T> accept(value: K, action: (K) -> Any?): Any? = action(value) }
fun openStore(): Store<*> = PlainStore<String>()
