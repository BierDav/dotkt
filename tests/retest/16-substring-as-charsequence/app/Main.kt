// s.substring(n), with one argument, passed directly to a CharSequence parameter: EntryPointNotFoundException.
private fun lengthOf(s: CharSequence): Int = s.length

fun main() {
    val s = "ab cd ef"
    check("control: substring(n, end)", listOf("cd", "ef")) { s.substring(3, s.length).split(' ') }
    check("control: through a val", listOf("cd", "ef")) { val t = s.substring(3); t.split(' ') }
    check("own CharSequence parameter", 5) { lengthOf(s.substring(3)) }
    check("split", listOf("cd", "ef")) { s.substring(3).split(' ') }
    check("isBlank", false) { s.substring(3).isBlank() }
    check("isNotEmpty", true) { s.substring(3).isNotEmpty() }
    check("lines", 1) { s.substring(3).lines().size }
    check("startsWith(Char)", true) { s.substring(3).startsWith('c') }
    check("trim", 8) { lengthOf(s.trim()) }
    check("drop", 5) { lengthOf(s.drop(3)) }
    check("lowercase", 8) { lengthOf(s.lowercase()) }
    check("replace", 8) { lengthOf(s.replace('a', 'x')) }
    check("substringAfter", 5) { lengthOf(s.substringAfter(' ')) }
    check("removePrefix", 6) { lengthOf(s.removePrefix("ab")) }
    check("Any.toString()", 1) { lengthOf(5.toString()) }
    finish()
}
