import System.Threading.Barrier

fun run(after: ((Barrier) -> Unit)?) {
    Barrier(1, after).SignalAndWait()
}

fun main() {
    run { println("done") }
    run(null)
}
