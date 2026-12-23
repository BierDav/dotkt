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

suspend fun f0(): Int {
    var b1 = s(2)
    val o3 = box(3)
    o3.v = n(4)!!
    o3.w[g(box(6).put(7, b1).v, (if (c(9)) b1 else return b1)) % 3] += (s2(p(16), b1) + s(18) * 2) % 97.toLong()
    t(o3.v); t(o3.w[0] + o3.w[1] + o3.w[2])
    require(c(19) || c(20))
    val a20 = g(b1.toLong(), b1).toInt()
    return 0
}
suspend fun f1(): Int {
    try {
        l25@ for (i25 in listOf(1, 2)) {
            val o29 = box(29)
            o29.v += intArrayOf(7, i25)[i25 % 2]
            o29.w[(if (c(34)) 2 else continue@l25) % 3] += V((n(41) ?: continue@l25)).plus2((if (c(45)) i25 else p(47)), intArrayOf(i25, p(50))[i25 % 2]).toLong()
            t(o29.v); t(o29.w[0] + o29.w[1] + o29.w[2])
        }
    } catch (e: Boom) { t(e.message) }
    var b52 = (if (c(53) && p(54) > (sn(56) ?: return 0)) p(60) else p(61))
    try {
        var i63 = 0
        l63@ while (i63++ < 3) {
            if (c(64)) {
                val r65 = IntArray(3)
                r65[(n(67) ?: continue@l63) % 3] += g(V(8).plus2(b52, p(76)).toLong(), early(9) { x77 -> f2(x77, i63) }).toInt()
                t(r65[0] + r65[1] * 2 + r65[2] * 3)
                val r80 = IntArray(3)
                r80[(n(82) ?: return b52) % 3] = (n(87) ?: break@l63)
                t(r80[0] + r80[1] * 2 + r80[2] * 3)
            } else {
                val a92 = early(p(94)) { x93 -> f2(x93, i63) }
            }
            if (c(96)) {
                val a97 = "${b52}-${i63}".length
                val r101 = IntArray(3)
                r101[Pair(i63, 0).second % 3] += g("${5}-${p(108)}".length.toLong(), n(110).let { if (it == null) break@l63; it + a97 }).toInt()
                t(r101[0] + r101[1] * 2 + r101[2] * 3)
            } else {
                t((if (c(116) && b52 > (n(118) ?: throw Boom("x121"))) 8 else p(123)))
            }
            t(run { if (c(125)) return@run f3(b52, b52++, p(127)); listOf(i63, 3).last() })
        }
        var i131 = 0
        l131@ while (i131++ < 2) {
            if (c(132)) {
                check(c(133) || c(134))
            } else {
                val o134 = box(134)
                o134.v += (n(136) ?: return b52)
                o134.w[early(0) { x141 -> f2(x141, p(143)) } % 3] += f2(b52, run { b52 = (7 + 9 * 2) % 97; b52 + 1 }).toLong()
                t(o134.v); t(o134.w[0] + o134.w[1] + o134.w[2])
            }
            t((n(150) ?: return b52))
            require(c(155) || c(156))
        }
    } catch (e: Boom) { t(e.message) } finally { t("f62") }
    l156@ for (i156 in 0 until 2) {
        l160@ for (i160 in 0 until 3) {
            val o166 = box(166)
            o166.v = listOf(p(168), i160).last()
            o166.w[box(170).put((n(172) ?: return p(173)), (n(177) ?: continue@l156)).v % 3] += f2(b52, run { b52 = f2(i160, i156); b52 + 1 }).toLong()
            t(o166.v); t(o166.w[0] + o166.w[1] + o166.w[2])
        }
        t((when ((if (c(187)) i156 else 2) % 3) { 0 -> early(p(191)) { x190 -> f2(x190, p(192)) }; 1 -> listOf(p(194), 8).last(); else -> return i156 }))
        val a200 = run { if (c(201)) return@run 8; 1 }
    }
    return 1
}
suspend fun f2(): Int {
    var b204 = Pair(5, 3).second
    t(box(209).sput(b204).v)
    if (c(211)) {
        b204 += (if (c(213) && p(214) > (n(215) ?: throw Boom("x219"))) p(220) else p(221))
        val a222 = g(p(224), s(223))
        l225@ for (i225 in 0..s2(a222, b204) % 3) {
            t(Pair(p(231), i225).second)
        }
    } else {
        val o233 = box(233)
        o233.v = intArrayOf(s2(8, p(237)), s2(p(239), b204))["${b204}-${b204}".length % 2]
        o233.w[run { if (c(244)) return@run b204; p(246) } % 3] += g(0, p(249)).toLong()
        t(o233.v); t(o233.w[0] + o233.w[1] + o233.w[2])
    }
    check(c(250) || c(251)) { t(9); 1 }
    return 2
}
val f3: suspend () -> Int = f3@{
    val a251 = (if (c(252) && V(5).plus2(2, p(256)) > (n(257) ?: throw Boom("x261"))) (n(264) ?: throw Boom("x268")) else "${4}-${p(271)}".length)
    try {
        val o273 = box(273)
        o273.v += V(s2(a251, 5)).plus2(s(278), sn(281).let { if (it == null) throw Boom("x284"); it + a251 })
        o273.w[(1 + p(288) * 2) % 97 % 3] += (n(290) ?: 5).toLong()
        t(o273.v); t(o273.w[0] + o273.w[1] + o273.w[2])
        var b293 = (try { V(p(296)).plus2(a251, a251) } catch (e: Boom) { t(e.message); (n(300) ?: return@f3 p(301)) })
        val a304 = (n(306) ?: return@f3 4)
    } catch (e: Boom) { t(e.message) }
    val a311 = box(312).put(g(3.toLong(), 4).toInt(), g(2, s(316))).v
    var b318 = s2(a251, a311)
    3
}
suspend fun f4(): Int {
    if (c(322)) {
        l323@ for (i323 in 3 downTo 1) {
            val o331 = box(331)
            o331.v = (if (c(332) && p(333) > (n(334) ?: throw Boom("x338"))) i323 else p(340))
            o331.w[V(Pair(i323, p(344)).second).plus2((when (p(346) % 3) { 0 -> 9; 1 -> p(348); else -> break@l323 }), (n(353) ?: p(355))) % 3] += s2(g(p(358), p(359)), f2(i323, p(362))).toLong()
            t(o331.v); t(o331.w[0] + o331.w[1] + o331.w[2])
            intArrayOf(4, 5).forEach { i363 ->
                t((n(366) ?: g(8.toLong(), 6).toInt()))
                val a370 = chk(c(371), (if (c(372)) i323 else i323)) { "m371" }
                require(c(375) || c(376))
            }
            times(3) { i376 ->
                val a377 = f2(0, 7)
            }
        }
        repeat(3) { i381 ->
            l382@ for (i382 in 0 until 2) {
                t(Pair(p(388), 8).second)
                val o390 = box(390)
                o390.v = intArrayOf(8, 6)[1 % 2]
                o390.w[n(395)!! % 3] += run { if (c(396)) return@run i382; p(398) }.toLong()
                t(o390.v); t(o390.w[0] + o390.w[1] + o390.w[2])
            }
        }
    } else {
        if (c(399)) {
            val a400 = g(p(402), 2)
        } else {
            val a404 = (sn(407) ?: return 8)
        }
    }
    l412@ for (i412 in intArrayOf(3, 4)) {
        repeat(2) { i415 ->
            var i416 = 0
            l416@ while (i416++ < 2) {
                val a417 = Pair((if (c(419) && i415 > (n(421) ?: break@l416)) i416 else i416), (n(428) ?: 8)).second
                var b430 = (if (c(431)) i412 else i416)
            }
        }
        val a434 = n(436).let { if (it == null) throw Boom("x439"); it + 5 }
    }
    l441@ for (i441 in listOf(1, 2)) {
        try {
            l446@ for (i446 in 0 until 2) {
                check(c(450) || c(451)) { t(9); 1 }
            }
            var i451 = 0
            l451@ while (i451++ < 2) {
                val a452 = (n(454) ?: p(455))
                val o456 = box(456)
                o456.v = (n(458) ?: (n(460) ?: i441))
                o456.w[(when ((if (c(463)) 2 else a452) % 3) { 0 -> n(467).let { if (it == null) throw Boom("x470"); it + i451 }; 1 -> box(472).put(p(473), a452).v; else -> return 0 }) % 3] += n(479)!!.toLong()
                t(o456.v); t(o456.w[0] + o456.w[1] + o456.w[2])
            }
            try {
                val a481 = g((when (i441 % 3) { 0 -> 2; 1 -> 1; else -> throw Boom("x489") }), (if (c(490)) 8 else i441))
                var b493 = f3(6, a481, 9)
            } catch (e: Boom) { t(e.message) } finally { t("f480") }
        } catch (e: Boom) { t(e.message) } finally { t("f445") }
        val a498 = n(499)!!
        l500@ for (i500 in 2 downTo 1) {
            check(c(504) || c(505)) { t(9); 1 }
            if (c(505)) {
                val a506 = V(i500).plus2(i500, i500)
                t(chk(c(512), i500) { "m512" })
                t(box(515).put(intArrayOf(a506, a498)[p(519) % 2], (n(521) ?: return i441)).v)
            } else {
                val a525 = f2(i441, a498)
            }
        }
    }
    val a529 = (if (c(530)) 0 else return 4)
    return 4
}
suspend fun f5(): Int {
    check(c(535) || c(536)) { t(9); 1 }
    l536@ for (i536 in 0 until 2) {
        val a545 = V((n(548) ?: throw Boom("x551"))).plus2((n(553) ?: continue@l536), (n(558) ?: throw Boom("x561")))
        l562@ for (i562 in 0 until 2) {
            val a566 = g(a545, p(569))
        }
        val o570 = box(570)
        o570.v += (if (c(571)) (if (c(572)) i536 else i536) else (n(576) ?: p(577)))
        o570.w[(n(579) ?: return i536) % 3] += (if (c(584)) 5 else i536).toLong()
        t(o570.v); t(o570.w[0] + o570.w[1] + o570.w[2])
    }
    repeat(2) { i587 ->
        l588@ for (i588 in 2 downTo 1) {
            try {
                val r595 = IntArray(3)
                r595[(if (c(596) && n(598).let { if (it == null) throw Boom("x601"); it + i588 } > (n(603) ?: return i588)) f2(7, 0) else (p(612) + p(613) * 2) % 97) % 3] = chk(c(614), (if (c(615)) 1 else i587)) { "m614" }
                t(r595[0] + r595[1] * 2 + r595[2] * 3)
            } catch (e: Boom) { t(e.message) } finally { t("f594") }
            var b618 = f2(g(p(621), i588), box(623).put(i587, p(625)).v)
            l626@ for (i626 in 0..run { if (c(627)) return@run 1; 5 } % 3) {
                check(c(630) || c(631)) { t(9); 1 }
            }
        }
    }
    t(chk(c(632), "${2}-${3}".length) { "m632" })
    pause()
    return 5
}
suspend fun f6(): Int {
    t((n(638) ?: return p(640)))
    val o643 = box(643)
    o643.v = listOf((try { 5 } catch (e: Boom) { t(e.message); p(647) }), s(648)).last()
    o643.w[g(Pair(p(651), p(652)).second, s(649)) % 3] += s2(p(654), 0).toLong()
    t(o643.v); t(o643.w[0] + o643.w[1] + o643.w[2])
    l656@ for (i656 in 0 until 3) {
        val r660 = IntArray(3)
        r660[f2(f2(6, 7), listOf(p(666), p(667)).last()) % 3] = n(669).let { if (it == null) return i656; it + i656 }
        t(r660[0] + r660[1] * 2 + r660[2] * 3)
    }
    repeat(3) { i674 ->
        var b675 = g(p(677), s(676))
    }
    return 6
}
val f7: suspend () -> Int = f7@{
    l678@ for (i678 in intArrayOf(3, 4)) {
        val o683 = box(683)
        o683.v = (if (c(684)) f3(8, i678, p(688)) else listOf(i678, i678).last())
        o683.w[(if (c(692) && 8 > (n(694) ?: continue@l678)) i678 else p(699)) % 3] += n(700)!!.toLong()
        t(o683.v); t(o683.w[0] + o683.w[1] + o683.w[2])
        require(c(701) || c(702))
        if (c(702)) {
            l703@ for (i703 in listOf(1, 2)) {
                var b711 = g(n(714).let { if (it == null) return@f7 1; it + i678 }.toLong(), n(719)!!).toInt()
            }
        } else {
            val a720 = chk(c(721), p(722)) { "m721" }
        }
    }
    val a723 = (try { p(725) } catch (e: Boom) { t(e.message); p(726) })
    val a727 = (try { intArrayOf(a723, a723)[p(732) % 2] } catch (e: Boom) { t(e.message); f2(9, 7) })
    t((n(738) ?: return@f7 a727))
    7
}
suspend fun f8(): Int {
    val r744 = IntArray(3)
    r744[listOf(2, 0).last() % 3] += (when (8 % 3) { 0 -> 7; 1 -> 9; else -> throw Boom("x754") })
    t(r744[0] + r744[1] * 2 + r744[2] * 3)
    l755@ for (i755 in listOf(1, 2)) {
        l762@ for (i762 in 0 until 3) {
            repeat(2) { i767 ->
                val a768 = n(769)!!
                val o770 = box(770)
                o770.v += g(g(p(773), i767).toLong(), (i762 + i755 * 2) % 97).toInt()
                o770.w[listOf(i767, i767).last() % 3] += (if (c(781)) box(782).put(a768, a768).v else break@l755).toLong()
                t(o770.v); t(o770.w[0] + o770.w[1] + o770.w[2])
            }
        }
    }
    check(c(789) || c(790)) { t(9); 1 }
    val a790 = box(791).put(chk(c(792), 5) { "m792" }, (when (6 % 3) { 0 -> p(796); 1 -> 5; else -> return p(798) })).v
    return 8
}
suspend fun f9(): Int {
    t((if (c(802) && 6 > (n(804) ?: throw Boom("x808"))) p(809) else p(810)))
    val a811 = ((n(814) ?: p(816)) + "${0}-${p(819)}".length * 2) % 97
    val a820 = (if (c(821)) g(3, s(822)) else (when (6 % 3) { 0 -> p(826); 1 -> p(827); else -> return a811 }))
    t(run { if (c(832)) return@run p(833); p(834) })
    return 9
}
suspend fun f10(): Int {
    if (c(835)) {
        var b836 = (if (c(837)) 6 else throw Boom("x841"))
    } else {
        repeat(2) { i842 ->
            var b843 = n(844)!!
            l845@ for (i845 in listOf(1, 2)) {
                b843 = (when (p(851) % 3) { 0 -> i845; 1 -> b843; else -> break@l845 })
                val r857 = IntArray(3)
                r857[chk(c(858), (n(860) ?: break@l845)) { "m858" } % 3] = (when (f2(p(866), i842) % 3) { 0 -> box(868).put(p(869), i845).v; 1 -> "${p(872)}-${i842}".length; else -> return b843 })
                t(r857[0] + r857[1] * 2 + r857[2] * 3)
            }
        }
    }
    l878@ for (i878 in 0..g(5, s(879)) % 3) {
        t(box(882).put(i878, i878).v)
        l885@ for (i885 in listOf(1, 2)) {
            val o889 = box(889)
            o889.v = V(g(2.toLong(), p(893)).toInt()).plus2((when (i878 % 3) { 0 -> p(896); 1 -> i885; else -> continue@l878 }), run { if (c(901)) return@run p(902); i878 })
            o889.w[run { if (c(904)) return@run i885; i878 } % 3] += (n(908) ?: return p(912)).toLong()
            t(o889.v); t(o889.w[0] + o889.w[1] + o889.w[2])
            var b913 = (when (n(915)!! % 3) { 0 -> (n(917) ?: return 5); 1 -> (try { i885 } catch (e: Boom) { t(e.message); i878 }); else -> continue@l878 })
        }
        val a928 = (n(930) ?: return i878)
    }
    t(n(935)!!)
    val a936 = listOf(listOf(p(939), 2).last(), s(941)).last()
    return 10
}
val f11: suspend () -> Int = f11@{
    l942@ for (i942 in 0..chk(c(943), p(944)) { "m943" } % 3) {
        val o945 = box(945)
        o945.v += (n(947) ?: return@f11 p(948))
        o945.w[box(952).put((n(954) ?: p(955)), n(957).let { if (it == null) break@l942; it + i942 }).v % 3] += (if (c(962) && (n(964) ?: throw Boom("x967")) > (n(968) ?: return@f11 7)) n(974).let { if (it == null) continue@l942; it + i942 } else (p(980) + 8 * 2) % 97).toLong()
        t(o945.v); t(o945.w[0] + o945.w[1] + o945.w[2])
    }
    l982@ for (i982 in 0..f2(p(984), p(985)) % 3) {
        if (c(986)) {
            t(box(988).put(2, 8).v)
            check(c(991) || c(992))
        } else {
            l992@ for (i992 in 3 downTo 1) {
                var b996 = g(1, p(999))
                val r1000 = IntArray(3)
                r1000[early(b996) { x1001 -> f2(x1001, p(1003)) } % 3] += (n(1005) ?: return@f11 i992)
                t(r1000[0] + r1000[1] * 2 + r1000[2] * 3)
            }
        }
        t(V(5).plus2(p(1013), p(1014)))
    }
    if (c(1015)) {
        l1016@ for (i1016 in 1..2) {
            val a1020 = Pair(p(1022), 4).second
        }
        val a1024 = chk(c(1025), p(1026)) { "m1025" }
        val a1027 = (n(1029) ?: throw Boom("x1032"))
    } else {
        t((when (p(1036) % 3) { 0 -> 2; 1 -> p(1038); else -> return@f11 8 }))
    }
    var i1042 = 0
    l1042@ while (i1042++ < 2) {
        l1043@ for (i1043 in intArrayOf(3, 4)) {
            val r1045 = IntArray(3)
            r1045[g((n(1048) ?: return@f11 i1042).toLong(), (n(1053) ?: i1043)).toInt() % 3] = f3((try { 7 } catch (e: Boom) { t(e.message); i1043 }), (n(1060) ?: break@l1043), box(1064).put(2, p(1066)).v)
            t(r1045[0] + r1045[1] * 2 + r1045[2] * 3)
        }
    }
    11
}
suspend fun f12(): Int {
    l1067@ for (i1067 in 3 downTo 1) {
        l1073@ for (i1073 in 0..f3(5, i1067, 5) % 3) {
            t((when (early(p(1081)) { x1080 -> f2(x1080, i1067) } % 3) { 0 -> f3(i1067, i1067, i1073); 1 -> intArrayOf(i1073, i1067)[i1073 % 2]; else -> break@l1067 }))
            l1095@ for (i1095 in 1..2) {
                var b1101 = run { if (c(1102)) return@run i1095; p(1104) }
                val a1105 = box(1106).put(p(1107), i1095).v
                val r1109 = IntArray(3)
                r1109[f3(b1101, a1105, a1105) % 3] += early(chk(c(1115), i1073) { "m1115" }) { x1114 -> f2(x1114, Pair(b1101, 4).second) }
                t(r1109[0] + r1109[1] * 2 + r1109[2] * 3)
            }
        }
        val a1120 = (n(1122) ?: break@l1067)
    }
    var i1127 = 0
    l1127@ while (i1127++ < 3) {
        var b1128 = (if (c(1129)) (n(1131) ?: continue@l1127) else throw Boom("x1137"))
        var i1139 = 0
        l1139@ while (i1139++ < 2) {
            t("${f3(0, p(1144), i1127)}-${(n(1147) ?: return p(1149))}".length)
        }
    }
    var i1151 = 0
    l1151@ while (i1151++ < 3) {
        l1152@ for (i1152 in intArrayOf(3, 4)) {
            if (c(1158)) {
                val o1159 = box(1159)
                o1159.v = (n(1161) ?: (p(1163) + p(1164) * 2) % 97)
                o1159.w[(n(1166) ?: return i1152) % 3] += "${i1152}-${i1152}".length.toLong()
                t(o1159.v); t(o1159.w[0] + o1159.w[1] + o1159.w[2])
                var b1174 = g(i1151, p(1177))
            } else {
                var b1178 = (n(1180) ?: p(1181))
            }
            if (c(1182)) {
                t("${intArrayOf(0, 9)[i1152 % 2]}-${(if (c(1189)) i1152 else i1151)}".length)
                t(n(1193)!!)
                val o1194 = box(1194)
                o1194.v += box(1195).put(p(1196), i1152).v
                o1194.w[(n(1199) ?: break@l1151) % 3] += V(i1152).plus2(p(1205), i1152).toLong()
                t(o1194.v); t(o1194.w[0] + o1194.w[1] + o1194.w[2])
            } else {
                require(c(1207) || c(1208))
            }
        }
        val a1208 = run { if (c(1209)) return@run Pair(p(1211), p(1212)).second; Pair(6, 1).second }
        require(c(1216) || c(1217)) { t(9); 1 }
    }
    require(c(1217) || c(1218))
    return 12
}
suspend fun f13(): Int {
    val o1218 = box(1218)
    o1218.v = "${(n(1221) ?: return 6)}-${(if (c(1226)) 5 else p(1228))}".length
    o1218.w[g(4, s(1229)) % 3] += (if (c(1231)) intArrayOf(1, 0)[p(1235) % 2] else return p(1237)).toLong()
    t(o1218.v); t(o1218.w[0] + o1218.w[1] + o1218.w[2])
    t(n(1242).let { if (it == null) return 5; it + 3 })
    check(c(1248) || c(1249))
    val r1249 = IntArray(3)
    r1249[box(1250).sput((when (p(1252) % 3) { 0 -> 8; 1 -> 5; else -> return 2 })).v % 3] += (sn(1260) ?: throw Boom("x1263"))
    t(r1249[0] + r1249[1] * 2 + r1249[2] * 3)
    return 13
}
suspend fun f14(): Int {
    l1264@ for (i1264 in 1..3) {
        l1268@ for (i1268 in 0 until 2) {
            if (c(1274)) {
                val r1275 = IntArray(3)
                r1275[g(p(1277).toLong(), p(1278)).toInt() % 3] = (n(1280) ?: return i1268)
                t(r1275[0] + r1275[1] * 2 + r1275[2] * 3)
                t(box(1285).put(i1264, i1264).v)
            } else {
                val a1288 = (n(1290) ?: continue@l1268)
            }
            l1295@ for (i1295 in 3 downTo 1) {
                require(c(1299) || c(1300))
            }
            try {
                val a1301 = (n(1303) ?: throw Boom("x1306"))
                val a1308 = early(p(1310)) { x1309 -> f2(x1309, 9) }
                val a1312 = (if (c(1313) && "${i1268}-${a1301}".length > (n(1317) ?: return p(1321))) intArrayOf(i1264, i1268)[i1264 % 2] else Pair(i1268, i1268).second)
            } catch (e: Boom) { t(e.message) } finally { t("f1300") }
        }
        val o1329 = box(1329)
        o1329.v = (if (c(1330) && p(1331) > (n(1332) ?: throw Boom("x1335"))) p(1336) else i1264)
        o1329.w[early(8) { x1338 -> f2(x1338, i1264) } % 3] += intArrayOf(p(1342), p(1343))[1 % 2].toLong()
        t(o1329.v); t(o1329.w[0] + o1329.w[1] + o1329.w[2])
    }
    l1345@ for (i1345 in 0 until 3) {
        require(c(1348) || c(1349))
        t(f3(chk(c(1351), p(1352)) { "m1351" }, V(1).plus2(5, p(1356)), chk(c(1357), i1345) { "m1357" }))
    }
    if (c(1359)) {
        val r1360 = IntArray(3)
        r1360[f2((if (c(1362)) p(1363) else return 8), (4 + 0 * 2) % 97) % 3] = n(1370)!!
        t(r1360[0] + r1360[1] * 2 + r1360[2] * 3)
        val o1371 = box(1371)
        o1371.v += (n(1373) ?: p(1375))
        o1371.w[n(1377).let { if (it == null) return p(1379); it + 7 } % 3] += g((n(1385) ?: return p(1387)), early(p(1391)) { x1390 -> f2(x1390, 5) }).toLong()
        t(o1371.v); t(o1371.w[0] + o1371.w[1] + o1371.w[2])
        var i1393 = 0
        l1393@ while (i1393++ < 3) {
            t((try { 5 } catch (e: Boom) { t(e.message); p(1397) }))
        }
    } else {
        t(box(1399).put(chk(c(1400), 2) { "m1400" }, box(1402).put(p(1403), 6).v).v)
    }
    if (c(1405)) {
        try {
            l1407@ for (i1407 in 1..3) {
                val r1413 = IntArray(3)
                r1413[n(1415).let { if (it == null) continue@l1407; it + p(1420) } % 3] = f3(i1407, 5, 7)
                t(r1413[0] + r1413[1] * 2 + r1413[2] * 3)
            }
            var b1425 = f3(early(7) { x1427 -> f2(x1427, 2) }, (try { 0 } catch (e: Boom) { t(e.message); p(1432) }), (if (c(1433) && p(1434) > (n(1435) ?: return 1)) 8 else 1))
            t(chk(c(1443), chk(c(1444), b1425) { "m1444" }) { "m1443" })
        } catch (e: Boom) { t(e.message) }
        try {
            check(c(1447) || c(1448))
        } catch (e: Boom) { t(e.message) } finally { t("f1446") }
    } else {
        var i1448 = 0
        l1448@ while (i1448++ < 2) {
            check(c(1449) || c(1450))
            val o1450 = box(1450)
            o1450.v = s2(early(p(1453)) { x1452 -> f2(x1452, 9) }, (n(1456) ?: return i1448))
            o1450.w[f3(4, 3, p(1464)) % 3] += intArrayOf(8, 4)[p(1468) % 2].toLong()
            t(o1450.v); t(o1450.w[0] + o1450.w[1] + o1450.w[2])
            l1469@ for (i1469 in 1..3) {
                val a1471 = s2(i1448, i1469)
            }
        }
    }
    return 14
}
val f15: suspend () -> Int = f15@{
    l1475@ for (i1475 in 1..3) {
        l1479@ for (i1479 in intArrayOf(3, 4)) {
            try {
                val a1484 = (when (n(1486)!! % 3) { 0 -> f2(7, 3); 1 -> run { if (c(1490)) return@run i1475; i1479 }; else -> return@f15 p(1493) })
                val o1497 = box(1497)
                o1497.v += "${6}-${i1475}".length
                o1497.w[early(i1475) { x1501 -> f2(x1501, p(1503)) } % 3] += (n(1505) ?: return@f15 i1479).toLong()
                t(o1497.v); t(o1497.w[0] + o1497.w[1] + o1497.w[2])
            } catch (e: Boom) { t(e.message) } finally { t("f1483") }
            require(c(1509) || c(1510)) { t(9); 1 }
        }
        l1510@ for (i1510 in intArrayOf(3, 4)) {
            val o1515 = box(1515)
            o1515.v = f2(2, i1475)
            o1515.w[(if (c(1519)) Pair(9, p(1522)).second else (if (c(1523)) p(1524) else throw Boom("x1527"))) % 3] += n(1529).let { if (it == null) break@l1475; it + i1475 }.toLong()
            t(o1515.v); t(o1515.w[0] + o1515.w[1] + o1515.w[2])
            var b1535 = V((when (9 % 3) { 0 -> i1510; 1 -> i1510; else -> return@f15 i1510 })).plus2((if (c(1544)) i1475 else continue@l1475), (n(1550) ?: return@f15 i1475))
            val a1554 = (n(1556) ?: continue@l1475)
        }
    }
    l1561@ for (i1561 in 0..(sn(1564) ?: throw Boom("x1567")) % 3) {
        check(c(1568) || c(1569))
        intArrayOf(4, 5).forEach { i1569 ->
            try {
                val r1571 = IntArray(3)
                r1571[intArrayOf(i1569, p(1574))[i1561 % 2] % 3] += g(i1569, p(1578))
                t(r1571[0] + r1571[1] * 2 + r1571[2] * 3)
                var b1579 = n(1580)!!
            } catch (e: Boom) { t(e.message) }
            try {
                check(c(1582) || c(1583)) { t(9); 1 }
            } catch (e: Boom) { t(e.message) }
        }
        intArrayOf(4, 5).forEach { i1583 ->
            if (c(1584)) {
                t(f3(8, i1583, 1))
                val a1590 = box(1591).sput(i1583).v
            } else {
                val r1593 = IntArray(3)
                r1593[g(s(1595), s(1594)) % 3] = (if (c(1596) && 7 > (n(1598) ?: return@f15 p(1600))) i1583 else i1561)
                t(r1593[0] + r1593[1] * 2 + r1593[2] * 3)
            }
            val a1605 = Pair(p(1607), i1583).second
            if (c(1609)) {
                var b1610 = box(1611).sput(i1561).v
                t((when (s2(p(1616), 5) % 3) { 0 -> early(i1583) { x1618 -> f2(x1618, b1610) }; 1 -> g(a1605, 3); else -> return@f15 b1610 }))
            } else {
                t((if (c(1629)) g(p(1631), s(1630)) else (sn(1634) ?: i1561)))
            }
        }
    }
    val a1636 = V(chk(c(1638), p(1639)) { "m1638" }).plus2(chk(c(1640), 7) { "m1640" }, (if (c(1642) && p(1643) > (sn(1645) ?: return@f15 p(1646))) p(1649) else 5))
    l1651@ for (i1651 in 0 until 2) {
        val o1655 = box(1655)
        o1655.v += g(i1651.toLong(), p(1658)).toInt()
        o1655.w[V((if (c(1660) && i1651 > (n(1662) ?: continue@l1651)) p(1666) else i1651)).plus2(g(i1651, 5), (n(1672) ?: return@f15 a1636)) % 3] += f2(early(p(1678)) { x1677 -> f2(x1677, 5) }, chk(c(1680), p(1681)) { "m1680" }).toLong()
        t(o1655.v); t(o1655.w[0] + o1655.w[1] + o1655.w[2])
        times(2) { i1682 ->
            val a1683 = early(i1682) { x1684 -> f2(x1684, a1636) }
        }
    }
    15
}
suspend fun f16(): Int {
    l1687@ for (i1687 in 3 downTo 1) {
        t(g(i1687.toLong(), p(1697)).toInt())
        val r1698 = IntArray(3)
        r1698[Pair(i1687, i1687).second % 3] = (n(1703) ?: break@l1687)
        t(r1698[0] + r1698[1] * 2 + r1698[2] * 3)
        check(c(1709) || c(1710))
    }
    var b1710 = run { if (c(1711)) return@run (sn(1714) ?: return 6); f2(0, 8) }
    var b1721 = (when ((if (c(1723)) b1710 else return 8) % 3) { 0 -> intArrayOf(b1710, b1710)[p(1731) % 2]; 1 -> (if (c(1732) && p(1733) > (sn(1735) ?: return p(1737))) b1710 else p(1740)); else -> return 6 })
    val a1745 = f3(b1710, 3, b1710)
    return 16
}
suspend fun f17(): Int {
    t((n(1752) ?: return 1))
    l1757@ for (i1757 in 0..n(1758)!! % 3) {
        val r1759 = IntArray(3)
        r1759[(if (c(1760)) (if (c(1761)) p(1762) else 2) else continue@l1757) % 3] += g(p(1769).toLong(), i1757).toInt()
        t(r1759[0] + r1759[1] * 2 + r1759[2] * 3)
        l1771@ for (i1771 in 0..(n(1773) ?: return i1757) % 3) {
            val o1777 = box(1777)
            o1777.v += n(1778)!!
            o1777.w[V(p(1780)).plus2(i1757, p(1782)) % 3] += box(1783).put(i1771, 5).v.toLong()
            t(o1777.v); t(o1777.w[0] + o1777.w[1] + o1777.w[2])
        }
    }
    val r1786 = IntArray(3)
    r1786[(n(1788) ?: return 0) % 3] += Pair(p(1793), p(1794)).second
    t(r1786[0] + r1786[1] * 2 + r1786[2] * 3)
    l1795@ for (i1795 in 2 downTo 1) {
        val o1799 = box(1799)
        o1799.v = (if (c(1800)) 3 else break@l1795)
        o1799.w[run { if (c(1805)) return@run i1795; p(1807) } % 3] += (when (i1795 % 3) { 0 -> 7; 1 -> 2; else -> break@l1795 }).toLong()
        t(o1799.v); t(o1799.w[0] + o1799.w[1] + o1799.w[2])
        var b1815 = (n(1817) ?: continue@l1795)
    }
    pause()
    return 17
}
suspend fun f18(): Int {
    var b1821 = f2(7, 9)
    if (c(1825)) {
        var b1826 = box(1827).put(2, p(1829)).v
        val a1830 = (sn(1833) ?: throw Boom("x1836"))
        intArrayOf(4, 5).forEach { i1838 ->
            try {
                val r1840 = IntArray(3)
                r1840[g(b1826.toLong(), p(1843)).toInt() % 3] = f2(a1830, 2)
                t(r1840[0] + r1840[1] * 2 + r1840[2] * 3)
                t(early(p(1849)) { x1848 -> f2(x1848, p(1850)) })
            } catch (e: Boom) { t(e.message) }
            l1851@ for (i1851 in intArrayOf(3, 4)) {
                require(c(1856) || c(1857))
            }
        }
    } else {
        t(listOf(p(1859), 0).last())
    }
    val a1861 = run { if (c(1862)) return@run chk(c(1863), 3) { "m1863" }; run { if (c(1865)) return@run 1; 3 } }
    t((sn(1871) ?: b1821))
    return 18
}
val f19: suspend () -> Int = f19@{
    intArrayOf(4, 5).forEach { i1873 ->
        l1874@ for (i1874 in 0 until 3) {
            l1879@ for (i1879 in 0..n(1880)!! % 3) {
                t(listOf(n(1884).let { if (it == null) continue@l1879; it + i1874 }, (i1874 + p(1891) * 2) % 97).last())
                t(f3(p(1894), 7, i1879))
                val o1897 = box(1897)
                o1897.v = intArrayOf(Pair(p(1900), i1873).second, g(7, p(1904)))[(when (2 % 3) { 0 -> p(1907); 1 -> p(1908); else -> break@l1874 }) % 2]
                o1897.w[(n(1913) ?: break@l1879) % 3] += box(1917).put(f3(p(1919), p(1920), i1874), Pair(0, i1874).second).v.toLong()
                t(o1897.v); t(o1897.w[0] + o1897.w[1] + o1897.w[2])
            }
        }
        var i1925 = 0
        l1925@ while (i1925++ < 2) {
            require(c(1926) || c(1927))
        }
        val a1927 = (try { p(1929) } catch (e: Boom) { t(e.message); i1873 })
    }
    t(n(1932)!!)
    val a1933 = g(p(1935), s(1934))
    if (c(1936)) {
        l1937@ for (i1937 in listOf(1, 2)) {
            val a1942 = (if (c(1943) && 2 > (n(1945) ?: return@f19 a1933)) a1933 else 2)
            if (c(1951)) {
                val a1952 = (g(i1937, 4) + g(a1933, a1933) * 2) % 97
                var b1960 = (n(1962) ?: return@f19 a1952)
                val r1966 = IntArray(3)
                r1966[(n(1968) ?: break@l1937) % 3] += (n(1973) ?: throw Boom("x1976"))
                t(r1966[0] + r1966[1] * 2 + r1966[2] * 3)
            } else {
                val o1978 = box(1978)
                o1978.v = g((if (c(1980)) p(1981) else p(1982)).toLong(), chk(c(1983), a1942) { "m1983" }).toInt()
                o1978.w[(if (c(1985)) 0 else i1937) % 3] += (try { listOf(i1937, p(1991)).last() } catch (e: Boom) { t(e.message); box(1992).put(p(1993), i1937).v }).toLong()
                t(o1978.v); t(o1978.w[0] + o1978.w[1] + o1978.w[2])
            }
            var b1995 = early(p(1997)) { x1996 -> f2(x1996, p(1998)) }
        }
        check(c(1999) || c(2000))
        val a2000 = ("${a1933}-${a1933}".length + box(2005).put(a1933, p(2007)).v * 2) % 97
    } else {
        val o2008 = box(2008)
        o2008.v += g(p(2010), s(2009))
        o2008.w[(if (c(2011)) s2(a1933, 1) else throw Boom("x2017")) % 3] += (if (c(2019)) 7 else 9).toLong()
        t(o2008.v); t(o2008.w[0] + o2008.w[1] + o2008.w[2])
    }
    19
}
suspend fun f20(): Int {
    t(n(2023)!!)
    t((if (c(2025)) p(2026) else throw Boom("x2029")))
    var i2030 = 0
    l2030@ while (i2030++ < 3) {
        val r2031 = IntArray(3)
        r2031[(try { 5 } catch (e: Boom) { t(e.message); p(2034) }) % 3] += intArrayOf(p(2036), p(2037))[i2030 % 2]
        t(r2031[0] + r2031[1] * 2 + r2031[2] * 3)
        if (c(2039)) {
            if (c(2040)) {
                val r2041 = IntArray(3)
                r2041[(n(2043) ?: continue@l2030) % 3] += early(i2030) { x2048 -> f2(x2048, 1) }
                t(r2041[0] + r2041[1] * 2 + r2041[2] * 3)
                val a2051 = f2((n(2054) ?: p(2056)), Pair(p(2058), 9).second)
            } else {
                var b2060 = (if (c(2061)) p(2062) else p(2063))
            }
        } else {
            val r2064 = IntArray(3)
            r2064[s2(3, 3) % 3] = box(2068).sput((if (c(2069) && p(2070) > (sn(2072) ?: continue@l2030)) 8 else i2030)).v
            t(r2064[0] + r2064[1] * 2 + r2064[2] * 3)
        }
        val r2078 = IntArray(3)
        r2078[g(s(2080).toLong(), Pair(p(2082), p(2083)).second).toInt() % 3] += run { if (c(2084)) return@run f2(i2030, 6); s2(1, p(2090)) }
        t(r2078[0] + r2078[1] * 2 + r2078[2] * 3)
    }
    val o2091 = box(2091)
    o2091.v = (n(2093) ?: throw Boom("x2097"))
    o2091.w[g((n(2100) ?: throw Boom("x2104")), s2(4, p(2107))) % 3] += s2(5, p(2110)).toLong()
    t(o2091.v); t(o2091.w[0] + o2091.w[1] + o2091.w[2])
    return 20
}
suspend fun f21(): Int {
    val r2111 = IntArray(3)
    r2111[box(2112).sput(p(2113)).v % 3] += V(9).plus2(p(2116), 1)
    t(r2111[0] + r2111[1] * 2 + r2111[2] * 3)
    l2118@ for (i2118 in listOf(1, 2)) {
        l2126@ for (i2126 in 0..g(i2118, p(2129)) % 3) {
            var b2130 = (n(2132) ?: continue@l2126)
            val r2137 = IntArray(3)
            r2137[n(2139).let { if (it == null) break@l2118; it + b2130 } % 3] = listOf(i2118, i2126).last()
            t(r2137[0] + r2137[1] * 2 + r2137[2] * 3)
            require(c(2148) || c(2149))
        }
        t((if (c(2150)) (when (7 % 3) { 0 -> 4; 1 -> 5; else -> continue@l2118 }) else (n(2159) ?: 1)))
    }
    var b2161 = chk(c(2162), p(2163)) { "m2162" }
    var b2164 = listOf((0 + b2161 * 2) % 97, (n(2170) ?: return p(2173))).last()
    return 21
}
suspend fun f22(): Int {
    val a2175 = (n(2177) ?: return 6)
    val r2183 = IntArray(3)
    r2183[early(p(2185)) { x2184 -> f2(x2184, p(2186)) } % 3] += V(p(2188)).plus2(p(2189), p(2190))
    t(r2183[0] + r2183[1] * 2 + r2183[2] * 3)
    if (c(2191)) {
        t((n(2194) ?: 7))
    } else {
        require(c(2197) || c(2198)) { t(9); 1 }
    }
    if (c(2198)) {
        val o2199 = box(2199)
        o2199.v = (when (listOf(4, 8).last() % 3) { 0 -> g(0, a2175); 1 -> (n(2208) ?: return p(2211)); else -> throw Boom("x2215") })
        o2199.w[n(2217)!! % 3] += f2(a2175, a2175).toLong()
        t(o2199.v); t(o2199.w[0] + o2199.w[1] + o2199.w[2])
    } else {
        t(V(a2175).plus2(p(2224), p(2225)))
    }
    return 22
}
val f23: suspend () -> Int = f23@{
    t((when (p(2228) % 3) { 0 -> 9; 1 -> 8; else -> return@f23 p(2231) }))
    t(Pair(f3(7, 5, p(2239)), g(p(2241).toLong(), p(2242)).toInt()).second)
    if (c(2243)) {
        val r2244 = IntArray(3)
        r2244[(intArrayOf(p(2247), p(2248))[1 % 2] + (if (c(2250)) 1 else throw Boom("x2254")) * 2) % 97 % 3] += V(g(p(2257), 2)).plus2((n(2260) ?: return@f23 7), n(2264)!!)
        t(r2244[0] + r2244[1] * 2 + r2244[2] * 3)
    } else {
        if (c(2265)) {
            if (c(2266)) {
                require(c(2267) || c(2268)) { t(9); 1 }
                val r2268 = IntArray(3)
                r2268[n(2269)!! % 3] = (if (c(2270) && Pair(p(2272), p(2273)).second > (n(2274) ?: return@f23 6)) f2(1, 9) else g(p(2283).toLong(), p(2284)).toInt())
                t(r2268[0] + r2268[1] * 2 + r2268[2] * 3)
            } else {
                var b2285 = "${6}-${2}".length
            }
            t((n(2291) ?: return@f23 3))
            t(g(f3(0, 4, p(2301)), (if (c(2302)) p(2303) else return@f23 p(2304))))
        } else {
            repeat(3) { i2307 ->
                t(listOf(V(0).plus2(3, 6), "${p(2315)}-${i2307}".length).last())
                val a2317 = (try { i2307 } catch (e: Boom) { t(e.message); i2307 })
                var b2321 = g(f2(a2317, 8), n(2326)!!)
            }
        }
    }
    l2327@ for (i2327 in 1..2) {
        var b2331 = (n(2333) ?: break@l2327)
        t(f2(b2331, run { b2331 = 0; b2331 + 1 }))
        if (c(2340)) {
            val r2341 = IntArray(3)
            r2341[(i2327 + i2327 * 2) % 97 % 3] = f2(b2331, run { b2331 = p(2346); b2331 + 1 })
            t(r2341[0] + r2341[1] * 2 + r2341[2] * 3)
        } else {
            if (c(2347)) {
                t(g(b2331.toLong(), b2331).toInt())
                val a2352 = f3(b2331, b2331++, 0)
            } else {
                val o2355 = box(2355)
                o2355.v = (n(2357) ?: break@l2327)
                o2355.w[(if (c(2361) && b2331 > (n(2363) ?: throw Boom("x2366"))) p(2367) else p(2368)) % 3] += (if (c(2369)) (when (b2331 % 3) { 0 -> i2327; 1 -> i2327; else -> continue@l2327 }) else break@l2327).toLong()
                t(o2355.v); t(o2355.w[0] + o2355.w[1] + o2355.w[2])
            }
        }
    }
    23
}
suspend fun f24(): Int {
    if (c(2381)) {
        val a2382 = intArrayOf((3 + 0 * 2) % 97, (if (c(2387) && 8 > (n(2389) ?: return 1)) 1 else 6))[n(2397).let { if (it == null) return 6; it + 2 } % 2]
    } else {
        t(g(chk(c(2405), p(2406)) { "m2405" }, f2(5, 7)))
    }
    l2410@ for (i2410 in 0 until 2) {
        try {
            val a2415 = n(2416)!!
            l2417@ for (i2417 in listOf(1, 2)) {
                var b2420 = intArrayOf(4, 6)[5 % 2]
            }
            l2425@ for (i2425 in 1..3) {
                val a2429 = Pair(0, p(2432)).second
                val r2433 = IntArray(3)
                r2433[g(a2429, a2415) % 3] = run { if (c(2437)) return@run a2429; 9 }
                t(r2433[0] + r2433[1] * 2 + r2433[2] * 3)
                val a2440 = (if (c(2441) && i2425 > (n(2443) ?: throw Boom("x2447"))) a2429 else 9)
            }
        } catch (e: Boom) { t(e.message) }
    }
    l2450@ for (i2450 in 2 downTo 1) {
        t(V(run { if (c(2457)) return@run 4; p(2459) }).plus2((when (p(2461) % 3) { 0 -> 7; 1 -> 5; else -> continue@l2450 }), (9 + p(2469) * 2) % 97))
        val r2470 = IntArray(3)
        r2470[(i2450 + p(2473) * 2) % 97 % 3] += (if (c(2474)) chk(c(2475), i2450) { "m2475" } else break@l2450)
        t(r2470[0] + r2470[1] * 2 + r2470[2] * 3)
    }
    val a2481 = early(f2(2, 1)) { x2482 -> f2(x2482, box(2486).sput(6).v) }
    return 24
}
suspend fun f25(): Int {
    l2488@ for (i2488 in 1..2) {
        t((if (c(2492)) p(2493) else continue@l2488))
        val a2497 = V(p(2499)).plus2(p(2500), 5)
    }
    val a2502 = (sn(2505) ?: throw Boom("x2508"))
    val a2510 = intArrayOf(0, p(2513))[a2502 % 2]
    try {
        l2516@ for (i2516 in intArrayOf(3, 4)) {
            try {
                val a2520 = early(listOf(5, p(2524)).last()) { x2521 -> f2(x2521, chk(c(2525), i2516) { "m2525" }) }
                t(s(2528))
            } catch (e: Boom) { t(e.message) } finally { t("f2519") }
            t(intArrayOf(listOf(i2516, i2516).last(), g(a2502, a2510))[run { if (c(2537)) return@run a2502; a2510 } % 2])
            var b2540 = (when ((n(2543) ?: a2502) % 3) { 0 -> f2(a2510, a2502); 1 -> s(2549); else -> throw Boom("x2552") })
        }
        l2554@ for (i2554 in 0 until 3) {
            l2557@ for (i2557 in 0.."${a2510}-${a2502}".length % 3) {
                val a2561 = (if (c(2562) && i2554 > (n(2564) ?: throw Boom("x2568"))) a2510 else i2554)
            }
            t(s(2572))
            t(g(a2502, s(2574)))
        }
        var b2576 = n(2577)!!
    } catch (e: Boom) { t(e.message) }
    return 25
}
suspend fun f26(): Int {
    l2578@ for (i2578 in intArrayOf(3, 4)) {
        if (c(2583)) {
            if (c(2584)) {
                val a2585 = (p(2587) + 7 * 2) % 97
                val r2589 = IntArray(3)
                r2589[sn(2592).let { if (it == null) continue@l2578; it + 6 } % 3] = f2(p(2599), i2578)
                t(r2589[0] + r2589[1] * 2 + r2589[2] * 3)
                require(c(2601) || c(2602)) { t(9); 1 }
            } else {
                var b2602 = n(2603)!!
            }
            t(n(2606).let { if (it == null) return p(2611); it + 0 })
            require(c(2613) || c(2614)) { t(9); 1 }
        } else {
            val a2614 = early(s(2616)) { x2615 -> f2(x2615, (if (c(2617) && p(2618) > (sn(2620) ?: break@l2578)) 6 else 6)) }
        }
        val r2626 = IntArray(3)
        r2626[(n(2628) ?: return p(2631)) % 3] += box(2634).sput(s2(p(2636), i2578)).v
        t(r2626[0] + r2626[1] * 2 + r2626[2] * 3)
    }
    val a2638 = chk(c(2639), s2(6, 3)) { "m2639" }
    l2643@ for (i2643 in intArrayOf(3, 4)) {
        var i2647 = 0
        l2647@ while (i2647++ < 2) {
            t(n(2650).let { if (it == null) continue@l2643; it + p(2654) })
            l2655@ for (i2655 in 0 until 2) {
                require(c(2659) || c(2660)) { t(9); 1 }
                t(n(2661)!!)
                require(c(2662) || c(2663))
            }
            l2663@ for (i2663 in 2 downTo 1) {
                val a2669 = (n(2671) ?: i2647)
            }
        }
        l2673@ for (i2673 in 0..(n(2675) ?: return 3) % 3) {
            val a2679 = n(2680)!!
        }
    }
    if (c(2681)) {
        l2682@ for (i2682 in 2 downTo 1) {
            l2684@ for (i2684 in 3 downTo 1) {
                var b2688 = chk(c(2689), 6) { "m2689" }
                b2688 += chk(c(2692), b2688) { "m2692" }
            }
        }
        try {
            try {
                val a2696 = n(2697)!!
                t((n(2700) ?: return a2696))
            } catch (e: Boom) { t(e.message) } finally { t("f2695") }
        } catch (e: Boom) { t(e.message) }
        val o2705 = box(2705)
        o2705.v = early(s2(a2638, a2638)) { x2706 -> f2(x2706, (if (c(2710)) a2638 else return 3)) }
        o2705.w[(try { p(2716) } catch (e: Boom) { t(e.message); p(2717) }) % 3] += s2(g(6, s(2719)), g(p(2722).toLong(), a2638).toInt()).toLong()
        t(o2705.v); t(o2705.w[0] + o2705.w[1] + o2705.w[2])
    } else {
        l2724@ for (i2724 in 0 until 2) {
            t((n(2729) ?: continue@l2724))
            if (c(2735)) {
                val a2736 = ((n(2739) ?: 3) + (if (c(2742)) i2724 else i2724) * 2) % 97
                var b2745 = n(2746)!!
            } else {
                var b2747 = box(2748).put(a2638, i2724).v
            }
        }
    }
    return 26
}
val f27: suspend () -> Int = f27@{
    var b2751 = box(2752).put(chk(c(2753), p(2754)) { "m2753" }, intArrayOf(p(2756), p(2757))[p(2758) % 2]).v
    require(c(2759) || c(2760))
    val o2760 = box(2760)
    o2760.v += g(box(2762).sput(9).v, f3(b2751, b2751++, 5))
    o2760.w["${f3(b2751, b2751++, p(2768))}-${f3(b2751, 6, p(2772))}".length % 3] += "${f2(b2751, run { b2751 = p(2775); b2751 + 1 })}-${(if (c(2776)) 2 else b2751)}".length.toLong()
    t(o2760.v); t(o2760.w[0] + o2760.w[1] + o2760.w[2])
    val r2779 = IntArray(3)
    r2779[early(f2(2, b2751)) { x2780 -> f2(x2780, f2(p(2785), p(2786))) } % 3] += (if (c(2787) && (if (c(2788) && p(2789) > (sn(2791) ?: return@f27 p(2792))) b2751 else 3) > (n(2797) ?: return@f27 p(2800))) box(2803).sput(p(2804)).v else (if (c(2805)) p(2806) else b2751))
    t(r2779[0] + r2779[1] * 2 + r2779[2] * 3)
    27
}
suspend fun f28(): Int {
    val a2808 = (sn(2811) ?: return 0)
    val a2815 = (try { Pair(a2808, p(2819)).second } catch (e: Boom) { t(e.message); (if (c(2820) && 9 > (n(2822) ?: throw Boom("x2825"))) p(2826) else p(2827)) })
    l2828@ for (i2828 in 0 until 3) {
        val o2832 = box(2832)
        o2832.v += "${i2828}-${a2815}".length
        o2832.w[early(Pair(i2828, a2815).second) { x2836 -> f2(x2836, (if (c(2840) && a2808 > (n(2842) ?: break@l2828)) a2808 else a2815)) } % 3] += f2(box(2849).put(a2808, p(2851)).v, run { if (c(2852)) return@run a2815; i2828 }).toLong()
        t(o2832.v); t(o2832.w[0] + o2832.w[1] + o2832.w[2])
        t(run { if (c(2856)) return@run (n(2858) ?: return p(2859)); (a2815 + i2828 * 2) % 97 })
        var b2865 = early(a2808) { x2866 -> f2(x2866, a2808) }
    }
    val o2869 = box(2869)
    o2869.v += V(a2815).plus2(a2815, p(2873))
    o2869.w[s2((n(2876) ?: throw Boom("x2880")), (if (c(2881) && a2815 > (n(2883) ?: return p(2885))) a2808 else a2815)) % 3] += f3(a2815, p(2892), a2808).toLong()
    t(o2869.v); t(o2869.w[0] + o2869.w[1] + o2869.w[2])
    return 28
}
suspend fun f29(): Int {
    val a2894 = early(6) { x2895 -> f2(x2895, 4) }
    l2898@ for (i2898 in intArrayOf(3, 4)) {
        check(c(2903) || c(2904)) { t(9); 1 }
        var i2904 = 0
        l2904@ while (i2904++ < 2) {
            var i2905 = 0
            l2905@ while (i2905++ < 3) {
                val a2906 = box(2907).put((if (c(2908)) i2904 else break@l2905), early(p(2914)) { x2913 -> f2(x2913, 5) }).v
                val o2916 = box(2916)
                o2916.v = n(2918).let { if (it == null) continue@l2905; it + p(2922) }
                o2916.w[n(2923)!! % 3] += early((a2906 + i2898 * 2) % 97) { x2924 -> f2(x2924, "${p(2929)}-${p(2930)}".length) }.toLong()
                t(o2916.v); t(o2916.w[0] + o2916.w[1] + o2916.w[2])
                val a2931 = n(2932)!!
            }
            l2933@ for (i2933 in 1..2) {
                require(c(2937) || c(2938)) { t(9); 1 }
                val a2938 = early(i2904) { x2939 -> f2(x2939, 2) }
            }
        }
        l2942@ for (i2942 in 0..(try { i2898 } catch (e: Boom) { t(e.message); i2898 }) % 3) {
            l2946@ for (i2946 in 0..(p(2948) + p(2949) * 2) % 97 % 3) {
                t(f3(p(2952), a2894, 4))
                require(c(2955) || c(2956)) { t(9); 1 }
                t(V(chk(c(2958), p(2959)) { "m2958" }).plus2((if (c(2960)) i2942 else i2946), run { if (c(2963)) return@run i2942; i2942 }))
            }
            repeat(2) { i2966 ->
                var b2967 = (n(2969) ?: i2898)
            }
        }
    }
    if (c(2971)) {
        t((if (c(2973)) g(p(2975).toLong(), a2894).toInt() else (if (c(2977) && p(2978) > (n(2979) ?: return 0)) a2894 else 2)))
        l2985@ for (i2985 in 1..3) {
            val a2989 = n(2991).let { if (it == null) return p(2992); it + a2894 }
            intArrayOf(4, 5).forEach { i2997 ->
                var b2998 = intArrayOf(i2997, a2894)[6 % 2]
                var b3003 = V(box(3005).put(a2989, i2985).v).plus2((n(3009) ?: p(3010)), V(p(3012)).plus2(5, a2989))
                val r3015 = IntArray(3)
                r3015[f2(b3003, b2998) % 3] = (try { i2997 } catch (e: Boom) { t(e.message); i2997 })
                t(r3015[0] + r3015[1] * 2 + r3015[2] * 3)
            }
            intArrayOf(4, 5).forEach { i3022 ->
                var b3023 = Pair((when (i3022 % 3) { 0 -> 2; 1 -> i2985; else -> continue@l2985 }), V(i3022).plus2(i3022, i2985)).second
            }
        }
        try {
            t(intArrayOf(run { if (c(3039)) return@run p(3040); p(3041) }, (if (c(3042)) a2894 else return a2894))[n(3047)!! % 2])
            t(chk(c(3049), a2894) { "m3049" })
            require(c(3051) || c(3052))
        } catch (e: Boom) { t(e.message) } finally { t("f3036") }
    } else {
        l3052@ for (i3052 in listOf(1, 2)) {
            val a3056 = (if (c(3057) && V(i3052).plus2(i3052, a2894) > (n(3062) ?: return p(3063))) (3 + p(3069) * 2) % 97 else g(i3052.toLong(), a2894).toInt())
        }
    }
    if (c(3073)) {
        l3074@ for (i3074 in 0..(if (c(3075) && 0 > (n(3077) ?: return 9)) a2894 else p(3082)) % 3) {
            val a3083 = (if (c(3084)) i3074 else 3)
            if (c(3087)) {
                val r3088 = IntArray(3)
                r3088[V(a3083).plus2(a2894, i3074) % 3] = (try { p(3094) } catch (e: Boom) { t(e.message); i3074 })
                t(r3088[0] + r3088[1] * 2 + r3088[2] * 3)
            } else {
                require(c(3096) || c(3097))
            }
            check(c(3097) || c(3098))
        }
        if (c(3098)) {
            times(2) { i3099 ->
                var b3100 = intArrayOf(4, a2894)[5 % 2]
                val a3105 = (try { (n(3108) ?: throw Boom("x3111")) } catch (e: Boom) { t(e.message); run { if (c(3112)) return@run b3100; i3099 } })
            }
        } else {
            l3115@ for (i3115 in 3 downTo 1) {
                require(c(3119) || c(3120)) { t(9); 1 }
                t((try { p(3122) } catch (e: Boom) { t(e.message); p(3123) }))
            }
        }
        l3124@ for (i3124 in 0..early(a2894) { x3125 -> f2(x3125, 0) } % 3) {
            l3128@ for (i3128 in 0 until 2) {
                t(box(3138).put(i3124, p(3140)).v)
                check(c(3141) || c(3142)) { t(9); 1 }
                val r3142 = IntArray(3)
                r3142[f3(2, p(3145), a2894) % 3] += intArrayOf((when (p(3149) % 3) { 0 -> a2894; 1 -> i3124; else -> return p(3153) }), early(i3124) { x3155 -> f2(x3155, i3128) })[(try { i3128 } catch (e: Boom) { t(e.message); i3128 }) % 2]
                t(r3142[0] + r3142[1] * 2 + r3142[2] * 3)
            }
            try {
                val o3162 = box(3162)
                o3162.v = (try { f2(p(3165), p(3166)) } catch (e: Boom) { t(e.message); (n(3168) ?: return p(3169)) })
                o3162.w[intArrayOf(8, i3124)[p(3175) % 2] % 3] += chk(c(3176), 9) { "m3176" }.toLong()
                t(o3162.v); t(o3162.w[0] + o3162.w[1] + o3162.w[2])
                val r3178 = IntArray(3)
                r3178[(when (n(3181).let { if (it == null) return 3; it + 2 } % 3) { 0 -> V(a2894).plus2(a2894, 5); 1 -> "${i3124}-${i3124}".length; else -> return i3124 }) % 3] = early((n(3199) ?: return 4)) { x3197 -> f2(x3197, (if (c(3203)) i3124 else p(3205))) }
                t(r3178[0] + r3178[1] * 2 + r3178[2] * 3)
                var b3206 = (n(3208) ?: return i3124)
            } catch (e: Boom) { t(e.message) }
            val r3212 = IntArray(3)
            r3212[(n(3214) ?: (if (c(3215) && a2894 > (n(3217) ?: break@l3124)) 5 else a2894)) % 3] = run { if (c(3223)) return@run 4; a2894 }
            t(r3212[0] + r3212[1] * 2 + r3212[2] * 3)
        }
    } else {
        val a3226 = early((n(3229) ?: return 6)) { x3227 -> f2(x3227, V(a2894).plus2(p(3235), p(3236))) }
    }
    pause()
    return 29
}
suspend fun f30(): Int {
    l3237@ for (i3237 in listOf(1, 2)) {
        var b3241 = early(p(3243)) { x3242 -> f2(x3242, 0) }
        val a3245 = (if (c(3246)) 0 else 7)
    }
    t(run { if (c(3250)) return@run p(3251); p(3252) })
    intArrayOf(4, 5).forEach { i3253 ->
        t((n(3256) ?: n(3258).let { if (it == null) throw Boom("x3261"); it + i3253 }))
    }
    t(V(8).plus2(6, p(3267)))
    return 30
}
val f31: suspend () -> Int = f31@{
    require(c(3268) || c(3269))
    var b3269 = (try { p(3271) } catch (e: Boom) { t(e.message); 5 })
    val a3273 = g(p(3275).toLong(), 5).toInt()
    times(2) { i3277 ->
        repeat(3) { i3278 ->
            var i3279 = 0
            l3279@ while (i3279++ < 3) {
                check(c(3280) || c(3281))
                val a3281 = n(3282)!!
            }
        }
        l3283@ for (i3283 in 0 until 3) {
            if (c(3287)) {
                var b3288 = (if (c(3289)) 6 else break@l3283)
            } else {
                val r3294 = IntArray(3)
                r3294[g(f2(b3269, run { b3269 = 7; b3269 + 1 }).toLong(), (i3277 + i3283 * 2) % 97).toInt() % 3] += (n(3302) ?: return@f31 a3273)
                t(r3294[0] + r3294[1] * 2 + r3294[2] * 3)
            }
            val o3307 = box(3307)
            o3307.v += f2((n(3310) ?: p(3311)), "${i3277}-${7}".length)
            o3307.w[f2(b3269, run { b3269 = 6; b3269 + 1 }) % 3] += (n(3318) ?: continue@l3283).toLong()
            t(o3307.v); t(o3307.w[0] + o3307.w[1] + o3307.w[2])
            l3322@ for (i3322 in 0..(when (i3283 % 3) { 0 -> i3283; 1 -> i3283; else -> throw Boom("x3329") }) % 3) {
                val r3330 = IntArray(3)
                r3330[n(3332).let { if (it == null) break@l3283; it + 6 } % 3] = (try { 0 } catch (e: Boom) { t(e.message); i3283 })
                t(r3330[0] + r3330[1] * 2 + r3330[2] * 3)
            }
        }
        val r3340 = IntArray(3)
        r3340[listOf(listOf(p(3343), p(3344)).last(), early(i3277) { x3345 -> f2(x3345, b3269) }).last() % 3] += Pair(p(3349), i3277).second
        t(r3340[0] + r3340[1] * 2 + r3340[2] * 3)
    }
    31
}
suspend fun f32(): Int {
    var i3351 = 0
    l3351@ while (i3351++ < 3) {
        if (c(3352)) {
            if (c(3353)) {
                t(Pair(9, 9).second)
            } else {
                var b3358 = (if (c(3359)) (try { 5 } catch (e: Boom) { t(e.message); i3351 }) else continue@l3351)
            }
            t(n(3369).let { if (it == null) break@l3351; it + 0 })
        } else {
            t(chk(c(3377), g(0.toLong(), p(3380)).toInt()) { "m3377" })
        }
    }
    val r3381 = IntArray(3)
    r3381[g(5, s(3382)) % 3] = Pair(g(7, 2), box(3388).sput(8).v).second
    t(r3381[0] + r3381[1] * 2 + r3381[2] * 3)
    t((if (c(3391)) p(3392) else p(3393)))
    t(run { if (c(3395)) return@run sn(3398).let { if (it == null) return 3; it + p(3402) }; run { if (c(3403)) return@run p(3404); p(3405) } })
    return 32
}
suspend fun f33(): Int {
    var b3406 = (if (c(3407)) (n(3409) ?: return p(3412)) else return 2)
    try {
        if (c(3419)) {
            val a3420 = "${n(3423).let { if (it == null) throw Boom("x3427"); it + b3406 }}-${(if (c(3429)) 2 else p(3431))}".length
        } else {
            val o3432 = box(3432)
            o3432.v = n(3434).let { if (it == null) throw Boom("x3438"); it + p(3440) }
            o3432.w[(try { s2(6, 7) } catch (e: Boom) { t(e.message); g(p(3446), 6) }) % 3] += (if (c(3448) && run { if (c(3449)) return@run b3406; b3406 } > (n(3452) ?: return p(3454))) (n(3459) ?: return b3406) else V(6).plus2(b3406, 2)).toLong()
            t(o3432.v); t(o3432.w[0] + o3432.w[1] + o3432.w[2])
        }
        val a3468 = early(p(3470)) { x3469 -> f2(x3469, 6) }
    } catch (e: Boom) { t(e.message) }
    if (c(3472)) {
        if (c(3473)) {
            val a3474 = run { if (c(3475)) return@run box(3476).sput(b3406).v; f3(b3406, p(3480), 7) }
            t(listOf(n(3484)!!, listOf(a3474, b3406).last()).last())
            l3488@ for (i3488 in 0 until 3) {
                val o3492 = box(3492)
                o3492.v = f2(a3474, b3406)
                o3492.w[V(i3488).plus2(a3474, 3) % 3] += early(b3406) { x3500 -> f2(x3500, 0) }.toLong()
                t(o3492.v); t(o3492.w[0] + o3492.w[1] + o3492.w[2])
            }
        } else {
            l3503@ for (i3503 in listOf(1, 2)) {
                val r3513 = IntArray(3)
                r3513[f3(b3406, b3406++, b3406) % 3] += (if (c(3516)) p(3517) else 7)
                t(r3513[0] + r3513[1] * 2 + r3513[2] * 3)
                var b3519 = (n(3521) ?: throw Boom("x3524"))
            }
        }
    } else {
        val o3525 = box(3525)
        o3525.v = "${p(3527)}-${b3406}".length
        o3525.w[g(s2(p(3531), b3406), g(p(3534).toLong(), p(3535)).toInt()) % 3] += (if (c(3536) && p(3537) > (n(3538) ?: return b3406)) p(3543) else b3406).toLong()
        t(o3525.v); t(o3525.w[0] + o3525.w[1] + o3525.w[2])
    }
    val o3545 = box(3545)
    o3545.v += g(run { if (c(3547)) return@run b3406; p(3549) }, s(3546))
    o3545.w[s(3550) % 3] += chk(c(3551), b3406) { "m3551" }.toLong()
    t(o3545.v); t(o3545.w[0] + o3545.w[1] + o3545.w[2])
    return 33
}
suspend fun f34(): Int {
    t(intArrayOf(9, p(3556))[p(3557) % 2])
    var b3558 = (when ((n(3561) ?: return 4) % 3) { 0 -> s2(7, p(3568)); 1 -> (n(3570) ?: throw Boom("x3574")); else -> return p(3578) })
    val a3579 = g(1.toLong(), b3558).toInt()
    val o3583 = box(3583)
    o3583.v += listOf(b3558, a3579).last()
    o3583.w[Pair(7, a3579).second % 3] += (if (c(3590) && a3579 > (n(3592) ?: return b3558)) p(3597) else b3558).toLong()
    t(o3583.v); t(o3583.w[0] + o3583.w[1] + o3583.w[2])
    return 34
}
val f35: suspend () -> Int = f35@{
    var b3599 = "${0}-${p(3602)}".length
    val a3603 = f3(b3599, b3599++, p(3605))
    var b3606 = listOf(0, a3603).last()
    val o3610 = box(3610)
    o3610.v += box(3611).put(chk(c(3612), a3603) { "m3612" }, V(p(3615)).plus2(p(3616), 8)).v
    o3610.w[early((b3599 + a3603 * 2) % 97) { x3618 -> f2(x3618, f2(b3606, run { b3606 = p(3623); b3606 + 1 })) } % 3] += (n(3625) ?: return@f35 8).toLong()
    t(o3610.v); t(o3610.w[0] + o3610.w[1] + o3610.w[2])
    35
}
suspend fun f36(): Int {
    l3629@ for (i3629 in 0 until 2) {
        check(c(3633) || c(3634))
        if (c(3634)) {
            times(3) { i3635 ->
                t((n(3638) ?: continue@l3629))
                var b3643 = intArrayOf(i3629, i3635)[i3629 % 2]
                b3643 = chk(c(3649), i3629) { "m3649" }
            }
        } else {
            l3651@ for (i3651 in 0..Pair(i3629, i3629).second % 3) {
                val a3655 = "${p(3657)}-${i3629}".length
            }
        }
        try {
            l3660@ for (i3660 in 0..(sn(3663) ?: throw Boom("x3666")) % 3) {
                val r3667 = IntArray(3)
                r3667[n(3668)!! % 3] = "${n(3670)!!}-${"${i3660}-${i3660}".length}".length
                t(r3667[0] + r3667[1] * 2 + r3667[2] * 3)
            }
            var b3674 = g(g(0.toLong(), p(3678)).toInt(), listOf(i3629, 7).last())
        } catch (e: Boom) { t(e.message) }
    }
    if (c(3682)) {
        times(3) { i3683 ->
            l3684@ for (i3684 in 1..3) {
                val o3693 = box(3693)
                o3693.v += (n(3695) ?: Pair(8, 1).second)
                o3693.w[listOf(g(i3683.toLong(), i3684).toInt(), n(3703)!!).last() % 3] += box(3704).put(f2(p(3706), i3684), (when (i3684 % 3) { 0 -> 9; 1 -> i3684; else -> continue@l3684 })).v.toLong()
                t(o3693.v); t(o3693.w[0] + o3693.w[1] + o3693.w[2])
            }
            if (c(3715)) {
                t(listOf(Pair(p(3719), 2).second, (if (c(3721)) i3683 else throw Boom("x3725"))).last())
            } else {
                val a3726 = Pair(box(3728).put(p(3729), p(3730)).v, listOf(i3683, i3683).last()).second
            }
        }
        val o3734 = box(3734)
        o3734.v = n(3735)!!
        o3734.w[(when (f2(p(3738), 8) % 3) { 0 -> V(0).plus2(p(3742), p(3743)); 1 -> intArrayOf(p(3745), p(3746))[9 % 2]; else -> return 1 }) % 3] += box(3752).put(p(3753), p(3754)).v.toLong()
        t(o3734.v); t(o3734.w[0] + o3734.w[1] + o3734.w[2])
    } else {
        val a3755 = f3(p(3757), 6, p(3759))
    }
    l3760@ for (i3760 in 0..(try { p(3762) } catch (e: Boom) { t(e.message); 5 }) % 3) {
        require(c(3764) || c(3765)) { t(9); 1 }
    }
    var b3765 = intArrayOf(p(3767), 6)[p(3769) % 2]
    return 36
}
suspend fun f37(): Int {
    try {
        t((sn(3774) ?: return 3))
        t(box(3780).put(box(3781).sput(p(3782)).v, s2(p(3784), 4)).v)
        if (c(3786)) {
            var b3787 = sn(3790).let { if (it == null) return p(3791); it + 2 }
            if (c(3795)) {
                check(c(3796) || c(3797)) { t(9); 1 }
            } else {
                val o3797 = box(3797)
                o3797.v += box(3798).sput(b3787).v
                o3797.w[g(box(3801).sput(b3787).v.toLong(), listOf(b3787, p(3805)).last()).toInt() % 3] += V(run { if (c(3807)) return@run b3787; 1 }).plus2(s(3810), "${b3787}-${b3787}".length).toLong()
                t(o3797.v); t(o3797.w[0] + o3797.w[1] + o3797.w[2])
            }
        } else {
            var i3814 = 0
            l3814@ while (i3814++ < 3) {
                t((if (c(3816)) i3814 else continue@l3814))
                t((when (box(3823).put(9, 4).v % 3) { 0 -> g(p(3827), s(3826)); 1 -> (if (c(3828) && p(3829) > (sn(3831) ?: throw Boom("x3834"))) i3814 else i3814); else -> break@l3814 }))
                val a3841 = early(n(3843)!!) { x3842 -> f2(x3842, f3(3, i3814, 8)) }
            }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f3770") }
    var b3848 = (n(3850) ?: p(3852))
    if (c(3853)) {
        l3854@ for (i3854 in 0..run { if (c(3855)) return@run p(3856); b3848 } % 3) {
            val a3858 = (try { i3854 } catch (e: Boom) { t(e.message); i3854 })
            b3848 = n(3863)!!
        }
        l3864@ for (i3864 in intArrayOf(3, 4)) {
            try {
                require(c(3868) || c(3869)) { t(9); 1 }
                val a3869 = g(p(3871), 3)
            } catch (e: Boom) { t(e.message) }
            try {
                var b3874 = f3(b3848, b3848++, p(3876))
            } catch (e: Boom) { t(e.message) }
            if (c(3877)) {
                check(c(3878) || c(3879))
                val a3879 = (b3848 + b3848 * 2) % 97
                var b3883 = (i3864 + a3879 * 2) % 97
            } else {
                b3848 += (f2(b3848, run { b3848 = p(3890); b3848 + 1 }) + (when (i3864 % 3) { 0 -> 7; 1 -> i3864; else -> break@l3864 }) * 2) % 97
            }
        }
    } else {
        val o3898 = box(3898)
        o3898.v = chk(c(3899), b3848) { "m3899" }
        o3898.w[(g(2, b3848) + s2(9, p(3907)) * 2) % 97 % 3] += Pair(Pair(p(3910), p(3911)).second, chk(c(3912), 3) { "m3912" }).second.toLong()
        t(o3898.v); t(o3898.w[0] + o3898.w[1] + o3898.w[2])
    }
    var i3914 = 0
    l3914@ while (i3914++ < 2) {
        val r3915 = IntArray(3)
        r3915[f3(b3848, b3848++, b3848) % 3] = run { if (c(3918)) return@run f2(b3848, run { b3848 = 4; b3848 + 1 }); (n(3922) ?: continue@l3914) }
        t(r3915[0] + r3915[1] * 2 + r3915[2] * 3)
        l3927@ for (i3927 in intArrayOf(3, 4)) {
            if (c(3935)) {
                val a3936 = g(Pair(i3914, i3927).second.toLong(), g(b3848.toLong(), i3914).toInt()).toInt()
                val r3944 = IntArray(3)
                r3944[(if (c(3945)) g(b3848.toLong(), p(3948)).toInt() else "${p(3950)}-${b3848}".length) % 3] = f2(g(a3936, i3927), early(i3927) { x3956 -> f2(x3956, i3927) })
                t(r3944[0] + r3944[1] * 2 + r3944[2] * 3)
            } else {
                val r3959 = IntArray(3)
                r3959[f2(b3848, b3848) % 3] += Pair(i3927, i3927).second
                t(r3959[0] + r3959[1] * 2 + r3959[2] * 3)
            }
            val r3966 = IntArray(3)
            r3966[box(3967).put(p(3968), p(3969)).v % 3] = early(i3927) { x3970 -> f2(x3970, b3848) }
            t(r3966[0] + r3966[1] * 2 + r3966[2] * 3)
        }
    }
    return 37
}
suspend fun f38(): Int {
    l3973@ for (i3973 in intArrayOf(3, 4)) {
        l3977@ for (i3977 in 3 downTo 1) {
            val a3982 = n(3983)!!
            if (c(3984)) {
                val o3985 = box(3985)
                o3985.v = Pair(a3982, a3982).second
                o3985.w[n(3990).let { if (it == null) throw Boom("x3993"); it + i3977 } % 3] += n(3997).let { if (it == null) return p(3998); it + i3977 }.toLong()
                t(o3985.v); t(o3985.w[0] + o3985.w[1] + o3985.w[2])
                t(g(i3977.toLong(), i3973).toInt())
            } else {
                val a4006 = (if (c(4007)) (n(4009) ?: continue@l3977) else intArrayOf(a3982, i3977)[i3973 % 2])
            }
        }
        l4017@ for (i4017 in listOf(1, 2)) {
            l4021@ for (i4021 in listOf(1, 2)) {
                val r4026 = IntArray(3)
                r4026[n(4028).let { if (it == null) continue@l4021; it + i4021 } % 3] = "${i4021}-${i4021}".length
                t(r4026[0] + r4026[1] * 2 + r4026[2] * 3)
                val a4036 = "${p(4038)}-${i4017}".length
            }
            val a4040 = intArrayOf(i3973, i3973)[p(4044) % 2]
            val a4045 = n(4047).let { if (it == null) break@l3973; it + i4017 }
        }
    }
    val r4052 = IntArray(3)
    r4052[(n(4054) ?: return p(4056)) % 3] += f3(Pair(1, 7).second, n(4064)!!, f2(3, 3))
    t(r4052[0] + r4052[1] * 2 + r4052[2] * 3)
    val a4068 = f2(p(4070), p(4071))
    var i4072 = 0
    l4072@ while (i4072++ < 3) {
        check(c(4073) || c(4074)) { t(9); 1 }
        l4074@ for (i4074 in 0..listOf(a4068, p(4077)).last() % 3) {
            val a4078 = intArrayOf("${i4072}-${i4072}".length, "${a4068}-${a4068}".length)[(n(4087) ?: continue@l4074) % 2]
            var i4091 = 0
            l4091@ while (i4091++ < 3) {
                val a4092 = (if (c(4093) && a4078 > (n(4095) ?: return i4074)) p(4099) else p(4100))
            }
        }
        val r4101 = IntArray(3)
        r4101[(if (c(4102)) a4068 else p(4104)) % 3] = (if (c(4105)) n(4106)!! else (try { a4068 } catch (e: Boom) { t(e.message); i4072 }))
        t(r4101[0] + r4101[1] * 2 + r4101[2] * 3)
    }
    return 38
}
val f39: suspend () -> Int = f39@{
    var b4110 = (when (p(4112) % 3) { 0 -> p(4113); 1 -> 0; else -> return@f39 p(4116) })
    if (c(4118)) {
        val o4119 = box(4119)
        o4119.v += g("${4}-${7}".length.toLong(), (try { p(4125) } catch (e: Boom) { t(e.message); b4110 })).toInt()
        o4119.w[run { if (c(4127)) return@run (sn(4130) ?: return@f39 p(4132)); (p(4135) + 3 * 2) % 97 } % 3] += n(4138).let { if (it == null) return@f39 4; it + b4110 }.toLong()
        t(o4119.v); t(o4119.w[0] + o4119.w[1] + o4119.w[2])
        val a4144 = intArrayOf(p(4146), p(4147))[b4110 % 2]
        if (c(4149)) {
            l4150@ for (i4150 in listOf(1, 2)) {
                val r4154 = IntArray(3)
                r4154[chk(c(4155), b4110) { "m4155" } % 3] = Pair(f3(b4110, b4110++, a4144), s2(p(4161), i4150)).second
                t(r4154[0] + r4154[1] * 2 + r4154[2] * 3)
            }
            l4163@ for (i4163 in 0 until 2) {
                t((if (c(4168)) listOf(p(4170), i4163).last() else chk(c(4172), 3) { "m4172" }))
                val a4174 = g((when (a4144 % 3) { 0 -> 6; 1 -> a4144; else -> break@l4163 }), "${i4163}-${a4144}".length)
            }
            val o4186 = box(4186)
            o4186.v += g(b4110, a4144)
            o4186.w[(n(4191) ?: p(4193)) % 3] += g(p(4195).toLong(), b4110).toInt().toLong()
            t(o4186.v); t(o4186.w[0] + o4186.w[1] + o4186.w[2])
        } else {
            var b4197 = chk(c(4198), box(4199).sput(2).v) { "m4198" }
        }
    } else {
        l4201@ for (i4201 in 0 until 3) {
            var i4208 = 0
            l4208@ while (i4208++ < 2) {
                val a4209 = Pair(7, i4208).second
                check(c(4213) || c(4214))
                t(Pair(box(4216).put(p(4217), p(4218)).v, listOf(i4208, a4209).last()).second)
            }
            l4222@ for (i4222 in intArrayOf(3, 4)) {
                val a4226 = n(4227)!!
                b4110 = run { if (c(4229)) return@run f2(b4110, run { b4110 = i4201; b4110 + 1 }); g(p(4233).toLong(), i4201).toInt() }
            }
        }
    }
    l4235@ for (i4235 in 3 downTo 1) {
        try {
            l4239@ for (i4239 in 1..3) {
                b4110 = (if (c(4244) && g(i4235.toLong(), i4235).toInt() > (n(4248) ?: return@f39 i4235)) (n(4254) ?: i4235) else f3(b4110, b4110++, i4235))
                val a4258 = n(4260).let { if (it == null) return@f39 i4235; it + i4239 }
                t((n(4267) ?: return@f39 2))
            }
        } catch (e: Boom) { t(e.message) } finally { t("f4238") }
    }
    b4110 = f2(b4110, run { b4110 = s2(6, 6); b4110 + 1 })
    39
}
suspend fun f40(): Int {
    var b4276 = (g(7, s(4278)) + g(6, s(4280)) * 2) % 97
    intArrayOf(4, 5).forEach { i4282 ->
        l4283@ for (i4283 in listOf(1, 2)) {
            val a4287 = g(3, p(4290))
            val a4291 = f3(a4287, p(4294), a4287)
        }
    }
    var b4296 = (n(4298) ?: return 5)
    if (c(4303)) {
        check(c(4304) || c(4305)) { t(9); 1 }
    } else {
        t(Pair(p(4307), b4296).second)
    }
    return 40
}
suspend fun f41(): Int {
    val r4309 = IntArray(3)
    r4309[box(4310).put("${7}-${p(4313)}".length, early(7) { x4314 -> f2(x4314, 2) }).v % 3] += (if (c(4317)) p(4318) else return 5)
    t(r4309[0] + r4309[1] * 2 + r4309[2] * 3)
    repeat(2) { i4322 ->
        var i4323 = 0
        l4323@ while (i4323++ < 3) {
            l4324@ for (i4324 in listOf(1, 2)) {
                check(c(4328) || c(4329)) { t(9); 1 }
                val o4329 = box(4329)
                o4329.v = V(i4322).plus2(3, i4323)
                o4329.w[(n(4335) ?: i4323) % 3] += "${i4324}-${i4323}".length.toLong()
                t(o4329.v); t(o4329.w[0] + o4329.w[1] + o4329.w[2])
                val a4340 = run { if (c(4341)) return@run intArrayOf(p(4343), i4324)[i4323 % 2]; intArrayOf(i4322, 1)[7 % 2] }
            }
        }
        if (c(4350)) {
            val a4351 = (n(4353) ?: return 2)
            val a4358 = (n(4360) ?: return p(4362))
            if (c(4364)) {
                val a4365 = g((if (c(4367)) p(4368) else p(4369)).toLong(), (n(4371) ?: return 7)).toInt()
                require(c(4375) || c(4376)) { t(9); 1 }
            } else {
                require(c(4376) || c(4377)) { t(9); 1 }
            }
        } else {
            if (c(4377)) {
                t((i4322 + 7 * 2) % 97)
            } else {
                val o4382 = box(4382)
                o4382.v = chk(c(4383), box(4384).put(0, p(4386)).v) { "m4383" }
                o4382.w[f3(p(4388), i4322, 4) % 3] += intArrayOf(i4322, p(4393))[p(4394) % 2].toLong()
                t(o4382.v); t(o4382.w[0] + o4382.w[1] + o4382.w[2])
            }
        }
    }
    intArrayOf(4, 5).forEach { i4395 ->
        require(c(4396) || c(4397)) { t(9); 1 }
        l4397@ for (i4397 in 0.."${i4395}-${p(4400)}".length % 3) {
            var b4401 = box(4402).put((try { i4395 } catch (e: Boom) { t(e.message); 0 }), (n(4407) ?: continue@l4397)).v
            l4411@ for (i4411 in 3 downTo 1) {
                val r4415 = IntArray(3)
                r4415[f2(b4401, i4395) % 3] = (if (c(4419)) (n(4421) ?: i4397) else continue@l4397)
                t(r4415[0] + r4415[1] * 2 + r4415[2] * 3)
            }
        }
        val o4427 = box(4427)
        o4427.v += (if (c(4428) && p(4429) > (n(4430) ?: return p(4431))) p(4434) else i4395)
        o4427.w[Pair(i4395, 7).second % 3] += chk(c(4439), early(p(4441)) { x4440 -> f2(x4440, p(4442)) }) { "m4439" }.toLong()
        t(o4427.v); t(o4427.w[0] + o4427.w[1] + o4427.w[2])
    }
    val r4443 = IntArray(3)
    r4443[g(p(4445).toLong(), p(4446)).toInt() % 3] = (if (c(4447) && 9 > (n(4449) ?: return p(4451))) p(4453) else p(4454))
    t(r4443[0] + r4443[1] * 2 + r4443[2] * 3)
    pause()
    return 41
}
suspend fun f42(): Int {
    val a4455 = f3((sn(4459) ?: 6), (sn(4463) ?: throw Boom("x4466")), f3(p(4468), 9, p(4470)))
    require(c(4471) || c(4472))
    val a4472 = s(4473)
    intArrayOf(4, 5).forEach { i4474 ->
        val a4475 = "${6}-${a4472}".length
        t((n(4481) ?: g(a4475.toLong(), a4472).toInt()))
        val a4485 = n(4486)!!
    }
    return 42
}
val f43: suspend () -> Int = f43@{
    l4487@ for (i4487 in intArrayOf(3, 4)) {
        l4491@ for (i4491 in 0 until 2) {
            var b4495 = (n(4497) ?: throw Boom("x4500"))
        }
    }
    l4502@ for (i4502 in listOf(1, 2)) {
        l4506@ for (i4506 in 0..n(4507)!! % 3) {
            if (c(4508)) {
                var b4509 = V((when (9 % 3) { 0 -> i4506; 1 -> i4506; else -> return@f43 i4502 })).plus2((n(4519) ?: continue@l4506), (n(4524) ?: break@l4502))
                t((try { i4506 } catch (e: Boom) { t(e.message); b4509 }))
            } else {
                val a4532 = g(f3(p(4535), i4506, i4506), run { if (c(4538)) return@run i4502; p(4540) })
            }
        }
        val r4541 = IntArray(3)
        r4541[run { if (c(4542)) return@run p(4543); 3 } % 3] = (if (c(4545)) (if (c(4546)) 3 else throw Boom("x4550")) else (try { i4502 } catch (e: Boom) { t(e.message); 3 }))
        t(r4541[0] + r4541[1] * 2 + r4541[2] * 3)
    }
    intArrayOf(4, 5).forEach { i4554 ->
        if (c(4555)) {
            val a4556 = s(4557)
        } else {
            var b4558 = s(4559)
        }
    }
    try {
        t(f2(4, p(4564)))
    } catch (e: Boom) { t(e.message) }
    43
}
suspend fun f44(): Int {
    var b4565 = n(4566)!!
    val o4567 = box(4567)
    o4567.v = (when (g(b4565.toLong(), 1).toInt() % 3) { 0 -> box(4572).sput(b4565).v; 1 -> g(p(4575), s(4574)); else -> return b4565 })
    o4567.w[early((try { b4565 } catch (e: Boom) { t(e.message); p(4583) })) { x4580 -> f2(x4580, V(b4565).plus2(p(4586), p(4587))) } % 3] += f3(p(4589), p(4590), p(4591)).toLong()
    t(o4567.v); t(o4567.w[0] + o4567.w[1] + o4567.w[2])
    t(box(4593).put(b4565, b4565).v)
    val a4596 = (if (c(4597) && f2(b4565, run { b4565 = 8; b4565 + 1 }) > (sn(4601) ?: return p(4605))) (n(4607) ?: p(4609)) else (if (c(4610)) b4565 else return 0))
    return 44
}
suspend fun f45(): Int {
    var b4615 = (if (c(4616) && 1 > (sn(4619) ?: return p(4620))) p(4623) else 8)
    try {
        if (c(4626)) {
            l4627@ for (i4627 in 0 until 3) {
                var b4631 = box(4632).put(i4627, i4627).v
            }
        } else {
            l4635@ for (i4635 in listOf(1, 2)) {
                var b4639 = intArrayOf(i4635, i4635)[b4615 % 2]
            }
        }
        check(c(4644) || c(4645))
        val o4645 = box(4645)
        o4645.v += (if (c(4646)) 1 else 3)
        o4645.w[early(1) { x4649 -> f2(x4649, p(4651)) } % 3] += chk(c(4652), (try { b4615 } catch (e: Boom) { t(e.message); p(4655) })) { "m4652" }.toLong()
        t(o4645.v); t(o4645.w[0] + o4645.w[1] + o4645.w[2])
    } catch (e: Boom) { t(e.message) } finally { t("f4625") }
    val o4656 = box(4656)
    o4656.v = V(p(4658)).plus2(7, b4615)
    o4656.w[(n(4662) ?: return b4615) % 3] += (sn(4669) ?: throw Boom("x4672")).toLong()
    t(o4656.v); t(o4656.w[0] + o4656.w[1] + o4656.w[2])
    t(box(4674).sput(1).v)
    return 45
}
suspend fun f46(): Int {
    l4676@ for (i4676 in 0..(n(4678) ?: return 1) % 3) {
        val a4683 = run { if (c(4684)) return@run i4676; p(4686) }
    }
    l4687@ for (i4687 in listOf(1, 2)) {
        repeat(2) { i4695 ->
            require(c(4696) || c(4697))
        }
        times(3) { i4697 ->
            var b4698 = g(i4697, i4687)
            l4702@ for (i4702 in listOf(1, 2)) {
                var b4708 = (b4698 + i4702 * 2) % 97
                val r4712 = IntArray(3)
                r4712[box(4713).put((if (c(4714) && 6 > (n(4716) ?: continue@l4702)) b4708 else i4697), run { if (c(4722)) return@run 3; b4708 }).v % 3] = (if (c(4725) && (n(4727) ?: continue@l4687) > (n(4731) ?: throw Boom("x4734"))) (if (c(4736)) b4708 else return b4708) else f2(5, i4702))
                t(r4712[0] + r4712[1] * 2 + r4712[2] * 3)
            }
        }
    }
    l4744@ for (i4744 in 0..f2(p(4746), p(4747)) % 3) {
        val a4748 = (when (p(4750) % 3) { 0 -> p(4751); 1 -> 7; else -> continue@l4744 })
    }
    if (c(4756)) {
        t(g((p(4760) + p(4761) * 2) % 97, s(4758)))
        t(V("${p(4765)}-${p(4766)}".length).plus2(f2(9, 4), sn(4772).let { if (it == null) return 9; it + p(4776) }))
    } else {
        t((if (c(4778)) p(4779) else 4))
    }
    return 46
}
val f47: suspend () -> Int = f47@{
    times(3) { i4781 ->
        t((n(4784) ?: return@f47 p(4786)))
        check(c(4788) || c(4789)) { t(9); 1 }
        l4789@ for (i4789 in 0 until 3) {
            val r4793 = IntArray(3)
            r4793[(n(4795) ?: i4789) % 3] = g(n(4799).let { if (it == null) continue@l4789; it + p(4803) }, g(i4789.toLong(), p(4806)).toInt())
            t(r4793[0] + r4793[1] * 2 + r4793[2] * 3)
            var b4807 = g((1 + 4 * 2) % 97, (when (i4789 % 3) { 0 -> i4789; 1 -> i4781; else -> break@l4789 }))
        }
    }
    if (c(4819)) {
        var b4820 = Pair(chk(c(4822), 7) { "m4822" }, "${p(4825)}-${1}".length).second
        check(c(4827) || c(4828)) { t(9); 1 }
        if (c(4828)) {
            val a4829 = f3(b4820, b4820++, f2(b4820, p(4833)))
            val a4834 = f2(b4820, run { b4820 = (b4820 + 0 * 2) % 97; b4820 + 1 })
            l4839@ for (i4839 in 2 downTo 1) {
                t(n(4844)!!)
                require(c(4845) || c(4846)) { t(9); 1 }
            }
        } else {
            val a4846 = (n(4848) ?: return@f47 b4820)
        }
    } else {
        l4852@ for (i4852 in 0..(if (c(4853) && 9 > (n(4855) ?: throw Boom("x4858"))) 9 else 3) % 3) {
            check(c(4861) || c(4862))
        }
    }
    val r4862 = IntArray(3)
    r4862[Pair((n(4865) ?: return@f47 p(4866)), (try { p(4870) } catch (e: Boom) { t(e.message); 9 })).second % 3] += (try { 0 } catch (e: Boom) { t(e.message); p(4874) })
    t(r4862[0] + r4862[1] * 2 + r4862[2] * 3)
    try {
        val a4876 = g(run { if (c(4878)) return@run p(4879); 7 }.toLong(), run { if (c(4881)) return@run p(4882); 7 }).toInt()
        l4884@ for (i4884 in 3 downTo 1) {
            t((if (c(4889) && (n(4891) ?: a4876) > (n(4893) ?: return@f47 p(4894))) V(a4876).plus2(p(4900), a4876) else chk(c(4902), p(4903)) { "m4902" }))
            t(intArrayOf(intArrayOf(2, p(4908))[7 % 2], run { if (c(4910)) return@run a4876; i4884 })[run { if (c(4913)) return@run i4884; a4876 } % 2])
        }
        val o4916 = box(4916)
        o4916.v = (if (c(4917) && 2 > (n(4919) ?: throw Boom("x4922"))) a4876 else 7)
        o4916.w[box(4925).put((if (c(4926)) a4876 else 5), f2(a4876, a4876)).v % 3] += listOf((n(4934) ?: return@f47 2), listOf(p(4939), p(4940)).last()).last().toLong()
        t(o4916.v); t(o4916.w[0] + o4916.w[1] + o4916.w[2])
    } catch (e: Boom) { t(e.message) }
    47
}
suspend fun f48(): Int {
    val r4941 = IntArray(3)
    r4941[s(4942) % 3] = "${(if (c(4944) && 9 > (sn(4947) ?: return 1)) 7 else p(4952))}-${(if (c(4953) && p(4954) > (n(4955) ?: return p(4957))) p(4960) else 8)}".length
    t(r4941[0] + r4941[1] * 2 + r4941[2] * 3)
    val r4962 = IntArray(3)
    r4962[early(box(4964).put(9, p(4966)).v) { x4963 -> f2(x4963, (try { 3 } catch (e: Boom) { t(e.message); p(4969) })) } % 3] = (try { (if (c(4971) && p(4972) > (n(4973) ?: return p(4975))) 8 else p(4979)) } catch (e: Boom) { t(e.message); n(4980)!! })
    t(r4962[0] + r4962[1] * 2 + r4962[2] * 3)
    require(c(4981) || c(4982))
    val a4982 = g(0.toLong(), p(4985)).toInt()
    return 48
}
suspend fun f49(): Int {
    if (c(4986)) {
        check(c(4987) || c(4988))
        l4988@ for (i4988 in listOf(1, 2)) {
            val a4992 = intArrayOf(3, 4)[i4988 % 2]
            try {
                t(early(i4988) { x4999 -> f2(x4999, i4988) })
                t(intArrayOf(a4992, i4988)[a4992 % 2])
            } catch (e: Boom) { t(e.message) } finally { t("f4997") }
            intArrayOf(4, 5).forEach { i5007 ->
                val r5008 = IntArray(3)
                r5008[g((if (c(5010) && i5007 > (n(5012) ?: return i5007)) p(5016) else p(5017)), (n(5019) ?: p(5020))) % 3] += (i4988 + i4988 * 2) % 97
                t(r5008[0] + r5008[1] * 2 + r5008[2] * 3)
                var b5024 = early((if (c(5026)) a4992 else return 0)) { x5025 -> f2(x5025, (if (c(5031) && 7 > (n(5033) ?: continue@l4988)) p(5037) else 3)) }
            }
        }
        val r5039 = IntArray(3)
        r5039[g(0.toLong(), p(5042)).toInt() % 3] += s(5043)
        t(r5039[0] + r5039[1] * 2 + r5039[2] * 3)
    } else {
        val o5044 = box(5044)
        o5044.v = f2(2, p(5047))
        o5044.w[n(5048)!! % 3] += sn(5051).let { if (it == null) return p(5053); it + p(5055) }.toLong()
        t(o5044.v); t(o5044.w[0] + o5044.w[1] + o5044.w[2])
    }
    val a5056 = intArrayOf(1, p(5059))[0 % 2]
    val r5061 = IntArray(3)
    r5061[s2(4, p(5064)) % 3] += g(p(5066), s(5065))
    t(r5061[0] + r5061[1] * 2 + r5061[2] * 3)
    var b5067 = Pair(5, a5056).second
    return 49
}
suspend fun f50(): Int {
    intArrayOf(4, 5).forEach { i5071 ->
        check(c(5072) || c(5073))
        t((if (c(5074)) (try { 3 } catch (e: Boom) { t(e.message); 2 }) else (n(5079) ?: throw Boom("x5082"))))
    }
    try {
        require(c(5084) || c(5085)) { t(9); 1 }
        var b5085 = (n(5087) ?: return p(5090))
        if (c(5093)) {
            check(c(5094) || c(5095))
            val a5095 = (n(5097) ?: throw Boom("x5101"))
        } else {
            l5103@ for (i5103 in 3 downTo 1) {
                val a5106 = f2(b5085, run { b5085 = b5085; b5085 + 1 })
                val o5109 = box(5109)
                o5109.v = (n(5111) ?: break@l5103)
                o5109.w[f2(b5085, run { b5085 = f2(b5085, p(5119)); b5085 + 1 }) % 3] += (if (c(5120)) a5106 else throw Boom("x5124")).toLong()
                t(o5109.v); t(o5109.w[0] + o5109.w[1] + o5109.w[2])
                var b5125 = (if (c(5126)) f3(b5085, b5085++, p(5128)) else throw Boom("x5131"))
            }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f5083") }
    t((when (p(5135) % 3) { 0 -> p(5136); 1 -> p(5137); else -> return 1 }))
    val o5141 = box(5141)
    o5141.v += (sn(5144) ?: return 1)
    o5141.w[box(5148).sput((if (c(5149) && p(5150) > (sn(5152) ?: throw Boom("x5155"))) p(5156) else 2)).v % 3] += early(8) { x5158 -> f2(x5158, 7) }.toLong()
    t(o5141.v); t(o5141.w[0] + o5141.w[1] + o5141.w[2])
    return 50
}
val f51: suspend () -> Int = f51@{
    times(3) { i5161 ->
        l5162@ for (i5162 in 1..2) {
            if (c(5166)) {
                var b5167 = (when ((n(5170) ?: i5162) % 3) { 0 -> (if (c(5172) && p(5173) > (n(5174) ?: return@f51 p(5176))) i5162 else i5161); 1 -> n(5180)!!; else -> return@f51 6 })
            } else {
                val r5185 = IntArray(3)
                r5185[(if (c(5186) && p(5187) > (n(5188) ?: return@f51 i5161)) p(5192) else i5162) % 3] = (n(5195) ?: continue@l5162)
                t(r5185[0] + r5185[1] * 2 + r5185[2] * 3)
            }
        }
        var b5199 = chk(c(5200), 6) { "m5200" }
        if (c(5202)) {
            l5203@ for (i5203 in intArrayOf(3, 4)) {
                var b5212 = run { if (c(5213)) return@run early(i5203) { x5214 -> f2(x5214, i5203) }; g(i5203.toLong(), p(5219)).toInt() }
                val a5220 = box(5221).put(i5161, 4).v
            }
            l5224@ for (i5224 in 1..3) {
                var b5227 = n(5228)!!
                val a5229 = n(5231).let { if (it == null) return@f51 i5161; it + 9 }
                var b5236 = "${a5229}-${p(5239)}".length
            }
            t(f3(b5199, b5199++, i5161))
        } else {
            l5243@ for (i5243 in 0..(n(5245) ?: return@f51 b5199) % 3) {
                b5199 += run { if (c(5250)) return@run (if (c(5251)) i5161 else return@f51 b5199); f3(b5199, b5199++, i5243) }
            }
        }
    }
    l5258@ for (i5258 in 0 until 3) {
        if (c(5265)) {
            val r5266 = IntArray(3)
            r5266[n(5267)!! % 3] = f3(p(5269), p(5270), 2)
            t(r5266[0] + r5266[1] * 2 + r5266[2] * 3)
        } else {
            if (c(5272)) {
                val r5273 = IntArray(3)
                r5273[(n(5275) ?: return@f51 p(5278)) % 3] += intArrayOf(7, p(5283))[9 % 2]
                t(r5273[0] + r5273[1] * 2 + r5273[2] * 3)
            } else {
                val a5285 = s2(2, 9)
            }
        }
        if (c(5289)) {
            t("${box(5292).sput(2).v}-${g(i5258, s(5294))}".length)
            times(2) { i5296 ->
                val r5297 = IntArray(3)
                r5297[early((when (i5296 % 3) { 0 -> i5258; 1 -> p(5302); else -> return@f51 i5296 })) { x5298 -> f2(x5298, n(5307).let { if (it == null) return@f51 i5258; it + i5296 }) } % 3] = run { if (c(5313)) return@run (n(5315) ?: break@l5258); early(p(5321)) { x5320 -> f2(x5320, i5258) } }
                t(r5297[0] + r5297[1] * 2 + r5297[2] * 3)
            }
        } else {
            if (c(5323)) {
                val a5324 = (if (c(5325)) listOf(i5258, i5258).last() else return@f51 p(5330))
            } else {
                val r5333 = IntArray(3)
                r5333[(if (c(5334) && p(5335) > (n(5336) ?: return@f51 4)) p(5341) else p(5342)) % 3] = n(5343)!!
                t(r5333[0] + r5333[1] * 2 + r5333[2] * 3)
            }
        }
    }
    if (c(5344)) {
        var b5345 = f3(p(5347), p(5348), 6)
    } else {
        var b5350 = Pair(g(p(5353).toLong(), p(5354)).toInt(), g(7, p(5357))).second
    }
    l5358@ for (i5358 in intArrayOf(3, 4)) {
        t("${6}-${1}".length)
    }
    51
}
suspend fun f52(): Int {
    l5367@ for (i5367 in 0 until 2) {
        var i5371 = 0
        l5371@ while (i5371++ < 2) {
            var b5372 = (try { (i5367 + p(5376) * 2) % 97 } catch (e: Boom) { t(e.message); listOf(i5367, 9).last() })
        }
    }
    val r5380 = IntArray(3)
    r5380[n(5381)!! % 3] += (try { p(5383) } catch (e: Boom) { t(e.message); 1 })
    t(r5380[0] + r5380[1] * 2 + r5380[2] * 3)
    var i5385 = 0
    l5385@ while (i5385++ < 2) {
        var i5386 = 0
        l5386@ while (i5386++ < 2) {
            repeat(3) { i5387 ->
                require(c(5388) || c(5389))
                val a5389 = g((when (4 % 3) { 0 -> p(5393); 1 -> i5386; else -> throw Boom("x5397") }).toLong(), g(i5385, i5387)).toInt()
                t(g(i5387.toLong(), i5387).toInt())
            }
            repeat(2) { i5405 ->
                val r5406 = IntArray(3)
                r5406[(if (c(5407)) 9 else i5386) % 3] = (n(5411) ?: i5385)
                t(r5406[0] + r5406[1] * 2 + r5406[2] * 3)
                val r5413 = IntArray(3)
                r5413[box(5414).put((try { i5385 } catch (e: Boom) { t(e.message); p(5417) }), (n(5419) ?: continue@l5385)).v % 3] += run { if (c(5423)) return@run i5385; i5405 }
                t(r5413[0] + r5413[1] * 2 + r5413[2] * 3)
            }
            l5426@ for (i5426 in listOf(1, 2)) {
                val o5434 = box(5434)
                o5434.v = g(i5386, i5386)
                o5434.w[g((n(5440) ?: break@l5426).toLong(), (when (i5385 % 3) { 0 -> i5386; 1 -> p(5447); else -> return i5385 })).toInt() % 3] += (if (c(5451)) i5426 else i5426).toLong()
                t(o5434.v); t(o5434.w[0] + o5434.w[1] + o5434.w[2])
            }
        }
    }
    val o5454 = box(5454)
    o5454.v += f3(p(5456), p(5457), 7)
    o5454.w[n(5459)!! % 3] += (if (c(5460) && (n(5462) ?: p(5464)) > (n(5465) ?: return 3)) (n(5472) ?: return p(5474)) else V(p(5478)).plus2(p(5479), p(5480))).toLong()
    t(o5454.v); t(o5454.w[0] + o5454.w[1] + o5454.w[2])
    return 52
}
suspend fun f53(): Int {
    l5481@ for (i5481 in 0 until 2) {
        repeat(2) { i5485 ->
            t((run { if (c(5488)) return@run i5481; 9 } + g(p(5492).toLong(), i5481).toInt() * 2) % 97)
            try {
                val a5495 = (if (c(5496)) run { if (c(5497)) return@run i5485; i5485 } else throw Boom("x5502"))
                val a5504 = intArrayOf(a5495, 1)[a5495 % 2]
                t(Pair(8, 2).second)
            } catch (e: Boom) { t(e.message) }
            var b5513 = g((n(5516) ?: continue@l5481), run { if (c(5520)) return@run 0; i5481 })
        }
        val o5523 = box(5523)
        o5523.v = n(5525).let { if (it == null) throw Boom("x5528"); it + 9 }
        o5523.w[f3(run { if (c(5531)) return@run 7; p(5533) }, g(p(5535).toLong(), p(5536)).toInt(), g(9, p(5539))) % 3] += (n(5541) ?: throw Boom("x5544")).toLong()
        t(o5523.v); t(o5523.w[0] + o5523.w[1] + o5523.w[2])
        t(n(5547).let { if (it == null) return p(5549); it + p(5551) })
    }
    if (c(5552)) {
        check(c(5553) || c(5554)) { t(9); 1 }
        if (c(5554)) {
            if (c(5555)) {
                var b5556 = (if (c(5557)) 2 else throw Boom("x5561"))
                val o5562 = box(5562)
                o5562.v = (if (c(5563) && listOf(p(5565), b5556).last() > (n(5567) ?: return p(5568))) f2(b5556, run { b5556 = 5; b5556 + 1 }) else (n(5575) ?: return b5556))
                o5562.w[f2(early(b5556) { x5580 -> f2(x5580, b5556) }, early(p(5584)) { x5583 -> f2(x5583, p(5585)) }) % 3] += chk(c(5586), f2(b5556, run { b5556 = p(5588); b5556 + 1 })) { "m5586" }.toLong()
                t(o5562.v); t(o5562.w[0] + o5562.w[1] + o5562.w[2])
                t(intArrayOf(8, p(5592))[b5556 % 2])
            } else {
                var b5594 = (if (c(5595)) 9 else throw Boom("x5599"))
            }
            try {
                val a5601 = Pair(8, p(5604)).second
                t((try { a5601 } catch (e: Boom) { t(e.message); 1 }))
                val o5609 = box(5609)
                o5609.v += f2(5, p(5612))
                o5609.w[f2(n(5614)!!, run { if (c(5615)) return@run a5601; 7 }) % 3] += n(5619).let { if (it == null) throw Boom("x5622"); it + 0 }.toLong()
                t(o5609.v); t(o5609.w[0] + o5609.w[1] + o5609.w[2])
            } catch (e: Boom) { t(e.message) } finally { t("f5600") }
            if (c(5625)) {
                var b5626 = (n(5628) ?: p(5629))
                t(box(5631).put((n(5633) ?: throw Boom("x5636")), (n(5638) ?: return b5626)).v)
            } else {
                t((if (c(5643)) (if (c(5644)) 4 else return 8) else return 5))
            }
        } else {
            val r5653 = IntArray(3)
            r5653[(n(5655) ?: p(5656)) % 3] = f2(early(p(5659)) { x5658 -> f2(x5658, 8) }, (try { 9 } catch (e: Boom) { t(e.message); p(5663) }))
            t(r5653[0] + r5653[1] * 2 + r5653[2] * 3)
        }
        try {
            val a5665 = f2(f3(p(5668), p(5669), p(5670)), f2(1, p(5673)))
        } catch (e: Boom) { t(e.message) } finally { t("f5664") }
    } else {
        repeat(3) { i5674 ->
            check(c(5675) || c(5676))
            var i5676 = 0
            l5676@ while (i5676++ < 2) {
                var b5677 = intArrayOf(7, 5)[9 % 2]
                require(c(5682) || c(5683))
                b5677 += (n(5685) ?: i5674)
            }
            try {
                var b5688 = (if (c(5689) && g(5.toLong(), 8).toInt() > (n(5693) ?: return p(5695))) (5 + 3 * 2) % 97 else V(i5674).plus2(0, p(5704)))
            } catch (e: Boom) { t(e.message) } finally { t("f5687") }
        }
    }
    l5705@ for (i5705 in intArrayOf(3, 4)) {
        times(2) { i5707 ->
            var i5708 = 0
            l5708@ while (i5708++ < 2) {
                val o5709 = box(5709)
                o5709.v += (n(5711) ?: return i5708)
                o5709.w[intArrayOf(intArrayOf(i5705, i5705)[i5708 % 2], (when (p(5722) % 3) { 0 -> i5705; 1 -> p(5724); else -> break@l5708 }))[(n(5729) ?: continue@l5708) % 2] % 3] += Pair(run { if (c(5734)) return@run i5708; i5708 }, g(4, p(5739))).second.toLong()
                t(o5709.v); t(o5709.w[0] + o5709.w[1] + o5709.w[2])
                val o5740 = box(5740)
                o5740.v += g(V(p(5743)).plus2(i5705, p(5745)).toLong(), (n(5747) ?: return i5708)).toInt()
                o5740.w[listOf(i5708, i5708).last() % 3] += (when (i5705 % 3) { 0 -> i5707; 1 -> i5708; else -> break@l5708 }).toLong()
                t(o5740.v); t(o5740.w[0] + o5740.w[1] + o5740.w[2])
            }
            if (c(5761)) {
                val r5762 = IntArray(3)
                r5762[n(5763)!! % 3] += (if (c(5764)) 9 else p(5766))
                t(r5762[0] + r5762[1] * 2 + r5762[2] * 3)
                require(c(5767) || c(5768))
                require(c(5768) || c(5769)) { t(9); 1 }
            } else {
                val a5769 = n(5770)!!
            }
        }
    }
    var b5771 = (if (c(5772) && (if (c(5773)) 2 else throw Boom("x5777")) > (n(5778) ?: return 6)) listOf(p(5784), 4).last() else early(8) { x5786 -> f2(x5786, p(5788)) })
    pause()
    return 53
}
suspend fun f54(): Int {
    l5789@ for (i5789 in intArrayOf(3, 4)) {
        l5793@ for (i5793 in 1..2) {
            intArrayOf(4, 5).forEach { i5797 ->
                var b5798 = (n(5800) ?: i5789)
                val a5802 = f3(b5798, b5798++, i5797)
            }
        }
    }
    intArrayOf(4, 5).forEach { i5805 ->
        var b5806 = (sn(5809) ?: return p(5811))
        var b5813 = (when ((n(5816) ?: b5806) % 3) { 0 -> f3(b5806, b5806++, i5805); 1 -> g(b5806, p(5823)); else -> return 9 })
        l5828@ for (i5828 in 0 until 2) {
            val o5832 = box(5832)
            o5832.v += (if (c(5833)) 4 else return b5806)
            o5832.w[(sn(5840) ?: return i5828) % 3] += intArrayOf(2, p(5847))[b5813 % 2].toLong()
            t(o5832.v); t(o5832.w[0] + o5832.w[1] + o5832.w[2])
        }
    }
    val a5849 = chk(c(5850), s(5851)) { "m5850" }
    l5852@ for (i5852 in listOf(1, 2)) {
        repeat(3) { i5857 ->
            repeat(2) { i5858 ->
                t((if (c(5860) && box(5861).put(3, i5858).v > (n(5864) ?: break@l5852)) f3(i5857, a5849, i5852) else intArrayOf(a5849, i5858)[p(5876) % 2]))
                require(c(5877) || c(5878))
            }
        }
        var b5878 = (try { 4 } catch (e: Boom) { t(e.message); a5849 })
    }
    return 54
}
val f55: suspend () -> Int = f55@{
    l5882@ for (i5882 in intArrayOf(3, 4)) {
        times(2) { i5887 ->
            val a5888 = g(intArrayOf(p(5891), i5882)[i5887 % 2].toLong(), "${p(5895)}-${i5887}".length).toInt()
            var b5897 = early("${4}-${a5888}".length) { x5898 -> f2(x5898, (i5882 + a5888 * 2) % 97) }
            t((n(5907) ?: break@l5882))
        }
        var i5912 = 0
        l5912@ while (i5912++ < 2) {
            intArrayOf(4, 5).forEach { i5913 ->
                var b5914 = (if (c(5915) && p(5916) > (n(5917) ?: continue@l5912)) i5913 else i5913)
                val o5923 = box(5923)
                o5923.v = (if (c(5924)) n(5926).let { if (it == null) return@f55 7; it + i5882 } else break@l5882)
                o5923.w[(if (c(5935)) b5914 else 7) % 3] += box(5938).put(i5913, i5882).v.toLong()
                t(o5923.v); t(o5923.w[0] + o5923.w[1] + o5923.w[2])
                val a5941 = n(5943).let { if (it == null) break@l5882; it + i5882 }
            }
        }
        if (c(5949)) {
            t(n(5952).let { if (it == null) return@f55 p(5956); it + i5882 })
            val o5958 = box(5958)
            o5958.v += early(9) { x5959 -> f2(x5959, 2) }
            o5958.w["${9}-${i5882}".length % 3] += V(f3(p(5967), p(5968), 4)).plus2(n(5970)!!, "${i5882}-${i5882}".length).toLong()
            t(o5958.v); t(o5958.w[0] + o5958.w[1] + o5958.w[2])
            if (c(5974)) {
                var b5975 = listOf(p(5977), p(5978)).last()
                require(c(5979) || c(5980))
            } else {
                require(c(5980) || c(5981)) { t(9); 1 }
            }
        } else {
            var b5981 = g(i5882.toLong(), p(5984)).toInt()
        }
    }
    val o5985 = box(5985)
    o5985.v = box(5986).put((n(5988) ?: return@f55 6), s(5993)).v
    o5985.w[early(p(5995)) { x5994 -> f2(x5994, 5) } % 3] += f3(9, 4, p(6000)).toLong()
    t(o5985.v); t(o5985.w[0] + o5985.w[1] + o5985.w[2])
    l6001@ for (i6001 in 0 until 3) {
        try {
            l6010@ for (i6010 in 0 until 3) {
                val o6014 = box(6014)
                o6014.v += (if (c(6015)) i6010 else return@f55 p(6018))
                o6014.w[g(g(i6010, i6001), (n(6025) ?: return@f55 p(6026))) % 3] += Pair(chk(c(6030), i6010) { "m6030" }, intArrayOf(i6010, 6)[4 % 2]).second.toLong()
                t(o6014.v); t(o6014.w[0] + o6014.w[1] + o6014.w[2])
            }
            t((try { (n(6039) ?: return@f55 p(6040)) } catch (e: Boom) { t(e.message); f2(i6001, i6001) }))
            if (c(6046)) {
                val a6047 = V((i6001 + p(6051) * 2) % 97).plus2(g(p(6053), 2), V(i6001).plus2(i6001, 2))
            } else {
                val a6059 = (n(6061) ?: return@f55 i6001)
            }
        } catch (e: Boom) { t(e.message) }
        l6066@ for (i6066 in intArrayOf(3, 4)) {
            l6070@ for (i6070 in 0 until 2) {
                check(c(6074) || c(6075))
                val a6075 = (n(6077) ?: throw Boom("x6080"))
            }
            var i6082 = 0
            l6082@ while (i6082++ < 3) {
                t(intArrayOf(i6066, i6066)[4 % 2])
                val a6088 = f3((n(6091) ?: return@f55 p(6093)), (if (c(6095)) p(6096) else p(6097)), (if (c(6098) && i6066 > (n(6100) ?: break@l6066)) i6082 else p(6105)))
            }
            val r6106 = IntArray(3)
            r6106[Pair(p(6108), p(6109)).second % 3] = g(intArrayOf(p(6112), 1)[i6001 % 2], box(6115).put(i6001, i6066).v)
            t(r6106[0] + r6106[1] * 2 + r6106[2] * 3)
        }
    }
    l6118@ for (i6118 in 1..3) {
        var b6122 = chk(c(6123), p(6124)) { "m6123" }
    }
    55
}
suspend fun f56(): Int {
    val a6125 = (try { f2(8, 6) } catch (e: Boom) { t(e.message); Pair(p(6131), 7).second })
    l6133@ for (i6133 in 3 downTo 1) {
        try {
            val a6138 = (n(6140) ?: return i6133)
            l6145@ for (i6145 in 0 until 3) {
                var b6149 = listOf(i6133, a6125).last()
            }
            val a6153 = n(6155).let { if (it == null) return i6133; it + i6133 }
        } catch (e: Boom) { t(e.message) }
        if (c(6160)) {
            if (c(6161)) {
                t((n(6164) ?: continue@l6133))
            } else {
                val a6169 = intArrayOf((n(6172) ?: a6125), (try { p(6175) } catch (e: Boom) { t(e.message); p(6176) }))[V(p(6178)).plus2(i6133, p(6180)) % 2]
            }
        } else {
            l6181@ for (i6181 in intArrayOf(3, 4)) {
                var b6185 = box(6186).put(a6125, a6125).v
                require(c(6189) || c(6190))
            }
        }
    }
    var b6190 = Pair(chk(c(6192), 4) { "m6192" }, (n(6195) ?: return p(6197))).second
    t(V(V(p(6203)).plus2(a6125, a6125)).plus2(chk(c(6206), a6125) { "m6206" }, f2(p(6209), a6125)))
    return 56
}
suspend fun f57(): Int {
    try {
        if (c(6212)) {
            t(s(6214))
        } else {
            val a6215 = box(6216).sput(8).v
        }
    } catch (e: Boom) { t(e.message) } finally { t("f6211") }
    try {
        val r6219 = IntArray(3)
        r6219[intArrayOf(s2(8, 9), s2(p(6225), 8))[box(6227).put(p(6228), 1).v % 2] % 3] = Pair(g(p(6232).toLong(), 5).toInt(), f3(4, 7, p(6237))).second
        t(r6219[0] + r6219[1] * 2 + r6219[2] * 3)
        l6238@ for (i6238 in listOf(1, 2)) {
            l6241@ for (i6241 in listOf(1, 2)) {
                var b6245 = g("${i6238}-${p(6249)}".length.toLong(), listOf(i6241, 8).last()).toInt()
            }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f6218") }
    l6253@ for (i6253 in intArrayOf(3, 4)) {
        var i6257 = 0
        l6257@ while (i6257++ < 2) {
            val o6258 = box(6258)
            o6258.v = n(6260).let { if (it == null) return 6; it + 4 }
            o6258.w[box(6266).put(7, 2).v % 3] += (if (c(6269) && g(p(6271), p(6272)) > (n(6273) ?: continue@l6257)) (when (p(6279) % 3) { 0 -> 3; 1 -> p(6281); else -> continue@l6253 }) else (try { i6253 } catch (e: Boom) { t(e.message); i6253 })).toLong()
            t(o6258.v); t(o6258.w[0] + o6258.w[1] + o6258.w[2])
        }
        var b6288 = "${(try { 5 } catch (e: Boom) { t(e.message); i6253 })}-${Pair(i6253, p(6295)).second}".length
    }
    l6296@ for (i6296 in 2 downTo 1) {
        val a6299 = (n(6301) ?: f3(3, p(6304), 7))
    }
    return 57
}
suspend fun f58(): Int {
    val r6306 = IntArray(3)
    r6306[n(6307)!! % 3] = V(0).plus2(3, p(6311))
    t(r6306[0] + r6306[1] * 2 + r6306[2] * 3)
    if (c(6312)) {
        require(c(6313) || c(6314))
        l6314@ for (i6314 in intArrayOf(3, 4)) {
            if (c(6321)) {
                val a6322 = "${chk(c(6324), 1) { "m6324" }}-${(n(6327) ?: throw Boom("x6331"))}".length
                var b6332 = listOf(s2(p(6335), i6314), (if (c(6337) && i6314 > (n(6339) ?: throw Boom("x6343"))) a6322 else 0)).last()
            } else {
                require(c(6346) || c(6347)) { t(9); 1 }
            }
        }
    } else {
        val a6347 = "${5}-${8}".length
    }
    var b6351 = (n(6353) ?: throw Boom("x6357"))
    if (c(6359)) {
        if (c(6360)) {
            if (c(6361)) {
                b6351 = intArrayOf(p(6364), 7)[b6351 % 2]
            } else {
                val a6367 = f2(b6351, run { b6351 = 6; b6351 + 1 })
            }
            t(n(6371)!!)
            b6351 = n(6374).let { if (it == null) return b6351; it + b6351 }
        } else {
            l6380@ for (i6380 in 0..(if (c(6381) && b6351 > (n(6383) ?: return 8)) b6351 else 1) % 3) {
                t(early(b6351) { x6391 -> f2(x6391, 1) })
                b6351 = f3(b6351, b6351++, (n(6397) ?: 6))
            }
        }
    } else {
        val a6399 = (when (b6351 % 3) { 0 -> b6351; 1 -> b6351; else -> throw Boom("x6406") })
    }
    return 58
}
val f59: suspend () -> Int = f59@{
    val r6407 = IntArray(3)
    r6407[n(6409).let { if (it == null) return@f59 p(6410); it + 9 } % 3] += early((try { 3 } catch (e: Boom) { t(e.message); p(6417) })) { x6414 -> f2(x6414, (p(6419) + 7 * 2) % 97) }
    t(r6407[0] + r6407[1] * 2 + r6407[2] * 3)
    var b6421 = early(chk(c(6423), p(6424)) { "m6423" }) { x6422 -> f2(x6422, (n(6426) ?: p(6427))) }
    l6428@ for (i6428 in 1..2) {
        var b6432 = f2(8, p(6435))
        if (c(6436)) {
            repeat(3) { i6437 ->
                val r6438 = IntArray(3)
                r6438[early((if (c(6440)) p(6441) else return@f59 9)) { x6439 -> f2(x6439, chk(c(6445), p(6446)) { "m6445" }) } % 3] = "${i6437}-${b6421}".length
                t(r6438[0] + r6438[1] * 2 + r6438[2] * 3)
            }
            val a6450 = (if (c(6451)) early(b6432) { x6452 -> f2(x6452, b6421) } else f3(b6421, i6428, b6432))
            if (c(6459)) {
                val o6460 = box(6460)
                o6460.v += (n(6462) ?: p(6463))
                o6460.w[early(i6428) { x6464 -> f2(x6464, 2) } % 3] += (try { i6428 } catch (e: Boom) { t(e.message); i6428 }).toLong()
                t(o6460.v); t(o6460.w[0] + o6460.w[1] + o6460.w[2])
                var b6470 = V(0).plus2(b6432, b6421)
                val a6475 = g(8.toLong(), 6).toInt()
            } else {
                var b6479 = listOf(n(6482).let { if (it == null) return@f59 b6432; it + b6421 }, n(6487)!!).last()
            }
        } else {
            var b6488 = (if (c(6489) && Pair(i6428, i6428).second > (n(6493) ?: break@l6428)) intArrayOf(2, p(6500))[b6421 % 2] else g(p(6503).toLong(), b6421).toInt())
        }
        var b6505 = chk(c(6506), b6432) { "m6506" }
    }
    require(c(6508) || c(6509))
    59
}
suspend fun f60(): Int {
    t(s2(p(6511), 1))
    val r6513 = IntArray(3)
    r6513[s2(4, 5) % 3] += box(6517).put(s2(1, 3), (n(6522) ?: p(6524))).v
    t(r6513[0] + r6513[1] * 2 + r6513[2] * 3)
    var b6525 = (n(6527) ?: return 1)
    l6533@ for (i6533 in 0 until 2) {
        val a6537 = early(p(6539)) { x6538 -> f2(x6538, b6525) }
    }
    return 60
}
suspend fun f61(): Int {
    try {
        val r6542 = IntArray(3)
        r6542[listOf(p(6544), 5).last() % 3] += (if (c(6546)) intArrayOf(p(6548), 2)[3 % 2] else return p(6554))
        t(r6542[0] + r6542[1] * 2 + r6542[2] * 3)
        var b6555 = f3(s(6557), (if (c(6558)) 4 else throw Boom("x6562")), (n(6564) ?: throw Boom("x6568")))
        l6569@ for (i6569 in 0..(when (6 % 3) { 0 -> 3; 1 -> p(6573); else -> return b6555 }) % 3) {
            val o6577 = box(6577)
            o6577.v = (try { n(6579)!! } catch (e: Boom) { t(e.message); intArrayOf(9, b6555)[p(6583) % 2] })
            o6577.w[(n(6585) ?: b6555) % 3] += g((when (p(6589) % 3) { 0 -> i6569; 1 -> p(6591); else -> continue@l6569 }), g(b6555, p(6597))).toLong()
            t(o6577.v); t(o6577.w[0] + o6577.w[1] + o6577.w[2])
        }
    } catch (e: Boom) { t(e.message) } finally { t("f6541") }
    var i6598 = 0
    l6598@ while (i6598++ < 3) {
        var b6599 = n(6601).let { if (it == null) continue@l6598; it + p(6605) }
        require(c(6606) || c(6607))
    }
    require(c(6607) || c(6608)) { t(9); 1 }
    require(c(6608) || c(6609)) { t(9); 1 }
    return 61
}
suspend fun f62(): Int {
    t("${4}-${8}".length)
    try {
        var b6614 = (if (c(6615) && Pair(p(6617), p(6618)).second > (n(6619) ?: return 0)) box(6625).sput(3).v else f2(3, 5))
        var b6630 = s2(b6614, 6)
    } catch (e: Boom) { t(e.message) }
    t((sn(6637) ?: throw Boom("x6640")))
    var b6641 = f3((if (c(6643) && 0 > (n(6645) ?: return 7)) 2 else p(6651)), f3(p(6653), 1, 5), run { if (c(6656)) return@run p(6657); 8 })
    return 62
}
val f63: suspend () -> Int = f63@{
    l6659@ for (i6659 in intArrayOf(3, 4)) {
        try {
            val r6664 = IntArray(3)
            r6664[chk(c(6665), (p(6667) + 0 * 2) % 97) { "m6665" } % 3] = Pair(5, 9).second
            t(r6664[0] + r6664[1] * 2 + r6664[2] * 3)
            if (c(6672)) {
                var b6673 = Pair(0, 2).second
            } else {
                val a6677 = n(6678)!!
            }
        } catch (e: Boom) { t(e.message) }
        check(c(6679) || c(6680))
    }
    check(c(6680) || c(6681)) { t(9); 1 }
    val r6681 = IntArray(3)
    r6681[V(box(6683).put(p(6684), 9).v).plus2((n(6687) ?: p(6689)), V(p(6691)).plus2(p(6692), p(6693))) % 3] = g((if (c(6695) && p(6696) > (n(6697) ?: return@f63 2)) 5 else p(6703)).toLong(), (5 + p(6706) * 2) % 97).toInt()
    t(r6681[0] + r6681[1] * 2 + r6681[2] * 3)
    var b6707 = s2(g(p(6710).toLong(), 9).toInt(), n(6712)!!)
    63
}
suspend fun f64(): Int {
    var b6713 = listOf(s(6715), run { if (c(6716)) return@run 7; 1 }).last()
    try {
        val r6720 = IntArray(3)
        r6720[g(p(6722), s(6721)) % 3] = (if (c(6723)) 0 else 5)
        t(r6720[0] + r6720[1] * 2 + r6720[2] * 3)
    } catch (e: Boom) { t(e.message) } finally { t("f6719") }
    var b6726 = s2(f2(0, b6713), s(6731))
    b6726 = "${(try { p(6735) } catch (e: Boom) { t(e.message); 9 })}-${f2(b6713, run { b6713 = 5; b6713 + 1 })}".length
    return 64
}
suspend fun f65(): Int {
    if (c(6739)) {
        val a6740 = n(6741)!!
    } else {
        val r6742 = IntArray(3)
        r6742[Pair(p(6744), p(6745)).second % 3] += V(box(6747).put(0, 0).v).plus2(listOf(p(6751), p(6752)).last(), (if (c(6753)) 0 else p(6755)))
        t(r6742[0] + r6742[1] * 2 + r6742[2] * 3)
    }
    var b6756 = (if (c(6757)) 5 else 3)
    check(c(6760) || c(6761)) { t(9); 1 }
    var b6761 = (n(6763) ?: return b6756)
    pause()
    return 65
}
suspend fun f66(): Int {
    if (c(6767)) {
        intArrayOf(4, 5).forEach { i6768 ->
            if (c(6769)) {
                val o6770 = box(6770)
                o6770.v += s(6771)
                o6770.w[f3(i6768, p(6774), p(6775)) % 3] += intArrayOf(listOf(p(6778), i6768).last(), Pair(i6768, p(6782)).second)[(if (c(6783) && p(6784) > (sn(6786) ?: return i6768)) p(6790) else p(6791)) % 2].toLong()
                t(o6770.v); t(o6770.w[0] + o6770.w[1] + o6770.w[2])
                t(early(i6768) { x6793 -> f2(x6793, i6768) })
                t((if (c(6797)) (try { 9 } catch (e: Boom) { t(e.message); 9 }) else (n(6802) ?: throw Boom("x6806"))))
            } else {
                val a6807 = "${i6768}-${p(6810)}".length
            }
            if (c(6811)) {
                val o6812 = box(6812)
                o6812.v = (if (c(6813) && i6768 > (n(6815) ?: return p(6817))) p(6820) else 1)
                o6812.w[box(6822).sput(i6768).v % 3] += (if (c(6824) && i6768 > (n(6826) ?: throw Boom("x6830"))) i6768 else i6768).toLong()
                t(o6812.v); t(o6812.w[0] + o6812.w[1] + o6812.w[2])
                t(s(6834))
            } else {
                t(listOf(s2(4, p(6839)), f2(i6768, 4)).last())
            }
        }
    } else {
        if (c(6843)) {
            t(listOf(6, 0).last())
            val r6848 = IntArray(3)
            r6848["${6}-${p(6851)}".length % 3] += f3(p(6853), 8, 1)
            t(r6848[0] + r6848[1] * 2 + r6848[2] * 3)
            try {
                t((n(6859) ?: throw Boom("x6863")))
            } catch (e: Boom) { t(e.message) }
        } else {
            intArrayOf(4, 5).forEach { i6864 ->
                val o6865 = box(6865)
                o6865.v += box(6866).put(5, 9).v
                o6865.w[(if (c(6869)) "${i6864}-${7}".length else return 0) % 3] += (n(6878) ?: return 9).toLong()
                t(o6865.v); t(o6865.w[0] + o6865.w[1] + o6865.w[2])
                t(g(7, 6))
                val a6887 = n(6889).let { if (it == null) return p(6893); it + i6864 }
            }
        }
    }
    l6895@ for (i6895 in intArrayOf(3, 4)) {
        val o6903 = box(6903)
        o6903.v += (when (run { if (c(6905)) return@run 2; 1 } % 3) { 0 -> g(7, 6); 1 -> n(6912).let { if (it == null) throw Boom("x6916"); it + 3 }; else -> continue@l6895 })
        o6903.w[(if (c(6922)) i6895 else p(6924)) % 3] += "${g(i6895, p(6928))}-${s(6929)}".length.toLong()
        t(o6903.v); t(o6903.w[0] + o6903.w[1] + o6903.w[2])
        l6930@ for (i6930 in 0 until 3) {
            val a6936 = box(6937).put(box(6938).sput(i6895).v, f2(5, 0)).v
            t(g(a6936, s(6944)))
        }
    }
    val a6946 = (if (c(6947) && "${9}-${p(6950)}".length > (n(6951) ?: return 5)) (5 + 3 * 2) % 97 else (n(6961) ?: return 9))
    try {
        val o6967 = box(6967)
        o6967.v += early(p(6969)) { x6968 -> f2(x6968, 4) }
        o6967.w[g(2.toLong(), 5).toInt() % 3] += s2(V(6).plus2(p(6977), p(6978)), (p(6980) + a6946 * 2) % 97).toLong()
        t(o6967.v); t(o6967.w[0] + o6967.w[1] + o6967.w[2])
        t((n(6984) ?: return p(6987)))
        val o6990 = box(6990)
        o6990.v = (if (c(6991) && 5 > (n(6993) ?: return 8)) 5 else 0)
        o6990.w[box(7000).sput(g(a6946, s(7001))).v % 3] += chk(c(7003), 8) { "m7003" }.toLong()
        t(o6990.v); t(o6990.w[0] + o6990.w[1] + o6990.w[2])
    } catch (e: Boom) { t(e.message) }
    return 66
}
val f67: suspend () -> Int = f67@{
    val a7005 = (f2(1, 3) + "${8}-${1}".length * 2) % 97
    check(c(7013) || c(7014))
    val a7014 = (n(7016) ?: 8)
    val a7019 = s(7020)
    67
}
suspend fun f68(): Int {
    l7021@ for (i7021 in 2 downTo 1) {
        val a7029 = box(7030).put("${0}-${6}".length, (if (c(7034)) i7021 else throw Boom("x7038"))).v
        if (c(7039)) {
            var i7040 = 0
            l7040@ while (i7040++ < 2) {
                t((n(7043) ?: i7040))
                t((n(7047) ?: throw Boom("x7050")))
                t(n(7052)!!)
            }
            t(n(7055).let { if (it == null) return i7021; it + a7029 })
        } else {
            val a7061 = Pair("${i7021}-${p(7065)}".length, (if (c(7066)) 6 else return 1)).second
        }
    }
    val o7071 = box(7071)
    o7071.v = (try { (p(7074) + p(7075) * 2) % 97 } catch (e: Boom) { t(e.message); (if (c(7076)) p(7077) else return 9) })
    o7071.w[s(7081) % 3] += f3(Pair(p(7084), 7).second, "${p(7087)}-${6}".length, listOf(p(7090), p(7091)).last()).toLong()
    t(o7071.v); t(o7071.w[0] + o7071.w[1] + o7071.w[2])
    repeat(3) { i7092 ->
        repeat(3) { i7093 ->
            val a7094 = listOf((try { 2 } catch (e: Boom) { t(e.message); 8 }), run { if (c(7099)) return@run i7093; i7093 }).last()
            var b7102 = (if (c(7103)) p(7104) else throw Boom("x7107"))
        }
        val a7108 = g(1, i7092)
        t(box(7113).put((if (c(7114) && p(7115) > (n(7116) ?: throw Boom("x7119"))) i7092 else p(7121)), (n(7123) ?: return i7092)).v)
    }
    if (c(7127)) {
        var b7128 = listOf(p(7130), p(7131)).last()
    } else {
        if (c(7132)) {
            val a7133 = (n(7135) ?: return 5)
            val o7140 = box(7140)
            o7140.v = (n(7142) ?: s(7144))
            o7140.w[f2((if (c(7146) && a7133 > (n(7148) ?: return a7133)) p(7153) else p(7154)), (try { 0 } catch (e: Boom) { t(e.message); p(7157) })) % 3] += f3(a7133, 1, a7133).toLong()
            t(o7140.v); t(o7140.w[0] + o7140.w[1] + o7140.w[2])
            l7162@ for (i7162 in intArrayOf(3, 4)) {
                val o7166 = box(7166)
                o7166.v = (try { V(8).plus2(i7162, a7133) } catch (e: Boom) { t(e.message); g(9.toLong(), i7162).toInt() })
                o7166.w[f3(i7162, a7133, a7133) % 3] += V(i7162).plus2(a7133, a7133).toLong()
                t(o7166.v); t(o7166.w[0] + o7166.w[1] + o7166.w[2])
                var b7183 = n(7184)!!
            }
        } else {
            l7185@ for (i7185 in 0..s2(p(7187), p(7188)) % 3) {
                var b7189 = s2(i7185, i7185)
                var b7193 = f2(6, i7185)
                t(s2(s2(7, p(7201)), intArrayOf(b7193, p(7204))[b7189 % 2]))
            }
        }
    }
    return 68
}
suspend fun f69(): Int {
    if (c(7206)) {
        var b7207 = s2(0, 4)
        require(c(7211) || c(7212)) { t(9); 1 }
    } else {
        if (c(7212)) {
            t(g(g(p(7216), 9).toLong(), n(7218)!!).toInt())
            try {
                val o7220 = box(7220)
                o7220.v = box(7221).sput((when (2 % 3) { 0 -> p(7224); 1 -> 5; else -> throw Boom("x7228") })).v
                o7220.w[s2(g(9, p(7232)), g(p(7234), s(7233))) % 3] += listOf(n(7237).let { if (it == null) throw Boom("x7241"); it + p(7242) }, s(7243)).last().toLong()
                t(o7220.v); t(o7220.w[0] + o7220.w[1] + o7220.w[2])
                check(c(7244) || c(7245))
                var b7245 = n(7247).let { if (it == null) return p(7250); it + p(7252) }
            } catch (e: Boom) { t(e.message) }
        } else {
            try {
                var b7254 = s(7255)
                val a7256 = g(5, p(7259))
            } catch (e: Boom) { t(e.message) }
        }
    }
    var b7260 = listOf(1, p(7263)).last()
    if (c(7264)) {
        times(3) { i7265 ->
            l7266@ for (i7266 in 1..3) {
                val r7270 = IntArray(3)
                r7270[f2(b7260, run { b7260 = run { if (c(7272)) return@run p(7273); b7260 }; b7260 + 1 }) % 3] = f2(b7260, run { b7260 = f3(b7260, b7260++, p(7277)); b7260 + 1 })
                t(r7270[0] + r7270[1] * 2 + r7270[2] * 3)
                b7260 = n(7280).let { if (it == null) return i7266; it + i7265 }
                val o7285 = box(7285)
                o7285.v += (when ((n(7288) ?: i7266) % 3) { 0 -> g(i7265, p(7292)); 1 -> Pair(b7260, i7265).second; else -> return b7260 })
                o7285.w[(if (c(7300) && i7266 > (n(7302) ?: continue@l7266)) i7266 else b7260) % 3] += listOf(6, p(7310)).last().toLong()
                t(o7285.v); t(o7285.w[0] + o7285.w[1] + o7285.w[2])
            }
            l7311@ for (i7311 in 3 downTo 1) {
                t((when (early(b7260) { x7317 -> f2(x7317, i7265) } % 3) { 0 -> (n(7321) ?: return 7); 1 -> "${i7265}-${b7260}".length; else -> continue@l7311 }))
            }
            l7332@ for (i7332 in 0 until 3) {
                t(f2(b7260, run { b7260 = f3(i7332, i7332, 0); b7260 + 1 }))
                val a7342 = (when (Pair(b7260, b7260).second % 3) { 0 -> g(i7332, 0); 1 -> run { if (c(7350)) return@run i7265; i7332 }; else -> return i7265 })
            }
        }
    } else {
        b7260 = (p(7359) + p(7360) * 2) % 97
    }
    if (c(7361)) {
        b7260 += f2(b7260, run { b7260 = 4; b7260 + 1 })
        if (c(7365)) {
            val r7366 = IntArray(3)
            r7366[f3(b7260, 3, 1) % 3] += g((if (c(7372)) b7260 else return b7260).toLong(), f3(b7260, b7260++, 6)).toInt()
            t(r7366[0] + r7366[1] * 2 + r7366[2] * 3)
            if (c(7379)) {
                val a7380 = (try { 9 } catch (e: Boom) { t(e.message); p(7383) })
                b7260 = f2((n(7387) ?: throw Boom("x7391")), box(7392).sput(0).v)
            } else {
                val r7394 = IntArray(3)
                r7394[box(7395).sput(0).v % 3] = n(7398).let { if (it == null) throw Boom("x7402"); it + b7260 }
                t(r7394[0] + r7394[1] * 2 + r7394[2] * 3)
            }
        } else {
            val a7405 = s2(box(7407).sput(b7260).v, Pair(7, b7260).second)
        }
    } else {
        b7260 += f3(b7260, b7260++, s(7414))
    }
    return 69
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
    drive("f45", { f45() })
    drive("f46", { f46() })
    drive("f47", f47)
    drive("f48", { f48() })
    drive("f49", { f49() })
    drive("f50", { f50() })
    drive("f51", f51)
    drive("f52", { f52() })
    drive("f53", { f53() })
    drive("f54", { f54() })
    drive("f55", f55)
    drive("f56", { f56() })
    drive("f57", { f57() })
    drive("f58", { f58() })
    drive("f59", f59)
    drive("f60", { f60() })
    drive("f61", { f61() })
    drive("f62", { f62() })
    drive("f63", f63)
    drive("f64", { f64() })
    drive("f65", { f65() })
    drive("f66", { f66() })
    drive("f67", f67)
    drive("f68", { f68() })
    drive("f69", { f69() })
}
