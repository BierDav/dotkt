package lib

import kotlin.coroutines.*
import kotlin.coroutines.intrinsics.*

// The shape of kotlinx.coroutines' suspendCancellableCoroutine.
class Slot<T> { var result: Any? = COROUTINE_SUSPENDED; fun resume(value: T) { result = value } }

suspend inline fun <T> suspendSlot(crossinline block: (Slot<T>) -> Unit): T =
    suspendCoroutineUninterceptedOrReturn { _ ->
        val slot = Slot<T>()
        block(slot)
        slot.result
    }
