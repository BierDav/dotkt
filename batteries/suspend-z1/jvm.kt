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
    t(box(2).put(p(3), p(4)).v)
    l5@ for (i5 in 0 until 2) {
        val a8 = box(9).put((if (c(10) && i5 > (n(12) ?: break@l5)) p(17) else i5), (if (c(19)) p(20) else 8)).v
        times(2) { i22 ->
            l23@ for (i23 in 2 downTo 1) {
                t(run { if (c(27)) return@run n(28)!!; (if (c(29)) i5 else return a8) })
                require(c(34) || c(35))
                t(("${8}-${i22}".length + intArrayOf(a8, a8)[i5 % 2] * 2) % 97)
            }
        }
        l44@ for (i44 in intArrayOf(3, 4)) {
            intArrayOf(4, 5).forEach { i48 ->
                val a49 = (if (c(50) && run { if (c(51)) return@run i44; p(53) } > (n(54) ?: break@l44)) Pair(i44, i44).second else early(a8) { x62 -> f2(x62, 9) })
                var b65 = n(67).let { if (it == null) return 2; it + i44 }
                val a72 = box(73).put(f3(b65, b65++, p(75)), V(p(77)).plus2(i44, p(79))).v
            }
            val o80 = box(80)
            o80.v += (try { g(a8, 1) } catch (e: Boom) { t(e.message); V(i5).plus2(p(87), 4) })
            o80.w[g((if (c(90) && p(91) > (sn(93) ?: break@l5)) a8 else a8), s(89)) % 3] += chk(c(99), a8) { "m99" }.toLong()
            t(o80.v); t(o80.w[0] + o80.w[1] + o80.w[2])
            val r101 = IntArray(3)
            r101[intArrayOf(i5, 6)[p(105) % 2] % 3] = V(1).plus2(i5, a8)
            t(r101[0] + r101[1] * 2 + r101[2] * 3)
        }
    }
    val o110 = box(110)
    o110.v = n(112).let { if (it == null) return 9; it + 9 }
    o110.w[(if (c(118)) Pair(1, p(121)).second else return p(125)) % 3] += g(p(127), 4).toLong()
    t(o110.v); t(o110.w[0] + o110.w[1] + o110.w[2])
    t(box(130).sput(5).v)
    return 0
}
suspend fun f1(): Int {
    l132@ for (i132 in 1..3) {
        val r136 = IntArray(3)
        r136[(if (c(137) && 0 > (n(139) ?: continue@l132)) p(144) else p(145)) % 3] += V(i132).plus2(7, i132)
        t(r136[0] + r136[1] * 2 + r136[2] * 3)
        var b150 = f3(listOf(p(153), 2).last(), g(i132, p(157)), (i132 + i132 * 2) % 97)
        var b161 = g((when (8 % 3) { 0 -> i132; 1 -> 1; else -> return 4 }), s(162))
    }
    val a170 = (if (c(171)) p(172) else 2)
    if (c(174)) {
        val r175 = IntArray(3)
        r175[(if (c(176) && p(177) > (sn(179) ?: throw Boom("x182"))) p(183) else 1) % 3] += f2(p(186), p(187))
        t(r175[0] + r175[1] * 2 + r175[2] * 3)
    } else {
        if (c(188)) {
            l189@ for (i189 in 0..early(7) { x190 -> f2(x190, 4) } % 3) {
                val o193 = box(193)
                o193.v += box(194).put((n(196) ?: p(198)), (if (c(199)) 5 else 4)).v
                o193.w[(chk(c(203), a170) { "m203" } + (if (c(205)) a170 else a170) * 2) % 97 % 3] += g(a170, a170).toLong()
                t(o193.v); t(o193.w[0] + o193.w[1] + o193.w[2])
                val a211 = (if (c(212)) 3 else i189)
                val a215 = n(217).let { if (it == null) return 1; it + a170 }
            }
            var b224 = (n(226) ?: p(228))
        } else {
            l229@ for (i229 in listOf(1, 2)) {
                val o236 = box(236)
                o236.v = V(p(238)).plus2(p(239), 4)
                o236.w[listOf(n(243).let { if (it == null) throw Boom("x246"); it + a170 }, g(i229.toLong(), 9).toInt()).last() % 3] += (try { p(252) } catch (e: Boom) { t(e.message); p(253) }).toLong()
                t(o236.v); t(o236.w[0] + o236.w[1] + o236.w[2])
                var b254 = box(255).put(intArrayOf(i229, 2)[i229 % 2], f2(a170, i229)).v
                b254 += (if (c(264)) g(b254, p(267)) else (a170 + b254 * 2) % 97)
            }
        }
    }
    require(c(271) || c(272)) { t(9); 1 }
    return 1
}
suspend fun f2(): Int {
    repeat(3) { i272 ->
        try {
            var i274 = 0
            l274@ while (i274++ < 2) {
                val a275 = n(276)!!
            }
            l277@ for (i277 in 3 downTo 1) {
                var b285 = "${i277}-${i277}".length
            }
            t("${(sn(293) ?: throw Boom("x296"))}-${listOf(i272, p(299)).last()}".length)
        } catch (e: Boom) { t(e.message) } finally { t("f273") }
    }
    val a300 = run { if (c(301)) return@run 7; 0 }
    val o304 = box(304)
    o304.v = V(a300).plus2(p(307), a300)
    o304.w[s2(n(310)!!, "${a300}-${p(313)}".length) % 3] += box(314).sput((n(316) ?: return p(318))).v.toLong()
    t(o304.v); t(o304.w[0] + o304.w[1] + o304.w[2])
    val a321 = (when (a300 % 3) { 0 -> a300; 1 -> 2; else -> return p(327) })
    return 2
}
val f3: suspend () -> Int = f3@{
    try {
        times(3) { i330 ->
            repeat(3) { i331 ->
                require(c(332) || c(333))
                val o333 = box(333)
                o333.v = chk(c(334), early(p(336)) { x335 -> f2(x335, i331) }) { "m334" }
                o333.w[(try { (sn(341) ?: p(342)) } catch (e: Boom) { t(e.message); Pair(8, i331).second }) % 3] += g(box(347).sput(9).v, g(i330.toLong(), i331).toInt()).toLong()
                t(o333.v); t(o333.w[0] + o333.w[1] + o333.w[2])
                var b352 = s2(box(354).put(2, 9).v, Pair(i331, i330).second)
            }
            t(s2(box(362).put(7, i330).v, f3(i330, i330, p(368))))
        }
        var b369 = (n(371)!! + "${0}-${8}".length * 2) % 97
        var b375 = early((if (c(377)) 8 else return@f3 p(379))) { x376 -> f2(x376, "${b369}-${0}".length) }
    } catch (e: Boom) { t(e.message) } finally { t("f329") }
    val o385 = box(385)
    o385.v += intArrayOf(p(387), p(388))[p(389) % 2]
    o385.w[box(390).put(9, p(392)).v % 3] += listOf(s(394), (if (c(395)) 4 else 1)).last().toLong()
    t(o385.v); t(o385.w[0] + o385.w[1] + o385.w[2])
    if (c(398)) {
        t("${run { if (c(401)) return@run 2; p(403) }}-${Pair(p(405), 3).second}".length)
        require(c(407) || c(408))
        var b408 = intArrayOf(p(410), 1)[0 % 2]
    } else {
        val a413 = n(414)!!
    }
    val a415 = (try { run { if (c(417)) return@run p(418); p(419) } } catch (e: Boom) { t(e.message); (n(421) ?: return@f3 2) })
    3
}
suspend fun f4(): Int {
    if (c(425)) {
        l426@ for (i426 in intArrayOf(3, 4)) {
            if (c(430)) {
                t(g((when (1 % 3) { 0 -> 1; 1 -> 0; else -> continue@l426 }).toLong(), (n(441) ?: 2)).toInt())
                val a443 = (n(445) ?: continue@l426)
                t(f3(8, p(453), i426))
            } else {
                val a455 = ((if (c(457)) p(458) else break@l426) + g(p(463), 3) * 2) % 97
            }
        }
        val a465 = Pair(6, p(468)).second
    } else {
        require(c(469) || c(470))
    }
    val o470 = box(470)
    o470.v = (n(472) ?: (n(475) ?: throw Boom("x479")))
    o470.w[s2(p(481), p(482)) % 3] += g(0, 8).toLong()
    t(o470.v); t(o470.w[0] + o470.w[1] + o470.w[2])
    if (c(486)) {
        t(s(488))
        if (c(489)) {
            try {
                val a491 = s2(g(p(494), p(495)), f3(p(497), p(498), 6))
                t(listOf(a491, 8).last())
            } catch (e: Boom) { t(e.message) } finally { t("f490") }
        } else {
            repeat(3) { i504 ->
                val r505 = IntArray(3)
                r505[V(2).plus2(p(508), p(509)) % 3] = Pair((n(512) ?: throw Boom("x515")), g(p(517), p(518))).second
                t(r505[0] + r505[1] * 2 + r505[2] * 3)
            }
        }
        val o519 = box(519)
        o519.v += run { if (c(520)) return@run 1; p(522) }
        o519.w[(when ((p(525) + p(526) * 2) % 97 % 3) { 0 -> Pair(6, 9).second; 1 -> (n(531) ?: return p(533)); else -> return p(539) }) % 3] += n(541).let { if (it == null) return 0; it + p(547) }.toLong()
        t(o519.v); t(o519.w[0] + o519.w[1] + o519.w[2])
    } else {
        val a548 = n(550).let { if (it == null) throw Boom("x554"); it + 9 }
    }
    var b556 = chk(c(557), p(558)) { "m557" }
    return 4
}
suspend fun f5(): Int {
    val a559 = g((try { 4 } catch (e: Boom) { t(e.message); p(563) }).toLong(), (if (c(564)) p(565) else 5)).toInt()
    if (c(567)) {
        var b568 = listOf((if (c(570)) a559 else return p(572)), intArrayOf(a559, a559)[6 % 2]).last()
        l579@ for (i579 in 0 until 3) {
            l584@ for (i584 in listOf(1, 2)) {
                t((if (c(590) && 9 > (n(592) ?: return i579)) i579 else i579))
            }
            val o598 = box(598)
            o598.v += intArrayOf(f3(b568, b568++, i579), (n(603) ?: continue@l579))[listOf(b568, i579).last() % 2]
            o598.w[g((if (c(611)) i579 else return p(614)), (n(617) ?: return i579)) % 3] += n(622).let { if (it == null) break@l579; it + p(627) }.toLong()
            t(o598.v); t(o598.w[0] + o598.w[1] + o598.w[2])
            if (c(628)) {
                val a629 = intArrayOf(i579, b568)[i579 % 2]
                val a634 = (n(636) ?: return a559)
                val r641 = IntArray(3)
                r641[g(1.toLong(), b568).toInt() % 3] += V(p(646)).plus2(i579, b568)
                t(r641[0] + r641[1] * 2 + r641[2] * 3)
            } else {
                b568 = (if (c(650)) b568 else throw Boom("x654"))
            }
        }
        val o655 = box(655)
        o655.v += g(g(b568.toLong(), a559).toInt().toLong(), early(b568) { x660 -> f2(x660, p(662)) }).toInt()
        o655.w[run { if (c(663)) return@run p(664); b568 } % 3] += (n(667) ?: return 3).toLong()
        t(o655.v); t(o655.w[0] + o655.w[1] + o655.w[2])
    } else {
        var b672 = (when (a559 % 3) { 0 -> a559; 1 -> p(676); else -> throw Boom("x679") })
    }
    val r680 = IntArray(3)
    r680[(if (c(681) && p(682) > (n(683) ?: throw Boom("x686"))) 6 else p(688)) % 3] += (n(690) ?: return 9)
    t(r680[0] + r680[1] * 2 + r680[2] * 3)
    var b694 = (if (c(695) && p(696) > (n(697) ?: return 8)) 0 else p(702))
    pause()
    return 5
}
suspend fun f6(): Int {
    l703@ for (i703 in 0..box(704).put(p(705), p(706)).v % 3) {
        t(intArrayOf((i703 + p(711) * 2) % 97, (when (i703 % 3) { 0 -> p(714); 1 -> i703; else -> return 2 }))[(if (c(719)) p(720) else continue@l703) % 2])
        t((try { (n(727) ?: break@l703) } catch (e: Boom) { t(e.message); n(732)!! }))
        t((9 + p(736) * 2) % 97)
    }
    l737@ for (i737 in 3 downTo 1) {
        val a744 = chk(c(745), p(746)) { "m745" }
        var b747 = f2(listOf(a744, i737).last(), listOf(a744, 0).last())
    }
    if (c(755)) {
        val a756 = s2(1, p(759))
    } else {
        val o760 = box(760)
        o760.v += s2((try { 3 } catch (e: Boom) { t(e.message); p(764) }), box(765).sput(2).v)
        o760.w[(try { p(768) } catch (e: Boom) { t(e.message); p(769) }) % 3] += early(p(771)) { x770 -> f2(x770, p(772)) }.toLong()
        t(o760.v); t(o760.w[0] + o760.w[1] + o760.w[2])
    }
    l773@ for (i773 in intArrayOf(3, 4)) {
        intArrayOf(4, 5).forEach { i776 ->
            if (c(777)) {
                val a778 = g(i776.toLong(), i776).toInt()
                var b782 = (if (c(783)) i773 else i776)
            } else {
                val r786 = IntArray(3)
                r786[g(chk(c(788), i776) { "m788" }.toLong(), "${6}-${i776}".length).toInt() % 3] += (n(794) ?: break@l773)
                t(r786[0] + r786[1] * 2 + r786[2] * 3)
            }
        }
    }
    return 6
}
val f7: suspend () -> Int = f7@{
    l798@ for (i798 in 3 downTo 1) {
        val r802 = IntArray(3)
        r802[f2(n(805).let { if (it == null) break@l798; it + 8 }, (n(811) ?: 9)) % 3] = (if (c(813)) f3(i798, i798, i798) else early(8) { x818 -> f2(x818, p(820)) })
        t(r802[0] + r802[1] * 2 + r802[2] * 3)
        if (c(821)) {
            val a822 = (n(825).let { if (it == null) throw Boom("x828"); it + p(829) } + (if (c(830) && 6 > (n(832) ?: continue@l798)) i798 else i798) * 2) % 97
        } else {
            times(2) { i838 ->
                var b839 = (when (box(841).put(2, i798).v % 3) { 0 -> (n(845) ?: return@f7 i798); 1 -> (n(850) ?: break@l798); else -> return@f7 i838 })
                val a858 = intArrayOf(p(860), b839)[b839 % 2]
            }
        }
    }
    var b863 = box(864).sput(6).v
    var i866 = 0
    l866@ while (i866++ < 2) {
        t((try { i866 } catch (e: Boom) { t(e.message); i866 }))
        var b871 = (try { f2(4, i866) } catch (e: Boom) { t(e.message); box(876).put(9, i866).v })
    }
    t((sn(882) ?: throw Boom("x885")))
    7
}
suspend fun f8(): Int {
    l886@ for (i886 in intArrayOf(3, 4)) {
        val a890 = (if (c(891)) p(892) else continue@l886)
        t(listOf(a890, i886).last())
        if (c(900)) {
            t(n(903).let { if (it == null) return p(905); it + 1 })
        } else {
            val a908 = "${(if (c(910)) p(911) else throw Boom("x914"))}-${n(915)!!}".length
        }
    }
    var b916 = g(f3(7, 9, p(921)), s(917))
    if (c(922)) {
        try {
            intArrayOf(4, 5).forEach { i924 ->
                t(Pair(f3(b916, b916, i924), early(i924) { x931 -> f2(x931, i924) }).second)
                require(c(934) || c(935))
                val a935 = (n(937) ?: throw Boom("x940"))
            }
        } catch (e: Boom) { t(e.message) } finally { t("f923") }
    } else {
        var b941 = box(942).sput(g(b916, 0)).v
    }
    l946@ for (i946 in 3 downTo 1) {
        l951@ for (i951 in intArrayOf(3, 4)) {
            l953@ for (i953 in 1..2) {
                t((n(959) ?: return 7))
                val o963 = box(963)
                o963.v += run { if (c(964)) return@run f3(i946, 0, i951); n(970).let { if (it == null) return i951; it + i953 } }
                o963.w[(if (c(975) && i951 > (n(977) ?: continue@l946)) 0 else 7) % 3] += n(984).let { if (it == null) break@l946; it + p(988) }.toLong()
                t(o963.v); t(o963.w[0] + o963.w[1] + o963.w[2])
                val r989 = IntArray(3)
                r989[g(g(b916, p(993)).toLong(), (if (c(994)) i946 else continue@l946)).toInt() % 3] = (try { i946 } catch (e: Boom) { t(e.message); 5 })
                t(r989[0] + r989[1] * 2 + r989[2] * 3)
            }
            intArrayOf(4, 5).forEach { i1002 ->
                val o1003 = box(1003)
                o1003.v += (n(1005) ?: (when (i1002 % 3) { 0 -> i946; 1 -> i946; else -> return i951 }))
                o1003.w[(try { g(i951, 6) } catch (e: Boom) { t(e.message); Pair(i946, b916).second }) % 3] += intArrayOf(i946, i946)[9 % 2].toLong()
                t(o1003.v); t(o1003.w[0] + o1003.w[1] + o1003.w[2])
                b916 += (n(1026) ?: break@l946)
            }
        }
        t(V(listOf(b916, p(1034)).last()).plus2(f3(b916, b916++, 3), chk(c(1037), p(1038)) { "m1037" }))
        l1039@ for (i1039 in 3 downTo 1) {
            b916 += s2(s(1051), chk(c(1052), 7) { "m1052" })
            try {
                t(s2(f3(b916, b916, p(1060)), V(0).plus2(3, i1039)))
            } catch (e: Boom) { t(e.message) }
        }
    }
    return 8
}
suspend fun f9(): Int {
    val a1065 = f3(0, p(1068), 5)
    val a1070 = g(p(1072).toLong(), a1065).toInt()
    try {
        val r1075 = IntArray(3)
        r1075[(if (c(1076)) 6 else return a1065) % 3] += f2(p(1082), 8)
        t(r1075[0] + r1075[1] * 2 + r1075[2] * 3)
        t((if (c(1085)) a1065 else 1))
    } catch (e: Boom) { t(e.message) }
    t(s2(p(1090), 3))
    return 9
}
suspend fun f10(): Int {
    l1092@ for (i1092 in 1..3) {
        check(c(1096) || c(1097))
    }
    var b1097 = V(p(1099)).plus2(3, 4)
    var i1102 = 0
    l1102@ while (i1102++ < 3) {
        l1103@ for (i1103 in intArrayOf(3, 4)) {
            b1097 = n(1108).let { if (it == null) continue@l1103; it + 8 }
            l1114@ for (i1114 in listOf(1, 2)) {
                var b1119 = (i1102 + i1102 * 2) % 97
                t(g(4.toLong(), p(1126)).toInt())
                val o1127 = box(1127)
                o1127.v += (n(1129) ?: throw Boom("x1132"))
                o1127.w[f3(b1119, b1119++, g(p(1136), 6)) % 3] += f3(V(b1097).plus2(p(1141), 5), V(9).plus2(3, p(1146)), run { if (c(1147)) return@run p(1148); p(1149) }).toLong()
                t(o1127.v); t(o1127.w[0] + o1127.w[1] + o1127.w[2])
            }
            var b1150 = "${(n(1153) ?: p(1154))}-${f3(b1097, b1097++, i1102)}".length
        }
        check(c(1157) || c(1158))
        t((sn(1161) ?: p(1162)))
    }
    val a1163 = early(n(1165)!!) { x1164 -> f2(x1164, (b1097 + b1097 * 2) % 97) }
    return 10
}
val f11: suspend () -> Int = f11@{
    l1169@ for (i1169 in 0 until 2) {
        repeat(2) { i1175 ->
            l1176@ for (i1176 in 0..(when (i1175 % 3) { 0 -> i1175; 1 -> i1169; else -> throw Boom("x1183") }) % 3) {
                t(g(listOf(i1169, i1169).last().toLong(), f3(i1175, i1176, i1169)).toInt())
                t((when (V(i1169).plus2(i1169, i1169) % 3) { 0 -> (n(1200) ?: return@f11 p(1202)); 1 -> g(3.toLong(), 3).toInt(); else -> return@f11 i1176 }))
            }
            t(intArrayOf(f2(i1175, i1169), f3(i1169, p(1218), i1169))[(i1169 + p(1222) * 2) % 97 % 2])
            t(f3(Pair(i1169, i1175).second, g(p(1229).toLong(), 9).toInt(), "${p(1232)}-${i1175}".length))
        }
        var b1234 = box(1235).put((n(1237) ?: continue@l1169), (try { p(1242) } catch (e: Boom) { t(e.message); i1169 })).v
        intArrayOf(4, 5).forEach { i1244 ->
            try {
                b1234 = (n(1248) ?: return@f11 b1234)
                val r1252 = IntArray(3)
                r1252[(if (c(1253)) (1 + i1244 * 2) % 97 else return@f11 i1244) % 3] = intArrayOf(Pair(b1234, p(1264)).second, n(1266).let { if (it == null) return@f11 i1244; it + i1169 })[intArrayOf(i1244, i1244)[i1169 % 2] % 2]
                t(r1252[0] + r1252[1] * 2 + r1252[2] * 3)
            } catch (e: Boom) { t(e.message) }
            t(early(run { if (c(1277)) return@run i1169; i1169 }) { x1276 -> f2(x1276, early(p(1281)) { x1280 -> f2(x1280, i1244) }) })
            t(listOf(i1244, i1169).last())
        }
    }
    var i1287 = 0
    l1287@ while (i1287++ < 3) {
        times(3) { i1288 ->
            l1289@ for (i1289 in 0..V(2).plus2(p(1292), p(1293)) % 3) {
                val a1294 = n(1296).let { if (it == null) throw Boom("x1299"); it + i1288 }
                val o1301 = box(1301)
                o1301.v = (if (c(1302)) p(1303) else p(1304))
                o1301.w[g(9, i1288) % 3] += Pair(i1287, i1289).second.toLong()
                t(o1301.v); t(o1301.w[0] + o1301.w[1] + o1301.w[2])
            }
            l1311@ for (i1311 in listOf(1, 2)) {
                require(c(1315) || c(1316))
            }
            val r1316 = IntArray(3)
            r1316[early(i1288) { x1317 -> f2(x1317, i1287) } % 3] = f2(Pair(i1288, 2).second, n(1325).let { if (it == null) continue@l1287; it + i1287 })
            t(r1316[0] + r1316[1] * 2 + r1316[2] * 3)
        }
    }
    check(c(1330) || c(1331))
    t((n(1333) ?: return@f11 6))
    11
}
suspend fun f12(): Int {
    l1337@ for (i1337 in 2 downTo 1) {
        var b1341 = sn(1344).let { if (it == null) break@l1337; it + 5 }
    }
    repeat(3) { i1349 ->
        val r1350 = IntArray(3)
        r1350[(try { i1349 } catch (e: Boom) { t(e.message); 4 }) % 3] += (1 + p(1356) * 2) % 97
        t(r1350[0] + r1350[1] * 2 + r1350[2] * 3)
        var b1357 = (try { (when (i1349 % 3) { 0 -> i1349; 1 -> 4; else -> return p(1364) }) } catch (e: Boom) { t(e.message); listOf(i1349, 3).last() })
        var b1369 = (if (c(1370)) p(1371) else b1357)
    }
    if (c(1373)) {
        var b1374 = (n(1376) ?: p(1378))
        val o1379 = box(1379)
        o1379.v += (try { p(1381) } catch (e: Boom) { t(e.message); b1374 })
        o1379.w[(n(1384) ?: return 9) % 3] += f3(b1374, b1374++, 2).toLong()
        t(o1379.v); t(o1379.w[0] + o1379.w[1] + o1379.w[2])
        l1391@ for (i1391 in 0 until 2) {
            intArrayOf(4, 5).forEach { i1394 ->
                var b1395 = (if (c(1396)) g(i1394.toLong(), 1).toInt() else (when (i1391 % 3) { 0 -> 1; 1 -> 5; else -> return 9 }))
            }
        }
    } else {
        var b1407 = g(early(p(1410)) { x1409 -> f2(x1409, p(1411)) }.toLong(), intArrayOf(0, p(1414))[7 % 2]).toInt()
    }
    val o1416 = box(1416)
    o1416.v += "${n(1419).let { if (it == null) return p(1422); it + 9 }}-${g(p(1426), p(1427))}".length
    o1416.w[s(1428) % 3] += V(0).plus2(p(1431), p(1432)).toLong()
    t(o1416.v); t(o1416.w[0] + o1416.w[1] + o1416.w[2])
    return 12
}
suspend fun f13(): Int {
    val o1433 = box(1433)
    o1433.v += (n(1435) ?: throw Boom("x1439"))
    o1433.w[(n(1442) ?: return 8) % 3] += (if (c(1448) && run { if (c(1449)) return@run p(1450); 1 } > (n(1452) ?: return p(1454))) (if (c(1458)) 2 else throw Boom("x1462")) else run { if (c(1463)) return@run 4; 2 }).toLong()
    t(o1433.v); t(o1433.w[0] + o1433.w[1] + o1433.w[2])
    val r1466 = IntArray(3)
    r1466[(p(1468) + p(1469) * 2) % 97 % 3] += V(9).plus2(p(1472), 0)
    t(r1466[0] + r1466[1] * 2 + r1466[2] * 3)
    var i1474 = 0
    l1474@ while (i1474++ < 3) {
        var b1475 = (if (c(1476)) i1474 else return p(1479))
        val r1481 = IntArray(3)
        r1481[(i1474 + p(1484) * 2) % 97 % 3] += (n(1486) ?: return i1474)
        t(r1481[0] + r1481[1] * 2 + r1481[2] * 3)
    }
    t(n(1491)!!)
    return 13
}
suspend fun f14(): Int {
    val a1492 = "${n(1495).let { if (it == null) return 7; it + p(1500) }}-${(if (c(1501)) p(1502) else throw Boom("x1505"))}".length
    var b1506 = g(a1492.toLong(), a1492).toInt()
    var i1510 = 0
    l1510@ while (i1510++ < 3) {
        var i1511 = 0
        l1511@ while (i1511++ < 2) {
            val a1512 = early(chk(c(1514), p(1515)) { "m1514" }) { x1513 -> f2(x1513, g(i1510.toLong(), i1511).toInt()) }
        }
    }
    b1506 = n(1521).let { if (it == null) return b1506; it + b1506 }
    return 14
}
val f15: suspend () -> Int = f15@{
    val a1528 = (when ((if (c(1530) && p(1531) > (sn(1533) ?: return@f15 6)) 9 else 3) % 3) { 0 -> g(7, s(1539)); 1 -> V(9).plus2(5, 1); else -> throw Boom("x1547") })
    l1549@ for (i1549 in 0..g(8, s(1550)) % 3) {
        val r1552 = IntArray(3)
        r1552[chk(c(1553), a1528) { "m1553" } % 3] += (try { V(9).plus2(a1528, p(1559)) } catch (e: Boom) { t(e.message); (if (c(1560)) 2 else i1549) })
        t(r1552[0] + r1552[1] * 2 + r1552[2] * 3)
        check(c(1563) || c(1564))
    }
    var b1564 = intArrayOf((try { 3 } catch (e: Boom) { t(e.message); p(1568) }), (if (c(1569)) 6 else throw Boom("x1573")))["${5}-${1}".length % 2]
    val r1577 = IntArray(3)
    r1577[(try { b1564 } catch (e: Boom) { t(e.message); p(1580) }) % 3] += (if (c(1581)) (if (c(1582)) p(1583) else a1528) else return@f15 a1528)
    t(r1577[0] + r1577[1] * 2 + r1577[2] * 3)
    15
}
suspend fun f16(): Int {
    val a1589 = f3((if (c(1591)) p(1592) else throw Boom("x1595")), box(1596).sput(1).v, f2(3, 9))
    if (c(1601)) {
        val a1602 = s2(7, 8)
        val r1606 = IntArray(3)
        r1606[(p(1608) + 5 * 2) % 97 % 3] += intArrayOf(a1589, a1589)[a1602 % 2]
        t(r1606[0] + r1606[1] * 2 + r1606[2] * 3)
        l1614@ for (i1614 in 3 downTo 1) {
            l1616@ for (i1616 in intArrayOf(3, 4)) {
                var b1620 = intArrayOf(f3(i1616, a1602, 8), (try { p(1627) } catch (e: Boom) { t(e.message); a1602 }))[n(1630).let { if (it == null) throw Boom("x1633"); it + a1589 } % 2]
            }
            try {
                t(n(1638).let { if (it == null) return 3; it + a1602 })
            } catch (e: Boom) { t(e.message) }
        }
    } else {
        val a1644 = s2(1, p(1647))
    }
    if (c(1648)) {
        require(c(1649) || c(1650))
    } else {
        l1650@ for (i1650 in 0..run { if (c(1651)) return@run p(1652); a1589 } % 3) {
            times(2) { i1654 ->
                t((when ((if (c(1657)) i1654 else p(1659)) % 3) { 0 -> n(1660)!!; 1 -> early(5) { x1661 -> f2(x1661, i1650) }; else -> break@l1650 }))
                val a1668 = n(1669)!!
            }
            val a1670 = s2((when (a1589 % 3) { 0 -> p(1674); 1 -> a1589; else -> return p(1676) }), V(4).plus2(9, p(1682)))
        }
    }
    val r1683 = IntArray(3)
    r1683[(if (c(1684) && (p(1686) + p(1687) * 2) % 97 > (sn(1689) ?: return a1589)) n(1694)!! else f3(0, 4, p(1698))) % 3] = early((try { 5 } catch (e: Boom) { t(e.message); p(1702) })) { x1699 -> f2(x1699, (if (c(1703)) p(1704) else 0)) }
    t(r1683[0] + r1683[1] * 2 + r1683[2] * 3)
    return 16
}
suspend fun f17(): Int {
    if (c(1706)) {
        require(c(1707) || c(1708))
        t((6 + p(1711) * 2) % 97)
        val a1712 = n(1714).let { if (it == null) return p(1718); it + 3 }
    } else {
        var i1720 = 0
        l1720@ while (i1720++ < 3) {
            times(3) { i1721 ->
                val a1722 = g(p(1724).toLong(), p(1725)).toInt()
                val o1726 = box(1726)
                o1726.v = listOf((if (c(1728) && i1720 > (n(1730) ?: throw Boom("x1733"))) a1722 else p(1735)), box(1736).put(0, i1721).v).last()
                o1726.w[box(1739).put(i1720, 7).v % 3] += g(p(1743).toLong(), 2).toInt().toLong()
                t(o1726.v); t(o1726.w[0] + o1726.w[1] + o1726.w[2])
                check(c(1745) || c(1746))
            }
            var b1746 = "${i1720}-${7}".length
            val a1750 = run { if (c(1751)) return@run (if (c(1752) && i1720 > (n(1754) ?: throw Boom("x1757"))) p(1758) else i1720); listOf(i1720, p(1762)).last() }
        }
    }
    val a1763 = Pair(intArrayOf(p(1766), 9)[2 % 2], n(1770).let { if (it == null) return 7; it + 4 }).second
    t(listOf(g(a1763.toLong(), a1763).toInt(), (p(1781) + 3 * 2) % 97).last())
    require(c(1783) || c(1784)) { t(9); 1 }
    pause()
    return 17
}
suspend fun f18(): Int {
    try {
        val o1785 = box(1785)
        o1785.v += g(g(5, s(1787)).toLong(), (when (9 % 3) { 0 -> p(1791); 1 -> 2; else -> return 0 })).toInt()
        o1785.w[(if (c(1796) && p(1797) > (n(1798) ?: return p(1801))) 3 else 5) % 3] += chk(c(1805), 6) { "m1805" }.toLong()
        t(o1785.v); t(o1785.w[0] + o1785.w[1] + o1785.w[2])
        l1807@ for (i1807 in 0 until 3) {
            l1811@ for (i1811 in 0 until 3) {
                val a1819 = V(i1811).plus2(i1811, i1807)
                val a1824 = n(1826).let { if (it == null) continue@l1811; it + a1819 }
            }
            var b1832 = box(1833).put(intArrayOf(i1807, i1807)[4 % 2], chk(c(1838), p(1839)) { "m1838" }).v
            val o1840 = box(1840)
            o1840.v = (n(1842) ?: return b1832)
            o1840.w[(if (c(1847) && 0 > (n(1849) ?: break@l1807)) p(1853) else b1832) % 3] += early(p(1856)) { x1855 -> f2(x1855, 5) }.toLong()
            t(o1840.v); t(o1840.w[0] + o1840.w[1] + o1840.w[2])
        }
        val a1858 = s2(p(1860), p(1861))
    } catch (e: Boom) { t(e.message) } finally { t("f1784") }
    val a1862 = n(1864).let { if (it == null) throw Boom("x1868"); it + 2 }
    var i1871 = 0
    l1871@ while (i1871++ < 3) {
        t((n(1874) ?: throw Boom("x1878")))
        t(n(1881)!!)
        repeat(3) { i1882 ->
            val a1883 = (try { run { if (c(1885)) return@run p(1886); p(1887) } } catch (e: Boom) { t(e.message); (if (c(1888) && i1871 > (n(1890) ?: break@l1871)) i1882 else 4) })
            val r1896 = IntArray(3)
            r1896[listOf(p(1898), a1883).last() % 3] += (n(1901) ?: a1862)
            t(r1896[0] + r1896[1] * 2 + r1896[2] * 3)
        }
    }
    l1903@ for (i1903 in 3 downTo 1) {
        val a1907 = f2((n(1910) ?: a1862), chk(c(1912), 3) { "m1912" })
        l1914@ for (i1914 in 0..(if (c(1915)) 1 else continue@l1903) % 3) {
            val o1920 = box(1920)
            o1920.v += Pair(early(i1903) { x1922 -> f2(x1922, a1907) }, g(a1862.toLong(), 0).toInt()).second
            o1920.w[(n(1929) ?: a1907) % 3] += V(listOf(a1907, 0).last()).plus2(intArrayOf(i1914, p(1937))[i1914 % 2], intArrayOf(7, i1914)[i1914 % 2]).toLong()
            t(o1920.v); t(o1920.w[0] + o1920.w[1] + o1920.w[2])
            if (c(1943)) {
                t(V(p(1946)).plus2(i1914, a1862))
            } else {
                val r1949 = IntArray(3)
                r1949[listOf(a1907, p(1952)).last() % 3] += V(a1907).plus2(i1903, a1862)
                t(r1949[0] + r1949[1] * 2 + r1949[2] * 3)
            }
            t(box(1958).put(g(a1862, i1914), "${i1914}-${i1903}".length).v)
        }
        val a1965 = (when (a1862 % 3) { 0 -> a1907; 1 -> 4; else -> throw Boom("x1972") })
    }
    return 18
}
val f19: suspend () -> Int = f19@{
    val r1973 = IntArray(3)
    r1973[run { if (c(1974)) return@run listOf(3, p(1977)).last(); f2(7, p(1980)) } % 3] = V(chk(c(1982), 2) { "m1982" }).plus2(f3(p(1985), 8, p(1987)), listOf(0, p(1990)).last())
    t(r1973[0] + r1973[1] * 2 + r1973[2] * 3)
    if (c(1991)) {
        check(c(1992) || c(1993)) { t(9); 1 }
        l1993@ for (i1993 in intArrayOf(3, 4)) {
            val o1997 = box(1997)
            o1997.v = f3(box(1999).put(1, p(2001)).v, "${p(2003)}-${p(2004)}".length, f3(7, i1993, 3))
            o1997.w[n(2009)!! % 3] += n(2011).let { if (it == null) return@f19 4; it + i1993 }.toLong()
            t(o1997.v); t(o1997.w[0] + o1997.w[1] + o1997.w[2])
        }
        check(c(2017) || c(2018))
    } else {
        var i2018 = 0
        l2018@ while (i2018++ < 2) {
            val a2019 = run { if (c(2020)) return@run i2018; 2 }
            l2023@ for (i2023 in intArrayOf(3, 4)) {
                t(run { if (c(2028)) return@run i2018; p(2030) })
                t(g((try { i2018 } catch (e: Boom) { t(e.message); i2023 }), s(2032)))
                t(s(2037))
            }
            check(c(2038) || c(2039))
        }
    }
    require(c(2039) || c(2040))
    l2040@ for (i2040 in 0 until 2) {
        val o2044 = box(2044)
        o2044.v += s(2045)
        o2044.w[box(2046).sput(i2040).v % 3] += listOf(V(p(2050)).plus2(i2040, p(2052)), box(2053).put(p(2054), 9).v).last().toLong()
        t(o2044.v); t(o2044.w[0] + o2044.w[1] + o2044.w[2])
    }
    19
}
suspend fun f20(): Int {
    l2056@ for (i2056 in 1..2) {
        val a2060 = g(s2(i2056, p(2064)), s2(p(2066), p(2067)))
        if (c(2068)) {
            l2069@ for (i2069 in 1..3) {
                check(c(2073) || c(2074)) { t(9); 1 }
                val a2074 = early((if (c(2076)) p(2077) else break@l2056)) { x2075 -> f2(x2075, Pair(i2069, p(2083)).second) }
                require(c(2084) || c(2085))
            }
        } else {
            val a2085 = n(2086)!!
        }
    }
    val r2087 = IntArray(3)
    r2087[(n(2089) ?: return p(2092)) % 3] = V(2).plus2(1, p(2097))
    t(r2087[0] + r2087[1] * 2 + r2087[2] * 3)
    val o2098 = box(2098)
    o2098.v = g(3, s(2099))
    o2098.w[(if (c(2101)) s2(p(2103), 2) else return 3) % 3] += n(2110).let { if (it == null) throw Boom("x2114"); it + 4 }.toLong()
    t(o2098.v); t(o2098.w[0] + o2098.w[1] + o2098.w[2])
    if (c(2116)) {
        val r2117 = IntArray(3)
        r2117[n(2119).let { if (it == null) return 5; it + p(2124) } % 3] += f3(p(2126), p(2127), p(2128))
        t(r2117[0] + r2117[1] * 2 + r2117[2] * 3)
        l2129@ for (i2129 in intArrayOf(3, 4)) {
            var b2137 = chk(c(2138), p(2139)) { "m2138" }
            try {
                t(intArrayOf(chk(c(2143), i2129) { "m2143" }, early(b2137) { x2145 -> f2(x2145, b2137) })[listOf(3, 2).last() % 2])
            } catch (e: Boom) { t(e.message) }
        }
    } else {
        t(run { if (c(2152)) return@run p(2153); p(2154) })
    }
    return 20
}
suspend fun f21(): Int {
    val a2155 = intArrayOf((if (c(2157)) 8 else 8), s2(p(2161), 0))["${p(2164)}-${2}".length % 2]
    val o2166 = box(2166)
    o2166.v += run { if (c(2167)) return@run 1; p(2169) }
    o2166.w[(if (c(2170)) f3(p(2172), p(2173), 3) else throw Boom("x2177")) % 3] += s2(s2(a2155, 8), s(2183)).toLong()
    t(o2166.v); t(o2166.w[0] + o2166.w[1] + o2166.w[2])
    require(c(2184) || c(2185))
    val a2185 = early(5) { x2186 -> f2(x2186, a2155) }
    return 21
}
suspend fun f22(): Int {
    t(n(2191).let { if (it == null) throw Boom("x2195"); it + 7 })
    l2198@ for (i2198 in 1..3) {
        l2201@ for (i2201 in 0..Pair(0, p(2204)).second % 3) {
            t((if (c(2206) && chk(c(2207), i2198) { "m2207" } > (n(2209) ?: throw Boom("x2212"))) (when (i2198 % 3) { 0 -> p(2216); 1 -> p(2217); else -> return i2198 }) else V(p(2222)).plus2(i2201, i2198)))
            val a2225 = (n(2227) ?: break@l2198)
        }
    }
    t((if (c(2232)) (n(2234) ?: throw Boom("x2238")) else return p(2239)))
    if (c(2243)) {
        l2244@ for (i2244 in 3 downTo 1) {
            val o2249 = box(2249)
            o2249.v = (if (c(2250)) (try { p(2252) } catch (e: Boom) { t(e.message); 0 }) else (p(2255) + i2244 * 2) % 97)
            o2249.w[(sn(2259) ?: continue@l2244) % 3] += (n(2264) ?: p(2266)).toLong()
            t(o2249.v); t(o2249.w[0] + o2249.w[1] + o2249.w[2])
        }
        var b2267 = s2(8, p(2270))
        if (c(2271)) {
            var b2272 = f3(b2267, b2267++, (n(2275) ?: 5))
            if (c(2278)) {
                val a2279 = (if (c(2280)) (b2267 + b2267 * 2) % 97 else throw Boom("x2286"))
                val o2288 = box(2288)
                o2288.v += "${f2(a2279, p(2292))}-${box(2293).put(b2272, p(2295)).v}".length
                o2288.w[n(2296)!! % 3] += chk(c(2297), 9) { "m2297" }.toLong()
                t(o2288.v); t(o2288.w[0] + o2288.w[1] + o2288.w[2])
                var b2299 = f2(b2267, run { b2267 = listOf(p(2302), a2279).last(); b2267 + 1 })
            } else {
                val o2304 = box(2304)
                o2304.v += (when ((n(2307) ?: throw Boom("x2311")) % 3) { 0 -> f3(p(2313), b2267, p(2315)); 1 -> sn(2318).let { if (it == null) throw Boom("x2321"); it + 8 }; else -> return p(2324) })
                o2304.w[(if (c(2327) && (n(2329) ?: throw Boom("x2333")) > (n(2334) ?: throw Boom("x2338"))) g(4.toLong(), 9).toInt() else listOf(p(2344), 1).last()) % 3] += f2(b2272, run { b2272 = p(2347); b2272 + 1 }).toLong()
                t(o2304.v); t(o2304.w[0] + o2304.w[1] + o2304.w[2])
            }
            l2348@ for (i2348 in listOf(1, 2)) {
                val a2352 = (if (c(2353) && b2267 > (n(2355) ?: continue@l2348)) p(2359) else b2267)
            }
        } else {
            val a2361 = g(g(5, s(2363)).toLong(), (if (c(2365)) p(2366) else return p(2367))).toInt()
        }
    } else {
        l2370@ for (i2370 in 3 downTo 1) {
            if (c(2374)) {
                t(g((n(2378) ?: return p(2381)).toLong(), s(2383)).toInt())
                t(n(2385)!!)
                val r2386 = IntArray(3)
                r2386[s2(box(2388).put(p(2389), p(2390)).v, box(2391).sput(7).v) % 3] = "${n(2394)!!}-${n(2395)!!}".length
                t(r2386[0] + r2386[1] * 2 + r2386[2] * 3)
            } else {
                t(run { if (c(2397)) return@run 5; 2 })
            }
            val o2400 = box(2400)
            o2400.v = s2(f2(p(2403), 3), (1 + i2370 * 2) % 97)
            o2400.w[s2(s2(p(2410), p(2411)), box(2412).put(p(2413), 2).v) % 3] += V((if (c(2416) && i2370 > (sn(2419) ?: break@l2370)) 1 else i2370)).plus2(g(4, p(2427)), f3(p(2429), i2370, p(2431))).toLong()
            t(o2400.v); t(o2400.w[0] + o2400.w[1] + o2400.w[2])
            val o2432 = box(2432)
            o2432.v = run { if (c(2433)) return@run g(8, 0); (sn(2439) ?: throw Boom("x2442")) }
            o2432.w[n(2444).let { if (it == null) return i2370; it + i2370 } % 3] += s2(6, 7).toLong()
            t(o2432.v); t(o2432.w[0] + o2432.w[1] + o2432.w[2])
        }
    }
    return 22
}
val f23: suspend () -> Int = f23@{
    var i2453 = 0
    l2453@ while (i2453++ < 2) {
        l2454@ for (i2454 in 0 until 2) {
            try {
                val a2461 = listOf(i2453, 3).last()
                val r2465 = IntArray(3)
                r2465[(n(2467) ?: return@f23 p(2469)) % 3] = ((if (c(2473)) a2461 else return@f23 a2461) + run { if (c(2478)) return@run i2454; a2461 } * 2) % 97
                t(r2465[0] + r2465[1] * 2 + r2465[2] * 3)
            } catch (e: Boom) { t(e.message) }
            try {
                var b2482 = f2(i2453, p(2485))
                b2482 = (run { if (c(2488)) return@run i2454; b2482 } + n(2492).let { if (it == null) return@f23 i2453; it + p(2496) } * 2) % 97
            } catch (e: Boom) { t(e.message) } finally { t("f2481") }
            val o2497 = box(2497)
            o2497.v = (if (c(2498)) (n(2500) ?: break@l2454) else return@f23 i2454)
            o2497.w[n(2508)!! % 3] += (i2453 + p(2511) * 2) % 97.toLong()
            t(o2497.v); t(o2497.w[0] + o2497.w[1] + o2497.w[2])
        }
        l2512@ for (i2512 in listOf(1, 2)) {
            check(c(2514) || c(2515)) { t(9); 1 }
            var b2515 = (n(2517) ?: return@f23 i2512)
        }
    }
    check(c(2522) || c(2523))
    t(run { if (c(2524)) return@run f2(p(2526), 4); "${0}-${4}".length })
    val a2531 = f2((n(2534) ?: return@f23 p(2536)), (if (c(2538)) 1 else throw Boom("x2542")))
    23
}
suspend fun f24(): Int {
    t((when (p(2545) % 3) { 0 -> 1; 1 -> p(2547); else -> return 1 }))
    val r2551 = IntArray(3)
    r2551[s2(s2(4, 4), V(8).plus2(4, p(2559))) % 3] += f2(p(2561), p(2562))
    t(r2551[0] + r2551[1] * 2 + r2551[2] * 3)
    if (c(2563)) {
        intArrayOf(4, 5).forEach { i2564 ->
            try {
                val o2566 = box(2566)
                o2566.v = listOf(i2564, p(2569)).last()
                o2566.w[f3(3, 5, 0) % 3] += g((if (c(2575) && p(2576) > (sn(2578) ?: throw Boom("x2581"))) p(2582) else 0), n(2584)!!).toLong()
                t(o2566.v); t(o2566.w[0] + o2566.w[1] + o2566.w[2])
                t(s2(i2564, p(2588)))
                var b2589 = (n(2591) ?: throw Boom("x2595"))
            } catch (e: Boom) { t(e.message) }
        }
        val r2597 = IntArray(3)
        r2597[n(2598)!! % 3] = V((n(2601) ?: p(2603))).plus2((if (c(2604) && p(2605) > (sn(2607) ?: return 7)) 1 else 2), listOf(p(2614), p(2615)).last())
        t(r2597[0] + r2597[1] * 2 + r2597[2] * 3)
    } else {
        var b2616 = box(2617).sput(p(2618)).v
    }
    l2619@ for (i2619 in 0..Pair(0, p(2622)).second % 3) {
        val a2623 = box(2624).put(f3(p(2626), i2619, i2619), n(2630).let { if (it == null) return 8; it + 5 }).v
        var b2635 = listOf(i2619, p(2638)).last()
    }
    return 24
}
suspend fun f25(): Int {
    var b2639 = (if (c(2640)) (try { 4 } catch (e: Boom) { t(e.message); p(2643) }) else f2(p(2645), 8))
    t("${box(2649).sput(b2639).v}-${intArrayOf(b2639, p(2653))[7 % 2]}".length)
    l2655@ for (i2655 in listOf(1, 2)) {
        require(c(2660) || c(2661))
    }
    t(run { if (c(2662)) return@run (p(2664) + 8 * 2) % 97; Pair(p(2667), b2639).second })
    return 25
}
suspend fun f26(): Int {
    intArrayOf(4, 5).forEach { i2669 ->
        try {
            val a2671 = (if (c(2672)) i2669 else return p(2674))
        } catch (e: Boom) { t(e.message) }
    }
    t(s(2678))
    val a2679 = Pair(p(2681), p(2682)).second
    times(3) { i2683 ->
        times(2) { i2684 ->
            val o2685 = box(2685)
            o2685.v += early(f3(i2684, a2679, p(2690))) { x2686 -> f2(x2686, "${i2683}-${p(2693)}".length) }
            o2685.w[(n(2695)!! + n(2697).let { if (it == null) throw Boom("x2700"); it + a2679 } * 2) % 97 % 3] += (if (c(2702)) early(i2683) { x2703 -> f2(x2703, 5) } else box(2706).put(i2683, 7).v).toLong()
            t(o2685.v); t(o2685.w[0] + o2685.w[1] + o2685.w[2])
            repeat(3) { i2709 ->
                var b2710 = (if (c(2711) && 6 > (n(2713) ?: throw Boom("x2716"))) i2684 else i2683)
                var b2719 = (try { i2683 } catch (e: Boom) { t(e.message); i2684 })
            }
            var i2723 = 0
            l2723@ while (i2723++ < 2) {
                var b2724 = (when (i2683 % 3) { 0 -> p(2727); 1 -> i2683; else -> continue@l2723 })
            }
        }
        l2732@ for (i2732 in intArrayOf(3, 4)) {
            t(f3((n(2745) ?: throw Boom("x2748")), (n(2750) ?: break@l2732), f3(i2683, i2683, i2683)))
            var i2758 = 0
            l2758@ while (i2758++ < 3) {
                var b2759 = f3(g(i2758, i2732), (try { a2679 } catch (e: Boom) { t(e.message); p(2766) }), (i2683 + i2683 * 2) % 97)
            }
        }
    }
    return 26
}
val f27: suspend () -> Int = f27@{
    times(3) { i2770 ->
        var b2771 = listOf(i2770, p(2774)).last()
        b2771 = n(2777).let { if (it == null) throw Boom("x2780"); it + 5 }
        var i2782 = 0
        l2782@ while (i2782++ < 3) {
            l2783@ for (i2783 in listOf(1, 2)) {
                val r2787 = IntArray(3)
                r2787[(n(2789) ?: break@l2782) % 3] = g(p(2795), i2782)
                t(r2787[0] + r2787[1] * 2 + r2787[2] * 3)
            }
        }
    }
    val a2797 = sn(2800).let { if (it == null) return@f27 2; it + p(2805) }
    t(early((n(2809) ?: return@f27 8)) { x2807 -> f2(x2807, (if (c(2814) && 3 > (n(2816) ?: return@f27 p(2819))) a2797 else p(2822))) })
    val r2823 = IntArray(3)
    r2823[s2(box(2825).sput(a2797).v, f2(p(2828), a2797)) % 3] = box(2830).put((sn(2833) ?: return@f27 a2797), g(a2797, s(2837))).v
    t(r2823[0] + r2823[1] * 2 + r2823[2] * 3)
    27
}
suspend fun f28(): Int {
    var i2839 = 0
    l2839@ while (i2839++ < 3) {
        try {
            if (c(2841)) {
                val o2842 = box(2842)
                o2842.v = g(5.toLong(), 1).toInt()
                o2842.w[((try { i2839 } catch (e: Boom) { t(e.message); 7 }) + (if (c(2850)) p(2851) else 1) * 2) % 97 % 3] += g((try { 5 } catch (e: Boom) { t(e.message); 3 }).toLong(), V(i2839).plus2(p(2859), p(2860))).toInt().toLong()
                t(o2842.v); t(o2842.w[0] + o2842.w[1] + o2842.w[2])
                var b2861 = V(7).plus2(3, p(2865))
            } else {
                val a2866 = (n(2868) ?: chk(c(2869), p(2870)) { "m2869" })
            }
            t(intArrayOf(n(2873)!!, (i2839 + 5 * 2) % 97)[f2(i2839, p(2879)) % 2])
        } catch (e: Boom) { t(e.message) }
        l2880@ for (i2880 in 3 downTo 1) {
            val o2884 = box(2884)
            o2884.v = f3(i2880, p(2887), 8)
            o2884.w[early(p(2890)) { x2889 -> f2(x2889, 2) } % 3] += (n(2893) ?: "${5}-${i2839}".length).toLong()
            t(o2884.v); t(o2884.w[0] + o2884.w[1] + o2884.w[2])
        }
        intArrayOf(4, 5).forEach { i2897 ->
            try {
                var b2899 = "${p(2901)}-${i2839}".length
            } catch (e: Boom) { t(e.message) }
            l2903@ for (i2903 in listOf(1, 2)) {
                val a2906 = Pair(p(2908), i2839).second
            }
            t(f3(i2839, 3, i2897))
        }
    }
    if (c(2915)) {
        var b2916 = (n(2918) ?: p(2920))
        t(f2(b2916, run { b2916 = intArrayOf(p(2924), b2916)[1 % 2]; b2916 + 1 }))
    } else {
        val r2927 = IntArray(3)
        r2927[(if (c(2928)) p(2929) else p(2930)) % 3] = (when (p(2932) % 3) { 0 -> p(2933); 1 -> 4; else -> return p(2935) })
        t(r2927[0] + r2927[1] * 2 + r2927[2] * 3)
    }
    check(c(2938) || c(2939)) { t(9); 1 }
    var b2939 = (n(2941) ?: return p(2943))
    return 28
}
suspend fun f29(): Int {
    times(3) { i2947 ->
        l2948@ for (i2948 in listOf(1, 2)) {
            val o2952 = box(2952)
            o2952.v += chk(c(2953), p(2954)) { "m2953" }
            o2952.w[g(chk(c(2956), 5) { "m2956" }.toLong(), f3(p(2959), i2948, p(2961))).toInt() % 3] += box(2962).put(early(i2947) { x2963 -> f2(x2963, i2947) }, (if (c(2966)) i2947 else 3)).v.toLong()
            t(o2952.v); t(o2952.w[0] + o2952.w[1] + o2952.w[2])
            var i2969 = 0
            l2969@ while (i2969++ < 2) {
                val o2970 = box(2970)
                o2970.v = f2(intArrayOf(i2948, i2969)[i2948 % 2], early(2) { x2976 -> f2(x2976, p(2978)) })
                o2970.w[g(i2948.toLong(), i2947).toInt() % 3] += run { if (c(2982)) return@run i2947; i2948 }.toLong()
                t(o2970.v); t(o2970.w[0] + o2970.w[1] + o2970.w[2])
            }
        }
    }
    try {
        t(early(4) { x2987 -> f2(x2987, 6) })
        if (c(2990)) {
            val a2991 = ((when (1 % 3) { 0 -> p(2995); 1 -> p(2996); else -> return p(2997) }) + (if (c(3000)) 6 else 3) * 2) % 97
            t((n(3005) ?: (if (c(3006)) 6 else return a2991)))
        } else {
            l3011@ for (i3011 in intArrayOf(3, 4)) {
                t(("${p(3018)}-${p(3019)}".length + (p(3021) + p(3022) * 2) % 97 * 2) % 97)
            }
        }
    } catch (e: Boom) { t(e.message) }
    val a3023 = listOf((if (c(3025)) p(3026) else p(3027)), run { if (c(3028)) return@run 0; 3 }).last()
    val r3031 = IntArray(3)
    r3031[Pair((if (c(3033)) 9 else p(3035)), Pair(a3023, p(3038)).second).second % 3] += n(3039)!!
    t(r3031[0] + r3031[1] * 2 + r3031[2] * 3)
    pause()
    return 29
}
suspend fun f30(): Int {
    repeat(3) { i3040 ->
        var b3041 = (if (c(3042) && V(p(3044)).plus2(i3040, 3) > (n(3047) ?: throw Boom("x3050"))) early(7) { x3052 -> f2(x3052, 6) } else (try { p(3056) } catch (e: Boom) { t(e.message); i3040 }))
    }
    l3058@ for (i3058 in 0..(if (c(3059)) 7 else 3) % 3) {
        t(n(3063)!!)
        if (c(3064)) {
            val a3065 = g(i3058.toLong(), p(3068)).toInt()
        } else {
            if (c(3069)) {
                val a3070 = n(3072).let { if (it == null) continue@l3058; it + 8 }
                val a3079 = f3((n(3082) ?: return a3070), listOf(7, i3058).last(), s2(0, p(3092)))
            } else {
                check(c(3093) || c(3094)) { t(9); 1 }
            }
        }
    }
    var b3094 = s2(3, p(3097))
    times(2) { i3098 ->
        b3094 += chk(c(3100), b3094) { "m3100" }
    }
    return 30
}
val f31: suspend () -> Int = f31@{
    t(g(p(3104), p(3105)))
    l3106@ for (i3106 in 1..3) {
        var b3110 = f2(i3106, 5)
        check(c(3114) || c(3115))
    }
    try {
        val a3116 = chk(c(3117), box(3118).put(p(3119), p(3120)).v) { "m3117" }
    } catch (e: Boom) { t(e.message) } finally { t("f3115") }
    check(c(3121) || c(3122)) { t(9); 1 }
    31
}
suspend fun f32(): Int {
    t(intArrayOf(0, p(3125))[5 % 2])
    l3127@ for (i3127 in intArrayOf(3, 4)) {
        t(chk(c(3132), 3) { "m3132" })
    }
    val a3134 = (sn(3137) ?: return 2)
    var b3142 = (n(3144) ?: box(3146).put(p(3147), a3134).v)
    return 32
}
suspend fun f33(): Int {
    val a3149 = chk(c(3150), p(3151)) { "m3150" }
    val r3152 = IntArray(3)
    r3152[s2(g(a3149, s(3154)), (if (c(3156)) p(3157) else 6)) % 3] += f3((if (c(3160)) a3149 else p(3162)), (n(3164) ?: throw Boom("x3168")), "${1}-${p(3171)}".length)
    t(r3152[0] + r3152[1] * 2 + r3152[2] * 3)
    check(c(3172) || c(3173)) { t(9); 1 }
    try {
        try {
            try {
                val r3176 = IntArray(3)
                r3176[chk(c(3177), (sn(3180) ?: return a3149)) { "m3177" } % 3] += (if (c(3184)) 1 else return p(3186))
                t(r3176[0] + r3176[1] * 2 + r3176[2] * 3)
                val r3189 = IntArray(3)
                r3189[box(3190).sput(f3(p(3192), p(3193), 6)).v % 3] = (if (c(3195)) (n(3197) ?: return a3149) else early(p(3203)) { x3202 -> f2(x3202, a3149) })
                t(r3189[0] + r3189[1] * 2 + r3189[2] * 3)
                t((if (c(3206) && g(4, p(3209)) > (n(3210) ?: return a3149)) (if (c(3216)) 5 else p(3218)) else s(3219)))
            } catch (e: Boom) { t(e.message) } finally { t("f3175") }
            val a3220 = g(box(3222).sput(p(3223)).v, (p(3225) + p(3226) * 2) % 97)
            try {
                val a3228 = (if (c(3229)) (n(3231) ?: return p(3234)) else return 5)
                var b3240 = intArrayOf((if (c(3242)) a3228 else return a3220), (if (c(3247) && a3228 > (sn(3250) ?: return a3228)) 3 else a3220))[(try { p(3257) } catch (e: Boom) { t(e.message); a3220 }) % 2]
                t((n(3261) ?: return b3240))
            } catch (e: Boom) { t(e.message) }
        } catch (e: Boom) { t(e.message) } finally { t("f3174") }
        check(c(3266) || c(3267))
        require(c(3267) || c(3268)) { t(9); 1 }
    } catch (e: Boom) { t(e.message) }
    return 33
}
suspend fun f34(): Int {
    l3268@ for (i3268 in 1..2) {
        t((try { p(3275) } catch (e: Boom) { t(e.message); p(3276) }))
        intArrayOf(4, 5).forEach { i3277 ->
            val r3278 = IntArray(3)
            r3278[n(3279)!! % 3] = box(3280).put(i3277, i3277).v
            t(r3278[0] + r3278[1] * 2 + r3278[2] * 3)
        }
    }
    val a3283 = (try { g(2.toLong(), p(3287)).toInt() } catch (e: Boom) { t(e.message); (n(3289) ?: p(3290)) })
    require(c(3291) || c(3292))
    val r3292 = IntArray(3)
    r3292[g(g(p(3295), 4), s(3293)) % 3] = (n(3298) ?: f3(p(3301), a3283, 0))
    t(r3292[0] + r3292[1] * 2 + r3292[2] * 3)
    return 34
}
val f35: suspend () -> Int = f35@{
    val a3304 = "${"${6}-${6}".length}-${(n(3310) ?: return@f35 p(3311))}".length
    require(c(3314) || c(3315)) { t(9); 1 }
    if (c(3315)) {
        repeat(2) { i3316 ->
            intArrayOf(4, 5).forEach { i3317 ->
                val a3318 = (if (c(3319)) box(3320).put(i3317, p(3322)).v else throw Boom("x3325"))
                t((n(3329) ?: return@f35 a3304))
            }
            t("${p(3335)}-${p(3336)}".length)
        }
        if (c(3337)) {
            l3338@ for (i3338 in 1..3) {
                var b3343 = f2(i3338, p(3346))
                b3343 += box(3348).put(n(3350).let { if (it == null) return@f35 9; it + a3304 }, (if (c(3355) && 3 > (n(3357) ?: continue@l3338)) 2 else b3343)).v
            }
        } else {
            check(c(3363) || c(3364)) { t(9); 1 }
        }
    } else {
        intArrayOf(4, 5).forEach { i3364 ->
            val r3365 = IntArray(3)
            r3365[(n(3367) ?: throw Boom("x3370")) % 3] = (if (c(3371)) 0 else return@f35 i3364)
            t(r3365[0] + r3365[1] * 2 + r3365[2] * 3)
            t(listOf(p(3378), i3364).last())
            var b3380 = Pair(n(3383).let { if (it == null) throw Boom("x3386"); it + i3364 }, chk(c(3388), i3364) { "m3388" }).second
        }
    }
    val r3390 = IntArray(3)
    r3390[n(3392).let { if (it == null) throw Boom("x3395"); it + p(3397) } % 3] += Pair(f3(p(3400), p(3401), 9), (try { p(3404) } catch (e: Boom) { t(e.message); 3 })).second
    t(r3390[0] + r3390[1] * 2 + r3390[2] * 3)
    35
}
suspend fun f36(): Int {
    if (c(3406)) {
        l3407@ for (i3407 in 0..Pair(p(3409), 2).second % 3) {
            val a3411 = box(3412).put(g(0, 2), (if (c(3416)) 5 else p(3418))).v
        }
        require(c(3419) || c(3420)) { t(9); 1 }
    } else {
        t(s2((when (p(3423) % 3) { 0 -> 0; 1 -> 1; else -> return p(3426) }), g(p(3430), s(3429))))
    }
    val o3431 = box(3431)
    o3431.v += "${chk(c(3433), 9) { "m3433" }}-${(when (5 % 3) { 0 -> 4; 1 -> 0; else -> return p(3440) })}".length
    o3431.w[s2(9, 8) % 3] += box(3445).sput((try { 9 } catch (e: Boom) { t(e.message); p(3448) })).v.toLong()
    t(o3431.v); t(o3431.w[0] + o3431.w[1] + o3431.w[2])
    if (c(3449)) {
        val a3450 = chk(c(3451), g(0.toLong(), p(3454)).toInt()) { "m3451" }
        t(((if (c(3457) && 5 > (n(3459) ?: throw Boom("x3463"))) p(3464) else 1) + run { if (c(3466)) return@run 2; a3450 } * 2) % 97)
    } else {
        val a3469 = (p(3471) + 7 * 2) % 97
    }
    try {
        var b3474 = "${(when (p(3477) % 3) { 0 -> p(3478); 1 -> p(3479); else -> throw Boom("x3482") })}-${intArrayOf(3, p(3485))[p(3486) % 2]}".length
        try {
            if (c(3488)) {
                val a3489 = (n(3491) ?: return b3474)
                val o3496 = box(3496)
                o3496.v += V(s2(b3474, p(3500))).plus2((when (4 % 3) { 0 -> 4; 1 -> b3474; else -> throw Boom("x3507") }), f3(b3474, b3474++, a3489))
                o3496.w[(if (c(3510)) n(3512).let { if (it == null) throw Boom("x3516"); it + p(3517) } else (b3474 + p(3520) * 2) % 97) % 3] += g(b3474, b3474).toLong()
                t(o3496.v); t(o3496.w[0] + o3496.w[1] + o3496.w[2])
                val a3524 = intArrayOf(early(p(3527)) { x3526 -> f2(x3526, b3474) }, f2(b3474, a3489))[g(p(3533), p(3534)) % 2]
            } else {
                b3474 += box(3536).put(V(b3474).plus2(b3474, b3474), (when (b3474 % 3) { 0 -> 3; 1 -> 7; else -> return b3474 })).v
            }
            intArrayOf(4, 5).forEach { i3548 ->
                val r3549 = IntArray(3)
                r3549[f2(b3474, run { b3474 = b3474; b3474 + 1 }) % 3] += g((if (c(3553)) p(3554) else b3474), g(b3474.toLong(), 8).toInt())
                t(r3549[0] + r3549[1] * 2 + r3549[2] * 3)
            }
            b3474 = box(3560).sput((p(3562) + p(3563) * 2) % 97).v
        } catch (e: Boom) { t(e.message) }
        if (c(3564)) {
            t(box(3566).put(n(3567)!!, intArrayOf(7, b3474)[2 % 2]).v)
            if (c(3572)) {
                b3474 += chk(c(3574), p(3575)) { "m3574" }
                val a3576 = s(3577)
            } else {
                val a3578 = (n(3580) ?: return b3474)
            }
        } else {
            l3586@ for (i3586 in 2 downTo 1) {
                t((b3474 + i3586 * 2) % 97)
                val r3595 = IntArray(3)
                r3595[f3(4, p(3598), p(3599)) % 3] = f3(p(3601), i3586, b3474)
                t(r3595[0] + r3595[1] * 2 + r3595[2] * 3)
            }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f3473") }
    return 36
}
suspend fun f37(): Int {
    l3604@ for (i3604 in 2 downTo 1) {
        l3612@ for (i3612 in 2 downTo 1) {
            l3616@ for (i3616 in 0..g(p(3618).toLong(), i3604).toInt() % 3) {
                var b3620 = ((try { i3604 } catch (e: Boom) { t(e.message); i3616 }) + n(3626).let { if (it == null) return 2; it + p(3630) } * 2) % 97
                t("${b3620}-${p(3634)}".length)
                val o3635 = box(3635)
                o3635.v += V((n(3638) ?: b3620)).plus2((p(3641) + 5 * 2) % 97, (if (c(3643)) i3604 else b3620))
                o3635.w[(when (run { if (c(3647)) return@run i3612; 1 } % 3) { 0 -> (when (i3612 % 3) { 0 -> p(3652); 1 -> 5; else -> return p(3654) }); 1 -> (try { p(3658) } catch (e: Boom) { t(e.message); b3620 }); else -> return p(3663) }) % 3] += f3(f2(b3620, 3), (try { i3616 } catch (e: Boom) { t(e.message); i3604 }), g(i3616, 6)).toLong()
                t(o3635.v); t(o3635.w[0] + o3635.w[1] + o3635.w[2])
            }
            require(c(3674) || c(3675))
            l3675@ for (i3675 in intArrayOf(3, 4)) {
                var b3679 = (i3675 + p(3682) * 2) % 97
                b3679 = f3(p(3685), p(3686), i3675)
            }
        }
        val r3688 = IntArray(3)
        r3688[f3(5, i3604, p(3692)) % 3] = Pair(chk(c(3694), i3604) { "m3694" }, (if (c(3696)) i3604 else continue@l3604)).second
        t(r3688[0] + r3688[1] * 2 + r3688[2] * 3)
    }
    t(listOf(p(3703), 9).last())
    val r3705 = IntArray(3)
    r3705[g(7, p(3708)) % 3] = (try { chk(c(3710), p(3711)) { "m3710" } } catch (e: Boom) { t(e.message); n(3713).let { if (it == null) throw Boom("x3716"); it + p(3717) } })
    t(r3705[0] + r3705[1] * 2 + r3705[2] * 3)
    val o3718 = box(3718)
    o3718.v = s2(6, p(3721))
    o3718.w[chk(c(3722), (when (p(3724) % 3) { 0 -> 8; 1 -> 7; else -> throw Boom("x3729") })) { "m3722" } % 3] += V(5).plus2(p(3732), p(3733)).toLong()
    t(o3718.v); t(o3718.w[0] + o3718.w[1] + o3718.w[2])
    return 37
}
suspend fun f38(): Int {
    if (c(3734)) {
        check(c(3735) || c(3736)) { t(9); 1 }
    } else {
        l3736@ for (i3736 in intArrayOf(3, 4)) {
            l3740@ for (i3740 in 0..listOf(p(3742), p(3743)).last() % 3) {
                val a3744 = run { if (c(3745)) return@run i3740; i3740 }
            }
            val a3748 = (p(3750) + 4 * 2) % 97
            if (c(3752)) {
                t(n(3755).let { if (it == null) return 1; it + a3748 })
                val a3761 = (if (c(3762)) p(3763) else break@l3736)
                t((n(3769) ?: throw Boom("x3772")))
            } else {
                val r3773 = IntArray(3)
                r3773[V(9).plus2(p(3776), i3736) % 3] = chk(c(3778), 6) { "m3778" }
                t(r3773[0] + r3773[1] * 2 + r3773[2] * 3)
            }
        }
    }
    intArrayOf(4, 5).forEach { i3780 ->
        l3781@ for (i3781 in 0..g(p(3783), i3780) % 3) {
            t((if (c(3786)) intArrayOf(7, 7)[p(3790) % 2] else continue@l3781))
            check(c(3795) || c(3796)) { t(9); 1 }
        }
        require(c(3796) || c(3797))
    }
    t(s2(5, p(3800)))
    val a3801 = early(3) { x3802 -> f2(x3802, 5) }
    return 38
}
val f39: suspend () -> Int = f39@{
    t((if (c(3806)) 3 else throw Boom("x3810")))
    val a3811 = run { if (c(3812)) return@run 3; p(3814) }
    t(g(a3811, s(3816)))
    times(3) { i3818 ->
        if (c(3819)) {
            if (c(3820)) {
                var b3821 = f3(n(3823)!!, (try { a3811 } catch (e: Boom) { t(e.message); 4 }), f2(p(3828), p(3829)))
                require(c(3830) || c(3831))
            } else {
                var b3831 = s2(p(3833), i3818)
            }
            val a3835 = f3(i3818, i3818, p(3839))
        } else {
            val r3840 = IntArray(3)
            r3840[g((if (c(3842)) i3818 else return@f39 5), Pair(5, a3811).second) % 3] += chk(c(3850), run { if (c(3851)) return@run p(3852); p(3853) }) { "m3850" }
            t(r3840[0] + r3840[1] * 2 + r3840[2] * 3)
        }
        val a3854 = listOf(p(3856), 7).last()
    }
    39
}
suspend fun f40(): Int {
    val a3858 = (n(3860) ?: run { if (c(3862)) return@run 7; p(3864) })
    require(c(3865) || c(3866)) { t(9); 1 }
    var b3866 = n(3868).let { if (it == null) return p(3871); it + 8 }
    b3866 += (if (c(3875) && p(3876) > (n(3877) ?: throw Boom("x3881"))) 1 else b3866)
    return 40
}
suspend fun f41(): Int {
    var i3884 = 0
    l3884@ while (i3884++ < 2) {
        t(g((try { i3884 } catch (e: Boom) { t(e.message); p(3889) }).toLong(), "${7}-${i3884}".length).toInt())
        check(c(3893) || c(3894))
    }
    val o3894 = box(3894)
    o3894.v = "${n(3896)!!}-${(n(3898) ?: p(3899))}".length
    o3894.w[(2 + 2 * 2) % 97 % 3] += (n(3904) ?: listOf(p(3906), 2).last()).toLong()
    t(o3894.v); t(o3894.w[0] + o3894.w[1] + o3894.w[2])
    l3908@ for (i3908 in 0 until 3) {
        val a3917 = n(3918)!!
        val a3919 = (if (c(3920) && (if (c(3921) && p(3922) > (n(3923) ?: continue@l3908)) 4 else 4) > (n(3929) ?: return 0)) n(3935).let { if (it == null) return i3908; it + a3917 } else intArrayOf(p(3941), a3917)[a3917 % 2])
        val r3944 = IntArray(3)
        r3944[run { if (c(3945)) return@run chk(c(3946), a3919) { "m3946" }; intArrayOf(p(3949), a3919)[2 % 2] } % 3] = Pair(Pair(i3908, i3908).second, V(i3908).plus2(a3917, i3908)).second
        t(r3944[0] + r3944[1] * 2 + r3944[2] * 3)
    }
    var b3960 = box(3961).put(6, p(3963)).v
    pause()
    return 41
}
suspend fun f42(): Int {
    l3964@ for (i3964 in 2 downTo 1) {
        val r3968 = IntArray(3)
        r3968[listOf(5, p(3971)).last() % 3] = early(i3964) { x3972 -> f2(x3972, 1) }
        t(r3968[0] + r3968[1] * 2 + r3968[2] * 3)
        require(c(3975) || c(3976))
        var i3976 = 0
        l3976@ while (i3976++ < 2) {
            t(V(box(3979).put(i3964, p(3981)).v).plus2((n(3983) ?: return p(3984)), run { if (c(3987)) return@run 0; i3964 }))
            try {
                val o3991 = box(3991)
                o3991.v = run { if (c(3992)) return@run V(i3964).plus2(p(3995), 8); n(3997)!! }
                o3991.w[n(3998)!! % 3] += (try { i3976 } catch (e: Boom) { t(e.message); i3964 }).toLong()
                t(o3991.v); t(o3991.w[0] + o3991.w[1] + o3991.w[2])
                val o4002 = box(4002)
                o4002.v += "${"${i3976}-${i3976}".length}-${f2(9, p(4009))}".length
                o4002.w[(n(4011) ?: return i3976) % 3] += n(4015)!!.toLong()
                t(o4002.v); t(o4002.w[0] + o4002.w[1] + o4002.w[2])
            } catch (e: Boom) { t(e.message) } finally { t("f3990") }
        }
    }
    t(box(4017).sput(g(8, 5)).v)
    val a4021 = (sn(4024) ?: 7)
    l4026@ for (i4026 in 2 downTo 1) {
        val r4030 = IntArray(3)
        r4030[(try { i4026 } catch (e: Boom) { t(e.message); p(4033) }) % 3] = n(4034)!!
        t(r4030[0] + r4030[1] * 2 + r4030[2] * 3)
    }
    return 42
}
val f43: suspend () -> Int = f43@{
    val a4035 = f2((if (c(4037) && p(4038) > (n(4039) ?: throw Boom("x4043"))) 4 else 0), (n(4047) ?: p(4049)))
    try {
        l4051@ for (i4051 in 1..2) {
            l4055@ for (i4055 in intArrayOf(3, 4)) {
                val a4059 = (when (n(4062).let { if (it == null) continue@l4051; it + i4051 } % 3) { 0 -> n(4068).let { if (it == null) continue@l4055; it + i4051 }; 1 -> (n(4074) ?: break@l4051); else -> continue@l4051 })
                val a4082 = listOf(a4035, a4035).last()
                val a4086 = g(i4051, i4055)
            }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f4050") }
    t((try { g(3.toLong(), a4035).toInt() } catch (e: Boom) { t(e.message); (n(4096) ?: a4035) }))
    var b4098 = (p(4100) + 4 * 2) % 97
    43
}
suspend fun f44(): Int {
    l4102@ for (i4102 in intArrayOf(3, 4)) {
        val a4106 = listOf(p(4108), 5).last()
    }
    require(c(4110) || c(4111))
    intArrayOf(4, 5).forEach { i4111 ->
        if (c(4112)) {
            val a4113 = box(4114).put(p(4115), 0).v
            val r4117 = IntArray(3)
            r4117[g(Pair(a4113, 7).second, box(4122).sput(8).v) % 3] = (listOf(p(4126), i4111).last() + (n(4129) ?: throw Boom("x4133")) * 2) % 97
            t(r4117[0] + r4117[1] * 2 + r4117[2] * 3)
            var b4134 = ("${p(4137)}-${3}".length + n(4140).let { if (it == null) throw Boom("x4144"); it + a4113 } * 2) % 97
        } else {
            try {
                require(c(4147) || c(4148)) { t(9); 1 }
                val r4148 = IntArray(3)
                r4148[run { if (c(4149)) return@run Pair(3, i4111).second; V(8).plus2(p(4155), i4111) } % 3] = (i4111 + p(4159) * 2) % 97
                t(r4148[0] + r4148[1] * 2 + r4148[2] * 3)
                var b4160 = (n(4162) ?: i4111)
            } catch (e: Boom) { t(e.message) } finally { t("f4146") }
        }
        var i4165 = 0
        l4165@ while (i4165++ < 3) {
            l4166@ for (i4166 in intArrayOf(3, 4)) {
                val a4175 = chk(c(4176), i4165) { "m4176" }
                var b4178 = "${early(p(4181)) { x4180 -> f2(x4180, i4165) }}-${(n(4184) ?: i4165)}".length
                val a4186 = (if (c(4187)) p(4188) else break@l4166)
            }
        }
        l4192@ for (i4192 in 3 downTo 1) {
            l4196@ for (i4196 in 3 downTo 1) {
                require(c(4200) || c(4201))
            }
        }
    }
    val o4201 = box(4201)
    o4201.v += s2(7, 0)
    o4201.w[listOf((p(4207) + p(4208) * 2) % 97, f3(p(4210), 2, 0)).last() % 3] += box(4213).sput(f3(p(4215), 1, 8)).v.toLong()
    t(o4201.v); t(o4201.w[0] + o4201.w[1] + o4201.w[2])
    return 44
}
suspend fun f45(): Int {
    if (c(4218)) {
        val a4219 = s2(2, 0)
    } else {
        try {
            val r4224 = IntArray(3)
            r4224[(try { (sn(4228) ?: return p(4229)) } catch (e: Boom) { t(e.message); (3 + 4 * 2) % 97 }) % 3] = (n(4236) ?: return p(4238))
            t(r4224[0] + r4224[1] * 2 + r4224[2] * 3)
            t(listOf(p(4243), 8).last())
            val a4245 = box(4246).put(p(4247), 6).v
        } catch (e: Boom) { t(e.message) }
    }
    var b4249 = (try { g(p(4252), p(4253)) } catch (e: Boom) { t(e.message); V(p(4255)).plus2(p(4256), 1) })
    var b4258 = early(b4249) { x4259 -> f2(x4259, p(4261)) }
    intArrayOf(4, 5).forEach { i4262 ->
        if (c(4263)) {
            intArrayOf(4, 5).forEach { i4264 ->
                require(c(4265) || c(4266)) { t(9); 1 }
                var b4266 = (if (c(4267) && i4264 > (n(4269) ?: return b4258)) i4264 else p(4274))
            }
            try {
                val o4276 = box(4276)
                o4276.v += g(9, 5)
                o4276.w[g(b4249.toLong(), 5).toInt() % 3] += f2(i4262, b4258).toLong()
                t(o4276.v); t(o4276.w[0] + o4276.w[1] + o4276.w[2])
                b4258 = f2(b4249, run { b4249 = p(4288); b4249 + 1 })
                t((if (c(4290)) (if (c(4291)) b4258 else return p(4293)) else return i4262))
            } catch (e: Boom) { t(e.message) }
            l4300@ for (i4300 in intArrayOf(3, 4)) {
                val a4304 = Pair((n(4307) ?: break@l4300), Pair(5, i4262).second).second
            }
        } else {
            t(f3(b4249, b4249++, chk(c(4316), b4258) { "m4316" }))
        }
        var b4318 = f2(b4249, run { b4249 = 0; b4249 + 1 })
        val a4321 = (if (c(4322)) 7 else throw Boom("x4326"))
    }
    return 45
}
suspend fun f46(): Int {
    t(s2(9, 5))
    t(g(p(4333), 7))
    if (c(4335)) {
        val a4336 = g((when (p(4339) % 3) { 0 -> 6; 1 -> 1; else -> return 2 }), f2(p(4346), 0))
    } else {
        times(3) { i4348 ->
            t(g(p(4351).toLong(), 0).toInt())
        }
    }
    var b4353 = n(4354)!!
    return 46
}
val f47: suspend () -> Int = f47@{
    try {
        l4356@ for (i4356 in 0 until 2) {
            val a4360 = early(6) { x4361 -> f2(x4361, i4356) }
            val a4364 = n(4366).let { if (it == null) break@l4356; it + a4360 }
            t((try { i4356 } catch (e: Boom) { t(e.message); 2 }))
        }
    } catch (e: Boom) { t(e.message) } finally { t("f4355") }
    if (c(4375)) {
        t("${n(4379).let { if (it == null) return@f47 p(4381); it + p(4383) }}-${run { if (c(4384)) return@run 0; 3 }}".length)
    } else {
        l4387@ for (i4387 in 1..2) {
            var b4392 = run { if (c(4393)) return@run n(4395).let { if (it == null) break@l4387; it + p(4399) }; intArrayOf(p(4401), p(4402))[p(4403) % 2] }
            l4404@ for (i4404 in 1..2) {
                val o4408 = box(4408)
                o4408.v += run { if (c(4409)) return@run i4404; p(4411) }
                o4408.w[(try { (b4392 + i4404 * 2) % 97 } catch (e: Boom) { t(e.message); g(i4404.toLong(), b4392).toInt() }) % 3] += f2(b4392, run { b4392 = b4392; b4392 + 1 }).toLong()
                t(o4408.v); t(o4408.w[0] + o4408.w[1] + o4408.w[2])
                var b4421 = g(g(8, b4392).toLong(), f2(4, 8)).toInt()
                t(listOf(Pair(i4387, p(4433)).second, early(b4392) { x4434 -> f2(x4434, b4392) }).last())
            }
        }
    }
    t((n(4439) ?: return@f47 p(4441)))
    t(listOf(early(2) { x4446 -> f2(x4446, 5) }, g(2, 5)).last())
    47
}
suspend fun f48(): Int {
    val a4452 = box(4453).sput(g(p(4455), s(4454))).v
    check(c(4456) || c(4457)) { t(9); 1 }
    intArrayOf(4, 5).forEach { i4457 ->
        try {
            val r4459 = IntArray(3)
            r4459[(try { p(4461) } catch (e: Boom) { t(e.message); p(4462) }) % 3] += f2(1, 0)
            t(r4459[0] + r4459[1] * 2 + r4459[2] * 3)
            if (c(4466)) {
                val a4467 = box(4468).put(V(i4457).plus2(7, a4452), chk(c(4473), i4457) { "m4473" }).v
                var b4475 = run { if (c(4476)) return@run 2; p(4478) }
            } else {
                val a4479 = box(4480).put((n(4482) ?: return a4452), (if (c(4486) && a4452 > (n(4488) ?: return 1)) 5 else i4457)).v
            }
        } catch (e: Boom) { t(e.message) } finally { t("f4458") }
        intArrayOf(4, 5).forEach { i4494 ->
            try {
                var b4496 = f2(p(4498), i4457)
            } catch (e: Boom) { t(e.message) }
        }
        t(intArrayOf(8, p(4503))[p(4504) % 2])
    }
    t((if (c(4506)) s(4507) else throw Boom("x4510")))
    return 48
}
suspend fun f49(): Int {
    val a4512 = (if (c(4513)) s(4514) else throw Boom("x4517"))
    var i4519 = 0
    l4519@ while (i4519++ < 2) {
        val a4520 = Pair(chk(c(4522), a4512) { "m4522" }, f3(i4519, i4519, a4512)).second
        val a4528 = (if (c(4529)) (p(4531) + p(4532) * 2) % 97 else box(4533).put(a4520, i4519).v)
        val a4536 = (when (i4519 % 3) { 0 -> a4512; 1 -> a4520; else -> break@l4519 })
    }
    if (c(4544)) {
        intArrayOf(4, 5).forEach { i4545 ->
            val o4546 = box(4546)
            o4546.v = intArrayOf(g(p(4549).toLong(), i4545).toInt(), early(7) { x4551 -> f2(x4551, 6) })[f2(a4512, 3) % 2]
            o4546.w[g(p(4558), s(4557)) % 3] += n(4559)!!.toLong()
            t(o4546.v); t(o4546.w[0] + o4546.w[1] + o4546.w[2])
            t(f3(n(4562)!!, s2(a4512, p(4565)), s2(6, p(4568))))
        }
    } else {
        val o4569 = box(4569)
        o4569.v = box(4570).sput(a4512).v
        o4569.w[(when (8 % 3) { 0 -> p(4574); 1 -> 2; else -> throw Boom("x4578") }) % 3] += s2(run { if (c(4580)) return@run 0; a4512 }, g(7.toLong(), p(4585)).toInt()).toLong()
        t(o4569.v); t(o4569.w[0] + o4569.w[1] + o4569.w[2])
    }
    try {
        l4587@ for (i4587 in intArrayOf(3, 4)) {
            l4592@ for (i4592 in intArrayOf(3, 4)) {
                t("${i4587}-${0}".length)
            }
            l4604@ for (i4604 in 0 until 3) {
                var b4608 = V(a4512).plus2(1, a4512)
            }
            t(n(4615).let { if (it == null) continue@l4587; it + 0 })
        }
    } catch (e: Boom) { t(e.message) } finally { t("f4586") }
    return 49
}
suspend fun f50(): Int {
    times(3) { i4620 ->
        val a4621 = box(4622).put(5, 1).v
        intArrayOf(4, 5).forEach { i4625 ->
            l4626@ for (i4626 in 0..g(i4625.toLong(), a4621).toInt() % 3) {
                val a4630 = (n(4632) ?: 0)
            }
            if (c(4634)) {
                val a4635 = Pair(i4625, p(4638)).second
                check(c(4639) || c(4640)) { t(9); 1 }
                val a4640 = g(a4621.toLong(), i4625).toInt()
            } else {
                t(early(a4621) { x4645 -> f2(x4645, p(4647)) })
            }
            try {
                val o4649 = box(4649)
                o4649.v = "${(if (c(4651)) a4621 else return i4620)}-${(try { i4625 } catch (e: Boom) { t(e.message); 3 })}".length
                o4649.w[chk(c(4659), Pair(i4625, p(4662)).second) { "m4659" } % 3] += chk(c(4663), 1) { "m4663" }.toLong()
                t(o4649.v); t(o4649.w[0] + o4649.w[1] + o4649.w[2])
                var b4665 = early((try { a4621 } catch (e: Boom) { t(e.message); a4621 })) { x4666 -> f2(x4666, (n(4671) ?: return 1)) }
                require(c(4675) || c(4676)) { t(9); 1 }
            } catch (e: Boom) { t(e.message) }
        }
    }
    try {
        val r4677 = IntArray(3)
        r4677[listOf(f3(0, p(4681), p(4682)), box(4683).put(p(4684), 2).v).last() % 3] += (try { n(4687)!! } catch (e: Boom) { t(e.message); Pair(p(4689), p(4690)).second })
        t(r4677[0] + r4677[1] * 2 + r4677[2] * 3)
        val a4691 = s(4692)
        var b4693 = f3((if (c(4695)) p(4696) else return a4691), g(8.toLong(), p(4702)).toInt(), box(4703).sput(5).v)
    } catch (e: Boom) { t(e.message) } finally { t("f4676") }
    t(s2((try { p(4708) } catch (e: Boom) { t(e.message); 8 }), (n(4711) ?: return p(4714))))
    l4716@ for (i4716 in intArrayOf(3, 4)) {
        val a4720 = n(4721)!!
    }
    return 50
}
val f51: suspend () -> Int = f51@{
    l4722@ for (i4722 in 1..2) {
        if (c(4726)) {
            l4727@ for (i4727 in 1..2) {
                var b4731 = (when (chk(c(4733), i4727) { "m4733" } % 3) { 0 -> V(4).plus2(i4722, p(4738)); 1 -> run { if (c(4739)) return@run p(4740); i4722 }; else -> return@f51 p(4743) })
                b4731 += (try { 3 } catch (e: Boom) { t(e.message); 4 })
                var b4750 = chk(c(4751), (n(4753) ?: return@f51 i4727)) { "m4751" }
            }
            if (c(4757)) {
                var b4758 = run { if (c(4759)) return@run s(4760); listOf(i4722, i4722).last() }
            } else {
                t(chk(c(4765), 8) { "m4765" })
            }
        } else {
            val a4767 = chk(c(4768), 8) { "m4768" }
        }
        val a4770 = n(4772).let { if (it == null) return@f51 i4722; it + i4722 }
    }
    check(c(4779) || c(4780)) { t(9); 1 }
    val r4780 = IntArray(3)
    r4780[(if (c(4781)) p(4782) else throw Boom("x4785")) % 3] = f3(1, p(4788), 0)
    t(r4780[0] + r4780[1] * 2 + r4780[2] * 3)
    l4790@ for (i4790 in 0..(if (c(4791)) p(4792) else 3) % 3) {
        val o4794 = box(4794)
        o4794.v += f3((3 + i4790 * 2) % 97, "${i4790}-${p(4801)}".length, intArrayOf(p(4803), p(4804))[i4790 % 2])
        o4794.w[chk(c(4806), i4790) { "m4806" } % 3] += n(4808)!!.toLong()
        t(o4794.v); t(o4794.w[0] + o4794.w[1] + o4794.w[2])
        val a4809 = listOf(Pair(6, i4790).second, (if (c(4814)) 9 else continue@l4790)).last()
    }
    51
}
suspend fun f52(): Int {
    require(c(4819) || c(4820)) { t(9); 1 }
    val a4820 = (if (c(4821)) p(4822) else p(4823))
    l4824@ for (i4824 in 0 until 2) {
        val a4827 = s2(p(4829), i4824)
        if (c(4831)) {
            var b4832 = (if (c(4833)) a4827 else return a4820)
        } else {
            t(Pair((try { i4824 } catch (e: Boom) { t(e.message); i4824 }), Pair(3, p(4845)).second).second)
        }
    }
    val o4846 = box(4846)
    o4846.v = (if (c(4847)) Pair(a4820, p(4850)).second else throw Boom("x4853"))
    o4846.w[(intArrayOf(a4820, a4820)[9 % 2] + (if (c(4860)) p(4861) else return 7) * 2) % 97 % 3] += (V(a4820).plus2(p(4868), p(4869)) + g(9.toLong(), 4).toInt() * 2) % 97.toLong()
    t(o4846.v); t(o4846.w[0] + o4846.w[1] + o4846.w[2])
    return 52
}
suspend fun f53(): Int {
    val r4873 = IntArray(3)
    r4873[(try { (when (5 % 3) { 0 -> p(4877); 1 -> p(4878); else -> return 0 }) } catch (e: Boom) { t(e.message); f3(p(4883), 1, p(4885)) }) % 3] += intArrayOf(listOf(p(4888), 2).last(), (n(4891) ?: p(4892)))[(if (c(4893)) p(4894) else p(4895)) % 2]
    t(r4873[0] + r4873[1] * 2 + r4873[2] * 3)
    intArrayOf(4, 5).forEach { i4896 ->
        t(box(4898).put(8, 1).v)
        require(c(4901) || c(4902)) { t(9); 1 }
        val a4902 = (if (c(4903)) (6 + 5 * 2) % 97 else g(p(4908).toLong(), i4896).toInt())
    }
    require(c(4910) || c(4911))
    if (c(4911)) {
        var b4912 = (n(4914) ?: return p(4915))
        if (c(4918)) {
            val r4919 = IntArray(3)
            r4919[f2(b4912, run { b4912 = p(4921); b4912 + 1 }) % 3] += n(4923).let { if (it == null) return 9; it + 6 }
            t(r4919[0] + r4919[1] * 2 + r4919[2] * 3)
            b4912 += g((if (c(4931)) 3 else throw Boom("x4935")).toLong(), g(p(4937).toLong(), 4).toInt()).toInt()
            check(c(4939) || c(4940)) { t(9); 1 }
        } else {
            val r4940 = IntArray(3)
            r4940[run { if (c(4941)) return@run p(4942); b4912 } % 3] += run { if (c(4944)) return@run b4912; 5 }
            t(r4940[0] + r4940[1] * 2 + r4940[2] * 3)
        }
        intArrayOf(4, 5).forEach { i4947 ->
            l4948@ for (i4948 in 0 until 3) {
                val r4952 = IntArray(3)
                r4952[n(4954).let { if (it == null) return i4947; it + 5 } % 3] = (if (c(4960)) listOf(i4947, 5).last() else return i4948)
                t(r4952[0] + r4952[1] * 2 + r4952[2] * 3)
                val r4968 = IntArray(3)
                r4968["${"${i4948}-${p(4972)}".length}-${chk(c(4973), p(4974)) { "m4973" }}".length % 3] = early((if (c(4976)) i4947 else break@l4948)) { x4975 -> f2(x4975, (if (c(4981)) i4947 else p(4983))) }
                t(r4968[0] + r4968[1] * 2 + r4968[2] * 3)
                t((if (c(4985)) i4948 else 9))
            }
        }
    } else {
        val a4988 = (if (c(4989) && box(4990).put(7, p(4992)).v > (n(4993) ?: return p(4995))) listOf(6, p(5000)).last() else (p(5002) + p(5003) * 2) % 97)
    }
    pause()
    return 53
}
suspend fun f54(): Int {
    l5004@ for (i5004 in 0..(sn(5007) ?: p(5008)) % 3) {
        t((if (c(5010) && p(5011) > (n(5012) ?: return 3)) p(5017) else p(5018)))
        var b5019 = intArrayOf(p(5021), i5004)[9 % 2]
        var b5024 = (n(5026) ?: return 1)
    }
    val a5032 = s2(8, 4)
    l5036@ for (i5036 in listOf(1, 2)) {
        l5046@ for (i5046 in 2 downTo 1) {
            if (c(5052)) {
                var b5053 = box(5054).put("${a5032}-${a5032}".length, early(i5036) { x5058 -> f2(x5058, a5032) }).v
            } else {
                val r5061 = IntArray(3)
                r5061[g(f2(a5032, 3).toLong(), g(7, a5032)).toInt() % 3] = (try { listOf(p(5071), 9).last() } catch (e: Boom) { t(e.message); run { if (c(5073)) return@run a5032; a5032 } })
                t(r5061[0] + r5061[1] * 2 + r5061[2] * 3)
            }
            val o5076 = box(5076)
            o5076.v += (if (c(5077)) run { if (c(5078)) return@run a5032; a5032 } else (when (i5046 % 3) { 0 -> a5032; 1 -> i5046; else -> continue@l5036 }))
            o5076.w["${a5032}-${5}".length % 3] += (if (c(5091)) a5032 else i5046).toLong()
            t(o5076.v); t(o5076.w[0] + o5076.w[1] + o5076.w[2])
        }
        try {
            t(chk(c(5096), p(5097)) { "m5096" })
            check(c(5098) || c(5099)) { t(9); 1 }
            require(c(5099) || c(5100)) { t(9); 1 }
        } catch (e: Boom) { t(e.message) } finally { t("f5094") }
        val a5100 = (n(5102) ?: (if (c(5103)) i5036 else 2))
    }
    var b5106 = f2(p(5108), 2)
    return 54
}
val f55: suspend () -> Int = f55@{
    var b5110 = (try { p(5112) } catch (e: Boom) { t(e.message); 4 })
    times(3) { i5114 ->
        if (c(5115)) {
            val o5116 = box(5116)
            o5116.v = ((when (i5114 % 3) { 0 -> i5114; 1 -> i5114; else -> return@f55 i5114 }) + early(6) { x5125 -> f2(x5125, b5110) } * 2) % 97
            o5116.w[Pair(p(5129), 6).second % 3] += (if (c(5131)) (n(5133) ?: return@f55 i5114) else (n(5138) ?: return@f55 p(5140))).toLong()
            t(o5116.v); t(o5116.w[0] + o5116.w[1] + o5116.w[2])
            val r5142 = IntArray(3)
            r5142[box(5143).put(p(5144), 6).v % 3] = f3(i5114, 5, b5110)
            t(r5142[0] + r5142[1] * 2 + r5142[2] * 3)
        } else {
            t((when (p(5152) % 3) { 0 -> i5114; 1 -> p(5154); else -> return@f55 i5114 }))
        }
        val a5158 = f3(i5114, b5110, 4)
        check(c(5163) || c(5164))
    }
    val a5164 = run { if (c(5165)) return@run (if (c(5166) && 0 > (n(5168) ?: throw Boom("x5172"))) 3 else p(5174)); (if (c(5175)) 9 else b5110) }
    t(intArrayOf(p(5180), p(5181))[p(5182) % 2])
    55
}
suspend fun f56(): Int {
    t((if (c(5184)) g(p(5186).toLong(), p(5187)).toInt() else (sn(5190) ?: return p(5191))))
    t(early(9) { x5195 -> f2(x5195, p(5197)) })
    val o5198 = box(5198)
    o5198.v = g(7.toLong(), 6).toInt()
    o5198.w[(if (c(5202)) box(5203).sput(9).v else return 2) % 3] += chk(c(5209), (n(5211) ?: p(5213))) { "m5209" }.toLong()
    t(o5198.v); t(o5198.w[0] + o5198.w[1] + o5198.w[2])
    var i5214 = 0
    l5214@ while (i5214++ < 2) {
        l5215@ for (i5215 in 0 until 3) {
            t(chk(c(5221), i5215) { "m5221" })
        }
    }
    return 56
}
suspend fun f57(): Int {
    val a5223 = chk(c(5224), 8) { "m5224" }
    val o5226 = box(5226)
    o5226.v += (n(5228) ?: return a5223)
    o5226.w["${7}-${a5223}".length % 3] += (if (c(5237)) 6 else throw Boom("x5241")).toLong()
    t(o5226.v); t(o5226.w[0] + o5226.w[1] + o5226.w[2])
    t(listOf(a5223, a5223).last())
    var b5246 = listOf(s2(p(5249), a5223), (if (c(5251)) 6 else return p(5254))).last()
    return 57
}
suspend fun f58(): Int {
    l5256@ for (i5256 in 2 downTo 1) {
        val a5261 = g((sn(5265) ?: continue@l5256), s(5262))
        l5269@ for (i5269 in 1..3) {
            var b5273 = (if (c(5274) && f3(p(5276), p(5277), i5269) > (n(5279) ?: return 8)) n(5284)!! else (n(5286) ?: break@l5256))
        }
        val a5290 = (if (c(5291)) listOf(p(5293), 5).last() else run { if (c(5295)) return@run i5256; 6 })
    }
    var i5298 = 0
    l5298@ while (i5298++ < 2) {
        if (c(5299)) {
            t(chk(c(5301), V(1).plus2(i5298, p(5305))) { "m5301" })
            l5306@ for (i5306 in 2 downTo 1) {
                val a5310 = box(5311).sput(f3(2, p(5314), p(5315))).v
                var b5316 = (when (i5298 % 3) { 0 -> p(5319); 1 -> 9; else -> return i5298 })
            }
        } else {
            val r5324 = IntArray(3)
            r5324[V(i5298).plus2(i5298, p(5328)) % 3] = f2((n(5331) ?: throw Boom("x5335")), (if (c(5336) && i5298 > (n(5338) ?: throw Boom("x5342"))) p(5343) else 7))
            t(r5324[0] + r5324[1] * 2 + r5324[2] * 3)
        }
    }
    var i5345 = 0
    l5345@ while (i5345++ < 3) {
        t((5 + i5345 * 2) % 97)
    }
    val a5350 = g(p(5352), 9)
    return 58
}
val f59: suspend () -> Int = f59@{
    t(early(p(5356)) { x5355 -> f2(x5355, p(5357)) })
    t("${(try { p(5361) } catch (e: Boom) { t(e.message); p(5362) })}-${V(4).plus2(5, 5)}".length)
    t((n(5369) ?: run { if (c(5370)) return@run 4; p(5372) }))
    require(c(5373) || c(5374)) { t(9); 1 }
    59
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
}
