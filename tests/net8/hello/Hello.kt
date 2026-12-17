// Runs on the .NET 8 runtime (Samsung Tizen 9 / TizenFX 12). Exercises collections, strings, lambdas,
// data classes and BCL interop against the net8.0 reference assemblies.
data class Point(val x: Int, val y: Int)

fun main() {
    println("Hello from Kotlin on .NET ${System.Environment.Version}")
    println("TFM: ${System.AppContext.TargetFrameworkName}")
    println("arch: ${System.Runtime.InteropServices.RuntimeInformation.ProcessArchitecture}")
    check(System.AppContext.TargetFrameworkName!!.startsWith(".NETCoreApp,Version=v"))
    val points = (1..5).map { Point(it, it * it) }
    val sum = points.filter { it.y % 2 == 1 }.sumOf { it.x + it.y }
    println("points=$points sum=$sum")
    check(sum == 1 + 1 + 3 + 9 + 5 + 25)
    val m = linkedMapOf("a" to 1, "b" to 2)
    m["c"] = 3
    check(m.keys.joinToString("") == "abc")
    val sb = StringBuilder()
    for (w in "kotlin on tizen".split(' ')) sb.append(w.replaceFirstChar { it.uppercaseChar() })
    check(sb.toString() == "KotlinOnTizen")
    println("OK hello")
}
