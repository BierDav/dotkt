import lib.*

// 0.9.37 kotc: "variable 'result' must be initialized" (ktor ByteReadChannel.read over kotlinx-io UnsafeBufferOperations).
fun read(): Int {
    val result: Int
    readHead { result = it; it }
    return result
}

fun main() {
    check("definite assignment through an imported contract", 9) { read() }
    finish()
}
