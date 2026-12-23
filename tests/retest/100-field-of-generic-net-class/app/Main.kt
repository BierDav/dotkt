import Probe.Fields
import Probe.Holder

// The program runs correctly, but its IL is not verifiable: it names the field of Holder<Func<int, int>>, and the
// object is a Holder<Func<object, object>>.
fun main() {
    val holder = Holder<(Int) -> Int>()
    check("read", "held") { holder.Name }
    holder.Value = { it + 1 }
    check("written", 2) { holder.Value(1) }
    check("fields of another instantiation", "") { Fields.Foreign(holder) }
    finish()
}
