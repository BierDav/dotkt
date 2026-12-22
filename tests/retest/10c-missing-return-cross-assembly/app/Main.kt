import lib.*
import kotlin.contracts.*

// The shape of kotlinx-io Buffer.indexOf(ByteString): the outer inline helper comes from another assembly (bytestring).
inline fun <T> seek(start: Long, block: (Int, Long) -> T): T {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    if (start < 0) return block(-1, start)
    return block(1, start)
}

fun read(): Int { readHead { return it + 1 } }

fun indexOf(start: Long): Long {
    readHead { data ->
        seek(start) { segment, offset ->
            if (segment < 0) return -1L
            var o = offset
            do { if (o > data) return o; o += 4 } while (o < 100)
            return -2L
        }
    }
}

fun main() {
    check("lambda always returns, imported contract", 10) { read() }
    check("nested local seek, found", 11L) { indexOf(7L) }
    check("nested local seek, not found", -1L) { indexOf(-5L) }
    finish()
}
