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
        if (c(2)) {
            try {
                var b4 = s2(7, p(7))
                t(g(b4, s(9)))
                require(c(11) || c(12))
            } catch (e: Boom) { t(e.message) }
            try {
                val a13 = intArrayOf(3, p(16))[7 % 2]
            } catch (e: Boom) { t(e.message) }
        } else {
            l18@ for (i18 in 1..3) {
                t(s2(4, i18))
                val a27 = (if (c(28)) (when (6 % 3) { 0 -> i18; 1 -> 0; else -> return 3 }) else throw Boom("x38"))
            }
        }
        val a40 = (if (c(41)) box(42).put(3, 0).v else run { var r45 = 0; while (r45 < 9) { r45 += 4; if (!c(45)) return 8 }; r45 })
        try {
            t(stackBuffer<Int, Int>(1) { q51 -> q51[0] = intArrayOf(6, p(54))[p(55) % 2]; q51[q51.size - 1] = q51[0] + run { var r56 = 0; for (j56 in 0..1) { if (c(56)) continue; r56 += p(57) }; r56 % 97 }; q51[0] % 97 })
        } catch (e: Boom) { t(e.message) }
    } else {
        var b58 = V(p(60)).plus2(4, p(62))
    }
    l63@ for (i63 in 1..3) {
        if (c(67)) {
            if (c(68)) {
                var b69 = Pair(V(4).plus2(9, 3), intArrayOf(p(76), 9)[6 % 2]).second
                val a79 = s2(p(81), i63)
                require(c(83) || c(84)) { t(9); 1 }
            } else {
                val o84 = box(84)
                o84.v = box(85).put(p(86), i63).v
                o84.w[n(89).let { if (it == null) continue@l63; it + 3 } % 3] += Pair(p(96), i63).second.toLong()
                t(o84.v); t(o84.w[0] + o84.w[1] + o84.w[2])
            }
        } else {
            t((if (c(99) && p(100) > (n(101) ?: break@l63)) i63 else 4))
        }
        val a108 = s(109)
    }
    var b110 = chk(c(111), box(112).put(1, p(114)).v) { "m111" }
    val a115 = (try { b110 } catch (e: Boom) { t(e.message); 7 })
    return 0
}
suspend fun f1(): Int {
    l119@ for (i119 in 0 until 2) {
        var b123 = box(124).put(i119, p(126)).v
    }
    if (c(127)) {
        if (c(128)) {
            var b129 = early(9) { x130 -> f2(x130, 7) }
            val r133 = IntArray(3)
            r133[s2(4, p(136)) % 3] = n(137)!!
            t(r133[0] + r133[1] * 2 + r133[2] * 3)
            if (c(138)) {
                b129 += stackBuffer<Int, Int>(2) { q140 -> for (j140 in 0 until q140.size) q140[j140] = f2(j140, listOf(6, p(143)).last()); box(144).put(p(145), 5).v + q140[1] }
                val a147 = (if (c(148)) s(149) else listOf(p(151), p(152)).last())
            } else {
                t((n(155) ?: throw Boom("x159")))
            }
        } else {
            var i161 = 0
            l161@ while (i161++ < 2) {
                var b162 = stackBuffer<Int, Int>(2) { q163 -> q163[0] = 3; q163[q163.size - 1] = q163[0] + i161; q163[0] % 97 }
                val a166 = (if (c(167) && intArrayOf(b162, p(170))[b162 % 2] > (n(172) ?: return p(173))) stackBuffer<Int, Int>(1) { q177 -> q177[0] = b162; q177[q177.size - 1] = q177[0] + 3; q177[0] % 97 } else n(180)!!)
            }
        }
        if (c(181)) {
            check(c(182) || c(183))
            check(c(183) || c(184)) { t(9); 1 }
        } else {
            var b184 = g(chk(c(186), 4) { "m186" }, s(185))
        }
    } else {
        l188@ for (i188 in 0..stackBuffer<Int, Int>(2) { q189 -> q189[0] = 7; q189[q189.size - 1] = q189[0] + 3; q189[0] % 97 } % 3) {
            val a192 = g(i188, s(193))
            t(V(box(197).sput(a192).v).plus2(s2(9, a192), box(202).sput(i188).v))
        }
    }
    t(early(stackBuffer<Int, Int>(3) { q206 -> q206[0] = p(207); q206[q206.size - 1] = q206[0] + p(208); q206[0] % 97 }) { x205 -> f2(x205, s2(p(210), 8)) })
    try {
        l213@ for (i213 in 0 until 2) {
            var b216 = (p(218) + p(219) * 2) % 97
            val o220 = box(220)
            o220.v = box(221).put(stackBuffer<Int, Int>(2) { q222 -> for (j222 in 0 until q222.size) q222[j222] = f2(j222, i213); p(224) + q222[1] }, f3(p(226), 0, p(228))).v
            o220.w[(when (i213 % 3) { 0 -> b216; 1 -> b216; else -> return 9 }) % 3] += g(listOf(p(238), p(239)).last(), (try { i213 } catch (e: Boom) { t(e.message); i213 })).toLong()
            t(o220.v); t(o220.w[0] + o220.w[1] + o220.w[2])
        }
    } catch (e: Boom) { t(e.message) }
    return 1
}
suspend fun f2(): Int {
    check(c(243) || c(244))
    var b244 = g(2.toLong(), p(247)).toInt()
    b244 += stackBuffer<Int, Int>(2) { q249 -> for (j249 in 0 until q249.size) q249[j249] = f2(j249, 0); b244 + q249[1] }
    intArrayOf(4, 5).forEach { i252 ->
        repeat(2) { i253 ->
            val a254 = intArrayOf((if (c(256)) p(257) else i252), (n(260) ?: return i252))[stackBuffer<Int, Int>(2) { q264 -> for (j264 in 0 until q264.size) q264[j264] = f2(j264, i252); p(266) + q264[1] } % 2]
        }
        l267@ for (i267 in 0 until 2) {
            check(c(271) || c(272))
            try {
                t(intArrayOf(b244, i252)[4 % 2])
            } catch (e: Boom) { t(e.message) }
        }
        t(n(279)!!)
    }
    return 2
}
val f3: suspend () -> Int = f3@{
    var i280 = 0
    l280@ while (i280++ < 3) {
        t(stackBuffer<Int, Int>(2) { q282 -> for (j282 in 0 until q282.size) q282[j282] = f2(j282, p(283)); 7 + q282[1] })
    }
    val a285 = (n(287) ?: return@f3 p(289))
    l293@ for (i293 in 1..3) {
        val r297 = IntArray(3)
        r297["${intArrayOf(8, i293)[0 % 2]}-${box(303).put(a285, i293).v}".length % 3] = stackBuffer<Int, Int>(2) { q306 -> for (j306 in 0 until q306.size) q306[j306] = f2(j306, chk(c(307), 1) { "m307" }); intArrayOf(i293, p(311))[7 % 2] + q306[1] }
        t(r297[0] + r297[1] * 2 + r297[2] * 3)
    }
    intArrayOf(4, 5).forEach { i313 ->
        intArrayOf(4, 5).forEach { i314 ->
            if (c(315)) {
                t(n(317)!!)
                t(f2(i314, p(321)))
                require(c(322) || c(323))
            } else {
                t(f3((when (5 % 3) { 0 -> i313; 1 -> a285; else -> throw Boom("x331") }), run { var r332 = 0; while (r332 < 9) { r332 += 4; if (!c(332)) throw Boom("x335") }; r332 }, (n(337) ?: return@f3 i313)))
            }
            val a341 = run { if (c(342)) return@run (n(344) ?: return@f3 i313); early(i314) { x348 -> f2(x348, a285) } }
        }
        try {
            l352@ for (i352 in intArrayOf(3, 4)) {
                t(chk(c(357), p(358)) { "m357" })
                var b359 = run { if (c(360)) return@run 3; 0 }
            }
        } catch (e: Boom) { t(e.message) } finally { t("f351") }
    }
    3
}
suspend fun f4(): Int {
    l363@ for (i363 in 1..2) {
        t(chk(c(368), p(369)) { "m368" })
        if (c(370)) {
            require(c(371) || c(372)) { t(9); 1 }
            if (c(372)) {
                var b373 = stackBuffer<Int, Int>(2) { q374 -> for (j374 in 0 until q374.size) q374[j374] = f2(j374, p(375)); 9 + q374[1] }
                val r377 = IntArray(3)
                r377[stackBuffer<Int, Int>(1) { q378 -> q378[0] = V(i363).plus2(p(381), i363); q378[q378.size - 1] = q378[0] + run { var r383 = 0; while (r383 < 9) { r383 += 4; if (!c(383)) throw Boom("x384") }; r383 }; q378[0] % 97 } % 3] += stackBuffer<Int, Int>(2) { q385 -> for (j385 in 0 until q385.size) q385[j385] = f2(j385, b373); i363 + q385[1] }
                t(r377[0] + r377[1] * 2 + r377[2] * 3)
                val a388 = listOf(9, b373).last()
            } else {
                t(run { var r393 = 0; for (j393 in 0..1) { if (c(393)) continue; r393 += Pair(p(395), p(396)).second }; r393 % 97 })
            }
        } else {
            if (c(397)) {
                t(run { if (c(399)) return@run stackBuffer<Int, Int>(2) { q400 -> for (j400 in 0 until q400.size) q400[j400] = f2(j400, p(401)); 5 + q400[1] }; intArrayOf(8, p(405))[5 % 2] })
                t((when (intArrayOf(i363, p(411))[i363 % 2] % 3) { 0 -> (n(414) ?: return 9); 1 -> (if (c(418)) 8 else 8); else -> throw Boom("x423") }))
                val o425 = box(425)
                o425.v = (box(427).put(p(428), 1).v + chk(c(430), 2) { "m430" } * 2) % 97
                o425.w[(if (c(432)) (try { p(434) } catch (e: Boom) { t(e.message); p(435) }) else stackBuffer<Int, Int>(2) { q436 -> q436[0] = p(437); q436[q436.size - 1] = q436[0] + p(438); q436[0] % 97 }) % 3] += g(i363.toLong(), i363).toInt().toLong()
                t(o425.v); t(o425.w[0] + o425.w[1] + o425.w[2])
            } else {
                val a442 = stackBuffer<Int, Int>(3) { q443 -> q443[0] = Pair(p(445), p(446)).second; q443[q443.size - 1] = q443[0] + n(448).let { if (it == null) throw Boom("x449"); it + i363 }; q443[0] % 97 }
            }
        }
        l451@ for (i451 in 1..2) {
            l455@ for (i455 in 0..(if (c(456)) i451 else continue@l451) % 3) {
                t(stackBuffer<Int, Int>(1) { q462 -> q462[0] = i451; q462[q462.size - 1] = q462[0] + i455; q462[0] % 97 })
            }
        }
    }
    if (c(465)) {
        l466@ for (i466 in 0..listOf(9, p(469)).last() % 3) {
            try {
                val r471 = IntArray(3)
                r471[sn(474).let { if (it == null) return i466; it + p(478) } % 3] += (sn(481) ?: "${6}-${3}".length)
                t(r471[0] + r471[1] * 2 + r471[2] * 3)
            } catch (e: Boom) { t(e.message) }
            l485@ for (i485 in 0 until 3) {
                check(c(489) || c(490)) { t(9); 1 }
            }
            t(V(run { if (c(492)) return@run 8; p(494) }).plus2(box(495).sput(8).v, V(9).plus2(0, 2)))
        }
    } else {
        var b501 = n(503).let { if (it == null) return 0; it + 3 }
    }
    if (c(510)) {
        val a511 = box(512).sput(s2(p(514), p(515))).v
    } else {
        repeat(2) { i516 ->
            var b517 = (n(519) ?: return i516)
            if (c(523)) {
                require(c(524) || c(525))
            } else {
                t(f2(p(527), b517))
            }
        }
    }
    intArrayOf(4, 5).forEach { i529 ->
        var b530 = (if (c(531)) (if (c(532)) i529 else throw Boom("x536")) else return i529)
        t(Pair(p(543), 6).second)
        if (c(545)) {
            var b546 = (2 + b530 * 2) % 97
            var b550 = box(551).put(V(b530).plus2(b530, 9), chk(c(556), b546) { "m556" }).v
            try {
                t(n(560)!!)
            } catch (e: Boom) { t(e.message) } finally { t("f558") }
        } else {
            if (c(561)) {
                val o562 = box(562)
                o562.v += (when (p(564) % 3) { 0 -> i529; 1 -> p(566); else -> throw Boom("x569") })
                o562.w[intArrayOf(p(571), b530)[b530 % 2] % 3] += (n(575) ?: run { var r576 = 0; while (r576 < 9) { r576 += 4; if (!c(576)) throw Boom("x579") }; r576 }).toLong()
                t(o562.v); t(o562.w[0] + o562.w[1] + o562.w[2])
            } else {
                val o580 = box(580)
                o580.v = n(581)!!
                o580.w[f2(i529, i529) % 3] += (n(586) ?: return p(588)).toLong()
                t(o580.v); t(o580.w[0] + o580.w[1] + o580.w[2])
            }
        }
    }
    return 4
}
suspend fun f5(): Int {
    l590@ for (i590 in 2 downTo 1) {
        l596@ for (i596 in 0..run { if (c(597)) return@run p(598); i590 } % 3) {
            val a600 = (if (c(601) && i596 > (n(603) ?: throw Boom("x606"))) i596 else i596)
            var b609 = run { var r610 = 0; for (j610 in 0..2) { if (c(610)) r610++; r610 += i596 }; r610 % 97 }
        }
        l612@ for (i612 in 0..run { var r613 = 0; while (r613 < 9) { r613 += 4; if (!c(613)) throw Boom("x616") }; r613 } % 3) {
            var b617 = (n(619) ?: break@l590)
            l623@ for (i623 in intArrayOf(3, 4)) {
                val r632 = IntArray(3)
                r632[g(4.toLong(), p(635)).toInt() % 3] = stackBuffer<Int, Int>(2) { q636 -> for (j636 in 0 until q636.size) q636[j636] = f2(j636, (try { p(638) } catch (e: Boom) { t(e.message); i590 })); run { var r640 = 0; while (r640 < 9) { r640 += 4; if (!c(640)) throw Boom("x641") }; r640 } + q636[1] }
                t(r632[0] + r632[1] * 2 + r632[2] * 3)
                t(f3(b617, b617++, f2(b617, run { b617 = p(645); b617 + 1 })))
                t(chk(c(647), i612) { "m647" })
            }
            val a649 = g(3.toLong(), i590).toInt()
        }
        var i653 = 0
        l653@ while (i653++ < 3) {
            t((try { stackBuffer<Int, Int>(2) { q656 -> q656[0] = 6; q656[q656.size - 1] = q656[0] + p(658); q656[0] % 97 } } catch (e: Boom) { t(e.message); V(p(660)).plus2(p(661), i590) }))
            val o663 = box(663)
            o663.v += (when (p(665) % 3) { 0 -> p(666); 1 -> i590; else -> continue@l590 })
            o663.w[f2(i590, i590) % 3] += stackBuffer<Int, Int>(2) { q674 -> for (j674 in 0 until q674.size) q674[j674] = f2(j674, (when (p(676) % 3) { 0 -> p(677); 1 -> p(678); else -> throw Boom("x679") })); box(680).put(8, p(682)).v + q674[1] }.toLong()
            t(o663.v); t(o663.w[0] + o663.w[1] + o663.w[2])
            val a683 = run { var r684 = 0; while (r684 < 9) { r684 += 4; if (!c(684)) throw Boom("x687") }; r684 }
        }
    }
    if (c(689)) {
        try {
            try {
                val o692 = box(692)
                o692.v = (n(694) ?: throw Boom("x697"))
                o692.w[box(698).put(7, p(700)).v % 3] += f3((if (c(702)) 9 else return p(704)), early(p(708)) { x707 -> f2(x707, p(709)) }, (if (c(710) && 4 > (n(712) ?: throw Boom("x715"))) 2 else p(717))).toLong()
                t(o692.v); t(o692.w[0] + o692.w[1] + o692.w[2])
                val a718 = stackBuffer<Int, Int>(3) { q719 -> q719[0] = (if (c(720) && p(721) > (n(722) ?: throw Boom("x723"))) 7 else 8); q719[q719.size - 1] = q719[0] + intArrayOf(4, p(728))[p(729) % 2]; q719[0] % 97 }
                val a730 = listOf("${a718}-${a718}".length, f3(p(736), 9, a718)).last()
            } catch (e: Boom) { t(e.message) } finally { t("f691") }
            val a739 = (if (c(740)) 6 else p(742))
        } catch (e: Boom) { t(e.message) }
    } else {
        if (c(743)) {
            var b744 = n(745)!!
            val r746 = IntArray(3)
            r746[(if (c(747)) stackBuffer<Int, Int>(2) { q748 -> q748[0] = 1; q748[q748.size - 1] = q748[0] + p(750); q748[0] % 97 } else listOf(0, b744).last()) % 3] = run { var r754 = 0; while (r754 < 9) { r754 += 4; if (!c(754)) return 0 }; r754 }
            t(r746[0] + r746[1] * 2 + r746[2] * 3)
        } else {
            l759@ for (i759 in 2 downTo 1) {
                var b763 = stackBuffer<Int, Int>(2) { q764 -> q764[0] = g(p(766).toLong(), p(767)).toInt(); q764[q764.size - 1] = q764[0] + (if (c(768)) p(769) else throw Boom("x770")); q764[0] % 97 }
                check(c(771) || c(772))
            }
        }
    }
    val o772 = box(772)
    o772.v += early(f2(8, p(776))) { x773 -> f2(x773, (when (p(778) % 3) { 0 -> p(779); 1 -> 0; else -> return 5 })) }
    o772.w[stackBuffer<Int, Int>(2) { q784 -> q784[0] = "${p(786)}-${p(787)}".length; q784[q784.size - 1] = q784[0] + stackBuffer<Int, Int>(3) { q788 -> q788[0] = p(789); q788[q788.size - 1] = q788[0] + 6; q788[0] % 97 }; q784[0] % 97 } % 3] += f3((if (c(792)) 2 else return p(795)), g(8.toLong(), p(799)).toInt(), g(p(801), 2)).toLong()
    t(o772.v); t(o772.w[0] + o772.w[1] + o772.w[2])
    val o803 = box(803)
    o803.v += (n(805) ?: throw Boom("x808"))
    o803.w[(n(811) ?: throw Boom("x814")) % 3] += n(815)!!.toLong()
    t(o803.v); t(o803.w[0] + o803.w[1] + o803.w[2])
    pause()
    return 5
}
suspend fun f6(): Int {
    var b816 = (try { p(818) } catch (e: Boom) { t(e.message); p(819) })
    var b820 = stackBuffer<Int, Int>(2) { q821 -> for (j821 in 0 until q821.size) q821[j821] = f2(j821, (n(823) ?: throw Boom("x824"))); n(825)!! + q821[1] }
    l826@ for (i826 in intArrayOf(3, 4)) {
        val r830 = IntArray(3)
        r830[stackBuffer<Int, Int>(2) { q831 -> for (j831 in 0 until q831.size) q831[j831] = f2(j831, b816); i826 + q831[1] } % 3] += (if (c(834)) 5 else i826)
        t(r830[0] + r830[1] * 2 + r830[2] * 3)
        val a837 = early(chk(c(839), 4) { "m839" }) { x838 -> f2(x838, (i826 + b820 * 2) % 97) }
        l844@ for (i844 in 3 downTo 1) {
            check(c(848) || c(849))
            l849@ for (i849 in 1..3) {
                t(V(n(858).let { if (it == null) break@l849; it + p(862) }).plus2((n(864) ?: b820), run { if (c(866)) return@run 5; i844 }))
                b820 = g(b816, b816)
            }
            var i873 = 0
            l873@ while (i873++ < 3) {
                t(g(chk(c(876), b816) { "m876" }.toLong(), (n(879) ?: continue@l873)).toInt())
                val r883 = IntArray(3)
                r883[stackBuffer<Int, Int>(2) { q884 -> q884[0] = i844; q884[q884.size - 1] = q884[0] + i873; q884[0] % 97 } % 3] += (if (c(887) && Pair(p(889), p(890)).second > (n(891) ?: continue@l826)) "${2}-${b816}".length else n(900).let { if (it == null) continue@l844; it + 2 })
                t(r883[0] + r883[1] * 2 + r883[2] * 3)
            }
        }
    }
    t(intArrayOf(b816, 8)[b816 % 2])
    return 6
}
val f7: suspend () -> Int = f7@{
    val a910 = g((if (c(912) && p(913) > (sn(915) ?: return@f7 4)) p(919) else p(920)), V(7).plus2(p(923), p(924)))
    var b925 = chk(c(926), p(927)) { "m926" }
    t(n(930).let { if (it == null) return@f7 3; it + 2 })
    val a937 = f2(n(939)!!, box(940).put(b925, 7).v)
    7
}
suspend fun f8(): Int {
    var i943 = 0
    l943@ while (i943++ < 3) {
        val a944 = n(946).let { if (it == null) continue@l943; it + i943 }
        val a951 = stackBuffer<Int, Int>(2) { q952 -> for (j952 in 0 until q952.size) q952[j952] = f2(j952, p(953)); 8 + q952[1] }
        var b955 = Pair(f2(i943, a951), "${p(961)}-${i943}".length).second
    }
    val a963 = g(s2(p(966), 8).toLong(), s(968)).toInt()
    l969@ for (i969 in 0 until 3) {
        l973@ for (i973 in 0..run { var r974 = 0; for (j974 in 0..2) { if (c(974)) break; r974 += 4 }; r974 % 97 } % 3) {
            l976@ for (i976 in listOf(1, 2)) {
                var b980 = n(981)!!
                b980 += V(i969).plus2(i973, 0)
                check(c(987) || c(988)) { t(9); 1 }
            }
            var b988 = n(990).let { if (it == null) return 5; it + i969 }
            t(stackBuffer<Int, Int>(2) { q997 -> q997[0] = (try { 8 } catch (e: Boom) { t(e.message); b988 }); q997[q997.size - 1] = q997[0] + (n(1002) ?: throw Boom("x1003")); q997[0] % 97 })
        }
        var i1004 = 0
        l1004@ while (i1004++ < 3) {
            var b1005 = stackBuffer<Int, Int>(3) { q1006 -> q1006[0] = i969; q1006[q1006.size - 1] = q1006[0] + i969; q1006[0] % 97 }
            var i1009 = 0
            l1009@ while (i1009++ < 2) {
                val o1010 = box(1010)
                o1010.v = run { var r1011 = 0; for (j1011 in 0..2) { if (c(1011)) r1011++; r1011 += i1009 }; r1011 % 97 }
                o1010.w[V(i1004).plus2(i969, i969) % 3] += stackBuffer<Int, Int>(2) { q1017 -> for (j1017 in 0 until q1017.size) q1017[j1017] = f2(j1017, p(1018)); 7 + q1017[1] }.toLong()
                t(o1010.v); t(o1010.w[0] + o1010.w[1] + o1010.w[2])
                b1005 = run { if (c(1021)) return@run 4; 2 }
                t(run { var r1025 = 0; while (r1025 < 9) { r1025 += 4; if (!c(1025)) return i1004 }; r1025 })
            }
            var b1030 = f3(b1005, b1005++, 3)
        }
    }
    if (c(1033)) {
        var b1034 = (if (c(1035) && 2 > (n(1037) ?: return p(1039))) 6 else p(1043))
    } else {
        val a1044 = s2((n(1047) ?: return a963), stackBuffer<Int, Int>(2) { q1052 -> for (j1052 in 0 until q1052.size) q1052[j1052] = f2(j1052, 6); a963 + q1052[1] })
    }
    return 8
}
suspend fun f9(): Int {
    l1055@ for (i1055 in intArrayOf(3, 4)) {
        t((n(1061) ?: continue@l1055))
    }
    require(c(1066) || c(1067)) { t(9); 1 }
    l1067@ for (i1067 in listOf(1, 2)) {
        try {
            var b1072 = s2(stackBuffer<Int, Int>(1) { q1074 -> q1074[0] = i1067; q1074[q1074.size - 1] = q1074[0] + p(1076); q1074[0] % 97 }, (if (c(1077)) 4 else 7))
        } catch (e: Boom) { t(e.message) }
    }
    l1080@ for (i1080 in intArrayOf(3, 4)) {
        if (c(1083)) {
            val o1084 = box(1084)
            o1084.v += n(1085)!!
            o1084.w[f2(p(1087), i1080) % 3] += intArrayOf(listOf(p(1091), i1080).last(), (n(1094) ?: throw Boom("x1097")))[f2(i1080, 5) % 2].toLong()
            t(o1084.v); t(o1084.w[0] + o1084.w[1] + o1084.w[2])
            t((Pair(p(1104), p(1105)).second + g(9.toLong(), 3).toInt() * 2) % 97)
            l1109@ for (i1109 in intArrayOf(3, 4)) {
                val a1112 = "${p(1114)}-${p(1115)}".length
            }
        } else {
            if (c(1116)) {
                var b1117 = (n(1119) ?: continue@l1080)
                var b1124 = (if (c(1125) && 0 > (n(1127) ?: break@l1080)) p(1131) else i1080)
            } else {
                t(stackBuffer<Int, Int>(1) { q1134 -> q1134[0] = (if (c(1135)) p(1136) else 7); q1134[q1134.size - 1] = q1134[0] + (if (c(1138)) p(1139) else throw Boom("x1140")); q1134[0] % 97 })
            }
        }
        t("${2}-${8}".length)
    }
    return 9
}
suspend fun f10(): Int {
    t(stackBuffer<Int, Int>(3) { q1146 -> q1146[0] = 9; q1146[q1146.size - 1] = q1146[0] + 6; q1146[0] % 97 })
    val r1149 = IntArray(3)
    r1149[(if (c(1150)) 6 else 4) % 3] += s2(4, p(1155))
    t(r1149[0] + r1149[1] * 2 + r1149[2] * 3)
    intArrayOf(4, 5).forEach { i1156 ->
        l1157@ for (i1157 in intArrayOf(3, 4)) {
            l1161@ for (i1161 in listOf(1, 2)) {
                t(g("${1}-${i1161}".length, f3(i1161, i1161, i1157)))
                var b1174 = (try { 5 } catch (e: Boom) { t(e.message); i1156 })
            }
            if (c(1178)) {
                val o1179 = box(1179)
                o1179.v += Pair(6, i1156).second
                o1179.w[Pair(i1156, p(1185)).second % 3] += g(i1157, i1156).toLong()
                t(o1179.v); t(o1179.w[0] + o1179.w[1] + o1179.w[2])
            } else {
                val a1189 = (if (c(1190)) i1156 else return i1156)
            }
            l1195@ for (i1195 in listOf(1, 2)) {
                t(stackBuffer<Int, Int>(2) { q1200 -> q1200[0] = i1157; q1200[q1200.size - 1] = q1200[0] + 9; q1200[0] % 97 })
                val o1203 = box(1203)
                o1203.v = chk(c(1204), (try { i1195 } catch (e: Boom) { t(e.message); i1195 })) { "m1204" }
                o1203.w[stackBuffer<Int, Int>(3) { q1208 -> q1208[0] = i1157; q1208[q1208.size - 1] = q1208[0] + 5; q1208[0] % 97 } % 3] += stackBuffer<Int, Int>(2) { q1211 -> for (j1211 in 0 until q1211.size) q1211[j1211] = f2(j1211, i1157); i1157 + q1211[1] }.toLong()
                t(o1203.v); t(o1203.w[0] + o1203.w[1] + o1203.w[2])
            }
        }
    }
    if (c(1214)) {
        l1215@ for (i1215 in 1..2) {
            var b1219 = (n(1221) ?: break@l1215)
            var i1225 = 0
            l1225@ while (i1225++ < 2) {
                b1219 += f2(b1219, run { b1219 = g(i1215, 3); b1219 + 1 })
                t(stackBuffer<Int, Int>(3) { q1232 -> q1232[0] = i1225; q1232[q1232.size - 1] = q1232[0] + b1219; q1232[0] % 97 })
            }
        }
        if (c(1235)) {
            t(stackBuffer<Int, Int>(2) { q1237 -> for (j1237 in 0 until q1237.size) q1237[j1237] = f2(j1237, g(p(1239), p(1240))); Pair(6, 4).second + q1237[1] })
            val o1244 = box(1244)
            o1244.v += listOf(6, 8).last()
            o1244.w[box(1248).sput(run { var r1249 = 0; while (r1249 < 9) { r1249 += 4; if (!c(1249)) return p(1250) }; r1249 }).v % 3] += early(8) { x1253 -> f2(x1253, p(1255)) }.toLong()
            t(o1244.v); t(o1244.w[0] + o1244.w[1] + o1244.w[2])
        } else {
            t(n(1257)!!)
        }
        if (c(1258)) {
            if (c(1259)) {
                t(g(2.toLong(), p(1263)).toInt())
                val a1264 = intArrayOf(9, p(1267))[5 % 2]
            } else {
                t((if (c(1270)) g(5.toLong(), p(1273)).toInt() else (when (p(1275) % 3) { 0 -> 8; 1 -> p(1277); else -> return p(1279) })))
            }
        } else {
            try {
                check(c(1282) || c(1283))
            } catch (e: Boom) { t(e.message) }
        }
    } else {
        t(early((sn(1287) ?: throw Boom("x1290"))) { x1284 -> f2(x1284, (if (c(1291) && 5 > (n(1293) ?: throw Boom("x1297"))) 1 else 4)) })
    }
    return 10
}
val f11: suspend () -> Int = f11@{
    var b1300 = (if (c(1301)) p(1302) else return@f11 5)
    val a1306 = (n(1308) ?: throw Boom("x1311"))
    if (c(1313)) {
        b1300 = (n(1316) ?: f3(8, a1306, a1306))
    } else {
        val r1321 = IntArray(3)
        r1321[V(f3(b1300, a1306, 2)).plus2((1 + a1306 * 2) % 97, stackBuffer<Int, Int>(1) { q1330 -> q1330[0] = p(1331); q1330[q1330.size - 1] = q1330[0] + 9; q1330[0] % 97 }) % 3] = listOf("${a1306}-${p(1336)}".length, stackBuffer<Int, Int>(2) { q1337 -> for (j1337 in 0 until q1337.size) q1337[j1337] = f2(j1337, p(1338)); 4 + q1337[1] }).last()
        t(r1321[0] + r1321[1] * 2 + r1321[2] * 3)
    }
    intArrayOf(4, 5).forEach { i1340 ->
        l1341@ for (i1341 in intArrayOf(3, 4)) {
            if (c(1345)) {
                t(run { if (c(1347)) return@run i1341; a1306 })
            } else {
                val a1350 = "${a1306}-${a1306}".length
            }
            check(c(1354) || c(1355))
        }
        var b1355 = run { var r1356 = 0; for (j1356 in 0..1) { if (c(1356)) continue; r1356 += b1300 }; r1356 % 97 }
        t((n(1360) ?: return@f11 b1355))
    }
    11
}
suspend fun f12(): Int {
    l1365@ for (i1365 in 1..3) {
        val a1367 = f3(intArrayOf(p(1370), 2)[1 % 2], (n(1374) ?: p(1375)), g(2, i1365))
    }
    l1379@ for (i1379 in 2 downTo 1) {
        t(Pair(i1379, 0).second)
        l1387@ for (i1387 in 1..3) {
            t(n(1396)!!)
            var b1397 = s(1398)
            if (c(1399)) {
                val r1400 = IntArray(3)
                r1400[intArrayOf(s(1402), run { var r1403 = 0; for (j1403 in 0..2) { if (c(1403)) r1403++; r1403 += i1379 }; r1403 % 97 })[(i1387 + 3 * 2) % 97 % 2] % 3] = s2(9, 7)
                t(r1400[0] + r1400[1] * 2 + r1400[2] * 3)
                var b1411 = g((i1379 + b1397 * 2) % 97, s(1416))
            } else {
                t((try { stackBuffer<Int, Int>(2) { q1419 -> q1419[0] = b1397; q1419[q1419.size - 1] = q1419[0] + i1379; q1419[0] % 97 } } catch (e: Boom) { t(e.message); g(b1397.toLong(), i1387).toInt() }))
            }
        }
    }
    try {
        l1426@ for (i1426 in 0..g(p(1428).toLong(), p(1429)).toInt() % 3) {
            var b1430 = Pair(i1426, p(1433)).second
            try {
                check(c(1435) || c(1436)) { t(9); 1 }
                require(c(1436) || c(1437)) { t(9); 1 }
                val r1437 = IntArray(3)
                r1437[chk(c(1438), b1430) { "m1438" } % 3] = n(1441).let { if (it == null) return 7; it + b1430 }
                t(r1437[0] + r1437[1] * 2 + r1437[2] * 3)
            } catch (e: Boom) { t(e.message) }
        }
        val o1446 = box(1446)
        o1446.v = stackBuffer<Int, Int>(2) { q1447 -> for (j1447 in 0 until q1447.size) q1447[j1447] = f2(j1447, 5); p(1449) + q1447[1] }
        o1446.w[V((when (p(1452) % 3) { 0 -> 3; 1 -> p(1454); else -> return 2 })).plus2((if (c(1458)) p(1459) else 3), f3(p(1462), p(1463), 1)) % 3] += run { if (c(1465)) return@run p(1466); p(1467) }.toLong()
        t(o1446.v); t(o1446.w[0] + o1446.w[1] + o1446.w[2])
        t(box(1469).put((sn(1472) ?: return p(1474)), s2(p(1477), 5)).v)
    } catch (e: Boom) { t(e.message) } finally { t("f1425") }
    t("${"${9}-${p(1483)}".length}-${chk(c(1484), p(1485)) { "m1484" }}".length)
    return 12
}
suspend fun f13(): Int {
    t(n(1488).let { if (it == null) return 0; it + p(1493) })
    if (c(1494)) {
        intArrayOf(4, 5).forEach { i1495 ->
            var b1496 = (if (c(1497)) 8 else return 8)
            require(c(1502) || c(1503))
        }
    } else {
        l1503@ for (i1503 in 0..(n(1505) ?: return p(1507)) % 3) {
            var b1510 = stackBuffer<Int, Int>(2) { q1511 -> for (j1511 in 0 until q1511.size) q1511[j1511] = f2(j1511, p(1512)); i1503 + q1511[1] }
            try {
                val o1515 = box(1515)
                o1515.v += intArrayOf(2, p(1518))[i1503 % 2]
                o1515.w[(run { var r1521 = 0; while (r1521 < 9) { r1521 += 4; if (!c(1521)) return b1510 }; r1521 } + (n(1526) ?: return i1503) * 2) % 97 % 3] += f3(b1510, b1510++, stackBuffer<Int, Int>(2) { q1532 -> for (j1532 in 0 until q1532.size) q1532[j1532] = f2(j1532, b1510); 0 + q1532[1] }).toLong()
                t(o1515.v); t(o1515.w[0] + o1515.w[1] + o1515.w[2])
                var b1535 = f3(b1510, b1510++, b1510)
            } catch (e: Boom) { t(e.message) } finally { t("f1514") }
        }
    }
    var b1538 = run { var r1539 = 0; while (r1539 < 9) { r1539 += 4; if (!c(1539)) return 9 }; r1539 }
    intArrayOf(4, 5).forEach { i1544 ->
        l1545@ for (i1545 in intArrayOf(3, 4)) {
            times(2) { i1549 ->
                b1538 += run { var r1551 = 0; while (r1551 < 9) { r1551 += 4; if (!c(1551)) return i1545 }; r1551 }
                t(stackBuffer<Int, Int>(2) { q1557 -> for (j1557 in 0 until q1557.size) q1557[j1557] = f2(j1557, b1538); p(1559) + q1557[1] })
            }
            var b1560 = f3((try { i1544 } catch (e: Boom) { t(e.message); b1538 }), "${i1544}-${i1545}".length, f3(b1538, b1538++, 9))
        }
        require(c(1570) || c(1571))
        l1571@ for (i1571 in listOf(1, 2)) {
            t(n(1576).let { if (it == null) return i1544; it + p(1581) })
        }
    }
    return 13
}
suspend fun f14(): Int {
    var b1582 = run { var r1583 = 0; while (r1583 < 9) { r1583 += 4; if (!c(1583)) return 9 }; r1583 }
    l1587@ for (i1587 in 1..3) {
        require(c(1591) || c(1592)) { t(9); 1 }
        t((if (c(1593) && stackBuffer<Int, Int>(2) { q1594 -> for (j1594 in 0 until q1594.size) q1594[j1594] = f2(j1594, i1587); p(1596) + q1594[1] } > (n(1597) ?: break@l1587)) f3(i1587, i1587, i1587) else f2(b1582, run { b1582 = 5; b1582 + 1 })))
    }
    if (c(1608)) {
        l1609@ for (i1609 in intArrayOf(3, 4)) {
            t((try { chk(c(1616), b1582) { "m1616" } } catch (e: Boom) { t(e.message); f3(b1582, 0, 8) }))
            b1582 = g((n(1625) ?: continue@l1609), s(1623))
            t(run { var r1631 = 0; while (r1631 < 9) { r1631 += 4; if (!c(1631)) return 8 }; r1631 })
        }
        l1636@ for (i1636 in 0 until 3) {
            b1582 = early(s2(b1582, i1636)) { x1641 -> f2(x1641, run { var r1645 = 0; while (r1645 < 9) { r1645 += 4; if (!c(1645)) continue@l1636 }; r1645 }) }
        }
        val a1649 = (when (8 % 3) { 0 -> b1582; 1 -> b1582; else -> return 7 })
    } else {
        try {
            val r1658 = IntArray(3)
            r1658[(if (c(1659)) b1582 else b1582) % 3] += (when ((n(1664) ?: throw Boom("x1668")) % 3) { 0 -> run { var r1669 = 0; for (j1669 in 0..2) { if (c(1669)) r1669++; r1669 += b1582 }; r1669 % 97 }; 1 -> Pair(p(1672), b1582).second; else -> return 7 })
            t(r1658[0] + r1658[1] * 2 + r1658[2] * 3)
            val a1678 = (n(1680) ?: throw Boom("x1684"))
            b1582 += g(a1678, p(1688))
        } catch (e: Boom) { t(e.message) }
    }
    val a1689 = chk(c(1690), b1582) { "m1690" }
    return 14
}
val f15: suspend () -> Int = f15@{
    t((if (c(1693)) f2(p(1695), p(1696)) else stackBuffer<Int, Int>(3) { q1697 -> q1697[0] = p(1698); q1697[q1697.size - 1] = q1697[0] + 7; q1697[0] % 97 }))
    val r1700 = IntArray(3)
    r1700[n(1702).let { if (it == null) throw Boom("x1706"); it + p(1708) } % 3] += f2((sn(1712) ?: return@f15 p(1713)), (if (c(1716)) p(1717) else p(1718)))
    t(r1700[0] + r1700[1] * 2 + r1700[2] * 3)
    l1719@ for (i1719 in 3 downTo 1) {
        require(c(1723) || c(1724))
        var b1724 = box(1725).put(p(1726), 7).v
    }
    l1728@ for (i1728 in 0..(n(1730) ?: throw Boom("x1734")) % 3) {
        val a1735 = run { var r1736 = 0; for (j1736 in 0..2) { if (c(1736)) continue; r1736 += i1728 }; r1736 % 97 }
    }
    15
}
suspend fun f16(): Int {
    val a1738 = n(1739)!!
    val a1740 = "${4}-${p(1743)}".length
    var b1744 = intArrayOf((n(1747) ?: return a1740), V(6).plus2(6, a1738))[(9 + a1738 * 2) % 97 % 2]
    val a1759 = (when (box(1761).put(a1740, 5).v % 3) { 0 -> run { if (c(1764)) return@run a1738; p(1766) }; 1 -> Pair(a1738, 4).second; else -> throw Boom("x1772") })
    return 16
}
suspend fun f17(): Int {
    val r1774 = IntArray(3)
    r1774[chk(c(1775), box(1776).put(9, p(1778)).v) { "m1775" } % 3] += (n(1780) ?: return p(1781))
    t(r1774[0] + r1774[1] * 2 + r1774[2] * 3)
    l1784@ for (i1784 in intArrayOf(3, 4)) {
        try {
            require(c(1789) || c(1790))
            l1790@ for (i1790 in 0 until 3) {
                val o1796 = box(1796)
                o1796.v = listOf(i1790, i1790).last()
                o1796.w[run { var r1800 = 0; while (r1800 < 9) { r1800 += 4; if (!c(1800)) return p(1804) }; r1800 } % 3] += (n(1806) ?: continue@l1790).toLong()
                t(o1796.v); t(o1796.w[0] + o1796.w[1] + o1796.w[2])
                var b1810 = chk(c(1811), f3(5, p(1814), i1784)) { "m1811" }
            }
            val o1816 = box(1816)
            o1816.v += (n(1818) ?: return 3)
            o1816.w[(n(1824) ?: 5) % 3] += early(5) { x1826 -> f2(x1826, i1784) }.toLong()
            t(o1816.v); t(o1816.w[0] + o1816.w[1] + o1816.w[2])
        } catch (e: Boom) { t(e.message) }
        intArrayOf(4, 5).forEach { i1829 ->
            val r1830 = IntArray(3)
            r1830[n(1831)!! % 3] += "${stackBuffer<Int, Int>(2) { q1833 -> q1833[0] = i1829; q1833[q1833.size - 1] = q1833[0] + 3; q1833[0] % 97 }}-${"${i1784}-${p(1838)}".length}".length
            t(r1830[0] + r1830[1] * 2 + r1830[2] * 3)
            try {
                val a1840 = Pair(i1784, i1784).second
                val a1844 = early(run { if (c(1846)) return@run i1784; i1829 }) { x1845 -> f2(x1845, run { var r1849 = 0; while (r1849 < 9) { r1849 += 4; if (!c(1849)) return i1829 }; r1849 }) }
            } catch (e: Boom) { t(e.message) } finally { t("f1839") }
            l1853@ for (i1853 in 2 downTo 1) {
                val r1857 = IntArray(3)
                r1857[V(Pair(p(1860), 0).second).plus2(run { var r1862 = 0; for (j1862 in 0..1) { if (c(1862)) break; r1862 += p(1863) }; r1862 % 97 }, (n(1865) ?: 1)) % 3] = g(p(1868), 9)
                t(r1857[0] + r1857[1] * 2 + r1857[2] * 3)
            }
        }
    }
    l1870@ for (i1870 in 0..(try { p(1872) } catch (e: Boom) { t(e.message); 1 }) % 3) {
        val a1874 = g(intArrayOf(3, 9)[p(1879) % 2].toLong(), V(p(1881)).plus2(i1870, p(1883))).toInt()
        t(early((n(1887) ?: a1874)) { x1885 -> f2(x1885, run { var r1889 = 0; for (j1889 in 0..1) { if (c(1889)) r1889++; r1889 += p(1890) }; r1889 % 97 }) })
        try {
            l1892@ for (i1892 in 2 downTo 1) {
                var b1899 = ((n(1902) ?: continue@l1892) + g(p(1907).toLong(), 5).toInt() * 2) % 97
                var b1909 = box(1910).put(b1899, i1892).v
                val o1913 = box(1913)
                o1913.v += (if (c(1914) && (if (c(1915) && b1909 > (n(1917) ?: throw Boom("x1920"))) b1909 else a1874) > (n(1923) ?: return p(1925))) run { if (c(1928)) return@run p(1929); 1 } else f2(b1909, run { b1909 = a1874; b1909 + 1 }))
                o1913.w[early(f3(b1909, a1874, p(1937))) { x1933 -> f2(x1933, (if (c(1938)) 6 else b1909)) } % 3] += run { var r1941 = 0; while (r1941 < 9) { r1941 += 4; if (!c(1941)) continue@l1892 }; r1941 }.toLong()
                t(o1913.v); t(o1913.w[0] + o1913.w[1] + o1913.w[2])
            }
            l1945@ for (i1945 in 0..box(1946).put(i1870, 9).v % 3) {
                t((n(1951) ?: i1945))
            }
            var b1953 = listOf(p(1955), i1870).last()
        } catch (e: Boom) { t(e.message) }
    }
    repeat(2) { i1957 ->
        t(n(1959)!!)
        var b1960 = run { if (c(1961)) return@run p(1962); i1957 }
    }
    pause()
    return 17
}
suspend fun f18(): Int {
    if (c(1964)) {
        t(g(4, 7))
    } else {
        if (c(1969)) {
            val o1970 = box(1970)
            o1970.v += n(1971)!!
            o1970.w[f2(s2(p(1974), 1), (n(1977) ?: throw Boom("x1981"))) % 3] += stackBuffer<Int, Int>(2) { q1982 -> for (j1982 in 0 until q1982.size) q1982[j1982] = f2(j1982, 7); 4 + q1982[1] }.toLong()
            t(o1970.v); t(o1970.w[0] + o1970.w[1] + o1970.w[2])
        } else {
            if (c(1985)) {
                val o1986 = box(1986)
                o1986.v = g(p(1988), s(1987))
                o1986.w[listOf(6, p(1991)).last() % 3] += s2(9, p(1994)).toLong()
                t(o1986.v); t(o1986.w[0] + o1986.w[1] + o1986.w[2])
            } else {
                var b1995 = "${(n(1998) ?: 7)}-${(try { 1 } catch (e: Boom) { t(e.message); p(2003) })}".length
            }
        }
    }
    l2004@ for (i2004 in 0..run { var r2005 = 0; while (r2005 < 9) { r2005 += 4; if (!c(2005)) return p(2006) }; r2005 } % 3) {
        try {
            var i2010 = 0
            l2010@ while (i2010++ < 2) {
                var b2011 = f2((p(2014) + 5 * 2) % 97, V(2).plus2(i2010, p(2019)))
                var b2020 = f2(p(2022), 2)
                b2011 += (n(2026) ?: (i2010 + 5 * 2) % 97)
            }
            if (c(2030)) {
                t(early(p(2033)) { x2032 -> f2(x2032, 8) })
            } else {
                var b2035 = intArrayOf("${p(2038)}-${p(2039)}".length, (n(2041) ?: return 3))[(n(2047) ?: return p(2049)) % 2]
            }
        } catch (e: Boom) { t(e.message) }
    }
    var i2052 = 0
    l2052@ while (i2052++ < 2) {
        l2053@ for (i2053 in intArrayOf(3, 4)) {
            intArrayOf(4, 5).forEach { i2057 ->
                t("${i2052}-${i2053}".length)
                check(c(2062) || c(2063)) { t(9); 1 }
            }
            val a2063 = V(p(2065)).plus2(p(2066), i2053)
        }
        val a2068 = Pair(p(2070), i2052).second
        t(listOf(a2068, a2068).last())
    }
    var b2076 = stackBuffer<Int, Int>(2) { q2077 -> q2077[0] = run { if (c(2078)) return@run 6; p(2080) }; q2077[q2077.size - 1] = q2077[0] + n(2082).let { if (it == null) throw Boom("x2083"); it + 8 }; q2077[0] % 97 }
    return 18
}
val f19: suspend () -> Int = f19@{
    val a2085 = box(2086).put(stackBuffer<Int, Int>(1) { q2087 -> q2087[0] = 9; q2087[q2087.size - 1] = q2087[0] + p(2089); q2087[0] % 97 }, V(7).plus2(p(2092), p(2093))).v
    val r2094 = IntArray(3)
    r2094[n(2096).let { if (it == null) return@f19 a2085; it + p(2102) } % 3] += n(2103)!!
    t(r2094[0] + r2094[1] * 2 + r2094[2] * 3)
    t(stackBuffer<Int, Int>(2) { q2105 -> q2105[0] = p(2106); q2105[q2105.size - 1] = q2105[0] + p(2107); q2105[0] % 97 })
    try {
        t(stackBuffer<Int, Int>(2) { q2110 -> q2110[0] = run { if (c(2111)) return@run a2085; 6 }; q2110[q2110.size - 1] = q2110[0] + early(4) { x2114 -> f2(x2114, 8) }; q2110[0] % 97 })
    } catch (e: Boom) { t(e.message) }
    19
}
suspend fun f20(): Int {
    require(c(2117) || c(2118)) { t(9); 1 }
    l2118@ for (i2118 in 0 until 3) {
        val r2122 = IntArray(3)
        r2122[(n(2124) ?: 8) % 3] += s(2127)
        t(r2122[0] + r2122[1] * 2 + r2122[2] * 3)
    }
    t(s2(n(2131).let { if (it == null) return 2; it + 3 }, (p(2138) + 9 * 2) % 97))
    val a2140 = stackBuffer<Int, Int>(2) { q2141 -> for (j2141 in 0 until q2141.size) q2141[j2141] = f2(j2141, p(2142)); p(2143) + q2141[1] }
    return 20
}
suspend fun f21(): Int {
    require(c(2144) || c(2145)) { t(9); 1 }
    l2145@ for (i2145 in 1..2) {
        if (c(2149)) {
            var b2150 = f2(6, 3)
            val r2154 = IntArray(3)
            r2154[f3(early(p(2157)) { x2156 -> f2(x2156, 5) }, (n(2160) ?: break@l2145), g(i2145, 5)) % 3] = f3(b2150, b2150++, (p(2169) + b2150 * 2) % 97)
            t(r2154[0] + r2154[1] * 2 + r2154[2] * 3)
            val a2171 = (n(2173) ?: return i2145)
        } else {
            try {
                t(g(i2145, i2145))
                val o2183 = box(2183)
                o2183.v += g(i2145, p(2186))
                o2183.w[g(g(i2145.toLong(), i2145).toInt(), n(2192).let { if (it == null) throw Boom("x2195"); it + 9 }) % 3] += (if (c(2197) && intArrayOf(p(2199), 2)[i2145 % 2] > (n(2202) ?: return i2145)) (n(2208) ?: return 4) else intArrayOf(i2145, p(2214))[1 % 2]).toLong()
                t(o2183.v); t(o2183.w[0] + o2183.w[1] + o2183.w[2])
            } catch (e: Boom) { t(e.message) } finally { t("f2178") }
        }
        if (c(2216)) {
            intArrayOf(4, 5).forEach { i2217 ->
                t((early(9) { x2220 -> f2(x2220, 7) } + run { if (c(2223)) return@run p(2224); 8 } * 2) % 97)
            }
            t(stackBuffer<Int, Int>(2) { q2227 -> for (j2227 in 0 until q2227.size) q2227[j2227] = f2(j2227, p(2228)); 7 + q2227[1] })
            if (c(2230)) {
                t(chk(c(2232), 8) { "m2232" })
                val r2234 = IntArray(3)
                r2234[g(i2145, p(2237)) % 3] = run { if (c(2238)) return@run run { if (c(2239)) return@run p(2240); p(2241) }; (p(2243) + 3 * 2) % 97 }
                t(r2234[0] + r2234[1] * 2 + r2234[2] * 3)
                val a2245 = (p(2247) + p(2248) * 2) % 97
            } else {
                var b2249 = (try { p(2251) } catch (e: Boom) { t(e.message); p(2252) })
            }
        } else {
            l2253@ for (i2253 in intArrayOf(3, 4)) {
                val r2257 = IntArray(3)
                r2257[listOf(Pair(i2145, p(2261)).second, n(2263).let { if (it == null) break@l2145; it + p(2267) }).last() % 3] += (if (c(2268)) p(2269) else i2253)
                t(r2257[0] + r2257[1] * 2 + r2257[2] * 3)
            }
        }
    }
    var b2271 = g(7, s(2272))
    l2274@ for (i2274 in listOf(1, 2)) {
        l2278@ for (i2278 in intArrayOf(3, 4)) {
            b2271 += stackBuffer<Int, Int>(2) { q2283 -> for (j2283 in 0 until q2283.size) q2283[j2283] = f2(j2283, 4); b2271 + q2283[1] }
            repeat(2) { i2286 ->
                val r2287 = IntArray(3)
                r2287[(if (c(2288)) i2274 else i2286) % 3] = (n(2292) ?: continue@l2274)
                t(r2287[0] + r2287[1] * 2 + r2287[2] * 3)
                val r2297 = IntArray(3)
                r2297[g(i2278.toLong(), i2274).toInt() % 3] += f2((when (2 % 3) { 0 -> i2274; 1 -> p(2305); else -> continue@l2278 }), g(p(2310), b2271))
                t(r2297[0] + r2297[1] * 2 + r2297[2] * 3)
                b2271 += run { var r2313 = 0; for (j2313 in 0..2) { if (c(2313)) break; r2313 += p(2314) }; r2313 % 97 }
            }
        }
    }
    return 21
}
suspend fun f22(): Int {
    l2315@ for (i2315 in listOf(1, 2)) {
        var b2320 = "${(p(2323) + i2315 * 2) % 97}-${(p(2326) + p(2327) * 2) % 97}".length
        val a2328 = V(7).plus2(2, 8)
        l2333@ for (i2333 in 2 downTo 1) {
            l2339@ for (i2339 in 1..3) {
                val r2345 = IntArray(3)
                r2345[f3(6, i2333, b2320) % 3] = g(intArrayOf(a2328, i2339)[a2328 % 2].toLong(), run { if (c(2355)) return@run i2339; p(2357) }).toInt()
                t(r2345[0] + r2345[1] * 2 + r2345[2] * 3)
            }
        }
    }
    val a2358 = (early(1) { x2360 -> f2(x2360, 9) } + g(1.toLong(), 3).toInt() * 2) % 97
    if (c(2366)) {
        require(c(2367) || c(2368))
        t("${a2358}-${5}".length)
    } else {
        var i2372 = 0
        l2372@ while (i2372++ < 3) {
            val r2373 = IntArray(3)
            r2373[g(5.toLong(), p(2376)).toInt() % 3] += g(p(2378), 4)
            t(r2373[0] + r2373[1] * 2 + r2373[2] * 3)
        }
    }
    if (c(2380)) {
        var b2381 = f3(stackBuffer<Int, Int>(2) { q2383 -> for (j2383 in 0 until q2383.size) q2383[j2383] = f2(j2383, p(2384)); 7 + q2383[1] }, (n(2387) ?: 4), f2(a2358, 1))
        try {
            t(V(s2(p(2397), 4)).plus2(n(2400).let { if (it == null) return b2381; it + p(2405) }, V(b2381).plus2(a2358, p(2409))))
            l2410@ for (i2410 in 0 until 3) {
                val o2414 = box(2414)
                o2414.v += stackBuffer<Int, Int>(2) { q2415 -> for (j2415 in 0 until q2415.size) q2415[j2415] = f2(j2415, i2410); i2410 + q2415[1] }
                o2414.w[g(V(p(2420)).plus2(b2381, p(2422)), (sn(2425) ?: b2381)) % 3] += (sn(2429) ?: continue@l2410).toLong()
                t(o2414.v); t(o2414.w[0] + o2414.w[1] + o2414.w[2])
                val o2433 = box(2433)
                o2433.v += chk(c(2434), b2381) { "m2434" }
                o2433.w[f2(b2381, run { b2381 = g(a2358.toLong(), i2410).toInt(); b2381 + 1 }) % 3] += "${i2410}-${i2410}".length.toLong()
                t(o2433.v); t(o2433.w[0] + o2433.w[1] + o2433.w[2])
                t(s(2444))
            }
            t((if (c(2446) && b2381 > (sn(2449) ?: return a2358)) b2381 else b2381))
        } catch (e: Boom) { t(e.message) }
    } else {
        try {
            l2456@ for (i2456 in intArrayOf(3, 4)) {
                val a2461 = f2(stackBuffer<Int, Int>(2) { q2463 -> for (j2463 in 0 until q2463.size) q2463[j2463] = f2(j2463, i2456); i2456 + q2463[1] }, f2(a2358, 0))
                require(c(2469) || c(2470)) { t(9); 1 }
                val r2470 = IntArray(3)
                r2470[(when (1 % 3) { 0 -> p(2473); 1 -> a2358; else -> return i2456 }) % 3] = g(a2358.toLong(), a2461).toInt()
                t(r2470[0] + r2470[1] * 2 + r2470[2] * 3)
            }
            val a2481 = g(0.toLong(), a2358).toInt()
            l2485@ for (i2485 in listOf(1, 2)) {
                val o2489 = box(2489)
                o2489.v = (n(2491) ?: (1 + i2485 * 2) % 97)
                o2489.w[intArrayOf(i2485, a2358)[a2481 % 2] % 3] += run { var r2500 = 0; for (j2500 in 0..1) { if (c(2500)) r2500++; r2500 += i2485 }; r2500 % 97 }.toLong()
                t(o2489.v); t(o2489.w[0] + o2489.w[1] + o2489.w[2])
            }
        } catch (e: Boom) { t(e.message) } finally { t("f2455") }
    }
    return 22
}
val f23: suspend () -> Int = f23@{
    var b2502 = (8 + p(2505) * 2) % 97
    l2506@ for (i2506 in 0..run { var r2507 = 0; for (j2507 in 0..2) { if (c(2507)) continue; r2507 += p(2508) }; r2507 % 97 } % 3) {
        b2502 += (n(2511) ?: break@l2506)
        val o2516 = box(2516)
        o2516.v += chk(c(2517), b2502) { "m2517" }
        o2516.w[(if (c(2519)) f3(b2502, b2502++, i2506) else break@l2506) % 3] += f3(i2506, 5, p(2529)).toLong()
        t(o2516.v); t(o2516.w[0] + o2516.w[1] + o2516.w[2])
    }
    val a2530 = run { var r2531 = 0; for (j2531 in 0..1) { if (c(2531)) continue; r2531 += run { var r2532 = 0; while (r2532 < 9) { r2532 += 4; if (!c(2532)) return@f23 8 }; r2532 } }; r2531 % 97 }
    try {
        t(intArrayOf(b2502, b2502)[b2502 % 2])
        intArrayOf(4, 5).forEach { i2542 ->
            check(c(2543) || c(2544))
            b2502 += stackBuffer<Int, Int>(2) { q2545 -> for (j2545 in 0 until q2545.size) q2545[j2545] = f2(j2545, a2530); p(2547) + q2545[1] }
        }
        t(box(2549).put(run { var r2550 = 0; while (r2550 < 9) { r2550 += 4; if (!c(2550)) throw Boom("x2553") }; r2550 }, stackBuffer<Int, Int>(2) { q2554 -> q2554[0] = a2530; q2554[q2554.size - 1] = q2554[0] + p(2556); q2554[0] % 97 }).v)
    } catch (e: Boom) { t(e.message) }
    23
}
suspend fun f24(): Int {
    intArrayOf(4, 5).forEach { i2557 ->
        l2558@ for (i2558 in 0 until 3) {
            var b2562 = stackBuffer<Int, Int>(2) { q2563 -> for (j2563 in 0 until q2563.size) q2563[j2563] = f2(j2563, 4); 2 + q2563[1] }
        }
        intArrayOf(4, 5).forEach { i2566 ->
            t(stackBuffer<Int, Int>(2) { q2568 -> q2568[0] = i2566; q2568[q2568.size - 1] = q2568[0] + i2557; q2568[0] % 97 })
            t(box(2572).put(stackBuffer<Int, Int>(1) { q2573 -> q2573[0] = i2566; q2573[q2573.size - 1] = q2573[0] + i2566; q2573[0] % 97 }, (if (c(2576) && p(2577) > (n(2578) ?: throw Boom("x2581"))) 7 else i2566)).v)
            val r2584 = IntArray(3)
            r2584[stackBuffer<Int, Int>(2) { q2585 -> for (j2585 in 0 until q2585.size) q2585[j2585] = f2(j2585, p(2586)); i2557 + q2585[1] } % 3] += (if (c(2588)) "${i2557}-${i2566}".length else (n(2593) ?: return p(2594)))
            t(r2584[0] + r2584[1] * 2 + r2584[2] * 3)
        }
    }
    try {
        l2598@ for (i2598 in 0..(when (5 % 3) { 0 -> p(2601); 1 -> 6; else -> return p(2604) }) % 3) {
            l2606@ for (i2606 in 0..V(5).plus2(2, i2598) % 3) {
                t(box(2612).put((try { i2606 } catch (e: Boom) { t(e.message); 3 }), (try { i2598 } catch (e: Boom) { t(e.message); i2606 })).v)
            }
            repeat(2) { i2619 ->
                t(intArrayOf(early(5) { x2622 -> f2(x2622, 7) }, stackBuffer<Int, Int>(2) { q2625 -> for (j2625 in 0 until q2625.size) q2625[j2625] = f2(j2625, 6); 7 + q2625[1] })[chk(c(2628), p(2629)) { "m2628" } % 2])
            }
        }
        l2630@ for (i2630 in 2 downTo 1) {
            l2634@ for (i2634 in intArrayOf(3, 4)) {
                val a2639 = chk(c(2640), i2634) { "m2640" }
                t((n(2644) ?: 4))
                t(n(2647)!!)
            }
            try {
                val a2649 = (n(2652).let { if (it == null) throw Boom("x2655"); it + i2630 } + run { if (c(2657)) return@run p(2658); 4 } * 2) % 97
            } catch (e: Boom) { t(e.message) }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f2597") }
    check(c(2660) || c(2661)) { t(9); 1 }
    try {
        t(run { var r2663 = 0; while (r2663 < 9) { r2663 += 4; if (!c(2663)) throw Boom("x2666") }; r2663 })
        val o2667 = box(2667)
        o2667.v = (if (c(2668)) g(p(2670), 8) else throw Boom("x2674"))
        o2667.w[g(chk(c(2677), p(2678)) { "m2677" }.toLong(), n(2679)!!).toInt() % 3] += run { var r2680 = 0; while (r2680 < 9) { r2680 += 4; if (!c(2680)) return p(2681) }; r2680 }.toLong()
        t(o2667.v); t(o2667.w[0] + o2667.w[1] + o2667.w[2])
        var b2685 = stackBuffer<Int, Int>(1) { q2686 -> q2686[0] = chk(c(2687), p(2688)) { "m2687" }; q2686[q2686.size - 1] = q2686[0] + chk(c(2689), p(2690)) { "m2689" }; q2686[0] % 97 }
    } catch (e: Boom) { t(e.message) } finally { t("f2661") }
    return 24
}
suspend fun f25(): Int {
    val r2691 = IntArray(3)
    r2691[g(9.toLong(), p(2694)).toInt() % 3] += stackBuffer<Int, Int>(2) { q2695 -> for (j2695 in 0 until q2695.size) q2695[j2695] = f2(j2695, stackBuffer<Int, Int>(2) { q2696 -> q2696[0] = p(2697); q2696[q2696.size - 1] = q2696[0] + p(2698); q2696[0] % 97 }); run { var r2699 = 0; for (j2699 in 0..1) { if (c(2699)) continue; r2699 += p(2700) }; r2699 % 97 } + q2695[1] }
    t(r2691[0] + r2691[1] * 2 + r2691[2] * 3)
    var b2701 = s2(4, 6)
    repeat(2) { i2705 ->
        repeat(2) { i2706 ->
            try {
                val r2708 = IntArray(3)
                r2708[run { var r2709 = 0; while (r2709 < 9) { r2709 += 4; if (!c(2709)) return p(2711) }; r2709 } % 3] = run { if (c(2713)) return@run i2706; 2 }
                t(r2708[0] + r2708[1] * 2 + r2708[2] * 3)
            } catch (e: Boom) { t(e.message) }
        }
        if (c(2716)) {
            l2717@ for (i2717 in listOf(1, 2)) {
                var b2723 = (if (c(2724)) i2717 else 6)
                b2723 = stackBuffer<Int, Int>(2) { q2728 -> q2728[0] = Pair(5, i2717).second; q2728[q2728.size - 1] = q2728[0] + run { var r2732 = 0; for (j2732 in 0..2) { if (c(2732)) continue; r2732 += i2717 }; r2732 % 97 }; q2728[0] % 97 }
                val a2734 = (n(2736) ?: run { var r2737 = 0; while (r2737 < 9) { r2737 += 4; if (!c(2737)) break@l2717 }; r2737 })
            }
            if (c(2741)) {
                t((try { early(b2701) { x2744 -> f2(x2744, p(2746)) } } catch (e: Boom) { t(e.message); n(2747)!! }))
            } else {
                val r2748 = IntArray(3)
                r2748[(if (c(2749) && 4 > (n(2751) ?: return i2705)) i2705 else p(2756)) % 3] = stackBuffer<Int, Int>(2) { q2757 -> for (j2757 in 0 until q2757.size) q2757[j2757] = f2(j2757, listOf(0, b2701).last()); early(p(2762)) { x2761 -> f2(x2761, p(2763)) } + q2757[1] }
                t(r2748[0] + r2748[1] * 2 + r2748[2] * 3)
            }
            if (c(2764)) {
                t(intArrayOf(run { if (c(2767)) return@run p(2768); b2701 }, chk(c(2770), 5) { "m2770" })[(try { p(2773) } catch (e: Boom) { t(e.message); 2 }) % 2])
                require(c(2775) || c(2776)) { t(9); 1 }
            } else {
                t(g(stackBuffer<Int, Int>(2) { q2778 -> q2778[0] = 4; q2778[q2778.size - 1] = q2778[0] + i2705; q2778[0] % 97 }.toLong(), listOf(7, b2701).last()).toInt())
            }
        } else {
            val a2784 = n(2785)!!
        }
        b2701 = g(i2705, i2705)
    }
    b2701 = V(stackBuffer<Int, Int>(2) { q2792 -> for (j2792 in 0 until q2792.size) q2792[j2792] = f2(j2792, p(2793)); b2701 + q2792[1] }).plus2(stackBuffer<Int, Int>(2) { q2795 -> for (j2795 in 0 until q2795.size) q2795[j2795] = f2(j2795, 1); 1 + q2795[1] }, stackBuffer<Int, Int>(1) { q2798 -> q2798[0] = b2701; q2798[q2798.size - 1] = q2798[0] + b2701; q2798[0] % 97 })
    return 25
}
suspend fun f26(): Int {
    require(c(2801) || c(2802))
    l2802@ for (i2802 in 0..f2(p(2804), 1) % 3) {
        repeat(2) { i2806 ->
            if (c(2807)) {
                val a2808 = (g(i2806, p(2812)) + g(i2802.toLong(), 6).toInt() * 2) % 97
            } else {
                val r2816 = IntArray(3)
                r2816[(n(2818) ?: continue@l2802) % 3] += early(i2806) { x2823 -> f2(x2823, i2802) }
                t(r2816[0] + r2816[1] * 2 + r2816[2] * 3)
            }
            t(f2(p(2828), 3))
        }
        t(stackBuffer<Int, Int>(2) { q2831 -> for (j2831 in 0 until q2831.size) q2831[j2831] = f2(j2831, (try { p(2833) } catch (e: Boom) { t(e.message); i2802 })); early(i2802) { x2835 -> f2(x2835, i2802) } + q2831[1] })
    }
    val r2838 = IntArray(3)
    r2838[g(s2(p(2841), p(2842)).toLong(), run { var r2843 = 0; while (r2843 < 9) { r2843 += 4; if (!c(2843)) return 4 }; r2843 }).toInt() % 3] = stackBuffer<Int, Int>(2) { q2847 -> q2847[0] = Pair(p(2849), 1).second; q2847[q2847.size - 1] = q2847[0] + g(0.toLong(), p(2853)).toInt(); q2847[0] % 97 }
    t(r2838[0] + r2838[1] * 2 + r2838[2] * 3)
    repeat(2) { i2854 ->
        if (c(2855)) {
            l2856@ for (i2856 in 0..(n(2858) ?: return p(2860)) % 3) {
                t(box(2863).put(i2856, 0).v)
            }
            l2866@ for (i2866 in 0 until 3) {
                t((if (c(2871)) (if (c(2872)) i2854 else return 7) else early(i2866) { x2877 -> f2(x2877, i2854) }))
                val a2880 = g((i2866 + p(2884) * 2) % 97, run { if (c(2885)) return@run i2854; i2854 })
                val r2888 = IntArray(3)
                r2888[(if (c(2889)) p(2890) else continue@l2866) % 3] = (i2854 + a2880 * 2) % 97
                t(r2888[0] + r2888[1] * 2 + r2888[2] * 3)
            }
        } else {
            val a2897 = V(run { if (c(2899)) return@run p(2900); 2 }).plus2(run { if (c(2902)) return@run i2854; i2854 }, box(2905).put(i2854, p(2907)).v)
        }
        var b2908 = V(i2854).plus2(i2854, p(2912))
    }
    return 26
}
val f27: suspend () -> Int = f27@{
    t((sn(2916) ?: 7))
    var b2918 = n(2920).let { if (it == null) return@f27 1; it + 7 }
    try {
        t((b2918 + b2918 * 2) % 97)
    } catch (e: Boom) { t(e.message) }
    check(c(2931) || c(2932)) { t(9); 1 }
    27
}
suspend fun f28(): Int {
    var b2932 = (n(2934) ?: throw Boom("x2938"))
    var b2939 = box(2940).put(b2932, 5).v
    t(run { var r2944 = 0; for (j2944 in 0..1) { if (c(2944)) continue; r2944 += p(2945) }; r2944 % 97 })
    val a2946 = stackBuffer<Int, Int>(3) { q2947 -> q2947[0] = (if (c(2948)) p(2949) else b2939); q2947[q2947.size - 1] = q2947[0] + (if (c(2951)) b2939 else 2); q2947[0] % 97 }
    return 28
}
suspend fun f29(): Int {
    try {
        var b2955 = V(p(2957)).plus2(p(2958), 5)
        val r2960 = IntArray(3)
        r2960[listOf(intArrayOf(p(2963), b2955)[b2955 % 2], f2(b2955, run { b2955 = b2955; b2955 + 1 })).last() % 3] += run { if (c(2968)) return@run run { var r2969 = 0; while (r2969 < 9) { r2969 += 4; if (!c(2969)) return p(2970) }; r2969 }; f3(p(2974), p(2975), 0) }
        t(r2960[0] + r2960[1] * 2 + r2960[2] * 3)
        val r2977 = IntArray(3)
        r2977[V(box(2979).put(0, p(2981)).v).plus2(Pair(1, 0).second, Pair(p(2986), p(2987)).second) % 3] += listOf(p(2989), 0).last()
        t(r2977[0] + r2977[1] * 2 + r2977[2] * 3)
    } catch (e: Boom) { t(e.message) }
    l2991@ for (i2991 in listOf(1, 2)) {
        l2995@ for (i2995 in 1..3) {
            var b3003 = run { var r3004 = 0; for (j3004 in 0..1) { if (c(3004)) r3004++; r3004 += 4 }; r3004 % 97 }
            intArrayOf(4, 5).forEach { i3006 ->
                val r3007 = IntArray(3)
                r3007[stackBuffer<Int, Int>(2) { q3008 -> for (j3008 in 0 until q3008.size) q3008[j3008] = f2(j3008, p(3009)); i2991 + q3008[1] } % 3] += f2(i2995, 2)
                t(r3007[0] + r3007[1] * 2 + r3007[2] * 3)
                t(stackBuffer<Int, Int>(2) { q3015 -> q3015[0] = stackBuffer<Int, Int>(3) { q3016 -> q3016[0] = b3003; q3016[q3016.size - 1] = q3016[0] + i2995; q3016[0] % 97 }; q3015[q3015.size - 1] = q3015[0] + (n(3020) ?: p(3021)); q3015[0] % 97 })
            }
            l3022@ for (i3022 in 2 downTo 1) {
                t("${box(3028).put(p(3029), 2).v}-${early(b3003) { x3031 -> f2(x3031, i3022) }}".length)
                val r3034 = IntArray(3)
                r3034[stackBuffer<Int, Int>(2) { q3035 -> for (j3035 in 0 until q3035.size) q3035[j3035] = f2(j3035, i2995); b3003 + q3035[1] } % 3] = box(3038).put((n(3040) ?: break@l2995), (n(3045) ?: 6)).v
                t(r3034[0] + r3034[1] * 2 + r3034[2] * 3)
            }
        }
    }
    if (c(3047)) {
        t((n(3050) ?: return 1))
    } else {
        t(run { var r3056 = 0; while (r3056 < 9) { r3056 += 4; if (!c(3056)) return 0 }; r3056 })
    }
    try {
        l3062@ for (i3062 in 0 until 3) {
            intArrayOf(4, 5).forEach { i3066 ->
                t((try { p(3069) } catch (e: Boom) { t(e.message); 5 }))
            }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f3061") }
    pause()
    return 29
}
suspend fun f30(): Int {
    t(run { var r3072 = 0; while (r3072 < 9) { r3072 += 4; if (!c(3072)) return p(3073) }; r3072 })
    var b3077 = run { var r3078 = 0; while (r3078 < 9) { r3078 += 4; if (!c(3078)) return p(3079) }; r3078 }
    l3082@ for (i3082 in 0..n(3083)!! % 3) {
        val r3084 = IntArray(3)
        r3084[f2(listOf(8, i3082).last(), run { var r3089 = 0; while (r3089 < 9) { r3089 += 4; if (!c(3089)) break@l3082 }; r3089 }) % 3] = (b3077 + 4 * 2) % 97
        t(r3084[0] + r3084[1] * 2 + r3084[2] * 3)
    }
    if (c(3096)) {
        l3097@ for (i3097 in listOf(1, 2)) {
            if (c(3099)) {
                val o3100 = box(3100)
                o3100.v += listOf(8, 0).last()
                o3100.w[(if (c(3104)) i3097 else 7) % 3] += f3(1, p(3109), p(3110)).toLong()
                t(o3100.v); t(o3100.w[0] + o3100.w[1] + o3100.w[2])
            } else {
                val a3111 = V(b3077).plus2(i3097, i3097)
            }
        }
        val a3116 = f3(b3077, b3077++, b3077)
        val a3119 = run { var r3120 = 0; for (j3120 in 0..2) { if (c(3120)) break; r3120 += b3077 }; r3120 % 97 }
    } else {
        val r3122 = IntArray(3)
        r3122[(sn(3125) ?: 1) % 3] = early(3) { x3127 -> f2(x3127, b3077) }
        t(r3122[0] + r3122[1] * 2 + r3122[2] * 3)
    }
    return 30
}
val f31: suspend () -> Int = f31@{
    val a3130 = (when (p(3132) % 3) { 0 -> p(3133); 1 -> 8; else -> return@f31 5 })
    t(g(V(a3130).plus2(p(3142), p(3143)), f3(p(3145), a3130, 6)))
    if (c(3148)) {
        l3149@ for (i3149 in 1..2) {
            val a3152 = V(a3130).plus2(i3149, i3149)
        }
        if (c(3157)) {
            val a3158 = g((n(3161) ?: return@f31 0), s(3166))
            l3167@ for (i3167 in 1..2) {
                val a3171 = s(3172)
                require(c(3173) || c(3174)) { t(9); 1 }
                val o3174 = box(3174)
                o3174.v += stackBuffer<Int, Int>(2) { q3175 -> for (j3175 in 0 until q3175.size) q3175[j3175] = f2(j3175, run { if (c(3176)) return@run 7; p(3178) }); "${2}-${p(3181)}".length + q3175[1] }
                o3174.w[s(3182) % 3] += (if (c(3183) && g(i3167, i3167) > (n(3187) ?: break@l3167)) s2(a3158, p(3195)) else g(a3130, a3158)).toLong()
                t(o3174.v); t(o3174.w[0] + o3174.w[1] + o3174.w[2])
            }
        } else {
            var i3199 = 0
            l3199@ while (i3199++ < 3) {
                val r3200 = IntArray(3)
                r3200[stackBuffer<Int, Int>(2) { q3201 -> for (j3201 in 0 until q3201.size) q3201[j3201] = f2(j3201, g(8, a3130)); (n(3206) ?: i3199) + q3201[1] } % 3] += s2(run { if (c(3209)) return@run 9; p(3211) }, s2(a3130, p(3214)))
                t(r3200[0] + r3200[1] * 2 + r3200[2] * 3)
            }
        }
        if (c(3215)) {
            repeat(2) { i3216 ->
                require(c(3217) || c(3218))
                t(g(8, s(3219)))
                t(s2(chk(c(3223), p(3224)) { "m3223" }, run { var r3225 = 0; while (r3225 < 9) { r3225 += 4; if (!c(3225)) throw Boom("x3228") }; r3225 }))
            }
            val r3229 = IntArray(3)
            r3229[(sn(3232) ?: throw Boom("x3235")) % 3] = run { var r3237 = 0; for (j3237 in 0..2) { if (c(3237)) break; r3237 += 8 }; r3237 % 97 }
            t(r3229[0] + r3229[1] * 2 + r3229[2] * 3)
            l3239@ for (i3239 in 3 downTo 1) {
                val o3243 = box(3243)
                o3243.v += run { if (c(3244)) return@run s(3245); run { var r3246 = 0; for (j3246 in 0..2) { if (c(3246)) continue; r3246 += 1 }; r3246 % 97 } }
                o3243.w[stackBuffer<Int, Int>(3) { q3248 -> q3248[0] = (n(3250) ?: throw Boom("x3251")); q3248[q3248.size - 1] = q3248[0] + n(3253).let { if (it == null) throw Boom("x3254"); it + p(3255) }; q3248[0] % 97 } % 3] += run { var r3256 = 0; while (r3256 < 9) { r3256 += 4; if (!c(3256)) return@f31 p(3258) }; r3256 }.toLong()
                t(o3243.v); t(o3243.w[0] + o3243.w[1] + o3243.w[2])
                val a3261 = (n(3263) ?: break@l3239)
            }
        } else {
            val o3268 = box(3268)
            o3268.v = stackBuffer<Int, Int>(3) { q3269 -> q3269[0] = (when (p(3271) % 3) { 0 -> a3130; 1 -> 4; else -> throw Boom("x3274") }); q3269[q3269.size - 1] = q3269[0] + g(1.toLong(), 7).toInt(); q3269[0] % 97 }
            o3268.w[g(p(3279).toLong(), p(3280)).toInt() % 3] += s2(listOf(p(3283), a3130).last(), (if (c(3285) && p(3286) > (sn(3288) ?: throw Boom("x3291"))) 0 else 4)).toLong()
            t(o3268.v); t(o3268.w[0] + o3268.w[1] + o3268.w[2])
        }
    } else {
        var b3294 = g(p(3296), s(3295))
    }
    val r3297 = IntArray(3)
    r3297[f3(g(p(3300).toLong(), 5).toInt(), (p(3303) + p(3304) * 2) % 97, box(3305).sput(6).v) % 3] += s(3307)
    t(r3297[0] + r3297[1] * 2 + r3297[2] * 3)
    31
}
suspend fun f32(): Int {
    if (c(3308)) {
        t(box(3310).sput((if (c(3311)) 9 else p(3313))).v)
    } else {
        var b3314 = (if (c(3315)) p(3316) else p(3317))
    }
    t(early(8) { x3319 -> f2(x3319, 9) })
    var b3322 = listOf(box(3324).put(p(3325), p(3326)).v, f3(p(3328), p(3329), p(3330))).last()
    l3331@ for (i3331 in intArrayOf(3, 4)) {
        try {
            b3322 += g(8.toLong(), b3322).toInt()
            var i3340 = 0
            l3340@ while (i3340++ < 3) {
                val a3341 = n(3343).let { if (it == null) return 8; it + i3331 }
                t(f2(f2(b3322, run { b3322 = i3340; b3322 + 1 }), stackBuffer<Int, Int>(2) { q3353 -> q3353[0] = i3331; q3353[q3353.size - 1] = q3353[0] + 5; q3353[0] % 97 }))
                val a3356 = (if (c(3357) && i3331 > (n(3359) ?: continue@l3340)) b3322 else b3322)
            }
            require(c(3365) || c(3366)) { t(9); 1 }
        } catch (e: Boom) { t(e.message) }
        val a3366 = early(Pair(2, p(3370)).second) { x3367 -> f2(x3367, listOf(i3331, b3322).last()) }
        val o3374 = box(3374)
        o3374.v += early(early(p(3377)) { x3376 -> f2(x3376, a3366) }) { x3375 -> f2(x3375, stackBuffer<Int, Int>(2) { q3379 -> for (j3379 in 0 until q3379.size) q3379[j3379] = f2(j3379, 4); a3366 + q3379[1] }) }
        o3374.w[stackBuffer<Int, Int>(2) { q3382 -> for (j3382 in 0 until q3382.size) q3382[j3382] = f2(j3382, b3322); a3366 + q3382[1] } % 3] += f3(b3322, b3322++, 7).toLong()
        t(o3374.v); t(o3374.w[0] + o3374.w[1] + o3374.w[2])
    }
    return 32
}
suspend fun f33(): Int {
    val o3387 = box(3387)
    o3387.v += (n(3389) ?: throw Boom("x3393"))
    o3387.w[(when ((when (p(3397) % 3) { 0 -> 7; 1 -> 3; else -> throw Boom("x3402") }) % 3) { 0 -> s2(p(3404), p(3405)); 1 -> "${p(3407)}-${8}".length; else -> return 9 }) % 3] += g(box(3414).sput(p(3415)).v, s(3413)).toLong()
    t(o3387.v); t(o3387.w[0] + o3387.w[1] + o3387.w[2])
    try {
        var b3417 = f3(stackBuffer<Int, Int>(3) { q3419 -> q3419[0] = 0; q3419[q3419.size - 1] = q3419[0] + p(3421); q3419[0] % 97 }, V(p(3423)).plus2(2, 6), box(3426).sput(3).v)
        var i3428 = 0
        l3428@ while (i3428++ < 3) {
            val a3429 = g(p(3431), s(3430))
        }
        b3417 = stackBuffer<Int, Int>(2) { q3433 -> q3433[0] = 6; q3433[q3433.size - 1] = q3433[0] + b3417; q3433[0] % 97 }
    } catch (e: Boom) { t(e.message) }
    try {
        repeat(3) { i3437 ->
            val a3438 = early((n(3441) ?: throw Boom("x3444"))) { x3439 -> f2(x3439, f3(4, p(3447), p(3448))) }
            try {
                val r3450 = IntArray(3)
                r3450[(if (c(3451)) p(3452) else throw Boom("x3455")) % 3] += stackBuffer<Int, Int>(2) { q3456 -> for (j3456 in 0 until q3456.size) q3456[j3456] = f2(j3456, stackBuffer<Int, Int>(2) { q3457 -> for (j3457 in 0 until q3457.size) q3457[j3457] = f2(j3457, a3438); i3437 + q3457[1] }); (p(3461) + 6 * 2) % 97 + q3456[1] }
                t(r3450[0] + r3450[1] * 2 + r3450[2] * 3)
                require(c(3463) || c(3464))
            } catch (e: Boom) { t(e.message) }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f3436") }
    if (c(3464)) {
        val a3465 = n(3466)!!
    } else {
        val r3467 = IntArray(3)
        r3467[(if (c(3468) && 5 > (n(3470) ?: return p(3473))) p(3475) else p(3476)) % 3] = run { if (c(3477)) return@run run { var r3478 = 0; for (j3478 in 0..2) { if (c(3478)) r3478++; r3478 += p(3479) }; r3478 % 97 }; stackBuffer<Int, Int>(3) { q3480 -> q3480[0] = p(3481); q3480[q3480.size - 1] = q3480[0] + p(3482); q3480[0] % 97 } }
        t(r3467[0] + r3467[1] * 2 + r3467[2] * 3)
    }
    return 33
}
suspend fun f34(): Int {
    var b3483 = s(3484)
    l3485@ for (i3485 in 2 downTo 1) {
        l3489@ for (i3489 in 0..f2(b3483, p(3492)) % 3) {
            b3483 += (when (stackBuffer<Int, Int>(1) { q3495 -> q3495[0] = p(3496); q3495[q3495.size - 1] = q3495[0] + p(3497); q3495[0] % 97 } % 3) { 0 -> V(2).plus2(i3489, p(3501)); 1 -> (if (c(3502)) b3483 else p(3504)); else -> return 0 })
            val a3509 = stackBuffer<Int, Int>(1) { q3510 -> q3510[0] = i3485; q3510[q3510.size - 1] = q3510[0] + 5; q3510[0] % 97 }
        }
    }
    val r3513 = IntArray(3)
    r3513[g(b3483, b3483) % 3] += Pair(b3483, 6).second
    t(r3513[0] + r3513[1] * 2 + r3513[2] * 3)
    val a3520 = f3((n(3523) ?: return b3483), box(3528).sput(0).v, chk(c(3530), p(3531)) { "m3530" })
    return 34
}
val f35: suspend () -> Int = f35@{
    var b3532 = listOf(p(3534), 5).last()
    t((if (c(3537)) stackBuffer<Int, Int>(2) { q3538 -> q3538[0] = p(3539); q3538[q3538.size - 1] = q3538[0] + b3532; q3538[0] % 97 } else Pair(b3532, p(3543)).second))
    b3532 = early(stackBuffer<Int, Int>(2) { q3546 -> for (j3546 in 0 until q3546.size) q3546[j3546] = f2(j3546, 1); p(3548) + q3546[1] }) { x3545 -> f2(x3545, stackBuffer<Int, Int>(2) { q3549 -> q3549[0] = 1; q3549[q3549.size - 1] = q3549[0] + 2; q3549[0] % 97 }) }
    var i3552 = 0
    l3552@ while (i3552++ < 2) {
        repeat(3) { i3553 ->
            val r3554 = IntArray(3)
            r3554[(n(3556) ?: continue@l3552) % 3] = (n(3561) ?: return@f35 i3553)
            t(r3554[0] + r3554[1] * 2 + r3554[2] * 3)
        }
        l3565@ for (i3565 in listOf(1, 2)) {
            t((if (c(3572) && i3565 > (n(3574) ?: break@l3565)) i3552 else i3552))
            try {
                b3532 = intArrayOf(5, b3532)[i3552 % 2]
                var b3586 = intArrayOf(i3552, i3552)[i3552 % 2]
            } catch (e: Boom) { t(e.message) }
        }
    }
    35
}
suspend fun f36(): Int {
    if (c(3591)) {
        try {
            require(c(3593) || c(3594))
        } catch (e: Boom) { t(e.message) } finally { t("f3592") }
        if (c(3594)) {
            l3595@ for (i3595 in 2 downTo 1) {
                var b3605 = V(i3595).plus2(i3595, p(3609))
            }
        } else {
            var i3610 = 0
            l3610@ while (i3610++ < 2) {
                t(stackBuffer<Int, Int>(2) { q3612 -> for (j3612 in 0 until q3612.size) q3612[j3612] = f2(j3612, p(3613)); p(3614) + q3612[1] })
                check(c(3615) || c(3616))
            }
        }
        l3616@ for (i3616 in intArrayOf(3, 4)) {
            var b3621 = stackBuffer<Int, Int>(2) { q3622 -> for (j3622 in 0 until q3622.size) q3622[j3622] = f2(j3622, 0); p(3624) + q3622[1] }
        }
    } else {
        try {
            val o3626 = box(3626)
            o3626.v = (n(3628) ?: p(3630))
            o3626.w[listOf(listOf(7, p(3634)).last(), (p(3636) + p(3637) * 2) % 97).last() % 3] += (if (c(3638)) 7 else throw Boom("x3642")).toLong()
            t(o3626.v); t(o3626.w[0] + o3626.w[1] + o3626.w[2])
            if (c(3643)) {
                val r3644 = IntArray(3)
                r3644[(if (c(3645) && p(3646) > (n(3647) ?: throw Boom("x3651"))) 6 else 2) % 3] += box(3654).sput(p(3655)).v
                t(r3644[0] + r3644[1] * 2 + r3644[2] * 3)
            } else {
                var b3656 = stackBuffer<Int, Int>(2) { q3657 -> q3657[0] = (n(3659) ?: p(3660)); q3657[q3657.size - 1] = q3657[0] + n(3661)!!; q3657[0] % 97 }
            }
        } catch (e: Boom) { t(e.message) } finally { t("f3625") }
    }
    l3662@ for (i3662 in intArrayOf(3, 4)) {
        try {
            val a3666 = box(3667).sput(p(3668)).v
            var b3669 = Pair(p(3671), p(3672)).second
            val o3673 = box(3673)
            o3673.v += (if (c(3674)) a3666 else 6)
            o3673.w[(if (c(3677)) p(3678) else i3662) % 3] += g(8.toLong(), b3669).toInt().toLong()
            t(o3673.v); t(o3673.w[0] + o3673.w[1] + o3673.w[2])
        } catch (e: Boom) { t(e.message) }
        l3683@ for (i3683 in 1..3) {
            times(2) { i3686 ->
                check(c(3687) || c(3688))
                var b3688 = run { if (c(3689)) return@run box(3690).put(4, p(3692)).v; (9 + p(3695) * 2) % 97 }
            }
            l3696@ for (i3696 in 3 downTo 1) {
                t((try { (try { i3662 } catch (e: Boom) { t(e.message); i3683 }) } catch (e: Boom) { t(e.message); (if (c(3705)) 0 else continue@l3696) }))
                val o3710 = box(3710)
                o3710.v = g(p(3712), p(3713))
                o3710.w[(try { f2(7, 1) } catch (e: Boom) { t(e.message); early(p(3719)) { x3718 -> f2(x3718, p(3720)) } }) % 3] += f2(2, i3662).toLong()
                t(o3710.v); t(o3710.w[0] + o3710.w[1] + o3710.w[2])
                t(box(3725).put(p(3726), 2).v)
            }
        }
        if (c(3728)) {
            try {
                t(chk(c(3731), p(3732)) { "m3731" })
            } catch (e: Boom) { t(e.message) }
        } else {
            if (c(3733)) {
                val a3734 = s2(p(3736), p(3737))
            } else {
                check(c(3738) || c(3739))
            }
        }
    }
    if (c(3739)) {
        l3740@ for (i3740 in 3 downTo 1) {
            l3744@ for (i3744 in 2 downTo 1) {
                val o3748 = box(3748)
                o3748.v += (if (c(3749)) run { var r3750 = 0; for (j3750 in 0..2) { if (c(3750)) continue; r3750 += i3740 }; r3750 % 97 } else g(p(3753), i3740))
                o3748.w[intArrayOf(i3740, i3744)[i3744 % 2] % 3] += (i3740 + p(3761) * 2) % 97.toLong()
                t(o3748.v); t(o3748.w[0] + o3748.w[1] + o3748.w[2])
            }
        }
    } else {
        val a3762 = g(p(3764), 6)
    }
    t(listOf(6, 7).last())
    return 36
}
suspend fun f37(): Int {
    val a3770 = s2(g(p(3773), p(3774)), s(3775))
    t(Pair(p(3778), a3770).second)
    val o3780 = box(3780)
    o3780.v += g(a3770, p(3783))
    o3780.w[run { var r3784 = 0; for (j3784 in 0..1) { if (c(3784)) continue; r3784 += a3770 }; r3784 % 97 } % 3] += stackBuffer<Int, Int>(2) { q3786 -> q3786[0] = p(3787); q3786[q3786.size - 1] = q3786[0] + p(3788); q3786[0] % 97 }.toLong()
    t(o3780.v); t(o3780.w[0] + o3780.w[1] + o3780.w[2])
    if (c(3789)) {
        if (c(3790)) {
            l3791@ for (i3791 in 2 downTo 1) {
                require(c(3799) || c(3800))
            }
        } else {
            if (c(3800)) {
                t(s2(stackBuffer<Int, Int>(2) { q3803 -> for (j3803 in 0 until q3803.size) q3803[j3803] = f2(j3803, p(3804)); 7 + q3803[1] }, g(p(3807).toLong(), a3770).toInt()))
                val a3809 = g(run { if (c(3811)) return@run p(3812); a3770 }.toLong(), early(a3770) { x3814 -> f2(x3814, p(3816)) }).toInt()
            } else {
                val a3817 = (if (c(3818)) p(3819) else 8)
            }
        }
        if (c(3821)) {
            l3822@ for (i3822 in 2 downTo 1) {
                val o3829 = box(3829)
                o3829.v = (if (c(3830)) s(3831) else break@l3822)
                o3829.w[g((if (c(3837)) i3822 else a3770).toLong(), s(3840)).toInt() % 3] += n(3841)!!.toLong()
                t(o3829.v); t(o3829.w[0] + o3829.w[1] + o3829.w[2])
                var b3842 = intArrayOf(p(3844), p(3845))[a3770 % 2]
                t(f3(b3842, b3842++, (if (c(3849) && a3770 > (sn(3852) ?: return i3822)) 1 else b3842)))
            }
            var b3858 = (if (c(3859) && 1 > (sn(3862) ?: return p(3863))) p(3866) else a3770)
        } else {
            t(g((if (c(3870) && a3770 > (sn(3873) ?: return p(3874))) a3770 else a3770).toLong(), g(p(3880).toLong(), p(3881)).toInt()).toInt())
        }
    } else {
        val a3882 = box(3883).put(8, 3).v
    }
    return 37
}
suspend fun f38(): Int {
    val r3886 = IntArray(3)
    r3886[s(3887) % 3] = n(3889).let { if (it == null) throw Boom("x3893"); it + p(3894) }
    t(r3886[0] + r3886[1] * 2 + r3886[2] * 3)
    t("${p(3897)}-${1}".length)
    l3899@ for (i3899 in 1..2) {
        require(c(3904) || c(3905)) { t(9); 1 }
        if (c(3905)) {
            times(3) { i3906 ->
                val a3907 = run { var r3908 = 0; while (r3908 < 9) { r3908 += 4; if (!c(3908)) return 0 }; r3908 }
                t((n(3914) ?: continue@l3899))
                val a3919 = listOf(listOf(p(3922), i3906).last(), (i3906 + i3899 * 2) % 97).last()
            }
            val a3927 = listOf(stackBuffer<Int, Int>(2) { q3929 -> for (j3929 in 0 until q3929.size) q3929[j3929] = f2(j3929, 7); i3899 + q3929[1] }, early(i3899) { x3932 -> f2(x3932, p(3934)) }).last()
        } else {
            l3935@ for (i3935 in 0 until 2) {
                require(c(3937) || c(3938)) { t(9); 1 }
                val o3938 = box(3938)
                o3938.v = f3(i3899, i3935, 8)
                o3938.w[chk(c(3943), early(i3935) { x3944 -> f2(x3944, p(3946)) }) { "m3943" } % 3] += g(i3935, p(3949)).toLong()
                t(o3938.v); t(o3938.w[0] + o3938.w[1] + o3938.w[2])
                require(c(3950) || c(3951)) { t(9); 1 }
            }
        }
        val a3951 = (try { 0 } catch (e: Boom) { t(e.message); 1 })
    }
    t((sn(3958) ?: return p(3962)))
    return 38
}
val f39: suspend () -> Int = f39@{
    if (c(3963)) {
        l3964@ for (i3964 in 1..2) {
            if (c(3969)) {
                val a3970 = n(3971)!!
                t((if (c(3973) && 2 > (n(3975) ?: continue@l3964)) i3964 else a3970))
                t((n(3983) ?: (try { a3970 } catch (e: Boom) { t(e.message); 0 })))
            } else {
                val o3987 = box(3987)
                o3987.v = (if (c(3988)) i3964 else 3)
                o3987.w[g(f3(i3964, i3964, i3964), run { if (c(3996)) return@run i3964; p(3998) }) % 3] += box(3999).put(run { if (c(4000)) return@run 1; p(4002) }, stackBuffer<Int, Int>(2) { q4003 -> for (j4003 in 0 until q4003.size) q4003[j4003] = f2(j4003, 0); i3964 + q4003[1] }).v.toLong()
                t(o3987.v); t(o3987.w[0] + o3987.w[1] + o3987.w[2])
            }
        }
        try {
            val r4007 = IntArray(3)
            r4007[f3(n(4010).let { if (it == null) throw Boom("x4014"); it + 0 }, g(8, s(4016)), run { if (c(4018)) return@run p(4019); 5 }) % 3] = (when (p(4022) % 3) { 0 -> 0; 1 -> p(4024); else -> return@f39 p(4025) })
            t(r4007[0] + r4007[1] * 2 + r4007[2] * 3)
            if (c(4028)) {
                val a4029 = (if (c(4030)) p(4031) else throw Boom("x4034"))
            } else {
                val o4035 = box(4035)
                o4035.v = (n(4037) ?: return@f39 p(4040))
                o4035.w[run { var r4042 = 0; for (j4042 in 0..2) { if (c(4042)) continue; r4042 += (if (c(4043) && 7 > (n(4045) ?: return@f39 p(4047))) p(4049) else 0) }; r4042 % 97 } % 3] += listOf(p(4052), p(4053)).last().toLong()
                t(o4035.v); t(o4035.w[0] + o4035.w[1] + o4035.w[2])
            }
            var b4054 = early(p(4056)) { x4055 -> f2(x4055, p(4057)) }
        } catch (e: Boom) { t(e.message) }
    } else {
        l4058@ for (i4058 in 0 until 2) {
            var i4065 = 0
            l4065@ while (i4065++ < 3) {
                check(c(4066) || c(4067)) { t(9); 1 }
                check(c(4067) || c(4068)) { t(9); 1 }
            }
            t(box(4069).put(i4058, i4058).v)
            try {
                require(c(4073) || c(4074))
                val o4074 = box(4074)
                o4074.v += sn(4077).let { if (it == null) return@f39 i4058; it + 9 }
                o4074.w[chk(c(4082), n(4084).let { if (it == null) throw Boom("x4088"); it + i4058 }) { "m4082" } % 3] += stackBuffer<Int, Int>(3) { q4090 -> q4090[0] = p(4091); q4090[q4090.size - 1] = q4090[0] + 2; q4090[0] % 97 }.toLong()
                t(o4074.v); t(o4074.w[0] + o4074.w[1] + o4074.w[2])
            } catch (e: Boom) { t(e.message) } finally { t("f4072") }
        }
    }
    t(g(0, s(4094)))
    l4096@ for (i4096 in intArrayOf(3, 4)) {
        if (c(4099)) {
            l4100@ for (i4100 in intArrayOf(3, 4)) {
                val r4104 = IntArray(3)
                r4104[run { var r4105 = 0; while (r4105 < 9) { r4105 += 4; if (!c(4105)) continue@l4096 }; r4105 } % 3] += chk(c(4109), g(i4100.toLong(), i4100).toInt()) { "m4109" }
                t(r4104[0] + r4104[1] * 2 + r4104[2] * 3)
            }
            var b4113 = f3((if (c(4115)) p(4116) else 4), stackBuffer<Int, Int>(3) { q4118 -> q4118[0] = 5; q4118[q4118.size - 1] = q4118[0] + p(4120); q4118[0] % 97 }, stackBuffer<Int, Int>(2) { q4121 -> for (j4121 in 0 until q4121.size) q4121[j4121] = f2(j4121, 6); i4096 + q4121[1] })
            if (c(4124)) {
                val o4125 = box(4125)
                o4125.v += (n(4127) ?: return@f39 i4096)
                o4125.w[s2(stackBuffer<Int, Int>(2) { q4134 -> for (j4134 in 0 until q4134.size) q4134[j4134] = f2(j4134, 9); b4113 + q4134[1] }, g(0, s(4137))) % 3] += (try { 4 } catch (e: Boom) { t(e.message); p(4141) }).toLong()
                t(o4125.v); t(o4125.w[0] + o4125.w[1] + o4125.w[2])
                b4113 += g(b4113.toLong(), i4096).toInt()
                t(n(4148).let { if (it == null) continue@l4096; it + 3 })
            } else {
                val a4155 = (if (c(4156)) stackBuffer<Int, Int>(2) { q4157 -> for (j4157 in 0 until q4157.size) q4157[j4157] = f2(j4157, b4113); p(4159) + q4157[1] } else g(i4096, i4096))
            }
        } else {
            t(s(4164))
        }
        val a4165 = (if (c(4166)) p(4167) else 7)
        try {
            val o4170 = box(4170)
            o4170.v += "${i4096}-${i4096}".length
            o4170.w[(n(4175) ?: throw Boom("x4179")) % 3] += s2(Pair(a4165, p(4184)).second, f3(p(4186), a4165, p(4188))).toLong()
            t(o4170.v); t(o4170.w[0] + o4170.w[1] + o4170.w[2])
        } catch (e: Boom) { t(e.message) }
    }
    val a4189 = f2(s2(p(4192), 3), (p(4195) + 4 * 2) % 97)
    39
}
suspend fun f40(): Int {
    val o4197 = box(4197)
    o4197.v += g(box(4199).put(p(4200), p(4201)).v.toLong(), early(9) { x4202 -> f2(x4202, 0) }).toInt()
    o4197.w[(if (c(4205)) n(4207).let { if (it == null) throw Boom("x4211"); it + p(4212) } else return 1) % 3] += (sn(4219) ?: 0).toLong()
    t(o4197.v); t(o4197.w[0] + o4197.w[1] + o4197.w[2])
    intArrayOf(4, 5).forEach { i4221 ->
        intArrayOf(4, 5).forEach { i4222 ->
            times(3) { i4223 ->
                val a4224 = f3(i4222, i4223, i4221)
                var b4229 = (n(4231) ?: throw Boom("x4234"))
                require(c(4235) || c(4236)) { t(9); 1 }
            }
        }
        var i4236 = 0
        l4236@ while (i4236++ < 3) {
            var b4237 = (f3(p(4240), p(4241), i4221) + g(i4221, p(4245)) * 2) % 97
            b4237 = (if (c(4247)) f3(b4237, b4237++, i4221) else break@l4236)
        }
        repeat(3) { i4254 ->
            l4255@ for (i4255 in intArrayOf(3, 4)) {
                t(Pair(g(i4255, 9), early(p(4266)) { x4265 -> f2(x4265, p(4267)) }).second)
                val r4268 = IntArray(3)
                r4268[g(i4221, i4254) % 3] = f2(8, i4254)
                t(r4268[0] + r4268[1] * 2 + r4268[2] * 3)
                var b4275 = (if (c(4276)) p(4277) else throw Boom("x4280"))
            }
            val o4281 = box(4281)
            o4281.v = stackBuffer<Int, Int>(2) { q4282 -> for (j4282 in 0 until q4282.size) q4282[j4282] = f2(j4282, (when (p(4284) % 3) { 0 -> i4254; 1 -> 5; else -> throw Boom("x4287") })); V(i4254).plus2(p(4290), 6) + q4282[1] }
            o4281.w[(f2(i4221, i4254) + "${2}-${i4221}".length * 2) % 97 % 3] += box(4299).put(3, 8).v.toLong()
            t(o4281.v); t(o4281.w[0] + o4281.w[1] + o4281.w[2])
        }
    }
    intArrayOf(4, 5).forEach { i4302 ->
        t(box(4304).put(n(4305)!!, stackBuffer<Int, Int>(1) { q4306 -> q4306[0] = p(4307); q4306[q4306.size - 1] = q4306[0] + p(4308); q4306[0] % 97 }).v)
        t(run { var r4310 = 0; while (r4310 < 9) { r4310 += 4; if (!c(4310)) throw Boom("x4313") }; r4310 })
    }
    var b4315 = (when ((p(4318) + 0 * 2) % 97 % 3) { 0 -> (try { p(4321) } catch (e: Boom) { t(e.message); p(4322) }); 1 -> f3(p(4324), p(4325), 1); else -> return 4 })
    return 40
}
suspend fun f41(): Int {
    t(n(4332)!!)
    l4333@ for (i4333 in 0 until 3) {
        t(intArrayOf(i4333, 6)[2 % 2])
        var i4342 = 0
        l4342@ while (i4342++ < 3) {
            val r4343 = IntArray(3)
            r4343[box(4344).put(i4333, p(4346)).v % 3] += ((n(4349) ?: i4342) + run { if (c(4351)) return@run i4342; p(4353) } * 2) % 97
            t(r4343[0] + r4343[1] * 2 + r4343[2] * 3)
            require(c(4354) || c(4355)) { t(9); 1 }
        }
        if (c(4355)) {
            val a4356 = box(4357).put(p(4358), p(4359)).v
            var b4360 = (n(4362) ?: (if (c(4363) && p(4364) > (n(4365) ?: return i4333)) a4356 else p(4370)))
        } else {
            val a4371 = f3((n(4374) ?: throw Boom("x4377")), stackBuffer<Int, Int>(1) { q4378 -> q4378[0] = 8; q4378[q4378.size - 1] = q4378[0] + 2; q4378[0] % 97 }, stackBuffer<Int, Int>(1) { q4381 -> q4381[0] = i4333; q4381[q4381.size - 1] = q4381[0] + i4333; q4381[0] % 97 })
        }
    }
    t((when (f2(p(4387), 3) % 3) { 0 -> stackBuffer<Int, Int>(2) { q4389 -> for (j4389 in 0 until q4389.size) q4389[j4389] = f2(j4389, 4); 5 + q4389[1] }; 1 -> f2(2, 3); else -> return p(4396) }))
    intArrayOf(4, 5).forEach { i4399 ->
        t((n(4402) ?: return 2))
        var i4406 = 0
        l4406@ while (i4406++ < 3) {
            l4407@ for (i4407 in 1..3) {
                t((if (c(4413)) i4407 else return i4399))
                t(g(i4407, i4406))
            }
            if (c(4422)) {
                t((n(4425) ?: return i4399))
                val o4430 = box(4430)
                o4430.v += (if (c(4431) && 3 > (n(4433) ?: throw Boom("x4436"))) i4399 else 2)
                o4430.w[run { if (c(4439)) return@run Pair(i4399, 8).second; early(i4399) { x4443 -> f2(x4443, i4399) } } % 3] += (n(4447) ?: return 1).toLong()
                t(o4430.v); t(o4430.w[0] + o4430.w[1] + o4430.w[2])
                t((n(4454) ?: break@l4406))
            } else {
                t((n(4460) ?: break@l4406))
            }
            intArrayOf(4, 5).forEach { i4465 ->
                val r4466 = IntArray(3)
                r4466[f3(p(4468), i4406, i4399) % 3] += (try { i4399 } catch (e: Boom) { t(e.message); i4465 })
                t(r4466[0] + r4466[1] * 2 + r4466[2] * 3)
            }
        }
        times(3) { i4474 ->
            t((try { (when (3 % 3) { 0 -> p(4479); 1 -> p(4480); else -> throw Boom("x4483") }) } catch (e: Boom) { t(e.message); early(p(4485)) { x4484 -> f2(x4484, i4474) } }))
            l4487@ for (i4487 in listOf(1, 2)) {
                val r4492 = IntArray(3)
                r4492[(n(4494) ?: return i4474) % 3] = stackBuffer<Int, Int>(2) { q4499 -> q4499[0] = i4399; q4499[q4499.size - 1] = q4499[0] + p(4501); q4499[0] % 97 }
                t(r4492[0] + r4492[1] * 2 + r4492[2] * 3)
            }
            if (c(4502)) {
                val a4503 = (if (c(4504)) (4 + 6 * 2) % 97 else return i4474)
            } else {
                var b4512 = f2(p(4514), i4474)
            }
        }
    }
    pause()
    return 41
}
suspend fun f42(): Int {
    times(3) { i4516 ->
        intArrayOf(4, 5).forEach { i4517 ->
            val a4518 = intArrayOf(run { var r4520 = 0; for (j4520 in 0..2) { if (c(4520)) r4520++; r4520 += 9 }; r4520 % 97 }, (i4516 + 5 * 2) % 97)[(if (c(4525)) i4517 else i4516) % 2]
            if (c(4528)) {
                val o4529 = box(4529)
                o4529.v = box(4530).put((n(4532) ?: p(4533)), stackBuffer<Int, Int>(2) { q4534 -> for (j4534 in 0 until q4534.size) q4534[j4534] = f2(j4534, a4518); p(4536) + q4534[1] }).v
                o4529.w[stackBuffer<Int, Int>(2) { q4537 -> for (j4537 in 0 until q4537.size) q4537[j4537] = f2(j4537, i4516); i4516 + q4537[1] } % 3] += run { var r4540 = 0; for (j4540 in 0..1) { if (c(4540)) break; r4540 += (n(4542) ?: i4517) }; r4540 % 97 }.toLong()
                t(o4529.v); t(o4529.w[0] + o4529.w[1] + o4529.w[2])
                val r4544 = IntArray(3)
                r4544[stackBuffer<Int, Int>(2) { q4545 -> for (j4545 in 0 until q4545.size) q4545[j4545] = f2(j4545, p(4546)); i4516 + q4545[1] } % 3] = g(run { var r4549 = 0; while (r4549 < 9) { r4549 += 4; if (!c(4549)) return 9 }; r4549 }, chk(c(4553), a4518) { "m4553" })
                t(r4544[0] + r4544[1] * 2 + r4544[2] * 3)
            } else {
                val a4555 = stackBuffer<Int, Int>(2) { q4556 -> for (j4556 in 0 until q4556.size) q4556[j4556] = f2(j4556, i4516); p(4558) + q4556[1] }
            }
        }
        val a4559 = n(4561).let { if (it == null) throw Boom("x4564"); it + 1 }
        val a4566 = (if (c(4567) && p(4568) > (n(4569) ?: return 1)) p(4573) else a4559)
    }
    val a4575 = g(n(4578).let { if (it == null) throw Boom("x4582"); it + 2 }, s(4576))
    var i4584 = 0
    l4584@ while (i4584++ < 2) {
        if (c(4585)) {
            times(3) { i4586 ->
                var b4587 = chk(c(4588), i4584) { "m4588" }
            }
            if (c(4590)) {
                t((n(4593) ?: p(4594)))
                t(f2(p(4597), 0))
            } else {
                val o4599 = box(4599)
                o4599.v += n(4601).let { if (it == null) break@l4584; it + a4575 }
                o4599.w[n(4607).let { if (it == null) return 1; it + a4575 } % 3] += (n(4614) ?: continue@l4584).toLong()
                t(o4599.v); t(o4599.w[0] + o4599.w[1] + o4599.w[2])
            }
            var i4618 = 0
            l4618@ while (i4618++ < 3) {
                var b4619 = intArrayOf(i4618, a4575)[3 % 2]
                t(stackBuffer<Int, Int>(3) { q4625 -> q4625[0] = i4584; q4625[q4625.size - 1] = q4625[0] + b4619; q4625[0] % 97 })
                val o4628 = box(4628)
                o4628.v += (n(4630) ?: i4618)
                o4628.w[g((if (c(4633)) b4619 else break@l4618), (p(4639) + p(4640) * 2) % 97) % 3] += listOf(a4575, p(4643)).last().toLong()
                t(o4628.v); t(o4628.w[0] + o4628.w[1] + o4628.w[2])
            }
        } else {
            t((if (c(4645) && p(4646) > (n(4647) ?: return a4575)) 6 else p(4652)))
        }
        require(c(4653) || c(4654)) { t(9); 1 }
        val r4654 = IntArray(3)
        r4654[V(i4584).plus2(a4575, 1) % 3] = Pair(p(4660), a4575).second
        t(r4654[0] + r4654[1] * 2 + r4654[2] * 3)
    }
    val a4662 = box(4663).put(s(4664), run { var r4665 = 0; while (r4665 < 9) { r4665 += 4; if (!c(4665)) throw Boom("x4668") }; r4665 }).v
    return 42
}
val f43: suspend () -> Int = f43@{
    if (c(4669)) {
        var b4670 = s2(p(4672), p(4673))
        val o4674 = box(4674)
        o4674.v = f3(b4670, b4670++, 5)
        o4674.w[box(4677).put(p(4678), 2).v % 3] += early(s(4681)) { x4680 -> f2(x4680, (n(4683) ?: b4670)) }.toLong()
        t(o4674.v); t(o4674.w[0] + o4674.w[1] + o4674.w[2])
    } else {
        l4686@ for (i4686 in 1..3) {
            t(stackBuffer<Int, Int>(2) { q4694 -> for (j4694 in 0 until q4694.size) q4694[j4694] = f2(j4694, p(4695)); 7 + q4694[1] })
            l4697@ for (i4697 in 0..n(4698)!! % 3) {
                val a4699 = "${(n(4702) ?: return@f43 i4686)}-${(n(4707) ?: throw Boom("x4710"))}".length
                val a4711 = "${p(4713)}-${p(4714)}".length
            }
            l4715@ for (i4715 in 0 until 3) {
                require(c(4719) || c(4720))
                var b4720 = chk(c(4721), i4715) { "m4721" }
            }
        }
    }
    check(c(4723) || c(4724)) { t(9); 1 }
    t(run { var r4725 = 0; for (j4725 in 0..1) { if (c(4725)) r4725++; r4725 += stackBuffer<Int, Int>(2) { q4726 -> for (j4726 in 0 until q4726.size) q4726[j4726] = f2(j4726, p(4727)); 8 + q4726[1] } }; r4725 % 97 })
    var i4729 = 0
    l4729@ while (i4729++ < 2) {
        intArrayOf(4, 5).forEach { i4730 ->
            var b4731 = listOf(n(4733)!!, run { var r4734 = 0; while (r4734 < 9) { r4734 += 4; if (!c(4734)) break@l4729 }; r4734 }).last()
            val a4738 = s(4739)
        }
    }
    43
}
suspend fun f44(): Int {
    var i4740 = 0
    l4740@ while (i4740++ < 3) {
        l4741@ for (i4741 in intArrayOf(3, 4)) {
            intArrayOf(4, 5).forEach { i4748 ->
                val a4749 = chk(c(4750), run { if (c(4751)) return@run 1; 8 }) { "m4750" }
                val r4754 = IntArray(3)
                r4754[early(7) { x4755 -> f2(x4755, a4749) } % 3] = stackBuffer<Int, Int>(2) { q4758 -> for (j4758 in 0 until q4758.size) q4758[j4758] = f2(j4758, "${a4749}-${1}".length); Pair(p(4763), 2).second + q4758[1] }
                t(r4754[0] + r4754[1] * 2 + r4754[2] * 3)
            }
        }
        if (c(4765)) {
            var i4766 = 0
            l4766@ while (i4766++ < 2) {
                t(stackBuffer<Int, Int>(3) { q4768 -> q4768[0] = p(4769); q4768[q4768.size - 1] = q4768[0] + 2; q4768[0] % 97 })
                t(f2(i4766, 5))
            }
            l4775@ for (i4775 in intArrayOf(3, 4)) {
                t(stackBuffer<Int, Int>(2) { q4780 -> q4780[0] = i4740; q4780[q4780.size - 1] = q4780[0] + i4740; q4780[0] % 97 })
                require(c(4783) || c(4784)) { t(9); 1 }
            }
        } else {
            l4784@ for (i4784 in 3 downTo 1) {
                val a4789 = stackBuffer<Int, Int>(2) { q4790 -> q4790[0] = p(4791); q4790[q4790.size - 1] = q4790[0] + i4740; q4790[0] % 97 }
                t(run { var r4794 = 0; while (r4794 < 9) { r4794 += 4; if (!c(4794)) return a4789 }; r4794 })
            }
        }
        var b4799 = stackBuffer<Int, Int>(1) { q4800 -> q4800[0] = "${p(4802)}-${i4740}".length; q4800[q4800.size - 1] = q4800[0] + (if (c(4804)) i4740 else 6); q4800[0] % 97 }
    }
    t((sn(4810) ?: return 2))
    if (c(4814)) {
        var i4815 = 0
        l4815@ while (i4815++ < 2) {
            try {
                require(c(4817) || c(4818))
                var b4818 = box(4819).sput("${7}-${4}".length).v
            } catch (e: Boom) { t(e.message) } finally { t("f4816") }
        }
    } else {
        try {
            l4824@ for (i4824 in intArrayOf(3, 4)) {
                t((n(4831) ?: return p(4836)))
            }
            var b4837 = box(4838).sput("${3}-${2}".length).v
        } catch (e: Boom) { t(e.message) }
    }
    l4842@ for (i4842 in 0..s2(5, p(4845)) % 3) {
        t(s2(p(4848), p(4849)))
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
