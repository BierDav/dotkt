// A star-projected local of a .NET collection that implements two list types, or none: an exception about an ambiguous view when the
// local is initialized by a cast or captured. Ordinary lists are controls.
import Raw.DualList
import Raw.RawList

@Suppress("UNCHECKED_CAST") fun objects(): MutableList<Any?> = (DualList() as Any) as MutableList<Any?>
fun raw(): MutableList<*> = (RawList() as Any) as MutableList<*>

@Suppress("UNCHECKED_CAST") fun cast(): Any? { val x: MutableList<*> = (DualList() as Any) as MutableList<Any?>; return x[0] }
@Suppress("UNCHECKED_CAST") fun castOf(source: Any): Any? { val x: MutableList<*> = source as MutableList<Any?>; return x[0] }
fun throughVal(source: MutableList<Any?>): Any? { val x: MutableList<*> = source; return x[0] }
fun lambda(source: MutableList<Any?>): Any? { val x: MutableList<*> = source; val read = { x[0] }; return read() }
fun localFunction(source: MutableList<Any?>): Any? {
    val x: MutableList<*> = source
    fun read(): Any? = x[0]
    return read()
}
fun objectExpression(source: MutableList<Any?>): Any? {
    val x: MutableList<*> = source
    val reader = object { fun read(): Any? = x[0] }
    return reader.read()
}
fun assignedInLocalFunction(first: MutableList<Int>, next: MutableList<*>): Any? {
    var x: MutableList<*> = first
    fun swap() { x = next }
    swap()
    return x[0]
}
fun assignedInLambda(first: MutableList<Int>, next: MutableList<*>): Any? { var x: MutableList<*> = first; val swap = { x = next }; swap(); return x[0] }

fun main() {
    check("cast", "a") { cast() }
    check("lambda", "a") { lambda(objects()) }
    check("local function", "a") { localFunction(objects()) }
    check("object expression", "a") { objectExpression(objects()) }
    check("assigned in a local function", 7) { assignedInLocalFunction(mutableListOf(8), raw()) }
    check("assigned in a lambda", 7) { assignedInLambda(mutableListOf(8), raw()) }
    check("control: through a val", "a") { throughVal(objects()) }
    check("ordinary list: cast", "a") { castOf(mutableListOf<Any?>("a")) }
    check("ordinary list: cast, really List<String>", "a") { castOf(mutableListOf("a")) }
    check("ordinary list: cast, really List<Int>", 1) { castOf(mutableListOf(1)) }
    check("ordinary list: lambda", "a") { lambda(mutableListOf("a")) }
    check("ordinary list: local function", "a") { localFunction(mutableListOf("a")) }
    check("ordinary list: object expression", "a") { objectExpression(mutableListOf("a")) }
    check("ordinary list: assigned in a local function", "a") { assignedInLocalFunction(mutableListOf(8), mutableListOf("a")) }
    check("ordinary list: assigned in a lambda", "a") { assignedInLambda(mutableListOf(8), mutableListOf("a")) }
    finish()
}
