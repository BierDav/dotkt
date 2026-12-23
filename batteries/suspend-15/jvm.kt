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
    check(c(1) || c(2))
    t(f3(0, 5, p(6)))
    if (c(7)) {
        l8@ for (i8 in 0.."${p(10)}-${5}".length % 3) {
            try {
                var b13 = stackBuffer<Int, Int>(2) { q14 -> q14[0] = (i8 + p(17) * 2) % 97; q14[q14.size - 1] = q14[0] + (when (i8 % 3) { 0 -> p(20); 1 -> p(21); else -> throw Boom("x22") }); q14[0] % 97 }
                val a23 = g(2, s(24))
            } catch (e: Boom) { t(e.message) } finally { t("f12") }
            if (c(26)) {
                val a27 = stackBuffer<Int, Int>(2) { q28 -> for (j28 in 0 until q28.size) q28[j28] = f2(j28, 0); i8 + q28[1] }
            } else {
                val o31 = box(31)
                o31.v += s2("${i8}-${p(35)}".length, (n(37) ?: p(39)))
                o31.w[chk(c(40), p(41)) { "m40" } % 3] += run { var r42 = 0; for (j42 in 0..1) { if (c(42)) break; r42 += g(2.toLong(), p(45)).toInt() }; r42 % 97 }.toLong()
                t(o31.v); t(o31.w[0] + o31.w[1] + o31.w[2])
            }
        }
        l46@ for (i46 in 1..2) {
            if (c(54)) {
                val r55 = IntArray(3)
                r55[stackBuffer<Int, Int>(3) { q56 -> q56[0] = i46; q56[q56.size - 1] = q56[0] + i46; q56[0] % 97 } % 3] = f3(i46, p(61), 5)
                t(r55[0] + r55[1] * 2 + r55[2] * 3)
            } else {
                t(V(n(66).let { if (it == null) continue@l46; it + 0 }).plus2(box(71).put(p(72), p(73)).v, g(i46, p(76))))
            }
        }
        if (c(77)) {
            val a78 = "${n(80)!!}-${(n(82) ?: return p(85))}".length
            t((if (c(88)) chk(c(89), p(90)) { "m89" } else return 9))
        } else {
            val a95 = V(7).plus2(p(98), p(99))
        }
    } else {
        val r100 = IntArray(3)
        r100[box(101).sput(7).v % 3] += stackBuffer<Int, Int>(1) { q103 -> q103[0] = box(104).put(5, p(106)).v; q103[q103.size - 1] = q103[0] + (n(108) ?: 7); q103[0] % 97 }
        t(r100[0] + r100[1] * 2 + r100[2] * 3)
    }
    var b110 = run { if (c(111)) return@run 3; 7 }
    return 0
}
suspend fun f1(): Int {
    val r114 = IntArray(3)
    r114[g((n(117) ?: return 6), V(8).plus2(p(124), p(125))) % 3] = (sn(128) ?: return p(132))
    t(r114[0] + r114[1] * 2 + r114[2] * 3)
    t(f2(p(135), 7))
    l137@ for (i137 in listOf(1, 2)) {
        times(3) { i141 ->
            if (c(142)) {
                val a143 = stackBuffer<Int, Int>(2) { q144 -> for (j144 in 0 until q144.size) q144[j144] = f2(j144, p(145)); i141 + q144[1] }
                val a147 = n(148)!!
                t(run { var r150 = 0; for (j150 in 0..2) { if (c(150)) break; r150 += (n(152) ?: 6) }; r150 % 97 })
            } else {
                t(box(155).put(i137, p(157)).v)
            }
            if (c(158)) {
                val o159 = box(159)
                o159.v = g(8.toLong(), p(162)).toInt()
                o159.w[listOf((if (c(164)) i137 else i141), chk(c(167), i141) { "m167" }).last() % 3] += g(i137, i141).toLong()
                t(o159.v); t(o159.w[0] + o159.w[1] + o159.w[2])
                t((n(174) ?: return 3))
                val r179 = IntArray(3)
                r179[g(stackBuffer<Int, Int>(2) { q181 -> for (j181 in 0 until q181.size) q181[j181] = f2(j181, p(182)); i137 + q181[1] }.toLong(), (n(185) ?: i137)).toInt() % 3] = box(187).put(p(188), i137).v
                t(r179[0] + r179[1] * 2 + r179[2] * 3)
            } else {
                require(c(190) || c(191)) { t(9); 1 }
            }
            l191@ for (i191 in 0..listOf(i141, i141).last() % 3) {
                var b195 = (try { (i141 + 2 * 2) % 97 } catch (e: Boom) { t(e.message); f3(9, i141, i191) })
                require(c(204) || c(205))
                b195 = (try { i137 } catch (e: Boom) { t(e.message); i191 })
            }
        }
    }
    val a209 = s2(f3(2, p(213), 7), V(p(216)).plus2(3, p(218)))
    return 1
}
suspend fun f2(): Int {
    if (c(219)) {
        var b220 = stackBuffer<Int, Int>(2) { q221 -> for (j221 in 0 until q221.size) q221[j221] = f2(j221, p(222)); 5 + q221[1] }
    } else {
        val o224 = box(224)
        o224.v = g(p(226).toLong(), p(227)).toInt()
        o224.w[(sn(230) ?: return p(232)) % 3] += (if (c(235)) p(236) else return p(238)).toLong()
        t(o224.v); t(o224.w[0] + o224.w[1] + o224.w[2])
    }
    t(g(f3(2, p(244), p(245)).toLong(), n(246)!!).toInt())
    t((sn(250) ?: throw Boom("x253")))
    if (c(255)) {
        l256@ for (i256 in 3 downTo 1) {
            var b264 = (try { listOf(i256, i256).last() } catch (e: Boom) { t(e.message); (if (c(269)) i256 else return i256) })
            var b274 = chk(c(275), b264) { "m275" }
        }
        if (c(277)) {
            val a278 = (if (c(279)) 6 else return p(282))
            intArrayOf(4, 5).forEach { i284 ->
                val a285 = early(a278) { x286 -> f2(x286, i284) }
            }
            l289@ for (i289 in listOf(1, 2)) {
                var b292 = Pair(chk(c(294), 4) { "m294" }, f2(3, 5)).second
                t(f3(p(301), p(302), b292))
            }
        } else {
            l304@ for (i304 in 1..2) {
                var b312 = V(run { var r314 = 0; while (r314 < 9) { r314 += 4; if (!c(314)) break@l304 }; r314 }).plus2(stackBuffer<Int, Int>(3) { q318 -> q318[0] = 0; q318[q318.size - 1] = q318[0] + i304; q318[0] % 97 }, box(321).put(2, p(323)).v)
            }
        }
        t((if (c(325) && p(326) > (n(327) ?: return 1)) 4 else 9))
    } else {
        l334@ for (i334 in 0 until 2) {
            if (c(341)) {
                val r342 = IntArray(3)
                r342[(if (c(343)) (if (c(344)) 6 else p(346)) else (when (p(348) % 3) { 0 -> i334; 1 -> i334; else -> continue@l334 })) % 3] += g(run { var r355 = 0; while (r355 < 9) { r355 += 4; if (!c(355)) throw Boom("x358") }; r355 }.toLong(), box(359).put(i334, 5).v).toInt()
                t(r342[0] + r342[1] * 2 + r342[2] * 3)
            } else {
                t(listOf("${i334}-${i334}".length, chk(c(367), p(368)) { "m367" }).last())
            }
            try {
                var b370 = intArrayOf(i334, p(373))[i334 % 2]
            } catch (e: Boom) { t(e.message) } finally { t("f369") }
            if (c(375)) {
                check(c(376) || c(377)) { t(9); 1 }
                t((if (c(378)) 1 else i334))
                t(intArrayOf(f3(i334, 7, i334), g(p(388), i334))[stackBuffer<Int, Int>(2) { q390 -> for (j390 in 0 until q390.size) q390[j390] = f2(j390, 0); p(392) + q390[1] } % 2])
            } else {
                check(c(393) || c(394))
            }
        }
    }
    return 2
}
val f3: suspend () -> Int = f3@{
    val o394 = box(394)
    o394.v = box(395).put(6, 1).v
    o394.w[chk(c(398), g(0.toLong(), 7).toInt()) { "m398" } % 3] += stackBuffer<Int, Int>(2) { q402 -> for (j402 in 0 until q402.size) q402[j402] = f2(j402, p(403)); p(404) + q402[1] }.toLong()
    t(o394.v); t(o394.w[0] + o394.w[1] + o394.w[2])
    l405@ for (i405 in listOf(1, 2)) {
        var b409 = (8 + 4 * 2) % 97
        val a413 = Pair(f2(b409, run { b409 = p(416); b409 + 1 }), (n(418) ?: p(419))).second
    }
    val r420 = IntArray(3)
    r420[Pair(p(422), p(423)).second % 3] = s2(s2(p(426), p(427)), run { if (c(428)) return@run p(429); 6 })
    t(r420[0] + r420[1] * 2 + r420[2] * 3)
    require(c(431) || c(432))
    3
}
suspend fun f4(): Int {
    check(c(432) || c(433)) { t(9); 1 }
    l433@ for (i433 in listOf(1, 2)) {
        val a437 = run { if (c(438)) return@run early(i433) { x439 -> f2(x439, 9) }; stackBuffer<Int, Int>(2) { q442 -> for (j442 in 0 until q442.size) q442[j442] = f2(j442, p(443)); 6 + q442[1] } }
        if (c(445)) {
            val a446 = f3(a437, p(449), i433)
        } else {
            val a451 = (if (c(452)) stackBuffer<Int, Int>(2) { q453 -> for (j453 in 0 until q453.size) q453[j453] = f2(j453, p(454)); i433 + q453[1] } else return 3)
        }
    }
    require(c(460) || c(461))
    val o461 = box(461)
    o461.v = s2(box(463).put(1, 6).v, (p(467) + 8 * 2) % 97)
    o461.w[(sn(471) ?: 5) % 3] += g((if (c(474) && 8 > (n(476) ?: return p(478))) p(481) else p(482)), s(473)).toLong()
    t(o461.v); t(o461.w[0] + o461.w[1] + o461.w[2])
    return 4
}
suspend fun f5(): Int {
    var b483 = (n(485) ?: return 7)
    try {
        times(2) { i490 ->
            if (c(491)) {
                b483 += f3(b483, b483++, f2(b483, i490))
                t((if (c(498)) (8 + i490 * 2) % 97 else return b483))
                b483 += (when (p(508) % 3) { 0 -> i490; 1 -> i490; else -> throw Boom("x513") })
            } else {
                b483 = f3("${i490}-${5}".length, (n(520) ?: return p(522)), "${5}-${i490}".length)
            }
            val r527 = IntArray(3)
            r527[stackBuffer<Int, Int>(2) { q528 -> for (j528 in 0 until q528.size) q528[j528] = f2(j528, (n(530) ?: throw Boom("x531"))); (i490 + 1 * 2) % 97 + q528[1] } % 3] += (if (c(535) && p(536) > (n(537) ?: throw Boom("x540"))) i490 else b483)
            t(r527[0] + r527[1] * 2 + r527[2] * 3)
            times(2) { i543 ->
                val o544 = box(544)
                o544.v = run { if (c(545)) return@run i490; b483 }
                o544.w[Pair((try { b483 } catch (e: Boom) { t(e.message); i543 }), listOf(p(553), p(554)).last()).second % 3] += (if (c(555)) p(556) else i490).toLong()
                t(o544.v); t(o544.w[0] + o544.w[1] + o544.w[2])
                b483 = (when (p(560) % 3) { 0 -> p(561); 1 -> 3; else -> return 7 })
            }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f489") }
    val a566 = "${(b483 + p(570) * 2) % 97}-${box(571).put(p(572), p(573)).v}".length
    val a574 = V(n(577).let { if (it == null) return 1; it + 1 }).plus2(chk(c(582), 3) { "m582" }, (if (c(584)) a566 else 8))
    pause()
    return 5
}
suspend fun f6(): Int {
    l587@ for (i587 in 0 until 3) {
        var i591 = 0
        l591@ while (i591++ < 3) {
            if (c(592)) {
                val r593 = IntArray(3)
                r593[(try { (n(596) ?: break@l587) } catch (e: Boom) { t(e.message); run { var r600 = 0; for (j600 in 0..1) { if (c(600)) break; r600 += p(601) }; r600 % 97 } }) % 3] += (when (intArrayOf(i587, p(605))[i587 % 2] % 3) { 0 -> (if (c(607) && p(608) > (n(609) ?: throw Boom("x612"))) p(613) else 4); 1 -> listOf(p(616), i587).last(); else -> continue@l587 })
                t(r593[0] + r593[1] * 2 + r593[2] * 3)
                t((try { (try { i587 } catch (e: Boom) { t(e.message); 8 }) } catch (e: Boom) { t(e.message); run { if (c(627)) return@run p(628); i587 } }))
                val a630 = early((if (c(632)) p(633) else p(634))) { x631 -> f2(x631, Pair(p(636), p(637)).second) }
            } else {
                val a638 = f3(i587, i587, i591)
            }
            try {
                var b644 = g(n(646)!!, run { if (c(647)) return@run 0; 7 })
                b644 = (if (c(651)) i587 else p(653))
            } catch (e: Boom) { t(e.message) }
        }
        var b654 = (n(656) ?: 3)
        val a658 = run { var r659 = 0; for (j659 in 0..2) { if (c(659)) continue; r659 += (try { 7 } catch (e: Boom) { t(e.message); 6 }) }; r659 % 97 }
    }
    if (c(663)) {
        try {
            l665@ for (i665 in 0..s2(5, 3) % 3) {
                t((when ((if (c(671)) p(672) else return i665) % 3) { 0 -> n(676)!!; 1 -> chk(c(677), 5) { "m677" }; else -> break@l665 }))
            }
            var b683 = n(685).let { if (it == null) return p(688); it + 6 }
        } catch (e: Boom) { t(e.message) } finally { t("f664") }
        val o691 = box(691)
        o691.v += run { var r692 = 0; while (r692 < 9) { r692 += 4; if (!c(692)) return 5 }; r692 }
        o691.w[f2(run { var r697 = 0; for (j697 in 0..1) { if (c(697)) continue; r697 += p(698) }; r697 % 97 }, (n(700) ?: return p(702))) % 3] += f2(V(p(707)).plus2(p(708), p(709)), (n(711) ?: 7)).toLong()
        t(o691.v); t(o691.w[0] + o691.w[1] + o691.w[2])
    } else {
        t(listOf(run { var r716 = 0; for (j716 in 0..2) { if (c(716)) r716++; r716 += p(717) }; r716 % 97 }, early(p(719)) { x718 -> f2(x718, p(720)) }).last())
    }
    val a721 = stackBuffer<Int, Int>(2) { q722 -> for (j722 in 0 until q722.size) q722[j722] = f2(j722, stackBuffer<Int, Int>(2) { q723 -> q723[0] = p(724); q723[q723.size - 1] = q723[0] + 0; q723[0] % 97 }); (n(727) ?: throw Boom("x728")) + q722[1] }
    l729@ for (i729 in 0 until 2) {
        var b733 = stackBuffer<Int, Int>(1) { q734 -> q734[0] = (a721 + 3 * 2) % 97; q734[q734.size - 1] = q734[0] + stackBuffer<Int, Int>(2) { q738 -> q738[0] = a721; q738[q738.size - 1] = q738[0] + 6; q738[0] % 97 }; q734[0] % 97 }
        try {
            repeat(3) { i742 ->
                b733 += (n(745) ?: return p(746))
            }
            l749@ for (i749 in listOf(1, 2)) {
                var b753 = (n(755) ?: break@l749)
                check(c(760) || c(761))
            }
        } catch (e: Boom) { t(e.message) }
        val r761 = IntArray(3)
        r761[stackBuffer<Int, Int>(3) { q762 -> q762[0] = (when (a721 % 3) { 0 -> b733; 1 -> i729; else -> throw Boom("x767") }); q762[q762.size - 1] = q762[0] + g(b733, 3); q762[0] % 97 } % 3] += Pair(b733, b733).second
        t(r761[0] + r761[1] * 2 + r761[2] * 3)
    }
    return 6
}
val f7: suspend () -> Int = f7@{
    val r774 = IntArray(3)
    r774[(if (c(775)) g(p(777), s(776)) else return@f7 p(778)) % 3] = stackBuffer<Int, Int>(2) { q782 -> q782[0] = run { var r783 = 0; for (j783 in 0..1) { if (c(783)) break; r783 += p(784) }; r783 % 97 }; q782[q782.size - 1] = q782[0] + stackBuffer<Int, Int>(2) { q785 -> for (j785 in 0 until q785.size) q785[j785] = f2(j785, p(786)); 8 + q785[1] }; q782[0] % 97 }
    t(r774[0] + r774[1] * 2 + r774[2] * 3)
    val o788 = box(788)
    o788.v += "${p(790)}-${2}".length
    o788.w[(if (c(792)) s2(p(794), 4) else return@f7 p(796)) % 3] += g(run { var r801 = 0; while (r801 < 9) { r801 += 4; if (!c(801)) throw Boom("x804") }; r801 }.toLong(), V(1).plus2(p(807), 2)).toInt().toLong()
    t(o788.v); t(o788.w[0] + o788.w[1] + o788.w[2])
    intArrayOf(4, 5).forEach { i809 ->
        val a810 = stackBuffer<Int, Int>(2) { q811 -> for (j811 in 0 until q811.size) q811[j811] = f2(j811, stackBuffer<Int, Int>(2) { q812 -> q812[0] = p(813); q812[q812.size - 1] = q812[0] + 1; q812[0] % 97 }); stackBuffer<Int, Int>(3) { q815 -> q815[0] = i809; q815[q815.size - 1] = q815[0] + 9; q815[0] % 97 } + q811[1] }
    }
    l818@ for (i818 in 2 downTo 1) {
        l822@ for (i822 in intArrayOf(3, 4)) {
            l826@ for (i826 in 0 until 2) {
                val r829 = IntArray(3)
                r829[stackBuffer<Int, Int>(2) { q830 -> for (j830 in 0 until q830.size) q830[j830] = f2(j830, i822); p(832) + q830[1] } % 3] += (try { i826 } catch (e: Boom) { t(e.message); i822 })
                t(r829[0] + r829[1] * 2 + r829[2] * 3)
                val o836 = box(836)
                o836.v += (try { stackBuffer<Int, Int>(2) { q838 -> q838[0] = i818; q838[q838.size - 1] = q838[0] + i826; q838[0] % 97 } } catch (e: Boom) { t(e.message); g(1, i822) })
                o836.w[g(i818.toLong(), p(846)).toInt() % 3] += run { var r847 = 0; while (r847 < 9) { r847 += 4; if (!c(847)) throw Boom("x850") }; r847 }.toLong()
                t(o836.v); t(o836.w[0] + o836.w[1] + o836.w[2])
            }
            t(listOf(chk(c(854), p(855)) { "m854" }, (p(857) + i818 * 2) % 97).last())
        }
        check(c(859) || c(860)) { t(9); 1 }
        val o860 = box(860)
        o860.v += n(861)!!
        o860.w[stackBuffer<Int, Int>(2) { q862 -> for (j862 in 0 until q862.size) q862[j862] = f2(j862, p(863)); i818 + q862[1] } % 3] += g(run { if (c(866)) return@run 1; p(868) }, stackBuffer<Int, Int>(2) { q869 -> for (j869 in 0 until q869.size) q869[j869] = f2(j869, i818); i818 + q869[1] }).toLong()
        t(o860.v); t(o860.w[0] + o860.w[1] + o860.w[2])
    }
    7
}
suspend fun f8(): Int {
    val a872 = (if (c(873)) run { if (c(874)) return@run 3; p(876) } else chk(c(877), p(878)) { "m877" })
    val o879 = box(879)
    o879.v = n(880)!!
    o879.w[run { var r881 = 0; for (j881 in 0..2) { if (c(881)) continue; r881 += 3 }; r881 % 97 } % 3] += run { var r883 = 0; while (r883 < 9) { r883 += 4; if (!c(883)) return a872 }; r883 }.toLong()
    t(o879.v); t(o879.w[0] + o879.w[1] + o879.w[2])
    t(s2(intArrayOf(p(890), a872)[0 % 2], stackBuffer<Int, Int>(3) { q893 -> q893[0] = 4; q893[q893.size - 1] = q893[0] + p(895); q893[0] % 97 }))
    t(g(a872, s(897)))
    return 8
}
suspend fun f9(): Int {
    t(stackBuffer<Int, Int>(1) { q900 -> q900[0] = run { if (c(901)) return@run p(902); p(903) }; q900[q900.size - 1] = q900[0] + (if (c(904)) 2 else p(906)); q900[0] % 97 })
    t(g(g(3, p(911)).toLong(), (8 + p(914) * 2) % 97).toInt())
    l915@ for (i915 in 1..3) {
        require(c(920) || c(921)) { t(9); 1 }
        if (c(921)) {
            var b922 = listOf(Pair(i915, i915).second, f3(i915, 3, 3)).last()
            l931@ for (i931 in 1..3) {
                b922 += intArrayOf(p(937), i931)[3 % 2]
                t(run { if (c(941)) return@run p(942); i915 })
                t(run { if (c(945)) return@run i915; b922 })
            }
        } else {
            if (c(948)) {
                val o949 = box(949)
                o949.v += g((if (c(951)) p(952) else return 0), (if (c(956)) p(957) else break@l915))
                o949.w[f3(f3(p(963), i915, i915), (if (c(966) && i915 > (n(968) ?: return 2)) p(972) else p(973)), (when (9 % 3) { 0 -> 5; 1 -> p(977); else -> continue@l915 })) % 3] += (try { "${6}-${5}".length } catch (e: Boom) { t(e.message); (if (c(985)) i915 else return 3) }).toLong()
                t(o949.v); t(o949.w[0] + o949.w[1] + o949.w[2])
                var b990 = (when ((p(993) + 6 * 2) % 97 % 3) { 0 -> listOf(p(996), 2).last(); 1 -> g(3.toLong(), i915).toInt(); else -> return i915 })
                require(c(1005) || c(1006))
            } else {
                val o1006 = box(1006)
                o1006.v += n(1008).let { if (it == null) break@l915; it + 2 }
                o1006.w[run { if (c(1013)) return@run stackBuffer<Int, Int>(3) { q1014 -> q1014[0] = 7; q1014[q1014.size - 1] = q1014[0] + 9; q1014[0] % 97 }; (try { p(1018) } catch (e: Boom) { t(e.message); i915 }) } % 3] += (stackBuffer<Int, Int>(2) { q1021 -> q1021[0] = p(1022); q1021[q1021.size - 1] = q1021[0] + 1; q1021[0] % 97 } + (try { p(1025) } catch (e: Boom) { t(e.message); i915 }) * 2) % 97.toLong()
                t(o1006.v); t(o1006.w[0] + o1006.w[1] + o1006.w[2])
            }
        }
    }
    var b1027 = stackBuffer<Int, Int>(2) { q1028 -> q1028[0] = p(1029); q1028[q1028.size - 1] = q1028[0] + 5; q1028[0] % 97 }
    return 9
}
suspend fun f10(): Int {
    repeat(3) { i1031 ->
        var b1032 = stackBuffer<Int, Int>(2) { q1033 -> for (j1033 in 0 until q1033.size) q1033[j1033] = f2(j1033, i1031); 9 + q1033[1] }
    }
    l1036@ for (i1036 in intArrayOf(3, 4)) {
        l1038@ for (i1038 in 0..stackBuffer<Int, Int>(2) { q1039 -> q1039[0] = p(1040); q1039[q1039.size - 1] = q1039[0] + p(1041); q1039[0] % 97 } % 3) {
            val a1042 = g(early(i1036) { x1044 -> f2(x1044, 2) }, stackBuffer<Int, Int>(2) { q1047 -> q1047[0] = 0; q1047[q1047.size - 1] = q1047[0] + i1038; q1047[0] % 97 })
            l1050@ for (i1050 in intArrayOf(3, 4)) {
                var b1053 = listOf(i1036, a1042).last()
                t(n(1059).let { if (it == null) continue@l1038; it + p(1064) })
                val a1065 = (i1038 + b1053 * 2) % 97
            }
            t(listOf((if (c(1071)) 3 else i1038), run { var r1074 = 0; for (j1074 in 0..2) { if (c(1074)) r1074++; r1074 += i1036 }; r1074 % 97 }).last())
        }
        var b1076 = stackBuffer<Int, Int>(2) { q1077 -> for (j1077 in 0 until q1077.size) q1077[j1077] = f2(j1077, (when (1 % 3) { 0 -> p(1080); 1 -> i1036; else -> throw Boom("x1082") })); (n(1084) ?: i1036) + q1077[1] }
    }
    times(2) { i1086 ->
        t(listOf((n(1090) ?: return p(1092)), g(p(1095).toLong(), p(1096)).toInt()).last())
    }
    t(listOf(p(1099), p(1100)).last())
    return 10
}
val f11: suspend () -> Int = f11@{
    l1101@ for (i1101 in listOf(1, 2)) {
        val r1107 = IntArray(3)
        r1107["${n(1110).let { if (it == null) return@f11 i1101; it + p(1114) }}-${(try { 8 } catch (e: Boom) { t(e.message); 6 })}".length % 3] = run { var r1118 = 0; for (j1118 in 0..1) { if (c(1118)) continue; r1118 += i1101 }; r1118 % 97 }
        t(r1107[0] + r1107[1] * 2 + r1107[2] * 3)
        var b1120 = g(i1101.toLong(), 4).toInt()
    }
    t((n(1126) ?: return@f11 7))
    val o1131 = box(1131)
    o1131.v = (if (c(1132)) p(1133) else throw Boom("x1136"))
    o1131.w[(n(1138) ?: (try { 1 } catch (e: Boom) { t(e.message); p(1141) })) % 3] += V((when (p(1144) % 3) { 0 -> 6; 1 -> 0; else -> return@f11 0 })).plus2((n(1151) ?: p(1152)), (if (c(1153)) p(1154) else 4)).toLong()
    t(o1131.v); t(o1131.w[0] + o1131.w[1] + o1131.w[2])
    val r1156 = IntArray(3)
    r1156[early(g(5, 0)) { x1157 -> f2(x1157, (p(1162) + p(1163) * 2) % 97) } % 3] = stackBuffer<Int, Int>(2) { q1164 -> q1164[0] = V(p(1166)).plus2(p(1167), p(1168)); q1164[q1164.size - 1] = q1164[0] + (if (c(1169)) 6 else throw Boom("x1171")); q1164[0] % 97 }
    t(r1156[0] + r1156[1] * 2 + r1156[2] * 3)
    11
}
suspend fun f12(): Int {
    l1172@ for (i1172 in intArrayOf(3, 4)) {
        intArrayOf(4, 5).forEach { i1179 ->
            if (c(1180)) {
                val a1181 = V(i1172).plus2(p(1184), i1172)
            } else {
                check(c(1186) || c(1187))
            }
            t((try { 2 } catch (e: Boom) { t(e.message); i1179 }))
            t(Pair((if (c(1193)) i1172 else 2), (if (c(1196)) i1179 else break@l1172)).second)
        }
        intArrayOf(4, 5).forEach { i1201 ->
            t(stackBuffer<Int, Int>(2) { q1203 -> q1203[0] = i1201; q1203[q1203.size - 1] = q1203[0] + 6; q1203[0] % 97 })
        }
        var b1206 = stackBuffer<Int, Int>(2) { q1207 -> for (j1207 in 0 until q1207.size) q1207[j1207] = f2(j1207, V(2).plus2(i1172, p(1211))); Pair(2, p(1214)).second + q1207[1] }
    }
    var i1215 = 0
    l1215@ while (i1215++ < 3) {
        l1216@ for (i1216 in 3 downTo 1) {
            t(intArrayOf(f2(i1215, p(1224)), listOf(3, 6).last())[(if (c(1228)) 2 else return i1216) % 2])
            check(c(1233) || c(1234))
            if (c(1234)) {
                val a1235 = stackBuffer<Int, Int>(2) { q1236 -> for (j1236 in 0 until q1236.size) q1236[j1236] = f2(j1236, i1216); 0 + q1236[1] }
                var b1239 = Pair(i1216, i1215).second
            } else {
                val a1243 = run { var r1244 = 0; while (r1244 < 9) { r1244 += 4; if (!c(1244)) break@l1215 }; r1244 }
            }
        }
        intArrayOf(4, 5).forEach { i1249 ->
            if (c(1250)) {
                require(c(1251) || c(1252))
                t((n(1254) ?: break@l1215))
                val r1259 = IntArray(3)
                r1259[chk(c(1260), V(i1249).plus2(p(1263), i1215)) { "m1260" } % 3] += run { var r1265 = 0; for (j1265 in 0..1) { if (c(1265)) r1265++; r1265 += i1215 }; r1265 % 97 }
                t(r1259[0] + r1259[1] * 2 + r1259[2] * 3)
            } else {
                var b1267 = (n(1269) ?: throw Boom("x1272"))
            }
        }
        check(c(1273) || c(1274)) { t(9); 1 }
    }
    require(c(1274) || c(1275))
    t(run { if (c(1276)) return@run stackBuffer<Int, Int>(1) { q1277 -> q1277[0] = 6; q1277[q1277.size - 1] = q1277[0] + 8; q1277[0] % 97 }; V(p(1281)).plus2(3, p(1283)) })
    return 12
}
suspend fun f13(): Int {
    if (c(1284)) {
        var i1285 = 0
        l1285@ while (i1285++ < 3) {
            if (c(1286)) {
                val o1287 = box(1287)
                o1287.v += listOf(p(1289), 8).last()
                o1287.w[f2(0, 4) % 3] += stackBuffer<Int, Int>(2) { q1294 -> for (j1294 in 0 until q1294.size) q1294[j1294] = f2(j1294, i1285); 0 + q1294[1] }.toLong()
                t(o1287.v); t(o1287.w[0] + o1287.w[1] + o1287.w[2])
            } else {
                val a1297 = s(1298)
            }
            l1299@ for (i1299 in 0..g(p(1301), p(1302)) % 3) {
                val a1303 = listOf(Pair(p(1306), 1).second, stackBuffer<Int, Int>(2) { q1308 -> for (j1308 in 0 until q1308.size) q1308[j1308] = f2(j1308, i1285); i1285 + q1308[1] }).last()
            }
        }
        if (c(1311)) {
            l1312@ for (i1312 in 1..3) {
                t(g(stackBuffer<Int, Int>(2) { q1318 -> for (j1318 in 0 until q1318.size) q1318[j1318] = f2(j1318, p(1319)); 5 + q1318[1] }, s(1317)))
                var b1321 = V(2).plus2(p(1324), i1312)
            }
            l1326@ for (i1326 in 0 until 2) {
                check(c(1333) || c(1334)) { t(9); 1 }
                val o1334 = box(1334)
                o1334.v += g(p(1336).toLong(), i1326).toInt()
                o1334.w[chk(c(1338), stackBuffer<Int, Int>(3) { q1339 -> q1339[0] = 6; q1339[q1339.size - 1] = q1339[0] + p(1341); q1339[0] % 97 }) { "m1338" } % 3] += f2(stackBuffer<Int, Int>(3) { q1343 -> q1343[0] = p(1344); q1343[q1343.size - 1] = q1343[0] + 0; q1343[0] % 97 }, s2(8, p(1348))).toLong()
                t(o1334.v); t(o1334.w[0] + o1334.w[1] + o1334.w[2])
                var b1349 = stackBuffer<Int, Int>(2) { q1350 -> for (j1350 in 0 until q1350.size) q1350[j1350] = f2(j1350, p(1351)); 7 + q1350[1] }
            }
            var b1353 = (n(1355) ?: return 1)
        } else {
            var i1360 = 0
            l1360@ while (i1360++ < 2) {
                var b1361 = early((n(1364) ?: return i1360)) { x1362 -> f2(x1362, run { var r1368 = 0; for (j1368 in 0..2) { if (c(1368)) r1368++; r1368 += 0 }; r1368 % 97 }) }
            }
        }
        l1370@ for (i1370 in 0..f2(6, p(1373)) % 3) {
            t((if (c(1375) && listOf(i1370, p(1378)).last() > (n(1379) ?: break@l1370)) early(9) { x1384 -> f2(x1384, p(1386)) } else run { var r1387 = 0; for (j1387 in 0..1) { if (c(1387)) r1387++; r1387 += p(1388) }; r1387 % 97 }))
            check(c(1389) || c(1390)) { t(9); 1 }
            var b1390 = (try { p(1392) } catch (e: Boom) { t(e.message); p(1393) })
        }
    } else {
        var b1394 = chk(c(1395), Pair(p(1397), p(1398)).second) { "m1395" }
    }
    repeat(3) { i1399 ->
        val o1400 = box(1400)
        o1400.v = (if (c(1401)) f2(5, 7) else n(1406).let { if (it == null) return p(1409); it + p(1411) })
        o1400.w[stackBuffer<Int, Int>(2) { q1412 -> for (j1412 in 0 until q1412.size) q1412[j1412] = f2(j1412, (if (c(1413)) p(1414) else i1399)); n(1417).let { if (it == null) throw Boom("x1418"); it + p(1419) } + q1412[1] } % 3] += (p(1421) + i1399 * 2) % 97.toLong()
        t(o1400.v); t(o1400.w[0] + o1400.w[1] + o1400.w[2])
        var b1423 = box(1424).sput(n(1426).let { if (it == null) throw Boom("x1430"); it + 7 }).v
        val a1432 = stackBuffer<Int, Int>(2) { q1433 -> for (j1433 in 0 until q1433.size) q1433[j1433] = f2(j1433, b1423); i1399 + q1433[1] }
    }
    val r1436 = IntArray(3)
    r1436[s2(1, p(1439)) % 3] += Pair(run { var r1441 = 0; while (r1441 < 9) { r1441 += 4; if (!c(1441)) throw Boom("x1444") }; r1441 }, Pair(p(1446), p(1447)).second).second
    t(r1436[0] + r1436[1] * 2 + r1436[2] * 3)
    l1448@ for (i1448 in 3 downTo 1) {
        times(3) { i1451 ->
            val a1452 = Pair((if (c(1454)) p(1455) else return 0), listOf(i1451, p(1461)).last()).second
            val o1462 = box(1462)
            o1462.v = chk(c(1463), intArrayOf(i1451, a1452)[4 % 2]) { "m1463" }
            o1462.w[(try { early(i1451) { x1469 -> f2(x1469, i1451) } } catch (e: Boom) { t(e.message); (a1452 + i1451 * 2) % 97 }) % 3] += g(g(2, p(1478)), intArrayOf(i1448, i1451)[5 % 2]).toLong()
            t(o1462.v); t(o1462.w[0] + o1462.w[1] + o1462.w[2])
        }
    }
    return 13
}
suspend fun f14(): Int {
    val a1483 = n(1484)!!
    repeat(2) { i1485 ->
        l1486@ for (i1486 in 0..f2(p(1488), a1483) % 3) {
            var i1490 = 0
            l1490@ while (i1490++ < 2) {
                val o1491 = box(1491)
                o1491.v += stackBuffer<Int, Int>(2) { q1492 -> for (j1492 in 0 until q1492.size) q1492[j1492] = f2(j1492, V(4).plus2(a1483, i1490)); (if (c(1497)) a1483 else i1485) + q1492[1] }
                o1491.w[n(1500)!! % 3] += (n(1502)!! + Pair(i1486, 6).second * 2) % 97.toLong()
                t(o1491.v); t(o1491.w[0] + o1491.w[1] + o1491.w[2])
            }
            var b1506 = g(i1485, i1486)
        }
        t((n(1512) ?: return p(1514)))
        if (c(1517)) {
            l1518@ for (i1518 in listOf(1, 2)) {
                t(run { var r1527 = 0; while (r1527 < 9) { r1527 += 4; if (!c(1527)) continue@l1518 }; r1527 })
            }
        } else {
            val r1531 = IntArray(3)
            r1531[(when (f2(3, p(1535)) % 3) { 0 -> Pair(i1485, p(1538)).second; 1 -> run { var r1539 = 0; for (j1539 in 0..1) { if (c(1539)) r1539++; r1539 += p(1540) }; r1539 % 97 }; else -> return i1485 }) % 3] = chk(c(1545), run { var r1546 = 0; while (r1546 < 9) { r1546 += 4; if (!c(1546)) return a1483 }; r1546 }) { "m1545" }
            t(r1531[0] + r1531[1] * 2 + r1531[2] * 3)
        }
    }
    t(g(stackBuffer<Int, Int>(2) { q1552 -> for (j1552 in 0 until q1552.size) q1552[j1552] = f2(j1552, p(1553)); 4 + q1552[1] }, s(1551)))
    t(g(9.toLong(), p(1558)).toInt())
    return 14
}
val f15: suspend () -> Int = f15@{
    times(2) { i1559 ->
        if (c(1560)) {
            l1561@ for (i1561 in 0 until 2) {
                var b1565 = box(1566).put(i1561, i1561).v
            }
            val a1569 = run { if (c(1570)) return@run listOf(9, 8).last(); n(1574)!! }
        } else {
            if (c(1575)) {
                val o1576 = box(1576)
                o1576.v = stackBuffer<Int, Int>(2) { q1577 -> for (j1577 in 0 until q1577.size) q1577[j1577] = f2(j1577, 3); p(1579) + q1577[1] }
                o1576.w[(if (c(1580) && 1 > (n(1582) ?: return@f15 i1559)) p(1586) else p(1587)) % 3] += (p(1589) + 2 * 2) % 97.toLong()
                t(o1576.v); t(o1576.w[0] + o1576.w[1] + o1576.w[2])
                val o1591 = box(1591)
                o1591.v += (try { Pair(i1559, i1559).second } catch (e: Boom) { t(e.message); early(p(1597)) { x1596 -> f2(x1596, i1559) } })
                o1591.w[(n(1600) ?: return@f15 p(1602)) % 3] += stackBuffer<Int, Int>(1) { q1604 -> q1604[0] = i1559; q1604[q1604.size - 1] = q1604[0] + p(1606); q1604[0] % 97 }.toLong()
                t(o1591.v); t(o1591.w[0] + o1591.w[1] + o1591.w[2])
            } else {
                var b1607 = intArrayOf((try { p(1610) } catch (e: Boom) { t(e.message); p(1611) }), (n(1613) ?: throw Boom("x1616")))[box(1617).put(6, p(1619)).v % 2]
            }
        }
    }
    try {
        if (c(1621)) {
            t(run { if (c(1623)) return@run p(1624); 1 })
            var b1626 = Pair(run { var r1628 = 0; for (j1628 in 0..2) { if (c(1628)) continue; r1628 += p(1629) }; r1628 % 97 }, stackBuffer<Int, Int>(1) { q1630 -> q1630[0] = p(1631); q1630[q1630.size - 1] = q1630[0] + p(1632); q1630[0] % 97 }).second
        } else {
            t(box(1634).sput((if (c(1635)) 1 else 6)).v)
        }
        try {
            times(2) { i1639 ->
                val a1640 = (n(1642) ?: throw Boom("x1645"))
            }
        } catch (e: Boom) { t(e.message) } finally { t("f1638") }
    } catch (e: Boom) { t(e.message) }
    val a1646 = s(1647)
    l1648@ for (i1648 in intArrayOf(3, 4)) {
        val a1650 = (try { p(1652) } catch (e: Boom) { t(e.message); i1648 })
        var b1654 = chk(c(1655), stackBuffer<Int, Int>(2) { q1656 -> for (j1656 in 0 until q1656.size) q1656[j1656] = f2(j1656, a1646); a1650 + q1656[1] }) { "m1655" }
        val o1659 = box(1659)
        o1659.v = intArrayOf(i1648, a1646)[p(1663) % 2]
        o1659.w[(n(1665) ?: f3(b1654, b1654++, a1650)) % 3] += stackBuffer<Int, Int>(3) { q1668 -> q1668[0] = f3(i1648, i1648, p(1672)); q1668[q1668.size - 1] = q1668[0] + f3(p(1674), a1650, b1654); q1668[0] % 97 }.toLong()
        t(o1659.v); t(o1659.w[0] + o1659.w[1] + o1659.w[2])
    }
    15
}
suspend fun f16(): Int {
    t(Pair(5, p(1680)).second)
    if (c(1681)) {
        l1682@ for (i1682 in 0..stackBuffer<Int, Int>(2) { q1683 -> for (j1683 in 0 until q1683.size) q1683[j1683] = f2(j1683, 7); p(1685) + q1683[1] } % 3) {
            t((i1682 + p(1689) * 2) % 97)
        }
        l1690@ for (i1690 in 0 until 2) {
            times(3) { i1694 ->
                var b1695 = V(p(1697)).plus2(p(1698), i1694)
            }
        }
    } else {
        l1700@ for (i1700 in 1..2) {
            l1705@ for (i1705 in 0 until 2) {
                var b1708 = intArrayOf((if (c(1710)) 1 else 3), stackBuffer<Int, Int>(2) { q1713 -> for (j1713 in 0 until q1713.size) q1713[j1713] = f2(j1713, i1700); p(1715) + q1713[1] })[run { if (c(1716)) return@run p(1717); p(1718) } % 2]
                t(stackBuffer<Int, Int>(2) { q1720 -> for (j1720 in 0 until q1720.size) q1720[j1720] = f2(j1720, p(1721)); i1705 + q1720[1] })
            }
            t((when (2 % 3) { 0 -> p(1726); 1 -> i1700; else -> throw Boom("x1730") }))
        }
    }
    val o1731 = box(1731)
    o1731.v += g(9.toLong(), p(1734)).toInt()
    o1731.w[g(g(p(1737), p(1738)), g(p(1740), s(1739))) % 3] += box(1741).sput(Pair(p(1743), 0).second).v.toLong()
    t(o1731.v); t(o1731.w[0] + o1731.w[1] + o1731.w[2])
    val o1745 = box(1745)
    o1745.v += "${(if (c(1747)) p(1748) else 8)}-${(if (c(1750) && 3 > (n(1752) ?: throw Boom("x1756"))) p(1757) else p(1758))}".length
    o1745.w[intArrayOf((if (c(1760)) 5 else return p(1763)), s(1765))[stackBuffer<Int, Int>(2) { q1766 -> q1766[0] = 2; q1766[q1766.size - 1] = q1766[0] + 1; q1766[0] % 97 } % 2] % 3] += n(1769)!!.toLong()
    t(o1745.v); t(o1745.w[0] + o1745.w[1] + o1745.w[2])
    return 16
}
suspend fun f17(): Int {
    t(f3(7, 4, 6))
    intArrayOf(4, 5).forEach { i1775 ->
        l1776@ for (i1776 in intArrayOf(3, 4)) {
            val o1782 = box(1782)
            o1782.v += (when (g(p(1785).toLong(), 8).toInt() % 3) { 0 -> box(1787).put(1, i1775).v; 1 -> stackBuffer<Int, Int>(2) { q1790 -> for (j1790 in 0 until q1790.size) q1790[j1790] = f2(j1790, 8); 8 + q1790[1] }; else -> continue@l1776 })
            o1782.w[listOf(p(1798), i1776).last() % 3] += stackBuffer<Int, Int>(1) { q1800 -> q1800[0] = i1776; q1800[q1800.size - 1] = q1800[0] + i1775; q1800[0] % 97 }.toLong()
            t(o1782.v); t(o1782.w[0] + o1782.w[1] + o1782.w[2])
            l1803@ for (i1803 in intArrayOf(3, 4)) {
                require(c(1808) || c(1809)) { t(9); 1 }
                val o1809 = box(1809)
                o1809.v += box(1810).put((if (c(1811)) p(1812) else 8), g(p(1815).toLong(), i1803).toInt()).v
                o1809.w[run { var r1817 = 0; while (r1817 < 9) { r1817 += 4; if (!c(1817)) break@l1776 }; r1817 } % 3] += f3(i1776, i1776, i1775).toLong()
                t(o1809.v); t(o1809.w[0] + o1809.w[1] + o1809.w[2])
            }
        }
        require(c(1825) || c(1826)) { t(9); 1 }
        val r1826 = IntArray(3)
        r1826[run { var r1827 = 0; for (j1827 in 0..1) { if (c(1827)) break; r1827 += listOf(p(1829), 1).last() }; r1827 % 97 } % 3] = (n(1832) ?: stackBuffer<Int, Int>(2) { q1833 -> for (j1833 in 0 until q1833.size) q1833[j1833] = f2(j1833, p(1834)); p(1835) + q1833[1] })
        t(r1826[0] + r1826[1] * 2 + r1826[2] * 3)
    }
    try {
        l1837@ for (i1837 in intArrayOf(3, 4)) {
            l1841@ for (i1841 in intArrayOf(3, 4)) {
                val r1846 = IntArray(3)
                r1846[((i1841 + i1841 * 2) % 97 + early(i1841) { x1851 -> f2(x1851, p(1853)) } * 2) % 97 % 3] += (stackBuffer<Int, Int>(2) { q1855 -> for (j1855 in 0 until q1855.size) q1855[j1855] = f2(j1855, i1837); p(1857) + q1855[1] } + early(i1841) { x1858 -> f2(x1858, 4) } * 2) % 97
                t(r1846[0] + r1846[1] * 2 + r1846[2] * 3)
                t((if (c(1862)) (if (c(1863)) p(1864) else 9) else Pair(i1837, 1).second))
            }
            if (c(1869)) {
                val o1870 = box(1870)
                o1870.v = (n(1872) ?: return 3)
                o1870.w[n(1877).let { if (it == null) return 2; it + 2 } % 3] += early(run { var r1884 = 0; for (j1884 in 0..2) { if (c(1884)) continue; r1884 += 1 }; r1884 % 97 }) { x1883 -> f2(x1883, Pair(i1837, 0).second) }.toLong()
                t(o1870.v); t(o1870.w[0] + o1870.w[1] + o1870.w[2])
                val a1889 = (n(1891) ?: (n(1893) ?: 5))
                val r1895 = IntArray(3)
                r1895[(if (c(1896)) (n(1898) ?: return p(1900)) else n(1903).let { if (it == null) break@l1837; it + a1889 }) % 3] += run { var r1908 = 0; while (r1908 < 9) { r1908 += 4; if (!c(1908)) throw Boom("x1911") }; r1908 }
                t(r1895[0] + r1895[1] * 2 + r1895[2] * 3)
            } else {
                var b1912 = ((when (i1837 % 3) { 0 -> 1; 1 -> i1837; else -> return p(1919) }) + chk(c(1921), p(1922)) { "m1921" } * 2) % 97
            }
        }
        l1923@ for (i1923 in intArrayOf(3, 4)) {
            val a1926 = f2(n(1929).let { if (it == null) throw Boom("x1932"); it + p(1933) }, stackBuffer<Int, Int>(2) { q1934 -> for (j1934 in 0 until q1934.size) q1934[j1934] = f2(j1934, i1923); 2 + q1934[1] })
            l1937@ for (i1937 in 3 downTo 1) {
                t((n(1944) ?: continue@l1937))
                check(c(1948) || c(1949))
            }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f1836") }
    require(c(1949) || c(1950)) { t(9); 1 }
    pause()
    return 17
}
suspend fun f18(): Int {
    check(c(1950) || c(1951))
    var b1951 = (sn(1954) ?: g(3, p(1957)))
    b1951 += (n(1960) ?: p(1962))
    l1963@ for (i1963 in listOf(1, 2)) {
        t(f2(g(p(1970), p(1971)), Pair(i1963, 8).second))
        t(run { var r1976 = 0; while (r1976 < 9) { r1976 += 4; if (!c(1976)) continue@l1963 }; r1976 })
    }
    return 18
}
val f19: suspend () -> Int = f19@{
    try {
        var b1981 = s2(5, p(1984))
        check(c(1985) || c(1986))
    } catch (e: Boom) { t(e.message) }
    val a1986 = run { var r1987 = 0; while (r1987 < 9) { r1987 += 4; if (!c(1987)) return@f19 p(1991) }; r1987 }
    var b1992 = s2(V(5).plus2(p(1996), p(1997)), listOf(a1986, p(2000)).last())
    require(c(2001) || c(2002)) { t(9); 1 }
    19
}
suspend fun f20(): Int {
    val r2002 = IntArray(3)
    r2002[stackBuffer<Int, Int>(3) { q2003 -> q2003[0] = p(2004); q2003[q2003.size - 1] = q2003[0] + p(2005); q2003[0] % 97 } % 3] = (n(2007) ?: return p(2009))
    t(r2002[0] + r2002[1] * 2 + r2002[2] * 3)
    val a2012 = stackBuffer<Int, Int>(3) { q2013 -> q2013[0] = 4; q2013[q2013.size - 1] = q2013[0] + 3; q2013[0] % 97 }
    val o2016 = box(2016)
    o2016.v += chk(c(2017), (sn(2020) ?: return p(2021))) { "m2017" }
    o2016.w[(n(2025) ?: a2012) % 3] += run { if (c(2028)) return@run (n(2030) ?: throw Boom("x2034")); (n(2036) ?: return a2012) }.toLong()
    t(o2016.v); t(o2016.w[0] + o2016.w[1] + o2016.w[2])
    if (c(2041)) {
        if (c(2042)) {
            var b2043 = box(2044).put(0, 4).v
        } else {
            l2047@ for (i2047 in listOf(1, 2)) {
                t(g(4, 4))
                val a2061 = (early(a2012) { x2063 -> f2(x2063, a2012) } + run { var r2066 = 0; for (j2066 in 0..1) { if (c(2066)) continue; r2066 += i2047 }; r2066 % 97 } * 2) % 97
            }
        }
        val r2068 = IntArray(3)
        r2068[Pair(7, p(2071)).second % 3] = f3(stackBuffer<Int, Int>(2) { q2073 -> q2073[0] = p(2074); q2073[q2073.size - 1] = q2073[0] + 7; q2073[0] % 97 }, n(2076)!!, stackBuffer<Int, Int>(3) { q2077 -> q2077[0] = p(2078); q2077[q2077.size - 1] = q2077[0] + 5; q2077[0] % 97 })
        t(r2068[0] + r2068[1] * 2 + r2068[2] * 3)
        if (c(2080)) {
            val a2081 = run { var r2082 = 0; while (r2082 < 9) { r2082 += 4; if (!c(2082)) return a2012 }; r2082 }
            var b2087 = run { if (c(2088)) return@run p(2089); a2012 }
            try {
                val a2092 = n(2093)!!
                b2087 = run { if (c(2095)) return@run a2012; b2087 }
                require(c(2098) || c(2099)) { t(9); 1 }
            } catch (e: Boom) { t(e.message) }
        } else {
            try {
                t(box(2101).sput(a2012).v)
            } catch (e: Boom) { t(e.message) } finally { t("f2099") }
        }
    } else {
        var i2103 = 0
        l2103@ while (i2103++ < 3) {
            try {
                val a2105 = chk(c(2106), intArrayOf(6, i2103)[p(2110) % 2]) { "m2106" }
                t(Pair(f3(p(2114), a2105, i2103), run { var r2117 = 0; while (r2117 < 9) { r2117 += 4; if (!c(2117)) throw Boom("x2120") }; r2117 }).second)
                check(c(2121) || c(2122))
            } catch (e: Boom) { t(e.message) }
        }
    }
    return 20
}
suspend fun f21(): Int {
    var b2122 = box(2123).put(8, p(2125)).v
    l2126@ for (i2126 in intArrayOf(3, 4)) {
        b2122 += stackBuffer<Int, Int>(3) { q2131 -> q2131[0] = stackBuffer<Int, Int>(3) { q2132 -> q2132[0] = 9; q2132[q2132.size - 1] = q2132[0] + b2122; q2132[0] % 97 }; q2131[q2131.size - 1] = q2131[0] + f2(b2122, p(2137)); q2131[0] % 97 }
        l2138@ for (i2138 in 1..2) {
            if (c(2142)) {
                val o2143 = box(2143)
                o2143.v = (n(2145) ?: continue@l2126)
                o2143.w[(try { run { if (c(2151)) return@run b2122; b2122 } } catch (e: Boom) { t(e.message); intArrayOf(i2138, 5)[p(2157) % 2] }) % 3] += stackBuffer<Int, Int>(2) { q2158 -> q2158[0] = f3(i2138, i2126, b2122); q2158[q2158.size - 1] = q2158[0] + box(2163).put(b2122, 4).v; q2158[0] % 97 }.toLong()
                t(o2143.v); t(o2143.w[0] + o2143.w[1] + o2143.w[2])
            } else {
                check(c(2166) || c(2167)) { t(9); 1 }
            }
            l2167@ for (i2167 in 0 until 2) {
                val r2171 = IntArray(3)
                r2171[g(V(p(2174)).plus2(i2138, 3), box(2177).put(3, i2126).v) % 3] = f3(f2(b2122, run { b2122 = i2126; b2122 + 1 }), f3(i2126, p(2185), 2), listOf(i2126, 6).last())
                t(r2171[0] + r2171[1] * 2 + r2171[2] * 3)
                val r2190 = IntArray(3)
                r2190[(n(2192) ?: return i2138) % 3] += ((i2126 + 2 * 2) % 97 + f2(b2122, run { b2122 = b2122; b2122 + 1 }) * 2) % 97
                t(r2190[0] + r2190[1] * 2 + r2190[2] * 3)
                require(c(2203) || c(2204)) { t(9); 1 }
            }
            l2204@ for (i2204 in 0..stackBuffer<Int, Int>(2) { q2205 -> for (j2205 in 0 until q2205.size) q2205[j2205] = f2(j2205, b2122); p(2207) + q2205[1] } % 3) {
                val a2208 = (when (run { var r2210 = 0; while (r2210 < 9) { r2210 += 4; if (!c(2210)) return b2122 }; r2210 } % 3) { 0 -> listOf(i2204, 4).last(); 1 -> f2(b2122, run { b2122 = i2126; b2122 + 1 }); else -> return i2126 })
                val a2223 = (if (c(2224)) i2138 else p(2226))
            }
        }
    }
    if (c(2227)) {
        b2122 += run { var r2229 = 0; while (r2229 < 9) { r2229 += 4; if (!c(2229)) return 8 }; r2229 }
        val a2233 = listOf(early(5) { x2235 -> f2(x2235, p(2237)) }, stackBuffer<Int, Int>(2) { q2238 -> for (j2238 in 0 until q2238.size) q2238[j2238] = f2(j2238, 1); p(2240) + q2238[1] }).last()
        var b2241 = Pair(4, b2122).second
    } else {
        l2245@ for (i2245 in 1..3) {
            intArrayOf(4, 5).forEach { i2249 ->
                val o2250 = box(2250)
                o2250.v += early(7) { x2251 -> f2(x2251, p(2253)) }
                o2250.w[stackBuffer<Int, Int>(2) { q2254 -> for (j2254 in 0 until q2254.size) q2254[j2254] = f2(j2254, i2249); p(2256) + q2254[1] } % 3] += intArrayOf((n(2259) ?: continue@l2245), stackBuffer<Int, Int>(2) { q2263 -> q2263[0] = i2249; q2263[q2263.size - 1] = q2263[0] + i2245; q2263[0] % 97 })[run { if (c(2266)) return@run b2122; b2122 } % 2].toLong()
                t(o2250.v); t(o2250.w[0] + o2250.w[1] + o2250.w[2])
            }
            l2269@ for (i2269 in intArrayOf(3, 4)) {
                var b2273 = (n(2275) ?: break@l2269)
                val a2281 = s2(n(2283)!!, box(2284).put(b2273, i2269).v)
                val a2287 = chk(c(2288), b2122) { "m2288" }
            }
            b2122 += (n(2292) ?: continue@l2245)
        }
    }
    var i2298 = 0
    l2298@ while (i2298++ < 2) {
        val a2299 = (n(2301) ?: stackBuffer<Int, Int>(2) { q2303 -> q2303[0] = 1; q2303[q2303.size - 1] = q2303[0] + 0; q2303[0] % 97 })
    }
    return 21
}
suspend fun f22(): Int {
    val a2306 = stackBuffer<Int, Int>(2) { q2307 -> for (j2307 in 0 until q2307.size) q2307[j2307] = f2(j2307, run { var r2308 = 0; while (r2308 < 9) { r2308 += 4; if (!c(2308)) throw Boom("x2309") }; r2308 }); run { var r2310 = 0; for (j2310 in 0..1) { if (c(2310)) r2310++; r2310 += 7 }; r2310 % 97 } + q2307[1] }
    var b2312 = (if (c(2313)) listOf(a2306, 8).last() else (when (a2306 % 3) { 0 -> 9; 1 -> p(2320); else -> throw Boom("x2323") }))
    require(c(2324) || c(2325))
    t(g(p(2327), 0))
    return 22
}
val f23: suspend () -> Int = f23@{
    t(Pair(early(7) { x2331 -> f2(x2331, 3) }, g(p(2335), p(2336))).second)
    l2337@ for (i2337 in 1..3) {
        t(intArrayOf(i2337, i2337)[4 % 2])
        l2346@ for (i2346 in intArrayOf(3, 4)) {
            t((n(2352) ?: break@l2346))
            try {
                val a2357 = "${box(2359).put(i2337, p(2361)).v}-${f3(p(2363), 2, 3)}".length
                val r2366 = IntArray(3)
                r2366[g(p(2368), p(2369)) % 3] += g(i2346, 1)
                t(r2366[0] + r2366[1] * 2 + r2366[2] * 3)
                var b2373 = box(2374).put((8 + a2357 * 2) % 97, n(2378)!!).v
            } catch (e: Boom) { t(e.message) } finally { t("f2356") }
        }
    }
    var i2379 = 0
    l2379@ while (i2379++ < 3) {
        val o2380 = box(2380)
        o2380.v = V(2).plus2(i2379, 8)
        o2380.w[f3(i2379, 2, i2379) % 3] += (try { n(2391).let { if (it == null) throw Boom("x2394"); it + i2379 } } catch (e: Boom) { t(e.message); (when (i2379 % 3) { 0 -> p(2398); 1 -> i2379; else -> continue@l2379 }) }).toLong()
        t(o2380.v); t(o2380.w[0] + o2380.w[1] + o2380.w[2])
        t(early(f3(2, i2379, p(2408))) { x2404 -> f2(x2404, f2(i2379, 3)) })
        val r2412 = IntArray(3)
        r2412[n(2414).let { if (it == null) break@l2379; it + i2379 } % 3] = (try { chk(c(2420), 7) { "m2420" } } catch (e: Boom) { t(e.message); (n(2423) ?: i2379) })
        t(r2412[0] + r2412[1] * 2 + r2412[2] * 3)
    }
    check(c(2425) || c(2426)) { t(9); 1 }
    23
}
suspend fun f24(): Int {
    check(c(2426) || c(2427))
    var b2427 = (if (c(2428) && "${p(2430)}-${p(2431)}".length > (sn(2433) ?: return p(2434))) n(2439).let { if (it == null) throw Boom("x2443"); it + 3 } else V(p(2446)).plus2(1, p(2448)))
    val a2449 = chk(c(2450), intArrayOf(p(2452), b2427)[p(2454) % 2]) { "m2450" }
    t(n(2456)!!)
    return 24
}
suspend fun f25(): Int {
    times(3) { i2457 ->
        l2458@ for (i2458 in intArrayOf(3, 4)) {
            val a2464 = stackBuffer<Int, Int>(3) { q2465 -> q2465[0] = p(2466); q2465[q2465.size - 1] = q2465[0] + i2458; q2465[0] % 97 }
        }
    }
    if (c(2468)) {
        if (c(2469)) {
            l2470@ for (i2470 in 1..2) {
                val r2474 = IntArray(3)
                r2474[(n(2476) ?: (p(2479) + i2470 * 2) % 97) % 3] = (n(2482) ?: continue@l2470)
                t(r2474[0] + r2474[1] * 2 + r2474[2] * 3)
                var b2487 = (if (c(2488) && box(2489).sput(5).v > (n(2491) ?: throw Boom("x2495"))) s2(i2470, 3) else stackBuffer<Int, Int>(1) { q2500 -> q2500[0] = p(2501); q2500[q2500.size - 1] = q2500[0] + 5; q2500[0] % 97 })
                val o2503 = box(2503)
                o2503.v = box(2504).sput(f2(b2487, run { b2487 = b2487; b2487 + 1 })).v
                o2503.w[(sn(2509) ?: return b2487) % 3] += g(run { var r2515 = 0; for (j2515 in 0..1) { if (c(2515)) continue; r2515 += p(2516) }; r2515 % 97 }, f2(b2487, 5)).toLong()
                t(o2503.v); t(o2503.w[0] + o2503.w[1] + o2503.w[2])
            }
        } else {
            if (c(2520)) {
                t((if (c(2522)) f2(p(2524), p(2525)) else V(p(2527)).plus2(4, 8)))
                val o2530 = box(2530)
                o2530.v = (n(2532) ?: throw Boom("x2536"))
                o2530.w[(n(2539) ?: return 6) % 3] += (n(2545) ?: return p(2550)).toLong()
                t(o2530.v); t(o2530.w[0] + o2530.w[1] + o2530.w[2])
            } else {
                val o2551 = box(2551)
                o2551.v = s2(listOf(2, p(2555)).last(), s2(6, 9))
                o2551.w[stackBuffer<Int, Int>(2) { q2559 -> for (j2559 in 0 until q2559.size) q2559[j2559] = f2(j2559, p(2560)); p(2561) + q2559[1] } % 3] += early(intArrayOf(6, p(2565))[9 % 2]) { x2562 -> f2(x2562, chk(c(2567), 6) { "m2567" }) }.toLong()
                t(o2551.v); t(o2551.w[0] + o2551.w[1] + o2551.w[2])
            }
        }
        val a2569 = run { var r2570 = 0; for (j2570 in 0..2) { if (c(2570)) continue; r2570 += 5 }; r2570 % 97 }
        try {
            t(run { var r2574 = 0; while (r2574 < 9) { r2574 += 4; if (!c(2574)) return a2569 }; r2574 })
            l2579@ for (i2579 in 0..chk(c(2580), p(2581)) { "m2580" } % 3) {
                check(c(2582) || c(2583)) { t(9); 1 }
                var b2583 = stackBuffer<Int, Int>(2) { q2584 -> q2584[0] = listOf(9, i2579).last(); q2584[q2584.size - 1] = q2584[0] + (n(2589) ?: throw Boom("x2590")); q2584[0] % 97 }
            }
        } catch (e: Boom) { t(e.message) } finally { t("f2572") }
    } else {
        require(c(2591) || c(2592))
    }
    if (c(2592)) {
        var b2593 = s2(4, p(2596))
        require(c(2597) || c(2598)) { t(9); 1 }
        intArrayOf(4, 5).forEach { i2598 ->
            try {
                check(c(2600) || c(2601)) { t(9); 1 }
            } catch (e: Boom) { t(e.message) }
            val r2601 = IntArray(3)
            r2601[(n(2603) ?: return i2598) % 3] += f2(b2593, run { b2593 = f3(b2593, b2593++, p(2609)); b2593 + 1 })
            t(r2601[0] + r2601[1] * 2 + r2601[2] * 3)
        }
    } else {
        try {
            require(c(2611) || c(2612)) { t(9); 1 }
        } catch (e: Boom) { t(e.message) } finally { t("f2610") }
    }
    if (c(2612)) {
        l2613@ for (i2613 in 3 downTo 1) {
            t(run { var r2618 = 0; for (j2618 in 0..2) { if (c(2618)) continue; r2618 += p(2619) }; r2618 % 97 })
        }
        if (c(2620)) {
            l2621@ for (i2621 in 1..3) {
                val r2624 = IntArray(3)
                r2624[(if (c(2625)) run { var r2626 = 0; while (r2626 < 9) { r2626 += 4; if (!c(2626)) return 5 }; r2626 } else return 1) % 3] = box(2634).put(Pair(p(2636), p(2637)).second, V(3).plus2(6, 1)).v
                t(r2624[0] + r2624[1] * 2 + r2624[2] * 3)
                val a2642 = stackBuffer<Int, Int>(2) { q2643 -> for (j2643 in 0 until q2643.size) q2643[j2643] = f2(j2643, run { if (c(2644)) return@run i2621; 1 }); (try { i2621 } catch (e: Boom) { t(e.message); p(2649) }) + q2643[1] }
                var b2650 = stackBuffer<Int, Int>(2) { q2651 -> for (j2651 in 0 until q2651.size) q2651[j2651] = f2(j2651, (n(2653) ?: throw Boom("x2654"))); g(5.toLong(), i2621).toInt() + q2651[1] }
            }
            val a2658 = listOf(p(2660), p(2661)).last()
        } else {
            val r2662 = IntArray(3)
            r2662[(if (c(2663)) p(2664) else throw Boom("x2667")) % 3] = n(2668)!!
            t(r2662[0] + r2662[1] * 2 + r2662[2] * 3)
        }
    } else {
        if (c(2669)) {
            if (c(2670)) {
                val r2671 = IntArray(3)
                r2671[intArrayOf(run { if (c(2673)) return@run 3; p(2675) }, (n(2677) ?: p(2679)))[(n(2681) ?: return p(2683)) % 2] % 3] = g(f3(8, 9, p(2690)), s(2686))
                t(r2671[0] + r2671[1] * 2 + r2671[2] * 3)
            } else {
                t((n(2693) ?: throw Boom("x2697")))
            }
        } else {
            val a2699 = stackBuffer<Int, Int>(2) { q2700 -> q2700[0] = (if (c(2701) && p(2702) > (n(2703) ?: throw Boom("x2704"))) p(2705) else 7); q2700[q2700.size - 1] = q2700[0] + (when (p(2708) % 3) { 0 -> p(2709); 1 -> 8; else -> throw Boom("x2711") }); q2700[0] % 97 }
        }
    }
    return 25
}
suspend fun f26(): Int {
    try {
        var i2713 = 0
        l2713@ while (i2713++ < 2) {
            val r2714 = IntArray(3)
            r2714[(if (c(2715) && 4 > (n(2717) ?: break@l2713)) i2713 else i2713) % 3] += run { var r2723 = 0; while (r2723 < 9) { r2723 += 4; if (!c(2723)) return p(2725) }; r2723 }
            t(r2714[0] + r2714[1] * 2 + r2714[2] * 3)
            try {
                val a2728 = stackBuffer<Int, Int>(3) { q2729 -> q2729[0] = (n(2731) ?: 2); q2729[q2729.size - 1] = q2729[0] + "${p(2734)}-${p(2735)}".length; q2729[0] % 97 }
            } catch (e: Boom) { t(e.message) } finally { t("f2727") }
            t((if (c(2737) && i2713 > (n(2739) ?: break@l2713)) 3 else 2))
        }
    } catch (e: Boom) { t(e.message) }
    l2745@ for (i2745 in 1..2) {
        try {
            var i2748 = 0
            l2748@ while (i2748++ < 2) {
                val a2749 = "${i2745}-${i2745}".length
                val r2753 = IntArray(3)
                r2753[(n(2755) ?: return 4) % 3] = (n(2761) ?: return i2748)
                t(r2753[0] + r2753[1] * 2 + r2753[2] * 3)
            }
        } catch (e: Boom) { t(e.message) } finally { t("f2747") }
    }
    t((try { p(2767) } catch (e: Boom) { t(e.message); 9 }))
    t(stackBuffer<Int, Int>(2) { q2770 -> for (j2770 in 0 until q2770.size) q2770[j2770] = f2(j2770, 6); 2 + q2770[1] })
    return 26
}
val f27: suspend () -> Int = f27@{
    val a2773 = (if (c(2774)) listOf(p(2776), 3).last() else V(5).plus2(8, p(2781)))
    if (c(2782)) {
        require(c(2783) || c(2784))
        l2784@ for (i2784 in 3 downTo 1) {
            var b2789 = g(V(a2773).plus2(a2773, p(2794)), early(7) { x2795 -> f2(x2795, i2784) })
        }
        val o2798 = box(2798)
        o2798.v = n(2799)!!
        o2798.w[chk(c(2800), s(2801)) { "m2800" } % 3] += (if (c(2802)) intArrayOf(2, p(2805))[p(2806) % 2] else run { var r2807 = 0; while (r2807 < 9) { r2807 += 4; if (!c(2807)) throw Boom("x2810") }; r2807 }).toLong()
        t(o2798.v); t(o2798.w[0] + o2798.w[1] + o2798.w[2])
    } else {
        l2811@ for (i2811 in 3 downTo 1) {
            require(c(2815) || c(2816))
            l2816@ for (i2816 in listOf(1, 2)) {
                val r2820 = IntArray(3)
                r2820[(if (c(2821) && (if (c(2822)) a2773 else i2816) > (n(2825) ?: return@f27 i2816)) (n(2831) ?: return@f27 i2816) else (a2773 + i2811 * 2) % 97) % 3] = f3((n(2840) ?: continue@l2811), listOf(i2816, i2816).last(), (if (c(2847)) a2773 else continue@l2811))
                t(r2820[0] + r2820[1] * 2 + r2820[2] * 3)
                t((a2773 + i2816 * 2) % 97)
                val r2856 = IntArray(3)
                r2856[box(2857).put(a2773, i2816).v % 3] = chk(c(2860), i2811) { "m2860" }
                t(r2856[0] + r2856[1] * 2 + r2856[2] * 3)
            }
            l2862@ for (i2862 in 0 until 2) {
                require(c(2866) || c(2867)) { t(9); 1 }
            }
        }
    }
    val a2867 = s(2868)
    check(c(2869) || c(2870))
    27
}
suspend fun f28(): Int {
    l2870@ for (i2870 in 2 downTo 1) {
        if (c(2873)) {
            t(stackBuffer<Int, Int>(2) { q2875 -> q2875[0] = p(2876); q2875[q2875.size - 1] = q2875[0] + p(2877); q2875[0] % 97 })
        } else {
            if (c(2878)) {
                var b2879 = (try { chk(c(2881), p(2882)) { "m2881" } } catch (e: Boom) { t(e.message); run { if (c(2883)) return@run p(2884); p(2885) } })
                val a2886 = (when (b2879 % 3) { 0 -> p(2889); 1 -> i2870; else -> throw Boom("x2893") })
            } else {
                val o2894 = box(2894)
                o2894.v = (n(2896) ?: (when (3 % 3) { 0 -> p(2899); 1 -> p(2900); else -> throw Boom("x2903") }))
                o2894.w[(if (c(2904)) 6 else return i2870) % 3] += stackBuffer<Int, Int>(2) { q2909 -> q2909[0] = i2870; q2909[q2909.size - 1] = q2909[0] + i2870; q2909[0] % 97 }.toLong()
                t(o2894.v); t(o2894.w[0] + o2894.w[1] + o2894.w[2])
            }
        }
        val o2912 = box(2912)
        o2912.v = run { if (c(2913)) return@run (n(2915) ?: break@l2870); g(8.toLong(), p(2921)).toInt() }
        o2912.w[f3((p(2924) + i2870 * 2) % 97, early(i2870) { x2926 -> f2(x2926, i2870) }, listOf(p(2930), i2870).last()) % 3] += stackBuffer<Int, Int>(3) { q2932 -> q2932[0] = (if (c(2933)) p(2934) else 1); q2932[q2932.size - 1] = q2932[0] + "${i2870}-${i2870}".length; q2932[0] % 97 }.toLong()
        t(o2912.v); t(o2912.w[0] + o2912.w[1] + o2912.w[2])
    }
    try {
        if (c(2940)) {
            times(3) { i2941 ->
                var b2942 = box(2943).put(7, i2941).v
            }
            l2946@ for (i2946 in 0 until 2) {
                val r2953 = IntArray(3)
                r2953[g(g(8, i2946).toLong(), stackBuffer<Int, Int>(2) { q2958 -> for (j2958 in 0 until q2958.size) q2958[j2958] = f2(j2958, p(2959)); p(2960) + q2958[1] }).toInt() % 3] += (try { early(i2946) { x2962 -> f2(x2962, i2946) } } catch (e: Boom) { t(e.message); V(i2946).plus2(7, 4) })
                t(r2953[0] + r2953[1] * 2 + r2953[2] * 3)
                var b2969 = run { var r2970 = 0; for (j2970 in 0..2) { if (c(2970)) continue; r2970 += i2946 }; r2970 % 97 }
            }
            val r2972 = IntArray(3)
            r2972[box(2973).sput(s(2974)).v % 3] += stackBuffer<Int, Int>(2) { q2975 -> for (j2975 in 0 until q2975.size) q2975[j2975] = f2(j2975, 7); 5 + q2975[1] }
            t(r2972[0] + r2972[1] * 2 + r2972[2] * 3)
        } else {
            l2978@ for (i2978 in intArrayOf(3, 4)) {
                var b2980 = n(2981)!!
                b2980 = (if (c(2983)) run { if (c(2984)) return@run i2978; p(2986) } else g(p(2988), p(2989)))
            }
        }
        val o2990 = box(2990)
        o2990.v += intArrayOf(p(2992), 5)[p(2994) % 2]
        o2990.w["${7}-${1}".length % 3] += early(run { var r2999 = 0; for (j2999 in 0..1) { if (c(2999)) break; r2999 += 2 }; r2999 % 97 }) { x2998 -> f2(x2998, s2(1, p(3003))) }.toLong()
        t(o2990.v); t(o2990.w[0] + o2990.w[1] + o2990.w[2])
        val r3004 = IntArray(3)
        r3004[early(p(3006)) { x3005 -> f2(x3005, 9) } % 3] = (sn(3010) ?: throw Boom("x3013"))
        t(r3004[0] + r3004[1] * 2 + r3004[2] * 3)
    } catch (e: Boom) { t(e.message) }
    intArrayOf(4, 5).forEach { i3015 ->
        t(run { var r3017 = 0; for (j3017 in 0..2) { if (c(3017)) r3017++; r3017 += run { var r3018 = 0; while (r3018 < 9) { r3018 += 4; if (!c(3018)) throw Boom("x3021") }; r3018 } }; r3017 % 97 })
        t(n(3023)!!)
    }
    if (c(3024)) {
        l3025@ for (i3025 in 0 until 2) {
            if (c(3028)) {
                var b3029 = ("${p(3032)}-${p(3033)}".length + (0 + p(3036) * 2) % 97 * 2) % 97
            } else {
                var b3037 = (when (6 % 3) { 0 -> i3025; 1 -> 4; else -> continue@l3025 })
            }
        }
    } else {
        l3045@ for (i3045 in 1..3) {
            t((when ((sn(3053) ?: break@l3045) % 3) { 0 -> (when (3 % 3) { 0 -> 7; 1 -> p(3060); else -> return p(3062) }); 1 -> (sn(3066) ?: p(3067)); else -> return 8 }))
            l3072@ for (i3072 in 1..3) {
                val a3076 = Pair(s(3078), run { var r3079 = 0; for (j3079 in 0..1) { if (c(3079)) continue; r3079 += p(3080) }; r3079 % 97 }).second
                val o3081 = box(3081)
                o3081.v = run { var r3082 = 0; for (j3082 in 0..1) { if (c(3082)) r3082++; r3082 += stackBuffer<Int, Int>(2) { q3083 -> q3083[0] = 4; q3083[q3083.size - 1] = q3083[0] + a3076; q3083[0] % 97 } }; r3082 % 97 }
                o3081.w[(n(3087) ?: run { var r3089 = 0; while (r3089 < 9) { r3089 += 4; if (!c(3089)) return a3076 }; r3089 }) % 3] += (sn(3095) ?: a3076).toLong()
                t(o3081.v); t(o3081.w[0] + o3081.w[1] + o3081.w[2])
            }
            var b3097 = (sn(3100) ?: continue@l3045)
        }
    }
    return 28
}
suspend fun f29(): Int {
    val a3105 = run { var r3106 = 0; while (r3106 < 9) { r3106 += 4; if (!c(3106)) return p(3107) }; r3106 }
    val r3110 = IntArray(3)
    r3110[(if (c(3111)) Pair(1, 8).second else return a3105) % 3] = n(3120).let { if (it == null) return p(3124); it + p(3125) }
    t(r3110[0] + r3110[1] * 2 + r3110[2] * 3)
    t(stackBuffer<Int, Int>(2) { q3127 -> q3127[0] = p(3128); q3127[q3127.size - 1] = q3127[0] + p(3129); q3127[0] % 97 })
    t(stackBuffer<Int, Int>(3) { q3131 -> q3131[0] = intArrayOf(p(3133), p(3134))[a3105 % 2]; q3131[q3131.size - 1] = q3131[0] + (if (c(3136)) p(3137) else throw Boom("x3138")); q3131[0] % 97 })
    pause()
    return 29
}
suspend fun f30(): Int {
    intArrayOf(4, 5).forEach { i3139 ->
        var b3140 = run { var r3141 = 0; while (r3141 < 9) { r3141 += 4; if (!c(3141)) return 6 }; r3141 }
        b3140 = (if (c(3147)) (if (c(3148) && b3140 > (n(3150) ?: throw Boom("x3153"))) 1 else p(3155)) else return p(3159))
    }
    require(c(3160) || c(3161))
    var b3161 = f3(p(3163), p(3164), 6)
    l3166@ for (i3166 in 0..s2(b3161, b3161) % 3) {
        l3170@ for (i3170 in 0 until 2) {
            l3172@ for (i3172 in 0 until 2) {
                val a3176 = "${(n(3179) ?: break@l3172)}-${n(3184).let { if (it == null) break@l3170; it + i3172 }}".length
                val a3189 = early(f2(b3161, i3170)) { x3190 -> f2(x3190, f3(a3176, b3161, i3170)) }
            }
            try {
                require(c(3199) || c(3200))
                check(c(3200) || c(3201)) { t(9); 1 }
            } catch (e: Boom) { t(e.message) } finally { t("f3198") }
        }
    }
    return 30
}
val f31: suspend () -> Int = f31@{
    if (c(3201)) {
        val r3202 = IntArray(3)
        r3202[sn(3205).let { if (it == null) return@f31 p(3207); it + p(3210) } % 3] = g(g(2, 7).toLong(), (sn(3217) ?: return@f31 5)).toInt()
        t(r3202[0] + r3202[1] * 2 + r3202[2] * 3)
    } else {
        t(stackBuffer<Int, Int>(2) { q3222 -> q3222[0] = p(3223); q3222[q3222.size - 1] = q3222[0] + 0; q3222[0] % 97 })
    }
    val a3225 = stackBuffer<Int, Int>(2) { q3226 -> for (j3226 in 0 until q3226.size) q3226[j3226] = f2(j3226, p(3227)); p(3228) + q3226[1] }
    l3229@ for (i3229 in 0..s2(a3225, a3225) % 3) {
        t(intArrayOf(p(3235), a3225)[a3225 % 2])
    }
    val a3238 = s(3239)
    31
}
suspend fun f32(): Int {
    if (c(3240)) {
        if (c(3241)) {
            var b3242 = (sn(3245) ?: return p(3247))
        } else {
            var b3250 = listOf(p(3252), 2).last()
        }
        l3254@ for (i3254 in listOf(1, 2)) {
            l3258@ for (i3258 in 0..(try { i3254 } catch (e: Boom) { t(e.message); p(3261) }) % 3) {
                val o3262 = box(3262)
                o3262.v = (if (c(3263)) i3254 else i3254)
                o3262.w[run { if (c(3266)) return@run i3258; 3 } % 3] += box(3269).put(listOf(3, i3254).last(), V(i3258).plus2(i3258, 8)).v.toLong()
                t(o3262.v); t(o3262.w[0] + o3262.w[1] + o3262.w[2])
                val a3277 = box(3278).put("${p(3280)}-${p(3281)}".length, box(3282).put(3, i3254).v).v
                t(Pair(a3277, a3277).second)
            }
        }
    } else {
        require(c(3289) || c(3290)) { t(9); 1 }
    }
    l3290@ for (i3290 in listOf(1, 2)) {
        val a3293 = stackBuffer<Int, Int>(1) { q3294 -> q3294[0] = 9; q3294[q3294.size - 1] = q3294[0] + 7; q3294[0] % 97 }
        val a3297 = g(g(a3293, i3290), s(3298))
        l3302@ for (i3302 in listOf(1, 2)) {
            t(V(stackBuffer<Int, Int>(3) { q3312 -> q3312[0] = p(3313); q3312[q3312.size - 1] = q3312[0] + 8; q3312[0] % 97 }).plus2(box(3315).put(a3293, i3302).v, run { if (c(3318)) return@run i3302; a3293 }))
            var b3321 = intArrayOf(stackBuffer<Int, Int>(3) { q3323 -> q3323[0] = i3290; q3323[q3323.size - 1] = q3323[0] + 0; q3323[0] % 97 }, box(3326).put(i3290, 1).v)[f3(a3297, p(3331), a3297) % 2]
            try {
                val o3334 = box(3334)
                o3334.v += f3(b3321, b3321++, stackBuffer<Int, Int>(2) { q3336 -> for (j3336 in 0 until q3336.size) q3336[j3336] = f2(j3336, b3321); i3302 + q3336[1] })
                o3334.w[(if (c(3339) && stackBuffer<Int, Int>(1) { q3340 -> q3340[0] = p(3341); q3340[q3340.size - 1] = q3340[0] + i3302; q3340[0] % 97 } > (n(3343) ?: return i3302)) f3(b3321, b3321++, i3302) else stackBuffer<Int, Int>(2) { q3350 -> for (j3350 in 0 until q3350.size) q3350[j3350] = f2(j3350, a3293); p(3352) + q3350[1] }) % 3] += g(a3293, 0).toLong()
                t(o3334.v); t(o3334.w[0] + o3334.w[1] + o3334.w[2])
                var b3356 = run { var r3357 = 0; while (r3357 < 9) { r3357 += 4; if (!c(3357)) return i3302 }; r3357 }
                val a3362 = run { if (c(3363)) return@run p(3364); b3356 }
            } catch (e: Boom) { t(e.message) }
        }
    }
    val a3366 = (try { stackBuffer<Int, Int>(3) { q3368 -> q3368[0] = p(3369); q3368[q3368.size - 1] = q3368[0] + p(3370); q3368[0] % 97 } } catch (e: Boom) { t(e.message); run { var r3371 = 0; for (j3371 in 0..2) { if (c(3371)) r3371++; r3371 += p(3372) }; r3371 % 97 } })
    val a3373 = n(3374)!!
    return 32
}
suspend fun f33(): Int {
    check(c(3375) || c(3376))
    val r3376 = IntArray(3)
    r3376[f2(p(3378), p(3379)) % 3] = stackBuffer<Int, Int>(2) { q3380 -> for (j3380 in 0 until q3380.size) q3380[j3380] = f2(j3380, p(3381)); p(3382) + q3380[1] }
    t(r3376[0] + r3376[1] * 2 + r3376[2] * 3)
    require(c(3383) || c(3384))
    val a3384 = (if (c(3385)) p(3386) else p(3387))
    return 33
}
suspend fun f34(): Int {
    var i3388 = 0
    l3388@ while (i3388++ < 3) {
        l3389@ for (i3389 in 2 downTo 1) {
            try {
                t(run { var r3396 = 0; while (r3396 < 9) { r3396 += 4; if (!c(3396)) return i3388 }; r3396 })
                t((n(3402) ?: return p(3404)))
            } catch (e: Boom) { t(e.message) } finally { t("f3394") }
        }
        val a3406 = (if (c(3407) && i3388 > (n(3409) ?: throw Boom("x3412"))) p(3413) else 6)
        val a3415 = early((if (c(3417)) i3388 else throw Boom("x3421"))) { x3416 -> f2(x3416, (try { 1 } catch (e: Boom) { t(e.message); 6 })) }
    }
    val a3425 = (n(3427) ?: throw Boom("x3431"))
    val o3433 = box(3433)
    o3433.v += s2(box(3435).put(a3425, p(3437)).v, f2(7, p(3440)))
    o3433.w[s2(a3425, 2) % 3] += V((n(3446) ?: p(3448))).plus2(box(3449).put(a3425, p(3451)).v, "${p(3453)}-${p(3454)}".length).toLong()
    t(o3433.v); t(o3433.w[0] + o3433.w[1] + o3433.w[2])
    if (c(3455)) {
        val a3456 = (n(3458) ?: return a3425)
        l3464@ for (i3464 in intArrayOf(3, 4)) {
            t(listOf(Pair(p(3471), a3456).second, box(3473).sput(a3425).v).last())
            var b3475 = stackBuffer<Int, Int>(1) { q3476 -> q3476[0] = run { var r3477 = 0; for (j3477 in 0..2) { if (c(3477)) r3477++; r3477 += i3464 }; r3477 % 97 }; q3476[q3476.size - 1] = q3476[0] + (n(3480) ?: throw Boom("x3481")); q3476[0] % 97 }
        }
    } else {
        t(f2(p(3484), p(3485)))
    }
    return 34
}
val f35: suspend () -> Int = f35@{
    l3486@ for (i3486 in 0 until 2) {
        t(stackBuffer<Int, Int>(2) { q3492 -> for (j3492 in 0 until q3492.size) q3492[j3492] = f2(j3492, 4); 6 + q3492[1] })
    }
    val r3495 = IntArray(3)
    r3495[stackBuffer<Int, Int>(2) { q3496 -> q3496[0] = "${p(3498)}-${p(3499)}".length; q3496[q3496.size - 1] = q3496[0] + (n(3501) ?: p(3502)); q3496[0] % 97 } % 3] += n(3503)!!
    t(r3495[0] + r3495[1] * 2 + r3495[2] * 3)
    if (c(3504)) {
        val o3505 = box(3505)
        o3505.v += (if (c(3506)) stackBuffer<Int, Int>(1) { q3507 -> q3507[0] = p(3508); q3507[q3507.size - 1] = q3507[0] + 2; q3507[0] % 97 } else stackBuffer<Int, Int>(2) { q3510 -> q3510[0] = p(3511); q3510[q3510.size - 1] = q3510[0] + p(3512); q3510[0] % 97 })
        o3505.w[stackBuffer<Int, Int>(2) { q3513 -> q3513[0] = p(3514); q3513[q3513.size - 1] = q3513[0] + p(3515); q3513[0] % 97 } % 3] += (when (p(3517) % 3) { 0 -> 6; 1 -> p(3519); else -> return@f35 p(3520) }).toLong()
        t(o3505.v); t(o3505.w[0] + o3505.w[1] + o3505.w[2])
        if (c(3523)) {
            val o3524 = box(3524)
            o3524.v += Pair((if (c(3526) && p(3527) > (n(3528) ?: return@f35 p(3530))) p(3532) else 6), box(3534).put(8, 1).v).second
            o3524.w[run { var r3537 = 0; for (j3537 in 0..2) { if (c(3537)) break; r3537 += p(3538) }; r3537 % 97 } % 3] += stackBuffer<Int, Int>(2) { q3539 -> q3539[0] = (when (1 % 3) { 0 -> 6; 1 -> 6; else -> throw Boom("x3544") }); q3539[q3539.size - 1] = q3539[0] + Pair(9, p(3547)).second; q3539[0] % 97 }.toLong()
            t(o3524.v); t(o3524.w[0] + o3524.w[1] + o3524.w[2])
            val a3548 = (when (run { var r3550 = 0; while (r3550 < 9) { r3550 += 4; if (!c(3550)) return@f35 p(3551) }; r3550 } % 3) { 0 -> stackBuffer<Int, Int>(2) { q3554 -> q3554[0] = p(3555); q3554[q3554.size - 1] = q3554[0] + p(3556); q3554[0] % 97 }; 1 -> run { var r3557 = 0; for (j3557 in 0..1) { if (c(3557)) break; r3557 += p(3558) }; r3557 % 97 }; else -> return@f35 p(3559) })
        } else {
            l3563@ for (i3563 in intArrayOf(3, 4)) {
                var b3565 = g(i3563, 3)
                val a3569 = stackBuffer<Int, Int>(2) { q3570 -> for (j3570 in 0 until q3570.size) q3570[j3570] = f2(j3570, 3); p(3572) + q3570[1] }
            }
        }
        intArrayOf(4, 5).forEach { i3573 ->
            t(chk(c(3575), stackBuffer<Int, Int>(3) { q3576 -> q3576[0] = 3; q3576[q3576.size - 1] = q3576[0] + i3573; q3576[0] % 97 }) { "m3575" })
        }
    } else {
        try {
            check(c(3580) || c(3581))
        } catch (e: Boom) { t(e.message) }
    }
    val a3581 = g(p(3583).toLong(), p(3584)).toInt()
    35
}
suspend fun f36(): Int {
    val r3585 = IntArray(3)
    r3585[early(p(3587)) { x3586 -> f2(x3586, p(3588)) } % 3] += listOf(5, 2).last()
    t(r3585[0] + r3585[1] * 2 + r3585[2] * 3)
    val r3592 = IntArray(3)
    r3592[stackBuffer<Int, Int>(2) { q3593 -> q3593[0] = (if (c(3594)) 0 else p(3596)); q3593[q3593.size - 1] = q3593[0] + intArrayOf(p(3598), 2)[2 % 2]; q3593[0] % 97 } % 3] = s(3601)
    t(r3592[0] + r3592[1] * 2 + r3592[2] * 3)
    t(f2(2, 4))
    t(intArrayOf(0, p(3609))[0 % 2])
    return 36
}
suspend fun f37(): Int {
    if (c(3611)) {
        val a3612 = run { if (c(3613)) return@run s2(9, 2); run { var r3617 = 0; for (j3617 in 0..1) { if (c(3617)) continue; r3617 += 3 }; r3617 % 97 } }
        val r3619 = IntArray(3)
        r3619["${p(3621)}-${p(3622)}".length % 3] = s2(f3(a3612, p(3626), p(3627)), f2(p(3629), a3612))
        t(r3619[0] + r3619[1] * 2 + r3619[2] * 3)
        val o3631 = box(3631)
        o3631.v = box(3632).put((sn(3635) ?: return 4), run { var r3639 = 0; while (r3639 < 9) { r3639 += 4; if (!c(3639)) return a3612 }; r3639 }).v
        o3631.w[(when (0 % 3) { 0 -> a3612; 1 -> 6; else -> throw Boom("x3649") }) % 3] += s(3650).toLong()
        t(o3631.v); t(o3631.w[0] + o3631.w[1] + o3631.w[2])
    } else {
        var b3651 = f3(run { var r3653 = 0; for (j3653 in 0..2) { if (c(3653)) r3653++; r3653 += 6 }; r3653 % 97 }, (n(3656) ?: throw Boom("x3660")), (try { 7 } catch (e: Boom) { t(e.message); 4 }))
    }
    val o3664 = box(3664)
    o3664.v = early(stackBuffer<Int, Int>(2) { q3666 -> for (j3666 in 0 until q3666.size) q3666[j3666] = f2(j3666, p(3667)); 6 + q3666[1] }) { x3665 -> f2(x3665, box(3669).sput(1).v) }
    o3664.w[(n(3672) ?: return p(3675)) % 3] += Pair(2, 1).second.toLong()
    t(o3664.v); t(o3664.w[0] + o3664.w[1] + o3664.w[2])
    var b3681 = run { var r3682 = 0; for (j3682 in 0..1) { if (c(3682)) continue; r3682 += p(3683) }; r3682 % 97 }
    var i3684 = 0
    l3684@ while (i3684++ < 2) {
        b3681 = chk(c(3686), b3681) { "m3686" }
        var i3688 = 0
        l3688@ while (i3688++ < 2) {
            val a3689 = (when (listOf(b3681, p(3693)).last() % 3) { 0 -> n(3694)!!; 1 -> (if (c(3695)) p(3696) else b3681); else -> continue@l3684 })
        }
    }
    return 37
}
suspend fun f38(): Int {
    var b3702 = run { var r3703 = 0; while (r3703 < 9) { r3703 += 4; if (!c(3703)) return 6 }; r3703 }
    t(Pair(listOf(2, p(3712)).last(), listOf(3, 3).last()).second)
    times(2) { i3716 ->
        b3702 = listOf(f3(p(3720), 2, p(3722)), V(p(3724)).plus2(i3716, i3716)).last()
        val a3727 = chk(c(3728), i3716) { "m3728" }
    }
    intArrayOf(4, 5).forEach { i3730 ->
        val r3731 = IntArray(3)
        r3731[f2((try { 6 } catch (e: Boom) { t(e.message); p(3735) }), (n(3737) ?: 6)) % 3] = chk(c(3739), p(3740)) { "m3739" }
        t(r3731[0] + r3731[1] * 2 + r3731[2] * 3)
    }
    return 38
}
val f39: suspend () -> Int = f39@{
    check(c(3741) || c(3742)) { t(9); 1 }
    l3742@ for (i3742 in listOf(1, 2)) {
        if (c(3749)) {
            check(c(3750) || c(3751))
        } else {
            var b3751 = stackBuffer<Int, Int>(2) { q3752 -> q3752[0] = i3742; q3752[q3752.size - 1] = q3752[0] + i3742; q3752[0] % 97 }
        }
    }
    if (c(3755)) {
        t((when ("${8}-${1}".length % 3) { 0 -> box(3761).sput(p(3762)).v; 1 -> (n(3764) ?: return@f39 5); else -> throw Boom("x3771") }))
    } else {
        l3773@ for (i3773 in listOf(1, 2)) {
            var b3777 = stackBuffer<Int, Int>(1) { q3778 -> q3778[0] = (n(3780) ?: throw Boom("x3781")); q3778[q3778.size - 1] = q3778[0] + early(p(3783)) { x3782 -> f2(x3782, p(3784)) }; q3778[0] % 97 }
        }
    }
    t(n(3787).let { if (it == null) return@f39 p(3792); it + p(3793) })
    39
}
suspend fun f40(): Int {
    if (c(3794)) {
        val o3795 = box(3795)
        o3795.v = Pair((try { p(3798) } catch (e: Boom) { t(e.message); p(3799) }), g(p(3801), s(3800))).second
        o3795.w[n(3803).let { if (it == null) return 3; it + p(3809) } % 3] += s2(f2(p(3812), 6), stackBuffer<Int, Int>(2) { q3814 -> for (j3814 in 0 until q3814.size) q3814[j3814] = f2(j3814, p(3815)); p(3816) + q3814[1] }).toLong()
        t(o3795.v); t(o3795.w[0] + o3795.w[1] + o3795.w[2])
        var b3817 = stackBuffer<Int, Int>(1) { q3818 -> q3818[0] = (try { 6 } catch (e: Boom) { t(e.message); p(3821) }); q3818[q3818.size - 1] = q3818[0] + f2(4, p(3824)); q3818[0] % 97 }
        l3825@ for (i3825 in listOf(1, 2)) {
            t(n(3830)!!)
            b3817 = run { if (c(3832)) return@run b3817; b3817 }
        }
    } else {
        repeat(2) { i3835 ->
            l3836@ for (i3836 in 3 downTo 1) {
                check(c(3839) || c(3840))
            }
            require(c(3840) || c(3841)) { t(9); 1 }
        }
    }
    val r3841 = IntArray(3)
    r3841[s(3842) % 3] = stackBuffer<Int, Int>(2) { q3843 -> for (j3843 in 0 until q3843.size) q3843[j3843] = f2(j3843, 6); p(3845) + q3843[1] }
    t(r3841[0] + r3841[1] * 2 + r3841[2] * 3)
    val a3846 = g(p(3848), p(3849))
    var i3850 = 0
    l3850@ while (i3850++ < 2) {
        var b3851 = stackBuffer<Int, Int>(2) { q3852 -> for (j3852 in 0 until q3852.size) q3852[j3852] = f2(j3852, i3850); p(3854) + q3852[1] }
        val a3855 = (if (c(3856)) intArrayOf(a3846, 5)[i3850 % 2] else continue@l3850)
        b3851 = (n(3867) ?: return i3850)
    }
    return 40
}
suspend fun f41(): Int {
    t(f3(p(3873), 0, p(3875)))
    var b3876 = (try { 1 } catch (e: Boom) { t(e.message); 2 })
    var b3880 = stackBuffer<Int, Int>(2) { q3881 -> for (j3881 in 0 until q3881.size) q3881[j3881] = f2(j3881, g(b3876.toLong(), b3876).toInt()); box(3885).put(6, b3876).v + q3881[1] }
    if (c(3888)) {
        l3889@ for (i3889 in intArrayOf(3, 4)) {
            t(V(f3(b3880, i3889, b3880)).plus2(f3(b3876, b3876++, i3889), f3(b3876, b3876++, i3889)))
            val a3908 = n(3910).let { if (it == null) return 3; it + b3876 }
        }
        val o3916 = box(3916)
        o3916.v = listOf((n(3919) ?: return b3880), f3(b3880, b3876, 4)).last()
        o3916.w[run { var r3927 = 0; for (j3927 in 0..2) { if (c(3927)) break; r3927 += stackBuffer<Int, Int>(2) { q3928 -> for (j3928 in 0 until q3928.size) q3928[j3928] = f2(j3928, 3); p(3930) + q3928[1] } }; r3927 % 97 } % 3] += g(V(p(3933)).plus2(b3880, b3876).toLong(), f2(b3880, run { b3880 = p(3937); b3880 + 1 })).toInt().toLong()
        t(o3916.v); t(o3916.w[0] + o3916.w[1] + o3916.w[2])
    } else {
        b3880 += stackBuffer<Int, Int>(3) { q3939 -> q3939[0] = b3880; q3939[q3939.size - 1] = q3939[0] + 3; q3939[0] % 97 }
    }
    pause()
    return 41
}
suspend fun f42(): Int {
    val a3942 = run { var r3943 = 0; while (r3943 < 9) { r3943 += 4; if (!c(3943)) return p(3947) }; r3943 }
    var b3948 = run { var r3949 = 0; while (r3949 < 9) { r3949 += 4; if (!c(3949)) throw Boom("x3952") }; r3949 }
    t((if (c(3954)) run { if (c(3955)) return@run a3942; 1 } else throw Boom("x3960")))
    val o3962 = box(3962)
    o3962.v = Pair((if (c(3964)) b3948 else b3948), (n(3968) ?: return 8)).second
    o3962.w[chk(c(3973), b3948) { "m3973" } % 3] += run { var r3975 = 0; for (j3975 in 0..1) { if (c(3975)) break; r3975 += run { var r3976 = 0; for (j3976 in 0..1) { if (c(3976)) break; r3976 += p(3977) }; r3976 % 97 } }; r3975 % 97 }.toLong()
    t(o3962.v); t(o3962.w[0] + o3962.w[1] + o3962.w[2])
    return 42
}
val f43: suspend () -> Int = f43@{
    val o3978 = box(3978)
    o3978.v += (p(3980) + 4 * 2) % 97
    o3978.w[(try { (n(3984) ?: return@f43 p(3987)) } catch (e: Boom) { t(e.message); g(6.toLong(), 6).toInt() }) % 3] += chk(c(3992), p(3993)) { "m3992" }.toLong()
    t(o3978.v); t(o3978.w[0] + o3978.w[1] + o3978.w[2])
    t((n(3996) ?: return@f43 4))
    t((when (1 % 3) { 0 -> 8; 1 -> p(4005); else -> return@f43 p(4007) }))
    val o4009 = box(4009)
    o4009.v = f3(n(4011)!!, chk(c(4012), 6) { "m4012" }, (if (c(4014) && 9 > (sn(4017) ?: throw Boom("x4020"))) p(4021) else p(4022)))
    o4009.w[f2(p(4024), p(4025)) % 3] += (if (c(4026)) p(4027) else return@f43 p(4029)).toLong()
    t(o4009.v); t(o4009.w[0] + o4009.w[1] + o4009.w[2])
    43
}
suspend fun f44(): Int {
    intArrayOf(4, 5).forEach { i4031 ->
        val o4032 = box(4032)
        o4032.v = Pair(p(4034), p(4035)).second
        o4032.w[chk(c(4036), i4031) { "m4036" } % 3] += n(4039).let { if (it == null) throw Boom("x4043"); it + p(4044) }.toLong()
        t(o4032.v); t(o4032.w[0] + o4032.w[1] + o4032.w[2])
        var b4045 = n(4047).let { if (it == null) return p(4052); it + i4031 }
    }
    val r4054 = IntArray(3)
    r4054[(n(4056) ?: run { var r4058 = 0; while (r4058 < 9) { r4058 += 4; if (!c(4058)) return p(4060) }; r4058 }) % 3] = V(run { var r4063 = 0; while (r4063 < 9) { r4063 += 4; if (!c(4063)) throw Boom("x4066") }; r4063 }).plus2(early(p(4068)) { x4067 -> f2(x4067, 1) }, (n(4071) ?: p(4073)))
    t(r4054[0] + r4054[1] * 2 + r4054[2] * 3)
    l4074@ for (i4074 in listOf(1, 2)) {
        check(c(4082) || c(4083)) { t(9); 1 }
        try {
            val o4084 = box(4084)
            o4084.v += g(stackBuffer<Int, Int>(2) { q4086 -> for (j4086 in 0 until q4086.size) q4086[j4086] = f2(j4086, 5); p(4088) + q4086[1] }, (p(4090) + p(4091) * 2) % 97)
            o4084.w[V(Pair(p(4094), i4074).second).plus2((try { i4074 } catch (e: Boom) { t(e.message); 7 }), (n(4100) ?: return 4)) % 3] += box(4104).put((if (c(4105)) 3 else return 5), g(i4074, p(4112))).v.toLong()
            t(o4084.v); t(o4084.w[0] + o4084.w[1] + o4084.w[2])
            l4113@ for (i4113 in listOf(1, 2)) {
                var b4117 = g(g(i4113, 9), run { if (c(4122)) return@run i4074; i4074 })
                val o4125 = box(4125)
                o4125.v = run { var r4126 = 0; for (j4126 in 0..2) { if (c(4126)) r4126++; r4126 += b4117 }; r4126 % 97 }
                o4125.w[intArrayOf(listOf(p(4130), b4117).last(), (p(4133) + i4113 * 2) % 97)[(n(4136) ?: p(4137)) % 2] % 3] += (when (n(4139)!! % 3) { 0 -> (n(4141) ?: continue@l4113); 1 -> run { if (c(4145)) return@run 1; i4113 }; else -> break@l4113 }).toLong()
                t(o4125.v); t(o4125.w[0] + o4125.w[1] + o4125.w[2])
                check(c(4152) || c(4153)) { t(9); 1 }
            }
            t(f2(V(p(4156)).plus2(3, 0), (n(4160) ?: return i4074)))
        } catch (e: Boom) { t(e.message) }
        val a4164 = (n(4166) ?: return p(4167))
    }
    t(g(f2(p(4173), p(4174)).toLong(), "${2}-${0}".length).toInt())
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
