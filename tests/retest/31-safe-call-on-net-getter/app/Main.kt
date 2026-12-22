// `o?.Value` on a .NET getter whose generic result may be null (`[MaybeNull] T`) with a primitive T: NullReferenceException
// when o is null. The null branch becomes `ldnull; unbox.any Int32`.
import System.Threading.ThreadLocal

fun value(o: ThreadLocal<Int>?): Int? = o?.Value
fun workaround(o: ThreadLocal<Int>?): Int? = if (o == null) null else o.Value

fun main() {
    check("null", null) { value(null) }
    check("control: present", 5) { value(ThreadLocal<Int>({ 5 })) }
    check("control: if", null) { workaround(null) }
    finish()
}
