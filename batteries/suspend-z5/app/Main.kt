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
    val o1 = box(1)
    o1.v += s2(7, 0)
    o1.w[Pair(7, 6).second % 3] += f2(p(9), 4).toLong()
    t(o1.v); t(o1.w[0] + o1.w[1] + o1.w[2])
    l11@ for (i11 in 1..2) {
        t(V(5).plus2(i11, 3))
    }
    require(c(23) || c(24)) { t(9); 1 }
    val a24 = listOf((n(27) ?: 4), g(4, p(32))).last()
    return 0
}
suspend fun f1(): Int {
    var b33 = Pair(s2(p(36), 5), g(7.toLong(), p(40)).toInt()).second
    val a41 = f2(Pair(b33, p(45)).second, (try { b33 } catch (e: Boom) { t(e.message); 3 }))
    val r49 = IntArray(3)
    r49[run { if (c(50)) return@run g(a41, s(51)); (n(54) ?: return 4) } % 3] += g(f2(b33, run { b33 = 8; b33 + 1 }), n(62)!!)
    t(r49[0] + r49[1] * 2 + r49[2] * 3)
    l63@ for (i63 in 1..3) {
        l73@ for (i73 in 0 until 2) {
            l77@ for (i77 in 0..f3(a41, i63, p(81)) % 3) {
                val r82 = IntArray(3)
                r82[g(V(i73).plus2(2, i77).toLong(), chk(c(88), i63) { "m88" }).toInt() % 3] = box(90).put(i77, i63).v
                t(r82[0] + r82[1] * 2 + r82[2] * 3)
                val a93 = s(94)
                t(s2(box(97).put(i73, a93).v, g(i73.toLong(), b33).toInt()))
            }
            val o103 = box(103)
            o103.v += Pair(chk(c(105), b33) { "m105" }, Pair(b33, a41).second).second
            o103.w[run { if (c(110)) return@run (if (c(111)) i63 else continue@l63); V(i73).plus2(b33, p(119)) } % 3] += early(p(121)) { x120 -> f2(x120, b33) }.toLong()
            t(o103.v); t(o103.w[0] + o103.w[1] + o103.w[2])
            val a123 = (n(125) ?: (n(128) ?: break@l73))
        }
        l133@ for (i133 in 1..3) {
            intArrayOf(4, 5).forEach { i137 ->
                val a138 = V((when (i63 % 3) { 0 -> i133; 1 -> i137; else -> break@l133 })).plus2((if (c(147)) i137 else break@l133), g(i133, i133))
                b33 += intArrayOf(early(i133) { x157 -> f2(x157, i137) }, listOf(i133, i137).last())[(n(164) ?: return 0) % 2]
            }
            t(g((if (c(170)) 7 else i63).toLong(), (n(174) ?: return a41)).toInt())
        }
        t(n(180).let { if (it == null) return 8; it + 0 })
    }
    return 1
}
suspend fun f2(): Int {
    val o187 = box(187)
    o187.v += g(8, s(188))
    o187.w[listOf(p(191), p(192)).last() % 3] += n(193)!!.toLong()
    t(o187.v); t(o187.w[0] + o187.w[1] + o187.w[2])
    require(c(194) || c(195)) { t(9); 1 }
    var b195 = s2(f2(p(198), p(199)), (n(201) ?: return 5))
    val a206 = box(207).put(1, p(209)).v
    return 2
}
val f3: suspend () -> Int = f3@{
    repeat(2) { i210 ->
        var b211 = early(i210) { x212 -> f2(x212, p(214)) }
    }
    if (c(215)) {
        t(listOf(2, 9).last())
    } else {
        val a220 = n(221)!!
    }
    l222@ for (i222 in 1..2) {
        intArrayOf(4, 5).forEach { i232 ->
            val r233 = IntArray(3)
            r233[(n(236).let { if (it == null) break@l222; it + p(240) } + (n(242) ?: break@l222) * 2) % 97 % 3] += intArrayOf(i232, 5)[8 % 2]
            t(r233[0] + r233[1] * 2 + r233[2] * 3)
            l250@ for (i250 in 2 downTo 1) {
                var b254 = Pair((if (c(256)) i222 else i222), intArrayOf(p(260), i222)[i222 % 2]).second
            }
        }
        try {
            check(c(264) || c(265)) { t(9); 1 }
        } catch (e: Boom) { t(e.message) } finally { t("f263") }
        val a265 = (n(267) ?: 3)
    }
    if (c(270)) {
        l271@ for (i271 in listOf(1, 2)) {
            if (c(274)) {
                val a275 = (n(277) ?: continue@l271)
                t(box(282).put(i271, 3).v)
            } else {
                val r285 = IntArray(3)
                r285[Pair(p(287), i271).second % 3] = g((n(291) ?: return@f3 p(292)).toLong(), (if (c(295)) i271 else continue@l271)).toInt()
                t(r285[0] + r285[1] * 2 + r285[2] * 3)
            }
            times(2) { i300 ->
                val a301 = (n(303) ?: (n(305) ?: 3))
                require(c(307) || c(308))
            }
        }
        if (c(308)) {
            if (c(309)) {
                check(c(310) || c(311))
                val a311 = (n(313) ?: return@f3 p(315))
                val r319 = IntArray(3)
                r319[s2(f3(p(322), p(323), a311), f3(0, a311, a311)) % 3] += n(330).let { if (it == null) throw Boom("x334"); it + a311 }
                t(r319[0] + r319[1] * 2 + r319[2] * 3)
            } else {
                val a336 = early(p(338)) { x337 -> f2(x337, p(339)) }
            }
        } else {
            if (c(340)) {
                check(c(341) || c(342))
                t(g(s2(3, p(346)), s(343)))
            } else {
                val r347 = IntArray(3)
                r347[s(348) % 3] += g((n(351) ?: throw Boom("x355")), (6 + 4 * 2) % 97)
                t(r347[0] + r347[1] * 2 + r347[2] * 3)
            }
        }
    } else {
        if (c(359)) {
            val r360 = IntArray(3)
            r360[(try { p(362) } catch (e: Boom) { t(e.message); 5 }) % 3] = s(364)
            t(r360[0] + r360[1] * 2 + r360[2] * 3)
            intArrayOf(4, 5).forEach { i365 ->
                t((when (p(368) % 3) { 0 -> i365; 1 -> i365; else -> return@f3 i365 }))
            }
            l374@ for (i374 in listOf(1, 2)) {
                t(f3((i374 + 8 * 2) % 97, f2(1, p(386)), listOf(i374, 0).last()))
                val o390 = box(390)
                o390.v += Pair(p(392), 5).second
                o390.w[(when (9 % 3) { 0 -> p(396); 1 -> i374; else -> return@f3 i374 }) % 3] += g("${p(403)}-${p(404)}".length, (sn(407) ?: i374)).toLong()
                t(o390.v); t(o390.w[0] + o390.w[1] + o390.w[2])
                var b409 = g(early(0) { x411 -> f2(x411, p(413)) }.toLong(), n(414)!!).toInt()
            }
        } else {
            val a415 = f2(0, p(418))
        }
    }
    3
}
suspend fun f4(): Int {
    l419@ for (i419 in listOf(1, 2)) {
        l423@ for (i423 in 0 until 3) {
            val r427 = IntArray(3)
            r427[intArrayOf(f3(p(430), 6, p(432)), g(i423, 8))[(if (c(436)) 6 else continue@l419) % 2] % 3] += run { if (c(441)) return@run g(i423.toLong(), 7).toInt(); n(446).let { if (it == null) throw Boom("x449"); it + 1 } }
            t(r427[0] + r427[1] * 2 + r427[2] * 3)
        }
    }
    var b451 = early((when (p(454) % 3) { 0 -> p(455); 1 -> 3; else -> throw Boom("x459") })) { x452 -> f2(x452, s2(9, 7)) }
    b451 += f2(intArrayOf(b451, 8)[p(468) % 2], g(b451, b451))
    l472@ for (i472 in intArrayOf(3, 4)) {
        t((when (b451 % 3) { 0 -> p(480); 1 -> b451; else -> continue@l472 }))
        var i485 = 0
        l485@ while (i485++ < 2) {
            t((when (b451 % 3) { 0 -> p(489); 1 -> p(490); else -> break@l472 }))
        }
    }
    return 4
}
suspend fun f5(): Int {
    t(g(p(496), 6))
    if (c(498)) {
        val a499 = n(500)!!
    } else {
        t((5 + 5 * 2) % 97)
    }
    if (c(505)) {
        intArrayOf(4, 5).forEach { i506 ->
            var b507 = (n(509) ?: return 3)
            val r514 = IntArray(3)
            r514[intArrayOf((n(517) ?: return b507), (if (c(521) && b507 > (n(523) ?: return b507)) i506 else p(528)))[g(1.toLong(), b507).toInt() % 2] % 3] += f3(b507, i506, p(535))
            t(r514[0] + r514[1] * 2 + r514[2] * 3)
            val o536 = box(536)
            o536.v = (n(538) ?: (if (c(539)) b507 else p(541)))
            o536.w[f2(b507, run { b507 = i506; b507 + 1 }) % 3] += box(544).put(b507, 6).v.toLong()
            t(o536.v); t(o536.w[0] + o536.w[1] + o536.w[2])
        }
        val a547 = (if (c(548)) 7 else throw Boom("x552"))
        val a553 = (n(555) ?: p(556))
    } else {
        val a557 = f2(p(559), p(560))
    }
    val a561 = g(p(563), p(564))
    pause()
    return 5
}
suspend fun f6(): Int {
    var b565 = (if (c(566)) intArrayOf(6, 4)[p(570) % 2] else return 4)
    l575@ for (i575 in 2 downTo 1) {
        l578@ for (i578 in 3 downTo 1) {
            t(box(583).put(f2(b565, run { b565 = i575; b565 + 1 }), (n(587) ?: break@l575)).v)
        }
        l591@ for (i591 in listOf(1, 2)) {
            val a595 = (n(597) ?: return 0)
            try {
                b565 = (try { i575 } catch (e: Boom) { t(e.message); a595 })
                t((n(608) ?: return b565))
                require(c(613) || c(614))
            } catch (e: Boom) { t(e.message) }
        }
    }
    var b614 = (if (c(615) && run { if (c(616)) return@run p(617); b565 } > (n(619) ?: return p(621))) f2(b565, b565) else f3(b565, 1, 5))
    l632@ for (i632 in listOf(1, 2)) {
        val o636 = box(636)
        o636.v += (try { b614 } catch (e: Boom) { t(e.message); p(639) })
        o636.w[g(b614, s(640)) % 3] += "${b614}-${7}".length.toLong()
        t(o636.v); t(o636.w[0] + o636.w[1] + o636.w[2])
    }
    return 6
}
val f7: suspend () -> Int = f7@{
    val a645 = (sn(648) ?: return@f7 p(649))
    var b653 = (p(655) + a645 * 2) % 97
    var b657 = intArrayOf(box(659).put(a645, 4).v, run { if (c(662)) return@run b653; p(664) })[f3(b653, b653++, a645) % 2]
    require(c(667) || c(668))
    7
}
suspend fun f8(): Int {
    t((chk(c(670), p(671)) { "m670" } + early(p(673)) { x672 -> f2(x672, 2) } * 2) % 97)
    t((sn(678) ?: (when (5 % 3) { 0 -> p(681); 1 -> p(682); else -> throw Boom("x685") })))
    t(n(688).let { if (it == null) return p(693); it + p(694) })
    if (c(695)) {
        var b696 = (try { p(698) } catch (e: Boom) { t(e.message); 1 })
        intArrayOf(4, 5).forEach { i700 ->
            t((sn(704) ?: return i700))
            l709@ for (i709 in 1..2) {
                check(c(714) || c(715)) { t(9); 1 }
            }
        }
        b696 += intArrayOf(1, 3)[b696 % 2]
    } else {
        var b720 = chk(c(721), p(722)) { "m721" }
    }
    return 8
}
suspend fun f9(): Int {
    intArrayOf(4, 5).forEach { i723 ->
        intArrayOf(4, 5).forEach { i724 ->
            l725@ for (i725 in 0..g(8, s(726)) % 3) {
                t(chk(c(729), i723) { "m729" })
            }
        }
        if (c(731)) {
            try {
                t((if (c(734) && p(735) > (sn(737) ?: return i723)) 9 else i723))
                val a743 = (if (c(744)) (n(746) ?: return i723) else box(751).put(p(752), i723).v)
            } catch (e: Boom) { t(e.message) } finally { t("f732") }
            l754@ for (i754 in 0 until 3) {
                val o762 = box(762)
                o762.v += f3(V(i754).plus2(i754, p(767)), V(3).plus2(i754, i723), listOf(i754, i754).last())
                o762.w[(if (c(775) && run { if (c(776)) return@run i723; 9 } > (n(779) ?: continue@l754)) f2(7, p(786)) else (n(788) ?: i754)) % 3] += intArrayOf(p(791), 4)[p(793) % 2].toLong()
                t(o762.v); t(o762.w[0] + o762.w[1] + o762.w[2])
                val a794 = listOf((when (p(797) % 3) { 0 -> i723; 1 -> i754; else -> return i723 }), "${p(804)}-${3}".length).last()
            }
            t(g("${p(809)}-${i723}".length, s(807)))
        } else {
            var b811 = s(812)
        }
    }
    if (c(813)) {
        check(c(814) || c(815)) { t(9); 1 }
        try {
            var b816 = (if (c(817)) (n(819) ?: return 1) else return p(827))
        } catch (e: Boom) { t(e.message) } finally { t("f815") }
        var b828 = (try { (if (c(830)) 3 else return p(832)) } catch (e: Boom) { t(e.message); box(835).put(7, 4).v })
    } else {
        val r838 = IntArray(3)
        r838[s2(s2(p(841), 3), g(p(844), 0)) % 3] = chk(c(846), (sn(849) ?: return 5)) { "m846" }
        t(r838[0] + r838[1] * 2 + r838[2] * 3)
    }
    t((n(855) ?: throw Boom("x859")))
    val a861 = (if (c(862) && p(863) > (sn(865) ?: return p(866))) p(869) else p(870))
    return 9
}
suspend fun f10(): Int {
    val a871 = g(4.toLong(), 8).toInt()
    if (c(875)) {
        var b876 = (n(878) ?: throw Boom("x882"))
    } else {
        var b884 = s(885)
    }
    var b886 = g(p(888).toLong(), p(889)).toInt()
    repeat(2) { i890 ->
        try {
            l892@ for (i892 in listOf(1, 2)) {
                t(n(898)!!)
            }
        } catch (e: Boom) { t(e.message) } finally { t("f891") }
        times(2) { i899 ->
            if (c(900)) {
                val a901 = V(i890).plus2(i899, i899)
                val o906 = box(906)
                o906.v = n(907)!!
                o906.w[listOf(p(909), i899).last() % 3] += V(listOf(a901, p(914)).last()).plus2("${b886}-${4}".length, (when (0 % 3) { 0 -> i890; 1 -> i890; else -> return 3 })).toLong()
                t(o906.v); t(o906.w[0] + o906.w[1] + o906.w[2])
                val r925 = IntArray(3)
                r925[(try { run { if (c(927)) return@run a901; i899 } } catch (e: Boom) { t(e.message); f3(i890, i890, 9) }) % 3] = Pair(chk(c(935), i899) { "m935" }, "${p(938)}-${b886}".length).second
                t(r925[0] + r925[1] * 2 + r925[2] * 3)
            } else {
                val o940 = box(940)
                o940.v += (n(942) ?: f2(a871, p(945)))
                o940.w[early(i890) { x946 -> f2(x946, a871) } % 3] += (if (c(949)) n(950)!! else return p(951)).toLong()
                t(o940.v); t(o940.w[0] + o940.w[1] + o940.w[2])
            }
        }
        l955@ for (i955 in 0..early(p(957)) { x956 -> f2(x956, 0) } % 3) {
            if (c(959)) {
                t(f3(g(p(963), i890), f3(p(966), b886, 4), (b886 + a871 * 2) % 97))
            } else {
                t((n(974) ?: (p(976) + b886 * 2) % 97))
            }
        }
    }
    return 10
}
val f11: suspend () -> Int = f11@{
    if (c(978)) {
        l979@ for (i979 in intArrayOf(3, 4)) {
            val o984 = box(984)
            o984.v = (n(986) ?: break@l979)
            o984.w[(when (i979 % 3) { 0 -> p(993); 1 -> p(994); else -> break@l979 }) % 3] += (if (c(998)) i979 else 4).toLong()
            t(o984.v); t(o984.w[0] + o984.w[1] + o984.w[2])
        }
    } else {
        val r1001 = IntArray(3)
        r1001[(if (c(1002)) 6 else return@f11 4) % 3] += "${p(1008)}-${1}".length
        t(r1001[0] + r1001[1] * 2 + r1001[2] * 3)
    }
    if (c(1010)) {
        var b1011 = (when (g(8.toLong(), 4).toInt() % 3) { 0 -> n(1017).let { if (it == null) return@f11 p(1019); it + p(1021) }; 1 -> (n(1023) ?: return@f11 1); else -> return@f11 8 })
        val o1031 = box(1031)
        o1031.v += chk(c(1032), V(b1011).plus2(3, 9)) { "m1032" }
        o1031.w["${(p(1039) + 7 * 2) % 97}-${n(1041)!!}".length % 3] += f2(b1011, run { b1011 = early(9) { x1043 -> f2(x1043, b1011) }; b1011 + 1 }).toLong()
        t(o1031.v); t(o1031.w[0] + o1031.w[1] + o1031.w[2])
        val o1046 = box(1046)
        o1046.v += listOf(b1011, p(1049)).last()
        o1046.w[V(p(1051)).plus2(p(1052), b1011) % 3] += g(p(1055).toLong(), 9).toInt().toLong()
        t(o1046.v); t(o1046.w[0] + o1046.w[1] + o1046.w[2])
    } else {
        val r1057 = IntArray(3)
        r1057[(try { (try { 3 } catch (e: Boom) { t(e.message); 1 }) } catch (e: Boom) { t(e.message); "${7}-${2}".length }) % 3] += (n(1066) ?: return@f11 p(1067))
        t(r1057[0] + r1057[1] * 2 + r1057[2] * 3)
    }
    val a1070 = listOf(n(1073).let { if (it == null) return@f11 3; it + p(1077) }, n(1078)!!).last()
    l1079@ for (i1079 in 0..f2(7, 3) % 3) {
        val o1083 = box(1083)
        o1083.v += (if (c(1084)) n(1085)!! else (if (c(1086)) 7 else i1079))
        o1083.w[(if (c(1089)) g(a1070, a1070) else listOf(a1070, p(1095)).last()) % 3] += g(p(1097), p(1098)).toLong()
        t(o1083.v); t(o1083.w[0] + o1083.w[1] + o1083.w[2])
        intArrayOf(4, 5).forEach { i1099 ->
            val o1100 = box(1100)
            o1100.v = f3((n(1103) ?: throw Boom("x1106")), g(2, i1079), intArrayOf(0, i1099)[6 % 2])
            o1100.w[f2(a1070, i1079) % 3] += (if (c(1117) && a1070 > (n(1119) ?: continue@l1079)) a1070 else 7).toLong()
            t(o1100.v); t(o1100.w[0] + o1100.w[1] + o1100.w[2])
            l1125@ for (i1125 in intArrayOf(3, 4)) {
                val o1129 = box(1129)
                o1129.v += n(1130)!!
                o1129.w[run { if (c(1131)) return@run run { if (c(1132)) return@run p(1133); i1125 }; f2(0, i1079) } % 3] += f2(n(1139)!!, "${i1099}-${a1070}".length).toLong()
                t(o1129.v); t(o1129.w[0] + o1129.w[1] + o1129.w[2])
                val r1143 = IntArray(3)
                r1143[(if (c(1144)) (if (c(1145)) i1079 else 4) else continue@l1125) % 3] = f3(i1079, i1099, p(1155))
                t(r1143[0] + r1143[1] * 2 + r1143[2] * 3)
                t(n(1157)!!)
            }
        }
        var b1158 = (n(1160) ?: "${p(1162)}-${p(1163)}".length)
    }
    11
}
suspend fun f12(): Int {
    times(3) { i1164 ->
        if (c(1165)) {
            l1166@ for (i1166 in listOf(1, 2)) {
                t(n(1169)!!)
                val o1170 = box(1170)
                o1170.v = Pair(Pair(p(1173), i1166).second, Pair(i1164, i1166).second).second
                o1170.w[early(2) { x1178 -> f2(x1178, 5) } % 3] += s(1181).toLong()
                t(o1170.v); t(o1170.w[0] + o1170.w[1] + o1170.w[2])
                var b1182 = s(1183)
            }
            try {
                val r1185 = IntArray(3)
                r1185[listOf(p(1187), p(1188)).last() % 3] = intArrayOf(5, 5)[p(1192) % 2]
                t(r1185[0] + r1185[1] * 2 + r1185[2] * 3)
                t(g(g(2, p(1197)).toLong(), g(3, p(1200))).toInt())
                t(V(i1164).plus2(i1164, i1164))
            } catch (e: Boom) { t(e.message) } finally { t("f1184") }
        } else {
            require(c(1206) || c(1207)) { t(9); 1 }
        }
    }
    val o1207 = box(1207)
    o1207.v = (sn(1210) ?: throw Boom("x1213"))
    o1207.w[s(1214) % 3] += box(1215).sput(p(1216)).v.toLong()
    t(o1207.v); t(o1207.w[0] + o1207.w[1] + o1207.w[2])
    l1217@ for (i1217 in intArrayOf(3, 4)) {
        l1219@ for (i1219 in intArrayOf(3, 4)) {
            if (c(1223)) {
                require(c(1224) || c(1225)) { t(9); 1 }
                t(g(f3(i1219, p(1229), 4), (n(1232) ?: return i1219)))
            } else {
                val r1236 = IntArray(3)
                r1236[f3(g(i1217.toLong(), i1217).toInt(), (n(1242) ?: continue@l1217), (i1217 + p(1248) * 2) % 97) % 3] = (n(1250) ?: break@l1219)
                t(r1236[0] + r1236[1] * 2 + r1236[2] * 3)
            }
            try {
                var b1256 = run { if (c(1257)) return@run (when (i1217 % 3) { 0 -> p(1260); 1 -> i1219; else -> return i1217 }); chk(c(1265), i1219) { "m1265" } }
            } catch (e: Boom) { t(e.message) }
            t(intArrayOf(i1219, i1217)[i1219 % 2])
        }
    }
    if (c(1272)) {
        l1273@ for (i1273 in 0..g(6.toLong(), 0).toInt() % 3) {
            if (c(1277)) {
                t(n(1279)!!)
            } else {
                check(c(1280) || c(1281)) { t(9); 1 }
            }
        }
        val o1281 = box(1281)
        o1281.v += (n(1283) ?: return 1)
        o1281.w[g(p(1289), s(1288)) % 3] += intArrayOf((if (c(1291)) p(1292) else 3), (p(1295) + p(1296) * 2) % 97)[g(p(1298), s(1297)) % 2].toLong()
        t(o1281.v); t(o1281.w[0] + o1281.w[1] + o1281.w[2])
    } else {
        val r1299 = IntArray(3)
        r1299[(n(1301) ?: throw Boom("x1305")) % 3] += g(g(p(1309).toLong(), 8).toInt().toLong(), n(1311)!!).toInt()
        t(r1299[0] + r1299[1] * 2 + r1299[2] * 3)
    }
    return 12
}
suspend fun f13(): Int {
    intArrayOf(4, 5).forEach { i1312 ->
        var b1313 = (when (5 % 3) { 0 -> p(1316); 1 -> i1312; else -> throw Boom("x1320") })
    }
    val r1321 = IntArray(3)
    r1321[Pair((n(1324) ?: return p(1327)), (if (c(1329)) p(1330) else 9)).second % 3] = (n(1333) ?: p(1335))
    t(r1321[0] + r1321[1] * 2 + r1321[2] * 3)
    if (c(1336)) {
        val o1337 = box(1337)
        o1337.v += f2(3, p(1340))
        o1337.w[(sn(1343) ?: throw Boom("x1346")) % 3] += box(1347).put((if (c(1348)) p(1349) else return p(1350)), s2(5, p(1355))).v.toLong()
        t(o1337.v); t(o1337.w[0] + o1337.w[1] + o1337.w[2])
    } else {
        val o1356 = box(1356)
        o1356.v = "${1}-${8}".length
        o1356.w[(if (c(1360) && s(1361) > (n(1362) ?: return 7)) (n(1369) ?: p(1371)) else chk(c(1372), p(1373)) { "m1372" }) % 3] += f3(p(1375), 6, 5).toLong()
        t(o1356.v); t(o1356.w[0] + o1356.w[1] + o1356.w[2])
    }
    val a1378 = (if (c(1379) && g(p(1381), s(1380)) > (n(1382) ?: throw Boom("x1386"))) s2(p(1389), p(1390)) else box(1391).put(0, p(1393)).v)
    return 13
}
suspend fun f14(): Int {
    l1394@ for (i1394 in listOf(1, 2)) {
        t(early((i1394 + p(1404) * 2) % 97) { x1401 -> f2(x1401, (if (c(1405) && i1394 > (n(1407) ?: continue@l1394)) i1394 else 1)) })
    }
    require(c(1413) || c(1414))
    try {
        val o1415 = box(1415)
        o1415.v += "${p(1417)}-${6}".length
        o1415.w[(try { Pair(p(1421), p(1422)).second } catch (e: Boom) { t(e.message); (p(1424) + p(1425) * 2) % 97 }) % 3] += f2(p(1427), 8).toLong()
        t(o1415.v); t(o1415.w[0] + o1415.w[1] + o1415.w[2])
    } catch (e: Boom) { t(e.message) } finally { t("f1414") }
    if (c(1429)) {
        repeat(3) { i1430 ->
            t((sn(1434) ?: throw Boom("x1437")))
            val r1439 = IntArray(3)
            r1439[(n(1441) ?: p(1443)) % 3] += chk(c(1444), "${3}-${i1430}".length) { "m1444" }
            t(r1439[0] + r1439[1] * 2 + r1439[2] * 3)
        }
    } else {
        val a1448 = (n(1450) ?: 9)
    }
    return 14
}
val f15: suspend () -> Int = f15@{
    val a1453 = (if (c(1454)) box(1455).sput(6).v else throw Boom("x1459"))
    t(n(1463).let { if (it == null) return@f15 p(1466); it + a1453 })
    t((try { (2 + 1 * 2) % 97 } catch (e: Boom) { t(e.message); n(1474)!! }))
    val o1475 = box(1475)
    o1475.v += (if (c(1476)) (if (c(1477)) p(1478) else 7) else intArrayOf(p(1481), 5)[7 % 2])
    o1475.w[f2(p(1485), a1453) % 3] += "${p(1488)}-${p(1489)}".length.toLong()
    t(o1475.v); t(o1475.w[0] + o1475.w[1] + o1475.w[2])
    15
}
suspend fun f16(): Int {
    var b1490 = (if (c(1491)) g(p(1493), 3) else Pair(5, p(1497)).second)
    try {
        var b1499 = n(1501).let { if (it == null) throw Boom("x1505"); it + b1490 }
        var i1508 = 0
        l1508@ while (i1508++ < 2) {
            l1509@ for (i1509 in 3 downTo 1) {
                b1499 += (when (i1509 % 3) { 0 -> b1490; 1 -> b1499; else -> continue@l1509 })
                val a1521 = f2(b1499, run { b1499 = i1508; b1499 + 1 })
            }
        }
        t((try { (try { b1490 } catch (e: Boom) { t(e.message); b1490 }) } catch (e: Boom) { t(e.message); f3(b1490, b1499, 1) }))
    } catch (e: Boom) { t(e.message) } finally { t("f1498") }
    b1490 = early(p(1535)) { x1534 -> f2(x1534, b1490) }
    val o1537 = box(1537)
    o1537.v += f2(b1490, run { b1490 = s2(b1490, 1); b1490 + 1 })
    o1537.w[s2(p(1543), 0) % 3] += (if (c(1545)) 4 else return b1490).toLong()
    t(o1537.v); t(o1537.w[0] + o1537.w[1] + o1537.w[2])
    return 16
}
suspend fun f17(): Int {
    val a1550 = (n(1552) ?: V(p(1554)).plus2(3, 7))
    val r1557 = IntArray(3)
    r1557[g(run { if (c(1559)) return@run 2; a1550 }.toLong(), (n(1563) ?: return p(1564))).toInt() % 3] += run { if (c(1567)) return@run (n(1569) ?: a1550); chk(c(1571), p(1572)) { "m1571" } }
    t(r1557[0] + r1557[1] * 2 + r1557[2] * 3)
    if (c(1573)) {
        val o1574 = box(1574)
        o1574.v += V(chk(c(1576), 0) { "m1576" }).plus2((if (c(1578) && a1550 > (n(1580) ?: return 3)) 2 else p(1585)), (n(1587) ?: 7))
        o1574.w[(n(1590) ?: chk(c(1591), a1550) { "m1591" }) % 3] += (try { early(6) { x1594 -> f2(x1594, a1550) } } catch (e: Boom) { t(e.message); (if (c(1597)) a1550 else 9) }).toLong()
        t(o1574.v); t(o1574.w[0] + o1574.w[1] + o1574.w[2])
    } else {
        if (c(1600)) {
            val r1601 = IntArray(3)
            r1601[(try { (1 + a1550 * 2) % 97 } catch (e: Boom) { t(e.message); (try { 8 } catch (e: Boom) { t(e.message); a1550 }) }) % 3] += intArrayOf(p(1610), 2)[a1550 % 2]
            t(r1601[0] + r1601[1] * 2 + r1601[2] * 3)
            l1613@ for (i1613 in listOf(1, 2)) {
                val a1617 = V(g(1, a1550)).plus2(g(p(1623).toLong(), 1).toInt(), listOf(p(1626), p(1627)).last())
            }
        } else {
            l1628@ for (i1628 in 0 until 2) {
                require(c(1632) || c(1633))
                val a1633 = early(run { if (c(1635)) return@run 5; 9 }) { x1634 -> f2(x1634, f2(a1550, i1628)) }
            }
        }
    }
    l1641@ for (i1641 in 0..(n(1643) ?: return a1550) % 3) {
        require(c(1647) || c(1648)) { t(9); 1 }
    }
    pause()
    return 17
}
suspend fun f18(): Int {
    var i1648 = 0
    l1648@ while (i1648++ < 3) {
        val o1649 = box(1649)
        o1649.v += run { if (c(1650)) return@run early(i1648) { x1651 -> f2(x1651, 4) }; intArrayOf(p(1655), p(1656))[i1648 % 2] }
        o1649.w[Pair(chk(c(1659), i1648) { "m1659" }, (try { p(1662) } catch (e: Boom) { t(e.message); i1648 })).second % 3] += n(1665).let { if (it == null) continue@l1648; it + p(1670) }.toLong()
        t(o1649.v); t(o1649.w[0] + o1649.w[1] + o1649.w[2])
        val a1671 = (n(1673) ?: return i1648)
    }
    t(listOf(p(1679), 5).last())
    if (c(1681)) {
        check(c(1682) || c(1683)) { t(9); 1 }
        val a1683 = run { if (c(1684)) return@run p(1685); p(1686) }
    } else {
        val a1687 = f2((if (c(1689)) 7 else throw Boom("x1693")), g(2.toLong(), p(1696)).toInt())
    }
    val a1697 = run { if (c(1698)) return@run (if (c(1699)) 5 else 0); f3(p(1703), p(1704), 7) }
    return 18
}
val f19: suspend () -> Int = f19@{
    l1706@ for (i1706 in intArrayOf(3, 4)) {
        var b1714 = n(1715)!!
        try {
            val a1717 = (g(i1706.toLong(), i1706).toInt() + g(b1714, p(1724)) * 2) % 97
            b1714 = early(b1714) { x1726 -> f2(x1726, a1717) }
            val a1729 = box(1730).put(f2(i1706, i1706), (n(1735) ?: return@f19 b1714)).v
        } catch (e: Boom) { t(e.message) } finally { t("f1716") }
        val a1739 = (n(1741) ?: return@f19 i1706)
    }
    repeat(2) { i1745 ->
        val a1746 = box(1747).sput(intArrayOf(p(1749), 5)[i1745 % 2]).v
        val a1752 = Pair(Pair(a1746, p(1756)).second, (if (c(1757)) i1745 else return@f19 p(1759))).second
        var b1762 = Pair(f3(i1745, 1, i1745), (n(1769) ?: return@f19 p(1771))).second
    }
    check(c(1774) || c(1775))
    if (c(1775)) {
        var b1776 = n(1778).let { if (it == null) return@f19 8; it + p(1784) }
        require(c(1785) || c(1786))
    } else {
        t(listOf(box(1788).put(p(1789), p(1790)).v, (try { p(1792) } catch (e: Boom) { t(e.message); 9 })).last())
    }
    19
}
suspend fun f20(): Int {
    t((if (c(1795)) p(1796) else 8))
    val a1798 = (n(1800) ?: (when (p(1803) % 3) { 0 -> p(1804); 1 -> 1; else -> throw Boom("x1808") }))
    var i1809 = 0
    l1809@ while (i1809++ < 2) {
        val a1810 = run { if (c(1811)) return@run n(1813).let { if (it == null) break@l1809; it + a1798 }; g(a1798, s(1819)) }
        val o1821 = box(1821)
        o1821.v = (try { (if (c(1823)) p(1824) else a1798) } catch (e: Boom) { t(e.message); (n(1827) ?: throw Boom("x1830")) })
        o1821.w[Pair(a1798, a1810).second % 3] += (when (a1798 % 3) { 0 -> 9; 1 -> p(1837); else -> continue@l1809 }).toLong()
        t(o1821.v); t(o1821.w[0] + o1821.w[1] + o1821.w[2])
        t((if (c(1842)) (n(1844) ?: return p(1846)) else V(i1809).plus2(2, p(1852))))
    }
    var b1853 = f2((n(1856) ?: return a1798), box(1861).put(a1798, 0).v)
    return 20
}
suspend fun f21(): Int {
    try {
        val o1865 = box(1865)
        o1865.v = (sn(1868) ?: 5)
        o1865.w[f3(chk(c(1871), p(1872)) { "m1871" }, early(p(1874)) { x1873 -> f2(x1873, 5) }, sn(1878).let { if (it == null) throw Boom("x1881"); it + 9 }) % 3] += V(intArrayOf(p(1885), p(1886))[5 % 2]).plus2(n(1889).let { if (it == null) return 7; it + 4 }, (if (c(1895) && 9 > (n(1897) ?: return 7)) p(1902) else 1)).toLong()
        t(o1865.v); t(o1865.w[0] + o1865.w[1] + o1865.w[2])
    } catch (e: Boom) { t(e.message) } finally { t("f1864") }
    repeat(3) { i1904 ->
        val r1905 = IntArray(3)
        r1905[(if (c(1906)) i1904 else return i1904) % 3] = g(i1904, s(1911))
        t(r1905[0] + r1905[1] * 2 + r1905[2] * 3)
        val o1913 = box(1913)
        o1913.v = chk(c(1914), 5) { "m1914" }
        o1913.w[(when (g(p(1918), p(1919)) % 3) { 0 -> g(8.toLong(), p(1922)).toInt(); 1 -> (if (c(1923) && i1904 > (n(1925) ?: throw Boom("x1929"))) 6 else 7); else -> return 2 }) % 3] += (p(1937) + p(1938) * 2) % 97.toLong()
        t(o1913.v); t(o1913.w[0] + o1913.w[1] + o1913.w[2])
    }
    intArrayOf(4, 5).forEach { i1939 ->
        val o1940 = box(1940)
        o1940.v = chk(c(1941), 7) { "m1941" }
        o1940.w[(if (c(1943) && (if (c(1944)) p(1945) else return p(1946)) > (n(1949) ?: return i1939)) n(1954)!! else (if (c(1955)) p(1956) else throw Boom("x1959"))) % 3] += (n(1961) ?: throw Boom("x1964")).toLong()
        t(o1940.v); t(o1940.w[0] + o1940.w[1] + o1940.w[2])
        val r1965 = IntArray(3)
        r1965[(n(1967) ?: throw Boom("x1970")) % 3] += "${p(1972)}-${i1939}".length
        t(r1965[0] + r1965[1] * 2 + r1965[2] * 3)
        val a1974 = (try { (if (c(1976)) i1939 else 7) } catch (e: Boom) { t(e.message); (when (5 % 3) { 0 -> i1939; 1 -> i1939; else -> return i1939 }) })
    }
    var b1986 = f2(f3(p(1989), p(1990), p(1991)), "${8}-${p(1994)}".length)
    return 21
}
suspend fun f22(): Int {
    var b1995 = (when (run { if (c(1997)) return@run p(1998); p(1999) } % 3) { 0 -> g(4, s(2000)); 1 -> g(p(2003), s(2002)); else -> return p(2005) })
    var i2008 = 0
    l2008@ while (i2008++ < 3) {
        var b2009 = listOf(5, 2).last()
        l2013@ for (i2013 in 1..3) {
            require(c(2017) || c(2018))
            l2018@ for (i2018 in 2 downTo 1) {
                t((if (c(2026)) b2009 else continue@l2008))
                val a2031 = f2(b2009, run { b2009 = 9; b2009 + 1 })
                val a2034 = listOf(f3(a2031, b1995, a2031), n(2041).let { if (it == null) continue@l2008; it + a2031 }).last()
            }
        }
        check(c(2046) || c(2047)) { t(9); 1 }
    }
    t(V(b1995).plus2(4, b1995))
    check(c(2052) || c(2053)) { t(9); 1 }
    return 22
}
val f23: suspend () -> Int = f23@{
    val o2053 = box(2053)
    o2053.v += run { if (c(2054)) return@run 6; 4 }
    o2053.w[(if (c(2057) && 2 > (n(2059) ?: return@f23 4)) 2 else 9) % 3] += (when (f3(4, 1, p(2069)) % 3) { 0 -> f3(p(2071), 1, p(2073)); 1 -> (if (c(2074)) p(2075) else throw Boom("x2078")); else -> return@f23 p(2079) }).toLong()
    t(o2053.v); t(o2053.w[0] + o2053.w[1] + o2053.w[2])
    var b2083 = V((if (c(2085)) p(2086) else p(2087))).plus2((when (p(2089) % 3) { 0 -> 4; 1 -> p(2091); else -> return@f23 0 }), V(p(2096)).plus2(p(2097), 3))
    val o2099 = box(2099)
    o2099.v += early(n(2102).let { if (it == null) return@f23 b2083; it + b2083 }) { x2100 -> f2(x2100, intArrayOf(4, b2083)[b2083 % 2]) }
    o2099.w[(n(2112) ?: return@f23 b2083) % 3] += "${b2083}-${b2083}".length.toLong()
    t(o2099.v); t(o2099.w[0] + o2099.w[1] + o2099.w[2])
    l2119@ for (i2119 in 0..early(b2083) { x2120 -> f2(x2120, b2083) } % 3) {
        val o2123 = box(2123)
        o2123.v = Pair(p(2125), i2119).second
        o2123.w[chk(c(2127), Pair(8, p(2130)).second) { "m2127" } % 3] += n(2132).let { if (it == null) continue@l2119; it + 1 }.toLong()
        t(o2123.v); t(o2123.w[0] + o2123.w[1] + o2123.w[2])
        t((if (c(2139) && g(b2083, b2083) > (n(2143) ?: return@f23 0)) (if (c(2148) && b2083 > (n(2150) ?: return@f23 i2119)) p(2154) else p(2155)) else (n(2157) ?: return@f23 9)))
    }
    23
}
suspend fun f24(): Int {
    val a2161 = V(f2(1, 0)).plus2((if (c(2166) && 4 > (n(2168) ?: return p(2171))) p(2173) else 3), box(2175).sput(2).v)
    t((n(2179) ?: return p(2181)))
    var b2184 = (sn(2187) ?: throw Boom("x2190"))
    val o2192 = box(2192)
    o2192.v += n(2194).let { if (it == null) return p(2196); it + 3 }
    o2192.w[(when (a2161 % 3) { 0 -> a2161; 1 -> p(2203); else -> return a2161 }) % 3] += n(2208).let { if (it == null) return 2; it + b2184 }.toLong()
    t(o2192.v); t(o2192.w[0] + o2192.w[1] + o2192.w[2])
    return 24
}
suspend fun f25(): Int {
    var b2215 = (n(2217) ?: 9)
    check(c(2220) || c(2221))
    val o2221 = box(2221)
    o2221.v += (sn(2224) ?: (if (c(2225)) 4 else throw Boom("x2229")))
    o2221.w[box(2230).sput(9).v % 3] += (n(2233) ?: return b2215).toLong()
    t(o2221.v); t(o2221.w[0] + o2221.w[1] + o2221.w[2])
    l2238@ for (i2238 in 2 downTo 1) {
        b2215 = (when ((if (c(2243) && b2215 > (n(2245) ?: return i2238)) p(2249) else i2238) % 3) { 0 -> n(2251)!!; 1 -> (n(2253) ?: p(2254)); else -> return b2215 })
        try {
            b2215 = (if (c(2261) && n(2263).let { if (it == null) return i2238; it + 7 } > (n(2268) ?: return 1)) (try { i2238 } catch (e: Boom) { t(e.message); 5 }) else f2(b2215, run { b2215 = 6; b2215 + 1 }))
            check(c(2278) || c(2279))
        } catch (e: Boom) { t(e.message) }
        val a2279 = (try { listOf(p(2282), 1).last() } catch (e: Boom) { t(e.message); intArrayOf(i2238, i2238)[b2215 % 2] })
    }
    return 25
}
suspend fun f26(): Int {
    var b2288 = s2(run { if (c(2290)) return@run p(2291); 6 }, (n(2294) ?: return p(2297)))
    l2299@ for (i2299 in 3 downTo 1) {
        val o2302 = box(2302)
        o2302.v = intArrayOf(b2288, b2288)[p(2306) % 2]
        o2302.w[run { if (c(2307)) return@run V(i2299).plus2(b2288, p(2311)); f2(b2288, p(2314)) } % 3] += (n(2316)!! + (n(2318) ?: return b2288) * 2) % 97.toLong()
        t(o2302.v); t(o2302.w[0] + o2302.w[1] + o2302.w[2])
        try {
            t((if (c(2324)) b2288 else b2288))
            l2327@ for (i2327 in 0 until 3) {
                check(c(2331) || c(2332))
            }
            l2332@ for (i2332 in listOf(1, 2)) {
                require(c(2338) || c(2339)) { t(9); 1 }
                val r2339 = IntArray(3)
                r2339[run { if (c(2340)) return@run p(2341); 2 } % 3] += (n(2344) ?: Pair(i2299, p(2347)).second)
                t(r2339[0] + r2339[1] * 2 + r2339[2] * 3)
                val a2348 = f2(b2288, b2288)
            }
        } catch (e: Boom) { t(e.message) }
        intArrayOf(4, 5).forEach { i2352 ->
            var b2353 = (n(2355) ?: i2299)
        }
    }
    check(c(2357) || c(2358))
    val o2358 = box(2358)
    o2358.v = box(2359).sput(p(2360)).v
    o2358.w[chk(c(2361), box(2362).sput(b2288).v) { "m2361" } % 3] += (if (c(2364)) (try { p(2366) } catch (e: Boom) { t(e.message); b2288 }) else return p(2371)).toLong()
    t(o2358.v); t(o2358.w[0] + o2358.w[1] + o2358.w[2])
    return 26
}
val f27: suspend () -> Int = f27@{
    val a2372 = (try { (n(2375) ?: p(2377)) } catch (e: Boom) { t(e.message); (8 + 7 * 2) % 97 })
    try {
        if (c(2382)) {
            val o2383 = box(2383)
            o2383.v = box(2384).put(9, p(2386)).v
            o2383.w[Pair((n(2389) ?: 5), (when (p(2393) % 3) { 0 -> p(2394); 1 -> 7; else -> return@f27 2 })).second % 3] += (a2372 + p(2401) * 2) % 97.toLong()
            t(o2383.v); t(o2383.w[0] + o2383.w[1] + o2383.w[2])
            if (c(2402)) {
                val a2403 = (n(2405) ?: 8)
            } else {
                t((try { run { if (c(2410)) return@run p(2411); 8 } } catch (e: Boom) { t(e.message); g(p(2414), 3) }))
            }
            if (c(2416)) {
                val r2417 = IntArray(3)
                r2417[n(2419).let { if (it == null) throw Boom("x2423"); it + a2372 } % 3] = n(2426)!!
                t(r2417[0] + r2417[1] * 2 + r2417[2] * 3)
                t(n(2428)!!)
            } else {
                val r2429 = IntArray(3)
                r2429[listOf(a2372, p(2432)).last() % 3] = g(a2372, a2372)
                t(r2429[0] + r2429[1] * 2 + r2429[2] * 3)
            }
        } else {
            val a2436 = (sn(2439) ?: p(2440))
        }
        if (c(2441)) {
            l2442@ for (i2442 in 0..f3(a2372, 0, 6) % 3) {
                t((if (c(2448)) a2372 else p(2450)))
                val o2451 = box(2451)
                o2451.v = s(2452)
                o2451.w[box(2453).sput(early(i2442) { x2454 -> f2(x2454, a2372) }).v % 3] += (if (c(2457) && a2372 > (sn(2460) ?: break@l2442)) p(2464) else 7).toLong()
                t(o2451.v); t(o2451.w[0] + o2451.w[1] + o2451.w[2])
            }
            var b2466 = n(2468).let { if (it == null) throw Boom("x2472"); it + a2372 }
        } else {
            l2474@ for (i2474 in 2 downTo 1) {
                val o2476 = box(2476)
                o2476.v = (if (c(2477)) (if (c(2478)) i2474 else return@f27 i2474) else "${p(2484)}-${i2474}".length)
                o2476.w[(when (g(a2372.toLong(), a2372).toInt() % 3) { 0 -> f3(i2474, p(2492), 6); 1 -> (if (c(2494) && i2474 > (n(2496) ?: continue@l2474)) i2474 else i2474); else -> break@l2474 }) % 3] += (if (c(2506)) (if (c(2507) && 8 > (n(2509) ?: break@l2474)) a2372 else p(2514)) else (n(2516) ?: return@f27 a2372)).toLong()
                t(o2476.v); t(o2476.w[0] + o2476.w[1] + o2476.w[2])
            }
        }
    } catch (e: Boom) { t(e.message) }
    times(2) { i2520 ->
        if (c(2521)) {
            val a2522 = n(2523)!!
            var b2524 = (if (c(2525) && V(a2372).plus2(1, a2372) > (n(2530) ?: return@f27 a2372)) chk(c(2535), a2372) { "m2535" } else f2(9, a2372))
            check(c(2540) || c(2541)) { t(9); 1 }
        } else {
            try {
                val a2542 = run { if (c(2543)) return@run 2; p(2545) }
            } catch (e: Boom) { t(e.message) } finally { t("f2541") }
        }
        t((if (c(2547) && i2520 > (n(2549) ?: return@f27 i2520)) p(2553) else a2372))
    }
    l2555@ for (i2555 in 3 downTo 1) {
        if (c(2559)) {
            require(c(2560) || c(2561)) { t(9); 1 }
            var b2561 = g(0.toLong(), 1).toInt()
        } else {
            l2565@ for (i2565 in 0..box(2566).put(p(2567), a2372).v % 3) {
                var b2569 = (n(2571) ?: return@f27 p(2572))
            }
        }
        if (c(2576)) {
            l2577@ for (i2577 in listOf(1, 2)) {
                var b2582 = f2(f2(a2372, i2555), f2(a2372, a2372))
                val a2590 = intArrayOf(0, a2372)[p(2594) % 2]
                b2582 = f3(b2582, b2582++, i2577)
            }
            try {
                val a2599 = "${(n(2602) ?: return@f27 i2555)}-${(n(2607) ?: return@f27 a2372)}".length
            } catch (e: Boom) { t(e.message) }
        } else {
            val a2611 = chk(c(2612), i2555) { "m2612" }
        }
        var b2614 = run { if (c(2615)) return@run (if (c(2616)) a2372 else continue@l2555); f3(4, 1, i2555) }
    }
    27
}
suspend fun f28(): Int {
    l2625@ for (i2625 in 0 until 2) {
        if (c(2632)) {
            val a2633 = s2(3, i2625)
        } else {
            t(box(2638).sput(i2625).v)
        }
        val a2640 = (when (p(2642) % 3) { 0 -> p(2643); 1 -> p(2644); else -> return 2 })
    }
    val a2648 = run { if (c(2649)) return@run (if (c(2650) && p(2651) > (n(2652) ?: return 8)) 7 else p(2658)); run { if (c(2659)) return@run p(2660); p(2661) } }
    t(g(s2(p(2665), p(2666)).toLong(), (if (c(2667)) 9 else throw Boom("x2671"))).toInt())
    t(f3(f3(8, p(2676), 0), early(2) { x2678 -> f2(x2678, a2648) }, box(2681).sput(p(2682)).v))
    return 28
}
suspend fun f29(): Int {
    check(c(2683) || c(2684))
    var b2684 = (try { (n(2687) ?: p(2688)) } catch (e: Boom) { t(e.message); (p(2690) + 1 * 2) % 97 })
    t((when (4 % 3) { 0 -> b2684; 1 -> b2684; else -> throw Boom("x2699") }))
    val a2700 = (n(2702) ?: return 8)
    pause()
    return 29
}
suspend fun f30(): Int {
    l2706@ for (i2706 in 0..intArrayOf(0, 6)[8 % 2] % 3) {
        if (c(2711)) {
            var b2712 = f2(8, i2706)
        } else {
            var b2716 = listOf(i2706, p(2719)).last()
        }
    }
    check(c(2720) || c(2721)) { t(9); 1 }
    try {
        val a2722 = (if (c(2723) && p(2724) > (n(2725) ?: throw Boom("x2729"))) 6 else 7)
    } catch (e: Boom) { t(e.message) }
    check(c(2732) || c(2733))
    return 30
}
val f31: suspend () -> Int = f31@{
    t(intArrayOf(listOf(p(2736), p(2737)).last(), f2(p(2739), 5))[n(2742).let { if (it == null) return@f31 p(2745); it + p(2747) } % 2])
    var b2748 = g(f3(p(2751), 4, 4), s(2749))
    require(c(2754) || c(2755))
    try {
        var b2756 = (if (c(2757)) p(2758) else p(2759))
        if (c(2760)) {
            l2761@ for (i2761 in 1..2) {
                val a2765 = intArrayOf(b2748, b2748)[b2756 % 2]
                val a2770 = "${"${p(2773)}-${b2756}".length}-${(n(2776) ?: continue@l2761)}".length
            }
            if (c(2780)) {
                val o2781 = box(2781)
                o2781.v = n(2783).let { if (it == null) return@f31 b2756; it + 8 }
                o2781.w[f2(b2748, b2756) % 3] += "${"${p(2795)}-${b2756}".length}-${(if (c(2797)) b2748 else b2756)}".length.toLong()
                t(o2781.v); t(o2781.w[0] + o2781.w[1] + o2781.w[2])
            } else {
                val a2800 = g(b2748.toLong(), 9).toInt()
            }
            b2756 += (n(2806) ?: listOf(p(2809), 8).last())
        } else {
            val o2811 = box(2811)
            o2811.v += f3(b2756, b2756++, g(6, s(2813)))
            o2811.w[f2(b2756, b2748) % 3] += (when ((n(2820) ?: return@f31 p(2822)) % 3) { 0 -> s(2825); 1 -> (if (c(2826)) b2756 else b2748); else -> throw Boom("x2831") }).toLong()
            t(o2811.v); t(o2811.w[0] + o2811.w[1] + o2811.w[2])
        }
    } catch (e: Boom) { t(e.message) } finally { t("f2755") }
    31
}
suspend fun f32(): Int {
    intArrayOf(4, 5).forEach { i2833 ->
        l2834@ for (i2834 in 0 until 2) {
            val a2843 = Pair((when (p(2846) % 3) { 0 -> p(2847); 1 -> 3; else -> throw Boom("x2851") }), (n(2853) ?: break@l2834)).second
        }
    }
    var b2857 = listOf(g(p(2860), s(2859)), g(p(2862).toLong(), p(2863)).toInt()).last()
    require(c(2864) || c(2865))
    times(2) { i2865 ->
        l2866@ for (i2866 in 3 downTo 1) {
            l2870@ for (i2870 in listOf(1, 2)) {
                t(f3((if (c(2876)) b2857 else p(2878)), "${p(2880)}-${i2865}".length, (try { i2870 } catch (e: Boom) { t(e.message); i2866 })))
                t(early(p(2887)) { x2886 -> f2(x2886, i2870) })
                val a2889 = f3(i2870, 1, p(2893))
            }
            var i2894 = 0
            l2894@ while (i2894++ < 2) {
                t(run { if (c(2896)) return@run b2857; 7 })
                t((if (c(2900) && 3 > (n(2902) ?: return i2865)) i2865 else 9))
            }
        }
        require(c(2908) || c(2909))
    }
    return 32
}
suspend fun f33(): Int {
    if (c(2909)) {
        val r2910 = IntArray(3)
        r2910[V((when (p(2913) % 3) { 0 -> 3; 1 -> 9; else -> return p(2916) })).plus2(V(6).plus2(p(2921), p(2922)), run { if (c(2923)) return@run p(2924); p(2925) }) % 3] = s(2926)
        t(r2910[0] + r2910[1] * 2 + r2910[2] * 3)
        val a2927 = (try { 3 } catch (e: Boom) { t(e.message); p(2930) })
    } else {
        val a2931 = "${chk(c(2933), 4) { "m2933" }}-${(if (c(2935)) p(2936) else p(2937))}".length
    }
    intArrayOf(4, 5).forEach { i2938 ->
        t(n(2940)!!)
    }
    t(V((if (c(2943)) 7 else 6)).plus2((n(2947) ?: return 3), listOf(p(2953), 0).last()))
    val o2955 = box(2955)
    o2955.v += n(2956)!!
    o2955.w[g((if (c(2958)) p(2959) else p(2960)).toLong(), sn(2963).let { if (it == null) return p(2965); it + 8 }).toInt() % 3] += (if (c(2968)) f2(p(2970), p(2971)) else early(p(2973)) { x2972 -> f2(x2972, 6) }).toLong()
    t(o2955.v); t(o2955.w[0] + o2955.w[1] + o2955.w[2])
    return 33
}
suspend fun f34(): Int {
    if (c(2975)) {
        t((sn(2979) ?: throw Boom("x2982")))
    } else {
        l2984@ for (i2984 in intArrayOf(3, 4)) {
            var i2989 = 0
            l2989@ while (i2989++ < 2) {
                t(n(2991)!!)
                var b2992 = f2(5, 5)
                var b2996 = f3(b2992, b2992++, f2(b2992, run { b2992 = 1; b2992 + 1 }))
            }
            check(c(3000) || c(3001))
        }
    }
    val r3001 = IntArray(3)
    r3001[g(chk(c(3003), p(3004)) { "m3003" }, f2(p(3006), p(3007))) % 3] = box(3008).sput(1).v
    t(r3001[0] + r3001[1] * 2 + r3001[2] * 3)
    var b3010 = box(3011).put(p(3012), 6).v
    if (c(3014)) {
        var i3015 = 0
        l3015@ while (i3015++ < 3) {
            val r3016 = IntArray(3)
            r3016[(n(3018) ?: f3(b3010, i3015, p(3023))) % 3] += run { if (c(3024)) return@run p(3025); i3015 }
            t(r3016[0] + r3016[1] * 2 + r3016[2] * 3)
        }
        l3027@ for (i3027 in 0 until 2) {
            var b3031 = s2(1, p(3034))
            l3035@ for (i3035 in 3 downTo 1) {
                val o3039 = box(3039)
                o3039.v = "${i3027}-${i3035}".length
                o3039.w[Pair(b3031, b3010).second % 3] += (chk(c(3047), p(3048)) { "m3047" } + run { if (c(3049)) return@run i3027; 5 } * 2) % 97.toLong()
                t(o3039.v); t(o3039.w[0] + o3039.w[1] + o3039.w[2])
                val o3052 = box(3052)
                o3052.v += g(p(3054), p(3055))
                o3052.w[(n(3057) ?: break@l3035) % 3] += (n(3062) ?: throw Boom("x3065")).toLong()
                t(o3052.v); t(o3052.w[0] + o3052.w[1] + o3052.w[2])
            }
            try {
                b3031 = (when (Pair(i3027, 3).second % 3) { 0 -> box(3072).sput(i3027).v; 1 -> listOf(b3010, p(3076)).last(); else -> throw Boom("x3079") })
                b3010 += (if (c(3082)) b3031 else b3031)
                check(c(3085) || c(3086))
            } catch (e: Boom) { t(e.message) }
        }
    } else {
        intArrayOf(4, 5).forEach { i3086 ->
            if (c(3087)) {
                t(Pair(b3010, p(3091)).second)
                b3010 += run { if (c(3093)) return@run i3086; b3010 }
            } else {
                require(c(3096) || c(3097))
            }
        }
    }
    return 34
}
val f35: suspend () -> Int = f35@{
    var b3097 = (p(3099) + p(3100) * 2) % 97
    b3097 = V(g(p(3104), p(3105))).plus2(g(7, b3097), run { if (c(3109)) return@run 0; 2 })
    val r3112 = IntArray(3)
    r3112[(if (c(3113)) b3097 else throw Boom("x3117")) % 3] += f3(9, b3097, p(3121))
    t(r3112[0] + r3112[1] * 2 + r3112[2] * 3)
    val a3122 = n(3124).let { if (it == null) return@f35 9; it + b3097 }
    35
}
suspend fun f36(): Int {
    require(c(3129) || c(3130))
    val a3130 = s2(p(3132), p(3133))
    t(g((sn(3138) ?: return p(3139)).toLong(), g(p(3143).toLong(), 5).toInt()).toInt())
    val o3145 = box(3145)
    o3145.v += g(5, s(3146))
    o3145.w[(try { box(3149).sput(p(3150)).v } catch (e: Boom) { t(e.message); (if (c(3151)) a3130 else a3130) }) % 3] += box(3154).put(Pair(5, 8).second, (if (c(3158)) 2 else throw Boom("x3162"))).v.toLong()
    t(o3145.v); t(o3145.w[0] + o3145.w[1] + o3145.w[2])
    return 36
}
suspend fun f37(): Int {
    t((n(3165) ?: return p(3167)))
    intArrayOf(4, 5).forEach { i3170 ->
        try {
            if (c(3172)) {
                var b3173 = (n(3175) ?: return 1)
                t(chk(c(3181), b3173) { "m3181" })
                val a3183 = f2(p(3185), b3173)
            } else {
                val r3187 = IntArray(3)
                r3187[n(3188)!! % 3] = (if (c(3189)) 3 else p(3191))
                t(r3187[0] + r3187[1] * 2 + r3187[2] * 3)
            }
            l3192@ for (i3192 in 1..3) {
                val a3196 = box(3197).put(i3192, 1).v
                val a3200 = box(3201).put(Pair(i3192, p(3204)).second, chk(c(3205), 8) { "m3205" }).v
            }
            l3207@ for (i3207 in 2 downTo 1) {
                var b3213 = "${i3170}-${i3170}".length
            }
        } catch (e: Boom) { t(e.message) }
        l3217@ for (i3217 in 3 downTo 1) {
            var b3220 = n(3222).let { if (it == null) return i3170; it + 7 }
            val o3227 = box(3227)
            o3227.v += n(3229).let { if (it == null) continue@l3217; it + i3170 }
            o3227.w[early(p(3236)) { x3235 -> f2(x3235, b3220) } % 3] += g("${5}-${i3170}".length.toLong(), chk(c(3242), b3220) { "m3242" }).toInt().toLong()
            t(o3227.v); t(o3227.w[0] + o3227.w[1] + o3227.w[2])
        }
    }
    try {
        val a3245 = s2(box(3247).put(p(3248), 6).v, early(3) { x3250 -> f2(x3250, 1) })
    } catch (e: Boom) { t(e.message) } finally { t("f3244") }
    require(c(3253) || c(3254)) { t(9); 1 }
    return 37
}
suspend fun f38(): Int {
    repeat(3) { i3254 ->
        var b3255 = n(3257).let { if (it == null) throw Boom("x3260"); it + i3254 }
        l3262@ for (i3262 in 0..(if (c(3263) && i3254 > (n(3265) ?: return p(3267))) 5 else 7) % 3) {
            val a3271 = (if (c(3272) && (n(3274) ?: return i3254) > (n(3278) ?: break@l3262)) f2(b3255, run { b3255 = p(3284); b3255 + 1 }) else g(i3254.toLong(), 5).toInt())
            val a3288 = listOf(b3255, 9).last()
        }
        val r3292 = IntArray(3)
        r3292[f2(b3255, run { b3255 = (try { i3254 } catch (e: Boom) { t(e.message); p(3296) }); b3255 + 1 }) % 3] = V(p(3298)).plus2(b3255, 3)
        t(r3292[0] + r3292[1] * 2 + r3292[2] * 3)
    }
    try {
        try {
            if (c(3303)) {
                check(c(3304) || c(3305))
                val o3305 = box(3305)
                o3305.v += intArrayOf(9, 1)[p(3309) % 2]
                o3305.w[(n(3311) ?: return p(3313)) % 3] += f2(3, p(3318)).toLong()
                t(o3305.v); t(o3305.w[0] + o3305.w[1] + o3305.w[2])
                var b3319 = (n(3321) ?: return 5)
            } else {
                val a3327 = g(g(4, p(3331)).toLong(), "${p(3333)}-${p(3334)}".length).toInt()
            }
        } catch (e: Boom) { t(e.message) } finally { t("f3302") }
        val r3335 = IntArray(3)
        r3335[s2(p(3337), p(3338)) % 3] += f3(2, 6, 9)
        t(r3335[0] + r3335[1] * 2 + r3335[2] * 3)
    } catch (e: Boom) { t(e.message) } finally { t("f3301") }
    val r3343 = IntArray(3)
    r3343[(if (c(3344)) p(3345) else return 4) % 3] += sn(3351).let { if (it == null) return p(3353); it + 6 }
    t(r3343[0] + r3343[1] * 2 + r3343[2] * 3)
    t((if (c(3358) && 1 > (n(3360) ?: return p(3362))) 4 else p(3366)))
    return 38
}
val f39: suspend () -> Int = f39@{
    intArrayOf(4, 5).forEach { i3367 ->
        t((try { Pair(i3367, p(3372)).second } catch (e: Boom) { t(e.message); f2(i3367, 0) }))
    }
    l3376@ for (i3376 in 1..3) {
        var b3381 = n(3382)!!
        val o3383 = box(3383)
        o3383.v = s(3384)
        o3383.w[listOf(9, i3376).last() % 3] += f2(b3381, run { b3381 = s2(p(3390), p(3391)); b3381 + 1 }).toLong()
        t(o3383.v); t(o3383.w[0] + o3383.w[1] + o3383.w[2])
        try {
            var b3393 = box(3394).sput(b3381).v
            var b3396 = g(n(3399).let { if (it == null) throw Boom("x3403"); it + i3376 }, s2(i3376, 1))
            t(g(run { if (c(3410)) return@run b3393; 8 }.toLong(), (n(3414) ?: return@f39 4)).toInt())
        } catch (e: Boom) { t(e.message) } finally { t("f3392") }
    }
    try {
        l3420@ for (i3420 in 0 until 3) {
            try {
                t(V(V(7).plus2(i3420, p(3428))).plus2((n(3430) ?: i3420), (p(3433) + 5 * 2) % 97))
            } catch (e: Boom) { t(e.message) } finally { t("f3422") }
            val a3435 = (n(3437) ?: (try { 0 } catch (e: Boom) { t(e.message); p(3440) }))
        }
        t(s2(p(3443), p(3444)))
    } catch (e: Boom) { t(e.message) }
    if (c(3445)) {
        val a3446 = run { if (c(3447)) return@run run { if (c(3448)) return@run p(3449); 8 }; early(p(3452)) { x3451 -> f2(x3451, 7) } }
    } else {
        t(box(3455).sput((if (c(3456)) p(3457) else return@f39 4)).v)
    }
    39
}
suspend fun f40(): Int {
    intArrayOf(4, 5).forEach { i3461 ->
        var b3462 = (try { p(3464) } catch (e: Boom) { t(e.message); 3 })
        var i3466 = 0
        l3466@ while (i3466++ < 3) {
            t(V(b3462).plus2(i3466, b3462))
        }
        val o3472 = box(3472)
        o3472.v = (if (c(3473)) (n(3475) ?: throw Boom("x3478")) else throw Boom("x3481"))
        o3472.w[run { if (c(3483)) return@run i3461; p(3485) } % 3] += (n(3487) ?: throw Boom("x3490")).toLong()
        t(o3472.v); t(o3472.w[0] + o3472.w[1] + o3472.w[2])
    }
    if (c(3491)) {
        try {
            t((try { 9 } catch (e: Boom) { t(e.message); 6 }))
            l3497@ for (i3497 in 2 downTo 1) {
                val r3501 = IntArray(3)
                r3501[(chk(c(3503), 3) { "m3503" } + f3(i3497, i3497, 1) * 2) % 97 % 3] = (if (c(3509)) box(3510).put(i3497, i3497).v else (when (9 % 3) { 0 -> p(3515); 1 -> 4; else -> continue@l3497 }))
                t(r3501[0] + r3501[1] * 2 + r3501[2] * 3)
                require(c(3520) || c(3521))
            }
            l3521@ for (i3521 in 0.."${3}-${0}".length % 3) {
                val a3525 = intArrayOf(6, p(3528))[p(3529) % 2]
                val r3530 = IntArray(3)
                r3530[(if (c(3531)) i3521 else a3525) % 3] = (try { n(3536).let { if (it == null) continue@l3521; it + 4 } } catch (e: Boom) { t(e.message); "${2}-${p(3543)}".length })
                t(r3530[0] + r3530[1] * 2 + r3530[2] * 3)
                val a3544 = intArrayOf((n(3547) ?: i3521), intArrayOf(a3525, 2)[a3525 % 2])[n(3554).let { if (it == null) break@l3521; it + a3525 } % 2]
            }
        } catch (e: Boom) { t(e.message) }
        if (c(3559)) {
            t((n(3562) ?: return p(3564)))
        } else {
            t(intArrayOf(box(3569).sput(3).v, (n(3572) ?: return 9))[n(3577)!! % 2])
        }
        val r3578 = IntArray(3)
        r3578[run { if (c(3579)) return@run V(p(3581)).plus2(p(3582), p(3583)); g(5.toLong(), p(3586)).toInt() } % 3] += (n(3588) ?: return p(3593))
        t(r3578[0] + r3578[1] * 2 + r3578[2] * 3)
    } else {
        check(c(3594) || c(3595))
    }
    try {
        val r3596 = IntArray(3)
        r3596[intArrayOf((n(3599) ?: return p(3602)), g(8, p(3606)))[(when (p(3608) % 3) { 0 -> 4; 1 -> 6; else -> throw Boom("x3613") }) % 2] % 3] += n(3614)!!
        t(r3596[0] + r3596[1] * 2 + r3596[2] * 3)
    } catch (e: Boom) { t(e.message) } finally { t("f3595") }
    l3615@ for (i3615 in 2 downTo 1) {
        val a3619 = (n(3621) ?: f3(i3615, p(3624), i3615))
        if (c(3626)) {
            if (c(3627)) {
                val r3628 = IntArray(3)
                r3628[(f3(i3615, a3619, p(3633)) + Pair(i3615, i3615).second * 2) % 97 % 3] += early(a3619) { x3637 -> f2(x3637, i3615) }
                t(r3628[0] + r3628[1] * 2 + r3628[2] * 3)
                var b3640 = f2((n(3643) ?: continue@l3615), (2 + p(3649) * 2) % 97)
                var b3650 = (try { (if (c(3652)) b3640 else i3615) } catch (e: Boom) { t(e.message); early(5) { x3655 -> f2(x3655, p(3657)) } })
            } else {
                t(run { if (c(3659)) return@run 9; p(3661) })
            }
            l3662@ for (i3662 in 0..f2(p(3664), a3619) % 3) {
                t(f2(i3615, 2))
                val a3670 = n(3672).let { if (it == null) continue@l3662; it + p(3676) }
            }
            require(c(3677) || c(3678))
        } else {
            require(c(3678) || c(3679))
        }
        val o3679 = box(3679)
        o3679.v = n(3680)!!
        o3679.w[g((n(3683) ?: break@l3615), (n(3688) ?: continue@l3615)) % 3] += "${i3615}-${a3619}".length.toLong()
        t(o3679.v); t(o3679.w[0] + o3679.w[1] + o3679.w[2])
    }
    return 40
}
suspend fun f41(): Int {
    check(c(3695) || c(3696))
    val o3696 = box(3696)
    o3696.v += (n(3698) ?: return 3)
    o3696.w[f3(p(3703), p(3704), p(3705)) % 3] += (try { 8 } catch (e: Boom) { t(e.message); p(3708) }).toLong()
    t(o3696.v); t(o3696.w[0] + o3696.w[1] + o3696.w[2])
    intArrayOf(4, 5).forEach { i3709 ->
        check(c(3710) || c(3711))
        l3711@ for (i3711 in listOf(1, 2)) {
            val r3715 = IntArray(3)
            r3715[intArrayOf((n(3718) ?: break@l3711), f2(i3709, p(3724)))[n(3725)!! % 2] % 3] = Pair(i3711, 8).second
            t(r3715[0] + r3715[1] * 2 + r3715[2] * 3)
            try {
                var b3730 = (if (c(3731)) p(3732) else 9)
            } catch (e: Boom) { t(e.message) }
        }
        l3734@ for (i3734 in 0 until 2) {
            try {
                val r3739 = IntArray(3)
                r3739[(try { i3734 } catch (e: Boom) { t(e.message); p(3742) }) % 3] = n(3744).let { if (it == null) throw Boom("x3747"); it + i3734 }
                t(r3739[0] + r3739[1] * 2 + r3739[2] * 3)
                val a3749 = run { if (c(3750)) return@run (try { i3709 } catch (e: Boom) { t(e.message); i3709 }); (if (c(3754)) i3734 else p(3756)) }
            } catch (e: Boom) { t(e.message) }
            if (c(3757)) {
                val a3758 = (n(3760) ?: throw Boom("x3763"))
                val a3765 = f2((if (c(3767)) a3758 else continue@l3734), (try { i3709 } catch (e: Boom) { t(e.message); i3709 }))
                t(box(3776).put((p(3778) + a3758 * 2) % 97, f3(i3734, a3765, p(3783))).v)
            } else {
                t("${n(3786)!!}-${n(3787)!!}".length)
            }
        }
    }
    l3788@ for (i3788 in 0 until 3) {
        t((if (c(3795)) (if (c(3796) && 0 > (n(3798) ?: continue@l3788)) i3788 else p(3803)) else (if (c(3804)) 6 else 8)))
        l3807@ for (i3807 in intArrayOf(3, 4)) {
            var b3811 = V(box(3813).put(p(3814), p(3815)).v).plus2(V(p(3817)).plus2(i3807, 1), (try { i3788 } catch (e: Boom) { t(e.message); i3788 }))
            var i3823 = 0
            l3823@ while (i3823++ < 2) {
                var b3824 = n(3825)!!
            }
        }
    }
    pause()
    return 41
}
suspend fun f42(): Int {
    l3826@ for (i3826 in 1..2) {
        var b3832 = (if (c(3833)) 5 else p(3835))
    }
    require(c(3836) || c(3837))
    val a3837 = chk(c(3838), p(3839)) { "m3838" }
    times(2) { i3840 ->
        intArrayOf(4, 5).forEach { i3841 ->
            val a3842 = listOf(chk(c(3844), i3841) { "m3844" }, g(1, 0)).last()
            val a3849 = g((n(3852) ?: a3842), g(p(3855), i3841))
            if (c(3857)) {
                val a3858 = listOf(i3841, a3849).last()
                check(c(3862) || c(3863))
            } else {
                var b3863 = V((if (c(3865) && p(3866) > (n(3867) ?: return p(3869))) p(3871) else 7)).plus2((8 + a3849 * 2) % 97, (when (8 % 3) { 0 -> i3840; 1 -> a3842; else -> return i3840 }))
            }
        }
    }
    return 42
}
val f43: suspend () -> Int = f43@{
    if (c(3883)) {
        val r3884 = IntArray(3)
        r3884[s(3885) % 3] += (sn(3888) ?: (sn(3891) ?: return@f43 9))
        t(r3884[0] + r3884[1] * 2 + r3884[2] * 3)
        var b3895 = n(3896)!!
    } else {
        val r3897 = IntArray(3)
        r3897[box(3898).sput(p(3899)).v % 3] += (when (p(3901) % 3) { 0 -> 5; 1 -> p(3903); else -> return@f43 9 })
        t(r3897[0] + r3897[1] * 2 + r3897[2] * 3)
    }
    intArrayOf(4, 5).forEach { i3907 ->
        var b3908 = f2(V(p(3911)).plus2(i3907, i3907), (n(3915) ?: return@f43 p(3916)))
        t(f2(f3(b3908, p(3923), p(3924)), early(p(3926)) { x3925 -> f2(x3925, 1) }))
        val a3928 = g(n(3931).let { if (it == null) throw Boom("x3934"); it + p(3935) }.toLong(), (if (c(3936) && b3908 > (n(3938) ?: return@f43 p(3940))) p(3942) else 6)).toInt()
    }
    l3944@ for (i3944 in 0 until 2) {
        if (c(3948)) {
            l3949@ for (i3949 in intArrayOf(3, 4)) {
                val r3957 = IntArray(3)
                r3957[early(i3949) { x3958 -> f2(x3958, i3949) } % 3] += (when (chk(c(3962), i3949) { "m3962" } % 3) { 0 -> f3(i3944, i3944, i3944); 1 -> V(6).plus2(0, 6); else -> throw Boom("x3974") })
                t(r3957[0] + r3957[1] * 2 + r3957[2] * 3)
            }
            var b3976 = "${listOf(5, i3944).last()}-${n(3981)!!}".length
        } else {
            repeat(3) { i3982 ->
                t((if (c(3984)) i3982 else break@l3944))
            }
        }
    }
    try {
        val o3990 = box(3990)
        o3990.v += n(3992).let { if (it == null) throw Boom("x3996"); it + 6 }
        o3990.w[run { if (c(3998)) return@run listOf(7, p(4001)).last(); chk(c(4002), 7) { "m4002" } } % 3] += run { if (c(4004)) return@run 9; p(4006) }.toLong()
        t(o3990.v); t(o3990.w[0] + o3990.w[1] + o3990.w[2])
        var b4007 = intArrayOf((6 + p(4011) * 2) % 97, (3 + p(4014) * 2) % 97)[(n(4016) ?: throw Boom("x4020")) % 2]
        require(c(4021) || c(4022)) { t(9); 1 }
    } catch (e: Boom) { t(e.message) } finally { t("f3989") }
    43
}
suspend fun f44(): Int {
    l4022@ for (i4022 in 0..s(4023) % 3) {
        l4024@ for (i4024 in 0 until 2) {
            var i4031 = 0
            l4031@ while (i4031++ < 2) {
                val o4032 = box(4032)
                o4032.v = (i4031 + i4022 * 2) % 97
                o4032.w[g(i4031, i4031) % 3] += (if (c(4039) && i4024 > (n(4041) ?: break@l4031)) i4031 else i4024).toLong()
                t(o4032.v); t(o4032.w[0] + o4032.w[1] + o4032.w[2])
            }
        }
        require(c(4047) || c(4048))
    }
    val o4048 = box(4048)
    o4048.v = (n(4050) ?: return 9)
    o4048.w[(when ("${p(4058)}-${p(4059)}".length % 3) { 0 -> f2(7, 4); 1 -> (try { p(4064) } catch (e: Boom) { t(e.message); p(4065) }); else -> return 4 }) % 3] += (try { (if (c(4071)) p(4072) else p(4073)) } catch (e: Boom) { t(e.message); Pair(1, p(4076)).second }).toLong()
    t(o4048.v); t(o4048.w[0] + o4048.w[1] + o4048.w[2])
    val o4077 = box(4077)
    o4077.v += "${(if (c(4079)) 7 else 5)}-${g(p(4083).toLong(), 6).toInt()}".length
    o4077.w[listOf(p(4086), 3).last() % 3] += n(4089).let { if (it == null) return 1; it + p(4094) }.toLong()
    t(o4077.v); t(o4077.w[0] + o4077.w[1] + o4077.w[2])
    l4095@ for (i4095 in 3 downTo 1) {
        val a4103 = V(5).plus2(p(4106), p(4107))
        t(early(3) { x4109 -> f2(x4109, i4095) })
        val a4112 = "${a4103}-${a4103}".length
    }
    return 44
}
suspend fun f45(): Int {
    val a4116 = s(4117)
    check(c(4118) || c(4119)) { t(9); 1 }
    val a4119 = f3((n(4122) ?: p(4124)), g(p(4126).toLong(), a4116).toInt(), g(2.toLong(), 8).toInt())
    t((try { g(9.toLong(), p(4135)).toInt() } catch (e: Boom) { t(e.message); (if (c(4136)) 9 else return p(4139)) }))
    return 45
}
suspend fun f46(): Int {
    val a4141 = run { if (c(4142)) return@run s2(3, 0); f2(2, 5) }
    l4149@ for (i4149 in 0..run { if (c(4150)) return@run 4; 8 } % 3) {
        var b4153 = g(s2(i4149, p(4157)).toLong(), (if (c(4158)) 2 else continue@l4149)).toInt()
        times(3) { i4163 ->
            if (c(4164)) {
                t(chk(c(4166), (n(4168) ?: return 9)) { "m4166" })
            } else {
                val a4172 = (try { early(i4149) { x4174 -> f2(x4174, i4149) } } catch (e: Boom) { t(e.message); Pair(p(4178), i4149).second })
            }
        }
    }
    var i4180 = 0
    l4180@ while (i4180++ < 2) {
        t("${"${p(4184)}-${9}".length}-${g(4.toLong(), 6).toInt()}".length)
        val o4189 = box(4189)
        o4189.v += early(s2(p(4192), 0)) { x4190 -> f2(x4190, g(i4180.toLong(), 5).toInt()) }
        o4189.w[(if (c(4197)) (n(4199) ?: p(4201)) else break@l4180) % 3] += early(g(a4141, s(4207))) { x4206 -> f2(x4206, Pair(a4141, i4180).second) }.toLong()
        t(o4189.v); t(o4189.w[0] + o4189.w[1] + o4189.w[2])
        intArrayOf(4, 5).forEach { i4212 ->
            check(c(4213) || c(4214)) { t(9); 1 }
        }
    }
    val a4214 = sn(4217).let { if (it == null) return a4141; it + 6 }
    return 46
}
val f47: suspend () -> Int = f47@{
    l4223@ for (i4223 in 3 downTo 1) {
        t((when (i4223 % 3) { 0 -> 5; 1 -> i4223; else -> break@l4223 }))
        require(c(4235) || c(4236))
    }
    try {
        val a4237 = box(4238).put((n(4240) ?: return@f47 p(4241)), g(8, p(4246))).v
    } catch (e: Boom) { t(e.message) } finally { t("f4236") }
    val r4247 = IntArray(3)
    r4247[V((if (c(4249)) 9 else return@f47 p(4252))).plus2((if (c(4254)) 4 else throw Boom("x4258")), (n(4260) ?: return@f47 0)) % 3] = (try { n(4265)!! } catch (e: Boom) { t(e.message); listOf(6, p(4268)).last() })
    t(r4247[0] + r4247[1] * 2 + r4247[2] * 3)
    if (c(4269)) {
        val a4270 = chk(c(4271), (p(4273) + 7 * 2) % 97) { "m4271" }
        try {
            l4276@ for (i4276 in 3 downTo 1) {
                t((try { (n(4281) ?: a4270) } catch (e: Boom) { t(e.message); (if (c(4283)) a4270 else p(4285)) }))
                t(f2((if (c(4288)) i4276 else a4270), run { if (c(4291)) return@run p(4292); p(4293) }))
                t(f2(p(4296), p(4297)))
            }
            val r4298 = IntArray(3)
            r4298[(if (c(4299) && (n(4301) ?: a4270) > (n(4303) ?: return@f47 a4270)) listOf(a4270, a4270).last() else (when (4 % 3) { 0 -> a4270; 1 -> p(4314); else -> return@f47 p(4316) })) % 3] = (7 + a4270 * 2) % 97
            t(r4298[0] + r4298[1] * 2 + r4298[2] * 3)
            val r4321 = IntArray(3)
            r4321[(when ((n(4324) ?: a4270) % 3) { 0 -> (when (p(4327) % 3) { 0 -> a4270; 1 -> 5; else -> return@f47 6 }); 1 -> n(4333)!!; else -> return@f47 4 }) % 3] += (if (c(4338) && (3 + p(4341) * 2) % 97 > (n(4342) ?: return@f47 5)) n(4348).let { if (it == null) return@f47 9; it + a4270 } else "${p(4354)}-${p(4355)}".length)
            t(r4321[0] + r4321[1] * 2 + r4321[2] * 3)
        } catch (e: Boom) { t(e.message) }
        l4356@ for (i4356 in 1..3) {
            try {
                val o4361 = box(4361)
                o4361.v += listOf(a4270, a4270).last()
                o4361.w[f3(9, a4270, i4356) % 3] += n(4369)!!.toLong()
                t(o4361.v); t(o4361.w[0] + o4361.w[1] + o4361.w[2])
                var b4370 = Pair(f2(i4356, p(4374)), (try { p(4376) } catch (e: Boom) { t(e.message); 8 })).second
                var b4378 = early(i4356) { x4379 -> f2(x4379, i4356) }
            } catch (e: Boom) { t(e.message) }
        }
    } else {
        try {
            val a4383 = ((0 + p(4387) * 2) % 97 + chk(c(4388), p(4389)) { "m4388" } * 2) % 97
            val r4390 = IntArray(3)
            r4390[(n(4392) ?: return@f47 p(4393)) % 3] = V(g(p(4398).toLong(), p(4399)).toInt()).plus2((n(4401) ?: a4383), (n(4404) ?: return@f47 5))
            t(r4390[0] + r4390[1] * 2 + r4390[2] * 3)
            val r4408 = IntArray(3)
            r4408[box(4409).put(g(1, p(4412)), n(4414).let { if (it == null) return@f47 a4383; it + 6 }).v % 3] = intArrayOf(p(4420), p(4421))[5 % 2]
            t(r4408[0] + r4408[1] * 2 + r4408[2] * 3)
        } catch (e: Boom) { t(e.message) }
    }
    47
}
suspend fun f48(): Int {
    l4423@ for (i4423 in 3 downTo 1) {
        val a4427 = (try { p(4429) } catch (e: Boom) { t(e.message); i4423 })
        l4431@ for (i4431 in listOf(1, 2)) {
            val o4435 = box(4435)
            o4435.v = f3(9, i4431, 4)
            o4435.w[(if (c(4440)) (if (c(4441) && a4427 > (n(4443) ?: return i4431)) i4431 else p(4448)) else Pair(p(4450), p(4451)).second) % 3] += (if (c(4452) && chk(c(4453), i4423) { "m4453" } > (n(4455) ?: throw Boom("x4458"))) V(i4423).plus2(a4427, 5) else (when (p(4465) % 3) { 0 -> i4423; 1 -> i4423; else -> throw Boom("x4470") })).toLong()
            t(o4435.v); t(o4435.w[0] + o4435.w[1] + o4435.w[2])
            t(listOf(p(4473), p(4474)).last())
            val o4475 = box(4475)
            o4475.v += (try { early(a4427) { x4477 -> f2(x4477, i4431) } } catch (e: Boom) { t(e.message); listOf(i4423, i4423).last() })
            o4475.w[f2(i4431, i4423) % 3] += early(n(4487)!!) { x4486 -> f2(x4486, chk(c(4488), i4423) { "m4488" }) }.toLong()
            t(o4475.v); t(o4475.w[0] + o4475.w[1] + o4475.w[2])
        }
        t(box(4491).put((if (c(4492)) p(4493) else p(4494)), (n(4496) ?: a4427)).v)
    }
    l4498@ for (i4498 in 2 downTo 1) {
        val o4506 = box(4506)
        o4506.v = (if (c(4507) && f3(p(4509), i4498, i4498) > (n(4512) ?: return i4498)) f3(p(4518), i4498, 1) else (n(4522) ?: p(4523)))
        o4506.w[chk(c(4524), listOf(5, i4498).last()) { "m4524" } % 3] += n(4529).let { if (it == null) return i4498; it + p(4533) }.toLong()
        t(o4506.v); t(o4506.w[0] + o4506.w[1] + o4506.w[2])
        t(f2(i4498, i4498))
        t(V(9).plus2(i4498, 6))
    }
    val o4543 = box(4543)
    o4543.v = box(4544).put(4, 1).v
    o4543.w[f2(1, p(4549)) % 3] += "${Pair(p(4552), p(4553)).second}-${f2(p(4555), 1)}".length.toLong()
    t(o4543.v); t(o4543.w[0] + o4543.w[1] + o4543.w[2])
    if (c(4557)) {
        val r4558 = IntArray(3)
        r4558[(n(4560) ?: p(4562)) % 3] += g(box(4564).sput(p(4565)).v, V(p(4567)).plus2(1, 0))
        t(r4558[0] + r4558[1] * 2 + r4558[2] * 3)
        if (c(4570)) {
            intArrayOf(4, 5).forEach { i4571 ->
                val a4572 = Pair(p(4574), i4571).second
                val o4576 = box(4576)
                o4576.v = Pair(a4572, 7).second
                o4576.w[intArrayOf(n(4581)!!, V(a4572).plus2(i4571, a4572))["${a4572}-${p(4588)}".length % 2] % 3] += (n(4590) ?: throw Boom("x4593")).toLong()
                t(o4576.v); t(o4576.w[0] + o4576.w[1] + o4576.w[2])
            }
        } else {
            if (c(4595)) {
                var b4596 = f2(run { if (c(4598)) return@run p(4599); 6 }, (when (8 % 3) { 0 -> p(4603); 1 -> p(4604); else -> return p(4605) }))
                t((when (p(4610) % 3) { 0 -> 1; 1 -> 0; else -> throw Boom("x4615") }))
                val a4616 = (when (8 % 3) { 0 -> p(4619); 1 -> p(4620); else -> return 9 })
            } else {
                val a4624 = g(listOf(p(4627), p(4628)).last(), s(4625))
            }
        }
        if (c(4629)) {
            if (c(4630)) {
                var b4631 = (8 + 8 * 2) % 97
            } else {
                require(c(4635) || c(4636))
            }
        } else {
            l4636@ for (i4636 in 0 until 3) {
                t((if (c(4642) && 6 > (n(4644) ?: continue@l4636)) i4636 else i4636))
            }
        }
    } else {
        val a4650 = early(n(4652)!!) { x4651 -> f2(x4651, g(7, s(4653))) }
    }
    return 48
}
suspend fun f49(): Int {
    val a4655 = box(4656).sput(4).v
    val a4658 = s2(1, a4655)
    val a4662 = chk(c(4663), 4) { "m4663" }
    if (c(4665)) {
        t(f2(s(4668), (if (c(4669)) 1 else a4655)))
        l4672@ for (i4672 in 0..run { if (c(4673)) return@run p(4674); 8 } % 3) {
            val a4676 = s(4677)
            require(c(4678) || c(4679))
            var b4679 = box(4680).put(Pair(p(4682), 5).second, n(4684)!!).v
        }
    } else {
        check(c(4685) || c(4686)) { t(9); 1 }
    }
    return 49
}
suspend fun f50(): Int {
    t(run { if (c(4687)) return@run p(4688); p(4689) })
    require(c(4690) || c(4691)) { t(9); 1 }
    l4691@ for (i4691 in 0..(n(4693) ?: return p(4696)) % 3) {
        t(f3((if (c(4700)) i4691 else return p(4702)), run { if (c(4705)) return@run i4691; 8 }, (if (c(4708)) p(4709) else 9)))
        if (c(4711)) {
            if (c(4712)) {
                val r4713 = IntArray(3)
                r4713[f3((p(4716) + p(4717) * 2) % 97, g(i4691.toLong(), i4691).toInt(), f2(i4691, 2)) % 3] = f2(box(4725).put(0, p(4727)).v, run { if (c(4728)) return@run 1; p(4730) })
                t(r4713[0] + r4713[1] * 2 + r4713[2] * 3)
                t(n(4733).let { if (it == null) return i4691; it + i4691 })
                t(chk(c(4739), (if (c(4740) && p(4741) > (n(4742) ?: break@l4691)) p(4746) else 0)) { "m4739" })
            } else {
                val a4748 = n(4750).let { if (it == null) continue@l4691; it + p(4754) }
            }
        } else {
            t(V(i4691).plus2(p(4758), p(4759)))
        }
        t((if (c(4761)) i4691 else return i4691))
    }
    var b4766 = s2((if (c(4768) && p(4769) > (n(4770) ?: throw Boom("x4774"))) p(4775) else 0), n(4777)!!)
    return 50
}
val f51: suspend () -> Int = f51@{
    require(c(4778) || c(4779)) { t(9); 1 }
    l4779@ for (i4779 in 0..intArrayOf(0, 8)[8 % 2] % 3) {
        l4784@ for (i4784 in 0..intArrayOf(p(4786), p(4787))[i4779 % 2] % 3) {
            var b4789 = s(4790)
        }
    }
    val a4791 = "${chk(c(4793), p(4794)) { "m4793" }}-${(n(4796) ?: return@f51 8)}".length
    t(run { if (c(4802)) return@run a4791; 2 })
    51
}
suspend fun f52(): Int {
    val a4805 = listOf(8, 2).last()
    l4809@ for (i4809 in listOf(1, 2)) {
        l4814@ for (i4814 in 3 downTo 1) {
            t(V(s2(5, p(4823))).plus2(n(4824)!!, run { if (c(4825)) return@run a4805; p(4827) }))
            val r4828 = IntArray(3)
            r4828[(if (c(4829)) (try { i4814 } catch (e: Boom) { t(e.message); 0 }) else early(5) { x4833 -> f2(x4833, 1) }) % 3] = s2(sn(4839).let { if (it == null) return p(4840); it + i4814 }, s2(p(4845), a4805))
            t(r4828[0] + r4828[1] * 2 + r4828[2] * 3)
            val r4847 = IntArray(3)
            r4847[s2(i4809, i4814) % 3] += g(7.toLong(), 2).toInt()
            t(r4847[0] + r4847[1] * 2 + r4847[2] * 3)
        }
        var b4854 = (if (c(4855)) p(4856) else return i4809)
        t(early((if (c(4862)) i4809 else p(4864))) { x4861 -> f2(x4861, (try { b4854 } catch (e: Boom) { t(e.message); p(4867) })) })
    }
    repeat(2) { i4868 ->
        try {
            t(listOf(s(4872), (sn(4875) ?: return a4805)).last())
            t(V((n(4882) ?: return i4868)).plus2(intArrayOf(a4805, 9)[a4805 % 2], s2(1, i4868)))
        } catch (e: Boom) { t(e.message) }
        val o4894 = box(4894)
        o4894.v = (n(4896) ?: return p(4901))
        o4894.w[s2(listOf(7, a4805).last(), g(a4805, 2)) % 3] += f2(f2(1, a4805), g(p(4914), 4)).toLong()
        t(o4894.v); t(o4894.w[0] + o4894.w[1] + o4894.w[2])
    }
    check(c(4916) || c(4917)) { t(9); 1 }
    return 52
}
suspend fun f53(): Int {
    t(early((n(4920) ?: p(4921))) { x4918 -> f2(x4918, V(p(4923)).plus2(p(4924), p(4925))) })
    var b4926 = (n(4928) ?: throw Boom("x4931"))
    val a4933 = (if (c(4934)) Pair(b4926, b4926).second else intArrayOf(4, 3)[4 % 2])
    repeat(2) { i4942 ->
        l4943@ for (i4943 in 1..3) {
            var b4947 = box(4948).put(i4943, b4926).v
        }
        try {
            if (c(4952)) {
                check(c(4953) || c(4954)) { t(9); 1 }
            } else {
                var b4954 = (if (c(4955)) p(4956) else return b4926)
            }
        } catch (e: Boom) { t(e.message) }
        l4960@ for (i4960 in listOf(1, 2)) {
            val a4964 = g(run { if (c(4966)) return@run p(4967); p(4968) }, (5 + b4926 * 2) % 97)
        }
    }
    pause()
    return 53
}
suspend fun f54(): Int {
    l4972@ for (i4972 in 3 downTo 1) {
        val a4976 = (when (Pair(i4972, 2).second % 3) { 0 -> g(7.toLong(), 9).toInt(); 1 -> n(4984)!!; else -> break@l4972 })
        val r4989 = IntArray(3)
        r4989["${(when (i4972 % 3) { 0 -> 2; 1 -> p(4994); else -> throw Boom("x4997") })}-${Pair(p(4999), i4972).second}".length % 3] += (if (c(5001) && i4972 > (n(5003) ?: return i4972)) i4972 else p(5008))
        t(r4989[0] + r4989[1] * 2 + r4989[2] * 3)
    }
    require(c(5009) || c(5010)) { t(9); 1 }
    var b5010 = n(5012).let { if (it == null) return p(5015); it + 5 }
    times(3) { i5018 ->
        if (c(5019)) {
            times(3) { i5020 ->
                val a5021 = Pair(g(i5020, 2), f3(b5010, b5010++, 2)).second
            }
            var i5028 = 0
            l5028@ while (i5028++ < 3) {
                val r5029 = IntArray(3)
                r5029[g(i5028.toLong(), b5010).toInt() % 3] = (if (c(5033)) i5028 else b5010)
                t(r5029[0] + r5029[1] * 2 + r5029[2] * 3)
                val a5036 = (if (c(5037)) i5028 else b5010)
                t((f2(b5010, run { b5010 = a5036; b5010 + 1 }) + (if (c(5044) && p(5045) > (n(5046) ?: continue@l5028)) 6 else 5) * 2) % 97)
            }
            var i5052 = 0
            l5052@ while (i5052++ < 3) {
                require(c(5053) || c(5054))
                b5010 = (n(5056) ?: (n(5058) ?: break@l5052))
            }
        } else {
            var b5062 = (n(5064) ?: (n(5066) ?: return p(5068)))
        }
    }
    return 54
}
val f55: suspend () -> Int = f55@{
    try {
        require(c(5071) || c(5072))
        t(listOf(early(8) { x5074 -> f2(x5074, 3) }, (if (c(5077)) 4 else return@f55 p(5080))).last())
    } catch (e: Boom) { t(e.message) }
    var b5082 = g(f2(4, p(5086)), box(5087).put(1, p(5089)).v)
    require(c(5090) || c(5091)) { t(9); 1 }
    val r5091 = IntArray(3)
    r5091[intArrayOf(f2(7, b5082), g(b5082, b5082))[box(5099).sput(p(5100)).v % 2] % 3] += (n(5102) ?: (when (b5082 % 3) { 0 -> 6; 1 -> b5082; else -> return@f55 p(5108) }))
    t(r5091[0] + r5091[1] * 2 + r5091[2] * 3)
    55
}
suspend fun f56(): Int {
    l5111@ for (i5111 in 1..3) {
        t(intArrayOf(p(5117), 4)[p(5119) % 2])
        try {
            val a5121 = g(listOf(i5111, 7).last().toLong(), box(5126).put(p(5127), i5111).v).toInt()
            t((if (c(5130)) a5121 else return a5121))
        } catch (e: Boom) { t(e.message) } finally { t("f5120") }
    }
    val r5135 = IntArray(3)
    r5135[early(2) { x5136 -> f2(x5136, 9) } % 3] += (if (c(5139)) p(5140) else return p(5142))
    t(r5135[0] + r5135[1] * 2 + r5135[2] * 3)
    l5144@ for (i5144 in 0..chk(c(5145), 2) { "m5145" } % 3) {
        var b5147 = (try { p(5149) } catch (e: Boom) { t(e.message); 9 })
    }
    var b5151 = n(5153).let { if (it == null) return 6; it + 4 }
    return 56
}
suspend fun f57(): Int {
    val a5160 = (if (c(5161)) 5 else p(5163))
    val a5164 = g(a5160.toLong(), 5).toInt()
    t(f3(V(p(5171)).plus2(p(5172), 0), (when (1 % 3) { 0 -> 3; 1 -> p(5177); else -> throw Boom("x5180") }), s2(a5164, p(5183))))
    if (c(5184)) {
        try {
            if (c(5186)) {
                val r5187 = IntArray(3)
                r5187[n(5188)!! % 3] += f3(a5160, 2, a5164)
                t(r5187[0] + r5187[1] * 2 + r5187[2] * 3)
                require(c(5193) || c(5194))
            } else {
                val r5194 = IntArray(3)
                r5194[(sn(5197) ?: n(5199).let { if (it == null) return p(5201); it + 9 }) % 3] += (n(5206) ?: throw Boom("x5210"))
                t(r5194[0] + r5194[1] * 2 + r5194[2] * 3)
            }
            t((sn(5215) ?: f2(a5160, a5160)))
        } catch (e: Boom) { t(e.message) } finally { t("f5185") }
    } else {
        val a5219 = listOf(a5164, p(5222)).last()
    }
    return 57
}
suspend fun f58(): Int {
    l5223@ for (i5223 in 0 until 2) {
        val a5227 = chk(c(5228), g(p(5230), s(5229))) { "m5228" }
        if (c(5231)) {
            l5232@ for (i5232 in intArrayOf(3, 4)) {
                val o5236 = box(5236)
                o5236.v += g((try { i5223 } catch (e: Boom) { t(e.message); p(5240) }).toLong(), (i5223 + a5227 * 2) % 97).toInt()
                o5236.w[intArrayOf((sn(5247) ?: return 8), n(5252).let { if (it == null) continue@l5232; it + p(5257) })[(n(5259) ?: return 1) % 2] % 3] += early(V(i5223).plus2(i5232, i5223)) { x5264 -> f2(x5264, (try { i5223 } catch (e: Boom) { t(e.message); p(5271) })) }.toLong()
                t(o5236.v); t(o5236.w[0] + o5236.w[1] + o5236.w[2])
                val a5272 = n(5274).let { if (it == null) return i5223; it + a5227 }
                var b5280 = s(5281)
            }
            if (c(5282)) {
                var b5283 = Pair(p(5285), p(5286)).second
            } else {
                t(s2(7, p(5290)))
            }
            var b5291 = n(5293).let { if (it == null) break@l5223; it + a5227 }
        } else {
            intArrayOf(4, 5).forEach { i5299 ->
                val a5300 = V(p(5302)).plus2(6, i5299)
            }
        }
        val o5305 = box(5305)
        o5305.v = s2(a5227, a5227)
        o5305.w[(if (c(5309) && g(3, a5227) > (n(5313) ?: return i5223)) box(5319).put(p(5320), i5223).v else chk(c(5322), p(5323)) { "m5322" }) % 3] += s2(listOf(p(5326), i5223).last(), box(5328).put(a5227, p(5330)).v).toLong()
        t(o5305.v); t(o5305.w[0] + o5305.w[1] + o5305.w[2])
    }
    val r5331 = IntArray(3)
    r5331[f3(box(5333).sput(1).v, listOf(p(5336), 0).last(), chk(c(5338), 8) { "m5338" }) % 3] += f3(n(5342).let { if (it == null) return 2; it + p(5347) }, f2(3, p(5350)), (n(5352) ?: p(5354)))
    t(r5331[0] + r5331[1] * 2 + r5331[2] * 3)
    times(2) { i5355 ->
        l5356@ for (i5356 in 0..box(5357).put(i5355, i5355).v % 3) {
            val o5360 = box(5360)
            o5360.v = V((when (i5355 % 3) { 0 -> p(5364); 1 -> i5356; else -> return i5355 })).plus2(g(i5356, i5356), Pair(i5355, i5356).second)
            o5360.w[f2(i5355, i5356) % 3] += f2(1, 0).toLong()
            t(o5360.v); t(o5360.w[0] + o5360.w[1] + o5360.w[2])
            if (c(5381)) {
                val a5382 = (if (c(5383)) (when (p(5385) % 3) { 0 -> i5356; 1 -> p(5387); else -> return p(5389) }) else return p(5391))
                val o5395 = box(5395)
                o5395.v = (if (c(5396)) Pair(p(5398), p(5399)).second else continue@l5356)
                o5395.w[g(i5356.toLong(), i5355).toInt() % 3] += V(p(5408)).plus2(a5382, i5356).toLong()
                t(o5395.v); t(o5395.w[0] + o5395.w[1] + o5395.w[2])
            } else {
                t(n(5412)!!)
            }
            check(c(5413) || c(5414)) { t(9); 1 }
        }
    }
    t(chk(c(5415), 9) { "m5415" })
    return 58
}
val f59: suspend () -> Int = f59@{
    val o5417 = box(5417)
    o5417.v = (n(5419) ?: return@f59 p(5420))
    o5417.w[f3(p(5425), 3, p(5427)) % 3] += f3((try { p(5430) } catch (e: Boom) { t(e.message); p(5431) }), chk(c(5432), 2) { "m5432" }, intArrayOf(3, 6)[7 % 2]).toLong()
    t(o5417.v); t(o5417.w[0] + o5417.w[1] + o5417.w[2])
    l5438@ for (i5438 in 0 until 2) {
        try {
            l5445@ for (i5445 in 1..2) {
                require(c(5451) || c(5452))
                var b5452 = box(5453).put(p(5454), 1).v
            }
        } catch (e: Boom) { t(e.message) } finally { t("f5444") }
    }
    require(c(5456) || c(5457)) { t(9); 1 }
    val o5457 = box(5457)
    o5457.v += (when ("${9}-${7}".length % 3) { 0 -> "${0}-${9}".length; 1 -> box(5465).put(p(5466), 7).v; else -> return@f59 p(5471) })
    o5457.w[(when (n(5473)!! % 3) { 0 -> g(1, 4); 1 -> early(4) { x5477 -> f2(x5477, p(5479)) }; else -> return@f59 p(5481) }) % 3] += listOf((try { p(5486) } catch (e: Boom) { t(e.message); p(5487) }), g(p(5489), 5)).last().toLong()
    t(o5457.v); t(o5457.w[0] + o5457.w[1] + o5457.w[2])
    59
}
suspend fun f60(): Int {
    if (c(5491)) {
        l5492@ for (i5492 in intArrayOf(3, 4)) {
            require(c(5497) || c(5498)) { t(9); 1 }
            if (c(5498)) {
                t(V((if (c(5501) && 4 > (n(5503) ?: break@l5492)) 9 else p(5508))).plus2(chk(c(5509), 9) { "m5509" }, (if (c(5511)) p(5512) else i5492)))
            } else {
                val a5514 = (n(5516) ?: return p(5517))
            }
            t(f3(p(5523), p(5524), 0))
        }
    } else {
        val a5526 = chk(c(5527), p(5528)) { "m5527" }
    }
    if (c(5529)) {
        val r5530 = IntArray(3)
        r5530[run { if (c(5531)) return@run (sn(5534) ?: throw Boom("x5537")); g(p(5539).toLong(), p(5540)).toInt() } % 3] = f3(0, p(5543), 5)
        t(r5530[0] + r5530[1] * 2 + r5530[2] * 3)
        var b5545 = box(5546).put(4, 8).v
        l5549@ for (i5549 in listOf(1, 2)) {
            l5552@ for (i5552 in 2 downTo 1) {
                val a5556 = box(5557).put((when (3 % 3) { 0 -> i5549; 1 -> i5549; else -> continue@l5549 }), g(b5545, 3)).v
                t((n(5570) ?: break@l5549))
            }
            var b5574 = g((if (c(5576)) p(5577) else b5545).toLong(), V(4).plus2(p(5581), 2)).toInt()
            var i5583 = 0
            l5583@ while (i5583++ < 2) {
                t(s2((try { b5545 } catch (e: Boom) { t(e.message); b5545 }), s(5589)))
            }
        }
    } else {
        l5590@ for (i5590 in 3 downTo 1) {
            var i5593 = 0
            l5593@ while (i5593++ < 2) {
                t((if (c(5595)) chk(c(5596), p(5597)) { "m5596" } else continue@l5593))
            }
        }
    }
    t((n(5604) ?: return p(5609)))
    l5610@ for (i5610 in intArrayOf(3, 4)) {
        val a5614 = (n(5616) ?: i5610)
    }
    return 60
}
suspend fun f61(): Int {
    val r5618 = IntArray(3)
    r5618["${f3(p(5621), 8, 5)}-${(when (0 % 3) { 0 -> 3; 1 -> 7; else -> return p(5629) })}".length % 3] = box(5631).sput(s(5632)).v
    t(r5618[0] + r5618[1] * 2 + r5618[2] * 3)
    require(c(5633) || c(5634))
    l5634@ for (i5634 in listOf(1, 2)) {
        require(c(5637) || c(5638)) { t(9); 1 }
        var b5638 = (n(5640) ?: break@l5634)
    }
    t((when (run { if (c(5647)) return@run p(5648); p(5649) } % 3) { 0 -> box(5650).put(8, p(5652)).v; 1 -> n(5654).let { if (it == null) return p(5656); it + p(5659) }; else -> return p(5663) }))
    return 61
}
suspend fun f62(): Int {
    t((n(5666) ?: p(5668)))
    var b5669 = (if (c(5670) && V(p(5672)).plus2(9, 5) > (n(5675) ?: throw Boom("x5679"))) n(5682).let { if (it == null) return p(5684); it + 2 } else (if (c(5688)) p(5689) else 9))
    val o5691 = box(5691)
    o5691.v += f3(b5669, b5669++, f2(b5669, run { b5669 = b5669; b5669 + 1 }))
    o5691.w[(when ("${p(5697)}-${p(5698)}".length % 3) { 0 -> f3(b5669, b5669++, 9); 1 -> (7 + 9 * 2) % 97; else -> return b5669 }) % 3] += s2(f3(b5669, p(5711), 3), (if (c(5713) && p(5714) > (n(5715) ?: return b5669)) 5 else b5669)).toLong()
    t(o5691.v); t(o5691.w[0] + o5691.w[1] + o5691.w[2])
    l5722@ for (i5722 in 1..3) {
        var b5729 = n(5731).let { if (it == null) return b5669; it + p(5736) }
        l5737@ for (i5737 in 3 downTo 1) {
            repeat(2) { i5741 ->
                val r5742 = IntArray(3)
                r5742[n(5743)!! % 3] += (if (c(5744) && f3(p(5746), p(5747), b5729) > (n(5749) ?: throw Boom("x5752"))) f3(b5729, b5729++, p(5755)) else V(b5729).plus2(b5669, p(5759)))
                t(r5742[0] + r5742[1] * 2 + r5742[2] * 3)
                val o5760 = box(5760)
                o5760.v = g((if (c(5762)) p(5763) else continue@l5722).toLong(), (if (c(5767)) p(5768) else i5737)).toInt()
                o5760.w[box(5770).put(p(5771), 6).v % 3] += (n(5774) ?: return p(5778)).toLong()
                t(o5760.v); t(o5760.w[0] + o5760.w[1] + o5760.w[2])
                val a5779 = intArrayOf(i5737, b5669)[p(5783) % 2]
            }
        }
    }
    return 62
}
val f63: suspend () -> Int = f63@{
    l5784@ for (i5784 in 2 downTo 1) {
        val a5788 = chk(c(5789), Pair(i5784, p(5792)).second) { "m5789" }
    }
    var b5793 = V((if (c(5795)) p(5796) else return@f63 p(5798))).plus2(s(5800), (if (c(5801)) p(5802) else throw Boom("x5805")))
    l5806@ for (i5806 in 0 until 2) {
        if (c(5813)) {
            try {
                b5793 += (if (c(5816) && chk(c(5817), p(5818)) { "m5817" } > (n(5819) ?: return@f63 0)) intArrayOf(p(5825), b5793)[b5793 % 2] else V(8).plus2(p(5830), b5793))
            } catch (e: Boom) { t(e.message) }
        } else {
            l5832@ for (i5832 in 1..2) {
                val a5836 = V(chk(c(5838), i5832) { "m5838" }).plus2(f2(b5793, run { b5793 = p(5841); b5793 + 1 }), g(i5806, b5793))
                val a5845 = (n(5847) ?: 3)
            }
        }
        l5849@ for (i5849 in intArrayOf(3, 4)) {
            val a5853 = (n(5855) ?: return@f63 p(5856))
        }
        l5859@ for (i5859 in listOf(1, 2)) {
            var b5863 = (n(5865) ?: i5859)
            val a5867 = g(b5863.toLong(), i5806).toInt()
        }
    }
    val a5871 = f2(b5793, run { b5793 = chk(c(5873), p(5874)) { "m5873" }; b5793 + 1 })
    63
}
suspend fun f64(): Int {
    t(n(5877).let { if (it == null) return p(5880); it + 2 })
    val r5884 = IntArray(3)
    r5884[(n(5886) ?: return p(5888)) % 3] = (sn(5894).let { if (it == null) return p(5896); it + 1 } + (p(5900) + p(5901) * 2) % 97 * 2) % 97
    t(r5884[0] + r5884[1] * 2 + r5884[2] * 3)
    l5902@ for (i5902 in intArrayOf(3, 4)) {
        l5909@ for (i5909 in 1..3) {
            val r5915 = IntArray(3)
            r5915[chk(c(5916), f2(p(5918), i5902)) { "m5916" } % 3] += "${f3(i5909, p(5923), p(5924))}-${early(p(5926)) { x5925 -> f2(x5925, i5902) }}".length
            t(r5915[0] + r5915[1] * 2 + r5915[2] * 3)
        }
    }
    try {
        var b5929 = Pair(p(5931), p(5932)).second
        val a5933 = g(3, 7)
    } catch (e: Boom) { t(e.message) } finally { t("f5928") }
    return 64
}
suspend fun f65(): Int {
    l5937@ for (i5937 in 0..Pair(p(5939), 1).second % 3) {
        if (c(5941)) {
            repeat(2) { i5942 ->
                t((when (run { if (c(5945)) return@run i5937; i5937 } % 3) { 0 -> (if (c(5948)) 6 else i5942); 1 -> f3(i5942, i5937, i5942); else -> return p(5955) }))
                val a5959 = f2(i5937, p(5962))
                t(f2(a5959, 4))
            }
            try {
                val o5968 = box(5968)
                o5968.v = listOf(p(5970), i5937).last()
                o5968.w[(if (c(5972) && i5937 > (n(5974) ?: throw Boom("x5977"))) i5937 else 1) % 3] += n(5980)!!.toLong()
                t(o5968.v); t(o5968.w[0] + o5968.w[1] + o5968.w[2])
            } catch (e: Boom) { t(e.message) }
        } else {
            var b5981 = (try { i5937 } catch (e: Boom) { t(e.message); p(5984) })
        }
        if (c(5985)) {
            val r5986 = IntArray(3)
            r5986[run { if (c(5987)) return@run Pair(4, p(5990)).second; chk(c(5991), p(5992)) { "m5991" } } % 3] += V(5).plus2(7, p(5996))
            t(r5986[0] + r5986[1] * 2 + r5986[2] * 3)
        } else {
            intArrayOf(4, 5).forEach { i5997 ->
                val a5998 = (if (c(5999)) (if (c(6000) && p(6001) > (n(6002) ?: continue@l5937)) i5937 else p(6007)) else f2(0, i5937))
            }
        }
    }
    l6011@ for (i6011 in 0 until 3) {
        val a6015 = "${g(i6011.toLong(), p(6019)).toInt()}-${(n(6021) ?: break@l6011)}".length
        l6025@ for (i6025 in listOf(1, 2)) {
            val a6029 = (n(6031) ?: i6011)
            var b6033 = (try { a6015 } catch (e: Boom) { t(e.message); a6029 })
        }
        val a6037 = ((if (c(6039)) i6011 else p(6041)) + chk(c(6042), 4) { "m6042" } * 2) % 97
    }
    t((if (c(6045) && early(8) { x6046 -> f2(x6046, p(6048)) } > (n(6049) ?: throw Boom("x6052"))) (n(6055) ?: p(6056)) else (if (c(6057) && 5 > (n(6059) ?: return 1)) p(6063) else p(6064))))
    l6065@ for (i6065 in 2 downTo 1) {
        if (c(6069)) {
            t((n(6072) ?: return p(6073)))
            if (c(6076)) {
                val a6077 = (n(6079) ?: (if (c(6080)) p(6081) else return p(6083)))
                val a6085 = Pair((if (c(6087)) 5 else return p(6089)), chk(c(6092), 1) { "m6092" }).second
                val r6094 = IntArray(3)
                r6094[(if (c(6095)) a6085 else p(6097)) % 3] = (a6077 + 3 * 2) % 97
                t(r6094[0] + r6094[1] * 2 + r6094[2] * 3)
            } else {
                var b6101 = (n(6103) ?: continue@l6065)
            }
        } else {
            val o6107 = box(6107)
            o6107.v = listOf(listOf(p(6110), 2).last(), f3(p(6113), 5, p(6115))).last()
            o6107.w[(n(6117) ?: return i6065) % 3] += (n(6123) ?: return i6065).toLong()
            t(o6107.v); t(o6107.w[0] + o6107.w[1] + o6107.w[2])
        }
        check(c(6127) || c(6128)) { t(9); 1 }
        l6128@ for (i6128 in listOf(1, 2)) {
            val r6132 = IntArray(3)
            r6132[f2(g(4.toLong(), p(6136)).toInt(), run { if (c(6137)) return@run 9; i6065 }) % 3] = (when ((if (c(6141)) p(6142) else i6128) % 3) { 0 -> f2(1, i6128); 1 -> (n(6148) ?: p(6149)); else -> break@l6128 })
            t(r6132[0] + r6132[1] * 2 + r6132[2] * 3)
            t((n(6156) ?: continue@l6128))
        }
    }
    pause()
    return 65
}
suspend fun f66(): Int {
    val a6161 = box(6162).sput(p(6163)).v
    val r6164 = IntArray(3)
    r6164[(try { 1 } catch (e: Boom) { t(e.message); 8 }) % 3] += (try { "${a6161}-${a6161}".length } catch (e: Boom) { t(e.message); (if (c(6172)) p(6173) else throw Boom("x6176")) })
    t(r6164[0] + r6164[1] * 2 + r6164[2] * 3)
    t(s2(a6161, a6161))
    val o6181 = box(6181)
    o6181.v = n(6182)!!
    o6181.w[g(listOf(5, a6161).last().toLong(), s2(a6161, 4)).toInt() % 3] += s2(p(6191), 4).toLong()
    t(o6181.v); t(o6181.w[0] + o6181.w[1] + o6181.w[2])
    return 66
}
val f67: suspend () -> Int = f67@{
    l6193@ for (i6193 in 0 until 2) {
        check(c(6197) || c(6198))
        var i6198 = 0
        l6198@ while (i6198++ < 2) {
            val o6199 = box(6199)
            o6199.v += g(i6193, s(6200))
            o6199.w[(n(6203) ?: early(p(6206)) { x6205 -> f2(x6205, 1) }) % 3] += g(p(6209), s(6208)).toLong()
            t(o6199.v); t(o6199.w[0] + o6199.w[1] + o6199.w[2])
            if (c(6210)) {
                val o6211 = box(6211)
                o6211.v += Pair((n(6214) ?: continue@l6198), (if (c(6219)) i6198 else i6193)).second
                o6211.w[n(6222)!! % 3] += g((if (c(6224)) p(6225) else break@l6198), (i6193 + p(6231) * 2) % 97).toLong()
                t(o6211.v); t(o6211.w[0] + o6211.w[1] + o6211.w[2])
                val a6232 = run { if (c(6233)) return@run 4; p(6235) }
                require(c(6236) || c(6237))
            } else {
                t(run { if (c(6238)) return@run i6193; 5 })
            }
            var i6241 = 0
            l6241@ while (i6241++ < 3) {
                val r6242 = IntArray(3)
                r6242[V(i6241).plus2(9, i6198) % 3] = (n(6248) ?: n(6250).let { if (it == null) return@f67 p(6252); it + i6241 })
                t(r6242[0] + r6242[1] * 2 + r6242[2] * 3)
                var b6255 = n(6257).let { if (it == null) break@l6193; it + i6198 }
                t((if (c(6263)) 4 else 0))
            }
        }
    }
    l6266@ for (i6266 in 0..(if (c(6267)) p(6268) else throw Boom("x6271")) % 3) {
        t(early(p(6274)) { x6273 -> f2(x6273, i6266) })
    }
    val r6276 = IntArray(3)
    r6276[s2(3, 5) % 3] += (if (c(6280)) p(6281) else return@f67 3)
    t(r6276[0] + r6276[1] * 2 + r6276[2] * 3)
    check(c(6285) || c(6286))
    67
}
suspend fun f68(): Int {
    try {
        l6287@ for (i6287 in intArrayOf(3, 4)) {
            l6291@ for (i6291 in 0..(n(6293) ?: break@l6287) % 3) {
                var b6297 = early(i6291) { x6298 -> f2(x6298, i6287) }
                val r6301 = IntArray(3)
                r6301[early((if (c(6303)) i6291 else b6297)) { x6302 -> f2(x6302, box(6306).put(5, 8).v) } % 3] = (i6291 + 3 * 2) % 97
                t(r6301[0] + r6301[1] * 2 + r6301[2] * 3)
            }
        }
    } catch (e: Boom) { t(e.message) }
    if (c(6312)) {
        l6313@ for (i6313 in 1..2) {
            val r6317 = IntArray(3)
            r6317["${(if (c(6319)) 6 else 8)}-${Pair(1, i6313).second}".length % 3] = (if (c(6325) && listOf(p(6327), i6313).last() > (n(6329) ?: return i6313)) (if (c(6334) && i6313 > (n(6336) ?: continue@l6313)) i6313 else p(6341)) else V(i6313).plus2(5, i6313))
            t(r6317[0] + r6317[1] * 2 + r6317[2] * 3)
            t(V(i6313).plus2(p(6349), i6313))
            intArrayOf(4, 5).forEach { i6351 ->
                t(g(f2(i6313, i6313), intArrayOf(p(6358), p(6359))[i6351 % 2]))
                var b6361 = listOf(i6351, p(6364)).last()
                t(Pair(V(5).plus2(i6351, i6351), run { if (c(6371)) return@run i6351; i6351 }).second)
            }
        }
        if (c(6374)) {
            val o6375 = box(6375)
            o6375.v = g(p(6377), 9)
            o6375.w[g(s2(8, p(6382)), s(6379)) % 3] += V((if (c(6384)) 8 else throw Boom("x6388"))).plus2(g(p(6390), p(6391)), "${p(6393)}-${p(6394)}".length).toLong()
            t(o6375.v); t(o6375.w[0] + o6375.w[1] + o6375.w[2])
            l6395@ for (i6395 in 3 downTo 1) {
                require(c(6399) || c(6400))
                check(c(6400) || c(6401)) { t(9); 1 }
            }
        } else {
            l6401@ for (i6401 in 0..V(p(6403)).plus2(p(6404), p(6405)) % 3) {
                t((n(6408) ?: throw Boom("x6412")))
                val a6413 = g(i6401, s(6414))
                check(c(6416) || c(6417)) { t(9); 1 }
            }
        }
        if (c(6417)) {
            l6418@ for (i6418 in 3 downTo 1) {
                val a6421 = g(i6418, p(6424))
                var b6425 = (if (c(6426)) run { if (c(6427)) return@run p(6428); 0 } else return p(6433))
            }
            l6434@ for (i6434 in 1..3) {
                t(f2(i6434, p(6444)))
                var b6445 = (n(6447) ?: break@l6434)
                val o6452 = box(6452)
                o6452.v = (6 + p(6455) * 2) % 97
                o6452.w[g(p(6457), i6434) % 3] += n(6459)!!.toLong()
                t(o6452.v); t(o6452.w[0] + o6452.w[1] + o6452.w[2])
            }
            repeat(3) { i6460 ->
                var b6461 = (n(6463) ?: return i6460)
                var b6468 = (if (c(6469)) g(b6461.toLong(), i6460).toInt() else run { if (c(6473)) return@run i6460; i6460 })
            }
        } else {
            var i6476 = 0
            l6476@ while (i6476++ < 2) {
                val a6477 = (when (i6476 % 3) { 0 -> p(6480); 1 -> 0; else -> return i6476 })
                val r6485 = IntArray(3)
                r6485[intArrayOf(p(6487), i6476)[p(6489) % 2] % 3] += V((n(6492) ?: continue@l6476)).plus2((n(6498) ?: throw Boom("x6502")), box(6503).put(2, 9).v)
                t(r6485[0] + r6485[1] * 2 + r6485[2] * 3)
            }
        }
    } else {
        t(V(s(6508)).plus2(chk(c(6509), p(6510)) { "m6509" }, (if (c(6511) && p(6512) > (n(6513) ?: throw Boom("x6517"))) 1 else p(6519))))
    }
    if (c(6520)) {
        val a6521 = s2(p(6523), 0)
        var i6525 = 0
        l6525@ while (i6525++ < 2) {
            t(listOf(a6521, p(6529)).last())
            val r6530 = IntArray(3)
            r6530[n(6531)!! % 3] = g((if (c(6533) && 7 > (n(6535) ?: throw Boom("x6538"))) a6521 else i6525).toLong(), (n(6542) ?: throw Boom("x6545"))).toInt()
            t(r6530[0] + r6530[1] * 2 + r6530[2] * 3)
            require(c(6546) || c(6547)) { t(9); 1 }
        }
    } else {
        val o6547 = box(6547)
        o6547.v += (when (2 % 3) { 0 -> 8; 1 -> 4; else -> return p(6553) })
        o6547.w[f2(run { if (c(6556)) return@run 5; p(6558) }, Pair(p(6560), p(6561)).second) % 3] += box(6562).sput("${p(6564)}-${p(6565)}".length).v.toLong()
        t(o6547.v); t(o6547.w[0] + o6547.w[1] + o6547.w[2])
    }
    t("${"${p(6569)}-${4}".length}-${intArrayOf(7, 2)[p(6574) % 2]}".length)
    return 68
}
suspend fun f69(): Int {
    l6575@ for (i6575 in 0..g(p(6577).toLong(), p(6578)).toInt() % 3) {
        l6579@ for (i6579 in 1..3) {
            l6582@ for (i6582 in 3 downTo 1) {
                t(n(6589).let { if (it == null) break@l6582; it + i6582 })
                var b6595 = "${n(6598).let { if (it == null) return p(6599); it + i6579 }}-${(try { i6582 } catch (e: Boom) { t(e.message); p(6605) })}".length
                check(c(6606) || c(6607)) { t(9); 1 }
            }
            if (c(6607)) {
                t(g(s2(p(6611), i6575).toLong(), n(6613)!!).toInt())
            } else {
                val a6614 = (try { (when (8 % 3) { 0 -> p(6618); 1 -> p(6619); else -> return p(6620) }) } catch (e: Boom) { t(e.message); (when (p(6624) % 3) { 0 -> 7; 1 -> p(6626); else -> return i6575 }) })
            }
        }
        var i6630 = 0
        l6630@ while (i6630++ < 2) {
            intArrayOf(4, 5).forEach { i6631 ->
                t((n(6634) ?: return p(6636)))
            }
        }
        intArrayOf(4, 5).forEach { i6639 ->
            l6640@ for (i6640 in 2 downTo 1) {
                val a6648 = listOf(i6639, p(6651)).last()
                var b6652 = "${i6639}-${i6575}".length
                t(g((try { b6652 } catch (e: Boom) { t(e.message); a6648 }).toLong(), g(8.toLong(), p(6663)).toInt()).toInt())
            }
        }
    }
    t((sn(6667) ?: return p(6671)))
    l6672@ for (i6672 in 2 downTo 1) {
        require(c(6676) || c(6677))
        check(c(6677) || c(6678)) { t(9); 1 }
    }
    if (c(6678)) {
        check(c(6679) || c(6680))
        val a6680 = (if (c(6681)) 8 else 5)
        t(chk(c(6685), (try { a6680 } catch (e: Boom) { t(e.message); a6680 })) { "m6685" })
    } else {
        t((try { "${p(6692)}-${1}".length } catch (e: Boom) { t(e.message); box(6694).put(p(6695), p(6696)).v }))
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
