// A generic interface method with function-typed parameters and more arguments than the x64 calling convention passes in
// registers. Fails only with the x64 JIT ("Could not load TypeSpec"); arm64 is fine.
interface Driver {
    fun <R> seven(a: Int?, b: String, f: (String) -> R, c: Int, g: (() -> Unit)?): R
    fun <R> six(b: String, f: (String) -> R, c: Int, g: (() -> Unit)?): R
    fun <R> sevenNoFunction(a: Int?, b: String, f: R, c: Int, g: String?): R
    fun sevenNotGeneric(a: Int?, b: String, f: (String) -> String, c: Int, g: (() -> Unit)?, d: String): String
}

class Impl : Driver {
    override fun <R> seven(a: Int?, b: String, f: (String) -> R, c: Int, g: (() -> Unit)?): R = f(b)
    override fun <R> six(b: String, f: (String) -> R, c: Int, g: (() -> Unit)?): R = f(b)
    override fun <R> sevenNoFunction(a: Int?, b: String, f: R, c: Int, g: String?): R = f
    override fun sevenNotGeneric(a: Int?, b: String, f: (String) -> String, c: Int, g: (() -> Unit)?, d: String): String = f(b)
}

private fun <R> topLevel(a: Int?, b: String, f: (String) -> R, c: Int, g: (() -> Unit)?, d: String): R = f(b)

fun main() {
    val d: Driver = Impl()
    check("generic member, stack arguments", "x") { d.seven<String>(1, "x", { it }, 0, null) }
    check("generic top-level, stack arguments", "x") { topLevel<String>(1, "x", { it }, 0, null, "") }
    check("control: fewer arguments", "x") { d.six<String>("x", { it }, 0, null) }
    check("control: no function types", "x") { d.sevenNoFunction<String>(1, "x", "x", 0, null) }
    check("control: not generic", "x") { d.sevenNotGeneric(1, "x", { it }, 0, null, "") }
    finish()
}
