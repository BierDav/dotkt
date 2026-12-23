import kotlin.coroutines.*
class Boom(m: String) : Exception(m)
val queue = ArrayDeque<() -> Unit>()
val trace = StringBuilder()
var calls = 0
var seed = 0
fun t(x: Any?) { trace.append(x).append(' ') }
fun h(k: Int): Int { calls++; return ((calls * 31 + k * 17 + seed * 7) and 1023) }
fun c(k: Int): Boolean { val r = h(k) % 3 != 0; t("c" + k); return r }
fun p(k: Int): Int { t("p" + k); return h(k) % 50 }
fun n(k: Int): Int? { t("n" + k); return if (h(k) % 4 == 0) null else k }
suspend fun pause(): Unit = suspendCoroutine { k -> queue.addLast { k.resume(Unit) } }
suspend fun s(k: Int): Int { t("s" + k); val r = h(k); if (r % 2 == 0) pause(); if (r % 11 == 0) throw Boom("s" + k); return r % 50 }
suspend fun sn(k: Int): Int? { t("sn" + k); val r = h(k); if (r % 2 == 0) pause(); return if (r % 4 == 1) null else k }
fun f2(a: Int, b: Int): Int { t("f2(" + a + "," + b + ")"); return (a * 3 + b) % 97 }
fun f3(a: Int, b: Int, d: Int): Int { t("f3(" + a + "," + b + "," + d + ")"); return (a * 5 + b * 3 + d) % 97 }
suspend fun s2(a: Int, b: Int): Int { t("s2(" + a + "," + b + ")"); if (h(a) % 2 == 0) pause(); return (a * 3 + b) % 97 }
fun <T> g(a: T, b: Int): T { t("g" + b); return a }
@JvmInline value class V(val v: Int) { fun plus2(b: Int, d: Int): Int { t("V" + v); return (v + b * 2 + d) % 97 } }
class Box(var v: Int) { var w = LongArray(3)
    fun put(a: Int, b: Int): Box { t("put(" + a + "," + b + ")"); v = (v + a * 2 + b) % 97; return this }
    suspend fun sput(a: Int): Box { t("sput" + a); if (h(a) % 2 == 0) pause(); v = (v + a) % 97; return this } }
fun box(k: Int): Box { t("box" + k); return Box(k) }
inline fun times(n: Int, f: (Int) -> Unit) { for (i in 0 until n) f(i) }
inline fun early(k: Int, f: (Int) -> Int): Int { val x = f(k); if (x % 2 == 0) { t("even"); return x / 2 }; return x }
inline fun <T> chk(ok: Boolean, x: T, m: () -> String): T { if (!ok) throw Boom(m()); return x }
fun drive(name: String, f: suspend () -> Int) {
    for (x in 0 until 5) {
        trace.setLength(0); calls = 0; seed = x; queue.clear()
        var end = "never completed"
        f.startCoroutine(Continuation(EmptyCoroutineContext) { r -> end = r.fold({ v -> "ok " + v }, { e -> "failed " + (if (e is Boom) e.message else if (e is NullPointerException) "npe" else if (e is IllegalStateException) "ise" else if (e is IllegalArgumentException) "iae" else "other") }) })
        while (queue.isNotEmpty()) queue.removeFirst()()
        println(name + "/" + x + ": " + trace + end)
    }
}
inline fun <T, R> stackBuffer(n: Int, f: (IntArray) -> R): R = f(IntArray(n))

suspend fun f0(): Int {
    if (c(1)) {
        try {
            l3@ for (i3 in 0..s(4) % 3) {
                val r5 = IntArray(3)
                r5[f2(9, p(8)) % 3] = listOf((n(11) ?: return i3), (n(17) ?: continue@l3)).last()
                t(r5[0] + r5[1] * 2 + r5[2] * 3)
                t((n(24) ?: continue@l3))
            }
            l29@ for (i29 in 1..2) {
                var b34 = Pair(Pair(i29, 8).second, f2(p(40), i29)).second
                val a42 = (p(44) + 9 * 2) % 97
            }
            val r46 = IntArray(3)
            r46[(n(48) ?: return p(51)) % 3] = (if (c(53) && listOf(p(55), p(56)).last() > (sn(58) ?: return p(60))) f2(p(64), 2) else f2(8, 3))
            t(r46[0] + r46[1] * 2 + r46[2] * 3)
        } catch (e: Boom) { t(e.message) }
        try {
            val a70 = n(72).let { if (it == null) return p(75); it + p(78) }
        } catch (e: Boom) { t(e.message) }
    } else {
        val a79 = n(80)!!
    }
    try {
        if (c(82)) {
            require(c(83) || c(84)) { t(9); 1 }
            val a84 = f3(p(86), 6, 3)
            intArrayOf(4, 5).forEach { i89 ->
                t(listOf(6, p(93)).last())
                val o94 = box(94)
                o94.v += chk(c(95), (if (c(96) && p(97) > (n(98) ?: return 0)) p(102) else 6)) { "m95" }
                o94.w[(if (c(104)) V(i89).plus2(9, i89) else return p(109)) % 3] += (n(114) ?: return p(116)).toLong()
                t(o94.v); t(o94.w[0] + o94.w[1] + o94.w[2])
                val a119 = g(i89.toLong(), p(122)).toInt()
            }
        } else {
            val a123 = run { var r124 = 0; while (r124 < 9) { r124 += 4; if (!c(124)) throw Boom("x127") }; r124 }
        }
        val o129 = box(129)
        o129.v = (when ("${8}-${p(133)}".length % 3) { 0 -> g(p(135), 6); 1 -> run { var r137 = 0; while (r137 < 9) { r137 += 4; if (!c(137)) throw Boom("x140") }; r137 }; else -> throw Boom("x143") })
        o129.w[chk(c(145), p(146)) { "m145" } % 3] += g(box(148).put(7, 8).v, run { if (c(151)) return@run 7; p(153) }).toLong()
        t(o129.v); t(o129.w[0] + o129.w[1] + o129.w[2])
        l154@ for (i154 in listOf(1, 2)) {
            val a158 = listOf(listOf(i154, p(162)).last(), listOf(p(164), p(165)).last()).last()
            t(stackBuffer<Int, Int>(2) { q167 -> for (j167 in 0 until q167.size) q167[j167] = f2(j167, i154); i154 + q167[1] })
            try {
                t(stackBuffer<Int, Int>(1) { q172 -> q172[0] = stackBuffer<Int, Int>(2) { q173 -> for (j173 in 0 until q173.size) q173[j173] = f2(j173, p(174)); i154 + q173[1] }; q172[q172.size - 1] = q172[0] + f3(p(177), p(178), i154); q172[0] % 97 })
            } catch (e: Boom) { t(e.message) }
        }
    } catch (e: Boom) { t(e.message) }
    l180@ for (i180 in 1..2) {
        intArrayOf(4, 5).forEach { i190 ->
            val o191 = box(191)
            o191.v = g(5.toLong(), i190).toInt()
            o191.w[stackBuffer<Int, Int>(1) { q195 -> q195[0] = stackBuffer<Int, Int>(1) { q196 -> q196[0] = 5; q196[q196.size - 1] = q196[0] + 3; q196[0] % 97 }; q195[q195.size - 1] = q195[0] + listOf(1, p(201)).last(); q195[0] % 97 } % 3] += (n(203) ?: continue@l180).toLong()
            t(o191.v); t(o191.w[0] + o191.w[1] + o191.w[2])
        }
        intArrayOf(4, 5).forEach { i207 ->
            val r208 = IntArray(3)
            r208[(chk(c(210), i180) { "m210" } + f3(p(213), 4, p(215)) * 2) % 97 % 3] += (if (c(216)) 3 else continue@l180)
            t(r208[0] + r208[1] * 2 + r208[2] * 3)
            l221@ for (i221 in 0..(if (c(222)) i180 else continue@l180) % 3) {
                val r227 = IntArray(3)
                r227[box(228).put(g(6, i221), chk(c(232), p(233)) { "m232" }).v % 3] += early(i221) { x234 -> f2(x234, i207) }
                t(r227[0] + r227[1] * 2 + r227[2] * 3)
                t(Pair(Pair(i221, i207).second, (i221 + p(244) * 2) % 97).second)
                t(early(Pair(i180, i180).second) { x246 -> f2(x246, n(250)!!) })
            }
        }
        intArrayOf(4, 5).forEach { i251 ->
            var b252 = stackBuffer<Int, Int>(2) { q253 -> for (j253 in 0 until q253.size) q253[j253] = f2(j253, p(254)); 7 + q253[1] }
            repeat(2) { i256 ->
                val a257 = intArrayOf(b252, b252)[i256 % 2]
                var b262 = run { var r263 = 0; while (r263 < 9) { r263 += 4; if (!c(263)) continue@l180 }; r263 }
            }
        }
    }
    check(c(268) || c(269)) { t(9); 1 }
    return 0
}
suspend fun f1(): Int {
    try {
        l270@ for (i270 in 3 downTo 1) {
            try {
                t(run { if (c(277)) return@run p(278); 0 })
                val a280 = (if (c(281)) box(282).sput(4).v else g(3, p(286)))
            } catch (e: Boom) { t(e.message) }
            l287@ for (i287 in 2 downTo 1) {
                var b291 = run { var r292 = 0; while (r292 < 9) { r292 += 4; if (!c(292)) return 3 }; r292 }
                val r296 = IntArray(3)
                r296[stackBuffer<Int, Int>(2) { q297 -> for (j297 in 0 until q297.size) q297[j297] = f2(j297, 4); i287 + q297[1] } % 3] += (n(301) ?: continue@l270)
                t(r296[0] + r296[1] * 2 + r296[2] * 3)
            }
            t(n(307)!!)
        }
        var b308 = early("${p(311)}-${p(312)}".length) { x309 -> f2(x309, box(313).sput(1).v) }
        l315@ for (i315 in 0..(if (c(316)) 0 else 2) % 3) {
            t(Pair(i315, b308).second)
            val a323 = run { var r324 = 0; while (r324 < 9) { r324 += 4; if (!c(324)) throw Boom("x327") }; r324 }
            l328@ for (i328 in intArrayOf(3, 4)) {
                t(chk(c(334), early(i328) { x335 -> f2(x335, i328) }) { "m334" })
                val a338 = box(339).put(chk(c(340), i328) { "m340" }, (if (c(342)) 1 else p(344))).v
            }
        }
    } catch (e: Boom) { t(e.message) }
    var i345 = 0
    l345@ while (i345++ < 3) {
        l346@ for (i346 in 0..f3(i345, 7, i345) % 3) {
            var b351 = g(run { var r353 = 0; for (j353 in 0..1) { if (c(353)) r353++; r353 += i346 }; r353 % 97 }.toLong(), n(356).let { if (it == null) return p(358); it + p(360) }).toInt()
        }
    }
    l361@ for (i361 in 1..2) {
        var b364 = stackBuffer<Int, Int>(2) { q365 -> for (j365 in 0 until q365.size) q365[j365] = f2(j365, run { var r366 = 0; while (r366 < 9) { r366 += 4; if (!c(366)) throw Boom("x367") }; r366 }); (if (c(368)) i361 else throw Boom("x370")) + q365[1] }
        t(g(i361, s(372)))
        t(s(375))
    }
    if (c(376)) {
        t((sn(380) ?: 9))
        t(V(n(385).let { if (it == null) return 4; it + p(390) }).plus2(g(9, s(391)), stackBuffer<Int, Int>(2) { q393 -> for (j393 in 0 until q393.size) q393[j393] = f2(j393, 9); 7 + q393[1] }))
        require(c(396) || c(397))
    } else {
        val a397 = f2(1, p(400))
    }
    return 1
}
suspend fun f2(): Int {
    check(c(401) || c(402)) { t(9); 1 }
    var b402 = (when (1 % 3) { 0 -> 6; 1 -> 5; else -> return 1 })
    l410@ for (i410 in 0..g(b402, b402) % 3) {
        l414@ for (i414 in 0..(if (c(415)) i410 else return i410) % 3) {
            var b420 = g(run { var r422 = 0; for (j422 in 0..2) { if (c(422)) r422++; r422 += i414 }; r422 % 97 }, (n(425) ?: continue@l414))
        }
        l429@ for (i429 in intArrayOf(3, 4)) {
            l433@ for (i433 in 0..f2(i429, i410) % 3) {
                t(f3(n(439)!!, g(p(441).toLong(), i429).toInt(), listOf(9, i410).last()))
            }
        }
    }
    b402 = g(p(448), s(447))
    return 2
}
val f3: suspend () -> Int = f3@{
    check(c(449) || c(450)) { t(9); 1 }
    var b450 = (n(452) ?: 7)
    t(n(456)!!)
    l457@ for (i457 in 2 downTo 1) {
        val a460 = f2(p(462), b450)
    }
    3
}
suspend fun f4(): Int {
    l464@ for (i464 in 1..2) {
        times(3) { i468 ->
            val r469 = IntArray(3)
            r469[intArrayOf((n(472) ?: break@l464), box(476).put(8, p(478)).v)[stackBuffer<Int, Int>(1) { q479 -> q479[0] = 9; q479[q479.size - 1] = q479[0] + i468; q479[0] % 97 } % 2] % 3] += early(i468) { x482 -> f2(x482, p(484)) }
            t(r469[0] + r469[1] * 2 + r469[2] * 3)
            l485@ for (i485 in 0..n(486)!! % 3) {
                val r487 = IntArray(3)
                r487[f2(8, i485) % 3] += (when (V(i464).plus2(i468, i485) % 3) { 0 -> f2(i485, i485); 1 -> run { if (c(499)) return@run 8; p(501) }; else -> return 8 })
                t(r487[0] + r487[1] * 2 + r487[2] * 3)
            }
        }
        if (c(506)) {
            val a507 = (try { 0 } catch (e: Boom) { t(e.message); 6 })
            val o511 = box(511)
            o511.v += intArrayOf(stackBuffer<Int, Int>(2) { q513 -> for (j513 in 0 until q513.size) q513[j513] = f2(j513, i464); 3 + q513[1] }, g(a507, a507))[intArrayOf(2, 8)[p(522) % 2] % 2]
            o511.w[stackBuffer<Int, Int>(2) { q523 -> q523[0] = (n(525) ?: throw Boom("x526")); q523[q523.size - 1] = q523[0] + intArrayOf(a507, a507)[p(530) % 2]; q523[0] % 97 } % 3] += sn(533).let { if (it == null) return i464; it + a507 }.toLong()
            t(o511.v); t(o511.w[0] + o511.w[1] + o511.w[2])
        } else {
            t((6 + i464 * 2) % 97)
        }
        val o542 = box(542)
        o542.v += V(0).plus2(i464, i464)
        o542.w[((try { i464 } catch (e: Boom) { t(e.message); 0 }) + sn(553).let { if (it == null) break@l464; it + p(557) } * 2) % 97 % 3] += "${stackBuffer<Int, Int>(3) { q559 -> q559[0] = 5; q559[q559.size - 1] = q559[0] + p(561); q559[0] % 97 }}-${s(562)}".length.toLong()
        t(o542.v); t(o542.w[0] + o542.w[1] + o542.w[2])
    }
    t(early(V(1).plus2(1, p(568))) { x564 -> f2(x564, (if (c(569)) 4 else 9)) })
    val o572 = box(572)
    o572.v += V(g(p(575).toLong(), p(576)).toInt()).plus2(Pair(2, p(579)).second, (when (p(581) % 3) { 0 -> 7; 1 -> 4; else -> return 8 }))
    o572.w[f2(f2(9, p(590)), Pair(p(592), 9).second) % 3] += g(box(595).put(p(596), p(597)).v, s(594)).toLong()
    t(o572.v); t(o572.w[0] + o572.w[1] + o572.w[2])
    if (c(598)) {
        l599@ for (i599 in listOf(1, 2)) {
            val o603 = box(603)
            o603.v += (try { i599 } catch (e: Boom) { t(e.message); p(606) })
            o603.w[g(V(i599).plus2(5, i599), stackBuffer<Int, Int>(2) { q612 -> for (j612 in 0 until q612.size) q612[j612] = f2(j612, 3); i599 + q612[1] }) % 3] += s2(stackBuffer<Int, Int>(1) { q616 -> q616[0] = 1; q616[q616.size - 1] = q616[0] + p(618); q616[0] % 97 }, s2(i599, 1)).toLong()
            t(o603.v); t(o603.w[0] + o603.w[1] + o603.w[2])
            times(3) { i622 ->
                var b623 = chk(c(624), 8) { "m624" }
                var b626 = stackBuffer<Int, Int>(2) { q627 -> for (j627 in 0 until q627.size) q627[j627] = f2(j627, (p(629) + i622 * 2) % 97); stackBuffer<Int, Int>(1) { q631 -> q631[0] = p(632); q631[q631.size - 1] = q631[0] + i622; q631[0] % 97 } + q627[1] }
                t(f3(b626, b626++, stackBuffer<Int, Int>(2) { q636 -> for (j636 in 0 until q636.size) q636[j636] = f2(j636, i599); b626 + q636[1] }))
            }
            check(c(639) || c(640))
        }
        val o640 = box(640)
        o640.v = s2(3, p(643))
        o640.w[n(645).let { if (it == null) throw Boom("x649"); it + 3 } % 3] += s2(chk(c(652), 0) { "m652" }, (try { p(655) } catch (e: Boom) { t(e.message); 7 })).toLong()
        t(o640.v); t(o640.w[0] + o640.w[1] + o640.w[2])
        if (c(657)) {
            try {
                t(V(f3(p(662), p(663), p(664))).plus2(box(665).put(p(666), 9).v, f2(5, p(670))))
                val o671 = box(671)
                o671.v += (if (c(672)) p(673) else throw Boom("x676"))
                o671.w[box(677).put(p(678), 0).v % 3] += (if (c(680) && run { if (c(681)) return@run 1; p(683) } > (n(684) ?: return p(686))) s2(p(691), p(692)) else (if (c(693)) p(694) else 9)).toLong()
                t(o671.v); t(o671.w[0] + o671.w[1] + o671.w[2])
                t(run { if (c(697)) return@run (n(699) ?: return p(702)); (sn(706) ?: p(707)) })
            } catch (e: Boom) { t(e.message) } finally { t("f658") }
            var b708 = (if (c(709)) (n(711) ?: p(713)) else return p(715))
        } else {
            l718@ for (i718 in 2 downTo 1) {
                val r720 = IntArray(3)
                r720[g(stackBuffer<Int, Int>(2) { q722 -> for (j722 in 0 until q722.size) q722[j722] = f2(j722, i718); 5 + q722[1] }.toLong(), listOf(i718, i718).last()).toInt() % 3] = (p(729) + 0 * 2) % 97
                t(r720[0] + r720[1] * 2 + r720[2] * 3)
            }
        }
    } else {
        l731@ for (i731 in intArrayOf(3, 4)) {
            val a735 = stackBuffer<Int, Int>(2) { q736 -> for (j736 in 0 until q736.size) q736[j736] = f2(j736, 4); i731 + q736[1] }
            val o739 = box(739)
            o739.v += early(i731) { x740 -> f2(x740, p(742)) }
            o739.w[f3(listOf(8, 0).last(), (n(748) ?: return i731), run { if (c(752)) return@run p(753); 1 }) % 3] += run { var r755 = 0; while (r755 < 9) { r755 += 4; if (!c(755)) continue@l731 }; r755 }.toLong()
            t(o739.v); t(o739.w[0] + o739.w[1] + o739.w[2])
        }
    }
    return 4
}
suspend fun f5(): Int {
    val a759 = (n(761) ?: throw Boom("x764"))
    l766@ for (i766 in 2 downTo 1) {
        var b774 = n(776).let { if (it == null) continue@l766; it + p(780) }
    }
    l781@ for (i781 in listOf(1, 2)) {
        t(V((n(788) ?: continue@l781)).plus2(stackBuffer<Int, Int>(2) { q792 -> for (j792 in 0 until q792.size) q792[j792] = f2(j792, i781); 2 + q792[1] }, g(p(796), a759)))
    }
    require(c(798) || c(799)) { t(9); 1 }
    pause()
    return 5
}
suspend fun f6(): Int {
    if (c(799)) {
        val o800 = box(800)
        o800.v += (when (1 % 3) { 0 -> 4; 1 -> p(804); else -> return p(806) })
        o800.w[n(809).let { if (it == null) return 4; it + 2 } % 3] += (if (c(815)) g(p(817).toLong(), p(818)).toInt() else return p(820)).toLong()
        t(o800.v); t(o800.w[0] + o800.w[1] + o800.w[2])
    } else {
        l823@ for (i823 in 0 until 2) {
            t((7 + i823 * 2) % 97)
            t((try { (n(833) ?: break@l823) } catch (e: Boom) { t(e.message); (n(838) ?: p(839)) }))
        }
    }
    val o840 = box(840)
    o840.v = f3(3, 7, 4)
    o840.w[(n(846) ?: throw Boom("x850")) % 3] += (try { run { var r853 = 0; while (r853 < 9) { r853 += 4; if (!c(853)) throw Boom("x856") }; r853 } } catch (e: Boom) { t(e.message); V(p(858)).plus2(7, p(860)) }).toLong()
    t(o840.v); t(o840.w[0] + o840.w[1] + o840.w[2])
    var b861 = box(862).sput(p(863)).v
    if (c(864)) {
        t(listOf(p(867), b861).last())
        l869@ for (i869 in listOf(1, 2)) {
            if (c(873)) {
                var b874 = n(875)!!
            } else {
                t(n(878).let { if (it == null) throw Boom("x881"); it + b861 })
            }
            t(Pair(box(886).put(p(887), 1).v, f2(i869, i869)).second)
        }
    } else {
        t((when (2 % 3) { 0 -> 5; 1 -> p(896); else -> throw Boom("x899") }))
    }
    return 6
}
val f7: suspend () -> Int = f7@{
    val a900 = stackBuffer<Int, Int>(3) { q901 -> q901[0] = g(p(903).toLong(), p(904)).toInt(); q901[q901.size - 1] = q901[0] + stackBuffer<Int, Int>(2) { q905 -> for (j905 in 0 until q905.size) q905[j905] = f2(j905, p(906)); p(907) + q905[1] }; q901[0] % 97 }
    t(V((9 + 5 * 2) % 97).plus2((a900 + p(915) * 2) % 97, s2(2, 4)))
    l919@ for (i919 in intArrayOf(3, 4)) {
        try {
            if (c(928)) {
                var b929 = intArrayOf(n(931)!!, n(933).let { if (it == null) return@f7 i919; it + i919 })[box(938).put(p(939), p(940)).v % 2]
                require(c(941) || c(942)) { t(9); 1 }
            } else {
                val a942 = (try { 6 } catch (e: Boom) { t(e.message); 9 })
            }
        } catch (e: Boom) { t(e.message) }
        if (c(946)) {
            t(f2(a900, a900))
        } else {
            var b951 = (if (c(952)) p(953) else throw Boom("x956"))
        }
        if (c(957)) {
            t((n(960) ?: return@f7 i919))
            l965@ for (i965 in intArrayOf(3, 4)) {
                val a969 = Pair(p(971), i919).second
                var b973 = Pair(a969, a969).second
                val o977 = box(977)
                o977.v = run { if (c(978)) return@run 7; i919 }
                o977.w[(when (a969 % 3) { 0 -> p(983); 1 -> i919; else -> continue@l919 }) % 3] += run { var r988 = 0; for (j988 in 0..2) { if (c(988)) break; r988 += a969 }; r988 % 97 }.toLong()
                t(o977.v); t(o977.w[0] + o977.w[1] + o977.w[2])
            }
            var b990 = chk(c(991), i919) { "m991" }
        } else {
            t(g(listOf(i919, i919).last(), n(999).let { if (it == null) return@f7 6; it + p(1003) }))
        }
    }
    val a1004 = (if (c(1005)) a900 else return@f7 a900)
    7
}
suspend fun f8(): Int {
    l1010@ for (i1010 in intArrayOf(3, 4)) {
        times(2) { i1014 ->
            t(run { var r1016 = 0; for (j1016 in 0..1) { if (c(1016)) break; r1016 += p(1017) }; r1016 % 97 })
        }
        if (c(1018)) {
            t(listOf(1, 0).last())
            val a1023 = (n(1025) ?: break@l1010)
        } else {
            t((when (stackBuffer<Int, Int>(1) { q1032 -> q1032[0] = 3; q1032[q1032.size - 1] = q1032[0] + i1010; q1032[0] % 97 } % 3) { 0 -> (if (c(1035)) 5 else p(1037)); 1 -> listOf(i1010, p(1040)).last(); else -> continue@l1010 }))
        }
        intArrayOf(4, 5).forEach { i1045 ->
            l1046@ for (i1046 in 1..2) {
                val r1049 = IntArray(3)
                r1049[g(i1045, i1046) % 3] = V(i1010).plus2(i1045, i1010)
                t(r1049[0] + r1049[1] * 2 + r1049[2] * 3)
                check(c(1057) || c(1058))
                require(c(1058) || c(1059))
            }
            var b1059 = stackBuffer<Int, Int>(2) { q1060 -> q1060[0] = i1010; q1060[q1060.size - 1] = q1060[0] + i1045; q1060[0] % 97 }
        }
    }
    l1063@ for (i1063 in intArrayOf(3, 4)) {
        l1067@ for (i1067 in intArrayOf(3, 4)) {
            intArrayOf(4, 5).forEach { i1073 ->
                val a1074 = intArrayOf(run { var r1076 = 0; for (j1076 in 0..1) { if (c(1076)) r1076++; r1076 += 9 }; r1076 % 97 }, stackBuffer<Int, Int>(2) { q1078 -> q1078[0] = p(1079); q1078[q1078.size - 1] = q1078[0] + i1067; q1078[0] % 97 })[run { var r1081 = 0; while (r1081 < 9) { r1081 += 4; if (!c(1081)) continue@l1067 }; r1081 } % 2]
                require(c(1085) || c(1086)) { t(9); 1 }
                val a1086 = run { if (c(1087)) return@run 8; a1074 }
            }
        }
        val a1090 = g(stackBuffer<Int, Int>(2) { q1092 -> for (j1092 in 0 until q1092.size) q1092[j1092] = f2(j1092, 9); 1 + q1092[1] }, (sn(1097) ?: continue@l1063))
        var b1101 = listOf(i1063, i1063).last()
    }
    times(3) { i1105 ->
        l1106@ for (i1106 in listOf(1, 2)) {
            var b1113 = Pair(i1106, i1105).second
            require(c(1117) || c(1118))
        }
    }
    val a1118 = f2(V(4).plus2(8, 0), n(1125).let { if (it == null) return p(1127); it + 5 })
    return 8
}
suspend fun f9(): Int {
    t(box(1132).put(1, 3).v)
    t((if (c(1136) && (p(1138) + 4 * 2) % 97 > (n(1140) ?: return p(1143))) intArrayOf(p(1147), p(1148))[p(1149) % 2] else (n(1151) ?: return 3)))
    val o1156 = box(1156)
    o1156.v = n(1158).let { if (it == null) return 9; it + p(1163) }
    o1156.w[V(4).plus2(p(1166), 3) % 3] += g(p(1169), s(1168)).toLong()
    t(o1156.v); t(o1156.w[0] + o1156.w[1] + o1156.w[2])
    val r1170 = IntArray(3)
    r1170[(if (c(1171)) p(1172) else p(1173)) % 3] += f3(p(1175), p(1176), p(1177))
    t(r1170[0] + r1170[1] * 2 + r1170[2] * 3)
    return 9
}
suspend fun f10(): Int {
    val o1178 = box(1178)
    o1178.v += stackBuffer<Int, Int>(3) { q1179 -> q1179[0] = 4; q1179[q1179.size - 1] = q1179[0] + p(1181); q1179[0] % 97 }
    o1178.w[g(p(1183).toLong(), 9).toInt() % 3] += stackBuffer<Int, Int>(2) { q1185 -> q1185[0] = p(1186); q1185[q1185.size - 1] = q1185[0] + p(1187); q1185[0] % 97 }.toLong()
    t(o1178.v); t(o1178.w[0] + o1178.w[1] + o1178.w[2])
    try {
        l1189@ for (i1189 in 0..stackBuffer<Int, Int>(2) { q1190 -> for (j1190 in 0 until q1190.size) q1190[j1190] = f2(j1190, p(1191)); 2 + q1190[1] } % 3) {
            try {
                var b1194 = (5 + 8 * 2) % 97
                var b1198 = run { var r1199 = 0; for (j1199 in 0..1) { if (c(1199)) break; r1199 += box(1200).put(8, i1189).v }; r1199 % 97 }
                t(stackBuffer<Int, Int>(2) { q1204 -> q1204[0] = Pair(1, b1194).second; q1204[q1204.size - 1] = q1204[0] + (when (i1189 % 3) { 0 -> 9; 1 -> i1189; else -> throw Boom("x1212") }); q1204[0] % 97 })
            } catch (e: Boom) { t(e.message) }
            l1213@ for (i1213 in 3 downTo 1) {
                val o1217 = box(1217)
                o1217.v = (if (c(1218) && i1189 > (n(1220) ?: throw Boom("x1223"))) 5 else i1213)
                o1217.w[V(p(1227)).plus2(9, i1189) % 3] += g(run { var r1231 = 0; while (r1231 < 9) { r1231 += 4; if (!c(1231)) continue@l1189 }; r1231 }.toLong(), stackBuffer<Int, Int>(2) { q1235 -> for (j1235 in 0 until q1235.size) q1235[j1235] = f2(j1235, i1189); i1189 + q1235[1] }).toInt().toLong()
                t(o1217.v); t(o1217.w[0] + o1217.w[1] + o1217.w[2])
                t((if (c(1239)) i1213 else return p(1241)))
                t(listOf(V(p(1247)).plus2(i1189, i1189), (n(1251) ?: i1189)).last())
            }
            require(c(1253) || c(1254)) { t(9); 1 }
        }
        val a1254 = stackBuffer<Int, Int>(3) { q1255 -> q1255[0] = 1; q1255[q1255.size - 1] = q1255[0] + p(1257); q1255[0] % 97 }
        l1258@ for (i1258 in 3 downTo 1) {
            val o1261 = box(1261)
            o1261.v = f2((if (c(1263) && 9 > (n(1265) ?: continue@l1258)) a1254 else i1258), run { var r1271 = 0; for (j1271 in 0..2) { if (c(1271)) continue; r1271 += i1258 }; r1271 % 97 })
            o1261.w[g(i1258.toLong(), a1254).toInt() % 3] += (if (c(1276)) (if (c(1277)) 1 else a1254) else throw Boom("x1282")).toLong()
            t(o1261.v); t(o1261.w[0] + o1261.w[1] + o1261.w[2])
            if (c(1284)) {
                val o1285 = box(1285)
                o1285.v += n(1287).let { if (it == null) break@l1258; it + p(1291) }
                o1285.w[(try { p(1293) } catch (e: Boom) { t(e.message); p(1294) }) % 3] += chk(c(1295), a1254) { "m1295" }.toLong()
                t(o1285.v); t(o1285.w[0] + o1285.w[1] + o1285.w[2])
            } else {
                val r1297 = IntArray(3)
                r1297[stackBuffer<Int, Int>(2) { q1298 -> q1298[0] = run { var r1299 = 0; while (r1299 < 9) { r1299 += 4; if (!c(1299)) throw Boom("x1300") }; r1299 }; q1298[q1298.size - 1] = q1298[0] + early(p(1302)) { x1301 -> f2(x1301, i1258) }; q1298[0] % 97 } % 3] = (n(1305) ?: throw Boom("x1308"))
                t(r1297[0] + r1297[1] * 2 + r1297[2] * 3)
            }
            val a1309 = (n(1311) ?: return p(1313))
        }
    } catch (e: Boom) { t(e.message) }
    l1315@ for (i1315 in 0..run { var r1316 = 0; while (r1316 < 9) { r1316 += 4; if (!c(1316)) return 3 }; r1316 } % 3) {
        val r1320 = IntArray(3)
        r1320[V(stackBuffer<Int, Int>(2) { q1322 -> for (j1322 in 0 until q1322.size) q1322[j1322] = f2(j1322, i1315); 9 + q1322[1] }).plus2(stackBuffer<Int, Int>(1) { q1325 -> q1325[0] = 1; q1325[q1325.size - 1] = q1325[0] + 4; q1325[0] % 97 }, stackBuffer<Int, Int>(2) { q1328 -> for (j1328 in 0 until q1328.size) q1328[j1328] = f2(j1328, p(1329)); 1 + q1328[1] }) % 3] += g(chk(c(1332), p(1333)) { "m1332" }.toLong(), (when (i1315 % 3) { 0 -> i1315; 1 -> i1315; else -> continue@l1315 })).toInt()
        t(r1320[0] + r1320[1] * 2 + r1320[2] * 3)
        l1341@ for (i1341 in 0..intArrayOf(9, 6)[i1315 % 2] % 3) {
            l1346@ for (i1346 in 2 downTo 1) {
                t(run { if (c(1351)) return@run stackBuffer<Int, Int>(2) { q1352 -> for (j1352 in 0 until q1352.size) q1352[j1352] = f2(j1352, p(1353)); p(1354) + q1352[1] }; (if (c(1355)) 7 else return p(1357)) })
            }
            l1360@ for (i1360 in 0..run { var r1361 = 0; for (j1361 in 0..1) { if (c(1361)) continue; r1361 += i1341 }; r1361 % 97 } % 3) {
                val a1363 = (if (c(1364)) g(i1315, 0) else "${1}-${i1315}".length)
                val a1371 = listOf((n(1374) ?: break@l1315), (when (p(1379) % 3) { 0 -> p(1380); 1 -> i1341; else -> continue@l1360 })).last()
            }
            val a1385 = (if (c(1386) && (try { p(1388) } catch (e: Boom) { t(e.message); i1341 }) > (n(1390) ?: break@l1315)) (n(1396) ?: continue@l1315) else g(i1315.toLong(), i1341).toInt())
        }
        l1403@ for (i1403 in listOf(1, 2)) {
            intArrayOf(4, 5).forEach { i1407 ->
                val r1408 = IntArray(3)
                r1408[(if (c(1409)) run { if (c(1410)) return@run i1403; 0 } else continue@l1403) % 3] += intArrayOf(n(1418)!!, (n(1420) ?: i1315))[run { var r1422 = 0; while (r1422 < 9) { r1422 += 4; if (!c(1422)) return i1403 }; r1422 } % 2]
                t(r1408[0] + r1408[1] * 2 + r1408[2] * 3)
                var b1426 = listOf((n(1429) ?: break@l1315), run { var r1433 = 0; for (j1433 in 0..2) { if (c(1433)) break; r1433 += 7 }; r1433 % 97 }).last()
                val a1435 = run { if (c(1436)) return@run (when (i1403 % 3) { 0 -> i1403; 1 -> 1; else -> continue@l1403 }); stackBuffer<Int, Int>(3) { q1444 -> q1444[0] = 6; q1444[q1444.size - 1] = q1444[0] + 1; q1444[0] % 97 } }
            }
            t((try { i1315 } catch (e: Boom) { t(e.message); i1315 }))
            repeat(2) { i1451 ->
                var b1452 = run { var r1453 = 0; for (j1453 in 0..1) { if (c(1453)) break; r1453 += p(1454) }; r1453 % 97 }
                val a1455 = n(1456)!!
                val o1457 = box(1457)
                o1457.v += run { var r1458 = 0; for (j1458 in 0..2) { if (c(1458)) break; r1458 += listOf(a1455, a1455).last() }; r1458 % 97 }
                o1457.w[chk(c(1462), i1451) { "m1462" } % 3] += f3(i1451, a1455, b1452).toLong()
                t(o1457.v); t(o1457.w[0] + o1457.w[1] + o1457.w[2])
            }
        }
    }
    var b1468 = (if (c(1469)) p(1470) else 3)
    return 10
}
val f11: suspend () -> Int = f11@{
    if (c(1472)) {
        try {
            var b1474 = g(p(1476), 4)
        } catch (e: Boom) { t(e.message) }
        intArrayOf(4, 5).forEach { i1478 ->
            val a1479 = listOf(run { if (c(1481)) return@run p(1482); p(1483) }, g(p(1485).toLong(), i1478).toInt()).last()
            if (c(1487)) {
                t((intArrayOf(i1478, a1479)[i1478 % 2] + f2(8, p(1496)) * 2) % 97)
            } else {
                t(stackBuffer<Int, Int>(3) { q1498 -> q1498[0] = g(p(1500).toLong(), 0).toInt(); q1498[q1498.size - 1] = q1498[0] + stackBuffer<Int, Int>(2) { q1502 -> for (j1502 in 0 until q1502.size) q1502[j1502] = f2(j1502, a1479); a1479 + q1502[1] }; q1498[0] % 97 })
            }
            if (c(1505)) {
                t(g((n(1509) ?: return@f11 i1478).toLong(), run { if (c(1513)) return@run a1479; i1478 }).toInt())
                t(f2(1, a1479))
                var b1520 = g(g(i1478.toLong(), i1478).toInt().toLong(), g(p(1526).toLong(), a1479).toInt()).toInt()
            } else {
                var b1528 = run { var r1529 = 0; for (j1529 in 0..2) { if (c(1529)) r1529++; r1529 += (try { i1478 } catch (e: Boom) { t(e.message); i1478 }) }; r1529 % 97 }
            }
        }
        l1533@ for (i1533 in intArrayOf(3, 4)) {
            try {
                t(Pair((7 + i1533 * 2) % 97, stackBuffer<Int, Int>(2) { q1543 -> for (j1543 in 0 until q1543.size) q1543[j1543] = f2(j1543, i1533); i1533 + q1543[1] }).second)
            } catch (e: Boom) { t(e.message) } finally { t("f1537") }
            var b1546 = (n(1548) ?: return@f11 6)
        }
    } else {
        t((when (V(0).plus2(p(1557), p(1558)) % 3) { 0 -> (try { p(1560) } catch (e: Boom) { t(e.message); p(1561) }); 1 -> run { var r1562 = 0; for (j1562 in 0..2) { if (c(1562)) continue; r1562 += 3 }; r1562 % 97 }; else -> throw Boom("x1566") }))
    }
    require(c(1568) || c(1569))
    var b1569 = g(5.toLong(), 7).toInt()
    l1573@ for (i1573 in listOf(1, 2)) {
        val o1579 = box(1579)
        o1579.v += (n(1581) ?: (n(1583) ?: 5))
        o1579.w[stackBuffer<Int, Int>(2) { q1585 -> for (j1585 in 0 until q1585.size) q1585[j1585] = f2(j1585, early(p(1587)) { x1586 -> f2(x1586, p(1588)) }); (if (c(1589)) b1569 else throw Boom("x1591")) + q1585[1] } % 3] += Pair(g(b1569.toLong(), 0).toInt(), run { var r1596 = 0; for (j1596 in 0..2) { if (c(1596)) break; r1596 += 5 }; r1596 % 97 }).second.toLong()
        t(o1579.v); t(o1579.w[0] + o1579.w[1] + o1579.w[2])
    }
    11
}
suspend fun f12(): Int {
    val a1598 = (if (c(1599)) g(0, s(1600)) else intArrayOf(p(1603), p(1604))[p(1605) % 2])
    check(c(1606) || c(1607))
    val a1607 = g(a1598.toLong(), a1598).toInt()
    val r1611 = IntArray(3)
    r1611[run { if (c(1612)) return@run a1607; p(1614) } % 3] = box(1615).put(a1598, a1598).v
    t(r1611[0] + r1611[1] * 2 + r1611[2] * 3)
    return 12
}
suspend fun f13(): Int {
    var b1618 = f2(p(1620), p(1621))
    intArrayOf(4, 5).forEach { i1622 ->
        val o1623 = box(1623)
        o1623.v += box(1624).sput(b1618).v
        o1623.w[f2((3 + 8 * 2) % 97, g(i1622.toLong(), b1618).toInt()) % 3] += (n(1634) ?: 0).toLong()
        t(o1623.v); t(o1623.w[0] + o1623.w[1] + o1623.w[2])
    }
    val a1637 = early((n(1640) ?: p(1642))) { x1638 -> f2(x1638, stackBuffer<Int, Int>(2) { q1643 -> q1643[0] = p(1644); q1643[q1643.size - 1] = q1643[0] + 7; q1643[0] % 97 }) }
    var b1646 = stackBuffer<Int, Int>(2) { q1647 -> for (j1647 in 0 until q1647.size) q1647[j1647] = f2(j1647, stackBuffer<Int, Int>(2) { q1648 -> for (j1648 in 0 until q1648.size) q1648[j1648] = f2(j1648, a1637); a1637 + q1648[1] }); stackBuffer<Int, Int>(1) { q1651 -> q1651[0] = a1637; q1651[q1651.size - 1] = q1651[0] + p(1653); q1651[0] % 97 } + q1647[1] }
    return 13
}
suspend fun f14(): Int {
    l1654@ for (i1654 in intArrayOf(3, 4)) {
        val a1658 = n(1659)!!
        l1660@ for (i1660 in intArrayOf(3, 4)) {
            try {
                var b1665 = chk(c(1666), g(p(1668).toLong(), p(1669)).toInt()) { "m1666" }
                require(c(1670) || c(1671)) { t(9); 1 }
                b1665 += f2(b1665, run { b1665 = (when (0 % 3) { 0 -> i1654; 1 -> 3; else -> return p(1677) }); b1665 + 1 })
            } catch (e: Boom) { t(e.message) } finally { t("f1664") }
        }
        if (c(1680)) {
            val o1681 = box(1681)
            o1681.v += g(p(1683), i1654)
            o1681.w[Pair(stackBuffer<Int, Int>(2) { q1686 -> for (j1686 in 0 until q1686.size) q1686[j1686] = f2(j1686, p(1687)); p(1688) + q1686[1] }, s(1689)).second % 3] += run { if (c(1690)) return@run p(1691); p(1692) }.toLong()
            t(o1681.v); t(o1681.w[0] + o1681.w[1] + o1681.w[2])
            val r1693 = IntArray(3)
            r1693[n(1694)!! % 3] = stackBuffer<Int, Int>(2) { q1695 -> for (j1695 in 0 until q1695.size) q1695[j1695] = f2(j1695, i1654); p(1697) + q1695[1] }
            t(r1693[0] + r1693[1] * 2 + r1693[2] * 3)
            val a1698 = n(1699)!!
        } else {
            val a1700 = early(p(1702)) { x1701 -> f2(x1701, 5) }
        }
    }
    var i1704 = 0
    l1704@ while (i1704++ < 3) {
        var b1705 = early(early(p(1708)) { x1707 -> f2(x1707, p(1709)) }) { x1706 -> f2(x1706, V(i1704).plus2(i1704, p(1713))) }
        t(f3(b1705, b1705++, b1705))
    }
    var b1717 = listOf(4, 0).last()
    val a1721 = V(p(1723)).plus2(b1717, 3)
    return 14
}
val f15: suspend () -> Int = f15@{
    l1726@ for (i1726 in listOf(1, 2)) {
        if (c(1730)) {
            repeat(2) { i1731 ->
                var b1732 = chk(c(1733), p(1734)) { "m1733" }
            }
            val r1735 = IntArray(3)
            r1735[(when (p(1737) % 3) { 0 -> i1726; 1 -> i1726; else -> continue@l1726 }) % 3] += stackBuffer<Int, Int>(2) { q1743 -> for (j1743 in 0 until q1743.size) q1743[j1743] = f2(j1743, 8); i1726 + q1743[1] }
            t(r1735[0] + r1735[1] * 2 + r1735[2] * 3)
            times(2) { i1746 ->
                check(c(1747) || c(1748)) { t(9); 1 }
            }
        } else {
            if (c(1748)) {
                check(c(1749) || c(1750)) { t(9); 1 }
                val o1750 = box(1750)
                o1750.v += (p(1752) + i1726 * 2) % 97
                o1750.w[f3(7, p(1756), 2) % 3] += run { var r1758 = 0; for (j1758 in 0..1) { if (c(1758)) continue; r1758 += p(1759) }; r1758 % 97 }.toLong()
                t(o1750.v); t(o1750.w[0] + o1750.w[1] + o1750.w[2])
            } else {
                val a1760 = n(1761)!!
            }
        }
        if (c(1762)) {
            if (c(1763)) {
                val a1764 = stackBuffer<Int, Int>(2) { q1765 -> for (j1765 in 0 until q1765.size) q1765[j1765] = f2(j1765, 3); 8 + q1765[1] }
                require(c(1768) || c(1769))
            } else {
                val o1769 = box(1769)
                o1769.v += n(1770)!!
                o1769.w[run { var r1771 = 0; while (r1771 < 9) { r1771 += 4; if (!c(1771)) return@f15 p(1773) }; r1771 } % 3] += run { var r1775 = 0; for (j1775 in 0..1) { if (c(1775)) break; r1775 += p(1776) }; r1775 % 97 }.toLong()
                t(o1769.v); t(o1769.w[0] + o1769.w[1] + o1769.w[2])
            }
            t(run { if (c(1778)) return@run box(1779).put(i1726, i1726).v; f2(i1726, p(1784)) })
            var b1785 = Pair(0, 4).second
        } else {
            if (c(1789)) {
                var b1790 = run { var r1791 = 0; for (j1791 in 0..2) { if (c(1791)) continue; r1791 += i1726 }; r1791 % 97 }
                val r1793 = IntArray(3)
                r1793[early(run { if (c(1795)) return@run p(1796); i1726 }) { x1794 -> f2(x1794, V(i1726).plus2(i1726, i1726)) } % 3] += box(1802).put(p(1803), b1790).v
                t(r1793[0] + r1793[1] * 2 + r1793[2] * 3)
                val a1805 = stackBuffer<Int, Int>(2) { q1806 -> q1806[0] = "${p(1808)}-${i1726}".length; q1806[q1806.size - 1] = q1806[0] + g(p(1811), p(1812)); q1806[0] % 97 }
            } else {
                require(c(1813) || c(1814)) { t(9); 1 }
            }
        }
    }
    var b1814 = (n(1816) ?: return@f15 p(1819))
    val o1822 = box(1822)
    o1822.v += f3(5, p(1825), 2)
    o1822.w["${6}-${p(1829)}".length % 3] += V(b1814).plus2(b1814, b1814).toLong()
    t(o1822.v); t(o1822.w[0] + o1822.w[1] + o1822.w[2])
    try {
        l1835@ for (i1835 in listOf(1, 2)) {
            l1843@ for (i1843 in 0..f3(b1814, i1835, 5) % 3) {
                val r1848 = IntArray(3)
                r1848[n(1850).let { if (it == null) continue@l1835; it + i1835 } % 3] = run { var r1856 = 0; while (r1856 < 9) { r1856 += 4; if (!c(1856)) return@f15 p(1858) }; r1856 }
                t(r1848[0] + r1848[1] * 2 + r1848[2] * 3)
                b1814 = "${run { if (c(1863)) return@run i1835; b1814 }}-${f3(b1814, b1814++, i1843)}".length
                require(c(1868) || c(1869))
            }
        }
        l1869@ for (i1869 in intArrayOf(3, 4)) {
            val a1872 = (if (c(1873)) g(4, i1869) else break@l1869)
        }
    } catch (e: Boom) { t(e.message) } finally { t("f1834") }
    15
}
suspend fun f16(): Int {
    try {
        check(c(1882) || c(1883)) { t(9); 1 }
    } catch (e: Boom) { t(e.message) } finally { t("f1881") }
    l1883@ for (i1883 in 3 downTo 1) {
        if (c(1887)) {
            if (c(1888)) {
                val a1889 = stackBuffer<Int, Int>(3) { q1890 -> q1890[0] = i1883; q1890[q1890.size - 1] = q1890[0] + 2; q1890[0] % 97 }
                var b1893 = V(i1883).plus2(1, a1889)
            } else {
                val o1898 = box(1898)
                o1898.v += (if (c(1899)) (try { 6 } catch (e: Boom) { t(e.message); i1883 }) else return p(1904))
                o1898.w[chk(c(1907), i1883) { "m1907" } % 3] += stackBuffer<Int, Int>(2) { q1909 -> for (j1909 in 0 until q1909.size) q1909[j1909] = f2(j1909, i1883); 3 + q1909[1] }.toLong()
                t(o1898.v); t(o1898.w[0] + o1898.w[1] + o1898.w[2])
            }
        } else {
            if (c(1912)) {
                t((when (i1883 % 3) { 0 -> i1883; 1 -> i1883; else -> return i1883 }))
                val a1921 = intArrayOf(g(i1883.toLong(), i1883).toInt(), (n(1927) ?: p(1928)))[(if (c(1929) && i1883 > (n(1931) ?: return 6)) 6 else p(1936)) % 2]
            } else {
                var b1937 = stackBuffer<Int, Int>(3) { q1938 -> q1938[0] = stackBuffer<Int, Int>(3) { q1939 -> q1939[0] = p(1940); q1939[q1939.size - 1] = q1939[0] + 6; q1939[0] % 97 }; q1938[q1938.size - 1] = q1938[0] + early(i1883) { x1942 -> f2(x1942, 6) }; q1938[0] % 97 }
            }
        }
    }
    l1945@ for (i1945 in 2 downTo 1) {
        val a1949 = intArrayOf(Pair(i1945, i1945).second, f3(p(1955), i1945, 0))[(try { p(1959) } catch (e: Boom) { t(e.message); i1945 }) % 2]
    }
    t(box(1962).sput(p(1963)).v)
    return 16
}
suspend fun f17(): Int {
    var b1964 = stackBuffer<Int, Int>(1) { q1965 -> q1965[0] = p(1966); q1965[q1965.size - 1] = q1965[0] + 5; q1965[0] % 97 }
    if (c(1968)) {
        l1969@ for (i1969 in 2 downTo 1) {
            check(c(1973) || c(1974)) { t(9); 1 }
            try {
                require(c(1975) || c(1976)) { t(9); 1 }
                val o1976 = box(1976)
                o1976.v += f2(6, b1964)
                o1976.w[f2(i1969, b1964) % 3] += (try { 6 } catch (e: Boom) { t(e.message); p(1985) }).toLong()
                t(o1976.v); t(o1976.w[0] + o1976.w[1] + o1976.w[2])
            } catch (e: Boom) { t(e.message) }
            l1986@ for (i1986 in 3 downTo 1) {
                val a1989 = (if (c(1990) && stackBuffer<Int, Int>(1) { q1991 -> q1991[0] = b1964; q1991[q1991.size - 1] = q1991[0] + i1969; q1991[0] % 97 } > (n(1994) ?: throw Boom("x1997"))) (n(2000) ?: i1986) else (if (c(2002)) p(2003) else return b1964))
                t(stackBuffer<Int, Int>(3) { q2008 -> q2008[0] = Pair(p(2010), 4).second; q2008[q2008.size - 1] = q2008[0] + (when (p(2013) % 3) { 0 -> p(2014); 1 -> 8; else -> throw Boom("x2016") }); q2008[0] % 97 })
                b1964 += (n(2019) ?: return 8)
            }
        }
        l2023@ for (i2023 in 0..(p(2025) + 4 * 2) % 97 % 3) {
            require(c(2027) || c(2028)) { t(9); 1 }
        }
    } else {
        l2028@ for (i2028 in 2 downTo 1) {
            val a2032 = stackBuffer<Int, Int>(2) { q2033 -> for (j2033 in 0 until q2033.size) q2033[j2033] = f2(j2033, run { if (c(2034)) return@run i2028; 1 }); g(5, i2028) + q2033[1] }
        }
    }
    b1964 += f2(b1964, p(2043))
    val a2044 = Pair(early(0) { x2046 -> f2(x2046, 0) }, early(b1964) { x2049 -> f2(x2049, b1964) }).second
    pause()
    return 17
}
suspend fun f18(): Int {
    repeat(2) { i2052 ->
        l2053@ for (i2053 in 2 downTo 1) {
            check(c(2057) || c(2058)) { t(9); 1 }
            val a2058 = run { var r2059 = 0; for (j2059 in 0..2) { if (c(2059)) continue; r2059 += 8 }; r2059 % 97 }
            t(n(2062)!!)
        }
        if (c(2063)) {
            l2064@ for (i2064 in 1..3) {
                val a2068 = g(i2064.toLong(), i2064).toInt()
                t(chk(c(2073), a2068) { "m2073" })
                val a2075 = stackBuffer<Int, Int>(2) { q2076 -> for (j2076 in 0 until q2076.size) q2076[j2076] = f2(j2076, i2052); 0 + q2076[1] }
            }
            if (c(2079)) {
                val o2080 = box(2080)
                o2080.v += ((n(2083) ?: throw Boom("x2086")) + run { var r2087 = 0; for (j2087 in 0..2) { if (c(2087)) continue; r2087 += i2052 }; r2087 % 97 } * 2) % 97
                o2080.w[f3(i2052, 1, 0) % 3] += stackBuffer<Int, Int>(2) { q2093 -> for (j2093 in 0 until q2093.size) q2093[j2093] = f2(j2093, V(i2052).plus2(p(2096), i2052)); (when (i2052 % 3) { 0 -> p(2100); 1 -> p(2101); else -> throw Boom("x2102") }) + q2093[1] }.toLong()
                t(o2080.v); t(o2080.w[0] + o2080.w[1] + o2080.w[2])
            } else {
                check(c(2103) || c(2104))
            }
            val a2104 = g((n(2107) ?: return i2052).toLong(), (n(2112) ?: return i2052)).toInt()
        } else {
            l2116@ for (i2116 in 3 downTo 1) {
                val o2120 = box(2120)
                o2120.v = ((n(2123) ?: return i2052) + (n(2128) ?: break@l2116) * 2) % 97
                o2120.w[f3(p(2133), p(2134), i2116) % 3] += "${stackBuffer<Int, Int>(1) { q2137 -> q2137[0] = i2116; q2137[q2137.size - 1] = q2137[0] + p(2139); q2137[0] % 97 }}-${stackBuffer<Int, Int>(2) { q2140 -> for (j2140 in 0 until q2140.size) q2140[j2140] = f2(j2140, 6); i2052 + q2140[1] }}".length.toLong()
                t(o2120.v); t(o2120.w[0] + o2120.w[1] + o2120.w[2])
                val o2143 = box(2143)
                o2143.v += (try { 6 } catch (e: Boom) { t(e.message); i2052 })
                o2143.w[(if (c(2147)) i2116 else throw Boom("x2151")) % 3] += f2(i2116, p(2154)).toLong()
                t(o2143.v); t(o2143.w[0] + o2143.w[1] + o2143.w[2])
            }
        }
    }
    l2155@ for (i2155 in 0 until 3) {
        l2160@ for (i2160 in listOf(1, 2)) {
            val r2165 = IntArray(3)
            r2165[stackBuffer<Int, Int>(1) { q2166 -> q2166[0] = i2155; q2166[q2166.size - 1] = q2166[0] + p(2168); q2166[0] % 97 } % 3] = run { var r2169 = 0; while (r2169 < 9) { r2169 += 4; if (!c(2169)) return p(2171) }; r2169 }
            t(r2165[0] + r2165[1] * 2 + r2165[2] * 3)
            t((n(2176) ?: i2155))
            intArrayOf(4, 5).forEach { i2178 ->
                val a2179 = (try { g(8.toLong(), 3).toInt() } catch (e: Boom) { t(e.message); (n(2185) ?: continue@l2160) })
                val o2189 = box(2189)
                o2189.v += n(2191).let { if (it == null) return p(2192); it + a2179 }
                o2189.w[(if (c(2197) && a2179 > (n(2199) ?: throw Boom("x2202"))) p(2203) else 3) % 3] += (if (c(2205)) i2155 else i2155).toLong()
                t(o2189.v); t(o2189.w[0] + o2189.w[1] + o2189.w[2])
                val a2208 = stackBuffer<Int, Int>(2) { q2209 -> q2209[0] = f2(i2155, i2160); q2209[q2209.size - 1] = q2209[0] + "${i2178}-${i2178}".length; q2209[0] % 97 }
            }
        }
        l2216@ for (i2216 in listOf(1, 2)) {
            require(c(2220) || c(2221)) { t(9); 1 }
            check(c(2221) || c(2222))
        }
    }
    if (c(2222)) {
        check(c(2223) || c(2224)) { t(9); 1 }
        try {
            l2225@ for (i2225 in 0..early(5) { x2226 -> f2(x2226, 2) } % 3) {
                val r2229 = IntArray(3)
                r2229[(i2225 + i2225 * 2) % 97 % 3] = g(run { if (c(2234)) return@run 6; i2225 }.toLong(), f2(p(2238), i2225)).toInt()
                t(r2229[0] + r2229[1] * 2 + r2229[2] * 3)
            }
        } catch (e: Boom) { t(e.message) } finally { t("f2224") }
        val a2240 = (try { 7 } catch (e: Boom) { t(e.message); 2 })
    } else {
        if (c(2244)) {
            require(c(2245) || c(2246)) { t(9); 1 }
            intArrayOf(4, 5).forEach { i2246 ->
                t((n(2249) ?: throw Boom("x2252")))
                check(c(2253) || c(2254)) { t(9); 1 }
            }
        } else {
            intArrayOf(4, 5).forEach { i2254 ->
                val r2255 = IntArray(3)
                r2255[V(i2254).plus2(p(2258), p(2259)) % 3] += s(2260)
                t(r2255[0] + r2255[1] * 2 + r2255[2] * 3)
                var b2261 = g(chk(c(2263), p(2264)) { "m2263" }, s(2262))
                val a2265 = stackBuffer<Int, Int>(2) { q2266 -> for (j2266 in 0 until q2266.size) q2266[j2266] = f2(j2266, p(2267)); b2261 + q2266[1] }
            }
        }
    }
    t(Pair(1, 8).second)
    return 18
}
val f19: suspend () -> Int = f19@{
    l2273@ for (i2273 in 2 downTo 1) {
        if (c(2277)) {
            val o2278 = box(2278)
            o2278.v = n(2280).let { if (it == null) return@f19 p(2281); it + i2273 }
            o2278.w[stackBuffer<Int, Int>(2) { q2286 -> for (j2286 in 0 until q2286.size) q2286[j2286] = f2(j2286, stackBuffer<Int, Int>(2) { q2287 -> for (j2287 in 0 until q2287.size) q2287[j2287] = f2(j2287, i2273); p(2289) + q2287[1] }); stackBuffer<Int, Int>(2) { q2290 -> for (j2290 in 0 until q2290.size) q2290[j2290] = f2(j2290, 4); 5 + q2290[1] } + q2286[1] } % 3] += early(i2273) { x2293 -> f2(x2293, i2273) }.toLong()
            t(o2278.v); t(o2278.w[0] + o2278.w[1] + o2278.w[2])
        } else {
            if (c(2296)) {
                require(c(2297) || c(2298)) { t(9); 1 }
                var b2298 = n(2300).let { if (it == null) return@f19 p(2302); it + p(2305) }
                t(f2(b2298, run { b2298 = i2273; b2298 + 1 }))
            } else {
                val o2309 = box(2309)
                o2309.v = (if (c(2310)) n(2311)!! else stackBuffer<Int, Int>(3) { q2312 -> q2312[0] = 7; q2312[q2312.size - 1] = q2312[0] + i2273; q2312[0] % 97 })
                o2309.w[early(p(2316)) { x2315 -> f2(x2315, p(2317)) } % 3] += stackBuffer<Int, Int>(1) { q2318 -> q2318[0] = i2273; q2318[q2318.size - 1] = q2318[0] + p(2320); q2318[0] % 97 }.toLong()
                t(o2309.v); t(o2309.w[0] + o2309.w[1] + o2309.w[2])
            }
        }
        t(g(p(2323).toLong(), i2273).toInt())
        l2325@ for (i2325 in 2 downTo 1) {
            val a2329 = run { var r2330 = 0; while (r2330 < 9) { r2330 += 4; if (!c(2330)) return@f19 i2325 }; r2330 }
        }
    }
    require(c(2334) || c(2335)) { t(9); 1 }
    t(g(1, 8))
    if (c(2339)) {
        val a2340 = (if (c(2341)) run { var r2342 = 0; for (j2342 in 0..2) { if (c(2342)) r2342++; r2342 += p(2343) }; r2342 % 97 } else throw Boom("x2346"))
    } else {
        if (c(2348)) {
            intArrayOf(4, 5).forEach { i2349 ->
                var b2350 = box(2351).put(stackBuffer<Int, Int>(2) { q2352 -> q2352[0] = i2349; q2352[q2352.size - 1] = q2352[0] + 8; q2352[0] % 97 }, (try { 6 } catch (e: Boom) { t(e.message); p(2357) })).v
                val r2358 = IntArray(3)
                r2358[g(b2350.toLong(), p(2361)).toInt() % 3] += run { if (c(2362)) return@run (if (c(2363)) p(2364) else return@f19 3); run { var r2368 = 0; while (r2368 < 9) { r2368 += 4; if (!c(2368)) return@f19 6 }; r2368 } }
                t(r2358[0] + r2358[1] * 2 + r2358[2] * 3)
                val o2372 = box(2372)
                o2372.v += listOf(f3(i2349, i2349, p(2377)), early(1) { x2378 -> f2(x2378, 4) }).last()
                o2372.w[(try { stackBuffer<Int, Int>(2) { q2382 -> for (j2382 in 0 until q2382.size) q2382[j2382] = f2(j2382, i2349); 1 + q2382[1] } } catch (e: Boom) { t(e.message); Pair(i2349, b2350).second }) % 3] += early(p(2389)) { x2388 -> f2(x2388, 5) }.toLong()
                t(o2372.v); t(o2372.w[0] + o2372.w[1] + o2372.w[2])
            }
        } else {
            l2391@ for (i2391 in 1..3) {
                t(run { var r2396 = 0; for (j2396 in 0..2) { if (c(2396)) break; r2396 += i2391 }; r2396 % 97 })
                check(c(2398) || c(2399))
                var b2399 = n(2400)!!
            }
        }
    }
    19
}
suspend fun f20(): Int {
    l2401@ for (i2401 in intArrayOf(3, 4)) {
        l2409@ for (i2409 in intArrayOf(3, 4)) {
            var b2413 = stackBuffer<Int, Int>(2) { q2414 -> q2414[0] = p(2415); q2414[q2414.size - 1] = q2414[0] + p(2416); q2414[0] % 97 }
        }
        l2417@ for (i2417 in 0 until 2) {
            if (c(2421)) {
                require(c(2422) || c(2423)) { t(9); 1 }
            } else {
                var b2423 = (n(2425) ?: i2401)
            }
            t(stackBuffer<Int, Int>(3) { q2428 -> q2428[0] = box(2429).put(i2417, 9).v; q2428[q2428.size - 1] = q2428[0] + (n(2433) ?: 8); q2428[0] % 97 })
            l2435@ for (i2435 in 0..(when (2 % 3) { 0 -> p(2438); 1 -> 9; else -> break@l2401 }) % 3) {
                var b2443 = f2(intArrayOf(i2417, i2435)[p(2448) % 2], (if (c(2449)) i2401 else throw Boom("x2453")))
                var b2454 = run { var r2455 = 0; for (j2455 in 0..2) { if (c(2455)) r2455++; r2455 += i2417 }; r2455 % 97 }
            }
        }
    }
    val a2457 = stackBuffer<Int, Int>(2) { q2458 -> q2458[0] = V(9).plus2(p(2461), p(2462)); q2458[q2458.size - 1] = q2458[0] + listOf(0, 7).last(); q2458[0] % 97 }
    try {
        l2467@ for (i2467 in intArrayOf(3, 4)) {
            l2471@ for (i2471 in intArrayOf(3, 4)) {
                t(box(2476).put(Pair(i2471, i2471).second, stackBuffer<Int, Int>(2) { q2480 -> for (j2480 in 0 until q2480.size) q2480[j2480] = f2(j2480, 5); 8 + q2480[1] }).v)
                require(c(2483) || c(2484))
                t((if (c(2485)) stackBuffer<Int, Int>(3) { q2486 -> q2486[0] = a2457; q2486[q2486.size - 1] = q2486[0] + p(2488); q2486[0] % 97 } else continue@l2471))
            }
            val o2493 = box(2493)
            o2493.v += V(4).plus2(9, i2467)
            o2493.w[Pair(box(2499).put(3, 4).v, stackBuffer<Int, Int>(3) { q2502 -> q2502[0] = 0; q2502[q2502.size - 1] = q2502[0] + i2467; q2502[0] % 97 }).second % 3] += stackBuffer<Int, Int>(1) { q2505 -> q2505[0] = listOf(i2467, p(2508)).last(); q2505[q2505.size - 1] = q2505[0] + (n(2510) ?: throw Boom("x2511")); q2505[0] % 97 }.toLong()
            t(o2493.v); t(o2493.w[0] + o2493.w[1] + o2493.w[2])
        }
    } catch (e: Boom) { t(e.message) }
    var b2512 = stackBuffer<Int, Int>(2) { q2513 -> q2513[0] = (if (c(2514)) a2457 else throw Boom("x2516")); q2513[q2513.size - 1] = q2513[0] + chk(c(2517), 4) { "m2517" }; q2513[0] % 97 }
    return 20
}
suspend fun f21(): Int {
    try {
        try {
            l2521@ for (i2521 in 1..3) {
                var b2525 = stackBuffer<Int, Int>(3) { q2526 -> q2526[0] = 5; q2526[q2526.size - 1] = q2526[0] + i2521; q2526[0] % 97 }
                check(c(2529) || c(2530))
            }
            val o2530 = box(2530)
            o2530.v = g(0.toLong(), p(2533)).toInt()
            o2530.w[box(2534).sput(listOf(p(2536), 3).last()).v % 3] += (when (p(2539) % 3) { 0 -> 1; 1 -> 6; else -> return p(2543) }).toLong()
            t(o2530.v); t(o2530.w[0] + o2530.w[1] + o2530.w[2])
            val a2545 = s2(box(2547).put(p(2548), 1).v, (n(2551) ?: return 4))
        } catch (e: Boom) { t(e.message) } finally { t("f2520") }
        times(2) { i2556 ->
            if (c(2557)) {
                var b2558 = g(4, p(2561))
            } else {
                t((n(2564) ?: throw Boom("x2567")))
            }
        }
        val a2568 = f2(listOf(9, 2).last(), (when (9 % 3) { 0 -> p(2575); 1 -> 1; else -> return p(2577) }))
    } catch (e: Boom) { t(e.message) }
    var b2580 = run { var r2581 = 0; for (j2581 in 0..2) { if (c(2581)) continue; r2581 += 5 }; r2581 % 97 }
    if (c(2583)) {
        l2584@ for (i2584 in intArrayOf(3, 4)) {
            try {
                t(run { var r2588 = 0; while (r2588 < 9) { r2588 += 4; if (!c(2588)) return b2580 }; r2588 })
                t((n(2594) ?: throw Boom("x2597")))
            } catch (e: Boom) { t(e.message) }
        }
    } else {
        l2598@ for (i2598 in 0..run { var r2599 = 0; for (j2599 in 0..1) { if (c(2599)) continue; r2599 += b2580 }; r2599 % 97 } % 3) {
            b2580 = n(2602)!!
        }
    }
    l2603@ for (i2603 in 0..chk(c(2604), b2580) { "m2604" } % 3) {
        l2606@ for (i2606 in intArrayOf(3, 4)) {
            t((try { b2580 } catch (e: Boom) { t(e.message); 8 }))
            try {
                val a2618 = run { var r2619 = 0; for (j2619 in 0..1) { if (c(2619)) continue; r2619 += run { if (c(2620)) return@run p(2621); p(2622) } }; r2619 % 97 }
            } catch (e: Boom) { t(e.message) } finally { t("f2617") }
        }
    }
    return 21
}
suspend fun f22(): Int {
    times(3) { i2623 ->
        l2624@ for (i2624 in 3 downTo 1) {
            var b2628 = (if (c(2629)) (try { p(2631) } catch (e: Boom) { t(e.message); p(2632) }) else continue@l2624)
            if (c(2637)) {
                val r2638 = IntArray(3)
                r2638[(when (b2628 % 3) { 0 -> i2623; 1 -> 5; else -> throw Boom("x2645") }) % 3] = (if (c(2646)) (if (c(2647)) i2624 else b2628) else continue@l2624)
                t(r2638[0] + r2638[1] * 2 + r2638[2] * 3)
                var b2654 = (n(2656) ?: 5)
                require(c(2658) || c(2659)) { t(9); 1 }
            } else {
                val a2659 = run { if (c(2660)) return@run f3(b2628, b2628++, 5); stackBuffer<Int, Int>(2) { q2663 -> for (j2663 in 0 until q2663.size) q2663[j2663] = f2(j2663, i2624); b2628 + q2663[1] } }
            }
            l2666@ for (i2666 in intArrayOf(3, 4)) {
                b2628 += g(i2666.toLong(), i2623).toInt()
                var b2673 = run { var r2674 = 0; for (j2674 in 0..2) { if (c(2674)) break; r2674 += b2628 }; r2674 % 97 }
                val r2676 = IntArray(3)
                r2676[intArrayOf((n(2679) ?: throw Boom("x2682")), "${b2673}-${b2673}".length)[g(i2624, b2628) % 2] % 3] += Pair(b2628, 2).second
                t(r2676[0] + r2676[1] * 2 + r2676[2] * 3)
            }
        }
        if (c(2692)) {
            check(c(2693) || c(2694)) { t(9); 1 }
            if (c(2694)) {
                check(c(2695) || c(2696)) { t(9); 1 }
            } else {
                require(c(2696) || c(2697))
            }
            l2697@ for (i2697 in intArrayOf(3, 4)) {
                val a2700 = run { var r2701 = 0; while (r2701 < 9) { r2701 += 4; if (!c(2701)) return p(2705) }; r2701 }
                val a2706 = box(2707).put(early(9) { x2708 -> f2(x2708, i2623) }, Pair(i2623, 6).second).v
                t(run { if (c(2715)) return@run a2700; i2623 })
            }
        } else {
            try {
                t((try { run { var r2721 = 0; for (j2721 in 0..2) { if (c(2721)) r2721++; r2721 += p(2722) }; r2721 % 97 } } catch (e: Boom) { t(e.message); listOf(p(2724), 1).last() }))
                val a2726 = g(i2623, p(2729))
                var b2730 = n(2732).let { if (it == null) return a2726; it + a2726 }
            } catch (e: Boom) { t(e.message) }
        }
    }
    if (c(2738)) {
        l2739@ for (i2739 in 2 downTo 1) {
            repeat(2) { i2744 ->
                val a2745 = stackBuffer<Int, Int>(2) { q2746 -> q2746[0] = p(2747); q2746[q2746.size - 1] = q2746[0] + i2744; q2746[0] % 97 }
                t((if (c(2750) && (if (c(2751)) a2745 else i2739) > (n(2754) ?: continue@l2739)) early(a2745) { x2759 -> f2(x2759, i2739) } else f3(i2739, p(2764), a2745)))
                t(stackBuffer<Int, Int>(3) { q2767 -> q2767[0] = box(2768).put(i2739, i2739).v; q2767[q2767.size - 1] = q2767[0] + g(i2739, i2739); q2767[0] % 97 })
            }
            val a2774 = V(3).plus2(8, 7)
        }
        times(3) { i2779 ->
            l2780@ for (i2780 in intArrayOf(3, 4)) {
                check(c(2784) || c(2785))
            }
            var b2785 = stackBuffer<Int, Int>(2) { q2786 -> q2786[0] = i2779; q2786[q2786.size - 1] = q2786[0] + i2779; q2786[0] % 97 }
            val o2789 = box(2789)
            o2789.v += f3(b2785, b2785++, stackBuffer<Int, Int>(1) { q2791 -> q2791[0] = i2779; q2791[q2791.size - 1] = q2791[0] + b2785; q2791[0] % 97 })
            o2789.w[(try { (if (c(2795)) i2779 else 9) } catch (e: Boom) { t(e.message); f2(p(2799), p(2800)) }) % 3] += (try { stackBuffer<Int, Int>(2) { q2802 -> q2802[0] = b2785; q2802[q2802.size - 1] = q2802[0] + b2785; q2802[0] % 97 } } catch (e: Boom) { t(e.message); f3(b2785, b2785++, b2785) }).toLong()
            t(o2789.v); t(o2789.w[0] + o2789.w[1] + o2789.w[2])
        }
    } else {
        var b2807 = stackBuffer<Int, Int>(1) { q2808 -> q2808[0] = run { var r2809 = 0; for (j2809 in 0..1) { if (c(2809)) break; r2809 += p(2810) }; r2809 % 97 }; q2808[q2808.size - 1] = q2808[0] + (7 + 9 * 2) % 97; q2808[0] % 97 }
    }
    var i2814 = 0
    l2814@ while (i2814++ < 2) {
        if (c(2815)) {
            require(c(2816) || c(2817))
            if (c(2817)) {
                check(c(2818) || c(2819)) { t(9); 1 }
            } else {
                var b2819 = listOf(5, i2814).last()
            }
            val o2823 = box(2823)
            o2823.v += s2(stackBuffer<Int, Int>(1) { q2825 -> q2825[0] = p(2826); q2825[q2825.size - 1] = q2825[0] + p(2827); q2825[0] % 97 }, run { var r2828 = 0; for (j2828 in 0..1) { if (c(2828)) break; r2828 += 4 }; r2828 % 97 })
            o2823.w[Pair(i2814, p(2832)).second % 3] += run { var r2833 = 0; for (j2833 in 0..1) { if (c(2833)) break; r2833 += early(i2814) { x2834 -> f2(x2834, p(2836)) } }; r2833 % 97 }.toLong()
            t(o2823.v); t(o2823.w[0] + o2823.w[1] + o2823.w[2])
        } else {
            if (c(2837)) {
                check(c(2838) || c(2839))
            } else {
                val a2839 = s2(p(2841), p(2842))
            }
        }
        var b2843 = g(i2814.toLong(), 4).toInt()
        l2847@ for (i2847 in listOf(1, 2)) {
            var b2851 = (n(2853) ?: continue@l2847)
        }
    }
    val o2857 = box(2857)
    o2857.v += stackBuffer<Int, Int>(3) { q2858 -> q2858[0] = f3(p(2860), p(2861), p(2862)); q2858[q2858.size - 1] = q2858[0] + Pair(5, p(2865)).second; q2858[0] % 97 }
    o2857.w[s2(0, 6) % 3] += n(2869)!!.toLong()
    t(o2857.v); t(o2857.w[0] + o2857.w[1] + o2857.w[2])
    return 22
}
val f23: suspend () -> Int = f23@{
    var b2870 = intArrayOf(chk(c(2872), 5) { "m2872" }, V(p(2875)).plus2(p(2876), p(2877)))[(if (c(2878)) 9 else return@f23 p(2881)) % 2]
    t(f2(p(2885), p(2886)))
    l2887@ for (i2887 in 1..3) {
        b2870 = (try { n(2898).let { if (it == null) return@f23 i2887; it + b2870 } } catch (e: Boom) { t(e.message); g(0.toLong(), p(2905)).toInt() })
        var b2906 = V(p(2908)).plus2(p(2909), b2870)
        times(2) { i2911 ->
            times(2) { i2912 ->
                val r2913 = IntArray(3)
                r2913[g(stackBuffer<Int, Int>(1) { q2915 -> q2915[0] = b2906; q2915[q2915.size - 1] = q2915[0] + b2870; q2915[0] % 97 }.toLong(), stackBuffer<Int, Int>(2) { q2918 -> q2918[0] = b2906; q2918[q2918.size - 1] = q2918[0] + p(2920); q2918[0] % 97 }).toInt() % 3] += f2(6, b2870)
                t(r2913[0] + r2913[1] * 2 + r2913[2] * 3)
                b2870 += g(8, p(2927))
                val a2928 = stackBuffer<Int, Int>(1) { q2929 -> q2929[0] = i2911; q2929[q2929.size - 1] = q2929[0] + i2912; q2929[0] % 97 }
            }
            l2932@ for (i2932 in 0..n(2934).let { if (it == null) break@l2887; it + i2887 } % 3) {
                b2870 += stackBuffer<Int, Int>(2) { q2940 -> for (j2940 in 0 until q2940.size) q2940[j2940] = f2(j2940, b2870); b2906 + q2940[1] }
            }
        }
    }
    val a2943 = (n(2945) ?: return@f23 3)
    23
}
suspend fun f24(): Int {
    val o2950 = box(2950)
    o2950.v = (if (c(2951) && n(2952)!! > (n(2953) ?: return 8)) "${p(2960)}-${9}".length else (try { 7 } catch (e: Boom) { t(e.message); 1 }))
    o2950.w[f2(3, 0) % 3] += n(2969).let { if (it == null) return p(2974); it + 9 }.toLong()
    t(o2950.v); t(o2950.w[0] + o2950.w[1] + o2950.w[2])
    var b2976 = listOf(4, p(2979)).last()
    b2976 += s2(chk(c(2982), b2976) { "m2982" }, early(b2976) { x2984 -> f2(x2984, b2976) })
    l2987@ for (i2987 in 0 until 3) {
        val a2992 = f3(V(8).plus2(0, p(2997)), f3(8, i2987, p(3001)), s2(i2987, b2976))
        var i3005 = 0
        l3005@ while (i3005++ < 2) {
            val o3006 = box(3006)
            o3006.v = stackBuffer<Int, Int>(2) { q3007 -> for (j3007 in 0 until q3007.size) q3007[j3007] = f2(j3007, 1); i2987 + q3007[1] }
            o3006.w[f3(a2992, i2987, i3005) % 3] += stackBuffer<Int, Int>(2) { q3014 -> for (j3014 in 0 until q3014.size) q3014[j3014] = f2(j3014, run { if (c(3015)) return@run i2987; i2987 }); run { var r3018 = 0; while (r3018 < 9) { r3018 += 4; if (!c(3018)) throw Boom("x3019") }; r3018 } + q3014[1] }.toLong()
            t(o3006.v); t(o3006.w[0] + o3006.w[1] + o3006.w[2])
            t(run { var r3021 = 0; while (r3021 < 9) { r3021 += 4; if (!c(3021)) throw Boom("x3024") }; r3021 })
            intArrayOf(4, 5).forEach { i3026 ->
                val o3027 = box(3027)
                o3027.v = stackBuffer<Int, Int>(1) { q3028 -> q3028[0] = i3005; q3028[q3028.size - 1] = q3028[0] + i3005; q3028[0] % 97 }
                o3027.w[(if (c(3031) && 0 > (n(3033) ?: throw Boom("x3036"))) i3026 else i3005) % 3] += (when (stackBuffer<Int, Int>(2) { q3040 -> for (j3040 in 0 until q3040.size) q3040[j3040] = f2(j3040, i3026); i3026 + q3040[1] } % 3) { 0 -> f2(b2976, run { b2976 = 1; b2976 + 1 }); 1 -> early(0) { x3045 -> f2(x3045, i3005) }; else -> break@l3005 }).toLong()
                t(o3027.v); t(o3027.w[0] + o3027.w[1] + o3027.w[2])
                var b3052 = g((try { b2976 } catch (e: Boom) { t(e.message); b2976 }).toLong(), (if (c(3057) && 4 > (n(3059) ?: throw Boom("x3062"))) a2992 else i3026)).toInt()
                val r3065 = IntArray(3)
                r3065[(n(3067) ?: i3026) % 3] += stackBuffer<Int, Int>(2) { q3069 -> for (j3069 in 0 until q3069.size) q3069[j3069] = f2(j3069, listOf(i3026, b2976).last()); stackBuffer<Int, Int>(2) { q3073 -> for (j3073 in 0 until q3073.size) q3073[j3073] = f2(j3073, b2976); i3005 + q3073[1] } + q3069[1] }
                t(r3065[0] + r3065[1] * 2 + r3065[2] * 3)
            }
        }
    }
    return 24
}
suspend fun f25(): Int {
    var b3076 = run { if (c(3077)) return@run p(3078); 4 }
    l3080@ for (i3080 in intArrayOf(3, 4)) {
        l3084@ for (i3084 in intArrayOf(3, 4)) {
            val a3092 = g(run { var r3094 = 0; while (r3094 < 9) { r3094 += 4; if (!c(3094)) return i3080 }; r3094 }, (n(3099) ?: return p(3100)))
        }
    }
    intArrayOf(4, 5).forEach { i3103 ->
        t(g(chk(c(3106), 7) { "m3106" }.toLong(), n(3108)!!).toInt())
        var b3109 = (if (c(3110) && chk(c(3111), i3103) { "m3111" } > (n(3113) ?: return i3103)) chk(c(3118), 8) { "m3118" } else n(3121).let { if (it == null) return i3103; it + 9 })
        require(c(3126) || c(3127))
    }
    val o3127 = box(3127)
    o3127.v = g(b3076.toLong(), p(3130)).toInt()
    o3127.w[box(3131).put(b3076, 7).v % 3] += stackBuffer<Int, Int>(3) { q3134 -> q3134[0] = (try { 6 } catch (e: Boom) { t(e.message); p(3137) }); q3134[q3134.size - 1] = q3134[0] + (if (c(3138)) 5 else throw Boom("x3140")); q3134[0] % 97 }.toLong()
    t(o3127.v); t(o3127.w[0] + o3127.w[1] + o3127.w[2])
    return 25
}
suspend fun f26(): Int {
    check(c(3141) || c(3142)) { t(9); 1 }
    if (c(3142)) {
        try {
            val a3144 = (s(3146) + s(3147) * 2) % 97
            l3148@ for (i3148 in 0 until 3) {
                t((if (c(3153)) (when (p(3155) % 3) { 0 -> p(3156); 1 -> p(3157); else -> break@l3148 }) else "${p(3162)}-${i3148}".length))
            }
        } catch (e: Boom) { t(e.message) } finally { t("f3143") }
        t((when (p(3166) % 3) { 0 -> p(3167); 1 -> 5; else -> return 6 }))
        val a3172 = (p(3174) + 0 * 2) % 97
    } else {
        l3176@ for (i3176 in listOf(1, 2)) {
            repeat(2) { i3184 ->
                val a3185 = (i3184 + i3184 * 2) % 97
            }
            var b3189 = n(3191).let { if (it == null) continue@l3176; it + i3176 }
        }
    }
    require(c(3197) || c(3198)) { t(9); 1 }
    repeat(2) { i3198 ->
        intArrayOf(4, 5).forEach { i3199 ->
            l3200@ for (i3200 in listOf(1, 2)) {
                val r3204 = IntArray(3)
                r3204[run { var r3205 = 0; while (r3205 < 9) { r3205 += 4; if (!c(3205)) throw Boom("x3208") }; r3205 } % 3] = g(i3200, i3200)
                t(r3204[0] + r3204[1] * 2 + r3204[2] * 3)
                require(c(3213) || c(3214)) { t(9); 1 }
                t((n(3216) ?: i3198))
            }
            try {
                t(n(3220)!!)
            } catch (e: Boom) { t(e.message) } finally { t("f3218") }
            val o3221 = box(3221)
            o3221.v += box(3222).put(i3198, i3198).v
            o3221.w[run { var r3225 = 0; while (r3225 < 9) { r3225 += 4; if (!c(3225)) throw Boom("x3228") }; r3225 } % 3] += chk(c(3230), 3) { "m3230" }.toLong()
            t(o3221.v); t(o3221.w[0] + o3221.w[1] + o3221.w[2])
        }
        times(3) { i3232 ->
            check(c(3233) || c(3234))
            val a3234 = stackBuffer<Int, Int>(2) { q3235 -> q3235[0] = chk(c(3236), p(3237)) { "m3236" }; q3235[q3235.size - 1] = q3235[0] + (if (c(3238)) p(3239) else throw Boom("x3240")); q3235[0] % 97 }
            val a3241 = "${n(3243)!!}-${(if (c(3244)) p(3245) else return i3198)}".length
        }
    }
    return 26
}
val f27: suspend () -> Int = f27@{
    t((sn(3252) ?: V(5).plus2(5, 0)))
    var b3257 = Pair((when (p(3260) % 3) { 0 -> p(3261); 1 -> p(3262); else -> throw Boom("x3265") }), run { if (c(3266)) return@run 6; 9 }).second
    var i3269 = 0
    l3269@ while (i3269++ < 2) {
        val o3270 = box(3270)
        o3270.v += f2(s2(b3257, b3257), run { if (c(3275)) return@run 0; b3257 })
        o3270.w[(try { s(3279) } catch (e: Boom) { t(e.message); (if (c(3280)) 7 else return@f27 1) }) % 3] += box(3285).sput((sn(3288) ?: throw Boom("x3291"))).v.toLong()
        t(o3270.v); t(o3270.w[0] + o3270.w[1] + o3270.w[2])
        b3257 += run { var r3293 = 0; while (r3293 < 9) { r3293 += 4; if (!c(3293)) throw Boom("x3296") }; r3293 }
        t(g(g(p(3301), 4), box(3303).put(p(3304), p(3305)).v))
    }
    if (c(3306)) {
        val r3307 = IntArray(3)
        r3307[(n(3309) ?: throw Boom("x3313")) % 3] = early(b3257) { x3314 -> f2(x3314, b3257) }
        t(r3307[0] + r3307[1] * 2 + r3307[2] * 3)
    } else {
        l3317@ for (i3317 in intArrayOf(3, 4)) {
            t(f2(stackBuffer<Int, Int>(2) { q3324 -> for (j3324 in 0 until q3324.size) q3324[j3324] = f2(j3324, b3257); b3257 + q3324[1] }, s2(p(3328), b3257)))
            intArrayOf(4, 5).forEach { i3330 ->
                val a3331 = Pair(i3317, i3317).second
                val a3335 = (n(3337) ?: return@f27 i3317)
                require(c(3341) || c(3342))
            }
            if (c(3342)) {
                b3257 += (n(3345) ?: s2(p(3348), i3317))
                val a3350 = early((try { p(3353) } catch (e: Boom) { t(e.message); p(3354) })) { x3351 -> f2(x3351, run { var r3355 = 0; while (r3355 < 9) { r3355 += 4; if (!c(3355)) break@l3317 }; r3355 }) }
                val r3359 = IntArray(3)
                r3359[f3(b3257, b3257++, p(3361)) % 3] = stackBuffer<Int, Int>(2) { q3362 -> for (j3362 in 0 until q3362.size) q3362[j3362] = f2(j3362, p(3363)); a3350 + q3362[1] }
                t(r3359[0] + r3359[1] * 2 + r3359[2] * 3)
            } else {
                val a3365 = V(f2(b3257, run { b3257 = i3317; b3257 + 1 })).plus2(box(3369).sput(8).v, f3(b3257, b3257++, b3257))
            }
        }
    }
    27
}
suspend fun f28(): Int {
    l3373@ for (i3373 in 2 downTo 1) {
        val a3377 = g((try { p(3380) } catch (e: Boom) { t(e.message); p(3381) }), s(3378))
        var b3382 = (if (c(3383)) stackBuffer<Int, Int>(1) { q3384 -> q3384[0] = p(3385); q3384[q3384.size - 1] = q3384[0] + 3; q3384[0] % 97 } else return 4)
        val o3391 = box(3391)
        o3391.v = (try { f2(b3382, a3377) } catch (e: Boom) { t(e.message); intArrayOf(a3377, p(3398))[2 % 2] })
        o3391.w[(a3377 + a3377 * 2) % 97 % 3] += (if (c(3403)) b3382 else i3373).toLong()
        t(o3391.v); t(o3391.w[0] + o3391.w[1] + o3391.w[2])
    }
    l3406@ for (i3406 in 3 downTo 1) {
        repeat(3) { i3410 ->
            try {
                check(c(3412) || c(3413))
                t(n(3415).let { if (it == null) return 3; it + p(3420) })
                t(intArrayOf(Pair(i3406, i3406).second, chk(c(3426), i3410) { "m3426" })[stackBuffer<Int, Int>(2) { q3428 -> q3428[0] = p(3429); q3428[q3428.size - 1] = q3428[0] + p(3430); q3428[0] % 97 } % 2])
            } catch (e: Boom) { t(e.message) } finally { t("f3411") }
        }
        if (c(3431)) {
            val a3432 = (if (c(3433) && 5 > (n(3435) ?: break@l3406)) p(3440) else i3406)
        } else {
            require(c(3442) || c(3443))
        }
        val a3443 = chk(c(3444), box(3445).put(3, 4).v) { "m3444" }
    }
    val a3448 = stackBuffer<Int, Int>(2) { q3449 -> q3449[0] = 8; q3449[q3449.size - 1] = q3449[0] + 9; q3449[0] % 97 }
    val r3452 = IntArray(3)
    r3452["${chk(c(3454), p(3455)) { "m3454" }}-${sn(3458).let { if (it == null) return a3448; it + a3448 }}".length % 3] = n(3464).let { if (it == null) throw Boom("x3468"); it + 9 }
    t(r3452[0] + r3452[1] * 2 + r3452[2] * 3)
    return 28
}
suspend fun f29(): Int {
    if (c(3471)) {
        intArrayOf(4, 5).forEach { i3472 ->
            t(run { if (c(3474)) return@run 0; p(3476) })
            l3477@ for (i3477 in intArrayOf(3, 4)) {
                var b3482 = f2(box(3484).put(p(3485), i3472).v, run { if (c(3487)) return@run i3472; i3472 })
                check(c(3490) || c(3491))
                val a3491 = run { var r3492 = 0; for (j3492 in 0..2) { if (c(3492)) continue; r3492 += i3477 }; r3492 % 97 }
            }
            val a3494 = (if (c(3495)) 2 else return i3472)
        }
    } else {
        if (c(3500)) {
            l3501@ for (i3501 in listOf(1, 2)) {
                var b3507 = f3(i3501, p(3510), i3501)
                val a3512 = g(6, i3501)
                t(n(3517)!!)
            }
            var i3518 = 0
            l3518@ while (i3518++ < 2) {
                val a3519 = stackBuffer<Int, Int>(2) { q3520 -> for (j3520 in 0 until q3520.size) q3520[j3520] = f2(j3520, run { if (c(3521)) return@run p(3522); 6 }); (if (c(3524)) 7 else throw Boom("x3526")) + q3520[1] }
                val a3527 = Pair((if (c(3529)) i3518 else a3519), run { var r3532 = 0; for (j3532 in 0..2) { if (c(3532)) r3532++; r3532 += a3519 }; r3532 % 97 }).second
            }
            val o3534 = box(3534)
            o3534.v += (if (c(3535)) p(3536) else throw Boom("x3539"))
            o3534.w[listOf((3 + 4 * 2) % 97, f2(p(3545), 8)).last() % 3] += stackBuffer<Int, Int>(1) { q3547 -> q3547[0] = (if (c(3548)) p(3549) else 5); q3547[q3547.size - 1] = q3547[0] + (if (c(3551)) 3 else 3); q3547[0] % 97 }.toLong()
            t(o3534.v); t(o3534.w[0] + o3534.w[1] + o3534.w[2])
        } else {
            val a3554 = run { var r3555 = 0; for (j3555 in 0..1) { if (c(3555)) r3555++; r3555 += p(3556) }; r3555 % 97 }
        }
    }
    l3557@ for (i3557 in 0 until 2) {
        try {
            t((if (c(3563) && Pair(p(3565), 8).second > (n(3567) ?: throw Boom("x3570"))) V(i3557).plus2(p(3574), 5) else (n(3577) ?: 4)))
            if (c(3579)) {
                require(c(3580) || c(3581))
            } else {
                val a3581 = V((if (c(3583)) 2 else p(3585))).plus2((try { 0 } catch (e: Boom) { t(e.message); 3 }), f3(8, i3557, i3557))
            }
            l3593@ for (i3593 in 1..3) {
                t(stackBuffer<Int, Int>(3) { q3601 -> q3601[0] = 6; q3601[q3601.size - 1] = q3601[0] + 9; q3601[0] % 97 })
                var b3604 = "${i3593}-${i3593}".length
                var b3608 = "${i3557}-${i3593}".length
            }
        } catch (e: Boom) { t(e.message) }
    }
    val o3612 = box(3612)
    o3612.v += chk(c(3613), p(3614)) { "m3613" }
    o3612.w[run { var r3615 = 0; while (r3615 < 9) { r3615 += 4; if (!c(3615)) return 7 }; r3615 } % 3] += (n(3620) ?: return 7).toLong()
    t(o3612.v); t(o3612.w[0] + o3612.w[1] + o3612.w[2])
    l3624@ for (i3624 in 1..3) {
        val a3632 = Pair((try { i3624 } catch (e: Boom) { t(e.message); 7 }), early(p(3638)) { x3637 -> f2(x3637, i3624) }).second
        t(g((n(3643) ?: return a3632), f3(p(3648), a3632, 1)))
        val r3651 = IntArray(3)
        r3651[(n(3653) ?: break@l3624) % 3] += n(3658).let { if (it == null) return i3624; it + a3632 }
        t(r3651[0] + r3651[1] * 2 + r3651[2] * 3)
    }
    pause()
    return 29
}
suspend fun f30(): Int {
    l3663@ for (i3663 in 2 downTo 1) {
        try {
            t((if (c(3675)) (if (c(3676)) p(3677) else i3663) else return 4))
        } catch (e: Boom) { t(e.message) } finally { t("f3673") }
    }
    t((try { (p(3686) + p(3687) * 2) % 97 } catch (e: Boom) { t(e.message); intArrayOf(1, p(3690))[p(3691) % 2] }))
    var i3692 = 0
    l3692@ while (i3692++ < 3) {
        if (c(3693)) {
            l3694@ for (i3694 in 1..2) {
                val r3698 = IntArray(3)
                r3698[stackBuffer<Int, Int>(2) { q3699 -> for (j3699 in 0 until q3699.size) q3699[j3699] = f2(j3699, i3694); p(3701) + q3699[1] } % 3] += box(3702).put((if (c(3703) && i3692 > (sn(3706) ?: continue@l3694)) i3694 else 5), g(i3692, s(3712))).v
                t(r3698[0] + r3698[1] * 2 + r3698[2] * 3)
                val o3714 = box(3714)
                o3714.v += g(i3692, p(3717))
                o3714.w[chk(c(3718), n(3719)!!) { "m3718" } % 3] += stackBuffer<Int, Int>(3) { q3720 -> q3720[0] = i3692; q3720[q3720.size - 1] = q3720[0] + i3694; q3720[0] % 97 }.toLong()
                t(o3714.v); t(o3714.w[0] + o3714.w[1] + o3714.w[2])
            }
            l3723@ for (i3723 in 2 downTo 1) {
                require(c(3726) || c(3727)) { t(9); 1 }
                val o3727 = box(3727)
                o3727.v += run { if (c(3728)) return@run stackBuffer<Int, Int>(3) { q3729 -> q3729[0] = i3692; q3729[q3729.size - 1] = q3729[0] + 6; q3729[0] % 97 }; Pair(i3723, p(3734)).second }
                o3727.w[run { var r3735 = 0; for (j3735 in 0..1) { if (c(3735)) r3735++; r3735 += (n(3737) ?: p(3738)) }; r3735 % 97 } % 3] += n(3739)!!.toLong()
                t(o3727.v); t(o3727.w[0] + o3727.w[1] + o3727.w[2])
            }
        } else {
            l3740@ for (i3740 in 0..f3(4, p(3743), i3692) % 3) {
                val r3745 = IntArray(3)
                r3745[f3((n(3748) ?: throw Boom("x3751")), g(p(3753), i3692), run { if (c(3755)) return@run 3; i3692 }) % 3] += (when ((9 + 2 * 2) % 97 % 3) { 0 -> stackBuffer<Int, Int>(2) { q3762 -> for (j3762 in 0 until q3762.size) q3762[j3762] = f2(j3762, p(3763)); 9 + q3762[1] }; 1 -> stackBuffer<Int, Int>(1) { q3765 -> q3765[0] = p(3766); q3765[q3765.size - 1] = q3765[0] + 8; q3765[0] % 97 }; else -> break@l3692 })
                t(r3745[0] + r3745[1] * 2 + r3745[2] * 3)
                var b3772 = n(3773)!!
            }
        }
    }
    repeat(3) { i3774 ->
        t((n(3777) ?: throw Boom("x3780")))
        times(2) { i3781 ->
            times(2) { i3782 ->
                val a3783 = (if (c(3784) && p(3785) > (n(3786) ?: return p(3788))) i3781 else i3782)
            }
            t(box(3793).put(stackBuffer<Int, Int>(2) { q3794 -> for (j3794 in 0 until q3794.size) q3794[j3794] = f2(j3794, p(3795)); p(3796) + q3794[1] }, (if (c(3797)) p(3798) else 8)).v)
        }
    }
    return 30
}
val f31: suspend () -> Int = f31@{
    try {
        val o3801 = box(3801)
        o3801.v += g(p(3803), p(3804))
        o3801.w[intArrayOf(3, p(3807))[8 % 2] % 3] += (try { p(3810) } catch (e: Boom) { t(e.message); 1 }).toLong()
        t(o3801.v); t(o3801.w[0] + o3801.w[1] + o3801.w[2])
        var b3812 = f2(3, 0)
    } catch (e: Boom) { t(e.message) } finally { t("f3800") }
    if (c(3816)) {
        if (c(3817)) {
            val a3818 = chk(c(3819), run { if (c(3820)) return@run p(3821); p(3822) }) { "m3819" }
            try {
                var b3824 = (n(3826) ?: return@f31 a3818)
                val r3832 = IntArray(3)
                r3832[f3(s2(b3824, p(3836)), n(3837)!!, (if (c(3838)) b3824 else p(3840))) % 3] = f2(s2(p(3843), a3818), stackBuffer<Int, Int>(2) { q3845 -> for (j3845 in 0 until q3845.size) q3845[j3845] = f2(j3845, 9); p(3847) + q3845[1] })
                t(r3832[0] + r3832[1] * 2 + r3832[2] * 3)
            } catch (e: Boom) { t(e.message) } finally { t("f3823") }
        } else {
            l3848@ for (i3848 in 2 downTo 1) {
                var b3853 = stackBuffer<Int, Int>(3) { q3854 -> q3854[0] = i3848; q3854[q3854.size - 1] = q3854[0] + i3848; q3854[0] % 97 }
            }
        }
        t(run { var r3858 = 0; for (j3858 in 0..1) { if (c(3858)) break; r3858 += (if (c(3859)) p(3860) else throw Boom("x3863")) }; r3858 % 97 })
    } else {
        var b3864 = s(3865)
    }
    l3866@ for (i3866 in 1..3) {
        val a3870 = (n(3872) ?: continue@l3866)
        var i3876 = 0
        l3876@ while (i3876++ < 3) {
            require(c(3877) || c(3878)) { t(9); 1 }
            var b3878 = f2(V(i3876).plus2(0, p(3883)), run { var r3884 = 0; for (j3884 in 0..1) { if (c(3884)) continue; r3884 += a3870 }; r3884 % 97 })
            val r3886 = IntArray(3)
            r3886[n(3887)!! % 3] += g(f3(b3878, b3878++, i3876).toLong(), stackBuffer<Int, Int>(2) { q3891 -> q3891[0] = a3870; q3891[q3891.size - 1] = q3891[0] + p(3893); q3891[0] % 97 }).toInt()
            t(r3886[0] + r3886[1] * 2 + r3886[2] * 3)
        }
    }
    t(s2(box(3896).sput(4).v, (if (c(3898) && 5 > (n(3900) ?: throw Boom("x3904"))) 2 else 5)))
    31
}
suspend fun f32(): Int {
    t(stackBuffer<Int, Int>(2) { q3908 -> for (j3908 in 0 until q3908.size) q3908[j3908] = f2(j3908, 7); 0 + q3908[1] })
    t(stackBuffer<Int, Int>(3) { q3912 -> q3912[0] = Pair(4, 7).second; q3912[q3912.size - 1] = q3912[0] + box(3916).put(p(3917), p(3918)).v; q3912[0] % 97 })
    var i3919 = 0
    l3919@ while (i3919++ < 2) {
        if (c(3920)) {
            val a3921 = (if (c(3922) && p(3923) > (n(3924) ?: continue@l3919)) i3919 else i3919)
        } else {
            val r3931 = IntArray(3)
            r3931[V(p(3933)).plus2(2, p(3935)) % 3] = s2(i3919, i3919)
            t(r3931[0] + r3931[1] * 2 + r3931[2] * 3)
        }
    }
    val r3939 = IntArray(3)
    r3939[n(3941).let { if (it == null) return p(3943); it + p(3946) } % 3] += (when (4 % 3) { 0 -> 6; 1 -> p(3950); else -> throw Boom("x3953") })
    t(r3939[0] + r3939[1] * 2 + r3939[2] * 3)
    return 32
}
suspend fun f33(): Int {
    l3954@ for (i3954 in 2 downTo 1) {
        val r3958 = IntArray(3)
        r3958[(n(3960) ?: return p(3961)) % 3] = run { if (c(3964)) return@run run { if (c(3965)) return@run p(3966); p(3967) }; stackBuffer<Int, Int>(1) { q3968 -> q3968[0] = 2; q3968[q3968.size - 1] = q3968[0] + p(3970); q3968[0] % 97 } }
        t(r3958[0] + r3958[1] * 2 + r3958[2] * 3)
        val o3971 = box(3971)
        o3971.v = run { var r3972 = 0; while (r3972 < 9) { r3972 += 4; if (!c(3972)) return 9 }; r3972 }
        o3971.w[intArrayOf(2, p(3978))[p(3979) % 2] % 3] += (n(3981) ?: return 7).toLong()
        t(o3971.v); t(o3971.w[0] + o3971.w[1] + o3971.w[2])
    }
    if (c(3986)) {
        val o3987 = box(3987)
        o3987.v += run { if (c(3988)) return@run 0; 8 }
        o3987.w[stackBuffer<Int, Int>(2) { q3991 -> q3991[0] = Pair(p(3993), p(3994)).second; q3991[q3991.size - 1] = q3991[0] + run { var r3995 = 0; for (j3995 in 0..1) { if (c(3995)) continue; r3995 += p(3996) }; r3995 % 97 }; q3991[0] % 97 } % 3] += g(run { if (c(3998)) return@run p(3999); 6 }, s(3997)).toLong()
        t(o3987.v); t(o3987.w[0] + o3987.w[1] + o3987.w[2])
    } else {
        l4001@ for (i4001 in 0 until 2) {
            try {
                val o4006 = box(4006)
                o4006.v = g(f3(i4001, i4001, p(4011)), s(4007))
                o4006.w[box(4012).put(i4001, i4001).v % 3] += run { if (c(4015)) return@run 7; i4001 }.toLong()
                t(o4006.v); t(o4006.w[0] + o4006.w[1] + o4006.w[2])
                val a4018 = g(run { var r4020 = 0; while (r4020 < 9) { r4020 += 4; if (!c(4020)) return i4001 }; r4020 }, stackBuffer<Int, Int>(2) { q4024 -> q4024[0] = i4001; q4024[q4024.size - 1] = q4024[0] + 9; q4024[0] % 97 })
                val a4027 = listOf(1, i4001).last()
            } catch (e: Boom) { t(e.message) }
            intArrayOf(4, 5).forEach { i4031 ->
                var b4032 = (when (6 % 3) { 0 -> 7; 1 -> 3; else -> return i4001 })
            }
            val o4040 = box(4040)
            o4040.v += n(4041)!!
            o4040.w[g(1.toLong(), i4001).toInt() % 3] += n(4046).let { if (it == null) return p(4051); it + p(4052) }.toLong()
            t(o4040.v); t(o4040.w[0] + o4040.w[1] + o4040.w[2])
        }
    }
    l4053@ for (i4053 in intArrayOf(3, 4)) {
        val o4056 = box(4056)
        o4056.v += (if (c(4057) && (if (c(4058)) i4053 else i4053) > (n(4061) ?: throw Boom("x4065"))) box(4067).sput(4).v else (when (i4053 % 3) { 0 -> 5; 1 -> p(4072); else -> return i4053 }))
        o4056.w[box(4076).sput(i4053).v % 3] += g(p(4079).toLong(), 1).toInt().toLong()
        t(o4056.v); t(o4056.w[0] + o4056.w[1] + o4056.w[2])
        val o4081 = box(4081)
        o4081.v = box(4082).sput(V(p(4084)).plus2(p(4085), 4)).v
        o4081.w[s2(box(4088).put(i4053, 8).v, listOf(i4053, p(4093)).last()) % 3] += chk(c(4094), listOf(1, 4).last()) { "m4094" }.toLong()
        t(o4081.v); t(o4081.w[0] + o4081.w[1] + o4081.w[2])
        l4098@ for (i4098 in 3 downTo 1) {
            require(c(4101) || c(4102))
            times(3) { i4102 ->
                val a4103 = f3(i4102, 0, p(4107))
                val a4108 = intArrayOf("${0}-${a4103}".length, V(p(4114)).plus2(p(4115), p(4116)))[(n(4118) ?: p(4119)) % 2]
            }
        }
    }
    val a4120 = g(stackBuffer<Int, Int>(2) { q4122 -> q4122[0] = p(4123); q4122[q4122.size - 1] = q4122[0] + p(4124); q4122[0] % 97 }, s(4121))
    return 33
}
suspend fun f34(): Int {
    if (c(4125)) {
        try {
            var b4127 = (n(4129) ?: return p(4131))
            b4127 = (n(4136) ?: throw Boom("x4140"))
        } catch (e: Boom) { t(e.message) } finally { t("f4126") }
        val a4142 = (try { 0 } catch (e: Boom) { t(e.message); p(4145) })
    } else {
        val a4146 = box(4147).put((try { p(4149) } catch (e: Boom) { t(e.message); 7 }), (when (p(4152) % 3) { 0 -> p(4153); 1 -> 1; else -> return p(4155) })).v
    }
    val r4158 = IntArray(3)
    r4158[(when (7 % 3) { 0 -> 6; 1 -> p(4162); else -> return p(4163) }) % 3] += sn(4168).let { if (it == null) throw Boom("x4171"); it + 9 }
    t(r4158[0] + r4158[1] * 2 + r4158[2] * 3)
    l4173@ for (i4173 in 3 downTo 1) {
        l4177@ for (i4177 in 0..(try { p(4179) } catch (e: Boom) { t(e.message); i4173 }) % 3) {
            var i4181 = 0
            l4181@ while (i4181++ < 3) {
                val a4182 = early(4) { x4183 -> f2(x4183, i4173) }
            }
            if (c(4186)) {
                val o4187 = box(4187)
                o4187.v += stackBuffer<Int, Int>(1) { q4188 -> q4188[0] = p(4189); q4188[q4188.size - 1] = q4188[0] + i4177; q4188[0] % 97 }
                o4187.w[intArrayOf((3 + i4173 * 2) % 97, (when (p(4196) % 3) { 0 -> p(4197); 1 -> i4177; else -> break@l4177 }))[(when (i4177 % 3) { 0 -> i4173; 1 -> i4177; else -> throw Boom("x4208") }) % 2] % 3] += f2(p(4210), 7).toLong()
                t(o4187.v); t(o4187.w[0] + o4187.w[1] + o4187.w[2])
                val r4212 = IntArray(3)
                r4212[box(4213).put(early(i4177) { x4214 -> f2(x4214, i4173) }, V(p(4218)).plus2(p(4219), i4177)).v % 3] = (if (c(4221)) p(4222) else return p(4223))
                t(r4212[0] + r4212[1] * 2 + r4212[2] * 3)
            } else {
                val a4226 = (run { if (c(4228)) return@run p(4229); i4173 } + run { var r4231 = 0; for (j4231 in 0..2) { if (c(4231)) break; r4231 += 7 }; r4231 % 97 } * 2) % 97
            }
            val a4233 = stackBuffer<Int, Int>(2) { q4234 -> for (j4234 in 0 until q4234.size) q4234[j4234] = f2(j4234, 6); i4173 + q4234[1] }
        }
        l4237@ for (i4237 in listOf(1, 2)) {
            l4241@ for (i4241 in intArrayOf(3, 4)) {
                var b4247 = (when (1 % 3) { 0 -> 6; 1 -> i4237; else -> return p(4253) })
                t((if (c(4256) && stackBuffer<Int, Int>(1) { q4257 -> q4257[0] = i4241; q4257[q4257.size - 1] = q4257[0] + b4247; q4257[0] % 97 } > (n(4260) ?: continue@l4241)) f3(b4247, b4247++, p(4266)) else stackBuffer<Int, Int>(3) { q4267 -> q4267[0] = i4173; q4267[q4267.size - 1] = q4267[0] + p(4269); q4267[0] % 97 }))
                val a4270 = n(4272).let { if (it == null) throw Boom("x4275"); it + i4173 }
            }
            l4277@ for (i4277 in 0..listOf(p(4279), p(4280)).last() % 3) {
                val r4281 = IntArray(3)
                r4281[chk(c(4282), (try { i4277 } catch (e: Boom) { t(e.message); p(4285) })) { "m4282" } % 3] = V(i4173).plus2(i4277, 7)
                t(r4281[0] + r4281[1] * 2 + r4281[2] * 3)
                val o4290 = box(4290)
                o4290.v = (if (c(4291)) i4277 else i4173)
                o4290.w[early(6) { x4294 -> f2(x4294, 2) } % 3] += stackBuffer<Int, Int>(2) { q4297 -> for (j4297 in 0 until q4297.size) q4297[j4297] = f2(j4297, f3(i4277, 2, p(4301))); g(9, p(4304)) + q4297[1] }.toLong()
                t(o4290.v); t(o4290.w[0] + o4290.w[1] + o4290.w[2])
                var b4305 = early(i4277) { x4306 -> f2(x4306, i4237) }
            }
        }
    }
    l4309@ for (i4309 in 0 until 3) {
        if (c(4312)) {
            l4313@ for (i4313 in 0..(1 + i4309 * 2) % 97 % 3) {
                val o4317 = box(4317)
                o4317.v = chk(c(4318), 4) { "m4318" }
                o4317.w[(n(4321) ?: continue@l4313) % 3] += stackBuffer<Int, Int>(3) { q4325 -> q4325[0] = i4313; q4325[q4325.size - 1] = q4325[0] + p(4327); q4325[0] % 97 }.toLong()
                t(o4317.v); t(o4317.w[0] + o4317.w[1] + o4317.w[2])
                t((i4309 + i4313 * 2) % 97)
            }
            check(c(4332) || c(4333))
            check(c(4333) || c(4334))
        } else {
            val o4334 = box(4334)
            o4334.v = early(7) { x4335 -> f2(x4335, i4309) }
            o4334.w[f2(run { var r4339 = 0; while (r4339 < 9) { r4339 += 4; if (!c(4339)) return 8 }; r4339 }, g(i4309.toLong(), i4309).toInt()) % 3] += (n(4347) ?: throw Boom("x4350")).toLong()
            t(o4334.v); t(o4334.w[0] + o4334.w[1] + o4334.w[2])
        }
        repeat(3) { i4351 ->
            try {
                val a4353 = (if (c(4354)) p(4355) else i4309)
                var b4357 = ((n(4360) ?: return p(4361)) + (if (c(4364)) 3 else p(4366)) * 2) % 97
                t(f2(i4309, 9))
            } catch (e: Boom) { t(e.message) } finally { t("f4352") }
            try {
                var b4372 = n(4374).let { if (it == null) return i4309; it + i4351 }
                require(c(4380) || c(4381))
                val a4381 = V(5).plus2(i4351, i4309)
            } catch (e: Boom) { t(e.message) } finally { t("f4371") }
        }
        require(c(4386) || c(4387))
    }
    return 34
}
val f35: suspend () -> Int = f35@{
    t(box(4388).put(5, 9).v)
    var b4391 = stackBuffer<Int, Int>(2) { q4392 -> for (j4392 in 0 until q4392.size) q4392[j4392] = f2(j4392, V(p(4394)).plus2(p(4395), 5)); f3(p(4398), p(4399), p(4400)) + q4392[1] }
    if (c(4401)) {
        repeat(3) { i4402 ->
            l4403@ for (i4403 in intArrayOf(3, 4)) {
                val r4407 = IntArray(3)
                r4407[(n(4409) ?: return@f35 i4402) % 3] = stackBuffer<Int, Int>(2) { q4413 -> q4413[0] = listOf(i4403, p(4416)).last(); q4413[q4413.size - 1] = q4413[0] + run { var r4417 = 0; while (r4417 < 9) { r4417 += 4; if (!c(4417)) throw Boom("x4418") }; r4417 }; q4413[0] % 97 }
                t(r4407[0] + r4407[1] * 2 + r4407[2] * 3)
                val r4419 = IntArray(3)
                r4419[early(Pair(p(4422), b4391).second) { x4420 -> f2(x4420, stackBuffer<Int, Int>(2) { q4424 -> for (j4424 in 0 until q4424.size) q4424[j4424] = f2(j4424, i4402); i4403 + q4424[1] }) } % 3] = g(f2(b4391, 1).toLong(), (when (i4403 % 3) { 0 -> 0; 1 -> b4391; else -> return@f35 b4391 })).toInt()
                t(r4419[0] + r4419[1] * 2 + r4419[2] * 3)
            }
            val a4438 = g(i4402, i4402)
        }
        repeat(3) { i4442 ->
            l4443@ for (i4443 in 0..(i4442 + b4391 * 2) % 97 % 3) {
                val a4447 = (n(4449) ?: return@f35 b4391)
                val o4454 = box(4454)
                o4454.v = (n(4456) ?: continue@l4443)
                o4454.w[(n(4462) ?: return@f35 p(4463)) % 3] += stackBuffer<Int, Int>(3) { q4467 -> q4467[0] = a4447; q4467[q4467.size - 1] = q4467[0] + a4447; q4467[0] % 97 }.toLong()
                t(o4454.v); t(o4454.w[0] + o4454.w[1] + o4454.w[2])
            }
            var i4470 = 0
            l4470@ while (i4470++ < 3) {
                b4391 = box(4472).put(run { var r4473 = 0; for (j4473 in 0..2) { if (c(4473)) r4473++; r4473 += i4442 }; r4473 % 97 }, f2(b4391, run { b4391 = 7; b4391 + 1 })).v
            }
            var i4477 = 0
            l4477@ while (i4477++ < 2) {
                val a4478 = stackBuffer<Int, Int>(3) { q4479 -> q4479[0] = n(4481).let { if (it == null) throw Boom("x4482"); it + i4442 }; q4479[q4479.size - 1] = q4479[0] + stackBuffer<Int, Int>(2) { q4484 -> for (j4484 in 0 until q4484.size) q4484[j4484] = f2(j4484, i4477); i4477 + q4484[1] }; q4479[0] % 97 }
                var b4487 = ((when (5 % 3) { 0 -> i4477; 1 -> b4391; else -> break@l4477 }) + run { var r4496 = 0; for (j4496 in 0..2) { if (c(4496)) break; r4496 += p(4497) }; r4496 % 97 } * 2) % 97
                t(g(i4477, p(4501)))
            }
        }
    } else {
        l4502@ for (i4502 in 0..run { if (c(4503)) return@run 8; b4391 } % 3) {
            val a4506 = early(p(4508)) { x4507 -> f2(x4507, 8) }
            if (c(4510)) {
                b4391 = (n(4513) ?: g(3, 3))
                val r4517 = IntArray(3)
                r4517[run { if (c(4518)) return@run 5; 0 } % 3] += (if (c(4521)) (if (c(4522)) b4391 else p(4524)) else n(4525)!!)
                t(r4517[0] + r4517[1] * 2 + r4517[2] * 3)
                val o4526 = box(4526)
                o4526.v = (3 + b4391 * 2) % 97
                o4526.w[(try { p(4531) } catch (e: Boom) { t(e.message); a4506 }) % 3] += intArrayOf(n(4534)!!, f3(6, b4391, p(4538)))[(try { p(4540) } catch (e: Boom) { t(e.message); a4506 }) % 2].toLong()
                t(o4526.v); t(o4526.w[0] + o4526.w[1] + o4526.w[2])
            } else {
                t(f3(b4391, b4391++, (when (b4391 % 3) { 0 -> b4391; 1 -> i4502; else -> return@f35 b4391 })))
            }
        }
    }
    l4551@ for (i4551 in intArrayOf(3, 4)) {
        val a4555 = f2(p(4557), p(4558))
        l4559@ for (i4559 in 0.."${i4551}-${a4555}".length % 3) {
            var i4563 = 0
            l4563@ while (i4563++ < 2) {
                val o4564 = box(4564)
                o4564.v += early(run { var r4566 = 0; while (r4566 < 9) { r4566 += 4; if (!c(4566)) continue@l4551 }; r4566 }) { x4565 -> f2(x4565, f2(p(4571), 3)) }
                o4564.w[Pair(p(4574), b4391).second % 3] += g(b4391.toLong(), i4559).toInt().toLong()
                t(o4564.v); t(o4564.w[0] + o4564.w[1] + o4564.w[2])
                val a4579 = early((if (c(4581)) a4555 else b4391)) { x4580 -> f2(x4580, listOf(p(4585), a4555).last()) }
            }
            if (c(4587)) {
                val a4588 = (if (c(4589)) i4551 else return@f35 i4559)
                val a4594 = (if (c(4595)) b4391 else p(4597))
                var b4598 = stackBuffer<Int, Int>(2) { q4599 -> for (j4599 in 0 until q4599.size) q4599[j4599] = f2(j4599, stackBuffer<Int, Int>(2) { q4600 -> q4600[0] = p(4601); q4600[q4600.size - 1] = q4600[0] + 6; q4600[0] % 97 }); run { var r4603 = 0; for (j4603 in 0..1) { if (c(4603)) continue; r4603 += 6 }; r4603 % 97 } + q4599[1] }
            } else {
                val o4605 = box(4605)
                o4605.v = (if (c(4606)) n(4608).let { if (it == null) break@l4559; it + 3 } else intArrayOf(b4391, p(4615))[a4555 % 2])
                o4605.w[stackBuffer<Int, Int>(2) { q4617 -> for (j4617 in 0 until q4617.size) q4617[j4617] = f2(j4617, p(4618)); i4551 + q4617[1] } % 3] += box(4620).put(i4559, 1).v.toLong()
                t(o4605.v); t(o4605.w[0] + o4605.w[1] + o4605.w[2])
            }
            l4623@ for (i4623 in 3 downTo 1) {
                t((try { (n(4631) ?: b4391) } catch (e: Boom) { t(e.message); intArrayOf(i4559, a4555)[b4391 % 2] }))
                val a4637 = early((n(4640) ?: break@l4551)) { x4638 -> f2(x4638, (when (p(4645) % 3) { 0 -> 7; 1 -> a4555; else -> return@f35 i4623 })) }
            }
        }
        var b4651 = listOf(i4551, b4391).last()
    }
    35
}
suspend fun f36(): Int {
    t(stackBuffer<Int, Int>(2) { q4656 -> for (j4656 in 0 until q4656.size) q4656[j4656] = f2(j4656, (n(4658) ?: 3)); (if (c(4660) && p(4661) > (n(4662) ?: throw Boom("x4663"))) p(4664) else 8) + q4656[1] })
    intArrayOf(4, 5).forEach { i4666 ->
        times(3) { i4667 ->
            if (c(4668)) {
                t(g(i4666.toLong(), i4667).toInt())
            } else {
                var b4673 = stackBuffer<Int, Int>(2) { q4674 -> for (j4674 in 0 until q4674.size) q4674[j4674] = f2(j4674, i4666); i4666 + q4674[1] }
            }
        }
        intArrayOf(4, 5).forEach { i4677 ->
            try {
                val r4679 = IntArray(3)
                r4679[f3(i4677, i4677, i4666) % 3] += ((if (c(4685) && i4666 > (n(4687) ?: throw Boom("x4691"))) p(4692) else i4677) + stackBuffer<Int, Int>(1) { q4694 -> q4694[0] = p(4695); q4694[q4694.size - 1] = q4694[0] + p(4696); q4694[0] % 97 } * 2) % 97
                t(r4679[0] + r4679[1] * 2 + r4679[2] * 3)
                val r4697 = IntArray(3)
                r4697[f2(stackBuffer<Int, Int>(2) { q4699 -> for (j4699 in 0 until q4699.size) q4699[j4699] = f2(j4699, p(4700)); i4666 + q4699[1] }, (n(4703) ?: return i4666)) % 3] += g(n(4709)!!, g(6, s(4710)))
                t(r4697[0] + r4697[1] * 2 + r4697[2] * 3)
            } catch (e: Boom) { t(e.message) }
            val o4712 = box(4712)
            o4712.v = (if (c(4713) && 3 > (n(4715) ?: return i4677)) p(4720) else i4666)
            o4712.w[s2(g(4.toLong(), 6).toInt(), (n(4727) ?: return 6)) % 3] += (if (c(4732)) 1 else i4677).toLong()
            t(o4712.v); t(o4712.w[0] + o4712.w[1] + o4712.w[2])
            var b4735 = Pair(i4666, i4677).second
        }
        val a4739 = run { var r4740 = 0; while (r4740 < 9) { r4740 += 4; if (!c(4740)) return i4666 }; r4740 }
    }
    val a4744 = (if (c(4745)) p(4746) else return 7)
    var b4750 = V((if (c(4752)) 1 else return p(4754))).plus2(g(a4744, s(4757)), intArrayOf(p(4760), p(4761))[p(4762) % 2])
    return 36
}
suspend fun f37(): Int {
    if (c(4763)) {
        l4764@ for (i4764 in listOf(1, 2)) {
            if (c(4768)) {
                val a4769 = "${(n(4772) ?: throw Boom("x4775"))}-${early(p(4777)) { x4776 -> f2(x4776, 1) }}".length
                require(c(4779) || c(4780))
                val a4780 = g(box(4782).put(i4764, p(4784)).v, "${a4769}-${p(4787)}".length)
            } else {
                check(c(4788) || c(4789)) { t(9); 1 }
            }
            check(c(4789) || c(4790)) { t(9); 1 }
            var b4790 = run { var r4791 = 0; while (r4791 < 9) { r4791 += 4; if (!c(4791)) continue@l4764 }; r4791 }
        }
    } else {
        if (c(4796)) {
            if (c(4797)) {
                val a4798 = listOf((n(4801) ?: throw Boom("x4805")), (if (c(4806)) 6 else throw Boom("x4810"))).last()
            } else {
                check(c(4811) || c(4812))
            }
            t(s(4813))
            require(c(4814) || c(4815))
        } else {
            val r4815 = IntArray(3)
            r4815[stackBuffer<Int, Int>(3) { q4816 -> q4816[0] = stackBuffer<Int, Int>(2) { q4817 -> for (j4817 in 0 until q4817.size) q4817[j4817] = f2(j4817, p(4818)); p(4819) + q4817[1] }; q4816[q4816.size - 1] = q4816[0] + (p(4821) + p(4822) * 2) % 97; q4816[0] % 97 } % 3] = V(run { if (c(4824)) return@run p(4825); 7 }).plus2((n(4828) ?: return 1), stackBuffer<Int, Int>(3) { q4833 -> q4833[0] = 3; q4833[q4833.size - 1] = q4833[0] + 2; q4833[0] % 97 })
            t(r4815[0] + r4815[1] * 2 + r4815[2] * 3)
        }
    }
    val a4836 = box(4837).put(g(7, s(4838)), (if (c(4840)) 7 else 1)).v
    val a4843 = g(p(4845), a4836)
    var b4847 = n(4848)!!
    return 37
}
suspend fun f38(): Int {
    var b4849 = (try { listOf(8, 5).last() } catch (e: Boom) { t(e.message); Pair(p(4855), 1).second })
    l4857@ for (i4857 in 1..2) {
        l4861@ for (i4861 in 2 downTo 1) {
            b4849 = run { if (c(4866)) return@run i4857; i4857 }
            if (c(4869)) {
                t((if (c(4871) && (n(4873) ?: return i4857) > (n(4877) ?: return i4861)) (n(4883) ?: return i4857) else (when (4 % 3) { 0 -> 1; 1 -> b4849; else -> return 3 })))
            } else {
                t(g(g(6, b4849), stackBuffer<Int, Int>(2) { q4899 -> for (j4899 in 0 until q4899.size) q4899[j4899] = f2(j4899, p(4900)); b4849 + q4899[1] }))
            }
        }
    }
    var b4902 = f2(s(4904), "${b4849}-${p(4907)}".length)
    val a4908 = f3(b4849, b4849++, (if (c(4910) && p(4911) > (n(4912) ?: return p(4914))) 8 else b4849))
    return 38
}
val f39: suspend () -> Int = f39@{
    val r4919 = IntArray(3)
    r4919[stackBuffer<Int, Int>(1) { q4920 -> q4920[0] = (n(4922) ?: throw Boom("x4923")); q4920[q4920.size - 1] = q4920[0] + n(4924)!!; q4920[0] % 97 } % 3] = n(4925)!!
    t(r4919[0] + r4919[1] * 2 + r4919[2] * 3)
    t("${early(2) { x4928 -> f2(x4928, 2) }}-${Pair(7, p(4933)).second}".length)
    var b4934 = (Pair(p(4937), 0).second + f3(8, 1, p(4942)) * 2) % 97
    l4943@ for (i4943 in 1..3) {
        l4946@ for (i4946 in 1..2) {
            val a4951 = stackBuffer<Int, Int>(2) { q4952 -> for (j4952 in 0 until q4952.size) q4952[j4952] = f2(j4952, i4943); i4943 + q4952[1] }
            val a4955 = listOf(b4934, b4934).last()
        }
        l4959@ for (i4959 in 0 until 3) {
            l4963@ for (i4963 in 2 downTo 1) {
                check(c(4967) || c(4968)) { t(9); 1 }
            }
        }
        val r4968 = IntArray(3)
        r4968[g(f3(b4934, b4934, i4943), s(4969)) % 3] += stackBuffer<Int, Int>(2) { q4974 -> for (j4974 in 0 until q4974.size) q4974[j4974] = f2(j4974, (try { p(4976) } catch (e: Boom) { t(e.message); b4934 })); (try { b4934 } catch (e: Boom) { t(e.message); b4934 }) + q4974[1] }
        t(r4968[0] + r4968[1] * 2 + r4968[2] * 3)
    }
    39
}
suspend fun f40(): Int {
    t(stackBuffer<Int, Int>(2) { q4982 -> for (j4982 in 0 until q4982.size) q4982[j4982] = f2(j4982, (n(4984) ?: p(4985))); (n(4987) ?: throw Boom("x4988")) + q4982[1] })
    check(c(4989) || c(4990)) { t(9); 1 }
    l4990@ for (i4990 in 1..2) {
        var b4998 = intArrayOf(g(p(5001), 5), run { var r5003 = 0; for (j5003 in 0..1) { if (c(5003)) r5003++; r5003 += p(5004) }; r5003 % 97 })[V(8).plus2(p(5007), p(5008)) % 2]
    }
    l5009@ for (i5009 in 0 until 2) {
        var b5013 = (if (c(5014)) "${p(5016)}-${p(5017)}".length else "${p(5019)}-${p(5020)}".length)
    }
    return 40
}
suspend fun f41(): Int {
    t((try { (try { p(5024) } catch (e: Boom) { t(e.message); 0 }) } catch (e: Boom) { t(e.message); (if (c(5026)) p(5027) else throw Boom("x5030")) }))
    val o5031 = box(5031)
    o5031.v = run { if (c(5032)) return@run n(5033)!!; run { var r5034 = 0; while (r5034 < 9) { r5034 += 4; if (!c(5034)) throw Boom("x5037") }; r5034 } }
    o5031.w[run { if (c(5038)) return@run early(2) { x5039 -> f2(x5039, 0) }; stackBuffer<Int, Int>(1) { q5042 -> q5042[0] = p(5043); q5042[q5042.size - 1] = q5042[0] + p(5044); q5042[0] % 97 } } % 3] += (n(5046) ?: p(5047)).toLong()
    t(o5031.v); t(o5031.w[0] + o5031.w[1] + o5031.w[2])
    t(stackBuffer<Int, Int>(1) { q5049 -> q5049[0] = p(5050); q5049[q5049.size - 1] = q5049[0] + 4; q5049[0] % 97 })
    l5052@ for (i5052 in 0..(n(5054) ?: throw Boom("x5057")) % 3) {
        require(c(5058) || c(5059)) { t(9); 1 }
    }
    pause()
    return 41
}
suspend fun f42(): Int {
    t(stackBuffer<Int, Int>(2) { q5060 -> q5060[0] = 0; q5060[q5060.size - 1] = q5060[0] + p(5062); q5060[0] % 97 })
    val r5063 = IntArray(3)
    r5063[s(5064) % 3] += Pair(p(5066), 9).second
    t(r5063[0] + r5063[1] * 2 + r5063[2] * 3)
    val a5068 = V(stackBuffer<Int, Int>(1) { q5070 -> q5070[0] = p(5071); q5070[q5070.size - 1] = q5070[0] + p(5072); q5070[0] % 97 }).plus2(Pair(p(5074), p(5075)).second, chk(c(5076), p(5077)) { "m5076" })
    val o5078 = box(5078)
    o5078.v += early(a5068) { x5079 -> f2(x5079, 7) }
    o5078.w[(if (c(5082) && f2(a5068, p(5085)) > (n(5086) ?: throw Boom("x5090"))) "${a5068}-${p(5094)}".length else s2(a5068, 2)) % 3] += (if (c(5098)) 3 else a5068).toLong()
    t(o5078.v); t(o5078.w[0] + o5078.w[1] + o5078.w[2])
    return 42
}
val f43: suspend () -> Int = f43@{
    var b5101 = "${s2(p(5104), p(5105))}-${"${2}-${p(5108)}".length}".length
    l5109@ for (i5109 in 0 until 3) {
        if (c(5114)) {
            var b5115 = s2(run { var r5117 = 0; for (j5117 in 0..2) { if (c(5117)) r5117++; r5117 += p(5118) }; r5117 % 97 }, stackBuffer<Int, Int>(1) { q5119 -> q5119[0] = b5101; q5119[q5119.size - 1] = q5119[0] + b5101; q5119[0] % 97 })
        } else {
            t(n(5124).let { if (it == null) return@f43 i5109; it + i5109 })
        }
        if (c(5130)) {
            l5131@ for (i5131 in intArrayOf(3, 4)) {
                check(c(5138) || c(5139)) { t(9); 1 }
            }
            b5101 += g(b5101.toLong(), i5109).toInt()
            if (c(5143)) {
                require(c(5144) || c(5145)) { t(9); 1 }
                b5101 = g(p(5147).toLong(), 2).toInt()
            } else {
                val o5149 = box(5149)
                o5149.v = run { var r5150 = 0; while (r5150 < 9) { r5150 += 4; if (!c(5150)) return@f43 i5109 }; r5150 }
                o5149.w[n(5156).let { if (it == null) throw Boom("x5160"); it + b5101 } % 3] += (if (c(5163) && f3(b5101, b5101++, 2) > (n(5166) ?: throw Boom("x5170"))) V(7).plus2(p(5174), 6) else Pair(i5109, i5109).second).toLong()
                t(o5149.v); t(o5149.w[0] + o5149.w[1] + o5149.w[2])
            }
        } else {
            intArrayOf(4, 5).forEach { i5179 ->
                val o5180 = box(5180)
                o5180.v += stackBuffer<Int, Int>(2) { q5181 -> for (j5181 in 0 until q5181.size) q5181[j5181] = f2(j5181, chk(c(5182), 7) { "m5182" }); (try { i5179 } catch (e: Boom) { t(e.message); i5109 }) + q5181[1] }
                o5180.w[(n(5188) ?: break@l5109) % 3] += V(7).plus2(b5101, i5179).toLong()
                t(o5180.v); t(o5180.w[0] + o5180.w[1] + o5180.w[2])
            }
        }
        require(c(5196) || c(5197)) { t(9); 1 }
    }
    b5101 = stackBuffer<Int, Int>(2) { q5198 -> for (j5198 in 0 until q5198.size) q5198[j5198] = f2(j5198, stackBuffer<Int, Int>(2) { q5199 -> for (j5199 in 0 until q5199.size) q5199[j5199] = f2(j5199, b5101); p(5201) + q5199[1] }); "${b5101}-${p(5204)}".length + q5198[1] }
    try {
        var b5206 = n(5208).let { if (it == null) return@f43 p(5211); it + b5101 }
    } catch (e: Boom) { t(e.message) } finally { t("f5205") }
    43
}
suspend fun f44(): Int {
    val r5214 = IntArray(3)
    r5214[g(p(5216).toLong(), p(5217)).toInt() % 3] = (try { box(5219).put(7, 6).v } catch (e: Boom) { t(e.message); (if (c(5222)) p(5223) else p(5224)) })
    t(r5214[0] + r5214[1] * 2 + r5214[2] * 3)
    repeat(2) { i5225 ->
        val o5226 = box(5226)
        o5226.v += stackBuffer<Int, Int>(3) { q5227 -> q5227[0] = i5225; q5227[q5227.size - 1] = q5227[0] + p(5229); q5227[0] % 97 }
        o5226.w[(n(5231) ?: throw Boom("x5234")) % 3] += g((n(5237) ?: p(5238)), (if (c(5239) && p(5240) > (n(5241) ?: throw Boom("x5244"))) 2 else p(5246))).toLong()
        t(o5226.v); t(o5226.w[0] + o5226.w[1] + o5226.w[2])
        val o5247 = box(5247)
        o5247.v += (n(5249) ?: return p(5253))
        o5247.w[(n(5255) ?: return 7) % 3] += (if (c(5259)) p(5260) else throw Boom("x5263")).toLong()
        t(o5247.v); t(o5247.w[0] + o5247.w[1] + o5247.w[2])
    }
    val r5264 = IntArray(3)
    r5264[(p(5266) + 4 * 2) % 97 % 3] += (sn(5270) ?: (1 + p(5273) * 2) % 97)
    t(r5264[0] + r5264[1] * 2 + r5264[2] * 3)
    t(s2(g(2, s(5276)), n(5278)!!))
    return 44
}
fun main() {
    drive("f0", { f0() })
    drive("f1", { f1() })
    drive("f2", { f2() })
    drive("f3", f3)
    drive("f4", { f4() })
    drive("f5", { f5() })
    drive("f6", { f6() })
    drive("f7", f7)
    drive("f8", { f8() })
    drive("f9", { f9() })
    drive("f10", { f10() })
    drive("f11", f11)
    drive("f12", { f12() })
    drive("f13", { f13() })
    drive("f14", { f14() })
    drive("f15", f15)
    drive("f16", { f16() })
    drive("f17", { f17() })
    drive("f18", { f18() })
    drive("f19", f19)
    drive("f20", { f20() })
    drive("f21", { f21() })
    drive("f22", { f22() })
    drive("f23", f23)
    drive("f24", { f24() })
    drive("f25", { f25() })
    drive("f26", { f26() })
    drive("f27", f27)
    drive("f28", { f28() })
    drive("f29", { f29() })
    drive("f30", { f30() })
    drive("f31", f31)
    drive("f32", { f32() })
    drive("f33", { f33() })
    drive("f34", { f34() })
    drive("f35", f35)
    drive("f36", { f36() })
    drive("f37", { f37() })
    drive("f38", { f38() })
    drive("f39", f39)
    drive("f40", { f40() })
    drive("f41", { f41() })
    drive("f42", { f42() })
    drive("f43", f43)
    drive("f44", { f44() })
}
