package lib

import kotlin.contracts.*

inline fun readHead(block: (Int) -> Int): Int {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return block(9)
}
