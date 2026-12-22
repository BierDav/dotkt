package roundtriptests.functionobjects

import NUnit.Framework.TestAttribute
import roundtrip.functionobjects.*

private class Zero(private val result: Name?) : () -> Name? { override fun invoke(): Name? = result }
private class One : (Name) -> Any? { override fun invoke(p1: Name): Any? = "one ${p1.text}" }
private class Two : (Name, Int) -> Int { override fun invoke(p1: Name, p2: Int): Int = p1.text.length + p2 }
private class Three : (Name, Int?, String) -> Int? {
    override fun invoke(p1: Name, p2: Int?, p3: String): Int? = if (p2 == null) p3.length else null
}
private class Four : (Name, Double, Char, List<Name>) -> Name {
    override fun invoke(p1: Name, p2: Double, p3: Char, p4: List<Name>): Name = Name("${p4.single().text}$p2$p3")
}
private class Five : (Name, Int, String?, Long, Boolean) -> Unit {
    var seen = ""
    override fun invoke(p1: Name, p2: Int, p3: String?, p4: Long, p5: Boolean) { seen = "${p1.text} $p2 $p3 $p4 ${if (p5) "yes" else "no"}" }
}
private class Variant : (Key) -> String { override fun invoke(p1: Key): String = "key ${(p1 as Name).text}" }

// The largest arity stored as System.Func, and the first one with a delegate type of DotKt's own.
private typealias Function16 = (Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int) -> Int
private typealias Function17 = (Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int) -> Int
private class Sixteen : Function16 {
    override fun invoke(p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int, p7: Int, p8: Int, p9: Int, p10: Int, p11: Int, p12: Int, p13: Int, p14: Int, p15: Int, p16: Int): Int = p1 + p16
}
private class Seventeen : Function17 {
    override fun invoke(p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int, p7: Int, p8: Int, p9: Int, p10: Int, p11: Int, p12: Int, p13: Int, p14: Int, p15: Int, p16: Int, p17: Int): Int = p1 + p17
}

// One object with several function types, all of them erased, like a compiler-generated callback object.
private class Several : () -> Any?, (Any?) -> Any?, (Any?, Any?) -> Any? {
    var seen = ""
    override fun invoke(): Any? { seen += "0"; return Unit }
    override fun invoke(p1: Any?): Any? { seen += "1${(p1 as? Name)?.text}"; return Unit }
    override fun invoke(p1: Any?, p2: Any?): Any? { seen += "2"; return Unit }
}

private class Equal(val number: Int) : (Int) -> Int {
    override fun invoke(p1: Int): Int = p1 + number
    override fun equals(other: Any?): Boolean = other is Equal && other.number == number
    override fun hashCode(): Int = number
}

@Suppress("UNCHECKED_CAST")
class FunctionObjectSlotTests {
    private val name = Name("abc")
    private fun starStore(): Store<Name> = openStore() as Store<Name>

    @TestAttribute
    fun starMemberAcceptsFunctionObjectsOfEveryArity() {
        val store = starStore()
        check(store.zero(name, Zero(name)) === name)
        check(store.zero(name, Zero(null)) == null)
        check(store.one(name, One()) == "one abc")
        check(store.two(name, Two()) == 5)
        check(store.two(name, null) == null)
        check(store.three(name, Three()) == 5)
        check(store.four(name, Four()).text == "abc4.5c")
        val five = Five()
        store.five(name, five)
        check(five.seen == "abc 1 null 3 yes")
        check(store.one(name, Variant()) == "key abc")
        val reference: (Name, (Name) -> Any?) -> Any? = store::one
        check(reference(name, One()) == "one abc")
    }

    @TestAttribute
    fun starMemberKeepsTheIdentityOfItsFunctionArgument() {
        val store = starStore()
        val one = One()
        check(store.same(name, one) === one)
        val lambda: (Name) -> Any? = { it.text }
        check(store.same(name, lambda) === lambda)
        check(store.one(name, lambda) == "abc")
        val held = store.hold(name, one) as Holder<Name>
        check(held.callback(held.key) == "one abc" && (held.callback as Any) === one)
        check(store.callback == null)
        store.callback = one
        check(store.callback!!(name) == "one abc" && (store.callback as Any?) === one)
        store.callback = null
        check(store.callback == null)
    }

    @TestAttribute
    fun objectWithSeveralFunctionTypesPassesThroughAStarProjectedBuilder() {
        val several = Several()
        val built = scope<Key> {
            entry<Name>(several)
            add<Name>(several)
            entry<Name> { several.seen += "lambda ${it.text}" }
        }
        for (index in 0..2) built.entry(name, index).run()
        check(several.seen == "1abc1abclambda abc")
    }

    @TestAttribute
    fun genericCollectionWritesAcceptFunctionObjects() {
        val one = One()
        val function: (Name) -> Any? = one
        val list = ArrayList<(Name) -> Any?>()
        appendAndReplace(list, one)
        check(list.size == 2 && list.all { it(name) == "one abc" && (it as Any) === one })
        check(list.contains(function) && list.indexOf(one) == 0 && list.lastIndexOf(function) == 1)
        check(list.remove(one) && list.size == 1)
        val collection: MutableCollection<(Name) -> Any?> = arrayListOf(function)
        val set: MutableSet<(Name) -> Any?> = linkedSetOf(function)
        check(collection.remove(one) && collection.isEmpty() && set.remove(one) && set.isEmpty())
        replaceEach(list, { it.text })
        replaceEach(list, one)
        check(list.size == 3 && list.all { it(name) == "one abc" })
        val map = HashMap<String, (Name) -> Any?>()
        check(putAndGet(map, one)!!(name) == "one abc" && (map["a"] as Any?) === one)
        check(map.containsValue(function))
        val array = arrayOf<(Name) -> Any?>({ 1 }, { 2 })
        store(array, 0, one)
        check(array[0](name) == "one abc" && firstAsAny(array) === one && firstAsAny(array.copyOf()) === one)
        check(array.contains(function) && array.toList().indexOf(one) == 0)
    }

    @TestAttribute
    fun starProjectedReadsReturnTheFunctionObject() {
        val one = One()
        val function: (Name) -> Any? = one
        val list: List<*> = listOf(function)
        check(list[0] === one && list.first() === one && list.iterator().next() === one && list.contains(one))
        check(list == listOf<Any>(one) && list.hashCode() == listOf<Any>(one).hashCode())
        val mutable = arrayListOf(function)
        val collection: MutableCollection<*> = mutable
        val iterable: MutableIterable<*> = mutable
        val mutableList: MutableList<*> = mutable
        check(collection.iterator().next() === one && iterable.iterator().next() === one)
        check(mutableList.iterator().next() === one && mutableList.listIterator().next() === one)
        val set: MutableCollection<*> = hashSetOf(function)
        check(set.iterator().next() === one)
        val map: Map<*, *> = mapOf("a" to function)
        check(map["a"] === one && map.values.single() === one && map.entries.single().value === one)
        check(map.containsValue(one) && map == mapOf("a" to one) && mapOf("a" to one) == map)
        val array: Array<*> = arrayOf(function)
        check(array[0] === one && array.contains(one))
    }

    @TestAttribute
    fun indexedReadsThroughAStarProjectedClassReturnTheFunctionObject() {
        val one = One()
        val function: (Name) -> Any? = one
        val list = arrayListOf(function, function)
        val star: ArrayList<*> = list
        check(star[0] === one && star.get(1) === one && star.first() === one)
        check((star[0] as (Name) -> Any?)(name) == "one abc")
        val bounded: ArrayList<out (Name) -> Any?> = list
        check(bounded[0](name) == "one abc" && (bounded[0] as Any) === one)
        val any: MutableList<out Any> = list
        check(any[0] === one)
        check(star.removeAt(0) === one && list.size == 1)
        val lambda: (Name) -> Any? = { it.text }
        val lambdas: ArrayList<*> = arrayListOf(lambda)
        check(lambdas[0] === lambda)
    }

    @TestAttribute
    fun functionObjectsOfLargeAritiesKeepTheirIdentity() {
        val sixteen = Sixteen()
        val list16 = arrayListOf<Function16>({ _, _, _, _, _, _, _, _, _, _, _, _, _, _, _, p16 -> p16 })
        appendAndReplace(list16, sixteen)
        val star16: ArrayList<*> = list16
        check(star16[0] === sixteen && ArrayList<Function16>(list16)[1](1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16) == 17)
        val seventeen = Seventeen()
        val list17 = arrayListOf<Function17>({ _, _, _, _, _, _, _, _, _, _, _, _, _, _, _, _, p17 -> p17 })
        appendAndReplace(list17, seventeen)
        val star17: ArrayList<*> = list17
        check(star17[0] === seventeen && ArrayList<Function17>(list17)[1](1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17) == 18)
        check(list17.size == 3 && star17.contains(seventeen))
    }

    @TestAttribute
    fun functionObjectsKeepTheirOwnEquality() {
        val first: (Int) -> Int = Equal(1)
        val second: (Int) -> Int = Equal(1)
        check(first == second && first !== second && first.hashCode() == second.hashCode())
        check(listOf(first) == listOf(second) && setOf(first, second).size == 1)
        check(arrayListOf(first).contains(second) && hashMapOf(first to 1)[second] == 1)
        check(mapOf("a" to first) == mapOf("a" to second))
        val stored: Any = hashMapOf(first to 1)
        val plain: Any = hashMapOf<Any, Int>(first as Any to 1)
        check(stored == plain && plain == stored && stored.hashCode() == plain.hashCode())
        check(arrayOf(first).contentEquals(arrayOf(second)))
    }

    @TestAttribute
    fun producerFunctionObjectsWorkInConsumerSlots() {
        val function = producerFunction()
        val list = arrayListOf(function)
        appendAndReplace(list, function)
        check(list.size == 3 && list.all { it(41) == 42 && it === function })
        val zero = function as () -> Int
        check(zero() == 7 && (zero as Any) === (function as Any))
    }
}
