class S<T>(val n: Int, val items: List<T>) : AbstractList<T?>() {
  override val size: Int get() = n + items.size
  override fun get(index: Int): T? = if (index < n) null else items[index - n]
}

fun main() {
    check("placeholder", true) { S(1, listOf(5))[0] == null }
    check("element", 5) { S(1, listOf(5))[1] }
    finish()
}
