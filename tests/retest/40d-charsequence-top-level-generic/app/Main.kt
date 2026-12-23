// A CharSequence through an ordinary generic function of the same project. Right on 0.9.41 and 0.9.42-beta1; the unreleased main throws an InvalidCastException.
fun <T> same(value: T): T = value

fun main() {
    val text: CharSequence = "abc"
    check("same(text)", 3) { same(text).length }
    check("same<CharSequence>(\"abc\")", 3) { same<CharSequence>("abc").length }
    finish()
}
