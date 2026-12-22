// Bug 1 where the narrow-left arithmetic is not itself the comparison operand: forms a scanner that only looks at direct
// operands can miss. The operand's type comes from BirNodeType.Of, which looks through if/when, blocks and inlined calls.
inline fun sum(a: Int, b: Long) = a + b
inline fun <T> same(block: () -> T): T = block()
fun viaIf(x: Boolean, a: Int, b: Long, c: Long) = (if (x) a + b else c) > 4L
fun viaIfElse(x: Boolean, a: Int, b: Long, c: Long) = (if (x) c else a + b) > 4L
fun viaWhen(x: Int, a: Int, b: Double) = when (x) { 0 -> a * b; else -> b } >= 5.0
fun viaInline(a: Int, b: Long) = sum(a, b) > 4L
fun viaInlineLambda(a: Int, b: Long) = same { a + b } > 4L
fun viaLet(a: Int, b: Long) = a.let { it + b } > 4L
fun viaElvis(n: Long?, a: Int, b: Long) = (n ?: (a + b)) > 4L
fun viaTry(a: Int, b: Long) = (try { a + b } catch (e: Exception) { 0L }) > 4L
fun chained(a: Int, b: Long, c: Long) = a + b + c > 9L
fun negated(a: Int, b: Long) = -(a + b) < 0L
fun charMinus(c: Char) = c - '0' > 4
fun charMinusEq(c: Char) = c - '0' == 5
fun maxOfSum(a: Int, b: Long) = maxOf(a + b, 1L) > 4L
fun coerced(a: Int, b: Double) = (a * b).coerceIn(0.0, 9.0) > 4.0
fun inIf(a: Int, b: Long): Int { if (a + b > 4L && a + b < 6L) return 1; return 0 }

fun main() {
    check("if, then branch", true) { viaIf(true, 2, 3L, 0L) }
    check("if, else branch", true) { viaIfElse(false, 2, 3L, 0L) }
    check("when", true) { viaWhen(0, 2, 2.5) }
    check("inline function", true) { viaInline(2, 3L) }
    check("inline lambda", true) { viaInlineLambda(2, 3L) }
    check("let", true) { viaLet(2, 3L) }
    check("elvis fallback", true) { viaElvis(null, 2, 3L) }
    check("try", true) { viaTry(2, 3L) }
    check("a + b + c", true) { chained(2, 3L, 5L) }
    check("-(a + b)", true) { negated(2, 3L) }
    check("Char - Char > Int", true) { charMinus('5') }
    check("Char - Char == Int", true) { charMinusEq('5') }
    check("maxOf argument", true) { maxOfSum(2, 3L) }
    check("coerceIn receiver", true) { coerced(2, 2.5) }
    check("if with &&", 1) { inIf(2, 3L) }
    finish()
}
