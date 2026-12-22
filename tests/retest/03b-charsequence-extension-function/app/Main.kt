// Controls for 03a: the function form (today's workaround), other receivers, and the public/private/same-file forms.
internal fun CharSequence.simpleFun(): Int = length
internal val String.onString: Int get() = length
internal val List<Int>.onList: Int get() = size
val CharSequence.publicOne: Int get() = length
private val CharSequence.privateOne: Int get() = length

fun main() {
    check("function on CharSequence", 3) { "abc".simpleFun() }
    check("property on String", 3) { "abc".onString }
    check("property on List", 2) { listOf(1, 2).onList }
    check("public property on CharSequence, String receiver", 3) { "abc".publicOne }
    check("private property on CharSequence, String receiver", 3) { "abc".privateOne }
    val cs: CharSequence = "abcd"
    check("public property, CharSequence receiver", 4) { cs.publicOne }
    finish()
}
