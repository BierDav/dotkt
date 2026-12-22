import kotlin.contracts.*

// 0.9.37 kotc: "missing return statement" after an inline call whose lambda always returns (kotlinx-io Buffer.indexOf).
inline fun <T> seek(start: Long, block: (Int, Long) -> T): T {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    if (start < 0) return block(-1, start)
    return block(1, start)
}

fun indexOf(start: Long): Long {
    seek(start) { segment, offset ->
        if (segment < 0) return -1L
        while (true) { if (offset > 3) return offset else return 3L }
    }
}

fun main() {
    check("lambda returns, found", 7L) { indexOf(7L) }
    check("lambda returns, not found", -1L) { indexOf(-5L) }
    finish()
}
