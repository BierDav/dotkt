// 51 for every member with an early return, a condition or `try` in the argument.
val a: List<Int> = listOf(1, 2)
val s: Set<Int> = setOf(1, 2)
val m: MutableList<Int> = mutableListOf(1, 2)
val map: Map<Int, Int> = mapOf(1 to 2)

fun f0(n: Int?): Any? = a[n ?: return null]
fun f1(n: Int?): Any? = a[n ?: throw IllegalStateException()]
fun f2(n: Int?): Any? = a[if (n == null) 0 else n]
fun f3(n: Int?): Any? = a[try { n!! } catch (e: NullPointerException) { 0 }]
fun f4(n: Int?): Any? = a[when (n) { null -> 0; else -> n }]
fun f5(n: Int?): Any? = a[n?.let { it } ?: 0]
fun f6(n: Int?): Any? = a.contains(n ?: return null)
fun f7(n: Int?): Any? = a.contains(n ?: throw IllegalStateException())
fun f8(n: Int?): Any? = a.contains(if (n == null) 0 else n)
fun f9(n: Int?): Any? = a.contains(try { n!! } catch (e: NullPointerException) { 0 })
fun f10(n: Int?): Any? = a.contains(when (n) { null -> 0; else -> n })
fun f11(n: Int?): Any? = a.contains(n?.let { it } ?: 0)
fun f12(n: Int?): Any? = (n ?: return null) in a
fun f13(n: Int?): Any? = (n ?: throw IllegalStateException()) in a
fun f14(n: Int?): Any? = (if (n == null) 0 else n) in a
fun f15(n: Int?): Any? = (try { n!! } catch (e: NullPointerException) { 0 }) in a
fun f16(n: Int?): Any? = (when (n) { null -> 0; else -> n }) in a
fun f17(n: Int?): Any? = (n?.let { it } ?: 0) in a
fun f18(n: Int?): Any? = a.indexOf(n ?: return null)
fun f19(n: Int?): Any? = a.indexOf(n ?: throw IllegalStateException())
fun f20(n: Int?): Any? = a.indexOf(if (n == null) 0 else n)
fun f21(n: Int?): Any? = a.indexOf(try { n!! } catch (e: NullPointerException) { 0 })
fun f22(n: Int?): Any? = a.indexOf(when (n) { null -> 0; else -> n })
fun f23(n: Int?): Any? = a.indexOf(n?.let { it } ?: 0)
fun f24(n: Int?): Any? = a.lastIndexOf(n ?: return null)
fun f25(n: Int?): Any? = a.lastIndexOf(n ?: throw IllegalStateException())
fun f26(n: Int?): Any? = a.lastIndexOf(if (n == null) 0 else n)
fun f27(n: Int?): Any? = a.lastIndexOf(try { n!! } catch (e: NullPointerException) { 0 })
fun f28(n: Int?): Any? = a.lastIndexOf(when (n) { null -> 0; else -> n })
fun f29(n: Int?): Any? = a.lastIndexOf(n?.let { it } ?: 0)
fun f30(n: Int?): Any? = a.subList(0, n ?: return null)
fun f31(n: Int?): Any? = a.subList(0, n ?: throw IllegalStateException())
fun f32(n: Int?): Any? = a.subList(0, if (n == null) 0 else n)
fun f33(n: Int?): Any? = a.subList(0, try { n!! } catch (e: NullPointerException) { 0 })
fun f34(n: Int?): Any? = a.subList(0, when (n) { null -> 0; else -> n })
fun f35(n: Int?): Any? = a.subList(0, n?.let { it } ?: 0)
fun f36(n: Int?): Any? = a.listIterator(n ?: return null).next()
fun f37(n: Int?): Any? = a.listIterator(n ?: throw IllegalStateException()).next()
fun f38(n: Int?): Any? = a.listIterator(if (n == null) 0 else n).next()
fun f39(n: Int?): Any? = a.listIterator(try { n!! } catch (e: NullPointerException) { 0 }).next()
fun f40(n: Int?): Any? = a.listIterator(when (n) { null -> 0; else -> n }).next()
fun f41(n: Int?): Any? = a.listIterator(n?.let { it } ?: 0).next()
fun f42(n: Int?): Any? = (a as Collection<Int>).contains(n ?: return null)
fun f43(n: Int?): Any? = (a as Collection<Int>).contains(n ?: throw IllegalStateException())
fun f44(n: Int?): Any? = (a as Collection<Int>).contains(if (n == null) 0 else n)
fun f45(n: Int?): Any? = (a as Collection<Int>).contains(try { n!! } catch (e: NullPointerException) { 0 })
fun f46(n: Int?): Any? = (a as Collection<Int>).contains(when (n) { null -> 0; else -> n })
fun f47(n: Int?): Any? = (a as Collection<Int>).contains(n?.let { it } ?: 0)
fun f48(n: Int?): Any? = s.contains(n ?: return null)
fun f49(n: Int?): Any? = s.contains(n ?: throw IllegalStateException())
fun f50(n: Int?): Any? = s.contains(if (n == null) 0 else n)
fun f51(n: Int?): Any? = s.contains(try { n!! } catch (e: NullPointerException) { 0 })
fun f52(n: Int?): Any? = s.contains(when (n) { null -> 0; else -> n })
fun f53(n: Int?): Any? = s.contains(n?.let { it } ?: 0)
fun f54(n: Int?): Any? = a.getOrNull(n ?: return null)
fun f55(n: Int?): Any? = a.getOrNull(n ?: throw IllegalStateException())
fun f56(n: Int?): Any? = a.getOrNull(if (n == null) 0 else n)
fun f57(n: Int?): Any? = a.getOrNull(try { n!! } catch (e: NullPointerException) { 0 })
fun f58(n: Int?): Any? = a.getOrNull(when (n) { null -> 0; else -> n })
fun f59(n: Int?): Any? = a.getOrNull(n?.let { it } ?: 0)
fun f60(n: Int?): Any? = m[n ?: return null]
fun f61(n: Int?): Any? = m[n ?: throw IllegalStateException()]
fun f62(n: Int?): Any? = m[if (n == null) 0 else n]
fun f63(n: Int?): Any? = m[try { n!! } catch (e: NullPointerException) { 0 }]
fun f64(n: Int?): Any? = m[when (n) { null -> 0; else -> n }]
fun f65(n: Int?): Any? = m[n?.let { it } ?: 0]
fun f66(n: Int?): Any? = m.contains(n ?: return null)
fun f67(n: Int?): Any? = m.contains(n ?: throw IllegalStateException())
fun f68(n: Int?): Any? = m.contains(if (n == null) 0 else n)
fun f69(n: Int?): Any? = m.contains(try { n!! } catch (e: NullPointerException) { 0 })
fun f70(n: Int?): Any? = m.contains(when (n) { null -> 0; else -> n })
fun f71(n: Int?): Any? = m.contains(n?.let { it } ?: 0)
fun f72(n: Int?): Any? = m.indexOf(n ?: return null)
fun f73(n: Int?): Any? = m.indexOf(n ?: throw IllegalStateException())
fun f74(n: Int?): Any? = m.indexOf(if (n == null) 0 else n)
fun f75(n: Int?): Any? = m.indexOf(try { n!! } catch (e: NullPointerException) { 0 })
fun f76(n: Int?): Any? = m.indexOf(when (n) { null -> 0; else -> n })
fun f77(n: Int?): Any? = m.indexOf(n?.let { it } ?: 0)
fun f78(n: Int?): Any? = map[n ?: return null]
fun f79(n: Int?): Any? = map[n ?: throw IllegalStateException()]
fun f80(n: Int?): Any? = map[if (n == null) 0 else n]
fun f81(n: Int?): Any? = map[try { n!! } catch (e: NullPointerException) { 0 }]
fun f82(n: Int?): Any? = map[when (n) { null -> 0; else -> n }]
fun f83(n: Int?): Any? = map[n?.let { it } ?: 0]
fun f84(n: Int?): Any? = map.containsKey(n ?: return null)
fun f85(n: Int?): Any? = map.containsKey(n ?: throw IllegalStateException())
fun f86(n: Int?): Any? = map.containsKey(if (n == null) 0 else n)
fun f87(n: Int?): Any? = map.containsKey(try { n!! } catch (e: NullPointerException) { 0 })
fun f88(n: Int?): Any? = map.containsKey(when (n) { null -> 0; else -> n })
fun f89(n: Int?): Any? = map.containsKey(n?.let { it } ?: 0)

fun main() {
    check("get, early return", 2 as Any?) { f0(1) }
    check("get, throw", 2 as Any?) { f1(1) }
    check("get, condition", 2 as Any?) { f2(1) }
    check("get, try", 2 as Any?) { f3(1) }
    check("get, when", 2 as Any?) { f4(1) }
    check("get, let", 2 as Any?) { f5(1) }
    check("contains, early return", true as Any?) { f6(1) }
    check("contains, throw", true as Any?) { f7(1) }
    check("contains, condition", true as Any?) { f8(1) }
    check("contains, try", true as Any?) { f9(1) }
    check("contains, when", true as Any?) { f10(1) }
    check("contains, let", true as Any?) { f11(1) }
    check("in, early return", true as Any?) { f12(1) }
    check("in, throw", true as Any?) { f13(1) }
    check("in, condition", true as Any?) { f14(1) }
    check("in, try", true as Any?) { f15(1) }
    check("in, when", true as Any?) { f16(1) }
    check("in, let", true as Any?) { f17(1) }
    check("indexOf, early return", 0 as Any?) { f18(1) }
    check("indexOf, throw", 0 as Any?) { f19(1) }
    check("indexOf, condition", 0 as Any?) { f20(1) }
    check("indexOf, try", 0 as Any?) { f21(1) }
    check("indexOf, when", 0 as Any?) { f22(1) }
    check("indexOf, let", 0 as Any?) { f23(1) }
    check("lastIndexOf, early return", 0 as Any?) { f24(1) }
    check("lastIndexOf, throw", 0 as Any?) { f25(1) }
    check("lastIndexOf, condition", 0 as Any?) { f26(1) }
    check("lastIndexOf, try", 0 as Any?) { f27(1) }
    check("lastIndexOf, when", 0 as Any?) { f28(1) }
    check("lastIndexOf, let", 0 as Any?) { f29(1) }
    check("subList, early return", listOf(1) as Any?) { f30(1) }
    check("subList, throw", listOf(1) as Any?) { f31(1) }
    check("subList, condition", listOf(1) as Any?) { f32(1) }
    check("subList, try", listOf(1) as Any?) { f33(1) }
    check("subList, when", listOf(1) as Any?) { f34(1) }
    check("subList, let", listOf(1) as Any?) { f35(1) }
    check("listIterator, early return", 2 as Any?) { f36(1) }
    check("listIterator, throw", 2 as Any?) { f37(1) }
    check("listIterator, condition", 2 as Any?) { f38(1) }
    check("listIterator, try", 2 as Any?) { f39(1) }
    check("listIterator, when", 2 as Any?) { f40(1) }
    check("listIterator, let", 2 as Any?) { f41(1) }
    check("Collection.contains, early return", true as Any?) { f42(1) }
    check("Collection.contains, throw", true as Any?) { f43(1) }
    check("Collection.contains, condition", true as Any?) { f44(1) }
    check("Collection.contains, try", true as Any?) { f45(1) }
    check("Collection.contains, when", true as Any?) { f46(1) }
    check("Collection.contains, let", true as Any?) { f47(1) }
    check("Set.contains, early return", true as Any?) { f48(1) }
    check("Set.contains, throw", true as Any?) { f49(1) }
    check("Set.contains, condition", true as Any?) { f50(1) }
    check("Set.contains, try", true as Any?) { f51(1) }
    check("Set.contains, when", true as Any?) { f52(1) }
    check("Set.contains, let", true as Any?) { f53(1) }
    check("getOrNull, early return", 2 as Any?) { f54(1) }
    check("getOrNull, throw", 2 as Any?) { f55(1) }
    check("getOrNull, condition", 2 as Any?) { f56(1) }
    check("getOrNull, try", 2 as Any?) { f57(1) }
    check("getOrNull, when", 2 as Any?) { f58(1) }
    check("getOrNull, let", 2 as Any?) { f59(1) }
    check("MutableList get, early return", 2 as Any?) { f60(1) }
    check("MutableList get, throw", 2 as Any?) { f61(1) }
    check("MutableList get, condition", 2 as Any?) { f62(1) }
    check("MutableList get, try", 2 as Any?) { f63(1) }
    check("MutableList get, when", 2 as Any?) { f64(1) }
    check("MutableList get, let", 2 as Any?) { f65(1) }
    check("MutableList.contains, early return", true as Any?) { f66(1) }
    check("MutableList.contains, throw", true as Any?) { f67(1) }
    check("MutableList.contains, condition", true as Any?) { f68(1) }
    check("MutableList.contains, try", true as Any?) { f69(1) }
    check("MutableList.contains, when", true as Any?) { f70(1) }
    check("MutableList.contains, let", true as Any?) { f71(1) }
    check("MutableList.indexOf, early return", 0 as Any?) { f72(1) }
    check("MutableList.indexOf, throw", 0 as Any?) { f73(1) }
    check("MutableList.indexOf, condition", 0 as Any?) { f74(1) }
    check("MutableList.indexOf, try", 0 as Any?) { f75(1) }
    check("MutableList.indexOf, when", 0 as Any?) { f76(1) }
    check("MutableList.indexOf, let", 0 as Any?) { f77(1) }
    check("Map get, early return", 2 as Any?) { f78(1) }
    check("Map get, throw", 2 as Any?) { f79(1) }
    check("Map get, condition", 2 as Any?) { f80(1) }
    check("Map get, try", 2 as Any?) { f81(1) }
    check("Map get, when", 2 as Any?) { f82(1) }
    check("Map get, let", 2 as Any?) { f83(1) }
    check("Map.containsKey, early return", true as Any?) { f84(1) }
    check("Map.containsKey, throw", true as Any?) { f85(1) }
    check("Map.containsKey, condition", true as Any?) { f86(1) }
    check("Map.containsKey, try", true as Any?) { f87(1) }
    check("Map.containsKey, when", true as Any?) { f88(1) }
    check("Map.containsKey, let", true as Any?) { f89(1) }
    finish()
}
