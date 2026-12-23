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
    var b1 = n(3).let { if (it == null) return p(6); it + p(8) }
    b1 = run { if (c(10)) return@run box(11).sput(2).v; g(b1, 1) }
    l16@ for (i16 in intArrayOf(3, 4)) {
        b1 = s2(i16, p(23))
        if (c(24)) {
            try {
                val a26 = n(28).let { if (it == null) return 1; it + 8 }
                require(c(34) || c(35))
            } catch (e: Boom) { t(e.message) }
            if (c(35)) {
                val r36 = IntArray(3)
                r36[stackBuffer<Int, Int>(3) { q37 -> q37[0] = run { if (c(38)) return@run b1; b1 }; q37[q37.size - 1] = q37[0] + (n(42) ?: throw Boom("x43")); q37[0] % 97 } % 3] = f3(b1, b1++, f3(b1, i16, i16))
                t(r36[0] + r36[1] * 2 + r36[2] * 3)
                val r49 = IntArray(3)
                r49[early((b1 + 4 * 2) % 97) { x50 -> f2(x50, (if (c(54)) p(55) else return 4)) } % 3] = f2(i16, i16)
                t(r49[0] + r49[1] * 2 + r49[2] * 3)
            } else {
                var b62 = n(63)!!
            }
        } else {
            l64@ for (i64 in 3 downTo 1) {
                b1 = s2(p(76), i64)
            }
        }
        val a78 = (if (c(79) && b1 > (sn(82) ?: return 3)) p(86) else 5)
    }
    times(3) { i88 ->
        intArrayOf(4, 5).forEach { i89 ->
            var b90 = (n(92) ?: return p(96))
        }
    }
    return 0
}
suspend fun f1(): Int {
    t(run { var r98 = 0; for (j98 in 0..2) { if (c(98)) break; r98 += 8 }; r98 % 97 })
    l100@ for (i100 in intArrayOf(3, 4)) {
        l108@ for (i108 in 0 until 3) {
            require(c(112) || c(113))
            var b113 = g((when (i108 % 3) { 0 -> i108; 1 -> 3; else -> return i108 }), (if (c(122)) 4 else break@l100))
        }
        repeat(3) { i127 ->
            var b128 = (try { i100 } catch (e: Boom) { t(e.message); p(131) })
            l132@ for (i132 in 0..listOf(i100, b128).last() % 3) {
                val a136 = box(137).put(i127, i132).v
                val a140 = f3(i132, b128, i127)
            }
            t(listOf(8, b128).last())
        }
    }
    val r149 = IntArray(3)
    r149[stackBuffer<Int, Int>(2) { q150 -> for (j150 in 0 until q150.size) q150[j150] = f2(j150, (when (p(152) % 3) { 0 -> p(153); 1 -> p(154); else -> throw Boom("x155") })); g(p(157), 1) + q150[1] } % 3] = n(160).let { if (it == null) return 8; it + p(166) }
    t(r149[0] + r149[1] * 2 + r149[2] * 3)
    var b167 = (if (c(168)) run { var r169 = 0; for (j169 in 0..1) { if (c(169)) r169++; r169 += 8 }; r169 % 97 } else (n(172) ?: return p(174)))
    return 1
}
suspend fun f2(): Int {
    l177@ for (i177 in 1..3) {
        if (c(182)) {
            if (c(183)) {
                check(c(184) || c(185)) { t(9); 1 }
                val a185 = stackBuffer<Int, Int>(2) { q186 -> for (j186 in 0 until q186.size) q186[j186] = f2(j186, box(187).put(p(188), i177).v); stackBuffer<Int, Int>(1) { q190 -> q190[0] = 5; q190[q190.size - 1] = q190[0] + p(192); q190[0] % 97 } + q186[1] }
            } else {
                t(stackBuffer<Int, Int>(1) { q194 -> q194[0] = p(195); q194[q194.size - 1] = q194[0] + 3; q194[0] % 97 })
            }
            var b197 = run { if (c(198)) return@run (try { p(200) } catch (e: Boom) { t(e.message); 6 }); (n(203) ?: i177) }
            l205@ for (i205 in intArrayOf(3, 4)) {
                val a210 = (n(212) ?: return i177)
            }
        } else {
            l217@ for (i217 in listOf(1, 2)) {
                val o224 = box(224)
                o224.v += "${stackBuffer<Int, Int>(1) { q226 -> q226[0] = i217; q226[q226.size - 1] = q226[0] + i217; q226[0] % 97 }}-${(if (c(229)) p(230) else continue@l177)}".length
                o224.w[listOf(g(i177, 8), stackBuffer<Int, Int>(2) { q238 -> for (j238 in 0 until q238.size) q238[j238] = f2(j238, i177); p(240) + q238[1] }).last() % 3] += (if (c(241)) i177 else break@l217).toLong()
                t(o224.v); t(o224.w[0] + o224.w[1] + o224.w[2])
                var b246 = V(p(248)).plus2(i217, i217)
            }
        }
    }
    times(3) { i251 ->
        val o252 = box(252)
        o252.v += f3(i251, 4, i251)
        o252.w[(n(258) ?: return 0) % 3] += Pair(6, p(266)).second.toLong()
        t(o252.v); t(o252.w[0] + o252.w[1] + o252.w[2])
        t(chk(c(268), 5) { "m268" })
    }
    try {
        val a271 = (n(273) ?: p(275))
    } catch (e: Boom) { t(e.message) } finally { t("f270") }
    val a276 = n(277)!!
    return 2
}
val f3: suspend () -> Int = f3@{
    l278@ for (i278 in 0 until 3) {
        val a281 = (try { 6 } catch (e: Boom) { t(e.message); i278 })
    }
    val a285 = (if (c(286)) p(287) else return@f3 8)
    l291@ for (i291 in listOf(1, 2)) {
        require(c(293) || c(294))
        try {
            if (c(295)) {
                t(g((i291 + i291 * 2) % 97, Pair(i291, a285).second))
            } else {
                require(c(304) || c(305))
            }
        } catch (e: Boom) { t(e.message) } finally { t("f294") }
    }
    val a305 = f3(8, p(308), a285)
    3
}
suspend fun f4(): Int {
    t(s2(stackBuffer<Int, Int>(3) { q312 -> q312[0] = 6; q312[q312.size - 1] = q312[0] + p(314); q312[0] % 97 }, intArrayOf(1, p(317))[6 % 2]))
    l319@ for (i319 in 0..(n(321) ?: return p(324)) % 3) {
        val a326 = (n(328) ?: break@l319)
    }
    val r333 = IntArray(3)
    r333[listOf((if (c(335)) p(336) else throw Boom("x339")), (when (8 % 3) { 0 -> p(342); 1 -> p(343); else -> return p(345) })).last() % 3] = stackBuffer<Int, Int>(2) { q347 -> q347[0] = stackBuffer<Int, Int>(2) { q348 -> for (j348 in 0 until q348.size) q348[j348] = f2(j348, 5); 2 + q348[1] }; q347[q347.size - 1] = q347[0] + box(351).put(9, p(353)).v; q347[0] % 97 }
    t(r333[0] + r333[1] * 2 + r333[2] * 3)
    require(c(354) || c(355)) { t(9); 1 }
    return 4
}
suspend fun f5(): Int {
    l355@ for (i355 in 0..stackBuffer<Int, Int>(1) { q356 -> q356[0] = p(357); q356[q356.size - 1] = q356[0] + 5; q356[0] % 97 } % 3) {
        var i359 = 0
        l359@ while (i359++ < 2) {
            val a360 = stackBuffer<Int, Int>(2) { q361 -> for (j361 in 0 until q361.size) q361[j361] = f2(j361, stackBuffer<Int, Int>(2) { q362 -> for (j362 in 0 until q362.size) q362[j362] = f2(j362, i355); i359 + q362[1] }); (if (c(365) && i355 > (n(367) ?: throw Boom("x368"))) i359 else i355) + q361[1] }
            require(c(371) || c(372)) { t(9); 1 }
        }
    }
    l372@ for (i372 in listOf(1, 2)) {
        var b376 = f3(i372, i372, i372)
    }
    t(n(383).let { if (it == null) throw Boom("x386"); it + 3 })
    if (c(388)) {
        t((when (p(391) % 3) { 0 -> 9; 1 -> 2; else -> return 2 }))
        if (c(397)) {
            t(run { var r399 = 0; for (j399 in 0..2) { if (c(399)) break; r399 += p(400) }; r399 % 97 })
            try {
                require(c(402) || c(403))
            } catch (e: Boom) { t(e.message) } finally { t("f401") }
        } else {
            try {
                val o404 = box(404)
                o404.v = (if (c(405)) p(406) else throw Boom("x409"))
                o404.w[n(410)!! % 3] += g(chk(c(412), 7) { "m412" }.toLong(), (if (c(414)) p(415) else throw Boom("x418"))).toInt().toLong()
                t(o404.v); t(o404.w[0] + o404.w[1] + o404.w[2])
                require(c(419) || c(420)) { t(9); 1 }
                check(c(420) || c(421))
            } catch (e: Boom) { t(e.message) } finally { t("f403") }
        }
    } else {
        val a421 = "${3}-${8}".length
    }
    pause()
    return 5
}
suspend fun f6(): Int {
    val a425 = run { var r426 = 0; while (r426 < 9) { r426 += 4; if (!c(426)) throw Boom("x429") }; r426 }
    val r431 = IntArray(3)
    r431[(n(433) ?: throw Boom("x437")) % 3] += (when (a425 % 3) { 0 -> 0; 1 -> p(442); else -> throw Boom("x445") })
    t(r431[0] + r431[1] * 2 + r431[2] * 3)
    l446@ for (i446 in 2 downTo 1) {
        val r450 = IntArray(3)
        r450[n(452).let { if (it == null) throw Boom("x455"); it + i446 } % 3] = f3(i446, i446, i446)
        t(r450[0] + r450[1] * 2 + r450[2] * 3)
        var b462 = g("${5}-${p(466)}".length.toLong(), run { if (c(467)) return@run p(468); a425 }).toInt()
        val a470 = stackBuffer<Int, Int>(2) { q471 -> for (j471 in 0 until q471.size) q471[j471] = f2(j471, n(473).let { if (it == null) throw Boom("x474"); it + 0 }); g(1.toLong(), p(478)).toInt() + q471[1] }
    }
    require(c(479) || c(480))
    return 6
}
val f7: suspend () -> Int = f7@{
    val o480 = box(480)
    o480.v += chk(c(481), 9) { "m481" }
    o480.w[(sn(485) ?: s(486)) % 3] += (n(488) ?: return@f7 1).toLong()
    t(o480.v); t(o480.w[0] + o480.w[1] + o480.w[2])
    val a493 = s(494)
    l495@ for (i495 in 0 until 2) {
        t(stackBuffer<Int, Int>(2) { q500 -> q500[0] = Pair(a493, 9).second; q500[q500.size - 1] = q500[0] + stackBuffer<Int, Int>(2) { q504 -> for (j504 in 0 until q504.size) q504[j504] = f2(j504, 7); a493 + q504[1] }; q500[0] % 97 })
        val a507 = listOf(a493, a493).last()
        intArrayOf(4, 5).forEach { i511 ->
            l512@ for (i512 in 0 until 3) {
                val o517 = box(517)
                o517.v = (n(519) ?: 4)
                o517.w[stackBuffer<Int, Int>(3) { q521 -> q521[0] = (p(523) + p(524) * 2) % 97; q521[q521.size - 1] = q521[0] + "${a507}-${a507}".length; q521[0] % 97 } % 3] += stackBuffer<Int, Int>(2) { q528 -> for (j528 in 0 until q528.size) q528[j528] = f2(j528, i511); i511 + q528[1] }.toLong()
                t(o517.v); t(o517.w[0] + o517.w[1] + o517.w[2])
                var b531 = V(a507).plus2(a507, i512)
            }
            var b536 = (if (c(537) && i511 > (n(539) ?: continue@l495)) p(543) else a507)
            l545@ for (i545 in 2 downTo 1) {
                val a549 = (n(551) ?: throw Boom("x554"))
            }
        }
    }
    val a555 = g(7, 6)
    7
}
suspend fun f8(): Int {
    try {
        t((if (c(561) && s2(p(563), 1) > (sn(566) ?: return 2)) g(p(572), p(573)) else early(1) { x574 -> f2(x574, p(576)) }))
        t(intArrayOf(f2(4, p(581)), run { var r582 = 0; for (j582 in 0..2) { if (c(582)) r582++; r582 += 8 }; r582 % 97 })[f2(9, 9) % 2])
        val o587 = box(587)
        o587.v = ((p(590) + 7 * 2) % 97 + early(6) { x592 -> f2(x592, 8) } * 2) % 97
        o587.w[(if (c(595)) p(596) else return 4) % 3] += listOf(stackBuffer<Int, Int>(2) { q601 -> for (j601 in 0 until q601.size) q601[j601] = f2(j601, p(602)); 6 + q601[1] }, s2(4, p(606))).last().toLong()
        t(o587.v); t(o587.w[0] + o587.w[1] + o587.w[2])
    } catch (e: Boom) { t(e.message) }
    val o607 = box(607)
    o607.v = Pair(n(610).let { if (it == null) return 7; it + 2 }, run { var r616 = 0; while (r616 < 9) { r616 += 4; if (!c(616)) return p(617) }; r616 }).second
    o607.w[s2(s2(0, 8), (if (c(624) && p(625) > (n(626) ?: return p(628))) p(631) else p(632))) % 3] += s(633).toLong()
    t(o607.v); t(o607.w[0] + o607.w[1] + o607.w[2])
    l634@ for (i634 in listOf(1, 2)) {
        val a637 = g(p(639), i634)
        if (c(641)) {
            require(c(642) || c(643)) { t(9); 1 }
        } else {
            var b643 = (if (c(644) && n(645)!! > (n(646) ?: continue@l634)) (a637 + i634 * 2) % 97 else "${i634}-${p(656)}".length)
        }
    }
    val a657 = "${(if (c(659) && p(660) > (sn(662) ?: throw Boom("x665"))) p(666) else 3)}-${(p(669) + p(670) * 2) % 97}".length
    return 8
}
suspend fun f9(): Int {
    t((n(673) ?: p(675)))
    check(c(676) || c(677))
    t(f3(p(679), 2, 8))
    try {
        t(f2(3, p(686)))
    } catch (e: Boom) { t(e.message) } finally { t("f682") }
    return 9
}
suspend fun f10(): Int {
    val a687 = (1 + p(690) * 2) % 97
    val a691 = early(p(693)) { x692 -> f2(x692, a687) }
    l695@ for (i695 in 3 downTo 1) {
        if (c(700)) {
            var i701 = 0
            l701@ while (i701++ < 2) {
                var b702 = (when ((try { a687 } catch (e: Boom) { t(e.message); a687 }) % 3) { 0 -> stackBuffer<Int, Int>(2) { q707 -> for (j707 in 0 until q707.size) q707[j707] = f2(j707, i695); a687 + q707[1] }; 1 -> n(710)!!; else -> throw Boom("x713") })
                val r715 = IntArray(3)
                r715[f2(b702, run { b702 = b702; b702 + 1 }) % 3] = (n(719) ?: throw Boom("x722"))
                t(r715[0] + r715[1] * 2 + r715[2] * 3)
                t(f3((if (c(725) && a691 > (n(727) ?: continue@l701)) b702 else b702), (if (c(733) && p(734) > (n(735) ?: break@l701)) a691 else p(740)), n(742).let { if (it == null) return a691; it + 7 }))
            }
        } else {
            var b747 = (n(749) ?: p(750))
        }
        var i751 = 0
        l751@ while (i751++ < 2) {
            intArrayOf(4, 5).forEach { i752 ->
                val a753 = (n(755) ?: throw Boom("x758"))
            }
            intArrayOf(4, 5).forEach { i759 ->
                t(stackBuffer<Int, Int>(1) { q761 -> q761[0] = a691; q761[q761.size - 1] = q761[0] + p(763); q761[0] % 97 })
                var b764 = stackBuffer<Int, Int>(2) { q765 -> q765[0] = stackBuffer<Int, Int>(2) { q766 -> for (j766 in 0 until q766.size) q766[j766] = f2(j766, 5); 7 + q766[1] }; q765[q765.size - 1] = q765[0] + (i751 + i759 * 2) % 97; q765[0] % 97 }
                val o772 = box(772)
                o772.v += (n(774) ?: break@l751)
                o772.w[n(779)!! % 3] += f2(i751, i751).toLong()
                t(o772.v); t(o772.w[0] + o772.w[1] + o772.w[2])
            }
            check(c(783) || c(784)) { t(9); 1 }
        }
        var b784 = f2(9, p(787))
    }
    val a788 = s2(3, a691)
    return 10
}
val f11: suspend () -> Int = f11@{
    val r792 = IntArray(3)
    r792[stackBuffer<Int, Int>(2) { q793 -> for (j793 in 0 until q793.size) q793[j793] = f2(j793, (p(795) + 8 * 2) % 97); stackBuffer<Int, Int>(3) { q797 -> q797[0] = p(798); q797[q797.size - 1] = q797[0] + 8; q797[0] % 97 } + q793[1] } % 3] += stackBuffer<Int, Int>(1) { q800 -> q800[0] = stackBuffer<Int, Int>(1) { q801 -> q801[0] = 5; q801[q801.size - 1] = q801[0] + 3; q801[0] % 97 }; q800[q800.size - 1] = q800[0] + stackBuffer<Int, Int>(2) { q804 -> for (j804 in 0 until q804.size) q804[j804] = f2(j804, p(805)); p(806) + q804[1] }; q800[0] % 97 }
    t(r792[0] + r792[1] * 2 + r792[2] * 3)
    l807@ for (i807 in intArrayOf(3, 4)) {
        try {
            if (c(812)) {
                t(listOf((if (c(815)) p(816) else 3), early(p(819)) { x818 -> f2(x818, 3) }).last())
                val a821 = stackBuffer<Int, Int>(2) { q822 -> for (j822 in 0 until q822.size) q822[j822] = f2(j822, Pair(i807, p(825)).second); stackBuffer<Int, Int>(2) { q826 -> for (j826 in 0 until q826.size) q826[j826] = f2(j826, p(827)); i807 + q826[1] } + q822[1] }
            } else {
                t(g((n(832) ?: return@f11 p(834)).toLong(), (n(837) ?: p(838))).toInt())
            }
            t(stackBuffer<Int, Int>(2) { q840 -> for (j840 in 0 until q840.size) q840[j840] = f2(j840, p(841)); p(842) + q840[1] })
        } catch (e: Boom) { t(e.message) }
        val r843 = IntArray(3)
        r843[V(f3(i807, 7, 3)).plus2((if (c(849)) p(850) else throw Boom("x853")), run { var r854 = 0; for (j854 in 0..1) { if (c(854)) continue; r854 += p(855) }; r854 % 97 }) % 3] += (if (c(856) && p(857) > (n(858) ?: throw Boom("x861"))) 3 else 2)
        t(r843[0] + r843[1] * 2 + r843[2] * 3)
        l864@ for (i864 in listOf(1, 2)) {
            t(stackBuffer<Int, Int>(2) { q871 -> for (j871 in 0 until q871.size) q871[j871] = f2(j871, i807); i807 + q871[1] })
        }
    }
    try {
        val a875 = f2(6, 1)
        l879@ for (i879 in listOf(1, 2)) {
            val a888 = g(p(890).toLong(), p(891)).toInt()
            repeat(2) { i892 ->
                var b893 = stackBuffer<Int, Int>(1) { q894 -> q894[0] = i879; q894[q894.size - 1] = q894[0] + 2; q894[0] % 97 }
                val r897 = IntArray(3)
                r897[run { if (c(898)) return@run (n(900) ?: continue@l879); stackBuffer<Int, Int>(2) { q904 -> for (j904 in 0 until q904.size) q904[j904] = f2(j904, a888); i879 + q904[1] } } % 3] = n(907)!!
                t(r897[0] + r897[1] * 2 + r897[2] * 3)
                var b908 = (box(910).put(b893, b893).v + (if (c(913)) p(914) else 4) * 2) % 97
            }
        }
        times(2) { i916 ->
            val r917 = IntArray(3)
            r917[(try { p(919) } catch (e: Boom) { t(e.message); i916 }) % 3] += stackBuffer<Int, Int>(3) { q921 -> q921[0] = f3(i916, a875, p(925)); q921[q921.size - 1] = q921[0] + stackBuffer<Int, Int>(1) { q926 -> q926[0] = p(927); q926[q926.size - 1] = q926[0] + p(928); q926[0] % 97 }; q921[0] % 97 }
            t(r917[0] + r917[1] * 2 + r917[2] * 3)
            intArrayOf(4, 5).forEach { i929 ->
                val o930 = box(930)
                o930.v += stackBuffer<Int, Int>(1) { q931 -> q931[0] = 7; q931[q931.size - 1] = q931[0] + i916; q931[0] % 97 }
                o930.w[(if (c(934)) box(935).put(i929, a875).v else (n(939) ?: i916)) % 3] += run { var r941 = 0; for (j941 in 0..2) { if (c(941)) r941++; r941 += (if (c(942) && 1 > (n(944) ?: return@f11 p(945))) i916 else 4) }; r941 % 97 }.toLong()
                t(o930.v); t(o930.w[0] + o930.w[1] + o930.w[2])
                t(stackBuffer<Int, Int>(2) { q951 -> for (j951 in 0 until q951.size) q951[j951] = f2(j951, p(952)); a875 + q951[1] })
                val o954 = box(954)
                o954.v = "${(i916 + i929 * 2) % 97}-${V(i929).plus2(a875, 9)}".length
                o954.w[n(964).let { if (it == null) return@f11 6; it + 0 } % 3] += V(intArrayOf(p(972), i929)[p(974) % 2]).plus2(n(975)!!, f2(7, p(978))).toLong()
                t(o954.v); t(o954.w[0] + o954.w[1] + o954.w[2])
            }
            l979@ for (i979 in 3 downTo 1) {
                val a985 = (n(987) ?: continue@l979)
                val r991 = IntArray(3)
                r991[g("${p(994)}-${p(995)}".length, "${a985}-${9}".length) % 3] += run { var r999 = 0; while (r999 < 9) { r999 += 4; if (!c(999)) return@f11 i916 }; r999 }
                t(r991[0] + r991[1] * 2 + r991[2] * 3)
            }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f874") }
    val o1003 = box(1003)
    o1003.v += (if (c(1004) && p(1005) > (n(1006) ?: return@f11 p(1007))) 2 else p(1011))
    o1003.w[early(g(6, p(1015))) { x1012 -> f2(x1012, (when (9 % 3) { 0 -> p(1018); 1 -> p(1019); else -> return@f11 8 })) } % 3] += f3(p(1024), 1, 3).toLong()
    t(o1003.v); t(o1003.w[0] + o1003.w[1] + o1003.w[2])
    11
}
suspend fun f12(): Int {
    l1027@ for (i1027 in listOf(1, 2)) {
        repeat(3) { i1030 ->
            t((n(1033) ?: break@l1027))
            var i1038 = 0
            l1038@ while (i1038++ < 2) {
                val o1039 = box(1039)
                o1039.v = (if (c(1040)) i1038 else throw Boom("x1044"))
                o1039.w[Pair(Pair(i1027, i1027).second, (n(1050) ?: return 4)).second % 3] += (n(1055) ?: stackBuffer<Int, Int>(2) { q1056 -> for (j1056 in 0 until q1056.size) q1056[j1056] = f2(j1056, i1030); i1038 + q1056[1] }).toLong()
                t(o1039.v); t(o1039.w[0] + o1039.w[1] + o1039.w[2])
            }
        }
        t(stackBuffer<Int, Int>(1) { q1060 -> q1060[0] = p(1061); q1060[q1060.size - 1] = q1060[0] + i1027; q1060[0] % 97 })
    }
    l1063@ for (i1063 in 2 downTo 1) {
        check(c(1067) || c(1068))
        val o1068 = box(1068)
        o1068.v = (when ((n(1071) ?: continue@l1063) % 3) { 0 -> "${i1063}-${i1063}".length; 1 -> V(4).plus2(3, p(1081)); else -> return i1063 })
        o1068.w[stackBuffer<Int, Int>(2) { q1086 -> for (j1086 in 0 until q1086.size) q1086[j1086] = f2(j1086, i1063); p(1088) + q1086[1] } % 3] += (try { early(i1063) { x1090 -> f2(x1090, 9) } } catch (e: Boom) { t(e.message); run { if (c(1093)) return@run p(1094); 0 } }).toLong()
        t(o1068.v); t(o1068.w[0] + o1068.w[1] + o1068.w[2])
    }
    l1096@ for (i1096 in 0 until 3) {
        try {
            l1101@ for (i1101 in 0..(if (c(1102) && p(1103) > (n(1104) ?: return 0)) i1096 else p(1109)) % 3) {
                val r1110 = IntArray(3)
                r1110[(n(1112) ?: break@l1101) % 3] += (try { p(1117) } catch (e: Boom) { t(e.message); p(1118) })
                t(r1110[0] + r1110[1] * 2 + r1110[2] * 3)
            }
            val o1119 = box(1119)
            o1119.v = (if (c(1120)) listOf(3, p(1123)).last() else n(1124)!!)
            o1119.w[g(p(1126), 5) % 3] += stackBuffer<Int, Int>(1) { q1128 -> q1128[0] = run { var r1129 = 0; while (r1129 < 9) { r1129 += 4; if (!c(1129)) throw Boom("x1130") }; r1129 }; q1128[q1128.size - 1] = q1128[0] + "${2}-${i1096}".length; q1128[0] % 97 }.toLong()
            t(o1119.v); t(o1119.w[0] + o1119.w[1] + o1119.w[2])
            var b1134 = n(1135)!!
        } catch (e: Boom) { t(e.message) } finally { t("f1100") }
        val a1136 = g(5, i1096)
    }
    var b1140 = (if (c(1141) && p(1142) > (n(1143) ?: throw Boom("x1147"))) p(1148) else 5)
    return 12
}
suspend fun f13(): Int {
    val o1150 = box(1150)
    o1150.v += (if (c(1151) && p(1152) > (n(1153) ?: return 8)) p(1158) else 2)
    o1150.w[box(1160).put(5, 2).v % 3] += Pair(p(1164), 4).second.toLong()
    t(o1150.v); t(o1150.w[0] + o1150.w[1] + o1150.w[2])
    if (c(1166)) {
        try {
            l1168@ for (i1168 in 0 until 3) {
                require(c(1173) || c(1174))
            }
        } catch (e: Boom) { t(e.message) }
        l1174@ for (i1174 in listOf(1, 2)) {
            if (c(1177)) {
                t(s(1179))
            } else {
                t(Pair(5, p(1183)).second)
            }
            var b1184 = (try { chk(c(1186), p(1187)) { "m1186" } } catch (e: Boom) { t(e.message); "${1}-${p(1190)}".length })
            repeat(3) { i1191 ->
                val a1192 = listOf(b1184, p(1195)).last()
                var b1196 = f2(p(1198), p(1199))
                t(stackBuffer<Int, Int>(2) { q1201 -> for (j1201 in 0 until q1201.size) q1201[j1201] = f2(j1201, g(b1196.toLong(), 6).toInt()); g(a1192, 0) + q1201[1] })
            }
        }
    } else {
        require(c(1208) || c(1209)) { t(9); 1 }
    }
    l1209@ for (i1209 in listOf(1, 2)) {
        l1211@ for (i1211 in listOf(1, 2)) {
            t(((n(1216) ?: break@l1209) + (n(1221) ?: 5) * 2) % 97)
            var i1223 = 0
            l1223@ while (i1223++ < 3) {
                var b1224 = n(1226).let { if (it == null) break@l1209; it + 3 }
                require(c(1232) || c(1233)) { t(9); 1 }
            }
        }
        l1233@ for (i1233 in listOf(1, 2)) {
            l1237@ for (i1237 in 0 until 3) {
                t(n(1242)!!)
            }
            repeat(3) { i1243 ->
                var b1244 = (when (2 % 3) { 0 -> i1209; 1 -> i1243; else -> return i1233 })
                val r1252 = IntArray(3)
                r1252["${p(1254)}-${p(1255)}".length % 3] += n(1257).let { if (it == null) break@l1209; it + i1209 }
                t(r1252[0] + r1252[1] * 2 + r1252[2] * 3)
                val a1262 = stackBuffer<Int, Int>(2) { q1263 -> for (j1263 in 0 until q1263.size) q1263[j1263] = f2(j1263, i1233); i1209 + q1263[1] }
            }
        }
        intArrayOf(4, 5).forEach { i1266 ->
            var i1267 = 0
            l1267@ while (i1267++ < 2) {
                t(g(4.toLong(), p(1271)).toInt())
            }
            val a1272 = chk(c(1273), (n(1275) ?: break@l1209)) { "m1273" }
        }
    }
    l1279@ for (i1279 in listOf(1, 2)) {
        val o1283 = box(1283)
        o1283.v += stackBuffer<Int, Int>(2) { q1284 -> for (j1284 in 0 until q1284.size) q1284[j1284] = f2(j1284, stackBuffer<Int, Int>(1) { q1285 -> q1285[0] = i1279; q1285[q1285.size - 1] = q1285[0] + p(1287); q1285[0] % 97 }); f2(4, 4) + q1284[1] }
        o1283.w[run { var r1291 = 0; for (j1291 in 0..1) { if (c(1291)) r1291++; r1291 += p(1292) }; r1291 % 97 } % 3] += stackBuffer<Int, Int>(2) { q1293 -> for (j1293 in 0 until q1293.size) q1293[j1293] = f2(j1293, 9); i1279 + q1293[1] }.toLong()
        t(o1283.v); t(o1283.w[0] + o1283.w[1] + o1283.w[2])
        val a1296 = s2(stackBuffer<Int, Int>(1) { q1298 -> q1298[0] = i1279; q1298[q1298.size - 1] = q1298[0] + 4; q1298[0] % 97 }, stackBuffer<Int, Int>(2) { q1301 -> for (j1301 in 0 until q1301.size) q1301[j1301] = f2(j1301, i1279); i1279 + q1301[1] })
    }
    return 13
}
suspend fun f14(): Int {
    val a1304 = V(8).plus2(8, 8)
    var b1309 = stackBuffer<Int, Int>(2) { q1310 -> for (j1310 in 0 until q1310.size) q1310[j1310] = f2(j1310, g(a1304.toLong(), p(1313)).toInt()); f2(9, a1304) + q1310[1] }
    var i1317 = 0
    l1317@ while (i1317++ < 3) {
        l1318@ for (i1318 in intArrayOf(3, 4)) {
            if (c(1324)) {
                var b1325 = (sn(1328) ?: return i1317)
                require(c(1332) || c(1333)) { t(9); 1 }
                t(s(1334))
            } else {
                t(s2("${a1304}-${i1318}".length, chk(c(1340), i1318) { "m1340" }))
            }
            t(n(1343)!!)
            var b1344 = stackBuffer<Int, Int>(2) { q1345 -> for (j1345 in 0 until q1345.size) q1345[j1345] = f2(j1345, (when (4 % 3) { 0 -> p(1348); 1 -> a1304; else -> throw Boom("x1350") })); run { var r1351 = 0; for (j1351 in 0..2) { if (c(1351)) r1351++; r1351 += b1309 }; r1351 % 97 } + q1345[1] }
        }
        val o1353 = box(1353)
        o1353.v += (sn(1356) ?: break@l1317)
        o1353.w[V(i1317).plus2(5, a1304) % 3] += f2(a1304, p(1366)).toLong()
        t(o1353.v); t(o1353.w[0] + o1353.w[1] + o1353.w[2])
    }
    l1367@ for (i1367 in 0..(if (c(1368) && b1309 > (n(1370) ?: return b1309)) a1304 else p(1376)) % 3) {
        l1377@ for (i1377 in 0 until 2) {
            l1381@ for (i1381 in 0 until 2) {
                val a1385 = (try { run { var r1387 = 0; while (r1387 < 9) { r1387 += 4; if (!c(1387)) return i1381 }; r1387 } } catch (e: Boom) { t(e.message); f2(b1309, i1381) })
                val r1394 = IntArray(3)
                r1394[box(1395).put((n(1397) ?: break@l1367), stackBuffer<Int, Int>(1) { q1401 -> q1401[0] = p(1402); q1401[q1401.size - 1] = q1401[0] + a1385; q1401[0] % 97 }).v % 3] += run { if (c(1404)) return@run chk(c(1405), i1381) { "m1405" }; intArrayOf(i1377, 8)[2 % 2] }
                t(r1394[0] + r1394[1] * 2 + r1394[2] * 3)
            }
        }
    }
    return 14
}
val f15: suspend () -> Int = f15@{
    val a1411 = f3(p(1413), p(1414), 5)
    val o1416 = box(1416)
    o1416.v = stackBuffer<Int, Int>(3) { q1417 -> q1417[0] = p(1418); q1417[q1417.size - 1] = q1417[0] + p(1419); q1417[0] % 97 }
    o1416.w[Pair(g(p(1422), a1411), listOf(a1411, 2).last()).second % 3] += box(1427).sput(listOf(5, p(1430)).last()).v.toLong()
    t(o1416.v); t(o1416.w[0] + o1416.w[1] + o1416.w[2])
    var b1431 = s2(sn(1435).let { if (it == null) return@f15 6; it + p(1439) }, (a1411 + a1411 * 2) % 97)
    val o1443 = box(1443)
    o1443.v = V(g(0.toLong(), b1431).toInt()).plus2(listOf(6, p(1450)).last(), box(1451).put(p(1452), a1411).v)
    o1443.w[(n(1455) ?: return@f15 a1411) % 3] += stackBuffer<Int, Int>(2) { q1461 -> for (j1461 in 0 until q1461.size) q1461[j1461] = f2(j1461, (n(1463) ?: throw Boom("x1464"))); (try { b1431 } catch (e: Boom) { t(e.message); p(1467) }) + q1461[1] }.toLong()
    t(o1443.v); t(o1443.w[0] + o1443.w[1] + o1443.w[2])
    15
}
suspend fun f16(): Int {
    val a1468 = stackBuffer<Int, Int>(2) { q1469 -> q1469[0] = 1; q1469[q1469.size - 1] = q1469[0] + p(1471); q1469[0] % 97 }
    l1472@ for (i1472 in listOf(1, 2)) {
        l1480@ for (i1480 in 2 downTo 1) {
            if (c(1488)) {
                val a1489 = listOf(a1468, i1472).last()
                check(c(1493) || c(1494)) { t(9); 1 }
            } else {
                val a1494 = run { var r1495 = 0; while (r1495 < 9) { r1495 += 4; if (!c(1495)) throw Boom("x1498") }; r1495 }
            }
            intArrayOf(4, 5).forEach { i1500 ->
                val o1501 = box(1501)
                o1501.v += g(a1468, i1500)
                o1501.w[run { if (c(1505)) return@run i1472; a1468 } % 3] += n(1509).let { if (it == null) continue@l1480; it + p(1513) }.toLong()
                t(o1501.v); t(o1501.w[0] + o1501.w[1] + o1501.w[2])
            }
            if (c(1514)) {
                t((n(1518).let { if (it == null) continue@l1472; it + i1480 } + chk(c(1523), i1472) { "m1523" } * 2) % 97)
                val a1525 = g(stackBuffer<Int, Int>(2) { q1527 -> for (j1527 in 0 until q1527.size) q1527[j1527] = f2(j1527, p(1528)); i1472 + q1527[1] }, (if (c(1530) && p(1531) > (n(1532) ?: return i1480)) i1480 else i1472))
            } else {
                var b1538 = (when (p(1540) % 3) { 0 -> i1480; 1 -> a1468; else -> break@l1480 })
            }
        }
        l1546@ for (i1546 in 3 downTo 1) {
            l1548@ for (i1548 in intArrayOf(3, 4)) {
                require(c(1551) || c(1552)) { t(9); 1 }
            }
            val r1552 = IntArray(3)
            r1552[s(1553) % 3] = "${g(a1468, i1472)}-${Pair(p(1559), i1546).second}".length
            t(r1552[0] + r1552[1] * 2 + r1552[2] * 3)
            l1561@ for (i1561 in 3 downTo 1) {
                val a1563 = early(listOf(a1468, p(1567)).last()) { x1564 -> f2(x1564, (if (c(1568)) i1472 else continue@l1472)) }
                val a1573 = run { var r1574 = 0; for (j1574 in 0..2) { if (c(1574)) break; r1574 += f2(a1563, 8) }; r1574 % 97 }
            }
        }
    }
    t(s2(s(1580), run { var r1581 = 0; while (r1581 < 9) { r1581 += 4; if (!c(1581)) throw Boom("x1584") }; r1581 }))
    l1585@ for (i1585 in 0..stackBuffer<Int, Int>(3) { q1586 -> q1586[0] = a1468; q1586[q1586.size - 1] = q1586[0] + a1468; q1586[0] % 97 } % 3) {
        var b1589 = (0 + a1468 * 2) % 97
        if (c(1593)) {
            val a1594 = run { if (c(1595)) return@run i1585; 5 }
            try {
                check(c(1599) || c(1600))
                t((n(1602) ?: return a1594))
            } catch (e: Boom) { t(e.message) }
        } else {
            val o1607 = box(1607)
            o1607.v += box(1608).put(b1589, p(1610)).v
            o1607.w[run { var r1611 = 0; for (j1611 in 0..1) { if (c(1611)) r1611++; r1611 += (if (c(1612)) i1585 else b1589) }; r1611 % 97 } % 3] += run { var r1615 = 0; for (j1615 in 0..2) { if (c(1615)) r1615++; r1615 += box(1616).put(b1589, a1468).v }; r1615 % 97 }.toLong()
            t(o1607.v); t(o1607.w[0] + o1607.w[1] + o1607.w[2])
        }
        if (c(1619)) {
            if (c(1620)) {
                t(stackBuffer<Int, Int>(2) { q1622 -> for (j1622 in 0 until q1622.size) q1622[j1622] = f2(j1622, 5); i1585 + q1622[1] })
                val o1625 = box(1625)
                o1625.v += f2(i1585, b1589)
                o1625.w[(when (stackBuffer<Int, Int>(2) { q1630 -> q1630[0] = b1589; q1630[q1630.size - 1] = q1630[0] + b1589; q1630[0] % 97 } % 3) { 0 -> (n(1634) ?: break@l1585); 1 -> g(7, 1); else -> return p(1644) }) % 3] += intArrayOf(n(1646)!!, early(p(1648)) { x1647 -> f2(x1647, p(1649)) })[(i1585 + a1468 * 2) % 97 % 2].toLong()
                t(o1625.v); t(o1625.w[0] + o1625.w[1] + o1625.w[2])
            } else {
                var b1653 = stackBuffer<Int, Int>(2) { q1654 -> for (j1654 in 0 until q1654.size) q1654[j1654] = f2(j1654, f3(b1589, b1589++, 2)); listOf(a1468, b1589).last() + q1654[1] }
            }
            try {
                var b1661 = run { var r1662 = 0; for (j1662 in 0..1) { if (c(1662)) r1662++; r1662 += n(1664).let { if (it == null) return 2; it + 3 } }; r1662 % 97 }
            } catch (e: Boom) { t(e.message) }
        } else {
            l1669@ for (i1669 in listOf(1, 2)) {
                require(c(1672) || c(1673)) { t(9); 1 }
            }
        }
    }
    return 16
}
suspend fun f17(): Int {
    if (c(1673)) {
        require(c(1674) || c(1675)) { t(9); 1 }
    } else {
        val o1675 = box(1675)
        o1675.v += g((n(1678) ?: throw Boom("x1681")).toLong(), n(1683).let { if (it == null) return p(1685); it + 0 }).toInt()
        o1675.w[Pair(p(1689), 0).second % 3] += run { var r1691 = 0; while (r1691 < 9) { r1691 += 4; if (!c(1691)) throw Boom("x1694") }; r1691 }.toLong()
        t(o1675.v); t(o1675.w[0] + o1675.w[1] + o1675.w[2])
    }
    l1695@ for (i1695 in intArrayOf(3, 4)) {
        l1700@ for (i1700 in 1..3) {
            intArrayOf(4, 5).forEach { i1704 ->
                var b1705 = n(1706)!!
            }
            val r1707 = IntArray(3)
            r1707[stackBuffer<Int, Int>(2) { q1708 -> for (j1708 in 0 until q1708.size) q1708[j1708] = f2(j1708, (if (c(1709) && 1 > (n(1711) ?: throw Boom("x1712"))) p(1713) else p(1714))); (when (i1700 % 3) { 0 -> i1695; 1 -> p(1718); else -> throw Boom("x1719") }) + q1708[1] } % 3] = intArrayOf(7, i1695)[4 % 2]
            t(r1707[0] + r1707[1] * 2 + r1707[2] * 3)
            if (c(1724)) {
                t(Pair(i1700, p(1728)).second)
                t((if (c(1730) && 0 > (n(1732) ?: break@l1700)) p(1736) else i1700))
                val a1738 = ((n(1741) ?: continue@l1695) + (if (c(1745)) i1695 else p(1747)) * 2) % 97
            } else {
                val o1748 = box(1748)
                o1748.v = (if (c(1749)) p(1750) else return 6)
                o1748.w[run { var r1754 = 0; while (r1754 < 9) { r1754 += 4; if (!c(1754)) break@l1695 }; r1754 } % 3] += g((if (c(1760)) i1700 else p(1762)), stackBuffer<Int, Int>(2) { q1763 -> for (j1763 in 0 until q1763.size) q1763[j1763] = f2(j1763, p(1764)); 0 + q1763[1] }).toLong()
                t(o1748.v); t(o1748.w[0] + o1748.w[1] + o1748.w[2])
            }
        }
        val a1766 = stackBuffer<Int, Int>(1) { q1767 -> q1767[0] = p(1768); q1767[q1767.size - 1] = q1767[0] + p(1769); q1767[0] % 97 }
    }
    l1770@ for (i1770 in 2 downTo 1) {
        try {
            l1775@ for (i1775 in listOf(1, 2)) {
                val o1780 = box(1780)
                o1780.v += run { var r1781 = 0; for (j1781 in 0..2) { if (c(1781)) break; r1781 += stackBuffer<Int, Int>(3) { q1782 -> q1782[0] = 2; q1782[q1782.size - 1] = q1782[0] + i1775; q1782[0] % 97 } }; r1781 % 97 }
                o1780.w[run { var r1785 = 0; for (j1785 in 0..2) { if (c(1785)) break; r1785 += (n(1787) ?: break@l1775) }; r1785 % 97 } % 3] += (n(1792) ?: throw Boom("x1795")).toLong()
                t(o1780.v); t(o1780.w[0] + o1780.w[1] + o1780.w[2])
            }
            val o1797 = box(1797)
            o1797.v += run { if (c(1798)) return@run early(4) { x1799 -> f2(x1799, p(1801)) }; stackBuffer<Int, Int>(3) { q1802 -> q1802[0] = i1770; q1802[q1802.size - 1] = q1802[0] + p(1804); q1802[0] % 97 } }
            o1797.w[(when (8 % 3) { 0 -> 6; 1 -> 6; else -> throw Boom("x1811") }) % 3] += "${i1770}-${2}".length.toLong()
            t(o1797.v); t(o1797.w[0] + o1797.w[1] + o1797.w[2])
            val r1815 = IntArray(3)
            r1815[run { if (c(1816)) return@run p(1817); i1770 } % 3] += (n(1820) ?: (i1770 + 6 * 2) % 97)
            t(r1815[0] + r1815[1] * 2 + r1815[2] * 3)
        } catch (e: Boom) { t(e.message) }
        if (c(1824)) {
            if (c(1825)) {
                t(early((when (p(1829) % 3) { 0 -> 7; 1 -> i1770; else -> return 4 })) { x1827 -> f2(x1827, intArrayOf(p(1836), p(1837))[p(1838) % 2]) })
                val a1839 = intArrayOf(Pair(5, 3).second, intArrayOf(4, 9)[i1770 % 2])[listOf(p(1849), i1770).last() % 2]
            } else {
                val a1851 = run { var r1852 = 0; while (r1852 < 9) { r1852 += 4; if (!c(1852)) return p(1853) }; r1852 }
            }
            val a1857 = f2((n(1860) ?: 7), n(1863).let { if (it == null) continue@l1770; it + 7 })
            t(g(stackBuffer<Int, Int>(2) { q1870 -> q1870[0] = p(1871); q1870[q1870.size - 1] = q1870[0] + i1770; q1870[0] % 97 }, f3(p(1874), i1770, i1770)))
        } else {
            val r1877 = IntArray(3)
            r1877[run { if (c(1878)) return@run (if (c(1879)) p(1880) else p(1881)); stackBuffer<Int, Int>(3) { q1882 -> q1882[0] = 2; q1882[q1882.size - 1] = q1882[0] + p(1884); q1882[0] % 97 } } % 3] = stackBuffer<Int, Int>(3) { q1885 -> q1885[0] = g(i1770, p(1888)); q1885[q1885.size - 1] = q1885[0] + g(p(1890).toLong(), 6).toInt(); q1885[0] % 97 }
            t(r1877[0] + r1877[1] * 2 + r1877[2] * 3)
        }
    }
    if (c(1892)) {
        if (c(1893)) {
            if (c(1894)) {
                val o1895 = box(1895)
                o1895.v = (n(1898).let { if (it == null) throw Boom("x1901"); it + p(1902) } + intArrayOf(3, 1)[2 % 2] * 2) % 97
                o1895.w[stackBuffer<Int, Int>(2) { q1907 -> for (j1907 in 0 until q1907.size) q1907[j1907] = f2(j1907, 8); p(1909) + q1907[1] } % 3] += chk(c(1910), p(1911)) { "m1910" }.toLong()
                t(o1895.v); t(o1895.w[0] + o1895.w[1] + o1895.w[2])
                check(c(1912) || c(1913)) { t(9); 1 }
            } else {
                val r1913 = IntArray(3)
                r1913[chk(c(1914), g(8.toLong(), p(1917)).toInt()) { "m1914" } % 3] = Pair(p(1919), p(1920)).second
                t(r1913[0] + r1913[1] * 2 + r1913[2] * 3)
            }
        } else {
            val r1921 = IntArray(3)
            r1921[early(p(1923)) { x1922 -> f2(x1922, p(1924)) } % 3] = f2(listOf(p(1927), 3).last(), f2(5, 3))
            t(r1921[0] + r1921[1] * 2 + r1921[2] * 3)
        }
        val a1932 = run { var r1933 = 0; for (j1933 in 0..2) { if (c(1933)) break; r1933 += p(1934) }; r1933 % 97 }
        var i1935 = 0
        l1935@ while (i1935++ < 3) {
            require(c(1936) || c(1937)) { t(9); 1 }
            if (c(1937)) {
                t(run { if (c(1939)) return@run 4; a1932 })
                var b1942 = stackBuffer<Int, Int>(1) { q1943 -> q1943[0] = p(1944); q1943[q1943.size - 1] = q1943[0] + i1935; q1943[0] % 97 }
                val r1946 = IntArray(3)
                r1946[(if (c(1947)) 0 else p(1949)) % 3] += run { var r1950 = 0; while (r1950 < 9) { r1950 += 4; if (!c(1950)) break@l1935 }; r1950 }
                t(r1946[0] + r1946[1] * 2 + r1946[2] * 3)
            } else {
                val r1954 = IntArray(3)
                r1954[(n(1956) ?: return a1932) % 3] = listOf(run { if (c(1962)) return@run i1935; p(1964) }, run { var r1965 = 0; while (r1965 < 9) { r1965 += 4; if (!c(1965)) return a1932 }; r1965 }).last()
                t(r1954[0] + r1954[1] * 2 + r1954[2] * 3)
            }
            if (c(1969)) {
                val a1970 = run { if (c(1971)) return@run i1935; p(1973) }
                var b1974 = stackBuffer<Int, Int>(2) { q1975 -> q1975[0] = i1935; q1975[q1975.size - 1] = q1975[0] + i1935; q1975[0] % 97 }
            } else {
                check(c(1978) || c(1979))
            }
        }
    } else {
        var b1979 = g(chk(c(1981), p(1982)) { "m1981" }.toLong(), n(1983)!!).toInt()
    }
    pause()
    return 17
}
suspend fun f18(): Int {
    val o1984 = box(1984)
    o1984.v += (n(1986) ?: (if (c(1988) && p(1989) > (n(1990) ?: return 5)) p(1995) else p(1996)))
    o1984.w[box(1997).sput((p(1999) + p(2000) * 2) % 97).v % 3] += (n(2002) ?: return 1).toLong()
    t(o1984.v); t(o1984.w[0] + o1984.w[1] + o1984.w[2])
    var b2007 = stackBuffer<Int, Int>(3) { q2008 -> q2008[0] = listOf(8, p(2011)).last(); q2008[q2008.size - 1] = q2008[0] + (n(2013) ?: 8); q2008[0] % 97 }
    l2015@ for (i2015 in intArrayOf(3, 4)) {
        var b2019 = (if (c(2020)) (n(2022) ?: return 0) else n(2028).let { if (it == null) return p(2031); it + p(2033) })
        t(run { var r2035 = 0; while (r2035 < 9) { r2035 += 4; if (!c(2035)) throw Boom("x2038") }; r2035 })
        val a2040 = f3(b2007, b2007++, intArrayOf(3, b2007)[b2019 % 2])
    }
    val r2046 = IntArray(3)
    r2046["${p(2048)}-${8}".length % 3] += f2(s(2051), (if (c(2052) && b2007 > (n(2054) ?: return 9)) 7 else 6))
    t(r2046[0] + r2046[1] * 2 + r2046[2] * 3)
    return 18
}
val f19: suspend () -> Int = f19@{
    times(3) { i2061 ->
        val a2062 = box(2063).sput(0).v
        val a2065 = box(2066).put(p(2067), a2062).v
    }
    l2069@ for (i2069 in listOf(1, 2)) {
        l2073@ for (i2073 in intArrayOf(3, 4)) {
            val r2078 = IntArray(3)
            r2078[n(2079)!! % 3] = "${chk(c(2081), i2073) { "m2081" }}-${n(2083)!!}".length
            t(r2078[0] + r2078[1] * 2 + r2078[2] * 3)
        }
        require(c(2084) || c(2085))
    }
    repeat(2) { i2085 ->
        var b2086 = (n(2088) ?: throw Boom("x2091"))
        var b2092 = n(2093)!!
        val a2094 = n(2095)!!
    }
    val r2096 = IntArray(3)
    r2096[(7 + p(2099) * 2) % 97 % 3] += run { var r2100 = 0; while (r2100 < 9) { r2100 += 4; if (!c(2100)) throw Boom("x2103") }; r2100 }
    t(r2096[0] + r2096[1] * 2 + r2096[2] * 3)
    19
}
suspend fun f20(): Int {
    l2105@ for (i2105 in intArrayOf(3, 4)) {
        if (c(2112)) {
            intArrayOf(4, 5).forEach { i2113 ->
                t(run { if (c(2115)) return@run i2113; 4 })
            }
            val o2118 = box(2118)
            o2118.v = (if (c(2119) && n(2120)!! > (n(2121) ?: return i2105)) n(2126)!! else f2(i2105, 7))
            o2118.w[f2(p(2131), 6) % 3] += (if (c(2133)) (i2105 + p(2136) * 2) % 97 else return 0).toLong()
            t(o2118.v); t(o2118.w[0] + o2118.w[1] + o2118.w[2])
            intArrayOf(4, 5).forEach { i2141 ->
                val r2142 = IntArray(3)
                r2142[chk(c(2143), (if (c(2144) && p(2145) > (n(2146) ?: return p(2148))) i2105 else 2)) { "m2143" } % 3] = run { var r2152 = 0; for (j2152 in 0..2) { if (c(2152)) continue; r2152 += 7 }; r2152 % 97 }
                t(r2142[0] + r2142[1] * 2 + r2142[2] * 3)
                require(c(2154) || c(2155)) { t(9); 1 }
            }
        } else {
            var i2155 = 0
            l2155@ while (i2155++ < 2) {
                val a2156 = f3(i2105, i2155, i2155)
                val r2161 = IntArray(3)
                r2161[f2(i2105, p(2164)) % 3] = (if (c(2165) && n(2166)!! > (n(2167) ?: return i2155)) box(2172).put(p(2173), i2105).v else (if (c(2175) && p(2176) > (n(2177) ?: break@l2105)) i2155 else 2))
                t(r2161[0] + r2161[1] * 2 + r2161[2] * 3)
                var b2183 = g((when (p(2186) % 3) { 0 -> a2156; 1 -> 1; else -> throw Boom("x2191") }).toLong(), run { var r2192 = 0; for (j2192 in 0..2) { if (c(2192)) continue; r2192 += i2105 }; r2192 % 97 }).toInt()
            }
        }
    }
    intArrayOf(4, 5).forEach { i2194 ->
        if (c(2195)) {
            intArrayOf(4, 5).forEach { i2196 ->
                var b2197 = (when (p(2199) % 3) { 0 -> i2194; 1 -> 8; else -> return i2196 })
                val a2205 = run { var r2206 = 0; for (j2206 in 0..2) { if (c(2206)) continue; r2206 += stackBuffer<Int, Int>(2) { q2207 -> q2207[0] = b2197; q2207[q2207.size - 1] = q2207[0] + 9; q2207[0] % 97 } }; r2206 % 97 }
            }
        } else {
            t(n(2212).let { if (it == null) return p(2214); it + i2194 })
        }
        if (c(2218)) {
            var i2219 = 0
            l2219@ while (i2219++ < 3) {
                t((n(2222) ?: 3))
            }
        } else {
            try {
                var b2225 = intArrayOf(run { if (c(2227)) return@run 9; p(2229) }, f3(i2194, i2194, p(2233)))[g(i2194.toLong(), 5).toInt() % 2]
            } catch (e: Boom) { t(e.message) } finally { t("f2224") }
        }
    }
    l2237@ for (i2237 in 0..run { var r2238 = 0; for (j2238 in 0..1) { if (c(2238)) continue; r2238 += 3 }; r2238 % 97 } % 3) {
        var b2240 = s2((if (c(2242) && i2237 > (n(2244) ?: break@l2237)) i2237 else 5), "${i2237}-${p(2253)}".length)
        val o2254 = box(2254)
        o2254.v = intArrayOf(i2237, b2240)[2 % 2]
        o2254.w[early(V(p(2261)).plus2(b2240, p(2263))) { x2259 -> f2(x2259, s(2264)) } % 3] += f3(b2240, b2240++, 1).toLong()
        t(o2254.v); t(o2254.w[0] + o2254.w[1] + o2254.w[2])
    }
    if (c(2267)) {
        l2268@ for (i2268 in 1..3) {
            val a2272 = g(p(2274), s(2273))
        }
        var b2275 = stackBuffer<Int, Int>(2) { q2276 -> for (j2276 in 0 until q2276.size) q2276[j2276] = f2(j2276, (try { p(2278) } catch (e: Boom) { t(e.message); p(2279) })); g(6, p(2282)) + q2276[1] }
        l2283@ for (i2283 in listOf(1, 2)) {
            if (c(2287)) {
                var b2288 = (if (c(2289)) (if (c(2290)) b2275 else break@l2283) else return 9)
                val o2299 = box(2299)
                o2299.v = Pair(b2275, b2288).second
                o2299.w[(n(2304) ?: p(2305)) % 3] += f3(Pair(i2283, 3).second, (when (i2283 % 3) { 0 -> b2288; 1 -> b2275; else -> break@l2283 }), (n(2318) ?: p(2319))).toLong()
                t(o2299.v); t(o2299.w[0] + o2299.w[1] + o2299.w[2])
                b2275 += Pair(0, p(2323)).second
            } else {
                val a2324 = chk(c(2325), (if (c(2326)) 7 else continue@l2283)) { "m2325" }
            }
            val r2331 = IntArray(3)
            r2331[f2(b2275, run { b2275 = p(2333); b2275 + 1 }) % 3] += (if (c(2334) && i2283 > (n(2336) ?: return i2283)) 5 else i2283)
            t(r2331[0] + r2331[1] * 2 + r2331[2] * 3)
        }
    } else {
        t((if (c(2343)) p(2344) else throw Boom("x2347")))
    }
    return 20
}
suspend fun f21(): Int {
    val a2348 = s2(p(2350), p(2351))
    if (c(2352)) {
        if (c(2353)) {
            intArrayOf(4, 5).forEach { i2354 ->
                var b2355 = stackBuffer<Int, Int>(3) { q2356 -> q2356[0] = intArrayOf(p(2358), 8)[p(2360) % 2]; q2356[q2356.size - 1] = q2356[0] + (n(2362) ?: throw Boom("x2363")); q2356[0] % 97 }
                val r2364 = IntArray(3)
                r2364[(if (c(2365)) stackBuffer<Int, Int>(2) { q2366 -> for (j2366 in 0 until q2366.size) q2366[j2366] = f2(j2366, i2354); b2355 + q2366[1] } else return 8) % 3] = (if (c(2373) && box(2374).put(i2354, p(2376)).v > (n(2377) ?: return 6)) stackBuffer<Int, Int>(2) { q2383 -> q2383[0] = b2355; q2383[q2383.size - 1] = q2383[0] + a2348; q2383[0] % 97 } else stackBuffer<Int, Int>(2) { q2386 -> for (j2386 in 0 until q2386.size) q2386[j2386] = f2(j2386, a2348); p(2388) + q2386[1] })
                t(r2364[0] + r2364[1] * 2 + r2364[2] * 3)
                var b2389 = g((n(2392) ?: return 9).toLong(), stackBuffer<Int, Int>(1) { q2397 -> q2397[0] = 7; q2397[q2397.size - 1] = q2397[0] + b2355; q2397[0] % 97 }).toInt()
            }
            intArrayOf(4, 5).forEach { i2400 ->
                val r2401 = IntArray(3)
                r2401[box(2402).put(i2400, 2).v % 3] += intArrayOf((n(2407) ?: 6), (if (c(2409)) p(2410) else return i2400))[Pair(i2400, a2348).second % 2]
                t(r2401[0] + r2401[1] * 2 + r2401[2] * 3)
                var b2417 = box(2418).put(9, p(2420)).v
            }
            if (c(2421)) {
                t(stackBuffer<Int, Int>(2) { q2423 -> q2423[0] = a2348; q2423[q2423.size - 1] = q2423[0] + p(2425); q2423[0] % 97 })
            } else {
                t(n(2427)!!)
            }
        } else {
            t((f3(a2348, a2348, p(2433)) + box(2434).sput(1).v * 2) % 97)
        }
        check(c(2436) || c(2437)) { t(9); 1 }
    } else {
        t(run { if (c(2438)) return@run early(a2348) { x2439 -> f2(x2439, 3) }; (if (c(2442)) p(2443) else return p(2445)) })
    }
    if (c(2447)) {
        l2448@ for (i2448 in intArrayOf(3, 4)) {
            l2450@ for (i2450 in 0..Pair(3, p(2453)).second % 3) {
                val a2454 = chk(c(2455), intArrayOf(a2348, i2448)[i2450 % 2]) { "m2455" }
                var b2460 = run { var r2461 = 0; for (j2461 in 0..1) { if (c(2461)) r2461++; r2461 += (n(2463) ?: return i2450) }; r2461 % 97 }
                val r2467 = IntArray(3)
                r2467[f3(f2(a2454, 4), run { var r2472 = 0; for (j2472 in 0..2) { if (c(2472)) r2472++; r2472 += i2448 }; r2472 % 97 }, chk(c(2474), b2460) { "m2474" }) % 3] = (n(2477) ?: p(2478))
                t(r2467[0] + r2467[1] * 2 + r2467[2] * 3)
            }
            intArrayOf(4, 5).forEach { i2479 ->
                t(run { var r2481 = 0; while (r2481 < 9) { r2481 += 4; if (!c(2481)) throw Boom("x2484") }; r2481 })
                val a2486 = V(stackBuffer<Int, Int>(2) { q2488 -> for (j2488 in 0 until q2488.size) q2488[j2488] = f2(j2488, i2448); a2348 + q2488[1] }).plus2((n(2492) ?: return a2348), (n(2497) ?: throw Boom("x2500")))
                val a2501 = (if (c(2502) && a2348 > (n(2504) ?: break@l2448)) p(2508) else i2479)
            }
            val a2510 = run { if (c(2511)) return@run 8; 4 }
        }
        var b2514 = chk(c(2515), stackBuffer<Int, Int>(2) { q2516 -> for (j2516 in 0 until q2516.size) q2516[j2516] = f2(j2516, 8); a2348 + q2516[1] }) { "m2515" }
        b2514 += box(2520).sput(a2348).v
    } else {
        l2522@ for (i2522 in 1..2) {
            val a2529 = (if (c(2530)) box(2531).sput(5).v else "${p(2534)}-${p(2535)}".length)
            val o2536 = box(2536)
            o2536.v += stackBuffer<Int, Int>(2) { q2537 -> for (j2537 in 0 until q2537.size) q2537[j2537] = f2(j2537, stackBuffer<Int, Int>(1) { q2538 -> q2538[0] = 9; q2538[q2538.size - 1] = q2538[0] + a2529; q2538[0] % 97 }); (if (c(2541) && a2529 > (n(2543) ?: throw Boom("x2544"))) a2348 else a2529) + q2537[1] }
            o2536.w[(when (intArrayOf(4, a2348)[i2522 % 2] % 3) { 0 -> (sn(2554) ?: p(2555)); 1 -> f2(i2522, 0); else -> return 0 }) % 3] += g(stackBuffer<Int, Int>(2) { q2564 -> q2564[0] = a2529; q2564[q2564.size - 1] = q2564[0] + a2529; q2564[0] % 97 }, (n(2568) ?: throw Boom("x2572"))).toLong()
            t(o2536.v); t(o2536.w[0] + o2536.w[1] + o2536.w[2])
            check(c(2573) || c(2574))
        }
    }
    t(stackBuffer<Int, Int>(1) { q2575 -> q2575[0] = 6; q2575[q2575.size - 1] = q2575[0] + p(2577); q2575[0] % 97 })
    return 21
}
suspend fun f22(): Int {
    l2578@ for (i2578 in 2 downTo 1) {
        l2582@ for (i2582 in 2 downTo 1) {
            var i2586 = 0
            l2586@ while (i2586++ < 3) {
                var b2587 = (if (c(2588)) intArrayOf(i2578, i2578)[p(2592) % 2] else break@l2586)
            }
        }
        l2597@ for (i2597 in listOf(1, 2)) {
            val a2604 = Pair(run { var r2606 = 0; while (r2606 < 9) { r2606 += 4; if (!c(2606)) break@l2578 }; r2606 }, run { var r2610 = 0; for (j2610 in 0..1) { if (c(2610)) continue; r2610 += i2597 }; r2610 % 97 }).second
        }
    }
    intArrayOf(4, 5).forEach { i2612 ->
        var b2613 = (if (c(2614)) chk(c(2615), i2612) { "m2615" } else run { if (c(2617)) return@run 0; p(2619) })
    }
    t(stackBuffer<Int, Int>(2) { q2621 -> for (j2621 in 0 until q2621.size) q2621[j2621] = f2(j2621, 9); p(2623) + q2621[1] })
    t((1 + p(2627) * 2) % 97)
    return 22
}
val f23: suspend () -> Int = f23@{
    val a2628 = (if (c(2629)) 3 else return@f23 p(2632))
    l2634@ for (i2634 in 0 until 3) {
        try {
            l2641@ for (i2641 in 2 downTo 1) {
                var b2646 = (n(2648) ?: a2628)
            }
        } catch (e: Boom) { t(e.message) }
        l2650@ for (i2650 in 0..n(2651)!! % 3) {
            l2652@ for (i2652 in listOf(1, 2)) {
                val o2655 = box(2655)
                o2655.v = "${a2628}-${i2650}".length
                o2655.w[stackBuffer<Int, Int>(2) { q2659 -> for (j2659 in 0 until q2659.size) q2659[j2659] = f2(j2659, i2650); i2634 + q2659[1] } % 3] += n(2663).let { if (it == null) throw Boom("x2666"); it + i2634 }.toLong()
                t(o2655.v); t(o2655.w[0] + o2655.w[1] + o2655.w[2])
            }
            val a2669 = stackBuffer<Int, Int>(1) { q2670 -> q2670[0] = (if (c(2671) && i2650 > (n(2673) ?: throw Boom("x2674"))) 8 else i2650); q2670[q2670.size - 1] = q2670[0] + n(2678).let { if (it == null) throw Boom("x2679"); it + i2634 }; q2670[0] % 97 }
            l2681@ for (i2681 in intArrayOf(3, 4)) {
                val a2685 = (i2634 + i2650 * 2) % 97
                val o2689 = box(2689)
                o2689.v += (if (c(2690)) listOf(i2681, a2685).last() else stackBuffer<Int, Int>(2) { q2694 -> q2694[0] = i2650; q2694[q2694.size - 1] = q2694[0] + i2650; q2694[0] % 97 })
                o2689.w[run { var r2697 = 0; while (r2697 < 9) { r2697 += 4; if (!c(2697)) break@l2681 }; r2697 } % 3] += stackBuffer<Int, Int>(2) { q2702 -> for (j2702 in 0 until q2702.size) q2702[j2702] = f2(j2702, (if (c(2703)) p(2704) else throw Boom("x2705"))); f2(p(2707), a2685) + q2702[1] }.toLong()
                t(o2689.v); t(o2689.w[0] + o2689.w[1] + o2689.w[2])
                check(c(2709) || c(2710)) { t(9); 1 }
            }
        }
    }
    val r2710 = IntArray(3)
    r2710[run { if (c(2711)) return@run a2628; 1 } % 3] = ((n(2716) ?: a2628) + (n(2719) ?: throw Boom("x2722")) * 2) % 97
    t(r2710[0] + r2710[1] * 2 + r2710[2] * 3)
    t(box(2724).put(chk(c(2725), a2628) { "m2725" }, n(2728).let { if (it == null) return@f23 9; it + 5 }).v)
    23
}
suspend fun f24(): Int {
    l2733@ for (i2733 in 3 downTo 1) {
        repeat(3) { i2737 ->
            try {
                var b2739 = n(2741).let { if (it == null) throw Boom("x2744"); it + i2737 }
                val a2747 = run { var r2748 = 0; while (r2748 < 9) { r2748 += 4; if (!c(2748)) return i2737 }; r2748 }
                check(c(2753) || c(2754)) { t(9); 1 }
            } catch (e: Boom) { t(e.message) }
            try {
                require(c(2755) || c(2756)) { t(9); 1 }
                val r2756 = IntArray(3)
                r2756[g(Pair(i2737, p(2760)).second, n(2761)!!) % 3] = V((when (i2737 % 3) { 0 -> i2733; 1 -> 0; else -> return p(2767) })).plus2(g(9.toLong(), 3).toInt(), (n(2774) ?: return p(2775)))
                t(r2756[0] + r2756[1] * 2 + r2756[2] * 3)
                val a2778 = V(p(2780)).plus2(7, i2737)
            } catch (e: Boom) { t(e.message) }
        }
        val o2783 = box(2783)
        o2783.v += "${p(2785)}-${5}".length
        o2783.w[early(stackBuffer<Int, Int>(2) { q2788 -> for (j2788 in 0 until q2788.size) q2788[j2788] = f2(j2788, 9); p(2790) + q2788[1] }) { x2787 -> f2(x2787, (n(2792) ?: break@l2733)) } % 3] += early(p(2797)) { x2796 -> f2(x2796, 4) }.toLong()
        t(o2783.v); t(o2783.w[0] + o2783.w[1] + o2783.w[2])
    }
    t(s2(run { var r2801 = 0; while (r2801 < 9) { r2801 += 4; if (!c(2801)) throw Boom("x2804") }; r2801 }, g(2, p(2807))))
    t(g(f2(9, 2), (if (c(2813)) 6 else 9)))
    if (c(2816)) {
        t(s2(intArrayOf(p(2820), 9)[p(2822) % 2], (if (c(2823) && 5 > (n(2825) ?: return 6)) 5 else p(2831))))
        l2832@ for (i2832 in intArrayOf(3, 4)) {
            val r2836 = IntArray(3)
            r2836[stackBuffer<Int, Int>(1) { q2837 -> q2837[0] = p(2838); q2837[q2837.size - 1] = q2837[0] + i2832; q2837[0] % 97 } % 3] = (6 + i2832 * 2) % 97
            t(r2836[0] + r2836[1] * 2 + r2836[2] * 3)
            t((run { if (c(2845)) return@run 2; i2832 } + run { var r2848 = 0; for (j2848 in 0..2) { if (c(2848)) r2848++; r2848 += i2832 }; r2848 % 97 } * 2) % 97)
            var i2850 = 0
            l2850@ while (i2850++ < 3) {
                val a2851 = g(V(p(2854)).plus2(i2850, 1), run { var r2857 = 0; while (r2857 < 9) { r2857 += 4; if (!c(2857)) continue@l2850 }; r2857 })
            }
        }
        l2861@ for (i2861 in 0 until 2) {
            repeat(3) { i2866 ->
                t(n(2868)!!)
                check(c(2869) || c(2870))
            }
            l2870@ for (i2870 in listOf(1, 2)) {
                val a2874 = Pair(stackBuffer<Int, Int>(2) { q2876 -> for (j2876 in 0 until q2876.size) q2876[j2876] = f2(j2876, 5); i2870 + q2876[1] }, Pair(3, i2870).second).second
                var b2882 = "${(n(2885) ?: break@l2861)}-${(try { i2870 } catch (e: Boom) { t(e.message); i2870 })}".length
            }
            t(intArrayOf(p(2894), p(2895))[p(2896) % 2])
        }
    } else {
        l2897@ for (i2897 in intArrayOf(3, 4)) {
            l2900@ for (i2900 in 0..(if (c(2901) && i2897 > (n(2903) ?: continue@l2897)) i2897 else 3) % 3) {
                t(n(2911).let { if (it == null) continue@l2897; it + i2897 })
                val a2917 = (n(2919) ?: break@l2897)
                val a2924 = early((n(2927) ?: continue@l2900)) { x2925 -> f2(x2925, listOf(p(2932), i2897).last()) }
            }
            if (c(2934)) {
                val o2935 = box(2935)
                o2935.v += run { if (c(2936)) return@run box(2937).put(p(2938), i2897).v; run { if (c(2940)) return@run 9; p(2942) } }
                o2935.w[(if (c(2943)) 8 else 5) % 3] += box(2946).put((if (c(2947)) 5 else continue@l2897), (if (c(2952) && i2897 > (n(2954) ?: continue@l2897)) i2897 else i2897)).v.toLong()
                t(o2935.v); t(o2935.w[0] + o2935.w[1] + o2935.w[2])
                var b2960 = "${"${i2897}-${i2897}".length}-${g(i2897.toLong(), i2897).toInt()}".length
            } else {
                var b2968 = g(intArrayOf(p(2971), p(2972))[0 % 2], (if (c(2974)) p(2975) else continue@l2897))
            }
            intArrayOf(4, 5).forEach { i2979 ->
                t((n(2982) ?: continue@l2897))
                t(stackBuffer<Int, Int>(3) { q2987 -> q2987[0] = i2979; q2987[q2987.size - 1] = q2987[0] + i2979; q2987[0] % 97 })
            }
        }
    }
    return 24
}
suspend fun f25(): Int {
    var b2990 = (if (c(2991)) intArrayOf(9, p(2994))[p(2995) % 2] else return 0)
    t(s(3001))
    val a3002 = box(3003).put(4, 0).v
    l3006@ for (i3006 in 3 downTo 1) {
        t(chk(c(3011), g(a3002, s(3012))) { "m3011" })
        var i3014 = 0
        l3014@ while (i3014++ < 3) {
            l3015@ for (i3015 in 2 downTo 1) {
                var b3019 = early(i3015) { x3020 -> f2(x3020, i3014) }
            }
            t(run { var r3024 = 0; while (r3024 < 9) { r3024 += 4; if (!c(3024)) return p(3025) }; r3024 })
        }
    }
    return 25
}
suspend fun f26(): Int {
    t("${9}-${7}".length)
    var b3032 = (sn(3035) ?: return p(3037))
    intArrayOf(4, 5).forEach { i3039 ->
        check(c(3040) || c(3041)) { t(9); 1 }
    }
    var i3041 = 0
    l3041@ while (i3041++ < 2) {
        t(early((n(3045) ?: i3041)) { x3043 -> f2(x3043, intArrayOf(1, b3032)[p(3050) % 2]) })
        if (c(3051)) {
            l3052@ for (i3052 in intArrayOf(3, 4)) {
                val a3056 = stackBuffer<Int, Int>(2) { q3057 -> for (j3057 in 0 until q3057.size) q3057[j3057] = f2(j3057, p(3058)); p(3059) + q3057[1] }
            }
            if (c(3060)) {
                val r3061 = IntArray(3)
                r3061[f2(p(3063), b3032) % 3] = n(3066).let { if (it == null) return b3032; it + b3032 }
                t(r3061[0] + r3061[1] * 2 + r3061[2] * 3)
            } else {
                val o3071 = box(3071)
                o3071.v = (n(3073) ?: f3(b3032, p(3076), i3041))
                o3071.w[run { if (c(3078)) return@run b3032; p(3080) } % 3] += V(p(3082)).plus2(i3041, i3041).toLong()
                t(o3071.v); t(o3071.w[0] + o3071.w[1] + o3071.w[2])
            }
        } else {
            val r3085 = IntArray(3)
            r3085[early(V(i3041).plus2(i3041, 0)) { x3086 -> f2(x3086, g(b3032, p(3093))) } % 3] = Pair(2, b3032).second
            t(r3085[0] + r3085[1] * 2 + r3085[2] * 3)
        }
        val r3097 = IntArray(3)
        r3097[n(3099).let { if (it == null) return i3041; it + p(3104) } % 3] += n(3105)!!
        t(r3097[0] + r3097[1] * 2 + r3097[2] * 3)
    }
    return 26
}
val f27: suspend () -> Int = f27@{
    t(V(g(p(3109), p(3110))).plus2((sn(3113) ?: return@f27 4), stackBuffer<Int, Int>(2) { q3117 -> for (j3117 in 0 until q3117.size) q3117[j3117] = f2(j3117, p(3118)); 6 + q3117[1] }))
    val a3120 = (7 + p(3123) * 2) % 97
    try {
        val a3125 = n(3127).let { if (it == null) throw Boom("x3131"); it + a3120 }
    } catch (e: Boom) { t(e.message) }
    l3133@ for (i3133 in 0.."${0}-${a3120}".length % 3) {
        t(g(V(p(3140)).plus2(a3120, 7), g(i3133, a3120)))
    }
    27
}
suspend fun f28(): Int {
    l3146@ for (i3146 in 3 downTo 1) {
        try {
            check(c(3151) || c(3152)) { t(9); 1 }
            val r3152 = IntArray(3)
            r3152[(stackBuffer<Int, Int>(2) { q3154 -> for (j3154 in 0 until q3154.size) q3154[j3154] = f2(j3154, 4); i3146 + q3154[1] } + (when (i3146 % 3) { 0 -> 7; 1 -> i3146; else -> return p(3161) }) * 2) % 97 % 3] += run { var r3164 = 0; while (r3164 < 9) { r3164 += 4; if (!c(3164)) return 9 }; r3164 }
            t(r3152[0] + r3152[1] * 2 + r3152[2] * 3)
            try {
                t((n(3172) ?: i3146))
                val a3174 = listOf(p(3176), p(3177)).last()
                val o3178 = box(3178)
                o3178.v = listOf((n(3181) ?: throw Boom("x3184")), g(a3174.toLong(), 6).toInt()).last()
                o3178.w[V(0).plus2(a3174, a3174) % 3] += n(3192)!!.toLong()
                t(o3178.v); t(o3178.w[0] + o3178.w[1] + o3178.w[2])
            } catch (e: Boom) { t(e.message) } finally { t("f3169") }
        } catch (e: Boom) { t(e.message) } finally { t("f3150") }
        l3193@ for (i3193 in listOf(1, 2)) {
            l3199@ for (i3199 in 0..(when (5 % 3) { 0 -> i3146; 1 -> 2; else -> continue@l3146 }) % 3) {
                val a3207 = listOf(i3193, i3199).last()
                t(f2(intArrayOf(p(3214), 1)[i3193 % 2], (n(3218) ?: return a3207)))
                t(box(3223).put((n(3225) ?: i3146), V(a3207).plus2(i3193, a3207)).v)
            }
        }
        if (c(3231)) {
            t(run { if (c(3233)) return@run p(3234); i3146 })
            val a3236 = (p(3238) + 6 * 2) % 97
        } else {
            l3240@ for (i3240 in 0 until 3) {
                val a3244 = Pair(stackBuffer<Int, Int>(2) { q3246 -> q3246[0] = 4; q3246[q3246.size - 1] = q3246[0] + i3146; q3246[0] % 97 }, "${i3146}-${p(3251)}".length).second
                val a3252 = run { var r3253 = 0; while (r3253 < 9) { r3253 += 4; if (!c(3253)) continue@l3240 }; r3253 }
            }
        }
    }
    var b3258 = s(3259)
    t(Pair(g(b3258.toLong(), p(3264)).toInt(), stackBuffer<Int, Int>(2) { q3265 -> for (j3265 in 0 until q3265.size) q3265[j3265] = f2(j3265, p(3266)); p(3267) + q3265[1] }).second)
    require(c(3268) || c(3269)) { t(9); 1 }
    return 28
}
suspend fun f29(): Int {
    val o3269 = box(3269)
    o3269.v = stackBuffer<Int, Int>(1) { q3270 -> q3270[0] = p(3271); q3270[q3270.size - 1] = q3270[0] + p(3272); q3270[0] % 97 }
    o3269.w[n(3274).let { if (it == null) throw Boom("x3277"); it + 6 } % 3] += chk(c(3279), p(3280)) { "m3279" }.toLong()
    t(o3269.v); t(o3269.w[0] + o3269.w[1] + o3269.w[2])
    var b3281 = listOf(stackBuffer<Int, Int>(2) { q3283 -> for (j3283 in 0 until q3283.size) q3283[j3283] = f2(j3283, 1); 5 + q3283[1] }, (if (c(3286)) p(3287) else p(3288))).last()
    l3289@ for (i3289 in listOf(1, 2)) {
        times(2) { i3293 ->
            val a3294 = early(Pair(p(3297), 1).second) { x3295 -> f2(x3295, f2(i3293, 7)) }
            t(n(3303)!!)
            val o3304 = box(3304)
            o3304.v = (if (c(3305)) run { var r3306 = 0; for (j3306 in 0..2) { if (c(3306)) break; r3306 += a3294 }; r3306 % 97 } else return p(3311))
            o3304.w[(n(3313) ?: continue@l3289) % 3] += n(3319).let { if (it == null) throw Boom("x3322"); it + p(3324) }.toLong()
            t(o3304.v); t(o3304.w[0] + o3304.w[1] + o3304.w[2])
        }
        b3281 = (if (c(3326)) run { if (c(3327)) return@run i3289; p(3329) } else throw Boom("x3332"))
        check(c(3334) || c(3335))
    }
    l3335@ for (i3335 in 1..2) {
        l3339@ for (i3339 in 2 downTo 1) {
            repeat(2) { i3345 ->
                val o3346 = box(3346)
                o3346.v = box(3347).put(i3335, i3335).v
                o3346.w[(if (c(3350)) p(3351) else i3345) % 3] += (if (c(3353)) chk(c(3354), i3335) { "m3354" } else stackBuffer<Int, Int>(2) { q3356 -> for (j3356 in 0 until q3356.size) q3356[j3356] = f2(j3356, b3281); i3339 + q3356[1] }).toLong()
                t(o3346.v); t(o3346.w[0] + o3346.w[1] + o3346.w[2])
            }
        }
        t(chk(c(3360), p(3361)) { "m3360" })
    }
    pause()
    return 29
}
suspend fun f30(): Int {
    try {
        var b3363 = "${p(3365)}-${p(3366)}".length
        val a3367 = f2(b3363, run { b3363 = b3363; b3363 + 1 })
        val a3370 = (when (g(2, a3367) % 3) { 0 -> stackBuffer<Int, Int>(1) { q3375 -> q3375[0] = 6; q3375[q3375.size - 1] = q3375[0] + 0; q3375[0] % 97 }; 1 -> (if (c(3378) && p(3379) > (sn(3381) ?: return b3363)) 0 else b3363); else -> throw Boom("x3389") })
    } catch (e: Boom) { t(e.message) }
    l3391@ for (i3391 in listOf(1, 2)) {
        if (c(3395)) {
            try {
                var b3397 = stackBuffer<Int, Int>(3) { q3398 -> q3398[0] = i3391; q3398[q3398.size - 1] = q3398[0] + i3391; q3398[0] % 97 }
            } catch (e: Boom) { t(e.message) }
            var b3401 = run { var r3402 = 0; while (r3402 < 9) { r3402 += 4; if (!c(3402)) return 0 }; r3402 }
        } else {
            try {
                var b3408 = (when ("${i3391}-${p(3412)}".length % 3) { 0 -> run { var r3413 = 0; for (j3413 in 0..2) { if (c(3413)) continue; r3413 += p(3414) }; r3413 % 97 }; 1 -> f3(6, i3391, i3391); else -> return 0 })
            } catch (e: Boom) { t(e.message) } finally { t("f3407") }
        }
        if (c(3423)) {
            var b3424 = Pair(0, i3391).second
        } else {
            if (c(3428)) {
                var b3429 = chk(c(3430), (n(3432) ?: break@l3391)) { "m3430" }
                t(V((b3429 + b3429 * 2) % 97).plus2((sn(3444) ?: return i3391), g(p(3449), s(3448))))
            } else {
                var b3450 = stackBuffer<Int, Int>(2) { q3451 -> for (j3451 in 0 until q3451.size) q3451[j3451] = f2(j3451, p(3452)); p(3453) + q3451[1] }
            }
        }
    }
    val o3454 = box(3454)
    o3454.v += stackBuffer<Int, Int>(1) { q3455 -> q3455[0] = intArrayOf(p(3457), 6)[p(3459) % 2]; q3455[q3455.size - 1] = q3455[0] + stackBuffer<Int, Int>(2) { q3460 -> for (j3460 in 0 until q3460.size) q3460[j3460] = f2(j3460, p(3461)); p(3462) + q3460[1] }; q3455[0] % 97 }
    o3454.w[box(3463).sput((if (c(3464)) p(3465) else p(3466))).v % 3] += chk(c(3467), p(3468)) { "m3467" }.toLong()
    t(o3454.v); t(o3454.w[0] + o3454.w[1] + o3454.w[2])
    var b3469 = (if (c(3470)) p(3471) else return 4)
    return 30
}
val f31: suspend () -> Int = f31@{
    l3475@ for (i3475 in intArrayOf(3, 4)) {
        val o3479 = box(3479)
        o3479.v = s2(i3475, 4)
        o3479.w[g((if (c(3484)) 0 else 1), (if (c(3487)) 3 else i3475)) % 3] += f2((n(3492) ?: p(3494)), g(p(3496), i3475)).toLong()
        t(o3479.v); t(o3479.w[0] + o3479.w[1] + o3479.w[2])
        val a3498 = chk(c(3499), p(3500)) { "m3499" }
        val a3501 = stackBuffer<Int, Int>(1) { q3502 -> q3502[0] = 8; q3502[q3502.size - 1] = q3502[0] + 0; q3502[0] % 97 }
    }
    if (c(3505)) {
        val o3506 = box(3506)
        o3506.v = early(run { var r3508 = 0; for (j3508 in 0..1) { if (c(3508)) break; r3508 += 5 }; r3508 % 97 }) { x3507 -> f2(x3507, stackBuffer<Int, Int>(2) { q3510 -> q3510[0] = 7; q3510[q3510.size - 1] = q3510[0] + 0; q3510[0] % 97 }) }
        o3506.w[g(p(3514), 7) % 3] += intArrayOf(p(3517), p(3518))[5 % 2].toLong()
        t(o3506.v); t(o3506.w[0] + o3506.w[1] + o3506.w[2])
    } else {
        val o3520 = box(3520)
        o3520.v = n(3522).let { if (it == null) return@f31 p(3524); it + p(3528) }
        o3520.w[(when (0 % 3) { 0 -> 3; 1 -> p(3532); else -> return@f31 4 }) % 3] += s2(stackBuffer<Int, Int>(3) { q3537 -> q3537[0] = 6; q3537[q3537.size - 1] = q3537[0] + 1; q3537[0] % 97 }, chk(c(3540), 1) { "m3540" }).toLong()
        t(o3520.v); t(o3520.w[0] + o3520.w[1] + o3520.w[2])
    }
    intArrayOf(4, 5).forEach { i3542 ->
        val o3543 = box(3543)
        o3543.v = (if (c(3544)) i3542 else 2)
        o3543.w[run { var r3547 = 0; for (j3547 in 0..1) { if (c(3547)) break; r3547 += p(3548) }; r3547 % 97 } % 3] += n(3550).let { if (it == null) return@f31 i3542; it + i3542 }.toLong()
        t(o3543.v); t(o3543.w[0] + o3543.w[1] + o3543.w[2])
        val a3556 = stackBuffer<Int, Int>(3) { q3557 -> q3557[0] = p(3558); q3557[q3557.size - 1] = q3557[0] + 0; q3557[0] % 97 }
    }
    if (c(3560)) {
        t(stackBuffer<Int, Int>(1) { q3562 -> q3562[0] = run { var r3563 = 0; while (r3563 < 9) { r3563 += 4; if (!c(3563)) throw Boom("x3564") }; r3563 }; q3562[q3562.size - 1] = q3562[0] + n(3565)!!; q3562[0] % 97 })
        require(c(3566) || c(3567)) { t(9); 1 }
    } else {
        if (c(3567)) {
            t(n(3569)!!)
            if (c(3570)) {
                require(c(3571) || c(3572)) { t(9); 1 }
                val a3572 = (try { Pair(p(3575), 4).second } catch (e: Boom) { t(e.message); early(p(3578)) { x3577 -> f2(x3577, 5) } })
                val a3580 = intArrayOf(9, p(3583))[p(3584) % 2]
            } else {
                var b3585 = ((if (c(3587)) p(3588) else throw Boom("x3591")) + f2(p(3593), 3) * 2) % 97
            }
            intArrayOf(4, 5).forEach { i3595 ->
                val r3596 = IntArray(3)
                r3596[n(3598).let { if (it == null) return@f31 i3595; it + i3595 } % 3] += listOf(p(3604), p(3605)).last()
                t(r3596[0] + r3596[1] * 2 + r3596[2] * 3)
            }
        } else {
            if (c(3606)) {
                val a3607 = stackBuffer<Int, Int>(3) { q3608 -> q3608[0] = f3(p(3610), 7, p(3612)); q3608[q3608.size - 1] = q3608[0] + (n(3614) ?: 9); q3608[0] % 97 }
                val a3616 = "${a3607}-${p(3619)}".length
            } else {
                val a3620 = g(run { var r3622 = 0; while (r3622 < 9) { r3622 += 4; if (!c(3622)) throw Boom("x3625") }; r3622 }, s(3621))
            }
        }
    }
    31
}
suspend fun f32(): Int {
    var b3626 = (when (s(3628) % 3) { 0 -> (n(3630) ?: return p(3632)); 1 -> g(p(3636), 4); else -> throw Boom("x3640") })
    repeat(3) { i3642 ->
        var b3643 = s2(i3642, i3642)
    }
    try {
        if (c(3648)) {
            check(c(3649) || c(3650)) { t(9); 1 }
        } else {
            val a3650 = (sn(3653) ?: return 6)
        }
        val a3658 = (try { listOf(9, 3).last() } catch (e: Boom) { t(e.message); (n(3664) ?: return b3626) })
    } catch (e: Boom) { t(e.message) }
    var b3668 = g(p(3670), s(3669))
    return 32
}
suspend fun f33(): Int {
    l3671@ for (i3671 in 0 until 2) {
        var b3675 = run { var r3676 = 0; while (r3676 < 9) { r3676 += 4; if (!c(3676)) break@l3671 }; r3676 }
        val o3681 = box(3681)
        o3681.v = f2(b3675, run { b3675 = i3671; b3675 + 1 })
        o3681.w[V(b3675).plus2(i3671, b3675) % 3] += V(b3675).plus2(i3671, b3675).toLong()
        t(o3681.v); t(o3681.w[0] + o3681.w[1] + o3681.w[2])
        require(c(3692) || c(3693))
    }
    t((try { Pair(0, 3).second } catch (e: Boom) { t(e.message); Pair(p(3699), p(3700)).second }))
    val r3701 = IntArray(3)
    r3701[(if (c(3702)) 8 else throw Boom("x3706")) % 3] += g(p(3708), s(3707))
    t(r3701[0] + r3701[1] * 2 + r3701[2] * 3)
    l3709@ for (i3709 in 0..(n(3711) ?: return p(3713)) % 3) {
        var b3716 = stackBuffer<Int, Int>(3) { q3717 -> q3717[0] = stackBuffer<Int, Int>(1) { q3718 -> q3718[0] = 7; q3718[q3718.size - 1] = q3718[0] + i3709; q3718[0] % 97 }; q3717[q3717.size - 1] = q3717[0] + run { var r3721 = 0; for (j3721 in 0..1) { if (c(3721)) continue; r3721 += p(3722) }; r3721 % 97 }; q3717[0] % 97 }
    }
    return 33
}
suspend fun f34(): Int {
    l3723@ for (i3723 in 0 until 2) {
        l3728@ for (i3728 in 3 downTo 1) {
            try {
                val a3732 = g(p(3734).toLong(), p(3735)).toInt()
                val a3736 = stackBuffer<Int, Int>(2) { q3737 -> q3737[0] = (try { 3 } catch (e: Boom) { t(e.message); i3723 }); q3737[q3737.size - 1] = q3737[0] + (if (c(3741)) 9 else throw Boom("x3743")); q3737[0] % 97 }
                val o3744 = box(3744)
                o3744.v += (when (a3732 % 3) { 0 -> i3723; 1 -> a3736; else -> return i3723 })
                o3744.w[stackBuffer<Int, Int>(2) { q3752 -> for (j3752 in 0 until q3752.size) q3752[j3752] = f2(j3752, a3732); p(3754) + q3752[1] } % 3] += g(s2(i3723, i3728).toLong(), s2(a3736, i3723)).toInt().toLong()
                t(o3744.v); t(o3744.w[0] + o3744.w[1] + o3744.w[2])
            } catch (e: Boom) { t(e.message) } finally { t("f3731") }
            repeat(3) { i3762 ->
                val o3763 = box(3763)
                o3763.v = f3((p(3766) + i3723 * 2) % 97, box(3768).put(4, i3762).v, (if (c(3771)) i3762 else p(3773)))
                o3763.w[n(3774)!! % 3] += f3((try { i3728 } catch (e: Boom) { t(e.message); i3762 }), run { var r3779 = 0; for (j3779 in 0..1) { if (c(3779)) r3779++; r3779 += 4 }; r3779 % 97 }, n(3782).let { if (it == null) return i3728; it + i3728 }).toLong()
                t(o3763.v); t(o3763.w[0] + o3763.w[1] + o3763.w[2])
                val r3788 = IntArray(3)
                r3788[(sn(3791) ?: i3728) % 3] += early(n(3794)!!) { x3793 -> f2(x3793, g(i3728.toLong(), p(3797)).toInt()) }
                t(r3788[0] + r3788[1] * 2 + r3788[2] * 3)
                var b3798 = f3(i3728, p(3801), i3762)
            }
            repeat(3) { i3803 ->
                var b3804 = (if (c(3805)) i3723 else i3803)
                var b3808 = f3(b3804, b3804++, b3804)
                t(Pair(i3803, p(3814)).second)
            }
        }
        var b3815 = g(p(3817), 0)
    }
    val o3819 = box(3819)
    o3819.v += run { var r3820 = 0; while (r3820 < 9) { r3820 += 4; if (!c(3820)) return p(3821) }; r3820 }
    o3819.w[sn(3826).let { if (it == null) return 8; it + 4 } % 3] += s2(f2(9, 7), V(p(3836)).plus2(p(3837), 1)).toLong()
    t(o3819.v); t(o3819.w[0] + o3819.w[1] + o3819.w[2])
    var b3839 = (n(3841) ?: return p(3843))
    require(c(3846) || c(3847)) { t(9); 1 }
    return 34
}
val f35: suspend () -> Int = f35@{
    t(box(3848).put(0, 0).v)
    if (c(3851)) {
        check(c(3852) || c(3853))
        intArrayOf(4, 5).forEach { i3853 ->
            t((Pair(p(3857), 8).second + (n(3860) ?: throw Boom("x3863")) * 2) % 97)
        }
        times(3) { i3864 ->
            t("${(1 + 8 * 2) % 97}-${run { if (c(3870)) return@run 1; p(3872) }}".length)
            l3873@ for (i3873 in listOf(1, 2)) {
                t(g(1.toLong(), i3873).toInt())
                val o3880 = box(3880)
                o3880.v += (when (f3(p(3883), i3873, i3873) % 3) { 0 -> (n(3887) ?: i3864); 1 -> stackBuffer<Int, Int>(2) { q3889 -> for (j3889 in 0 until q3889.size) q3889[j3889] = f2(j3889, i3864); p(3891) + q3889[1] }; else -> return@f35 p(3893) })
                o3880.w[listOf(intArrayOf(i3864, 5)[1 % 2], run { var r3901 = 0; for (j3901 in 0..1) { if (c(3901)) r3901++; r3901 += i3864 }; r3901 % 97 }).last() % 3] += stackBuffer<Int, Int>(2) { q3903 -> for (j3903 in 0 until q3903.size) q3903[j3903] = f2(j3903, (n(3905) ?: throw Boom("x3906"))); listOf(9, i3873).last() + q3903[1] }.toLong()
                t(o3880.v); t(o3880.w[0] + o3880.w[1] + o3880.w[2])
            }
            val o3910 = box(3910)
            o3910.v += Pair((if (c(3912) && 4 > (n(3914) ?: return@f35 9)) 4 else p(3919)), g(p(3921).toLong(), i3864).toInt()).second
            o3910.w[n(3923)!! % 3] += (if (c(3924)) p(3925) else throw Boom("x3928")).toLong()
            t(o3910.v); t(o3910.w[0] + o3910.w[1] + o3910.w[2])
        }
    } else {
        l3929@ for (i3929 in 2 downTo 1) {
            try {
                val o3934 = box(3934)
                o3934.v = (if (c(3935) && g(p(3937), 4) > (n(3939) ?: return@f35 6)) stackBuffer<Int, Int>(2) { q3944 -> for (j3944 in 0 until q3944.size) q3944[j3944] = f2(j3944, p(3945)); i3929 + q3944[1] } else stackBuffer<Int, Int>(2) { q3947 -> for (j3947 in 0 until q3947.size) q3947[j3947] = f2(j3947, i3929); i3929 + q3947[1] })
                o3934.w[listOf((try { i3929 } catch (e: Boom) { t(e.message); 0 }), (if (c(3954)) i3929 else p(3956))).last() % 3] += (when (p(3958) % 3) { 0 -> 6; 1 -> 6; else -> return@f35 p(3962) }).toLong()
                t(o3934.v); t(o3934.w[0] + o3934.w[1] + o3934.w[2])
                val a3964 = f2(7, i3929)
            } catch (e: Boom) { t(e.message) }
        }
    }
    val o3968 = box(3968)
    o3968.v += stackBuffer<Int, Int>(1) { q3969 -> q3969[0] = stackBuffer<Int, Int>(2) { q3970 -> q3970[0] = 3; q3970[q3970.size - 1] = q3970[0] + 8; q3970[0] % 97 }; q3969[q3969.size - 1] = q3969[0] + f3(5, 2, 5); q3969[0] % 97 }
    o3968.w[chk(c(3977), g(p(3979), p(3980))) { "m3977" } % 3] += (if (c(3981) && p(3982) > (n(3983) ?: return@f35 3)) p(3987) else 4).toLong()
    t(o3968.v); t(o3968.w[0] + o3968.w[1] + o3968.w[2])
    val a3989 = (n(3991) ?: throw Boom("x3994"))
    35
}
suspend fun f36(): Int {
    l3995@ for (i3995 in 2 downTo 1) {
        intArrayOf(4, 5).forEach { i3999 ->
            t(early("${i3999}-${i3995}".length) { x4001 -> f2(x4001, g(i3999.toLong(), p(4007)).toInt()) })
            var b4008 = intArrayOf(3, p(4011))[i3999 % 2]
            l4013@ for (i4013 in listOf(1, 2)) {
                val r4019 = IntArray(3)
                r4019[stackBuffer<Int, Int>(1) { q4020 -> q4020[0] = stackBuffer<Int, Int>(2) { q4021 -> for (j4021 in 0 until q4021.size) q4021[j4021] = f2(j4021, b4008); i3999 + q4021[1] }; q4020[q4020.size - 1] = q4020[0] + stackBuffer<Int, Int>(2) { q4024 -> q4024[0] = i4013; q4024[q4024.size - 1] = q4024[0] + p(4026); q4024[0] % 97 }; q4020[0] % 97 } % 3] = run { var r4027 = 0; for (j4027 in 0..1) { if (c(4027)) continue; r4027 += f2(i3995, p(4030)) }; r4027 % 97 }
                t(r4019[0] + r4019[1] * 2 + r4019[2] * 3)
                var b4031 = f3(stackBuffer<Int, Int>(3) { q4033 -> q4033[0] = b4008; q4033[q4033.size - 1] = q4033[0] + i3999; q4033[0] % 97 }, (i3999 + p(4038) * 2) % 97, V(i3995).plus2(i3995, i3995))
                val a4043 = stackBuffer<Int, Int>(2) { q4044 -> for (j4044 in 0 until q4044.size) q4044[j4044] = f2(j4044, (if (c(4045)) i3999 else throw Boom("x4047"))); (try { 6 } catch (e: Boom) { t(e.message); 7 }) + q4044[1] }
            }
        }
    }
    t(f2(p(4053), p(4054)))
    l4055@ for (i4055 in 0..(when (p(4057) % 3) { 0 -> 9; 1 -> 1; else -> return 2 }) % 3) {
        l4063@ for (i4063 in 0 until 2) {
            val a4067 = (n(4069) ?: break@l4063)
            val a4073 = stackBuffer<Int, Int>(2) { q4074 -> for (j4074 in 0 until q4074.size) q4074[j4074] = f2(j4074, listOf(a4067, 5).last()); box(4078).put(6, i4055).v + q4074[1] }
            l4081@ for (i4081 in listOf(1, 2)) {
                val a4083 = listOf(Pair(i4081, p(4087)).second, g(3.toLong(), 7).toInt()).last()
                var b4091 = stackBuffer<Int, Int>(2) { q4092 -> q4092[0] = a4083; q4092[q4092.size - 1] = q4092[0] + i4081; q4092[0] % 97 }
            }
        }
    }
    val a4095 = n(4096)!!
    return 36
}
suspend fun f37(): Int {
    if (c(4097)) {
        var b4098 = stackBuffer<Int, Int>(3) { q4099 -> q4099[0] = intArrayOf(3, p(4102))[p(4103) % 2]; q4099[q4099.size - 1] = q4099[0] + early(p(4105)) { x4104 -> f2(x4104, p(4106)) }; q4099[0] % 97 }
        val a4107 = s2(f2(p(4110), p(4111)), box(4112).put(p(4113), p(4114)).v)
        var b4115 = run { var r4116 = 0; for (j4116 in 0..2) { if (c(4116)) r4116++; r4116 += early(8) { x4117 -> f2(x4117, a4107) } }; r4116 % 97 }
    } else {
        val a4120 = f2(p(4122), 8)
    }
    times(2) { i4124 ->
        val a4125 = run { var r4126 = 0; while (r4126 < 9) { r4126 += 4; if (!c(4126)) throw Boom("x4129") }; r4126 }
        var b4131 = V(stackBuffer<Int, Int>(3) { q4133 -> q4133[0] = i4124; q4133[q4133.size - 1] = q4133[0] + p(4135); q4133[0] % 97 }).plus2(Pair(p(4137), 2).second, g(a4125.toLong(), 7).toInt())
    }
    val r4142 = IntArray(3)
    r4142[(n(4144) ?: return p(4147)) % 3] = s2(p(4150), p(4151))
    t(r4142[0] + r4142[1] * 2 + r4142[2] * 3)
    var i4152 = 0
    l4152@ while (i4152++ < 3) {
        if (c(4153)) {
            l4154@ for (i4154 in 1..3) {
                check(c(4160) || c(4161))
                check(c(4161) || c(4162)) { t(9); 1 }
            }
            intArrayOf(4, 5).forEach { i4162 ->
                val r4163 = IntArray(3)
                r4163[g("${2}-${i4152}".length, s(4164)) % 3] = (try { 6 } catch (e: Boom) { t(e.message); p(4170) })
                t(r4163[0] + r4163[1] * 2 + r4163[2] * 3)
            }
        } else {
            l4171@ for (i4171 in 2 downTo 1) {
                val r4173 = IntArray(3)
                r4173[s(4174) % 3] += g(g(i4152, s(4176)), chk(c(4178), p(4179)) { "m4178" })
                t(r4173[0] + r4173[1] * 2 + r4173[2] * 3)
                var b4180 = n(4182).let { if (it == null) throw Boom("x4186"); it + 8 }
                var b4188 = stackBuffer<Int, Int>(1) { q4189 -> q4189[0] = (n(4191) ?: i4171); q4189[q4189.size - 1] = q4189[0] + stackBuffer<Int, Int>(2) { q4193 -> q4193[0] = 2; q4193[q4193.size - 1] = q4193[0] + b4180; q4193[0] % 97 }; q4189[0] % 97 }
            }
        }
        if (c(4196)) {
            var b4197 = (if (c(4198)) run { if (c(4199)) return@run p(4200); i4152 } else break@l4152)
            b4197 = (n(4208) ?: f3(b4197, b4197++, b4197))
        } else {
            t(stackBuffer<Int, Int>(2) { q4213 -> q4213[0] = (n(4215) ?: throw Boom("x4216")); q4213[q4213.size - 1] = q4213[0] + stackBuffer<Int, Int>(1) { q4217 -> q4217[0] = i4152; q4217[q4217.size - 1] = q4217[0] + 9; q4217[0] % 97 }; q4213[0] % 97 })
        }
        l4220@ for (i4220 in intArrayOf(3, 4)) {
            val a4224 = s2(chk(c(4226), i4152) { "m4226" }, (when (1 % 3) { 0 -> 2; 1 -> i4220; else -> return i4152 }))
            l4235@ for (i4235 in 0 until 3) {
                t(early((0 + a4224 * 2) % 97) { x4240 -> f2(x4240, V(p(4245)).plus2(i4235, i4152)) })
            }
        }
    }
    return 37
}
suspend fun f38(): Int {
    check(c(4248) || c(4249)) { t(9); 1 }
    val o4249 = box(4249)
    o4249.v += (try { box(4251).put(8, 8).v } catch (e: Boom) { t(e.message); Pair(8, p(4256)).second })
    o4249.w[(if (c(4257) && p(4258) > (n(4259) ?: throw Boom("x4263"))) p(4264) else p(4265)) % 3] += stackBuffer<Int, Int>(2) { q4266 -> q4266[0] = p(4267); q4266[q4266.size - 1] = q4266[0] + p(4268); q4266[0] % 97 }.toLong()
    t(o4249.v); t(o4249.w[0] + o4249.w[1] + o4249.w[2])
    if (c(4269)) {
        l4270@ for (i4270 in 1..3) {
            val a4274 = (try { p(4276) } catch (e: Boom) { t(e.message); 9 })
        }
    } else {
        val a4278 = g(n(4280)!!, early(2) { x4281 -> f2(x4281, 3) })
    }
    try {
        l4285@ for (i4285 in 1..3) {
            if (c(4289)) {
                t("${i4285}-${p(4293)}".length)
                val r4294 = IntArray(3)
                r4294[(p(4296) + 6 * 2) % 97 % 3] += listOf(1, i4285).last()
                t(r4294[0] + r4294[1] * 2 + r4294[2] * 3)
            } else {
                t(chk(c(4302), n(4304).let { if (it == null) continue@l4285; it + 7 }) { "m4302" })
            }
            times(2) { i4309 ->
                val a4310 = early(early(1) { x4312 -> f2(x4312, i4309) }) { x4311 -> f2(x4311, intArrayOf(p(4316), p(4317))[i4309 % 2]) }
            }
            t(f3(stackBuffer<Int, Int>(2) { q4321 -> for (j4321 in 0 until q4321.size) q4321[j4321] = f2(j4321, 3); i4285 + q4321[1] }, stackBuffer<Int, Int>(1) { q4324 -> q4324[0] = 1; q4324[q4324.size - 1] = q4324[0] + i4285; q4324[0] % 97 }, (try { p(4328) } catch (e: Boom) { t(e.message); p(4329) })))
        }
        var b4330 = stackBuffer<Int, Int>(3) { q4331 -> q4331[0] = p(4332); q4331[q4331.size - 1] = q4331[0] + 4; q4331[0] % 97 }
    } catch (e: Boom) { t(e.message) }
    return 38
}
val f39: suspend () -> Int = f39@{
    var b4334 = box(4335).sput(8).v
    val o4337 = box(4337)
    o4337.v += s2(b4334, p(4340))
    o4337.w[stackBuffer<Int, Int>(3) { q4341 -> q4341[0] = 9; q4341[q4341.size - 1] = q4341[0] + 4; q4341[0] % 97 } % 3] += early(b4334) { x4344 -> f2(x4344, p(4346)) }.toLong()
    t(o4337.v); t(o4337.w[0] + o4337.w[1] + o4337.w[2])
    if (c(4347)) {
        val o4348 = box(4348)
        o4348.v = f3(b4334, b4334++, (p(4351) + b4334 * 2) % 97)
        o4348.w[n(4353)!! % 3] += g("${7}-${b4334}".length, s(4354)).toLong()
        t(o4348.v); t(o4348.w[0] + o4348.w[1] + o4348.w[2])
        var b4358 = listOf(p(4360), b4334).last()
        b4334 += intArrayOf(1, 8)[p(4366) % 2]
    } else {
        l4367@ for (i4367 in intArrayOf(3, 4)) {
            l4375@ for (i4375 in intArrayOf(3, 4)) {
                val a4380 = (i4367 + i4375 * 2) % 97
            }
            l4384@ for (i4384 in intArrayOf(3, 4)) {
                b4334 = run { var r4390 = 0; for (j4390 in 0..2) { if (c(4390)) break; r4390 += b4334 }; r4390 % 97 }
            }
        }
    }
    l4392@ for (i4392 in listOf(1, 2)) {
        try {
            l4396@ for (i4396 in 1..2) {
                b4334 = f2(stackBuffer<Int, Int>(2) { q4403 -> for (j4403 in 0 until q4403.size) q4403[j4403] = f2(j4403, i4396); p(4405) + q4403[1] }, (n(4407) ?: return@f39 p(4409)))
                val a4411 = (n(4413) ?: continue@l4396)
                val a4418 = stackBuffer<Int, Int>(2) { q4419 -> for (j4419 in 0 until q4419.size) q4419[j4419] = f2(j4419, a4411); p(4421) + q4419[1] }
            }
        } catch (e: Boom) { t(e.message) }
    }
    39
}
suspend fun f40(): Int {
    l4422@ for (i4422 in 3 downTo 1) {
        var b4425 = Pair(stackBuffer<Int, Int>(2) { q4427 -> q4427[0] = p(4428); q4427[q4427.size - 1] = q4427[0] + i4422; q4427[0] % 97 }, (n(4431) ?: return i4422)).second
        l4435@ for (i4435 in 0..f3(i4422, b4425, p(4439)) % 3) {
            val a4440 = f3(b4425, b4425++, 1)
            if (c(4443)) {
                t(Pair(b4425, p(4447)).second)
                val o4448 = box(4448)
                o4448.v = f2(b4425, run { b4425 = (if (c(4450)) i4422 else continue@l4435); b4425 + 1 })
                o4448.w[V((if (c(4456)) 5 else return 2)).plus2(run { var r4461 = 0; for (j4461 in 0..2) { if (c(4461)) break; r4461 += a4440 }; r4461 % 97 }, box(4463).put(i4435, p(4465)).v) % 3] += box(4466).put(i4435, 7).v.toLong()
                t(o4448.v); t(o4448.w[0] + o4448.w[1] + o4448.w[2])
                val r4469 = IntArray(3)
                r4469[n(4470)!! % 3] = intArrayOf(f3(b4425, b4425++, a4440), stackBuffer<Int, Int>(2) { q4474 -> q4474[0] = b4425; q4474[q4474.size - 1] = q4474[0] + b4425; q4474[0] % 97 })[Pair(i4435, 9).second % 2]
                t(r4469[0] + r4469[1] * 2 + r4469[2] * 3)
            } else {
                t(f3(b4425, b4425++, f2(b4425, i4435)))
            }
            var b4485 = (try { a4440 } catch (e: Boom) { t(e.message); i4422 })
        }
        b4425 = (when (b4425 % 3) { 0 -> p(4492); 1 -> 5; else -> break@l4422 })
    }
    l4497@ for (i4497 in 0..run { if (c(4498)) return@run p(4499); 4 } % 3) {
        l4501@ for (i4501 in 1..2) {
            l4503@ for (i4503 in 0 until 2) {
                var b4507 = run { var r4508 = 0; while (r4508 < 9) { r4508 += 4; if (!c(4508)) continue@l4503 }; r4508 }
                var b4512 = n(4514).let { if (it == null) return i4503; it + i4503 }
                require(c(4520) || c(4521)) { t(9); 1 }
            }
            if (c(4521)) {
                val a4522 = g(i4501, i4497)
                val a4526 = f3(box(4528).put(i4501, a4522).v, "${i4497}-${a4522}".length, stackBuffer<Int, Int>(1) { q4534 -> q4534[0] = p(4535); q4534[q4534.size - 1] = q4534[0] + i4497; q4534[0] % 97 })
            } else {
                val a4537 = s2(g(p(4540).toLong(), 8).toInt(), (if (c(4542)) p(4543) else return i4501))
            }
        }
    }
    l4547@ for (i4547 in intArrayOf(3, 4)) {
        l4551@ for (i4551 in 1..2) {
            val a4557 = box(4558).put(8, p(4560)).v
            l4561@ for (i4561 in 0 until 2) {
                var b4564 = (when (n(4567).let { if (it == null) continue@l4551; it + p(4571) } % 3) { 0 -> f3(i4561, a4557, i4551); 1 -> chk(c(4576), i4561) { "m4576" }; else -> return i4561 })
                val r4582 = IntArray(3)
                r4582[g(g(4.toLong(), i4561).toInt().toLong(), (if (c(4587)) i4561 else p(4589))).toInt() % 3] = (try { b4564 } catch (e: Boom) { t(e.message); b4564 })
                t(r4582[0] + r4582[1] * 2 + r4582[2] * 3)
                val a4593 = stackBuffer<Int, Int>(2) { q4594 -> for (j4594 in 0 until q4594.size) q4594[j4594] = f2(j4594, intArrayOf(i4551, a4557)[i4561 % 2]); (n(4600) ?: throw Boom("x4601")) + q4594[1] }
            }
            var b4602 = (if (c(4603)) stackBuffer<Int, Int>(1) { q4604 -> q4604[0] = i4547; q4604[q4604.size - 1] = q4604[0] + 3; q4604[0] % 97 } else throw Boom("x4609"))
        }
        val r4611 = IntArray(3)
        r4611[f2(g(0.toLong(), 2).toInt(), listOf(8, p(4618)).last()) % 3] += (n(4620) ?: (if (c(4621)) 3 else throw Boom("x4625")))
        t(r4611[0] + r4611[1] * 2 + r4611[2] * 3)
    }
    if (c(4626)) {
        val a4627 = s(4628)
    } else {
        l4629@ for (i4629 in 3 downTo 1) {
            val a4633 = (n(4635) ?: (n(4637) ?: p(4638)))
        }
    }
    return 40
}
suspend fun f41(): Int {
    if (c(4639)) {
        var b4640 = f3((n(4643) ?: p(4644)), (5 + p(4647) * 2) % 97, "${p(4649)}-${0}".length)
        val o4651 = box(4651)
        o4651.v += (when (n(4653)!! % 3) { 0 -> (n(4655) ?: throw Boom("x4658")); 1 -> stackBuffer<Int, Int>(2) { q4659 -> for (j4659 in 0 until q4659.size) q4659[j4659] = f2(j4659, b4640); 5 + q4659[1] }; else -> throw Boom("x4664") })
        o4651.w[listOf(b4640, 8).last() % 3] += (try { 8 } catch (e: Boom) { t(e.message); b4640 }).toLong()
        t(o4651.v); t(o4651.w[0] + o4651.w[1] + o4651.w[2])
        if (c(4672)) {
            repeat(2) { i4673 ->
                b4640 = f2(b4640, run { b4640 = f3(b4640, b4640++, 9); b4640 + 1 })
            }
            val o4678 = box(4678)
            o4678.v = g(f2(b4640, run { b4640 = b4640; b4640 + 1 }).toLong(), stackBuffer<Int, Int>(3) { q4682 -> q4682[0] = 4; q4682[q4682.size - 1] = q4682[0] + b4640; q4682[0] % 97 }).toInt()
            o4678.w[g(p(4686).toLong(), p(4687)).toInt() % 3] += chk(c(4688), stackBuffer<Int, Int>(2) { q4689 -> q4689[0] = b4640; q4689[q4689.size - 1] = q4689[0] + b4640; q4689[0] % 97 }) { "m4688" }.toLong()
            t(o4678.v); t(o4678.w[0] + o4678.w[1] + o4678.w[2])
        } else {
            t((n(4694) ?: return p(4695)))
        }
    } else {
        val r4699 = IntArray(3)
        r4699[n(4701).let { if (it == null) throw Boom("x4704"); it + p(4705) } % 3] = run { var r4706 = 0; while (r4706 < 9) { r4706 += 4; if (!c(4706)) return p(4707) }; r4706 }
        t(r4699[0] + r4699[1] * 2 + r4699[2] * 3)
    }
    var i4710 = 0
    l4710@ while (i4710++ < 2) {
        var i4711 = 0
        l4711@ while (i4711++ < 2) {
            l4712@ for (i4712 in intArrayOf(3, 4)) {
                var b4716 = stackBuffer<Int, Int>(2) { q4717 -> q4717[0] = i4712; q4717[q4717.size - 1] = q4717[0] + i4711; q4717[0] % 97 }
            }
            l4720@ for (i4720 in listOf(1, 2)) {
                val r4724 = IntArray(3)
                r4724[n(4726).let { if (it == null) continue@l4720; it + p(4730) } % 3] += (if (c(4731)) stackBuffer<Int, Int>(2) { q4732 -> for (j4732 in 0 until q4732.size) q4732[j4732] = f2(j4732, i4711); i4711 + q4732[1] } else continue@l4710)
                t(r4724[0] + r4724[1] * 2 + r4724[2] * 3)
            }
        }
        try {
            if (c(4740)) {
                var b4741 = (try { stackBuffer<Int, Int>(2) { q4743 -> for (j4743 in 0 until q4743.size) q4743[j4743] = f2(j4743, i4710); i4710 + q4743[1] } } catch (e: Boom) { t(e.message); (n(4747) ?: throw Boom("x4750")) })
                t(n(4752)!!)
                val o4753 = box(4753)
                o4753.v += box(4754).put(i4710, p(4756)).v
                o4753.w[run { var r4757 = 0; while (r4757 < 9) { r4757 += 4; if (!c(4757)) throw Boom("x4760") }; r4757 } % 3] += early(p(4763)) { x4762 -> f2(x4762, 8) }.toLong()
                t(o4753.v); t(o4753.w[0] + o4753.w[1] + o4753.w[2])
            } else {
                var b4765 = run { var r4766 = 0; while (r4766 < 9) { r4766 += 4; if (!c(4766)) return p(4767) }; r4766 }
            }
        } catch (e: Boom) { t(e.message) } finally { t("f4739") }
        var b4771 = box(4772).put(stackBuffer<Int, Int>(2) { q4773 -> for (j4773 in 0 until q4773.size) q4773[j4773] = f2(j4773, i4710); i4710 + q4773[1] }, (when (i4710 % 3) { 0 -> p(4778); 1 -> p(4779); else -> continue@l4710 })).v
    }
    check(c(4783) || c(4784)) { t(9); 1 }
    val a4784 = "${(n(4787) ?: p(4788))}-${(n(4790) ?: 5)}".length
    pause()
    return 41
}
suspend fun f42(): Int {
    var i4792 = 0
    l4792@ while (i4792++ < 2) {
        if (c(4793)) {
            repeat(2) { i4794 ->
                val a4795 = g(i4792, s(4796))
                t(box(4799).sput(a4795).v)
                t((if (c(4802)) box(4803).sput(a4795).v else run { var r4805 = 0; for (j4805 in 0..2) { if (c(4805)) continue; r4805 += i4792 }; r4805 % 97 }))
            }
            require(c(4807) || c(4808))
            try {
                val a4809 = Pair(3, 7).second
                val r4813 = IntArray(3)
                r4813[(n(4815) ?: throw Boom("x4819")) % 3] += f3(run { var r4822 = 0; for (j4822 in 0..1) { if (c(4822)) r4822++; r4822 += i4792 }; r4822 % 97 }, (when (9 % 3) { 0 -> i4792; 1 -> 6; else -> throw Boom("x4830") }), n(4832).let { if (it == null) return a4809; it + 3 })
                t(r4813[0] + r4813[1] * 2 + r4813[2] * 3)
            } catch (e: Boom) { t(e.message) } finally { t("f4808") }
        } else {
            val o4838 = box(4838)
            o4838.v = s(4839)
            o4838.w[V(8).plus2(i4792, p(4843)) % 3] += f2(stackBuffer<Int, Int>(3) { q4845 -> q4845[0] = i4792; q4845[q4845.size - 1] = q4845[0] + p(4847); q4845[0] % 97 }, n(4848)!!).toLong()
            t(o4838.v); t(o4838.w[0] + o4838.w[1] + o4838.w[2])
        }
    }
    var b4849 = n(4850)!!
    b4849 += Pair(p(4853), b4849).second
    val o4855 = box(4855)
    o4855.v = (if (c(4856)) b4849 else throw Boom("x4860"))
    o4855.w["${g(p(4863).toLong(), b4849).toInt()}-${s2(b4849, b4849)}".length % 3] += s(4868).toLong()
    t(o4855.v); t(o4855.w[0] + o4855.w[1] + o4855.w[2])
    return 42
}
val f43: suspend () -> Int = f43@{
    t(s2(p(4871), p(4872)))
    try {
        t(stackBuffer<Int, Int>(2) { q4875 -> for (j4875 in 0 until q4875.size) q4875[j4875] = f2(j4875, (if (c(4876)) p(4877) else throw Boom("x4878"))); chk(c(4879), p(4880)) { "m4879" } + q4875[1] })
        val a4881 = f3((if (c(4883)) 0 else p(4885)), n(4886)!!, chk(c(4887), p(4888)) { "m4887" })
    } catch (e: Boom) { t(e.message) }
    l4889@ for (i4889 in 2 downTo 1) {
        try {
            require(c(4897) || c(4898))
            val a4898 = run { var r4899 = 0; while (r4899 < 9) { r4899 += 4; if (!c(4899)) return@f43 4 }; r4899 }
        } catch (e: Boom) { t(e.message) }
    }
    var b4904 = stackBuffer<Int, Int>(2) { q4905 -> for (j4905 in 0 until q4905.size) q4905[j4905] = f2(j4905, 2); p(4907) + q4905[1] }
    43
}
suspend fun f44(): Int {
    var b4908 = g(1, s(4909))
    l4911@ for (i4911 in 3 downTo 1) {
        t(f2(stackBuffer<Int, Int>(2) { q4915 -> for (j4915 in 0 until q4915.size) q4915[j4915] = f2(j4915, p(4916)); p(4917) + q4915[1] }, stackBuffer<Int, Int>(2) { q4918 -> for (j4918 in 0 until q4918.size) q4918[j4918] = f2(j4918, 3); 6 + q4918[1] }))
        require(c(4921) || c(4922))
        val r4922 = IntArray(3)
        r4922[f2(b4908, run { b4908 = p(4924); b4908 + 1 }) % 3] += (if (c(4925)) g(0, s(4926)) else s2(p(4929), b4908))
        t(r4922[0] + r4922[1] * 2 + r4922[2] * 3)
    }
    val a4931 = f3(b4908, b4908++, s2(b4908, 2))
    if (c(4936)) {
        l4937@ for (i4937 in 2 downTo 1) {
            l4941@ for (i4941 in 0 until 2) {
                val r4945 = IntArray(3)
                r4945["${i4941}-${i4941}".length % 3] = "${4}-${b4908}".length
                t(r4945[0] + r4945[1] * 2 + r4945[2] * 3)
            }
            try {
                val a4953 = run { if (c(4954)) return@run stackBuffer<Int, Int>(2) { q4955 -> q4955[0] = b4908; q4955[q4955.size - 1] = q4955[0] + a4931; q4955[0] % 97 }; (a4931 + b4908 * 2) % 97 }
                val a4961 = f3(b4908, b4908++, p(4963))
            } catch (e: Boom) { t(e.message) }
        }
        val r4964 = IntArray(3)
        r4964[stackBuffer<Int, Int>(2) { q4965 -> for (j4965 in 0 until q4965.size) q4965[j4965] = f2(j4965, (n(4967) ?: throw Boom("x4968"))); early(b4908) { x4969 -> f2(x4969, a4931) } + q4965[1] } % 3] = (n(4973) ?: throw Boom("x4977"))
        t(r4964[0] + r4964[1] * 2 + r4964[2] * 3)
    } else {
        t(((if (c(4980)) p(4981) else 2) + early(6) { x4983 -> f2(x4983, b4908) } * 2) % 97)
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
