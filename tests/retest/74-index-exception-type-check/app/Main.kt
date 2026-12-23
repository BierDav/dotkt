// `catch (e: IndexOutOfBoundsException)` catches the exception of a list, but `e is IndexOutOfBoundsException` is false for it.
fun caught(f: () -> Any?): Boolean = try { f(); false } catch (e: IndexOutOfBoundsException) { true }
fun isIndex(f: () -> Any?): Boolean = runCatching(f).exceptionOrNull() is IndexOutOfBoundsException
fun branch(f: () -> Any?): String = when (runCatching(f).exceptionOrNull()) {
    is IllegalArgumentException -> "argument"
    is IndexOutOfBoundsException -> "index"
    else -> "other"
}
fun firstCatch(f: () -> Any?): String =
    try { f(); "none" } catch (e: IllegalArgumentException) { "argument" } catch (e: IndexOutOfBoundsException) { "index" }

fun main() {
    val list = mutableListOf("a", "b")
    check("is, MutableList", true) { isIndex { list[7] } }
    check("is, set", true) { isIndex { list[7] = "x" } }
    check("is, removeAt", true) { isIndex { list.removeAt(7) } }
    check("is, split", true) { isIndex { "a,b".split(",")[7] } }
    check("is, substring", true) { isIndex { "abc".substring(7) } }
    check("when, map", "index") { branch { list.map { it + "x" }[7] } }
    check("catch of IllegalArgumentException first", "index") { firstCatch { "abc".substring(7) } }
    check("control: catch, MutableList", true) { caught { list[7] } }
    check("control: catch, substring", true) { caught { "abc".substring(7) } }
    check("control: is, String", true) { isIndex { "abc"[7] } }
    check("control: is, array", true) { isIndex { arrayOf("a")[7] } }
    finish()
}
