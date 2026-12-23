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
    val o1 = box(1)
    o1.v += "${2}-${2}".length
    o1.w[g(p(6), s(5)) % 3] += stackBuffer<Int, Int>(2) { q7 -> for (j7 in 0 until q7.size) q7[j7] = f2(j7, 2); 4 + q7[1] }.toLong()
    t(o1.v); t(o1.w[0] + o1.w[1] + o1.w[2])
    var b10 = run { var r11 = 0; for (j11 in 0..2) { if (c(11)) continue; r11 += stackBuffer<Int, Int>(2) { q12 -> for (j12 in 0 until q12.size) q12[j12] = f2(j12, p(13)); p(14) + q12[1] } }; r11 % 97 }
    l15@ for (i15 in 0..(try { b10 } catch (e: Boom) { t(e.message); b10 }) % 3) {
        t(Pair(intArrayOf(i15, i15)[i15 % 2], stackBuffer<Int, Int>(2) { q25 -> for (j25 in 0 until q25.size) q25[j25] = f2(j25, b10); p(27) + q25[1] }).second)
        val r28 = IntArray(3)
        r28[box(29).put(b10, b10).v % 3] = "${f3(b10, b10++, i15)}-${stackBuffer<Int, Int>(3) { q35 -> q35[0] = i15; q35[q35.size - 1] += i15; q35[0] % 97 }}".length
        t(r28[0] + r28[1] * 2 + r28[2] * 3)
    }
    try {
        t(listOf(9, b10).last())
        val a43 = Pair(intArrayOf(b10, 8)[3 % 2], stackBuffer<Int, Int>(2) { q49 -> for (j49 in 0 until q49.size) q49[j49] = f2(j49, b10); b10 + q49[1] }).second
        val a52 = (n(54) ?: early(b10) { x56 -> f2(x56, a43) })
    } catch (e: Boom) { t(e.message) }
    return 0
}
suspend fun f1(): Int {
    var b59 = box(60).sput((if (c(61) && 0 > (n(63) ?: return 5)) p(68) else p(69))).v
    try {
        t(stackBuffer<Int, Int>(2) { q72 -> for (j72 in 0 until q72.size) q72[j72] = f2(j72, p(73)); b59 + q72[1] })
        val r75 = IntArray(3)
        r75[(when (listOf(p(78), p(79)).last() % 3) { 0 -> run { var r80 = 0; while (r80 < 9) { r80 += 4; if (!c(80)) return 1 }; r80 }; 1 -> intArrayOf(p(85), p(86))[5 % 2]; else -> return b59 }) % 3] += early(b59) { x92 -> f2(x92, p(94)) }
        t(r75[0] + r75[1] * 2 + r75[2] * 3)
        val a95 = (if (c(96)) s2(b59, p(99)) else throw Boom("x102"))
    } catch (e: Boom) { t(e.message) } finally { t("f70") }
    t(V(p(106)).plus2(5, p(108)))
    check(c(109) || c(110))
    return 1
}
suspend fun f2(): Int {
    val r110 = IntArray(3)
    r110[intArrayOf(stackBuffer<Int, Int>(2) { q112 -> for (j112 in 0 until q112.size) q112[j112] = f2(j112, 9); 8 + q112[1] }, (if (c(115)) 9 else p(117)))[g(p(119), s(118)) % 2] % 3] = run { if (c(120)) return@run (n(122) ?: 0); g(0, p(127)) }
    t(r110[0] + r110[1] * 2 + r110[2] * 3)
    var b128 = stackBuffer<Int, Int>(2) { q129 -> for (j129 in 0 until q129.size) q129[j129] = f2(j129, (n(131) ?: 4)); (n(134) ?: throw Boom("x135")) + q129[1] }
    times(3) { i136 ->
        t(early(0) { x138 -> f2(x138, i136) })
        val o141 = box(141)
        o141.v += (if (c(142) && p(143) > (n(144) ?: throw Boom("x147"))) b128 else b128)
        o141.w[f3(f2(b128, run { b128 = p(152); b128 + 1 }), (if (c(153)) p(154) else return 4), f3(8, i136, p(161))) % 3] += run { if (c(162)) return@run b128; 0 }.toLong()
        t(o141.v); t(o141.w[0] + o141.w[1] + o141.w[2])
    }
    val r165 = IntArray(3)
    r165[f3(b128, b128++, n(167)!!) % 3] = g(b128.toLong(), 0).toInt()
    t(r165[0] + r165[1] * 2 + r165[2] * 3)
    return 2
}
val f3: suspend () -> Int = f3@{
    l171@ for (i171 in 0..box(172).put(5, 4).v % 3) {
        t((if (c(176) && i171 > (n(178) ?: throw Boom("x181"))) i171 else p(183)))
        try {
            var b185 = run { if (c(186)) return@run box(187).put(p(188), 1).v; n(190)!! }
            l191@ for (i191 in 1..3) {
                val a195 = listOf(p(197), i171).last()
                t((when (p(201) % 3) { 0 -> b185; 1 -> b185; else -> return@f3 i191 }))
            }
        } catch (e: Boom) { t(e.message) }
    }
    t((n(209) ?: throw Boom("x213")))
    intArrayOf(4, 5).forEach { i214 ->
        var b215 = Pair(9, i214).second
    }
    t(stackBuffer<Int, Int>(2) { q220 -> for (j220 in 0 until q220.size) q220[j220] = f2(j220, p(221)); 4 + q220[1] })
    3
}
suspend fun f4(): Int {
    val o223 = box(223)
    o223.v += (when (n(226).let { if (it == null) return 1; it + 4 } % 3) { 0 -> "${p(233)}-${1}".length; 1 -> s2(7, p(237)); else -> return p(238) })
    o223.w[s2(1, p(244)) % 3] += stackBuffer<Int, Int>(1) { q245 -> q245[0] = 0; q245[q245.size - 1] += p(247); q245[0] % 97 }.toLong()
    t(o223.v); t(o223.w[0] + o223.w[1] + o223.w[2])
    t(stackBuffer<Int, Int>(2) { q249 -> for (j249 in 0 until q249.size) q249[j249] = f2(j249, f2(p(251), p(252))); (if (c(253) && 3 > (n(255) ?: throw Boom("x256"))) 2 else 6) + q249[1] })
    intArrayOf(4, 5).forEach { i259 ->
        t(stackBuffer<Int, Int>(2) { q261 -> for (j261 in 0 until q261.size) q261[j261] = f2(j261, f2(p(263), p(264))); intArrayOf(4, 8)[6 % 2] + q261[1] })
    }
    val a269 = run { var r270 = 0; for (j270 in 0..1) { if (c(270)) r270++; r270 += stackBuffer<Int, Int>(2) { q271 -> for (j271 in 0 until q271.size) q271[j271] = f2(j271, p(272)); 2 + q271[1] } }; r270 % 97 }
    return 4
}
suspend fun f5(): Int {
    check(c(274) || c(275))
    times(2) { i275 ->
        val a276 = (if (c(277)) (if (c(278) && p(279) > (n(280) ?: throw Boom("x283"))) 6 else p(285)) else return i275)
        val a290 = "${a276}-${p(293)}".length
    }
    if (c(294)) {
        if (c(295)) {
            if (c(296)) {
                val o297 = box(297)
                o297.v = (try { 7 } catch (e: Boom) { t(e.message); 3 })
                o297.w[listOf(8, p(303)).last() % 3] += listOf(0, p(306)).last().toLong()
                t(o297.v); t(o297.w[0] + o297.w[1] + o297.w[2])
            } else {
                val o307 = box(307)
                o307.v = (n(309) ?: return 9)
                o307.w[(try { 7 } catch (e: Boom) { t(e.message); 7 }) % 3] += (7 + 1 * 2) % 97.toLong()
                t(o307.v); t(o307.w[0] + o307.w[1] + o307.w[2])
            }
            l319@ for (i319 in intArrayOf(3, 4)) {
                val o327 = box(327)
                o327.v = run { if (c(328)) return@run stackBuffer<Int, Int>(2) { q329 -> for (j329 in 0 until q329.size) q329[j329] = f2(j329, p(330)); p(331) + q329[1] }; (if (c(332)) p(333) else 7) }
                o327.w[stackBuffer<Int, Int>(2) { q335 -> q335[0] = 7; q335[q335.size - 1] += p(337); q335[0] % 97 } % 3] += (if (c(338) && 7 > (n(340) ?: break@l319)) 5 else 7).toLong()
                t(o327.v); t(o327.w[0] + o327.w[1] + o327.w[2])
            }
        } else {
            l346@ for (i346 in 1..3) {
                t(early(i346) { x353 -> f2(x353, p(355)) })
            }
        }
    } else {
        if (c(356)) {
            val a357 = run { if (c(358)) return@run (try { p(360) } catch (e: Boom) { t(e.message); p(361) }); (p(363) + 1 * 2) % 97 }
            l365@ for (i365 in 1..2) {
                val a373 = V(f3(a357, p(377), 7)).plus2(n(379)!!, f3(6, a357, 3))
            }
            l384@ for (i384 in listOf(1, 2)) {
                val a388 = (if (c(389) && stackBuffer<Int, Int>(2) { q390 -> for (j390 in 0 until q390.size) q390[j390] = f2(j390, 6); p(392) + q390[1] } > (n(393) ?: throw Boom("x396"))) stackBuffer<Int, Int>(2) { q398 -> for (j398 in 0 until q398.size) q398[j398] = f2(j398, i384); 3 + q398[1] } else (n(402) ?: continue@l384))
                require(c(406) || c(407))
            }
        } else {
            val a407 = stackBuffer<Int, Int>(2) { q408 -> q408[0] = 1; q408[q408.size - 1] += 2; q408[0] % 97 }
        }
    }
    times(3) { i411 ->
        val o412 = box(412)
        o412.v = V(chk(c(414), p(415)) { "m414" }).plus2((n(417) ?: return 3), g(3, i411))
        o412.w[intArrayOf((if (c(425)) i411 else p(427)), (n(429) ?: return i411))[intArrayOf(6, i411)[i411 % 2] % 2] % 3] += box(437).put(i411, p(439)).v.toLong()
        t(o412.v); t(o412.w[0] + o412.w[1] + o412.w[2])
        var b440 = run { var r441 = 0; while (r441 < 9) { r441 += 4; if (!c(441)) throw Boom("x444") }; r441 }
    }
    pause()
    return 5
}
suspend fun f6(): Int {
    var i445 = 0
    l445@ while (i445++ < 3) {
        try {
            t(chk(c(448), i445) { "m448" })
            l450@ for (i450 in intArrayOf(3, 4)) {
                check(c(456) || c(457)) { t(9); 1 }
            }
        } catch (e: Boom) { t(e.message) } finally { t("f446") }
        if (c(457)) {
            l458@ for (i458 in listOf(1, 2)) {
                t(stackBuffer<Int, Int>(1) { q463 -> q463[0] = f3(5, p(466), i445); q463[q463.size - 1] += stackBuffer<Int, Int>(2) { q468 -> for (j468 in 0 until q468.size) q468[j468] = f2(j468, i445); i458 + q468[1] }; q463[0] % 97 })
                val a471 = (when (i458 % 3) { 0 -> i445; 1 -> 6; else -> return i445 })
            }
        } else {
            var b479 = (if (c(480)) (n(482) ?: i445) else (n(485) ?: 5))
        }
        l487@ for (i487 in 1..2) {
            l491@ for (i491 in listOf(1, 2)) {
                val a495 = (if (c(496) && chk(c(497), p(498)) { "m497" } > (n(499) ?: return i445)) box(504).put(p(505), i491).v else f3(i487, i487, i445))
                t(early((if (c(513)) i491 else throw Boom("x517"))) { x512 -> f2(x512, box(518).put(4, i487).v) })
            }
            var b521 = V(p(523)).plus2(i487, p(525))
        }
    }
    if (c(526)) {
        check(c(527) || c(528))
        var b528 = (8 + p(531) * 2) % 97
    } else {
        val a532 = run { var r533 = 0; for (j533 in 0..1) { if (c(533)) break; r533 += intArrayOf(3, p(536))[p(537) % 2] }; r533 % 97 }
    }
    try {
        t((if (c(540)) p(541) else return 8))
    } catch (e: Boom) { t(e.message) } finally { t("f538") }
    l545@ for (i545 in listOf(1, 2)) {
        val a549 = g(i545, s(550))
    }
    return 6
}
val f7: suspend () -> Int = f7@{
    if (c(552)) {
        val o553 = box(553)
        o553.v = (n(555) ?: throw Boom("x559"))
        o553.w[run { if (c(560)) return@run s(561); f3(9, p(564), p(565)) } % 3] += run { if (c(566)) return@run (try { p(568) } catch (e: Boom) { t(e.message); p(569) }); g(3, p(572)) }.toLong()
        t(o553.v); t(o553.w[0] + o553.w[1] + o553.w[2])
        val r573 = IntArray(3)
        r573[V(V(p(576)).plus2(p(577), p(578))).plus2(n(579)!!, s2(p(581), 0)) % 3] = s2(early(6) { x584 -> f2(x584, 4) }, (sn(589) ?: return@f7 p(590)))
        t(r573[0] + r573[1] * 2 + r573[2] * 3)
    } else {
        var b593 = Pair(box(595).put(6, p(597)).v, listOf(8, p(600)).last()).second
    }
    val r601 = IntArray(3)
    r601[g(run { var r603 = 0; for (j603 in 0..2) { if (c(603)) r603++; r603 += p(604) }; r603 % 97 }.toLong(), listOf(7, p(607)).last()).toInt() % 3] = chk(c(608), run { var r609 = 0; for (j609 in 0..2) { if (c(609)) continue; r609 += 5 }; r609 % 97 }) { "m608" }
    t(r601[0] + r601[1] * 2 + r601[2] * 3)
    l611@ for (i611 in intArrayOf(3, 4)) {
        l614@ for (i614 in 0 until 3) {
            var b618 = f3((n(621) ?: break@l611), "${i614}-${i611}".length, (n(629) ?: break@l614))
            l633@ for (i633 in listOf(1, 2)) {
                var b637 = f3(b618, b618++, i611)
            }
        }
        val o640 = box(640)
        o640.v += Pair(p(642), 0).second
        o640.w[(if (c(644)) f2(9, 5) else f2(i611, p(650))) % 3] += (n(652) ?: continue@l611).toLong()
        t(o640.v); t(o640.w[0] + o640.w[1] + o640.w[2])
    }
    var b656 = n(657)!!
    7
}
suspend fun f8(): Int {
    require(c(658) || c(659)) { t(9); 1 }
    t(early(5) { x660 -> f2(x660, 7) })
    val a663 = run { var r664 = 0; for (j664 in 0..1) { if (c(664)) r664++; r664 += 1 }; r664 % 97 }
    val o666 = box(666)
    o666.v = s(667)
    o666.w[early(V(a663).plus2(8, a663)) { x668 -> f2(x668, (if (c(673)) a663 else throw Boom("x677"))) } % 3] += run { var r678 = 0; while (r678 < 9) { r678 += 4; if (!c(678)) throw Boom("x681") }; r678 }.toLong()
    t(o666.v); t(o666.w[0] + o666.w[1] + o666.w[2])
    return 8
}
suspend fun f9(): Int {
    val a682 = run { if (c(683)) return@run p(684); p(685) }
    intArrayOf(4, 5).forEach { i686 ->
        val a687 = "${(n(690) ?: return a682)}-${Pair(p(695), p(696)).second}".length
        try {
            var b698 = early(run { var r700 = 0; while (r700 < 9) { r700 += 4; if (!c(700)) return a687 }; r700 }) { x699 -> f2(x699, stackBuffer<Int, Int>(2) { q704 -> q704[0] = a682; q704[q704.size - 1] += i686; q704[0] % 97 }) }
        } catch (e: Boom) { t(e.message) } finally { t("f697") }
        l707@ for (i707 in 3 downTo 1) {
            var b713 = (if (c(714)) run { var r715 = 0; for (j715 in 0..1) { if (c(715)) break; r715 += a682 }; r715 % 97 } else continue@l707)
            val o721 = box(721)
            o721.v = run { if (c(722)) return@run p(723); b713 }
            o721.w[stackBuffer<Int, Int>(3) { q725 -> q725[0] = a687; q725[q725.size - 1] += i707; q725[0] % 97 } % 3] += run { if (c(728)) return@run p(729); i686 }.toLong()
            t(o721.v); t(o721.w[0] + o721.w[1] + o721.w[2])
        }
    }
    l731@ for (i731 in 2 downTo 1) {
        val o735 = box(735)
        o735.v += run { if (c(736)) return@run intArrayOf(2, a682)[i731 % 2]; n(742).let { if (it == null) continue@l731; it + i731 } }
        o735.w["${i731}-${i731}".length % 3] += stackBuffer<Int, Int>(2) { q750 -> for (j750 in 0 until q750.size) q750[j750] = f2(j750, 0); 2 + q750[1] }.toLong()
        t(o735.v); t(o735.w[0] + o735.w[1] + o735.w[2])
        val o753 = box(753)
        o753.v = (n(755) ?: continue@l731)
        o753.w[Pair(intArrayOf(p(761), i731)[p(763) % 2], chk(c(764), a682) { "m764" }).second % 3] += (try { 2 } catch (e: Boom) { t(e.message); i731 }).toLong()
        t(o753.v); t(o753.w[0] + o753.w[1] + o753.w[2])
        intArrayOf(4, 5).forEach { i769 ->
            t((if (c(771)) a682 else return 1))
            require(c(776) || c(777))
            t(n(779).let { if (it == null) continue@l731; it + i731 })
        }
    }
    var b785 = (n(787) ?: return a682)
    return 9
}
suspend fun f10(): Int {
    val a792 = stackBuffer<Int, Int>(2) { q793 -> for (j793 in 0 until q793.size) q793[j793] = f2(j793, listOf(9, p(796)).last()); g(p(798), p(799)) + q793[1] }
    try {
        l801@ for (i801 in 0..n(802)!! % 3) {
            try {
                val r804 = IntArray(3)
                r804[stackBuffer<Int, Int>(2) { q805 -> for (j805 in 0 until q805.size) q805[j805] = f2(j805, f2(a792, p(808))); (if (c(809)) a792 else 7) + q805[1] } % 3] += box(812).put(i801, p(814)).v
                t(r804[0] + r804[1] * 2 + r804[2] * 3)
            } catch (e: Boom) { t(e.message) }
            require(c(815) || c(816))
            if (c(816)) {
                val o817 = box(817)
                o817.v = n(818)!!
                o817.w[box(819).put(i801, i801).v % 3] += box(822).put(stackBuffer<Int, Int>(1) { q823 -> q823[0] = 4; q823[q823.size - 1] += i801; q823[0] % 97 }, stackBuffer<Int, Int>(2) { q826 -> for (j826 in 0 until q826.size) q826[j826] = f2(j826, p(827)); a792 + q826[1] }).v.toLong()
                t(o817.v); t(o817.w[0] + o817.w[1] + o817.w[2])
                val r829 = IntArray(3)
                r829[(if (c(830)) 3 else break@l801) % 3] += chk(c(835), n(837).let { if (it == null) break@l801; it + 2 }) { "m835" }
                t(r829[0] + r829[1] * 2 + r829[2] * 3)
                var b842 = (if (c(843) && 5 > (n(845) ?: break@l801)) p(849) else i801)
            } else {
                t(stackBuffer<Int, Int>(1) { q852 -> q852[0] = p(853); q852[q852.size - 1] += a792; q852[0] % 97 })
            }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f800") }
    val a855 = stackBuffer<Int, Int>(2) { q856 -> q856[0] = box(857).put(p(858), 7).v; q856[q856.size - 1] += (if (c(860)) a792 else throw Boom("x862")); q856[0] % 97 }
    var b863 = g(a792, p(866))
    return 10
}
val f11: suspend () -> Int = f11@{
    t(box(868).put(p(869), 4).v)
    val a871 = stackBuffer<Int, Int>(2) { q872 -> for (j872 in 0 until q872.size) q872[j872] = f2(j872, 8); 5 + q872[1] }
    try {
        t(V(1).plus2(3, 0))
    } catch (e: Boom) { t(e.message) } finally { t("f875") }
    var i881 = 0
    l881@ while (i881++ < 3) {
        val o882 = box(882)
        o882.v = run { var r883 = 0; while (r883 < 9) { r883 += 4; if (!c(883)) return@f11 5 }; r883 }
        o882.w[stackBuffer<Int, Int>(2) { q888 -> for (j888 in 0 until q888.size) q888[j888] = f2(j888, a871); a871 + q888[1] } % 3] += V(intArrayOf(i881, 1)[4 % 2]).plus2("${2}-${5}".length, g(a871, i881)).toLong()
        t(o882.v); t(o882.w[0] + o882.w[1] + o882.w[2])
        if (c(902)) {
            check(c(903) || c(904))
            val a904 = (when (f3(i881, i881, p(909)) % 3) { 0 -> stackBuffer<Int, Int>(3) { q910 -> q910[0] = 2; q910[q910.size - 1] += p(912); q910[0] % 97 }; 1 -> g(a871, p(915)); else -> continue@l881 })
            t(stackBuffer<Int, Int>(3) { q921 -> q921[0] = a904; q921[q921.size - 1] += a904; q921[0] % 97 })
        } else {
            intArrayOf(4, 5).forEach { i924 ->
                val o925 = box(925)
                o925.v = (if (c(926)) run { var r927 = 0; while (r927 < 9) { r927 += 4; if (!c(927)) break@l881 }; r927 } else (when (p(932) % 3) { 0 -> i924; 1 -> 7; else -> continue@l881 }))
                o925.w[g(stackBuffer<Int, Int>(1) { q939 -> q939[0] = p(940); q939[q939.size - 1] += i881; q939[0] % 97 }.toLong(), chk(c(942), 2) { "m942" }).toInt() % 3] += stackBuffer<Int, Int>(2) { q944 -> q944[0] = 2; q944[q944.size - 1] += a871; q944[0] % 97 }.toLong()
                t(o925.v); t(o925.w[0] + o925.w[1] + o925.w[2])
                t(g(i924.toLong(), a871).toInt())
                val a951 = listOf(4, 4).last()
            }
        }
        l955@ for (i955 in listOf(1, 2)) {
            l961@ for (i961 in 0..stackBuffer<Int, Int>(2) { q962 -> q962[0] = i955; q962[q962.size - 1] += p(964); q962[0] % 97 } % 3) {
                val a965 = (if (c(966) && p(967) > (n(968) ?: return@f11 p(970))) a871 else i881)
                val o974 = box(974)
                o974.v += f3(i955, i881, i955)
                o974.w[run { var r979 = 0; for (j979 in 0..2) { if (c(979)) break; r979 += 4 }; r979 % 97 } % 3] += chk(c(981), p(982)) { "m981" }.toLong()
                t(o974.v); t(o974.w[0] + o974.w[1] + o974.w[2])
                val r983 = IntArray(3)
                r983[run { if (c(984)) return@run early(1) { x985 -> f2(x985, i881) }; (n(989) ?: return@f11 i881) } % 3] = stackBuffer<Int, Int>(1) { q993 -> q993[0] = g(2.toLong(), 5).toInt(); q993[q993.size - 1] += Pair(p(998), 5).second; q993[0] % 97 }
                t(r983[0] + r983[1] * 2 + r983[2] * 3)
            }
            l1000@ for (i1000 in intArrayOf(3, 4)) {
                require(c(1005) || c(1006)) { t(9); 1 }
                t((try { i1000 } catch (e: Boom) { t(e.message); p(1009) }))
            }
        }
    }
    11
}
suspend fun f12(): Int {
    if (c(1010)) {
        l1011@ for (i1011 in 0..chk(c(1012), 0) { "m1012" } % 3) {
            times(2) { i1014 ->
                t(listOf((n(1018) ?: throw Boom("x1021")), run { var r1022 = 0; while (r1022 < 9) { r1022 += 4; if (!c(1022)) return 8 }; r1022 }).last())
            }
            try {
                t((n(1029) ?: chk(c(1030), i1011) { "m1030" }))
            } catch (e: Boom) { t(e.message) }
            l1032@ for (i1032 in 2 downTo 1) {
                require(c(1035) || c(1036))
            }
        }
    } else {
        l1036@ for (i1036 in 3 downTo 1) {
            l1038@ for (i1038 in listOf(1, 2)) {
                var b1043 = early(early(p(1046)) { x1045 -> f2(x1045, i1038) }) { x1044 -> f2(x1044, (if (c(1048)) 1 else throw Boom("x1052"))) }
                val r1053 = IntArray(3)
                r1053[f3(n(1056).let { if (it == null) break@l1038; it + 0 }, (i1038 + b1043 * 2) % 97, stackBuffer<Int, Int>(2) { q1064 -> q1064[0] = i1038; q1064[q1064.size - 1] += b1043; q1064[0] % 97 }) % 3] += run { var r1067 = 0; for (j1067 in 0..1) { if (c(1067)) break; r1067 += b1043 }; r1067 % 97 }
                t(r1053[0] + r1053[1] * 2 + r1053[2] * 3)
            }
        }
    }
    if (c(1069)) {
        t(early(3) { x1071 -> f2(x1071, 8) })
        val r1074 = IntArray(3)
        r1074[listOf(p(1076), 6).last() % 3] = stackBuffer<Int, Int>(2) { q1078 -> q1078[0] = p(1079); q1078[q1078.size - 1] += p(1080); q1078[0] % 97 }
        t(r1074[0] + r1074[1] * 2 + r1074[2] * 3)
        var b1081 = listOf(intArrayOf(p(1084), p(1085))[p(1086) % 2], (p(1088) + p(1089) * 2) % 97).last()
    } else {
        if (c(1090)) {
            t(s(1092))
            t((p(1095) + p(1096) * 2) % 97)
        } else {
            t((p(1099) + p(1100) * 2) % 97)
        }
    }
    t((try { Pair(9, p(1105)).second } catch (e: Boom) { t(e.message); n(1106)!! }))
    val a1107 = chk(c(1108), 7) { "m1108" }
    return 12
}
suspend fun f13(): Int {
    val r1110 = IntArray(3)
    r1110[f2(n(1112)!!, "${3}-${p(1115)}".length) % 3] += f3(p(1117), 9, 1)
    t(r1110[0] + r1110[1] * 2 + r1110[2] * 3)
    check(c(1120) || c(1121))
    if (c(1121)) {
        var i1122 = 0
        l1122@ while (i1122++ < 3) {
            var b1123 = n(1124)!!
            try {
                b1123 = box(1127).put(i1122, b1123).v
                val o1130 = box(1130)
                o1130.v = sn(1133).let { if (it == null) return p(1134); it + i1122 }
                o1130.w[box(1138).sput(run { var r1139 = 0; while (r1139 < 9) { r1139 += 4; if (!c(1139)) return p(1140) }; r1139 }).v % 3] += (if (c(1143)) 9 else b1123).toLong()
                t(o1130.v); t(o1130.w[0] + o1130.w[1] + o1130.w[2])
            } catch (e: Boom) { t(e.message) }
            if (c(1146)) {
                b1123 += chk(c(1148), g(i1122, s(1149))) { "m1148" }
            } else {
                b1123 += g(0.toLong(), b1123).toInt()
            }
        }
        if (c(1155)) {
            try {
                t(f2(n(1160).let { if (it == null) return 8; it + p(1165) }, stackBuffer<Int, Int>(2) { q1166 -> for (j1166 in 0 until q1166.size) q1166[j1166] = f2(j1166, 3); 4 + q1166[1] }))
            } catch (e: Boom) { t(e.message) }
            if (c(1169)) {
                var b1170 = listOf(stackBuffer<Int, Int>(2) { q1172 -> for (j1172 in 0 until q1172.size) q1172[j1172] = f2(j1172, p(1173)); 3 + q1172[1] }, (if (c(1175)) p(1176) else throw Boom("x1179"))).last()
                val r1180 = IntArray(3)
                r1180[s2(2, b1170) % 3] = listOf(g(p(1186), s(1185)), stackBuffer<Int, Int>(3) { q1187 -> q1187[0] = 7; q1187[q1187.size - 1] += p(1189); q1187[0] % 97 }).last()
                t(r1180[0] + r1180[1] * 2 + r1180[2] * 3)
                check(c(1190) || c(1191)) { t(9); 1 }
            } else {
                val o1191 = box(1191)
                o1191.v += g(box(1193).sput(0).v.toLong(), stackBuffer<Int, Int>(2) { q1195 -> q1195[0] = p(1196); q1195[q1195.size - 1] += 9; q1195[0] % 97 }).toInt()
                o1191.w[chk(c(1198), stackBuffer<Int, Int>(1) { q1199 -> q1199[0] = 1; q1199[q1199.size - 1] += p(1201); q1199[0] % 97 }) { "m1198" } % 3] += f3(chk(c(1203), 7) { "m1203" }, run { if (c(1205)) return@run 7; p(1207) }, box(1208).sput(p(1209)).v).toLong()
                t(o1191.v); t(o1191.w[0] + o1191.w[1] + o1191.w[2])
            }
            if (c(1210)) {
                var b1211 = s2(stackBuffer<Int, Int>(2) { q1213 -> q1213[0] = 0; q1213[q1213.size - 1] += p(1215); q1213[0] % 97 }, run { var r1216 = 0; while (r1216 < 9) { r1216 += 4; if (!c(1216)) return p(1217) }; r1216 })
            } else {
                val a1220 = f3(0, 6, 1)
            }
        } else {
            require(c(1225) || c(1226)) { t(9); 1 }
        }
        if (c(1226)) {
            l1227@ for (i1227 in 0..(sn(1230) ?: return 1) % 3) {
                var b1234 = "${g(0, s(1236))}-${(n(1239) ?: i1227)}".length
            }
            t(g(8, p(1245)))
        } else {
            check(c(1246) || c(1247))
        }
    } else {
        require(c(1247) || c(1248))
    }
    val a1248 = s2(box(1250).put(3, 0).v, (if (c(1253)) p(1254) else return p(1256)))
    return 13
}
suspend fun f14(): Int {
    t(n(1260).let { if (it == null) return 5; it + p(1266) })
    val r1267 = IntArray(3)
    r1267[(if (c(1268)) 0 else p(1270)) % 3] = box(1271).sput(6).v
    t(r1267[0] + r1267[1] * 2 + r1267[2] * 3)
    t((p(1275) + p(1276) * 2) % 97)
    l1277@ for (i1277 in 1..3) {
        if (c(1284)) {
            var b1285 = (sn(1288) ?: return i1277)
        } else {
            t((when (listOf(i1277, p(1297)).last() % 3) { 0 -> Pair(8, p(1300)).second; 1 -> run { var r1301 = 0; while (r1301 < 9) { r1301 += 4; if (!c(1301)) return 9 }; r1301 }; else -> continue@l1277 }))
        }
        require(c(1309) || c(1310)) { t(9); 1 }
    }
    return 14
}
val f15: suspend () -> Int = f15@{
    require(c(1310) || c(1311))
    val a1311 = s2(stackBuffer<Int, Int>(2) { q1313 -> for (j1313 in 0 until q1313.size) q1313[j1313] = f2(j1313, p(1314)); p(1315) + q1313[1] }, (when (9 % 3) { 0 -> p(1318); 1 -> 9; else -> return@f15 p(1320) }))
    l1323@ for (i1323 in 2 downTo 1) {
        val o1328 = box(1328)
        o1328.v += f3(i1323, a1311, a1311)
        o1328.w[(n(1334) ?: return@f15 p(1336)) % 3] += chk(c(1338), 8) { "m1338" }.toLong()
        t(o1328.v); t(o1328.w[0] + o1328.w[1] + o1328.w[2])
        if (c(1340)) {
            var b1341 = V((n(1344) ?: continue@l1323)).plus2(g(7, p(1350)), (if (c(1351)) i1323 else throw Boom("x1355")))
            l1356@ for (i1356 in 2 downTo 1) {
                b1341 += listOf(a1311, i1356).last()
            }
        } else {
            val a1368 = f2(g(p(1371), 5), f2(a1311, 7))
        }
        if (c(1376)) {
            t(f2(stackBuffer<Int, Int>(1) { q1379 -> q1379[0] = p(1380); q1379[q1379.size - 1] += i1323; q1379[0] % 97 }, V(7).plus2(6, 6)))
            t(g(a1311, i1323))
            if (c(1390)) {
                val a1391 = Pair(stackBuffer<Int, Int>(2) { q1393 -> for (j1393 in 0 until q1393.size) q1393[j1393] = f2(j1393, 8); p(1395) + q1393[1] }, intArrayOf(p(1397), 0)[i1323 % 2]).second
                val a1400 = listOf(a1391, p(1403)).last()
                t(n(1405)!!)
            } else {
                var b1406 = stackBuffer<Int, Int>(2) { q1407 -> for (j1407 in 0 until q1407.size) q1407[j1407] = f2(j1407, a1311); a1311 + q1407[1] }
            }
        } else {
            val a1410 = f3(stackBuffer<Int, Int>(2) { q1412 -> for (j1412 in 0 until q1412.size) q1412[j1412] = f2(j1412, 9); 9 + q1412[1] }, stackBuffer<Int, Int>(1) { q1415 -> q1415[0] = i1323; q1415[q1415.size - 1] += i1323; q1415[0] % 97 }, (a1311 + a1311 * 2) % 97)
        }
    }
    times(3) { i1421 ->
        val r1422 = IntArray(3)
        r1422[(if (c(1423) && p(1424) > (n(1425) ?: return@f15 i1421)) i1421 else 6) % 3] += f2(f2(a1311, 7), (if (c(1435) && i1421 > (n(1437) ?: throw Boom("x1440"))) p(1441) else i1421))
        t(r1422[0] + r1422[1] * 2 + r1422[2] * 3)
        var b1443 = (if (c(1444)) f2(a1311, i1421) else run { var r1448 = 0; for (j1448 in 0..1) { if (c(1448)) r1448++; r1448 += a1311 }; r1448 % 97 })
        if (c(1450)) {
            t((if (c(1452)) b1443 else return@f15 b1443))
            if (c(1457)) {
                t(stackBuffer<Int, Int>(2) { q1459 -> for (j1459 in 0 until q1459.size) q1459[j1459] = f2(j1459, (n(1461) ?: throw Boom("x1462"))); stackBuffer<Int, Int>(2) { q1463 -> for (j1463 in 0 until q1463.size) q1463[j1463] = f2(j1463, p(1464)); b1443 + q1463[1] } + q1459[1] })
                require(c(1466) || c(1467))
                val o1467 = box(1467)
                o1467.v = (a1311 + p(1470) * 2) % 97
                o1467.w[(n(1472) ?: return@f15 b1443) % 3] += early(chk(c(1477), a1311) { "m1477" }) { x1476 -> f2(x1476, f3(i1421, i1421, b1443)) }.toLong()
                t(o1467.v); t(o1467.w[0] + o1467.w[1] + o1467.w[2])
            } else {
                val a1483 = (when (n(1485)!! % 3) { 0 -> n(1486)!!; 1 -> Pair(b1443, b1443).second; else -> return@f15 0 })
            }
            l1494@ for (i1494 in 0 until 2) {
                check(c(1498) || c(1499))
                var b1499 = run { var r1500 = 0; while (r1500 < 9) { r1500 += 4; if (!c(1500)) continue@l1494 }; r1500 }
            }
        } else {
            val a1505 = f3(b1443, b1443++, i1421)
        }
    }
    15
}
suspend fun f16(): Int {
    intArrayOf(4, 5).forEach { i1508 ->
        t((if (c(1510)) p(1511) else return p(1513)))
    }
    l1515@ for (i1515 in 0 until 3) {
        val a1517 = s(1518)
    }
    val o1519 = box(1519)
    o1519.v += stackBuffer<Int, Int>(2) { q1520 -> q1520[0] = 7; q1520[q1520.size - 1] += 6; q1520[0] % 97 }
    o1519.w[stackBuffer<Int, Int>(3) { q1523 -> q1523[0] = p(1524); q1523[q1523.size - 1] += 4; q1523[0] % 97 } % 3] += V(p(1527)).plus2(3, p(1529)).toLong()
    t(o1519.v); t(o1519.w[0] + o1519.w[1] + o1519.w[2])
    l1530@ for (i1530 in 0 until 3) {
        try {
            intArrayOf(4, 5).forEach { i1535 ->
                require(c(1536) || c(1537))
            }
            l1537@ for (i1537 in 1..2) {
                var b1543 = (try { stackBuffer<Int, Int>(2) { q1545 -> for (j1545 in 0 until q1545.size) q1545[j1545] = f2(j1545, i1530); 8 + q1545[1] } } catch (e: Boom) { t(e.message); f3(6, 5, 7) })
                t((if (c(1553) && p(1554) > (n(1555) ?: return 2)) b1543 else i1537))
            }
        } catch (e: Boom) { t(e.message) } finally { t("f1534") }
        times(3) { i1561 ->
            l1562@ for (i1562 in 0..listOf(i1530, i1561).last() % 3) {
                val a1566 = stackBuffer<Int, Int>(2) { q1567 -> for (j1567 in 0 until q1567.size) q1567[j1567] = f2(j1567, p(1568)); i1530 + q1567[1] }
                val a1570 = (n(1572) ?: i1562)
                t((if (c(1575)) run { if (c(1576)) return@run i1562; p(1578) } else return a1570))
            }
        }
        if (c(1583)) {
            check(c(1584) || c(1585)) { t(9); 1 }
        } else {
            require(c(1585) || c(1586)) { t(9); 1 }
        }
    }
    return 16
}
suspend fun f17(): Int {
    check(c(1586) || c(1587)) { t(9); 1 }
    check(c(1587) || c(1588)) { t(9); 1 }
    require(c(1588) || c(1589)) { t(9); 1 }
    var b1589 = run { var r1590 = 0; for (j1590 in 0..1) { if (c(1590)) break; r1590 += 6 }; r1590 % 97 }
    pause()
    return 17
}
suspend fun f18(): Int {
    t(run { var r1593 = 0; while (r1593 < 9) { r1593 += 4; if (!c(1593)) return 7 }; r1593 })
    l1598@ for (i1598 in listOf(1, 2)) {
        val a1602 = intArrayOf(1, i1598)[0 % 2]
        if (c(1607)) {
            var i1608 = 0
            l1608@ while (i1608++ < 2) {
                t((when (p(1611) % 3) { 0 -> p(1612); 1 -> p(1613); else -> continue@l1598 }))
                val o1617 = box(1617)
                o1617.v = (i1608 + p(1620) * 2) % 97
                o1617.w[intArrayOf(f2(i1598, p(1624)), stackBuffer<Int, Int>(2) { q1625 -> for (j1625 in 0 until q1625.size) q1625[j1625] = f2(j1625, i1598); i1608 + q1625[1] })[early(i1608) { x1628 -> f2(x1628, i1608) } % 2] % 3] += f3((if (c(1632) && i1598 > (n(1634) ?: return i1608)) a1602 else p(1639)), stackBuffer<Int, Int>(2) { q1640 -> for (j1640 in 0 until q1640.size) q1640[j1640] = f2(j1640, a1602); 0 + q1640[1] }, stackBuffer<Int, Int>(2) { q1643 -> for (j1643 in 0 until q1643.size) q1643[j1643] = f2(j1643, i1598); a1602 + q1643[1] }).toLong()
                t(o1617.v); t(o1617.w[0] + o1617.w[1] + o1617.w[2])
            }
            l1646@ for (i1646 in 0 until 2) {
                val r1650 = IntArray(3)
                r1650[g(Pair(3, p(1654)).second.toLong(), n(1656).let { if (it == null) continue@l1646; it + i1646 }).toInt() % 3] = (if (c(1661)) 7 else p(1663))
                t(r1650[0] + r1650[1] * 2 + r1650[2] * 3)
                var b1664 = "${stackBuffer<Int, Int>(2) { q1666 -> for (j1666 in 0 until q1666.size) q1666[j1666] = f2(j1666, 7); i1598 + q1666[1] }}-${(n(1670) ?: return a1602)}".length
            }
        } else {
            intArrayOf(4, 5).forEach { i1674 ->
                var b1675 = (n(1677) ?: 2)
            }
        }
        t(n(1681).let { if (it == null) return a1602; it + i1598 })
    }
    val a1686 = f3((p(1689) + p(1690) * 2) % 97, (when (p(1692) % 3) { 0 -> p(1693); 1 -> p(1694); else -> return p(1696) }), "${p(1699)}-${0}".length)
    val a1701 = box(1702).put(s2(a1686, a1686), run { var r1706 = 0; for (j1706 in 0..2) { if (c(1706)) break; r1706 += a1686 }; r1706 % 97 }).v
    return 18
}
val f19: suspend () -> Int = f19@{
    val a1708 = listOf(run { var r1710 = 0; for (j1710 in 0..2) { if (c(1710)) r1710++; r1710 += 6 }; r1710 % 97 }, (if (c(1712) && p(1713) > (sn(1715) ?: return@f19 9)) 9 else 3)).last()
    l1721@ for (i1721 in intArrayOf(3, 4)) {
        if (c(1726)) {
            require(c(1727) || c(1728)) { t(9); 1 }
            try {
                t(stackBuffer<Int, Int>(2) { q1730 -> for (j1730 in 0 until q1730.size) q1730[j1730] = f2(j1730, f3(6, i1721, a1708)); Pair(p(1736), i1721).second + q1730[1] })
                val r1738 = IntArray(3)
                r1738[stackBuffer<Int, Int>(3) { q1739 -> q1739[0] = g(i1721, p(1742)); q1739[q1739.size - 1] += early(p(1744)) { x1743 -> f2(x1743, a1708) }; q1739[0] % 97 } % 3] += f3(a1708, 9, p(1749))
                t(r1738[0] + r1738[1] * 2 + r1738[2] * 3)
            } catch (e: Boom) { t(e.message) } finally { t("f1728") }
            t((n(1752) ?: early(3) { x1753 -> f2(x1753, 1) }))
        } else {
            l1756@ for (i1756 in listOf(1, 2)) {
                require(c(1760) || c(1761)) { t(9); 1 }
                t(stackBuffer<Int, Int>(1) { q1762 -> q1762[0] = f2(a1708, 4); q1762[q1762.size - 1] += (n(1767) ?: i1721); q1762[0] % 97 })
                var b1769 = stackBuffer<Int, Int>(2) { q1770 -> q1770[0] = p(1771); q1770[q1770.size - 1] += 8; q1770[0] % 97 }
            }
        }
    }
    l1773@ for (i1773 in 0 until 2) {
        var b1777 = (if (c(1778) && p(1779) > (n(1780) ?: return@f19 i1773)) p(1785) else i1773)
        if (c(1787)) {
            require(c(1788) || c(1789))
        } else {
            l1789@ for (i1789 in 2 downTo 1) {
                b1777 = intArrayOf(V(i1789).plus2(i1789, p(1798)), run { var r1799 = 0; for (j1799 in 0..2) { if (c(1799)) r1799++; r1799 += i1789 }; r1799 % 97 })[f3(b1777, b1777++, 1) % 2]
                val o1803 = box(1803)
                o1803.v = n(1804)!!
                o1803.w[stackBuffer<Int, Int>(3) { q1805 -> q1805[0] = (if (c(1806) && i1789 > (n(1808) ?: throw Boom("x1809"))) 8 else p(1811)); q1805[q1805.size - 1] += run { if (c(1812)) return@run 0; i1789 }; q1805[0] % 97 } % 3] += n(1816).let { if (it == null) break@l1773; it + b1777 }.toLong()
                t(o1803.v); t(o1803.w[0] + o1803.w[1] + o1803.w[2])
            }
        }
    }
    var b1821 = g(box(1823).put(a1708, 0).v, s(1822))
    19
}
suspend fun f20(): Int {
    intArrayOf(4, 5).forEach { i1826 ->
        t(run { var r1828 = 0; while (r1828 < 9) { r1828 += 4; if (!c(1828)) throw Boom("x1831") }; r1828 })
        val r1833 = IntArray(3)
        r1833[V(n(1835)!!).plus2("${i1826}-${i1826}".length, (if (c(1839)) 3 else 1)) % 3] = stackBuffer<Int, Int>(2) { q1842 -> for (j1842 in 0 until q1842.size) q1842[j1842] = f2(j1842, run { var r1843 = 0; while (r1843 < 9) { r1843 += 4; if (!c(1843)) throw Boom("x1844") }; r1843 }); (n(1846) ?: throw Boom("x1847")) + q1842[1] }
        t(r1833[0] + r1833[1] * 2 + r1833[2] * 3)
        l1848@ for (i1848 in 0 until 3) {
            var b1854 = early(i1848) { x1855 -> f2(x1855, i1848) }
        }
    }
    require(c(1858) || c(1859)) { t(9); 1 }
    val r1859 = IntArray(3)
    r1859[stackBuffer<Int, Int>(2) { q1860 -> for (j1860 in 0 until q1860.size) q1860[j1860] = f2(j1860, stackBuffer<Int, Int>(2) { q1861 -> for (j1861 in 0 until q1861.size) q1861[j1861] = f2(j1861, 8); 3 + q1861[1] }); (try { 8 } catch (e: Boom) { t(e.message); 1 }) + q1860[1] } % 3] = "${4}-${p(1869)}".length
    t(r1859[0] + r1859[1] * 2 + r1859[2] * 3)
    val a1870 = stackBuffer<Int, Int>(1) { q1871 -> q1871[0] = (when (p(1873) % 3) { 0 -> p(1874); 1 -> 6; else -> throw Boom("x1876") }); q1871[q1871.size - 1] += run { if (c(1877)) return@run p(1878); 6 }; q1871[0] % 97 }
    return 20
}
suspend fun f21(): Int {
    val o1880 = box(1880)
    o1880.v = "${8}-${5}".length
    o1880.w[stackBuffer<Int, Int>(1) { q1884 -> q1884[0] = p(1885); q1884[q1884.size - 1] += p(1886); q1884[0] % 97 } % 3] += intArrayOf(p(1888), 2)[2 % 2].toLong()
    t(o1880.v); t(o1880.w[0] + o1880.w[1] + o1880.w[2])
    repeat(3) { i1891 ->
        t(listOf(i1891, p(1895)).last())
        if (c(1896)) {
            try {
                var b1898 = stackBuffer<Int, Int>(2) { q1899 -> for (j1899 in 0 until q1899.size) q1899[j1899] = f2(j1899, 8); p(1901) + q1899[1] }
                var b1902 = (sn(1905) ?: (if (c(1906)) p(1907) else return i1891))
            } catch (e: Boom) { t(e.message) } finally { t("f1897") }
            intArrayOf(4, 5).forEach { i1911 ->
                check(c(1912) || c(1913)) { t(9); 1 }
            }
            l1913@ for (i1913 in 0..(if (c(1914)) 4 else 8) % 3) {
                var b1917 = (try { (if (c(1919)) i1913 else i1891) } catch (e: Boom) { t(e.message); (when (i1913 % 3) { 0 -> p(1924); 1 -> i1913; else -> break@l1913 }) })
            }
        } else {
            var b1929 = stackBuffer<Int, Int>(1) { q1930 -> q1930[0] = p(1931); q1930[q1930.size - 1] += i1891; q1930[0] % 97 }
        }
    }
    val a1933 = listOf(p(1935), 8).last()
    t(s(1938))
    return 21
}
suspend fun f22(): Int {
    val o1939 = box(1939)
    o1939.v = n(1941).let { if (it == null) return 8; it + p(1946) }
    o1939.w[box(1947).put(p(1948), p(1949)).v % 3] += stackBuffer<Int, Int>(2) { q1950 -> for (j1950 in 0 until q1950.size) q1950[j1950] = f2(j1950, (n(1952) ?: throw Boom("x1953"))); stackBuffer<Int, Int>(2) { q1954 -> for (j1954 in 0 until q1954.size) q1954[j1954] = f2(j1954, 9); p(1956) + q1954[1] } + q1950[1] }.toLong()
    t(o1939.v); t(o1939.w[0] + o1939.w[1] + o1939.w[2])
    l1957@ for (i1957 in listOf(1, 2)) {
        val o1960 = box(1960)
        o1960.v = f2("${8}-${i1957}".length, intArrayOf(p(1966), 2)[8 % 2])
        o1960.w[(when (i1957 % 3) { 0 -> p(1971); 1 -> 6; else -> continue@l1957 }) % 3] += g(i1957.toLong(), i1957).toInt().toLong()
        t(o1960.v); t(o1960.w[0] + o1960.w[1] + o1960.w[2])
        val o1979 = box(1979)
        o1979.v += run { if (c(1980)) return@run 5; p(1982) }
        o1979.w[(n(1984) ?: continue@l1957) % 3] += (n(1990) ?: break@l1957).toLong()
        t(o1979.v); t(o1979.w[0] + o1979.w[1] + o1979.w[2])
    }
    val o1994 = box(1994)
    o1994.v += (if (c(1995)) f3(0, 4, p(1999)) else throw Boom("x2002"))
    o1994.w[intArrayOf(p(2005), 9)[p(2007) % 2] % 3] += (n(2009) ?: 3).toLong()
    t(o1994.v); t(o1994.w[0] + o1994.w[1] + o1994.w[2])
    val a2012 = (if (c(2013)) p(2014) else return p(2015))
    return 22
}
val f23: suspend () -> Int = f23@{
    try {
        if (c(2019)) {
            t((try { stackBuffer<Int, Int>(2) { q2022 -> for (j2022 in 0 until q2022.size) q2022[j2022] = f2(j2022, 5); 9 + q2022[1] } } catch (e: Boom) { t(e.message); (n(2026) ?: return@f23 p(2027)) }))
        } else {
            var b2030 = (if (c(2031) && p(2032) > (n(2033) ?: return@f23 6)) 0 else p(2038))
        }
    } catch (e: Boom) { t(e.message) } finally { t("f2018") }
    var i2039 = 0
    l2039@ while (i2039++ < 2) {
        l2040@ for (i2040 in 1..2) {
            var b2044 = run { var r2045 = 0; while (r2045 < 9) { r2045 += 4; if (!c(2045)) continue@l2039 }; r2045 }
        }
        val r2049 = IntArray(3)
        r2049[f3(box(2051).put(i2039, p(2053)).v, "${8}-${p(2056)}".length, (n(2058) ?: return@f23 p(2059))) % 3] += (n(2063) ?: return@f23 4)
        t(r2049[0] + r2049[1] * 2 + r2049[2] * 3)
    }
    t(run { var r2069 = 0; while (r2069 < 9) { r2069 += 4; if (!c(2069)) throw Boom("x2072") }; r2069 })
    t(early(p(2075)) { x2074 -> f2(x2074, p(2076)) })
    23
}
suspend fun f24(): Int {
    val o2077 = box(2077)
    o2077.v += run { var r2078 = 0; for (j2078 in 0..2) { if (c(2078)) break; r2078 += p(2079) }; r2078 % 97 }
    o2077.w[intArrayOf(5, 1)[7 % 2] % 3] += n(2084)!!.toLong()
    t(o2077.v); t(o2077.w[0] + o2077.w[1] + o2077.w[2])
    if (c(2085)) {
        val r2086 = IntArray(3)
        r2086[box(2087).sput(4).v % 3] += g(stackBuffer<Int, Int>(2) { q2090 -> for (j2090 in 0 until q2090.size) q2090[j2090] = f2(j2090, p(2091)); p(2092) + q2090[1] }, s(2089))
        t(r2086[0] + r2086[1] * 2 + r2086[2] * 3)
    } else {
        val a2093 = (n(2095) ?: 4)
    }
    l2098@ for (i2098 in 1..2) {
        t(stackBuffer<Int, Int>(2) { q2103 -> q2103[0] = p(2104); q2103[q2103.size - 1] += p(2105); q2103[0] % 97 })
    }
    l2106@ for (i2106 in 0..stackBuffer<Int, Int>(2) { q2107 -> for (j2107 in 0 until q2107.size) q2107[j2107] = f2(j2107, 4); 7 + q2107[1] } % 3) {
        require(c(2110) || c(2111))
        l2111@ for (i2111 in 1..3) {
            try {
                var b2116 = listOf((when (0 % 3) { 0 -> i2106; 1 -> p(2121); else -> return p(2122) }), (n(2126) ?: i2106)).last()
            } catch (e: Boom) { t(e.message) } finally { t("f2115") }
            var b2128 = intArrayOf((if (c(2130) && p(2131) > (n(2132) ?: return i2106)) p(2136) else p(2137)), listOf(i2111, 9).last())[listOf(i2111, i2111).last() % 2]
        }
        val a2144 = g((when (p(2147) % 3) { 0 -> i2106; 1 -> p(2149); else -> break@l2106 }), (n(2154) ?: break@l2106))
    }
    return 24
}
suspend fun f25(): Int {
    times(2) { i2159 ->
        if (c(2160)) {
            val a2161 = (if (c(2162)) box(2163).put(i2159, 2).v else (n(2167) ?: return i2159))
            require(c(2171) || c(2172)) { t(9); 1 }
        } else {
            val a2172 = Pair(i2159, i2159).second
        }
        val o2176 = box(2176)
        o2176.v += f2(p(2178), p(2179))
        o2176.w[box(2180).put(n(2181)!!, (n(2183) ?: return i2159)).v % 3] += stackBuffer<Int, Int>(3) { q2187 -> q2187[0] = i2159; q2187[q2187.size - 1] += p(2189); q2187[0] % 97 }.toLong()
        t(o2176.v); t(o2176.w[0] + o2176.w[1] + o2176.w[2])
    }
    if (c(2190)) {
        var i2191 = 0
        l2191@ while (i2191++ < 3) {
            require(c(2192) || c(2193))
            val a2193 = stackBuffer<Int, Int>(2) { q2194 -> for (j2194 in 0 until q2194.size) q2194[j2194] = f2(j2194, stackBuffer<Int, Int>(2) { q2195 -> for (j2195 in 0 until q2195.size) q2195[j2195] = f2(j2195, 4); p(2197) + q2195[1] }); (6 + 6 * 2) % 97 + q2194[1] }
        }
        var b2201 = (if (c(2202)) (n(2204) ?: throw Boom("x2208")) else return 1)
        repeat(3) { i2213 ->
            require(c(2214) || c(2215))
        }
    } else {
        val a2215 = box(2216).put(5, 8).v
    }
    try {
        l2220@ for (i2220 in intArrayOf(3, 4)) {
            if (c(2223)) {
                val r2224 = IntArray(3)
                r2224[f2(4, i2220) % 3] += stackBuffer<Int, Int>(2) { q2228 -> for (j2228 in 0 until q2228.size) q2228[j2228] = f2(j2228, 5); 5 + q2228[1] }
                t(r2224[0] + r2224[1] * 2 + r2224[2] * 3)
                t(g(p(2233), s(2232)))
            } else {
                var b2234 = chk(c(2235), listOf(9, p(2238)).last()) { "m2235" }
            }
        }
        var b2239 = (if (c(2240)) s2(1, p(2243)) else throw Boom("x2246"))
        l2248@ for (i2248 in 1..3) {
            var b2252 = (if (c(2253)) Pair(5, b2239).second else continue@l2248)
            t(run { var r2262 = 0; while (r2262 < 9) { r2262 += 4; if (!c(2262)) break@l2248 }; r2262 })
            if (c(2266)) {
                val a2267 = stackBuffer<Int, Int>(2) { q2268 -> for (j2268 in 0 until q2268.size) q2268[j2268] = f2(j2268, b2239); b2252 + q2268[1] }
                require(c(2271) || c(2272)) { t(9); 1 }
            } else {
                val a2272 = (n(2274) ?: throw Boom("x2278"))
            }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f2219") }
    t(n(2280)!!)
    return 25
}
suspend fun f26(): Int {
    l2281@ for (i2281 in intArrayOf(3, 4)) {
        val a2285 = box(2286).sput(2).v
        var b2288 = f3((try { i2281 } catch (e: Boom) { t(e.message); i2281 }), early(6) { x2293 -> f2(x2293, p(2295)) }, (n(2297) ?: 1))
    }
    t(g((try { p(2303) } catch (e: Boom) { t(e.message); 5 }).toLong(), stackBuffer<Int, Int>(3) { q2305 -> q2305[0] = 6; q2305[q2305.size - 1] += 4; q2305[0] % 97 }).toInt())
    var i2308 = 0
    l2308@ while (i2308++ < 2) {
        times(3) { i2309 ->
            val a2310 = (if (c(2311) && n(2313).let { if (it == null) continue@l2308; it + 4 } > (n(2318) ?: return 4)) stackBuffer<Int, Int>(2) { q2323 -> for (j2323 in 0 until q2323.size) q2323[j2323] = f2(j2323, i2309); i2308 + q2323[1] } else early(i2309) { x2326 -> f2(x2326, 9) })
        }
        l2329@ for (i2329 in 1..3) {
            l2336@ for (i2336 in 0 until 2) {
                t((if (c(2343) && i2308 > (n(2345) ?: throw Boom("x2348"))) i2336 else i2329))
            }
        }
        val a2351 = g(0.toLong(), p(2354)).toInt()
    }
    var b2355 = g(p(2357), s(2356))
    return 26
}
val f27: suspend () -> Int = f27@{
    t(f2(9, 5))
    l2362@ for (i2362 in 3 downTo 1) {
        l2366@ for (i2366 in 3 downTo 1) {
            var i2370 = 0
            l2370@ while (i2370++ < 2) {
                var b2371 = stackBuffer<Int, Int>(2) { q2372 -> q2372[0] = i2366; q2372[q2372.size - 1] += p(2374); q2372[0] % 97 }
            }
            val o2375 = box(2375)
            o2375.v = Pair(i2366, p(2378)).second
            o2375.w[box(2379).put((when (p(2381) % 3) { 0 -> i2366; 1 -> 0; else -> throw Boom("x2386") }), (6 + p(2389) * 2) % 97).v % 3] += (n(2391) ?: return@f27 i2362).toLong()
            t(o2375.v); t(o2375.w[0] + o2375.w[1] + o2375.w[2])
            val r2396 = IntArray(3)
            r2396[stackBuffer<Int, Int>(1) { q2397 -> q2397[0] = n(2399).let { if (it == null) throw Boom("x2400"); it + p(2401) }; q2397[q2397.size - 1] += (if (c(2402)) i2362 else throw Boom("x2404")); q2397[0] % 97 } % 3] += (if (c(2405) && i2362 > (n(2407) ?: return@f27 i2362)) 7 else i2362)
            t(r2396[0] + r2396[1] * 2 + r2396[2] * 3)
        }
    }
    l2413@ for (i2413 in 1..3) {
        if (c(2417)) {
            val o2418 = box(2418)
            o2418.v = (try { (n(2421) ?: continue@l2413) } catch (e: Boom) { t(e.message); intArrayOf(p(2426), i2413)[p(2428) % 2] })
            o2418.w[box(2429).put(p(2430), i2413).v % 3] += (n(2433) ?: p(2434)).toLong()
            t(o2418.v); t(o2418.w[0] + o2418.w[1] + o2418.w[2])
            if (c(2435)) {
                val r2436 = IntArray(3)
                r2436[Pair(p(2438), i2413).second % 3] = (box(2441).put(i2413, p(2443)).v + (n(2445) ?: continue@l2413) * 2) % 97
                t(r2436[0] + r2436[1] * 2 + r2436[2] * 3)
                val o2449 = box(2449)
                o2449.v = n(2450)!!
                o2449.w[listOf(stackBuffer<Int, Int>(3) { q2452 -> q2452[0] = i2413; q2452[q2452.size - 1] += p(2454); q2452[0] % 97 }, intArrayOf(i2413, 1)[p(2458) % 2]).last() % 3] += chk(c(2459), 3) { "m2459" }.toLong()
                t(o2449.v); t(o2449.w[0] + o2449.w[1] + o2449.w[2])
            } else {
                val r2461 = IntArray(3)
                r2461[listOf(run { if (c(2463)) return@run p(2464); p(2465) }, (if (c(2466)) 2 else return@f27 9)).last() % 3] = stackBuffer<Int, Int>(2) { q2471 -> for (j2471 in 0 until q2471.size) q2471[j2471] = f2(j2471, i2413); p(2473) + q2471[1] }
                t(r2461[0] + r2461[1] * 2 + r2461[2] * 3)
            }
        } else {
            l2474@ for (i2474 in 0..box(2475).put(i2413, p(2477)).v % 3) {
                require(c(2478) || c(2479)) { t(9); 1 }
                val a2479 = chk(c(2480), (n(2482) ?: continue@l2413)) { "m2480" }
                val r2486 = IntArray(3)
                r2486[stackBuffer<Int, Int>(1) { q2487 -> q2487[0] = p(2488); q2487[q2487.size - 1] += i2413; q2487[0] % 97 } % 3] += (when (run { var r2491 = 0; for (j2491 in 0..1) { if (c(2491)) r2491++; r2491 += p(2492) }; r2491 % 97 } % 3) { 0 -> run { var r2493 = 0; while (r2493 < 9) { r2493 += 4; if (!c(2493)) return@f27 p(2494) }; r2493 }; 1 -> f3(4, p(2499), p(2500)); else -> return@f27 p(2504) })
                t(r2486[0] + r2486[1] * 2 + r2486[2] * 3)
            }
        }
        val o2505 = box(2505)
        o2505.v += stackBuffer<Int, Int>(2) { q2506 -> for (j2506 in 0 until q2506.size) q2506[j2506] = f2(j2506, n(2508).let { if (it == null) throw Boom("x2509"); it + 2 }); n(2511)!! + q2506[1] }
        o2505.w[n(2512)!! % 3] += n(2514).let { if (it == null) continue@l2413; it + 5 }.toLong()
        t(o2505.v); t(o2505.w[0] + o2505.w[1] + o2505.w[2])
        if (c(2519)) {
            l2520@ for (i2520 in intArrayOf(3, 4)) {
                val a2524 = (if (c(2525) && p(2526) > (n(2527) ?: continue@l2520)) p(2531) else i2520)
            }
            try {
                val a2534 = box(2535).put(i2413, p(2537)).v
                val r2538 = IntArray(3)
                r2538["${6}-${i2413}".length % 3] += (n(2543) ?: return@f27 p(2545))
                t(r2538[0] + r2538[1] * 2 + r2538[2] * 3)
                var b2547 = (n(2549) ?: throw Boom("x2552"))
            } catch (e: Boom) { t(e.message) } finally { t("f2533") }
        } else {
            val a2553 = run { if (c(2554)) return@run run { var r2555 = 0; while (r2555 < 9) { r2555 += 4; if (!c(2555)) return@f27 9 }; r2555 }; (if (c(2559) && i2413 > (n(2561) ?: return@f27 p(2563))) i2413 else p(2566)) }
        }
    }
    l2567@ for (i2567 in 0..g(p(2569), s(2568)) % 3) {
        val a2570 = stackBuffer<Int, Int>(2) { q2571 -> q2571[0] = (if (c(2572)) i2567 else 7); q2571[q2571.size - 1] += intArrayOf(p(2576), i2567)[7 % 2]; q2571[0] % 97 }
        val r2579 = IntArray(3)
        r2579[stackBuffer<Int, Int>(1) { q2580 -> q2580[0] = p(2581); q2580[q2580.size - 1] += p(2582); q2580[0] % 97 } % 3] += stackBuffer<Int, Int>(2) { q2583 -> for (j2583 in 0 until q2583.size) q2583[j2583] = f2(j2583, a2570); i2567 + q2583[1] }
        t(r2579[0] + r2579[1] * 2 + r2579[2] * 3)
    }
    27
}
suspend fun f28(): Int {
    val a2586 = f2(stackBuffer<Int, Int>(2) { q2588 -> for (j2588 in 0 until q2588.size) q2588[j2588] = f2(j2588, p(2589)); p(2590) + q2588[1] }, s(2591))
    t((0 + a2586 * 2) % 97)
    if (c(2596)) {
        if (c(2597)) {
            var i2598 = 0
            l2598@ while (i2598++ < 2) {
                val o2599 = box(2599)
                o2599.v = chk(c(2600), i2598) { "m2600" }
                o2599.w[f3(i2598, a2586, 2) % 3] += (n(2607) ?: i2598).toLong()
                t(o2599.v); t(o2599.w[0] + o2599.w[1] + o2599.w[2])
            }
            var b2610 = f3(p(2612), a2586, 0)
            l2615@ for (i2615 in 1..2) {
                var b2620 = box(2621).sput(a2586).v
                val a2623 = (if (c(2624)) p(2625) else p(2626))
            }
        } else {
            val o2627 = box(2627)
            o2627.v = n(2629).let { if (it == null) return p(2631); it + p(2635) }
            o2627.w[(p(2637) + 9 * 2) % 97 % 3] += (if (c(2639)) 7 else 5).toLong()
            t(o2627.v); t(o2627.w[0] + o2627.w[1] + o2627.w[2])
        }
        if (c(2642)) {
            val a2643 = (n(2645) ?: throw Boom("x2649"))
            val o2651 = box(2651)
            o2651.v = g((a2586 + a2643 * 2) % 97, s2(p(2657), p(2658)))
            o2651.w[n(2659)!! % 3] += stackBuffer<Int, Int>(2) { q2660 -> for (j2660 in 0 until q2660.size) q2660[j2660] = f2(j2660, p(2661)); a2586 + q2660[1] }.toLong()
            t(o2651.v); t(o2651.w[0] + o2651.w[1] + o2651.w[2])
            if (c(2663)) {
                val r2664 = IntArray(3)
                r2664[(n(2666) ?: stackBuffer<Int, Int>(2) { q2668 -> for (j2668 in 0 until q2668.size) q2668[j2668] = f2(j2668, p(2669)); p(2670) + q2668[1] }) % 3] = (n(2672) ?: throw Boom("x2676"))
                t(r2664[0] + r2664[1] * 2 + r2664[2] * 3)
                val r2678 = IntArray(3)
                r2678[stackBuffer<Int, Int>(3) { q2679 -> q2679[0] = stackBuffer<Int, Int>(3) { q2680 -> q2680[0] = 4; q2680[q2680.size - 1] += 1; q2680[0] % 97 }; q2679[q2679.size - 1] += Pair(2, p(2685)).second; q2679[0] % 97 } % 3] = (a2643 + a2643 * 2) % 97
                t(r2678[0] + r2678[1] * 2 + r2678[2] * 3)
                var b2689 = stackBuffer<Int, Int>(2) { q2690 -> for (j2690 in 0 until q2690.size) q2690[j2690] = f2(j2690, a2586); p(2692) + q2690[1] }
            } else {
                t((if (c(2694)) s2(0, 4) else throw Boom("x2700")))
            }
        } else {
            val a2702 = s(2703)
        }
        var i2704 = 0
        l2704@ while (i2704++ < 2) {
            check(c(2705) || c(2706)) { t(9); 1 }
        }
    } else {
        var b2706 = f3(stackBuffer<Int, Int>(2) { q2708 -> q2708[0] = 0; q2708[q2708.size - 1] += a2586; q2708[0] % 97 }, s(2711), "${p(2713)}-${3}".length)
    }
    l2715@ for (i2715 in 0 until 2) {
        check(c(2722) || c(2723)) { t(9); 1 }
        l2723@ for (i2723 in listOf(1, 2)) {
            t(V(i2723).plus2(p(2730), i2723))
            val a2732 = run { if (c(2733)) return@run early(a2586) { x2734 -> f2(x2734, 6) }; f3(i2723, 5, p(2740)) }
        }
        l2741@ for (i2741 in 1..3) {
            var b2745 = stackBuffer<Int, Int>(3) { q2746 -> q2746[0] = p(2747); q2746[q2746.size - 1] += p(2748); q2746[0] % 97 }
            repeat(2) { i2749 ->
                val a2750 = (try { stackBuffer<Int, Int>(2) { q2752 -> q2752[0] = i2715; q2752[q2752.size - 1] += b2745; q2752[0] % 97 } } catch (e: Boom) { t(e.message); box(2755).put(0, b2745).v })
            }
            val r2758 = IntArray(3)
            r2758[(n(2760) ?: run { var r2761 = 0; while (r2761 < 9) { r2761 += 4; if (!c(2761)) return p(2762) }; r2761 }) % 3] += (n(2766) ?: return b2745)
            t(r2758[0] + r2758[1] * 2 + r2758[2] * 3)
        }
    }
    return 28
}
suspend fun f29(): Int {
    l2771@ for (i2771 in intArrayOf(3, 4)) {
        var b2775 = f3((if (c(2777)) i2771 else throw Boom("x2781")), (when (4 % 3) { 0 -> p(2784); 1 -> 3; else -> continue@l2771 }), f3(p(2790), 7, p(2792)))
        l2793@ for (i2793 in intArrayOf(3, 4)) {
            l2797@ for (i2797 in 0 until 3) {
                t((n(2803) ?: return i2797))
            }
            if (c(2807)) {
                val r2808 = IntArray(3)
                r2808[run { if (c(2809)) return@run i2771; i2793 } % 3] = f2(b2775, p(2814))
                t(r2808[0] + r2808[1] * 2 + r2808[2] * 3)
                val r2815 = IntArray(3)
                r2815[(n(2817) ?: return b2775) % 3] += box(2821).put(Pair(6, i2793).second, stackBuffer<Int, Int>(1) { q2825 -> q2825[0] = i2793; q2825[q2825.size - 1] += p(2827); q2825[0] % 97 }).v
                t(r2815[0] + r2815[1] * 2 + r2815[2] * 3)
                t(intArrayOf(i2793, b2775)[4 % 2])
            } else {
                val o2833 = box(2833)
                o2833.v += chk(c(2834), i2793) { "m2834" }
                o2833.w[early(g(0, i2793)) { x2836 -> f2(x2836, stackBuffer<Int, Int>(2) { q2840 -> for (j2840 in 0 until q2840.size) q2840[j2840] = f2(j2840, i2771); b2775 + q2840[1] }) } % 3] += "${(n(2845) ?: return p(2846))}-${run { if (c(2849)) return@run b2775; p(2851) }}".length.toLong()
                t(o2833.v); t(o2833.w[0] + o2833.w[1] + o2833.w[2])
            }
        }
        val o2852 = box(2852)
        o2852.v += (try { g(p(2855).toLong(), b2775).toInt() } catch (e: Boom) { t(e.message); (n(2858) ?: return i2771) })
        o2852.w[chk(c(2862), (when (p(2864) % 3) { 0 -> b2775; 1 -> 0; else -> return p(2867) })) { "m2862" } % 3] += intArrayOf(b2775, p(2872))[8 % 2].toLong()
        t(o2852.v); t(o2852.w[0] + o2852.w[1] + o2852.w[2])
    }
    var b2874 = V(stackBuffer<Int, Int>(2) { q2876 -> q2876[0] = p(2877); q2876[q2876.size - 1] += p(2878); q2876[0] % 97 }).plus2(run { if (c(2879)) return@run 8; p(2881) }, (n(2883) ?: 0))
    intArrayOf(4, 5).forEach { i2885 ->
        l2886@ for (i2886 in intArrayOf(3, 4)) {
            t(stackBuffer<Int, Int>(2) { q2892 -> for (j2892 in 0 until q2892.size) q2892[j2892] = f2(j2892, "${5}-${b2874}".length); "${b2874}-${3}".length + q2892[1] })
        }
        val r2899 = IntArray(3)
        r2899[stackBuffer<Int, Int>(2) { q2900 -> for (j2900 in 0 until q2900.size) q2900[j2900] = f2(j2900, (n(2902) ?: throw Boom("x2903"))); g(i2885, i2885) + q2900[1] } % 3] = stackBuffer<Int, Int>(3) { q2907 -> q2907[0] = box(2908).put(b2874, 0).v; q2907[q2907.size - 1] += run { var r2911 = 0; while (r2911 < 9) { r2911 += 4; if (!c(2911)) throw Boom("x2912") }; r2911 }; q2907[0] % 97 }
        t(r2899[0] + r2899[1] * 2 + r2899[2] * 3)
        if (c(2913)) {
            var b2914 = n(2915)!!
            var i2916 = 0
            l2916@ while (i2916++ < 3) {
                t(stackBuffer<Int, Int>(2) { q2918 -> for (j2918 in 0 until q2918.size) q2918[j2918] = f2(j2918, i2885); p(2920) + q2918[1] })
                val r2921 = IntArray(3)
                r2921[(n(2923) ?: i2916) % 3] = g(f2(b2874, run { b2874 = i2916; b2874 + 1 }), listOf(i2885, b2914).last())
                t(r2921[0] + r2921[1] * 2 + r2921[2] * 3)
            }
            val a2931 = run { var r2932 = 0; for (j2932 in 0..1) { if (c(2932)) continue; r2932 += b2914 }; r2932 % 97 }
        } else {
            t(stackBuffer<Int, Int>(2) { q2935 -> for (j2935 in 0 until q2935.size) q2935[j2935] = f2(j2935, b2874); p(2937) + q2935[1] })
        }
    }
    var b2938 = run { if (c(2939)) return@run p(2940); 1 }
    pause()
    return 29
}
suspend fun f30(): Int {
    l2942@ for (i2942 in intArrayOf(3, 4)) {
        l2949@ for (i2949 in 0..stackBuffer<Int, Int>(2) { q2950 -> for (j2950 in 0 until q2950.size) q2950[j2950] = f2(j2950, p(2951)); 3 + q2950[1] } % 3) {
            val a2953 = (if (c(2954)) p(2955) else return i2942)
            var b2959 = n(2961).let { if (it == null) throw Boom("x2964"); it + i2949 }
        }
    }
    var b2966 = run { if (c(2967)) return@run f2(6, p(2970)); f3(4, p(2973), p(2974)) }
    b2966 += chk(c(2976), (if (c(2977) && 8 > (sn(2980) ?: return p(2981))) b2966 else b2966)) { "m2976" }
    t(n(2987)!!)
    return 30
}
val f31: suspend () -> Int = f31@{
    val a2988 = box(2989).put(p(2990), p(2991)).v
    if (c(2992)) {
        try {
            intArrayOf(4, 5).forEach { i2994 ->
                val a2995 = (run { var r2997 = 0; while (r2997 < 9) { r2997 += 4; if (!c(2997)) throw Boom("x3000") }; r2997 } + stackBuffer<Int, Int>(2) { q3001 -> q3001[0] = i2994; q3001[q3001.size - 1] += 8; q3001[0] % 97 } * 2) % 97
            }
            require(c(3004) || c(3005)) { t(9); 1 }
        } catch (e: Boom) { t(e.message) } finally { t("f2993") }
        val a3005 = stackBuffer<Int, Int>(2) { q3006 -> for (j3006 in 0 until q3006.size) q3006[j3006] = f2(j3006, 0); a2988 + q3006[1] }
    } else {
        if (c(3009)) {
            val a3010 = stackBuffer<Int, Int>(2) { q3011 -> for (j3011 in 0 until q3011.size) q3011[j3011] = f2(j3011, a2988); a2988 + q3011[1] }
        } else {
            var b3014 = intArrayOf(stackBuffer<Int, Int>(3) { q3016 -> q3016[0] = 0; q3016[q3016.size - 1] += p(3018); q3016[0] % 97 }, run { var r3019 = 0; while (r3019 < 9) { r3019 += 4; if (!c(3019)) return@f31 p(3020) }; r3019 })[intArrayOf(a2988, 4)[a2988 % 2] % 2]
        }
    }
    l3027@ for (i3027 in intArrayOf(3, 4)) {
        l3031@ for (i3031 in 0 until 2) {
            l3034@ for (i3034 in 0.."${i3031}-${i3027}".length % 3) {
                val a3038 = (if (c(3039) && i3027 > (n(3041) ?: continue@l3027)) i3034 else 8)
                t(f2(a3038, p(3050)))
            }
        }
        l3051@ for (i3051 in 1..2) {
            try {
                val a3056 = (if (c(3057)) (if (c(3058) && p(3059) > (n(3060) ?: return@f31 4)) a2988 else a2988) else return@f31 i3027)
                var b3070 = box(3071).put(p(3072), i3051).v
            } catch (e: Boom) { t(e.message) }
            val a3074 = (try { p(3076) } catch (e: Boom) { t(e.message); i3027 })
        }
    }
    check(c(3078) || c(3079))
    31
}
suspend fun f32(): Int {
    t(box(3080).sput(p(3081)).v)
    var b3082 = g(run { var r3084 = 0; while (r3084 < 9) { r3084 += 4; if (!c(3084)) return p(3085) }; r3084 }, s(3083))
    require(c(3088) || c(3089)) { t(9); 1 }
    l3089@ for (i3089 in 1..3) {
        t(f2(5, p(3100)))
    }
    return 32
}
suspend fun f33(): Int {
    val a3101 = (n(3103) ?: return p(3106))
    l3109@ for (i3109 in 0 until 2) {
        val o3119 = box(3119)
        o3119.v = box(3120).sput(stackBuffer<Int, Int>(2) { q3121 -> for (j3121 in 0 until q3121.size) q3121[j3121] = f2(j3121, i3109); i3109 + q3121[1] }).v
        o3119.w[stackBuffer<Int, Int>(2) { q3124 -> for (j3124 in 0 until q3124.size) q3124[j3124] = f2(j3124, a3101); a3101 + q3124[1] } % 3] += stackBuffer<Int, Int>(2) { q3127 -> q3127[0] = box(3128).put(a3101, 4).v; q3127[q3127.size - 1] += n(3132).let { if (it == null) throw Boom("x3133"); it + i3109 }; q3127[0] % 97 }.toLong()
        t(o3119.v); t(o3119.w[0] + o3119.w[1] + o3119.w[2])
        l3135@ for (i3135 in 0 until 3) {
            if (c(3139)) {
                val r3140 = IntArray(3)
                r3140[box(3141).put(n(3143).let { if (it == null) continue@l3135; it + a3101 }, (if (c(3148)) p(3149) else p(3150))).v % 3] = f3(i3135, 9, 2)
                t(r3140[0] + r3140[1] * 2 + r3140[2] * 3)
            } else {
                val a3155 = (if (c(3156) && f3(a3101, a3101, 8) > (n(3161) ?: continue@l3109)) (if (c(3166)) i3135 else break@l3109) else early(4) { x3171 -> f2(x3171, i3109) })
            }
        }
        repeat(2) { i3174 ->
            l3175@ for (i3175 in 2 downTo 1) {
                check(c(3179) || c(3180))
                val a3180 = stackBuffer<Int, Int>(2) { q3181 -> for (j3181 in 0 until q3181.size) q3181[j3181] = f2(j3181, "${i3109}-${a3101}".length); (if (c(3185)) i3109 else throw Boom("x3187")) + q3181[1] }
                require(c(3188) || c(3189)) { t(9); 1 }
            }
            intArrayOf(4, 5).forEach { i3189 ->
                t(run { if (c(3191)) return@run stackBuffer<Int, Int>(3) { q3192 -> q3192[0] = a3101; q3192[q3192.size - 1] += 6; q3192[0] % 97 }; (when (p(3196) % 3) { 0 -> p(3197); 1 -> i3109; else -> break@l3109 }) })
            }
        }
    }
    t((when ((n(3205) ?: return p(3208)) % 3) { 0 -> (n(3211) ?: return a3101); 1 -> f2(p(3217), 4); else -> return p(3222) }))
    require(c(3223) || c(3224)) { t(9); 1 }
    return 33
}
suspend fun f34(): Int {
    var b3224 = stackBuffer<Int, Int>(2) { q3225 -> for (j3225 in 0 until q3225.size) q3225[j3225] = f2(j3225, stackBuffer<Int, Int>(3) { q3226 -> q3226[0] = p(3227); q3226[q3226.size - 1] += 4; q3226[0] % 97 }); stackBuffer<Int, Int>(3) { q3229 -> q3229[0] = 6; q3229[q3229.size - 1] += p(3231); q3229[0] % 97 } + q3225[1] }
    t(s2(b3224, b3224))
    try {
        var b3237 = g(f3(b3224, b3224++, 0), n(3242).let { if (it == null) return 7; it + 7 })
        try {
            t(stackBuffer<Int, Int>(1) { q3250 -> q3250[0] = (p(3252) + p(3253) * 2) % 97; q3250[q3250.size - 1] += (b3224 + p(3256) * 2) % 97; q3250[0] % 97 })
        } catch (e: Boom) { t(e.message) } finally { t("f3248") }
    } catch (e: Boom) { t(e.message) }
    l3257@ for (i3257 in 0..g(p(3259), b3224) % 3) {
        val a3261 = (intArrayOf(i3257, b3224)[5 % 2] + (if (c(3267) && p(3268) > (n(3269) ?: throw Boom("x3273"))) i3257 else b3224) * 2) % 97
        if (c(3276)) {
            var b3277 = listOf(a3261, a3261).last()
        } else {
            t((try { f3(b3224, b3224++, a3261) } catch (e: Boom) { t(e.message); g(1.toLong(), p(3287)).toInt() }))
        }
        val a3288 = g((if (c(3290)) b3224 else p(3292)), s(3289))
    }
    return 34
}
val f35: suspend () -> Int = f35@{
    l3293@ for (i3293 in 1..3) {
        val a3297 = (if (c(3298) && (n(3300) ?: i3293) > (n(3302) ?: return@f35 i3293)) n(3307)!! else listOf(i3293, i3293).last())
    }
    val o3311 = box(3311)
    o3311.v = g(6.toLong(), p(3314)).toInt()
    o3311.w[(if (c(3315)) (n(3317) ?: p(3318)) else return@f35 4) % 3] += f3(p(3324), 9, 7).toLong()
    t(o3311.v); t(o3311.w[0] + o3311.w[1] + o3311.w[2])
    val o3327 = box(3327)
    o3327.v += "${(p(3330) + 4 * 2) % 97}-${stackBuffer<Int, Int>(2) { q3332 -> for (j3332 in 0 until q3332.size) q3332[j3332] = f2(j3332, p(3333)); 5 + q3332[1] }}".length
    o3327.w[(n(3336) ?: return@f35 6) % 3] += (n(3341) ?: p(3342)).toLong()
    t(o3327.v); t(o3327.w[0] + o3327.w[1] + o3327.w[2])
    try {
        if (c(3344)) {
            l3345@ for (i3345 in 0 until 2) {
                t(n(3351).let { if (it == null) break@l3345; it + p(3356) })
                val a3357 = (if (c(3358) && i3345 > (n(3360) ?: return@f35 1)) p(3364) else 7)
                val a3366 = run { if (c(3367)) return@run listOf(9, p(3370)).last(); (n(3372) ?: continue@l3345) }
            }
            try {
                val a3377 = ((n(3380) ?: throw Boom("x3383")) + stackBuffer<Int, Int>(2) { q3384 -> for (j3384 in 0 until q3384.size) q3384[j3384] = f2(j3384, p(3385)); 0 + q3384[1] } * 2) % 97
            } catch (e: Boom) { t(e.message) } finally { t("f3376") }
        } else {
            l3387@ for (i3387 in 0..stackBuffer<Int, Int>(2) { q3388 -> for (j3388 in 0 until q3388.size) q3388[j3388] = f2(j3388, 9); 8 + q3388[1] } % 3) {
                check(c(3391) || c(3392))
            }
        }
    } catch (e: Boom) { t(e.message) }
    35
}
suspend fun f36(): Int {
    l3392@ for (i3392 in 0 until 3) {
        l3397@ for (i3397 in 2 downTo 1) {
            if (c(3401)) {
                t(sn(3405).let { if (it == null) return i3397; it + 7 })
                val o3410 = box(3410)
                o3410.v += (n(3412) ?: throw Boom("x3416"))
                o3410.w[((n(3420) ?: i3397) + V(i3397).plus2(0, 9) * 2) % 97 % 3] += run { if (c(3427)) return@run p(3428); i3392 }.toLong()
                t(o3410.v); t(o3410.w[0] + o3410.w[1] + o3410.w[2])
                t(n(3431)!!)
            } else {
                var b3432 = (sn(3435) ?: break@l3397)
            }
            val r3439 = IntArray(3)
            r3439[f2((n(3442) ?: 4), (if (c(3445)) i3392 else i3392)) % 3] += stackBuffer<Int, Int>(2) { q3448 -> for (j3448 in 0 until q3448.size) q3448[j3448] = f2(j3448, run { var r3449 = 0; while (r3449 < 9) { r3449 += 4; if (!c(3449)) throw Boom("x3450") }; r3449 }); listOf(i3397, 4).last() + q3448[1] }
            t(r3439[0] + r3439[1] * 2 + r3439[2] * 3)
            l3454@ for (i3454 in 1..3) {
                require(c(3458) || c(3459)) { t(9); 1 }
            }
        }
        var i3459 = 0
        l3459@ while (i3459++ < 2) {
            if (c(3460)) {
                var b3461 = (n(3463) ?: continue@l3459)
                val a3469 = run { if (c(3470)) return@run i3392; b3461 }
                b3461 += "${i3459}-${7}".length
            } else {
                t(n(3479).let { if (it == null) break@l3392; it + i3459 })
            }
        }
    }
    l3486@ for (i3486 in 0 until 3) {
        val r3490 = IntArray(3)
        r3490[(if (c(3491)) p(3492) else return p(3494)) % 3] = (sn(3498) ?: continue@l3486)
        t(r3490[0] + r3490[1] * 2 + r3490[2] * 3)
        repeat(2) { i3503 ->
            l3504@ for (i3504 in 0..n(3506).let { if (it == null) continue@l3486; it + i3486 } % 3) {
                val o3511 = box(3511)
                o3511.v = g(listOf(i3503, i3504).last(), (try { i3486 } catch (e: Boom) { t(e.message); i3486 }))
                o3511.w[(if (c(3519) && i3504 > (n(3521) ?: break@l3486)) 3 else i3504) % 3] += listOf(i3503, i3503).last().toLong()
                t(o3511.v); t(o3511.w[0] + o3511.w[1] + o3511.w[2])
                var b3530 = intArrayOf(p(3532), 7)[i3486 % 2]
            }
            l3535@ for (i3535 in 0 until 2) {
                var b3539 = run { var r3540 = 0; for (j3540 in 0..1) { if (c(3540)) r3540++; r3540 += listOf(i3535, i3503).last() }; r3540 % 97 }
                val o3544 = box(3544)
                o3544.v += g(5.toLong(), b3539).toInt()
                o3544.w[(n(3549) ?: (if (c(3550)) i3535 else i3486)) % 3] += stackBuffer<Int, Int>(2) { q3553 -> q3553[0] = 3; q3553[q3553.size - 1] += i3486; q3553[0] % 97 }.toLong()
                t(o3544.v); t(o3544.w[0] + o3544.w[1] + o3544.w[2])
                val a3556 = (n(3558) ?: (n(3560) ?: continue@l3486))
            }
            var b3564 = run { var r3565 = 0; for (j3565 in 0..2) { if (c(3565)) continue; r3565 += run { var r3566 = 0; for (j3566 in 0..2) { if (c(3566)) break; r3566 += p(3567) }; r3566 % 97 } }; r3565 % 97 }
        }
        val r3568 = IntArray(3)
        r3568[n(3570).let { if (it == null) continue@l3486; it + 2 } % 3] += stackBuffer<Int, Int>(3) { q3577 -> q3577[0] = i3486; q3577[q3577.size - 1] += p(3579); q3577[0] % 97 }
        t(r3568[0] + r3568[1] * 2 + r3568[2] * 3)
    }
    var b3580 = run { var r3581 = 0; while (r3581 < 9) { r3581 += 4; if (!c(3581)) return p(3583) }; r3581 }
    val o3586 = box(3586)
    o3586.v += s(3587)
    o3586.w[(when (5 % 3) { 0 -> 9; 1 -> b3580; else -> throw Boom("x3594") }) % 3] += f2(b3580, run { b3580 = f2(b3580, run { b3580 = 5; b3580 + 1 }); b3580 + 1 }).toLong()
    t(o3586.v); t(o3586.w[0] + o3586.w[1] + o3586.w[2])
    return 36
}
suspend fun f37(): Int {
    val a3598 = run { var r3599 = 0; for (j3599 in 0..1) { if (c(3599)) r3599++; r3599 += (n(3601) ?: 5) }; r3599 % 97 }
    val a3603 = Pair(stackBuffer<Int, Int>(2) { q3605 -> for (j3605 in 0 until q3605.size) q3605[j3605] = f2(j3605, a3598); p(3607) + q3605[1] }, run { var r3608 = 0; for (j3608 in 0..2) { if (c(3608)) break; r3608 += a3598 }; r3608 % 97 }).second
    l3610@ for (i3610 in 0..s(3611) % 3) {
        l3612@ for (i3612 in 0..listOf(a3603, a3598).last() % 3) {
            var b3616 = f3(s2(a3598, i3612), Pair(a3598, i3610).second, intArrayOf(a3603, a3598)[a3598 % 2])
            try {
                val o3629 = box(3629)
                o3629.v += box(3630).sput((when (i3610 % 3) { 0 -> p(3633); 1 -> p(3634); else -> return a3603 })).v
                o3629.w[stackBuffer<Int, Int>(1) { q3638 -> q3638[0] = p(3639); q3638[q3638.size - 1] += a3603; q3638[0] % 97 } % 3] += g(box(3642).sput(i3612).v, s(3641)).toLong()
                t(o3629.v); t(o3629.w[0] + o3629.w[1] + o3629.w[2])
            } catch (e: Boom) { t(e.message) }
        }
    }
    val a3644 = V(a3603).plus2(p(3647), 1)
    return 37
}
suspend fun f38(): Int {
    l3649@ for (i3649 in intArrayOf(3, 4)) {
        t((if (c(3654)) run { var r3655 = 0; while (r3655 < 9) { r3655 += 4; if (!c(3655)) break@l3649 }; r3655 } else return i3649))
    }
    var i3663 = 0
    l3663@ while (i3663++ < 2) {
        require(c(3664) || c(3665))
        var b3665 = f3((try { p(3668) } catch (e: Boom) { t(e.message); i3663 }), stackBuffer<Int, Int>(1) { q3670 -> q3670[0] = 9; q3670[q3670.size - 1] += 5; q3670[0] % 97 }, (3 + i3663 * 2) % 97)
    }
    if (c(3676)) {
        if (c(3677)) {
            l3678@ for (i3678 in 0..run { var r3679 = 0; while (r3679 < 9) { r3679 += 4; if (!c(3679)) return 1 }; r3679 } % 3) {
                t(n(3684)!!)
                t(intArrayOf(f3(7, i3678, p(3690)), run { var r3691 = 0; while (r3691 < 9) { r3691 += 4; if (!c(3691)) break@l3678 }; r3691 })[(if (c(3695)) i3678 else return 0) % 2])
            }
            t(box(3701).put((n(3703) ?: return 8), (if (c(3708)) p(3709) else return p(3710))).v)
        } else {
            intArrayOf(4, 5).forEach { i3713 ->
                require(c(3714) || c(3715))
            }
        }
        check(c(3715) || c(3716))
    } else {
        l3716@ for (i3716 in 2 downTo 1) {
            t(g(g(p(3723).toLong(), i3716).toInt(), s(3721)))
        }
    }
    l3725@ for (i3725 in listOf(1, 2)) {
        l3728@ for (i3728 in 0..s(3729) % 3) {
            val o3730 = box(3730)
            o3730.v += stackBuffer<Int, Int>(2) { q3731 -> for (j3731 in 0 until q3731.size) q3731[j3731] = f2(j3731, early(8) { x3732 -> f2(x3732, i3728) }); run { var r3735 = 0; while (r3735 < 9) { r3735 += 4; if (!c(3735)) throw Boom("x3736") }; r3735 } + q3731[1] }
            o3730.w[f2(stackBuffer<Int, Int>(2) { q3738 -> for (j3738 in 0 until q3738.size) q3738[j3738] = f2(j3738, i3725); p(3740) + q3738[1] }, (if (c(3741)) 3 else return 9)) % 3] += box(3746).put(i3728, 9).v.toLong()
            t(o3730.v); t(o3730.w[0] + o3730.w[1] + o3730.w[2])
        }
    }
    return 38
}
val f39: suspend () -> Int = f39@{
    var i3749 = 0
    l3749@ while (i3749++ < 2) {
        try {
            val a3751 = run { if (c(3752)) return@run 2; i3749 }
            val a3755 = g(a3751, p(3758))
        } catch (e: Boom) { t(e.message) } finally { t("f3750") }
    }
    t(listOf(8, 5).last())
    repeat(3) { i3763 ->
        val o3764 = box(3764)
        o3764.v += chk(c(3765), i3763) { "m3765" }
        o3764.w[run { var r3767 = 0; while (r3767 < 9) { r3767 += 4; if (!c(3767)) return@f39 5 }; r3767 } % 3] += g(box(3773).put(p(3774), i3763).v, s(3772)).toLong()
        t(o3764.v); t(o3764.w[0] + o3764.w[1] + o3764.w[2])
    }
    if (c(3776)) {
        val r3777 = IntArray(3)
        r3777["${8}-${p(3780)}".length % 3] += stackBuffer<Int, Int>(2) { q3781 -> q3781[0] = p(3782); q3781[q3781.size - 1] += p(3783); q3781[0] % 97 }
        t(r3777[0] + r3777[1] * 2 + r3777[2] * 3)
        val r3784 = IntArray(3)
        r3784[(if (c(3785)) 9 else return@f39 p(3787)) % 3] += stackBuffer<Int, Int>(3) { q3790 -> q3790[0] = 7; q3790[q3790.size - 1] += 2; q3790[0] % 97 }
        t(r3784[0] + r3784[1] * 2 + r3784[2] * 3)
    } else {
        l3793@ for (i3793 in listOf(1, 2)) {
            l3798@ for (i3798 in 0 until 2) {
                val a3802 = run { var r3803 = 0; for (j3803 in 0..1) { if (c(3803)) continue; r3803 += i3793 }; r3803 % 97 }
            }
        }
    }
    39
}
suspend fun f40(): Int {
    l3805@ for (i3805 in intArrayOf(3, 4)) {
        var b3809 = s2((if (c(3811)) i3805 else return p(3814)), n(3817).let { if (it == null) continue@l3805; it + p(3822) })
        t(g(g(i3805.toLong(), 3).toInt(), s(3824)))
        l3828@ for (i3828 in 0..(if (c(3829) && p(3830) > (n(3831) ?: continue@l3805)) 5 else b3809) % 3) {
            if (c(3838)) {
                t(f2(b3809, run { b3809 = chk(c(3841), b3809) { "m3841" }; b3809 + 1 }))
                t(stackBuffer<Int, Int>(2) { q3844 -> for (j3844 in 0 until q3844.size) q3844[j3844] = f2(j3844, stackBuffer<Int, Int>(2) { q3845 -> for (j3845 in 0 until q3845.size) q3845[j3845] = f2(j3845, b3809); i3805 + q3845[1] }); (if (c(3848) && b3809 > (n(3850) ?: throw Boom("x3851"))) i3805 else 8) + q3844[1] })
            } else {
                val r3854 = IntArray(3)
                r3854[f3(stackBuffer<Int, Int>(2) { q3856 -> for (j3856 in 0 until q3856.size) q3856[j3856] = f2(j3856, i3828); i3805 + q3856[1] }, box(3859).sput(i3805).v, f3(b3809, b3809++, i3805)) % 3] += chk(c(3863), s2(6, i3805)) { "m3863" }
                t(r3854[0] + r3854[1] * 2 + r3854[2] * 3)
            }
            val r3867 = IntArray(3)
            r3867[f2(stackBuffer<Int, Int>(2) { q3869 -> q3869[0] = 6; q3869[q3869.size - 1] += b3809; q3869[0] % 97 }, n(3873).let { if (it == null) return p(3875); it + p(3878) }) % 3] = intArrayOf(box(3880).sput(9).v, (n(3883) ?: throw Boom("x3887")))[s2(4, b3809) % 2]
            t(r3867[0] + r3867[1] * 2 + r3867[2] * 3)
            val a3891 = (try { (n(3894) ?: b3809) } catch (e: Boom) { t(e.message); g(p(3898), 3) })
        }
    }
    var b3900 = (if (c(3901) && 7 > (n(3903) ?: return 8)) 2 else 8)
    val a3910 = g(9.toLong(), 3).toInt()
    check(c(3914) || c(3915))
    return 40
}
suspend fun f41(): Int {
    val a3915 = (n(3917) ?: return 2)
    l3922@ for (i3922 in 0 until 3) {
        var b3926 = (if (c(3927)) (n(3929) ?: i3922) else continue@l3922)
    }
    try {
        intArrayOf(4, 5).forEach { i3936 ->
            t(f3((if (c(3939)) a3915 else a3915), (try { 6 } catch (e: Boom) { t(e.message); p(3944) }), listOf(p(3946), a3915).last()))
            l3948@ for (i3948 in 2 downTo 1) {
                val a3950 = stackBuffer<Int, Int>(2) { q3951 -> q3951[0] = box(3952).put(i3948, p(3954)).v; q3951[q3951.size - 1] += n(3955)!!; q3951[0] % 97 }
            }
        }
        val r3956 = IntArray(3)
        r3956[box(3957).put(6, 5).v % 3] += (n(3961) ?: return p(3962))
        t(r3956[0] + r3956[1] * 2 + r3956[2] * 3)
    } catch (e: Boom) { t(e.message) } finally { t("f3935") }
    if (c(3965)) {
        var b3966 = intArrayOf(stackBuffer<Int, Int>(1) { q3968 -> q3968[0] = a3915; q3968[q3968.size - 1] += p(3970); q3968[0] % 97 }, run { var r3971 = 0; while (r3971 < 9) { r3971 += 4; if (!c(3971)) return 0 }; r3971 })[n(3976).let { if (it == null) return p(3977); it + 5 } % 2]
    } else {
        l3981@ for (i3981 in 3 downTo 1) {
            l3985@ for (i3985 in 2 downTo 1) {
                val o3989 = box(3989)
                o3989.v += (p(3991) + i3981 * 2) % 97
                o3989.w[run { var r3993 = 0; for (j3993 in 0..2) { if (c(3993)) break; r3993 += p(3994) }; r3993 % 97 } % 3] += n(3996).let { if (it == null) return i3985; it + p(4001) }.toLong()
                t(o3989.v); t(o3989.w[0] + o3989.w[1] + o3989.w[2])
                val r4002 = IntArray(3)
                r4002[stackBuffer<Int, Int>(2) { q4003 -> for (j4003 in 0 until q4003.size) q4003[j4003] = f2(j4003, a3915); 4 + q4003[1] } % 3] += listOf(i3985, i3981).last()
                t(r4002[0] + r4002[1] * 2 + r4002[2] * 3)
                t((if (c(4010)) (try { 0 } catch (e: Boom) { t(e.message); i3985 }) else (if (c(4014)) 4 else i3985)))
            }
            t(run { if (c(4018)) return@run 5; 3 })
            try {
                val o4022 = box(4022)
                o4022.v += stackBuffer<Int, Int>(2) { q4023 -> for (j4023 in 0 until q4023.size) q4023[j4023] = f2(j4023, p(4024)); p(4025) + q4023[1] }
                o4022.w["${a3915}-${a3915}".length % 3] += stackBuffer<Int, Int>(3) { q4029 -> q4029[0] = (when (3 % 3) { 0 -> i3981; 1 -> i3981; else -> throw Boom("x4034") }); q4029[q4029.size - 1] += (n(4036) ?: p(4037)); q4029[0] % 97 }.toLong()
                t(o4022.v); t(o4022.w[0] + o4022.w[1] + o4022.w[2])
                val a4038 = f3(stackBuffer<Int, Int>(2) { q4040 -> for (j4040 in 0 until q4040.size) q4040[j4040] = f2(j4040, 9); p(4042) + q4040[1] }, (n(4044) ?: return p(4046)), run { var r4048 = 0; for (j4048 in 0..2) { if (c(4048)) break; r4048 += p(4049) }; r4048 % 97 })
            } catch (e: Boom) { t(e.message) }
        }
    }
    pause()
    return 41
}
suspend fun f42(): Int {
    val a4050 = box(4051).sput(p(4052)).v
    var i4053 = 0
    l4053@ while (i4053++ < 3) {
        var b4054 = early(i4053) { x4055 -> f2(x4055, i4053) }
    }
    l4058@ for (i4058 in 3 downTo 1) {
        if (c(4062)) {
            val a4063 = run { if (c(4064)) return@run i4058; 1 }
            if (c(4067)) {
                t(n(4069)!!)
                val a4070 = V(stackBuffer<Int, Int>(1) { q4072 -> q4072[0] = a4050; q4072[q4072.size - 1] += i4058; q4072[0] % 97 }).plus2(early(1) { x4075 -> f2(x4075, a4050) }, run { var r4078 = 0; for (j4078 in 0..2) { if (c(4078)) continue; r4078 += a4063 }; r4078 % 97 })
            } else {
                t(g(a4063.toLong(), a4063).toInt())
            }
            t((if (c(4085) && f2(a4050, a4050) > (n(4089) ?: return a4050)) f2(a4063, i4058) else (if (c(4097) && p(4098) > (n(4099) ?: return p(4101))) 8 else a4050)))
        } else {
            l4105@ for (i4105 in 0 until 2) {
                t(stackBuffer<Int, Int>(3) { q4110 -> q4110[0] = i4058; q4110[q4110.size - 1] += i4105; q4110[0] % 97 })
                val r4113 = IntArray(3)
                r4113[stackBuffer<Int, Int>(2) { q4114 -> for (j4114 in 0 until q4114.size) q4114[j4114] = f2(j4114, a4050); 6 + q4114[1] } % 3] = run { if (c(4117)) return@run f2(i4105, i4058); f3(i4058, p(4123), i4058) }
                t(r4113[0] + r4113[1] * 2 + r4113[2] * 3)
                val o4125 = box(4125)
                o4125.v += stackBuffer<Int, Int>(2) { q4126 -> for (j4126 in 0 until q4126.size) q4126[j4126] = f2(j4126, stackBuffer<Int, Int>(2) { q4127 -> for (j4127 in 0 until q4127.size) q4127[j4127] = f2(j4127, 7); a4050 + q4127[1] }); stackBuffer<Int, Int>(3) { q4130 -> q4130[0] = a4050; q4130[q4130.size - 1] += i4105; q4130[0] % 97 } + q4126[1] }
                o4125.w[run { if (c(4133)) return@run 2; i4105 } % 3] += early(a4050) { x4136 -> f2(x4136, i4105) }.toLong()
                t(o4125.v); t(o4125.w[0] + o4125.w[1] + o4125.w[2])
            }
        }
    }
    val o4139 = box(4139)
    o4139.v = s(4140)
    o4139.w["${p(4142)}-${p(4143)}".length % 3] += chk(c(4144), g(p(4146), s(4145))) { "m4144" }.toLong()
    t(o4139.v); t(o4139.w[0] + o4139.w[1] + o4139.w[2])
    return 42
}
val f43: suspend () -> Int = f43@{
    repeat(2) { i4147 ->
        check(c(4148) || c(4149)) { t(9); 1 }
    }
    if (c(4149)) {
        t(run { if (c(4151)) return@run run { var r4152 = 0; for (j4152 in 0..2) { if (c(4152)) break; r4152 += p(4153) }; r4152 % 97 }; g(p(4155), 3) })
        val r4157 = IntArray(3)
        r4157[f2(p(4159), p(4160)) % 3] += stackBuffer<Int, Int>(2) { q4161 -> q4161[0] = listOf(6, 1).last(); q4161[q4161.size - 1] += run { var r4165 = 0; while (r4165 < 9) { r4165 += 4; if (!c(4165)) throw Boom("x4166") }; r4165 }; q4161[0] % 97 }
        t(r4157[0] + r4157[1] * 2 + r4157[2] * 3)
        val a4167 = n(4168)!!
    } else {
        if (c(4169)) {
            intArrayOf(4, 5).forEach { i4170 ->
                val r4171 = IntArray(3)
                r4171[chk(c(4172), p(4173)) { "m4172" } % 3] = (n(4175) ?: box(4176).put(0, 0).v)
                t(r4171[0] + r4171[1] * 2 + r4171[2] * 3)
            }
            check(c(4179) || c(4180))
            val r4180 = IntArray(3)
            r4180[g(g(p(4183), s(4182)).toLong(), stackBuffer<Int, Int>(1) { q4184 -> q4184[0] = p(4185); q4184[q4184.size - 1] += p(4186); q4184[0] % 97 }).toInt() % 3] += g(p(4188), 0)
            t(r4180[0] + r4180[1] * 2 + r4180[2] * 3)
        } else {
            l4190@ for (i4190 in 3 downTo 1) {
                t(run { var r4196 = 0; for (j4196 in 0..1) { if (c(4196)) r4196++; r4196 += (4 + 5 * 2) % 97 }; r4196 % 97 })
                t((when (p(4202) % 3) { 0 -> i4190; 1 -> p(4204); else -> break@l4190 }))
            }
        }
    }
    if (c(4208)) {
        l4209@ for (i4209 in listOf(1, 2)) {
            try {
                t(f3((i4209 + i4209 * 2) % 97, g(4, p(4221)), f2(i4209, i4209)))
            } catch (e: Boom) { t(e.message) } finally { t("f4213") }
            val a4225 = stackBuffer<Int, Int>(2) { q4226 -> for (j4226 in 0 until q4226.size) q4226[j4226] = f2(j4226, i4209); i4209 + q4226[1] }
            l4229@ for (i4229 in 0 until 2) {
                t((try { a4225 } catch (e: Boom) { t(e.message); i4229 }))
                var b4237 = run { var r4238 = 0; for (j4238 in 0..1) { if (c(4238)) break; r4238 += (i4209 + i4209 * 2) % 97 }; r4238 % 97 }
            }
        }
    } else {
        t(early(6) { x4243 -> f2(x4243, p(4245)) })
    }
    t(listOf(n(4248)!!, stackBuffer<Int, Int>(2) { q4249 -> q4249[0] = p(4250); q4249[q4249.size - 1] += p(4251); q4249[0] % 97 }).last())
    43
}
suspend fun f44(): Int {
    var b4252 = (n(4254) ?: n(4256)!!)
    val r4257 = IntArray(3)
    r4257[(try { listOf(p(4260), p(4261)).last() } catch (e: Boom) { t(e.message); run { var r4262 = 0; while (r4262 < 9) { r4262 += 4; if (!c(4262)) return b4252 }; r4262 } }) % 3] += run { var r4266 = 0; for (j4266 in 0..2) { if (c(4266)) continue; r4266 += V(8).plus2(b4252, 5) }; r4266 % 97 }
    t(r4257[0] + r4257[1] * 2 + r4257[2] * 3)
    t(run { var r4272 = 0; while (r4272 < 9) { r4272 += 4; if (!c(4272)) return 6 }; r4272 })
    l4276@ for (i4276 in 0..f2(b4252, run { b4252 = 5; b4252 + 1 }) % 3) {
        b4252 = (if (c(4280) && Pair(p(4282), 4).second > (n(4284) ?: return 7)) stackBuffer<Int, Int>(2) { q4289 -> for (j4289 in 0 until q4289.size) q4289[j4289] = f2(j4289, 8); i4276 + q4289[1] } else stackBuffer<Int, Int>(3) { q4292 -> q4292[0] = 4; q4292[q4292.size - 1] += i4276; q4292[0] % 97 })
    }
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
