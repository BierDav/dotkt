// `size`, `isEmpty()` and `[i]` through `List<T>` look for the interface by reflection on every call: about 900 bytes and more than
// a microsecond. The claim of BierDav/dotkt#10. Only the memory is checked, because times depend on the machine.
import System.GC

var sink = 0
fun bytesPerCall(read: () -> Int): Long {
    repeat(2000) { sink += read() }
    val before = GC.GetAllocatedBytesForCurrentThread()
    repeat(1000) { sink += read() }
    return (GC.GetAllocatedBytesForCurrentThread() - before) / 1000
}
fun small(bytes: Long): String = if (bytes < 150) "small" else "$bytes bytes"

fun main() {
    val array = arrayListOf(1, 2, 3)
    val list: List<Int> = array
    val star: List<*> = array
    check("List.size", "small") { small(bytesPerCall { list.size }) }
    check("List.isEmpty()", "small") { small(bytesPerCall { if (list.isEmpty()) 1 else 0 }) }
    check("List[1]", "small") { small(bytesPerCall { list[1] }) }
    check("List<*>.size", "small") { small(bytesPerCall { star.size }) }
    check("control: ArrayList.size", "small") { small(bytesPerCall { array.size }) }
    finish()
}
