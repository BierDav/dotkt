// 62 without coroutines: an Array<Int?> without nulls, cast to Array<Int>.
fun <T> build(create: () -> Array<T?>, use: (Array<T>) -> Int): Int = use(create() as Array<T>)
inline fun <reified T> sizeOf(crossinline use: (Array<T>) -> Int): Int = build<T>({ arrayOfNulls<T>(2) }, { use(it) })
inline fun <reified T> twice(x: T): Array<T> { val a = arrayOfNulls<T>(2); a[0] = x; a[1] = x; return a as Array<T> }

fun main() {
    check("arrayOfNulls<Int>(1) as Array<Int>", 3) { val a = arrayOfNulls<Int>(1); a[0] = 3; (a as Array<Int>)[0] }
    check("in an inline function, Int", 6) { twice(3).sum() }
    check("through a function value, Int", 2) { sizeOf<Int> { it.size } }
    check("control: String", 2) { twice("a").size }
    check("control: through a function value, String", 2) { sizeOf<String> { it.size } }
    finish()
}
