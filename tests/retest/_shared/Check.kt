// Copied into every repro by run.sh. One line per check; the process fails when any check fails.
private var failed = 0

fun <T> check(name: String, expected: T, actual: () -> T) {
    val result = try { actual() } catch (e: Throwable) { "threw $e" }
    val ok = result == expected
    if (!ok) failed++
    println((if (ok) "PASS " else "FAIL ") + name + ": " + result + (if (ok) "" else " (expected " + expected + ")"))
}

fun finish() {
    println(if (failed == 0) "ALL PASS" else "FAILED " + failed)
    if (failed != 0) System.Environment.Exit(1)
}
