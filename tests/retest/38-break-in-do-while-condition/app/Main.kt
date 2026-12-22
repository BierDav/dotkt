// `break` or `continue` in the condition of a `do … while`: build error "Sequence contains no matching element".
fun next(n: Int): Int? = if (n < 3) n else null
fun inCondition(): Int { var n = 0; do { n++ } while ((next(n) ?: break) < 10); return n }
fun inBody(): Int { var n = 0; do { n++; val x = next(n) ?: break } while (x < 10); return n }

fun main() {
    check("break in the condition", 3) { inCondition() }
    check("control: break in the body", 3) { inBody() }
    finish()
}
