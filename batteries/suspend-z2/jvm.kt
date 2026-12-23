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
    val a1 = (5 + p(4) * 2) % 97
    check(c(5) || c(6))
    intArrayOf(4, 5).forEach { i6 ->
        if (c(7)) {
            val o8 = box(8)
            o8.v = Pair(a1, i6).second
            o8.w[n(13).let { if (it == null) return p(15); it + p(17) } % 3] += run { if (c(18)) return@run n(19)!!; n(21).let { if (it == null) throw Boom("x24"); it + a1 } }.toLong()
            t(o8.v); t(o8.w[0] + o8.w[1] + o8.w[2])
            if (c(26)) {
                require(c(27) || c(28))
            } else {
                val r28 = IntArray(3)
                r28[g(run { if (c(30)) return@run a1; i6 }.toLong(), Pair(i6, p(35)).second).toInt() % 3] += early(i6) { x36 -> f2(x36, a1) }
                t(r28[0] + r28[1] * 2 + r28[2] * 3)
            }
            try {
                val o40 = box(40)
                o40.v += (if (c(41) && (if (c(42)) a1 else return 9) > (n(47) ?: return 1)) run { if (c(52)) return@run a1; p(54) } else f3(6, a1, p(58)))
                o40.w[n(59)!! % 3] += (1 + 0 * 2) % 97.toLong()
                t(o40.v); t(o40.w[0] + o40.w[1] + o40.w[2])
                val a63 = box(64).put((n(66) ?: return 2), (n(71) ?: return 9)).v
                t(f2(V(a63).plus2(9, i6), early(i6) { x81 -> f2(x81, 3) }))
            } catch (e: Boom) { t(e.message) }
        } else {
            l84@ for (i84 in 0 until 2) {
                t(box(89).put(early(6) { x90 -> f2(x90, p(92)) }, n(93)!!).v)
            }
        }
        val a94 = f3((n(97) ?: throw Boom("x100")), (try { p(102) } catch (e: Boom) { t(e.message); i6 }), (4 + p(106) * 2) % 97)
    }
    l107@ for (i107 in listOf(1, 2)) {
        t(run { if (c(112)) return@run p(113); 1 })
        val a115 = (if (c(116)) p(117) else i107)
    }
    return 0
}
suspend fun f1(): Int {
    if (c(119)) {
        l120@ for (i120 in intArrayOf(3, 4)) {
            l130@ for (i130 in 0..V(i120).plus2(6, p(134)) % 3) {
                val a135 = f3(listOf(i130, 3).last(), f2(4, i120), (if (c(143) && p(144) > (n(145) ?: return i120)) i130 else i120))
            }
            var b151 = (p(153) + 6 * 2) % 97
            b151 += V(b151).plus2(i120, b151)
        }
        try {
            l161@ for (i161 in listOf(1, 2)) {
                val a166 = (5 + 8 * 2) % 97
                check(c(170) || c(171))
                val a171 = V(p(173)).plus2(a166, i161)
            }
            var b176 = sn(179).let { if (it == null) throw Boom("x182"); it + p(183) }
        } catch (e: Boom) { t(e.message) } finally { t("f160") }
    } else {
        t((try { (if (c(186)) p(187) else 9) } catch (e: Boom) { t(e.message); "${7}-${p(191)}".length }))
    }
    t(run { if (c(193)) return@run f3(p(195), p(196), p(197)); Pair(p(199), 1).second })
    require(c(201) || c(202)) { t(9); 1 }
    val a202 = "${run { if (c(204)) return@run 7; 1 }}-${intArrayOf(p(208), 3)[6 % 2]}".length
    return 1
}
suspend fun f2(): Int {
    val o211 = box(211)
    o211.v = s2(early(2) { x213 -> f2(x213, p(215)) }, g(4.toLong(), 7).toInt())
    o211.w[Pair(p(220), 8).second % 3] += n(222)!!.toLong()
    t(o211.v); t(o211.w[0] + o211.w[1] + o211.w[2])
    intArrayOf(4, 5).forEach { i223 ->
        val a224 = early(5) { x225 -> f2(x225, p(227)) }
        t((sn(231) ?: a224))
    }
    intArrayOf(4, 5).forEach { i233 ->
        val a234 = f3(sn(238).let { if (it == null) return i233; it + i233 }, (sn(245) ?: return 4), s2(p(250), i233))
        l252@ for (i252 in 1..3) {
            var b256 = f3((if (c(258)) i252 else i252), box(261).put(0, a234).v, Pair(i233, 5).second)
            l267@ for (i267 in 0..g(i233.toLong(), p(270)).toInt() % 3) {
                val r271 = IntArray(3)
                r271[g(2, i252) % 3] = Pair(f3(b256, b256++, p(277)), f3(b256, b256++, b256)).second
                t(r271[0] + r271[1] * 2 + r271[2] * 3)
                require(c(280) || c(281)) { t(9); 1 }
                t(f2(b256, run { b256 = n(284).let { if (it == null) throw Boom("x287"); it + i252 }; b256 + 1 }))
            }
            if (c(289)) {
                var b290 = (n(292) ?: throw Boom("x295"))
            } else {
                b256 += Pair((if (c(299)) 7 else throw Boom("x303")), (p(305) + b256 * 2) % 97).second
            }
        }
    }
    val r307 = IntArray(3)
    r307[g(5, 2) % 3] = "${s(312)}-${box(313).put(p(314), 8).v}".length
    t(r307[0] + r307[1] * 2 + r307[2] * 3)
    return 2
}
val f3: suspend () -> Int = f3@{
    l316@ for (i316 in 0 until 3) {
        try {
            if (c(322)) {
                val r323 = IntArray(3)
                r323[listOf(i316, 7).last() % 3] = (when ((n(329) ?: return@f3 p(332)) % 3) { 0 -> "${p(335)}-${i316}".length; 1 -> Pair(3, 0).second; else -> return@f3 7 })
                t(r323[0] + r323[1] * 2 + r323[2] * 3)
                var b344 = g(i316.toLong(), 0).toInt()
            } else {
                val o348 = box(348)
                o348.v = (if (c(349)) 8 else return@f3 p(351))
                o348.w[g(f2(i316, 1).toLong(), (sn(360) ?: throw Boom("x363"))).toInt() % 3] += g(early(i316) { x365 -> f2(x365, i316) }, s(368)).toLong()
                t(o348.v); t(o348.w[0] + o348.w[1] + o348.w[2])
            }
            t(s2(i316, 3))
            var i373 = 0
            l373@ while (i373++ < 2) {
                check(c(374) || c(375)) { t(9); 1 }
            }
        } catch (e: Boom) { t(e.message) } finally { t("f321") }
        times(2) { i375 ->
            try {
                t(listOf(2, p(380)).last())
                var b381 = intArrayOf(9, 2)[i375 % 2]
            } catch (e: Boom) { t(e.message) }
            val r386 = IntArray(3)
            r386[early(5) { x387 -> f2(x387, 3) } % 3] = (i316 + p(392) * 2) % 97
            t(r386[0] + r386[1] * 2 + r386[2] * 3)
        }
        intArrayOf(4, 5).forEach { i393 ->
            var b394 = listOf(n(396)!!, (if (c(397) && i393 > (n(399) ?: throw Boom("x402"))) i393 else p(404))).last()
            l405@ for (i405 in 2 downTo 1) {
                b394 += (when (i316 % 3) { 0 -> p(412); 1 -> i405; else -> return@f3 b394 })
                val o417 = box(417)
                o417.v += f3(b394, b394++, p(419))
                o417.w[g(f3(b394, b394++, i393), listOf(b394, i316).last()) % 3] += (n(427) ?: continue@l405).toLong()
                t(o417.v); t(o417.w[0] + o417.w[1] + o417.w[2])
            }
            var b431 = f3(b394, b394++, (n(434) ?: continue@l316))
        }
    }
    intArrayOf(4, 5).forEach { i438 ->
        val o439 = box(439)
        o439.v = early(p(441)) { x440 -> f2(x440, p(442)) }
        o439.w[intArrayOf(g(p(445).toLong(), 3).toInt(), (if (c(447)) i438 else 8))[early(i438) { x450 -> f2(x450, 0) } % 2] % 3] += (try { listOf(6, p(456)).last() } catch (e: Boom) { t(e.message); (n(458) ?: throw Boom("x461")) }).toLong()
        t(o439.v); t(o439.w[0] + o439.w[1] + o439.w[2])
    }
    var b462 = (if (c(463) && (try { p(465) } catch (e: Boom) { t(e.message); 0 }) > (sn(468) ?: return@f3 0)) early(p(474)) { x473 -> f2(x473, 1) } else n(476)!!)
    t(f3(run { if (c(479)) return@run p(480); b462 }, s(482), n(483)!!))
    3
}
suspend fun f4(): Int {
    var b484 = (n(486) ?: return p(488))
    val a492 = s2(Pair(b484, b484).second, (try { b484 } catch (e: Boom) { t(e.message); p(499) }))
    l500@ for (i500 in 3 downTo 1) {
        t(g(f3(b484, b484++, b484), s(505)))
        val r508 = IntArray(3)
        r508[f2(b484, run { b484 = (n(511) ?: break@l500); b484 + 1 }) % 3] += (when (3 % 3) { 0 -> b484; 1 -> i500; else -> break@l500 })
        t(r508[0] + r508[1] * 2 + r508[2] * 3)
        l523@ for (i523 in 2 downTo 1) {
            if (c(526)) {
                val r527 = IntArray(3)
                r527[(n(529) ?: continue@l523) % 3] += listOf(box(534).put(a492, i500).v, listOf(4, i500).last()).last()
                t(r527[0] + r527[1] * 2 + r527[2] * 3)
            } else {
                t("${Pair(i523, b484).second}-${n(546).let { if (it == null) continue@l500; it + b484 }}".length)
            }
            var i551 = 0
            l551@ while (i551++ < 2) {
                val r552 = IntArray(3)
                r552[(if (c(553) && "${b484}-${i551}".length > (n(557) ?: break@l523)) listOf(i500, i523).last() else chk(c(565), b484) { "m565" }) % 3] += (when (p(568) % 3) { 0 -> 7; 1 -> 1; else -> continue@l500 })
                t(r552[0] + r552[1] * 2 + r552[2] * 3)
                t(intArrayOf(p(576), 7)[9 % 2])
                t(g(b484.toLong(), 0).toInt())
            }
            repeat(3) { i583 ->
                b484 += V(i583).plus2(b484, i523)
                t((when (p(591) % 3) { 0 -> i500; 1 -> p(593); else -> return p(595) }))
            }
        }
    }
    intArrayOf(4, 5).forEach { i597 ->
        val a598 = (if (c(599) && chk(c(600), p(601)) { "m600" } > (n(602) ?: return b484)) f2(9, p(609)) else box(610).put(b484, 0).v)
    }
    return 4
}
suspend fun f5(): Int {
    l613@ for (i613 in listOf(1, 2)) {
        t("${p(620)}-${p(621)}".length)
        var b622 = V(f2(i613, 3)).plus2(listOf(2, p(629)).last(), "${3}-${p(632)}".length)
    }
    val a633 = (if (c(634)) p(635) else 4)
    check(c(637) || c(638))
    val a638 = (n(640) ?: throw Boom("x643"))
    pause()
    return 5
}
suspend fun f6(): Int {
    t((if (c(646) && (if (c(647) && p(648) > (n(649) ?: throw Boom("x653"))) 0 else p(655)) > (n(656) ?: return p(658))) s2(1, 5) else V(9).plus2(1, 9)))
    var i669 = 0
    l669@ while (i669++ < 2) {
        l670@ for (i670 in 0..listOf(i669, p(673)).last() % 3) {
            try {
                val a675 = n(676)!!
            } catch (e: Boom) { t(e.message) }
        }
    }
    t(s(678))
    val r679 = IntArray(3)
    r679[early(n(682).let { if (it == null) throw Boom("x686"); it + 5 }) { x680 -> f2(x680, run { if (c(688)) return@run 3; p(690) }) } % 3] += g(3, 5)
    t(r679[0] + r679[1] * 2 + r679[2] * 3)
    return 6
}
val f7: suspend () -> Int = f7@{
    l694@ for (i694 in listOf(1, 2)) {
        val a698 = (n(700) ?: p(701))
    }
    t(chk(c(703), p(704)) { "m703" })
    if (c(705)) {
        var b706 = f2((try { 1 } catch (e: Boom) { t(e.message); p(710) }), f2(p(712), 5))
    } else {
        t(box(715).sput(box(716).put(4, p(718)).v).v)
    }
    var i719 = 0
    l719@ while (i719++ < 3) {
        var i720 = 0
        l720@ while (i720++ < 2) {
            if (c(721)) {
                require(c(722) || c(723))
                val a723 = listOf((when (7 % 3) { 0 -> i720; 1 -> i719; else -> break@l719 }), (n(733) ?: return@f7 2)).last()
                val o737 = box(737)
                o737.v = n(738)!!
                o737.w[(if (c(739)) 8 else a723) % 3] += intArrayOf(i719, p(744))[p(745) % 2].toLong()
                t(o737.v); t(o737.w[0] + o737.w[1] + o737.w[2])
            } else {
                var b746 = run { if (c(747)) return@run i719; i719 }
            }
            t(chk(c(751), i720) { "m751" })
        }
        try {
            val a754 = g(i719.toLong(), p(757)).toInt()
            val a758 = g((n(761) ?: p(762)), Pair(a754, i719).second)
            val a766 = f2(listOf(p(769), a754).last(), (n(772) ?: return@f7 2))
        } catch (e: Boom) { t(e.message) }
    }
    7
}
suspend fun f8(): Int {
    var b776 = f2(p(778), p(779))
    l780@ for (i780 in 0 until 3) {
        val o786 = box(786)
        o786.v = f2(b776, run { b776 = i780; b776 + 1 })
        o786.w[n(789)!! % 3] += f2(p(791), b776).toLong()
        t(o786.v); t(o786.w[0] + o786.w[1] + o786.w[2])
        val a793 = (if (c(794)) f3(p(796), 2, 2) else chk(c(799), i780) { "m799" })
    }
    l801@ for (i801 in intArrayOf(3, 4)) {
        l809@ for (i809 in listOf(1, 2)) {
            repeat(2) { i811 ->
                t(early(chk(c(814), i811) { "m814" }) { x813 -> f2(x813, chk(c(816), p(817)) { "m816" }) })
                var b818 = (p(820) + 7 * 2) % 97
                var b822 = g(run { if (c(824)) return@run i811; 3 }.toLong(), g(i811, p(829))).toInt()
            }
        }
    }
    val o830 = box(830)
    o830.v += (if (c(831) && f2(1, 4) > (sn(836) ?: return 8)) intArrayOf(p(842), b776)[b776 % 2] else s(845))
    o830.w[(n(847) ?: throw Boom("x851")) % 3] += s(852).toLong()
    t(o830.v); t(o830.w[0] + o830.w[1] + o830.w[2])
    return 8
}
suspend fun f9(): Int {
    t((if (c(854)) (if (c(855) && 9 > (n(857) ?: return p(860))) 0 else p(863)) else return 1))
    l868@ for (i868 in 1..3) {
        val r872 = IntArray(3)
        r872[g(7.toLong(), p(875)).toInt() % 3] += "${p(877)}-${i868}".length
        t(r872[0] + r872[1] * 2 + r872[2] * 3)
    }
    val r879 = IntArray(3)
    r879[n(881).let { if (it == null) throw Boom("x885"); it + 6 } % 3] = box(888).sput(1).v
    t(r879[0] + r879[1] * 2 + r879[2] * 3)
    val o890 = box(890)
    o890.v = g(listOf(9, 2).last(), s(891))
    o890.w[(if (c(895)) p(896) else return p(898)) % 3] += (try { 6 } catch (e: Boom) { t(e.message); p(902) }).toLong()
    t(o890.v); t(o890.w[0] + o890.w[1] + o890.w[2])
    return 9
}
suspend fun f10(): Int {
    l903@ for (i903 in intArrayOf(3, 4)) {
        val a905 = s2(i903, i903)
        if (c(909)) {
            val a910 = V(p(912)).plus2(6, a905)
            try {
                var b916 = V(p(918)).plus2(8, p(920))
                val a921 = early(chk(c(923), i903) { "m923" }) { x922 -> f2(x922, (p(926) + a910 * 2) % 97) }
                t(g(box(930).sput(9).v, s(929)))
            } catch (e: Boom) { t(e.message) } finally { t("f915") }
        } else {
            val a932 = s(933)
        }
    }
    if (c(934)) {
        t(early(6) { x936 -> f2(x936, 5) })
        try {
            val r940 = IntArray(3)
            r940[box(941).put(p(942), p(943)).v % 3] += g(8, 9)
            t(r940[0] + r940[1] * 2 + r940[2] * 3)
            var b947 = listOf(listOf(p(950), p(951)).last(), listOf(p(953), 0).last()).last()
            t((if (c(956)) g(p(958), s(957)) else throw Boom("x961")))
        } catch (e: Boom) { t(e.message) } finally { t("f939") }
    } else {
        t(box(964).put(g(p(966).toLong(), p(967)).toInt(), run { if (c(968)) return@run p(969); p(970) }).v)
    }
    var b971 = (run { if (c(973)) return@run 2; p(975) } + g(9.toLong(), p(978)).toInt() * 2) % 97
    if (c(979)) {
        val o980 = box(980)
        o980.v += s2(p(982), b971)
        o980.w[f2(b971, b971) % 3] += s2(b971, p(989)).toLong()
        t(o980.v); t(o980.w[0] + o980.w[1] + o980.w[2])
        var i990 = 0
        l990@ while (i990++ < 2) {
            val o991 = box(991)
            o991.v += f2((n(994) ?: p(995)), (if (c(996)) i990 else return p(998)))
            o991.w[listOf(b971, p(1003)).last() % 3] += intArrayOf(n(1005)!!, listOf(5, b971).last())[(try { b971 } catch (e: Boom) { t(e.message); b971 }) % 2].toLong()
            t(o991.v); t(o991.w[0] + o991.w[1] + o991.w[2])
            val o1012 = box(1012)
            o1012.v = (if (c(1013)) chk(c(1014), p(1015)) { "m1014" } else intArrayOf(i990, i990)[i990 % 2])
            o1012.w[f3(1, p(1022), i990) % 3] += f2(b971, run { b971 = 1; b971 + 1 }).toLong()
            t(o1012.v); t(o1012.w[0] + o1012.w[1] + o1012.w[2])
            try {
                val o1027 = box(1027)
                o1027.v += (if (c(1028)) (n(1030) ?: throw Boom("x1033")) else return i990)
                o1027.w[(n(1039) ?: run { if (c(1040)) return@run i990; p(1042) }) % 3] += chk(c(1043), n(1044)!!) { "m1043" }.toLong()
                t(o1027.v); t(o1027.w[0] + o1027.w[1] + o1027.w[2])
                val a1045 = (try { p(1047) } catch (e: Boom) { t(e.message); b971 })
            } catch (e: Boom) { t(e.message) } finally { t("f1026") }
        }
        require(c(1049) || c(1050))
    } else {
        l1050@ for (i1050 in 1..2) {
            if (c(1052)) {
                val o1053 = box(1053)
                o1053.v = n(1055).let { if (it == null) throw Boom("x1058"); it + 2 }
                o1053.w[intArrayOf((n(1062) ?: b971), g(3, 4))[box(1067).put(6, p(1069)).v % 2] % 3] += listOf(g(3.toLong(), 2).toInt(), (if (c(1074) && p(1075) > (n(1076) ?: continue@l1050)) 9 else p(1081))).last().toLong()
                t(o1053.v); t(o1053.w[0] + o1053.w[1] + o1053.w[2])
            } else {
                t((if (c(1083)) b971 else i1050))
            }
            t(listOf((n(1089) ?: continue@l1050), g(6.toLong(), b971).toInt()).last())
            if (c(1096)) {
                val a1097 = (if (c(1098) && b971 > (n(1100) ?: continue@l1050)) p(1104) else p(1105))
                b971 = (b971 + p(1109) * 2) % 97
            } else {
                t(f2(b971, run { b971 = f2(b971, p(1114)); b971 + 1 }))
            }
        }
    }
    return 10
}
val f11: suspend () -> Int = f11@{
    t((n(1117) ?: throw Boom("x1120")))
    val a1122 = g(0, 5)
    try {
        l1127@ for (i1127 in 2 downTo 1) {
            if (c(1134)) {
                val a1135 = (when (3 % 3) { 0 -> 5; 1 -> 7; else -> return@f11 6 })
                var b1143 = (early(a1135) { x1145 -> f2(x1145, p(1147)) } + f2(i1127, a1135) * 2) % 97
                val r1151 = IntArray(3)
                r1151[f2(b1143, run { b1143 = (n(1154) ?: return@f11 a1122); b1143 + 1 }) % 3] = g(V(p(1160)).plus2(p(1161), b1143), chk(c(1163), 2) { "m1163" })
                t(r1151[0] + r1151[1] * 2 + r1151[2] * 3)
            } else {
                t((p(1167) + a1122 * 2) % 97)
            }
            t(intArrayOf(5, i1127)[p(1173) % 2])
        }
        val a1174 = intArrayOf(a1122, 5)[a1122 % 2]
        if (c(1179)) {
            var b1180 = V((if (c(1182)) 1 else throw Boom("x1186"))).plus2((n(1188) ?: throw Boom("x1191")), f2(a1122, p(1194)))
            val o1195 = box(1195)
            o1195.v += n(1196)!!
            o1195.w[(n(1198) ?: return@f11 a1122) % 3] += g(f3(a1174, 4, a1174), (n(1208) ?: a1174)).toLong()
            t(o1195.v); t(o1195.w[0] + o1195.w[1] + o1195.w[2])
        } else {
            val o1210 = box(1210)
            o1210.v += chk(c(1211), 7) { "m1211" }
            o1210.w[(if (c(1213)) p(1214) else throw Boom("x1217")) % 3] += chk(c(1218), 8) { "m1218" }.toLong()
            t(o1210.v); t(o1210.w[0] + o1210.w[1] + o1210.w[2])
        }
    } catch (e: Boom) { t(e.message) }
    l1220@ for (i1220 in intArrayOf(3, 4)) {
        val r1227 = IntArray(3)
        r1227[box(1228).put(early(0) { x1229 -> f2(x1229, a1122) }, run { if (c(1232)) return@run i1220; 7 }).v % 3] += (if (c(1235)) box(1236).put(0, i1220).v else f2(p(1240), 7))
        t(r1227[0] + r1227[1] * 2 + r1227[2] * 3)
    }
    11
}
suspend fun f12(): Int {
    if (c(1242)) {
        if (c(1243)) {
            t(g(s(1246), early(p(1248)) { x1247 -> f2(x1247, 4) }))
            l1250@ for (i1250 in 0..run { if (c(1251)) return@run p(1252); p(1253) } % 3) {
                var b1254 = s2(p(1256), p(1257))
                t(s(1259))
                t((n(1262) ?: continue@l1250))
            }
        } else {
            require(c(1268) || c(1269))
        }
    } else {
        if (c(1269)) {
            l1270@ for (i1270 in 0..intArrayOf(5, p(1273))[p(1274) % 2] % 3) {
                var b1275 = n(1276)!!
                b1275 += (when (p(1279) % 3) { 0 -> b1275; 1 -> 5; else -> return 4 })
                val o1285 = box(1285)
                o1285.v += (if (c(1286) && f2(b1275, run { b1275 = 5; b1275 + 1 }) > (n(1289) ?: break@l1270)) box(1295).sput(p(1296)).v else box(1297).sput(7).v)
                o1285.w[listOf(b1275, i1270).last() % 3] += (p(1303) + b1275 * 2) % 97.toLong()
                t(o1285.v); t(o1285.w[0] + o1285.w[1] + o1285.w[2])
            }
            var b1305 = early((n(1308) ?: p(1310))) { x1306 -> f2(x1306, sn(1313).let { if (it == null) throw Boom("x1316"); it + 3 }) }
            if (c(1318)) {
                val a1319 = g(p(1321).toLong(), b1305).toInt()
                b1305 += listOf((if (c(1325)) a1319 else throw Boom("x1329")), f3(b1305, b1305++, 9)).last()
                t((n(1334) ?: return a1319))
            } else {
                t((when (b1305 % 3) { 0 -> b1305; 1 -> 3; else -> throw Boom("x1346") }))
            }
        } else {
            l1347@ for (i1347 in 0 until 3) {
                t(V(chk(c(1352), i1347) { "m1352" }).plus2(Pair(4, p(1356)).second, (n(1358) ?: i1347)))
                t("${6}-${i1347}".length)
            }
        }
    }
    if (c(1364)) {
        require(c(1365) || c(1366))
    } else {
        val a1366 = early(2) { x1367 -> f2(x1367, 0) }
    }
    check(c(1370) || c(1371))
    repeat(3) { i1371 ->
        val o1372 = box(1372)
        o1372.v = f3((n(1375) ?: p(1377)), listOf(p(1379), 3).last(), s2(p(1382), 4))
        o1372.w[(if (c(1384) && intArrayOf(3, i1371)[p(1388) % 2] > (n(1389) ?: return p(1392))) (n(1396) ?: return i1371) else (if (c(1401)) p(1402) else 2)) % 3] += g(early(i1371) { x1405 -> f2(x1405, i1371) }.toLong(), (sn(1410) ?: 2)).toInt().toLong()
        t(o1372.v); t(o1372.w[0] + o1372.w[1] + o1372.w[2])
        val a1412 = intArrayOf(7, 5)[i1371 % 2]
    }
    return 12
}
suspend fun f13(): Int {
    l1417@ for (i1417 in 3 downTo 1) {
        var b1425 = (n(1427) ?: throw Boom("x1430"))
        t(chk(c(1432), i1417) { "m1432" })
    }
    var b1434 = (try { g(4.toLong(), p(1438)).toInt() } catch (e: Boom) { t(e.message); V(4).plus2(p(1441), p(1442)) })
    val a1443 = (try { f3(b1434, b1434++, p(1446)) } catch (e: Boom) { t(e.message); (n(1448) ?: return 8) })
    intArrayOf(4, 5).forEach { i1452 ->
        l1453@ for (i1453 in 2 downTo 1) {
            var b1456 = f2(b1434, run { b1434 = early(i1452) { x1458 -> f2(x1458, i1452) }; b1434 + 1 })
            val r1461 = IntArray(3)
            r1461[s2(chk(c(1463), i1452) { "m1463" }, s(1465)) % 3] = f3((try { i1452 } catch (e: Boom) { t(e.message); p(1469) }), f3(i1452, i1452, b1456), (n(1475) ?: throw Boom("x1479")))
            t(r1461[0] + r1461[1] * 2 + r1461[2] * 3)
        }
    }
    return 13
}
suspend fun f14(): Int {
    l1480@ for (i1480 in 0 until 2) {
        repeat(3) { i1485 ->
            require(c(1486) || c(1487)) { t(9); 1 }
            l1487@ for (i1487 in listOf(1, 2)) {
                var b1491 = chk(c(1492), early(i1487) { x1493 -> f2(x1493, i1480) }) { "m1492" }
                val o1496 = box(1496)
                o1496.v += f3(b1491, b1491++, i1480)
                o1496.w[(if (c(1499)) 6 else break@l1487) % 3] += (if (c(1504) && (if (c(1505)) i1480 else break@l1487) > (n(1510) ?: break@l1480)) chk(c(1515), p(1516)) { "m1515" } else Pair(i1487, b1491).second).toLong()
                t(o1496.v); t(o1496.w[0] + o1496.w[1] + o1496.w[2])
                t((if (c(1521)) i1480 else i1487))
            }
            val r1524 = IntArray(3)
            r1524[n(1525)!! % 3] = (if (c(1526)) "${i1480}-${i1485}".length else Pair(i1485, 1).second)
            t(r1524[0] + r1524[1] * 2 + r1524[2] * 3)
        }
        var b1533 = Pair(p(1535), 7).second
    }
    val a1537 = (sn(1540) ?: return 6)
    var b1545 = (when (p(1547) % 3) { 0 -> p(1548); 1 -> p(1549); else -> return p(1550) })
    b1545 = intArrayOf(g(p(1556).toLong(), a1537).toInt(), "${b1545}-${p(1560)}".length)[(try { a1537 } catch (e: Boom) { t(e.message); b1545 }) % 2]
    return 14
}
val f15: suspend () -> Int = f15@{
    if (c(1564)) {
        if (c(1565)) {
            val r1566 = IntArray(3)
            r1566[f3(p(1568), p(1569), p(1570)) % 3] += g(p(1572), 5)
            t(r1566[0] + r1566[1] * 2 + r1566[2] * 3)
            if (c(1574)) {
                check(c(1575) || c(1576))
                val r1576 = IntArray(3)
                r1576[g((sn(1580) ?: 1), (n(1583) ?: return@f15 p(1585))) % 3] = g(9, p(1590))
                t(r1576[0] + r1576[1] * 2 + r1576[2] * 3)
                val o1591 = box(1591)
                o1591.v += "${s2(3, p(1595))}-${g(9, 1)}".length
                o1591.w[g(n(1601).let { if (it == null) return@f15 p(1603); it + 9 }, s(1599)) % 3] += s2(0, 7).toLong()
                t(o1591.v); t(o1591.w[0] + o1591.w[1] + o1591.w[2])
            } else {
                val r1610 = IntArray(3)
                r1610[Pair(p(1612), p(1613)).second % 3] = listOf(intArrayOf(p(1616), p(1617))[p(1618) % 2], intArrayOf(1, p(1621))[3 % 2]).last()
                t(r1610[0] + r1610[1] * 2 + r1610[2] * 3)
            }
            val a1623 = g((n(1626) ?: p(1628)), s(1624))
        } else {
            l1629@ for (i1629 in listOf(1, 2)) {
                require(c(1633) || c(1634)) { t(9); 1 }
                val a1634 = (i1629 + 9 * 2) % 97
            }
        }
        repeat(3) { i1638 ->
            l1639@ for (i1639 in 1..2) {
                val r1643 = IntArray(3)
                r1643[n(1645).let { if (it == null) return@f15 p(1647); it + p(1649) } % 3] = n(1651).let { if (it == null) return@f15 4; it + 6 }
                t(r1643[0] + r1643[1] * 2 + r1643[2] * 3)
                var b1657 = f3(p(1659), i1638, i1639)
            }
            var b1662 = intArrayOf(5, p(1665))[i1638 % 2]
        }
        val a1667 = g(1.toLong(), p(1670)).toInt()
    } else {
        l1671@ for (i1671 in 0 until 2) {
            val r1675 = IntArray(3)
            r1675[(n(1677) ?: break@l1671) % 3] += n(1684).let { if (it == null) break@l1671; it + i1671 }
            t(r1675[0] + r1675[1] * 2 + r1675[2] * 3)
            val r1690 = IntArray(3)
            r1690[chk(c(1691), box(1692).put(3, p(1694)).v) { "m1691" } % 3] = early((p(1697) + p(1698) * 2) % 97) { x1695 -> f2(x1695, (try { 4 } catch (e: Boom) { t(e.message); 2 })) }
            t(r1690[0] + r1690[1] * 2 + r1690[2] * 3)
        }
    }
    val a1702 = (sn(1705) ?: return@f15 p(1706))
    require(c(1709) || c(1710))
    t(g(p(1712), 4))
    15
}
suspend fun f16(): Int {
    l1714@ for (i1714 in 2 downTo 1) {
        l1718@ for (i1718 in 0..Pair(p(1720), p(1721)).second % 3) {
            if (c(1722)) {
                require(c(1723) || c(1724))
                check(c(1724) || c(1725))
                t((if (c(1726)) p(1727) else return i1714))
            } else {
                var b1731 = g(3, 6)
            }
            try {
                require(c(1736) || c(1737)) { t(9); 1 }
                t(V(g(i1718.toLong(), 7).toInt()).plus2((n(1743) ?: return 8), (n(1748) ?: p(1749))))
            } catch (e: Boom) { t(e.message) } finally { t("f1735") }
            var b1750 = (n(1752) ?: continue@l1718)
        }
        var b1756 = n(1758).let { if (it == null) return i1714; it + p(1763) }
    }
    l1764@ for (i1764 in intArrayOf(3, 4)) {
        val o1768 = box(1768)
        o1768.v += chk(c(1769), (2 + 2 * 2) % 97) { "m1769" }
        o1768.w[(if (c(1773)) f2(p(1775), 4) else continue@l1764) % 3] += (n(1782) ?: throw Boom("x1786")).toLong()
        t(o1768.v); t(o1768.w[0] + o1768.w[1] + o1768.w[2])
        val a1788 = (try { p(1790) } catch (e: Boom) { t(e.message); i1764 })
        if (c(1792)) {
            var b1793 = f3(a1788, i1764, 3)
        } else {
            var b1798 = n(1799)!!
        }
    }
    if (c(1800)) {
        l1801@ for (i1801 in 1..3) {
            var b1811 = g(p(1813), 7)
        }
        l1815@ for (i1815 in 0..(when (5 % 3) { 0 -> 7; 1 -> 4; else -> throw Boom("x1822") }) % 3) {
            l1823@ for (i1823 in intArrayOf(3, 4)) {
                var b1827 = V(i1815).plus2(p(1830), 7)
            }
            if (c(1832)) {
                val o1833 = box(1833)
                o1833.v += n(1834)!!
                o1833.w[f2(6, p(1837)) % 3] += g(i1815.toLong(), i1815).toInt().toLong()
                t(o1833.v); t(o1833.w[0] + o1833.w[1] + o1833.w[2])
                t(early(i1815) { x1842 -> f2(x1842, i1815) })
                t(((if (c(1847) && p(1848) > (n(1849) ?: throw Boom("x1852"))) p(1853) else 1) + (n(1856) ?: throw Boom("x1859")) * 2) % 97)
            } else {
                val o1860 = box(1860)
                o1860.v = box(1861).put(g(p(1863).toLong(), i1815).toInt(), intArrayOf(p(1866), p(1867))[p(1868) % 2]).v
                o1860.w[(n(1870) ?: i1815) % 3] += n(1873).let { if (it == null) break@l1815; it + i1815 }.toLong()
                t(o1860.v); t(o1860.w[0] + o1860.w[1] + o1860.w[2])
            }
        }
    } else {
        var b1879 = (sn(1882) ?: return 3)
    }
    l1887@ for (i1887 in listOf(1, 2)) {
        require(c(1891) || c(1892)) { t(9); 1 }
    }
    return 16
}
suspend fun f17(): Int {
    intArrayOf(4, 5).forEach { i1892 ->
        var b1893 = g(intArrayOf(p(1896), 7)[i1892 % 2], (n(1900) ?: return 2))
        require(c(1904) || c(1905))
    }
    l1905@ for (i1905 in intArrayOf(3, 4)) {
        l1911@ for (i1911 in intArrayOf(3, 4)) {
            intArrayOf(4, 5).forEach { i1915 ->
                val a1916 = (n(1918) ?: i1911)
            }
        }
        t(early(3) { x1921 -> f2(x1921, 0) })
    }
    try {
        intArrayOf(4, 5).forEach { i1925 ->
            t(V((n(1929) ?: return i1925)).plus2((try { i1925 } catch (e: Boom) { t(e.message); i1925 }), g(p(1937), 0)))
            if (c(1939)) {
                val r1940 = IntArray(3)
                r1940[(when (p(1942) % 3) { 0 -> i1925; 1 -> i1925; else -> throw Boom("x1947") }) % 3] = (try { (p(1950) + 5 * 2) % 97 } catch (e: Boom) { t(e.message); "${p(1953)}-${7}".length })
                t(r1940[0] + r1940[1] * 2 + r1940[2] * 3)
                require(c(1955) || c(1956))
            } else {
                var b1956 = g(i1925.toLong(), p(1959)).toInt()
            }
        }
        l1960@ for (i1960 in 1..3) {
            var b1964 = box(1965).put(i1960, 9).v
            val a1968 = n(1969)!!
            if (c(1970)) {
                val r1971 = IntArray(3)
                r1971[listOf(5, i1960).last() % 3] += chk(c(1975), 1) { "m1975" }
                t(r1971[0] + r1971[1] * 2 + r1971[2] * 3)
                val r1977 = IntArray(3)
                r1977[intArrayOf(i1960, i1960)[a1968 % 2] % 3] = (if (c(1982)) f2(b1964, run { b1964 = i1960; b1964 + 1 }) else return b1964)
                t(r1977[0] + r1977[1] * 2 + r1977[2] * 3)
            } else {
                t((try { 3 } catch (e: Boom) { t(e.message); b1964 }))
            }
        }
        if (c(1993)) {
            if (c(1994)) {
                check(c(1995) || c(1996)) { t(9); 1 }
            } else {
                t("${p(1998)}-${p(1999)}".length)
            }
        } else {
            l2000@ for (i2000 in 1..3) {
                var b2004 = intArrayOf(f2(p(2007), p(2008)), (if (c(2009)) p(2010) else i2000))[f3(i2000, 8, 1) % 2]
                val a2016 = (n(2018) ?: return p(2019))
                val r2023 = IntArray(3)
                r2023[(try { a2016 } catch (e: Boom) { t(e.message); a2016 }) % 3] += (i2000 + i2000 * 2) % 97
                t(r2023[0] + r2023[1] * 2 + r2023[2] * 3)
            }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f1924") }
    require(c(2030) || c(2031))
    pause()
    return 17
}
suspend fun f18(): Int {
    var b2031 = V(f2(p(2034), 5)).plus2(f3(p(2037), 2, 0), s(2040))
    if (c(2041)) {
        l2042@ for (i2042 in 1..2) {
            if (c(2046)) {
                var b2047 = (if (c(2048) && 8 > (n(2050) ?: continue@l2042)) b2031 else b2031)
            } else {
                check(c(2056) || c(2057)) { t(9); 1 }
            }
            val a2057 = n(2059).let { if (it == null) continue@l2042; it + i2042 }
            b2031 += f3(V(p(2067)).plus2(a2057, i2042), (try { p(2071) } catch (e: Boom) { t(e.message); i2042 }), listOf(2, 5).last())
        }
        val a2076 = (if (c(2077) && n(2078)!! > (sn(2080) ?: throw Boom("x2083"))) (when (p(2086) % 3) { 0 -> p(2087); 1 -> b2031; else -> return b2031 }) else f2(1, 0))
    } else {
        repeat(3) { i2095 ->
            repeat(3) { i2096 ->
                val a2097 = f2(p(2099), 5)
                var b2101 = n(2103).let { if (it == null) return i2096; it + b2031 }
                val a2109 = s2((if (c(2111) && b2101 > (n(2113) ?: throw Boom("x2117"))) b2031 else i2096), n(2120)!!)
            }
        }
    }
    val o2121 = box(2121)
    o2121.v = box(2122).sput(s(2123)).v
    o2121.w["${b2031}-${6}".length % 3] += g(Pair(b2031, p(2130)).second.toLong(), s2(b2031, 2)).toInt().toLong()
    t(o2121.v); t(o2121.w[0] + o2121.w[1] + o2121.w[2])
    val a2134 = f2(b2031, run { b2031 = n(2136)!!; b2031 + 1 })
    return 18
}
val f19: suspend () -> Int = f19@{
    l2137@ for (i2137 in 0 until 3) {
        l2142@ for (i2142 in 0..(if (c(2143)) p(2144) else break@l2137) % 3) {
            var i2148 = 0
            l2148@ while (i2148++ < 3) {
                val a2149 = g((if (c(2151)) 1 else return@f19 p(2153)).toLong(), (n(2157) ?: throw Boom("x2160"))).toInt()
                t((n(2163) ?: continue@l2142))
                t((if (c(2168)) "${9}-${a2149}".length else n(2172)!!))
            }
            val a2173 = (try { (n(2176) ?: 7) } catch (e: Boom) { t(e.message); intArrayOf(7, i2137)[i2142 % 2] })
            if (c(2182)) {
                check(c(2183) || c(2184)) { t(9); 1 }
                val a2184 = (n(2186) ?: continue@l2137)
                val r2191 = IntArray(3)
                r2191["${"${i2142}-${i2137}".length}-${chk(c(2196), p(2197)) { "m2196" }}".length % 3] = chk(c(2198), i2137) { "m2198" }
                t(r2191[0] + r2191[1] * 2 + r2191[2] * 3)
            } else {
                val r2200 = IntArray(3)
                r2200[f2(i2137, i2142) % 3] = (try { f3(a2173, a2173, i2137) } catch (e: Boom) { t(e.message); run { if (c(2209)) return@run p(2210); i2137 } })
                t(r2200[0] + r2200[1] * 2 + r2200[2] * 3)
            }
        }
        intArrayOf(4, 5).forEach { i2212 ->
            try {
                val a2214 = (n(2216) ?: return@f19 8)
                check(c(2221) || c(2222)) { t(9); 1 }
            } catch (e: Boom) { t(e.message) } finally { t("f2213") }
            if (c(2222)) {
                val r2223 = IntArray(3)
                r2223[early(0) { x2224 -> f2(x2224, p(2226)) } % 3] += (if (c(2227)) n(2229).let { if (it == null) throw Boom("x2232"); it + i2212 } else return@f19 4)
                t(r2223[0] + r2223[1] * 2 + r2223[2] * 3)
                val a2238 = f2((n(2241) ?: return@f19 i2212), box(2245).put(i2137, i2137).v)
                check(c(2248) || c(2249)) { t(9); 1 }
            } else {
                val o2249 = box(2249)
                o2249.v = (try { run { if (c(2251)) return@run i2137; 3 } } catch (e: Boom) { t(e.message); (n(2255) ?: break@l2137) })
                o2249.w[run { if (c(2259)) return@run i2137; i2212 } % 3] += g((when (p(2264) % 3) { 0 -> i2137; 1 -> p(2266); else -> continue@l2137 }).toLong(), (n(2271) ?: continue@l2137)).toInt().toLong()
                t(o2249.v); t(o2249.w[0] + o2249.w[1] + o2249.w[2])
            }
            check(c(2275) || c(2276)) { t(9); 1 }
        }
    }
    var b2276 = s2(p(2278), 8)
    t((p(2282) + 1 * 2) % 97)
    l2284@ for (i2284 in intArrayOf(3, 4)) {
        var b2294 = early(4) { x2295 -> f2(x2295, 4) }
        if (c(2298)) {
            if (c(2299)) {
                t(box(2301).put(intArrayOf(b2276, p(2304))[i2284 % 2], f2(b2276, run { b2276 = 2; b2276 + 1 })).v)
                val r2308 = IntArray(3)
                r2308[box(2309).put((if (c(2310)) i2284 else 2), (if (c(2313)) p(2314) else i2284)).v % 3] = f3(b2294, b2294++, b2294)
                t(r2308[0] + r2308[1] * 2 + r2308[2] * 3)
                b2276 += intArrayOf((n(2321) ?: return@f19 1), f3(b2276, i2284, p(2328)))[early(1) { x2329 -> f2(x2329, p(2331)) } % 2]
            } else {
                require(c(2332) || c(2333))
            }
            var b2333 = (if (c(2334) && p(2335) > (n(2336) ?: continue@l2284)) p(2340) else b2276)
        } else {
            l2342@ for (i2342 in listOf(1, 2)) {
                b2294 += early((if (c(2348)) b2276 else i2284)) { x2347 -> f2(x2347, (if (c(2351)) i2342 else i2342)) }
                b2294 = (f3(b2294, b2294++, 9) + (if (c(2358)) 5 else i2284) * 2) % 97
                check(c(2361) || c(2362)) { t(9); 1 }
            }
        }
        var i2362 = 0
        l2362@ while (i2362++ < 2) {
            b2276 += n(2365).let { if (it == null) continue@l2284; it + p(2370) }
        }
    }
    19
}
suspend fun f20(): Int {
    val o2371 = box(2371)
    o2371.v = box(2372).sput(early(p(2374)) { x2373 -> f2(x2373, p(2375)) }).v
    o2371.w[box(2376).sput(Pair(8, p(2379)).second).v % 3] += listOf(chk(c(2381), 4) { "m2381" }, (if (c(2383) && p(2384) > (n(2385) ?: return 3)) 0 else p(2391))).last().toLong()
    t(o2371.v); t(o2371.w[0] + o2371.w[1] + o2371.w[2])
    t((n(2394) ?: throw Boom("x2398")))
    val a2399 = f3((when (p(2402) % 3) { 0 -> p(2403); 1 -> 0; else -> return p(2406) }), chk(c(2408), p(2409)) { "m2408" }, s(2410))
    l2411@ for (i2411 in 0 until 2) {
        var b2417 = listOf(early(i2411) { x2419 -> f2(x2419, p(2421)) }, (a2399 + a2399 * 2) % 97).last()
        val r2425 = IntArray(3)
        r2425[n(2426)!! % 3] = (when (b2417 % 3) { 0 -> b2417; 1 -> b2417; else -> break@l2411 })
        t(r2425[0] + r2425[1] * 2 + r2425[2] * 3)
        if (c(2434)) {
            l2435@ for (i2435 in listOf(1, 2)) {
                val r2439 = IntArray(3)
                r2439[(i2411 + a2399 * 2) % 97 % 3] += f3((if (c(2444)) i2435 else break@l2435), V(i2435).plus2(p(2451), i2411), Pair(2, i2435).second)
                t(r2439[0] + r2439[1] * 2 + r2439[2] * 3)
                t(g(n(2459).let { if (it == null) continue@l2411; it + 4 }.toLong(), (when (a2399 % 3) { 0 -> b2417; 1 -> p(2467); else -> return a2399 })).toInt())
                val o2471 = box(2471)
                o2471.v = (3 + a2399 * 2) % 97
                o2471.w[run { if (c(2475)) return@run 7; i2411 } % 3] += (if (c(2478)) "${i2411}-${b2417}".length else continue@l2411).toLong()
                t(o2471.v); t(o2471.w[0] + o2471.w[1] + o2471.w[2])
            }
        } else {
            try {
                val o2487 = box(2487)
                o2487.v += "${n(2489)!!}-${f2(7, a2399)}".length
                o2487.w[early(p(2494)) { x2493 -> f2(x2493, p(2495)) } % 3] += (n(2497) ?: return 7).toLong()
                t(o2487.v); t(o2487.w[0] + o2487.w[1] + o2487.w[2])
                val o2501 = box(2501)
                o2501.v = g(i2411.toLong(), b2417).toInt()
                o2501.w[(if (c(2505)) (n(2507) ?: return b2417) else return b2417) % 3] += (n(2516) ?: throw Boom("x2519")).toLong()
                t(o2501.v); t(o2501.w[0] + o2501.w[1] + o2501.w[2])
                t(((n(2523) ?: return p(2525)) + chk(c(2527), p(2528)) { "m2527" } * 2) % 97)
            } catch (e: Boom) { t(e.message) } finally { t("f2486") }
        }
    }
    return 20
}
suspend fun f21(): Int {
    val a2529 = f2(4, 3)
    l2533@ for (i2533 in 0 until 2) {
        l2537@ for (i2537 in 0 until 2) {
            l2541@ for (i2541 in 0..(9 + a2529 * 2) % 97 % 3) {
                var b2545 = run { if (c(2546)) return@run i2533; 5 }
                val o2549 = box(2549)
                o2549.v += (n(2551) ?: break@l2537)
                o2549.w[V(i2537).plus2(7, i2541) % 3] += n(2560).let { if (it == null) break@l2533; it + i2541 }.toLong()
                t(o2549.v); t(o2549.w[0] + o2549.w[1] + o2549.w[2])
            }
            l2565@ for (i2565 in listOf(1, 2)) {
                val a2569 = (if (c(2570) && 5 > (n(2572) ?: return i2537)) i2533 else i2565)
                t(box(2579).put((if (c(2580)) i2533 else a2569), (n(2584) ?: a2569)).v)
                val r2586 = IntArray(3)
                r2586[box(2587).put("${p(2589)}-${i2533}".length, g(i2533, i2533)).v % 3] += (when (Pair(i2533, 2).second % 3) { 0 -> (try { a2569 } catch (e: Boom) { t(e.message); 5 }); 1 -> (n(2602) ?: continue@l2537); else -> return i2565 })
                t(r2586[0] + r2586[1] * 2 + r2586[2] * 3)
            }
            l2610@ for (i2610 in listOf(1, 2)) {
                val o2614 = box(2614)
                o2614.v += intArrayOf(Pair(a2529, i2610).second, g(i2533, i2610))[box(2622).put(i2537, 4).v % 2]
                o2614.w[g(5.toLong(), 6).toInt() % 3] += early(g(i2610.toLong(), 6).toInt()) { x2628 -> f2(x2628, listOf(a2529, p(2634)).last()) }.toLong()
                t(o2614.v); t(o2614.w[0] + o2614.w[1] + o2614.w[2])
                t((if (c(2636)) (n(2638) ?: continue@l2610) else box(2642).put(4, a2529).v))
            }
        }
    }
    val a2645 = chk(c(2646), listOf(7, p(2649)).last()) { "m2646" }
    t("${(sn(2654) ?: return 9)}-${(try { a2529 } catch (e: Boom) { t(e.message); a2645 })}".length)
    return 21
}
suspend fun f22(): Int {
    try {
        l2662@ for (i2662 in 0 until 3) {
            repeat(3) { i2666 ->
                val r2667 = IntArray(3)
                r2667[(if (c(2668) && (if (c(2669)) 4 else 5) > (n(2672) ?: return p(2673))) V(p(2678)).plus2(5, i2666) else f2(1, p(2683))) % 3] += (n(2685) ?: i2662)
                t(r2667[0] + r2667[1] * 2 + r2667[2] * 3)
                val a2687 = early(i2666) { x2688 -> f2(x2688, 2) }
            }
        }
    } catch (e: Boom) { t(e.message) }
    l2691@ for (i2691 in listOf(1, 2)) {
        l2696@ for (i2696 in listOf(1, 2)) {
            t(chk(c(2705), p(2706)) { "m2705" })
        }
        t(chk(c(2708), g(7.toLong(), 6).toInt()) { "m2708" })
        check(c(2712) || c(2713)) { t(9); 1 }
    }
    t((n(2715) ?: throw Boom("x2719")))
    val a2721 = V(5).plus2(0, p(2725))
    return 22
}
val f23: suspend () -> Int = f23@{
    val a2726 = g(f3(9, 8, 3), n(2732)!!)
    l2733@ for (i2733 in 0..(n(2735) ?: return@f23 p(2737)) % 3) {
        t((if (c(2740) && chk(c(2741), a2726) { "m2741" } > (n(2743) ?: return@f23 p(2747))) (try { a2726 } catch (e: Boom) { t(e.message); a2726 }) else g(p(2752).toLong(), 0).toInt()))
    }
    var b2754 = (if (c(2755)) box(2756).put(p(2757), 3).v else return@f23 8)
    val a2763 = (n(2765) ?: return@f23 8)
    23
}
suspend fun f24(): Int {
    require(c(2769) || c(2770))
    if (c(2770)) {
        l2771@ for (i2771 in listOf(1, 2)) {
            l2775@ for (i2775 in intArrayOf(3, 4)) {
                val o2780 = box(2780)
                o2780.v += (n(2782) ?: throw Boom("x2785"))
                o2780.w[box(2786).put(p(2787), 5).v % 3] += Pair("${i2775}-${3}".length, (p(2794) + p(2795) * 2) % 97).second.toLong()
                t(o2780.v); t(o2780.w[0] + o2780.w[1] + o2780.w[2])
                val a2796 = n(2798).let { if (it == null) return i2775; it + p(2802) }
            }
        }
        var i2803 = 0
        l2803@ while (i2803++ < 2) {
            var b2804 = g(i2803.toLong(), 5).toInt()
            val a2808 = n(2809)!!
        }
        val a2810 = g(chk(c(2812), p(2813)) { "m2812" }.toLong(), s2(p(2815), 2)).toInt()
    } else {
        var b2817 = f2(p(2819), p(2820))
    }
    l2821@ for (i2821 in 2 downTo 1) {
        l2825@ for (i2825 in listOf(1, 2)) {
            l2830@ for (i2830 in intArrayOf(3, 4)) {
                val a2836 = intArrayOf(p(2838), i2830)[5 % 2]
                val a2841 = (n(2843) ?: return i2830)
            }
            val a2847 = Pair((n(2850) ?: break@l2825), (n(2855) ?: 8)).second
        }
    }
    require(c(2857) || c(2858)) { t(9); 1 }
    return 24
}
suspend fun f25(): Int {
    t(box(2859).sput(5).v)
    var b2861 = (if (c(2862)) p(2863) else p(2864))
    require(c(2865) || c(2866))
    val a2866 = run { if (c(2867)) return@run (if (c(2868)) b2861 else b2861); Pair(p(2872), 5).second }
    return 25
}
suspend fun f26(): Int {
    l2874@ for (i2874 in 0 until 2) {
        if (c(2878)) {
            require(c(2879) || c(2880)) { t(9); 1 }
        } else {
            val r2880 = IntArray(3)
            r2880[run { if (c(2881)) return@run 4; p(2883) } % 3] += Pair(i2874, 2).second
            t(r2880[0] + r2880[1] * 2 + r2880[2] * 3)
        }
    }
    val a2887 = f3(p(2889), 6, 8)
    l2892@ for (i2892 in 1..3) {
        val a2896 = f2("${a2887}-${8}".length, n(2901)!!)
        var b2902 = (n(2904) ?: break@l2892)
        require(c(2909) || c(2910))
    }
    require(c(2910) || c(2911)) { t(9); 1 }
    return 26
}
val f27: suspend () -> Int = f27@{
    l2911@ for (i2911 in 0 until 2) {
        if (c(2916)) {
            var b2917 = g(p(2919), p(2920))
            if (c(2921)) {
                t("${(n(2925) ?: b2917)}-${early(1) { x2927 -> f2(x2927, 5) }}".length)
            } else {
                check(c(2930) || c(2931))
            }
            t(early((n(2934) ?: i2911)) { x2932 -> f2(x2932, (n(2937) ?: b2917)) })
        } else {
            if (c(2939)) {
                t("${0}-${p(2943)}".length)
                var b2944 = (try { 8 } catch (e: Boom) { t(e.message); p(2947) })
            } else {
                t((if (c(2949) && i2911 > (n(2951) ?: return@f27 p(2952))) i2911 else p(2956)))
            }
        }
        var i2957 = 0
        l2957@ while (i2957++ < 3) {
            l2958@ for (i2958 in 0..early(i2911) { x2959 -> f2(x2959, i2957) } % 3) {
                t((i2958 + i2957 * 2) % 97)
                t(f2(run { if (c(2968)) return@run 7; p(2970) }, f2(i2958, p(2973))))
            }
            l2974@ for (i2974 in 2 downTo 1) {
                t(listOf((i2974 + i2974 * 2) % 97, box(2983).put(i2957, p(2985)).v).last())
            }
        }
    }
    val o2986 = box(2986)
    o2986.v = (sn(2989) ?: n(2990)!!)
    o2986.w[(if (c(2991) && 1 > (sn(2994) ?: return@f27 p(2996))) 2 else p(2999)) % 3] += (n(3001) ?: listOf(8, 6).last()).toLong()
    t(o2986.v); t(o2986.w[0] + o2986.w[1] + o2986.w[2])
    l3006@ for (i3006 in 0..chk(c(3007), p(3008)) { "m3007" } % 3) {
        val r3009 = IntArray(3)
        r3009[(when (p(3011) % 3) { 0 -> p(3012); 1 -> p(3013); else -> continue@l3006 }) % 3] += (try { 5 } catch (e: Boom) { t(e.message); p(3019) })
        t(r3009[0] + r3009[1] * 2 + r3009[2] * 3)
    }
    val a3020 = Pair(7, 4).second
    27
}
suspend fun f28(): Int {
    try {
        try {
            require(c(3026) || c(3027))
            intArrayOf(4, 5).forEach { i3027 ->
                require(c(3028) || c(3029)) { t(9); 1 }
                t(intArrayOf(i3027, 3)[p(3033) % 2])
                t("${i3027}-${i3027}".length)
            }
        } catch (e: Boom) { t(e.message) } finally { t("f3025") }
    } catch (e: Boom) { t(e.message) } finally { t("f3024") }
    l3038@ for (i3038 in 1..2) {
        var b3042 = "${n(3045).let { if (it == null) continue@l3038; it + p(3049) }}-${(if (c(3050) && i3038 > (n(3052) ?: return 6)) p(3056) else i3038)}".length
        var b3058 = listOf(g(8, b3042), n(3063)!!).last()
        l3064@ for (i3064 in intArrayOf(3, 4)) {
            l3069@ for (i3069 in 3 downTo 1) {
                require(c(3075) || c(3076)) { t(9); 1 }
                val a3076 = listOf(listOf(b3058, i3064).last(), (if (c(3081) && i3064 > (n(3083) ?: break@l3069)) i3064 else b3042)).last()
                val a3089 = chk(c(3090), p(3091)) { "m3090" }
            }
            val o3092 = box(3092)
            o3092.v = (n(3094) ?: continue@l3064)
            o3092.w[g(n(3100)!!.toLong(), "${p(3102)}-${i3038}".length).toInt() % 3] += intArrayOf((try { b3042 } catch (e: Boom) { t(e.message); i3064 }), run { if (c(3108)) return@run b3058; b3058 })[(i3038 + p(3113) * 2) % 97 % 2].toLong()
            t(o3092.v); t(o3092.w[0] + o3092.w[1] + o3092.w[2])
        }
    }
    try {
        l3115@ for (i3115 in 0 until 3) {
            val a3123 = f2(i3115, p(3126))
        }
        var b3127 = Pair(p(3129), 1).second
    } catch (e: Boom) { t(e.message) }
    l3131@ for (i3131 in 0 until 2) {
        val a3135 = (if (c(3136)) (if (c(3137)) i3131 else return p(3140)) else break@l3131)
        intArrayOf(4, 5).forEach { i3146 ->
            val r3147 = IntArray(3)
            r3147[g(n(3149)!!, (if (c(3150)) 7 else return p(3153))) % 3] = listOf(box(3156).put(p(3157), 0).v, run { if (c(3159)) return@run p(3160); a3135 }).last()
            t(r3147[0] + r3147[1] * 2 + r3147[2] * 3)
        }
    }
    return 28
}
suspend fun f29(): Int {
    if (c(3162)) {
        require(c(3163) || c(3164)) { t(9); 1 }
    } else {
        if (c(3164)) {
            t(box(3166).put(V(7).plus2(p(3169), p(3170)), box(3171).put(9, p(3173)).v).v)
            require(c(3174) || c(3175))
            try {
                t("${f2(3, 6)}-${Pair(p(3182), 9).second}".length)
            } catch (e: Boom) { t(e.message) } finally { t("f3175") }
        } else {
            require(c(3184) || c(3185)) { t(9); 1 }
        }
    }
    l3185@ for (i3185 in intArrayOf(3, 4)) {
        l3189@ for (i3189 in intArrayOf(3, 4)) {
            val r3193 = IntArray(3)
            r3193[(n(3195) ?: Pair(0, 1).second) % 3] += Pair(i3189, 4).second
            t(r3193[0] + r3193[1] * 2 + r3193[2] * 3)
        }
    }
    val a3202 = box(3203).put(p(3204), p(3205)).v
    t("${f2(9, p(3210))}-${n(3211)!!}".length)
    pause()
    return 29
}
suspend fun f30(): Int {
    if (c(3212)) {
        intArrayOf(4, 5).forEach { i3213 ->
            t(run { if (c(3215)) return@run f2(0, 1); (if (c(3219)) p(3220) else p(3221)) })
        }
        l3222@ for (i3222 in 1..3) {
            t(box(3227).put(s2(9, p(3230)), "${i3222}-${9}".length).v)
            val o3234 = box(3234)
            o3234.v = s2(8, 9)
            o3234.w[(try { early(p(3240)) { x3239 -> f2(x3239, p(3241)) } } catch (e: Boom) { t(e.message); f2(p(3243), i3222) }) % 3] += n(3246).let { if (it == null) return 6; it + i3222 }.toLong()
            t(o3234.v); t(o3234.w[0] + o3234.w[1] + o3234.w[2])
            if (c(3253)) {
                val a3254 = n(3255)!!
                val r3256 = IntArray(3)
                r3256[s2(i3222, a3254) % 3] += g((a3254 + p(3263) * 2) % 97.toLong(), (n(3265) ?: return i3222)).toInt()
                t(r3256[0] + r3256[1] * 2 + r3256[2] * 3)
            } else {
                t(Pair(9, i3222).second)
            }
        }
        val a3274 = g(0, p(3277))
    } else {
        val o3278 = box(3278)
        o3278.v = (n(3280) ?: p(3282))
        o3278.w[(p(3284) + p(3285) * 2) % 97 % 3] += s2(V(1).plus2(4, 8), intArrayOf(2, p(3293))[7 % 2]).toLong()
        t(o3278.v); t(o3278.w[0] + o3278.w[1] + o3278.w[2])
    }
    val a3295 = V(2).plus2(p(3298), p(3299))
    intArrayOf(4, 5).forEach { i3300 ->
        t((if (c(3302)) a3295 else 6))
    }
    val a3305 = (n(3307) ?: throw Boom("x3311"))
    return 30
}
val f31: suspend () -> Int = f31@{
    var b3312 = s(3313)
    l3314@ for (i3314 in intArrayOf(3, 4)) {
        try {
            val a3319 = listOf(p(3321), p(3322)).last()
            t(early(listOf(9, a3319).last()) { x3324 -> f2(x3324, V(p(3329)).plus2(a3319, p(3331))) })
        } catch (e: Boom) { t(e.message) } finally { t("f3318") }
        repeat(3) { i3332 ->
            val a3333 = run { if (c(3334)) return@run f3(i3332, b3312, i3314); intArrayOf(i3332, i3332)[b3312 % 2] }
        }
        l3343@ for (i3343 in intArrayOf(3, 4)) {
            t(box(3349).put((try { i3314 } catch (e: Boom) { t(e.message); i3343 }), (n(3354) ?: break@l3343)).v)
            repeat(3) { i3358 ->
                val o3359 = box(3359)
                o3359.v += (if (c(3360)) "${b3312}-${b3312}".length else g(7.toLong(), p(3366)).toInt())
                o3359.w[V((p(3369) + p(3370) * 2) % 97).plus2((try { i3314 } catch (e: Boom) { t(e.message); i3358 }), g(i3343, i3343)) % 3] += f3(intArrayOf(i3343, b3312)[i3358 % 2], Pair(p(3383), i3314).second, (if (c(3385)) 2 else continue@l3343)).toLong()
                t(o3359.v); t(o3359.w[0] + o3359.w[1] + o3359.w[2])
            }
            val a3390 = f3(i3314, i3343, i3343)
        }
    }
    try {
        if (c(3396)) {
            var i3397 = 0
            l3397@ while (i3397++ < 2) {
                t((n(3400) ?: break@l3397))
                val r3405 = IntArray(3)
                r3405[(if (c(3406)) b3312 else b3312) % 3] += (n(3410) ?: return@f31 p(3411))
                t(r3405[0] + r3405[1] * 2 + r3405[2] * 3)
            }
            t((n(3416) ?: return@f31 p(3421)))
        } else {
            if (c(3422)) {
                val r3423 = IntArray(3)
                r3423[n(3424)!! % 3] = (if (c(3425)) run { if (c(3426)) return@run p(3427); b3312 } else return@f31 3)
                t(r3423[0] + r3423[1] * 2 + r3423[2] * 3)
                b3312 += g(s2(b3312, p(3437)), early(b3312) { x3438 -> f2(x3438, b3312) })
                val r3441 = IntArray(3)
                r3441[(if (c(3442)) p(3443) else b3312) % 3] = f2(b3312, run { b3312 = V(b3312).plus2(p(3448), p(3449)); b3312 + 1 })
                t(r3441[0] + r3441[1] * 2 + r3441[2] * 3)
            } else {
                b3312 = (n(3452) ?: p(3454))
            }
        }
    } catch (e: Boom) { t(e.message) }
    try {
        t(f2(listOf(7, p(3460)).last(), (when (1 % 3) { 0 -> b3312; 1 -> b3312; else -> throw Boom("x3467") })))
        check(c(3468) || c(3469)) { t(9); 1 }
        l3469@ for (i3469 in listOf(1, 2)) {
            l3473@ for (i3473 in 1..3) {
                var b3478 = f2(chk(c(3480), i3469) { "m3480" }, f2(b3312, i3469))
                val r3485 = IntArray(3)
                r3485[(try { b3312 } catch (e: Boom) { t(e.message); i3473 }) % 3] += intArrayOf(i3473, i3469)[p(3492) % 2]
                t(r3485[0] + r3485[1] * 2 + r3485[2] * 3)
                val r3493 = IntArray(3)
                r3493[(try { b3312 } catch (e: Boom) { t(e.message); p(3496) }) % 3] = (p(3498) + p(3499) * 2) % 97
                t(r3493[0] + r3493[1] * 2 + r3493[2] * 3)
            }
            l3500@ for (i3500 in 2 downTo 1) {
                t("${8}-${p(3505)}".length)
            }
            l3506@ for (i3506 in 0 until 2) {
                val a3510 = (run { if (c(3512)) return@run b3312; 4 } + box(3515).put(6, p(3517)).v * 2) % 97
                var b3518 = f3(b3312, b3312++, 8)
            }
        }
    } catch (e: Boom) { t(e.message) }
    31
}
suspend fun f32(): Int {
    intArrayOf(4, 5).forEach { i3521 ->
        val r3522 = IntArray(3)
        r3522[(when (box(3524).sput(p(3525)).v % 3) { 0 -> s(3526); 1 -> run { if (c(3527)) return@run i3521; i3521 }; else -> return 3 }) % 3] = chk(c(3534), p(3535)) { "m3534" }
        t(r3522[0] + r3522[1] * 2 + r3522[2] * 3)
        val a3536 = g(0, i3521)
    }
    l3540@ for (i3540 in 0 until 3) {
        var b3544 = run { if (c(3545)) return@run p(3546); i3540 }
        l3548@ for (i3548 in 1..2) {
            t((intArrayOf(i3548, 2)[i3548 % 2] + listOf(i3540, 6).last() * 2) % 97)
            var b3561 = f2(intArrayOf(p(3564), b3544)[p(3566) % 2], run { if (c(3567)) return@run 1; i3540 })
        }
    }
    t(n(3571)!!)
    val a3572 = (try { p(3574) } catch (e: Boom) { t(e.message); p(3575) })
    return 32
}
suspend fun f33(): Int {
    check(c(3576) || c(3577)) { t(9); 1 }
    val o3577 = box(3577)
    o3577.v += box(3578).sput(s2(p(3580), p(3581))).v
    o3577.w[Pair(p(3583), 8).second % 3] += (n(3586) ?: return 5).toLong()
    t(o3577.v); t(o3577.w[0] + o3577.w[1] + o3577.w[2])
    val o3592 = box(3592)
    o3592.v += Pair(s2(p(3595), p(3596)), chk(c(3597), p(3598)) { "m3597" }).second
    o3592.w[(if (c(3599)) early(7) { x3600 -> f2(x3600, 8) } else (n(3604) ?: throw Boom("x3608"))) % 3] += (if (c(3609)) (if (c(3610)) p(3611) else 9) else (when (p(3614) % 3) { 0 -> p(3615); 1 -> p(3616); else -> throw Boom("x3619") })).toLong()
    t(o3592.v); t(o3592.w[0] + o3592.w[1] + o3592.w[2])
    l3620@ for (i3620 in intArrayOf(3, 4)) {
        times(2) { i3624 ->
            l3625@ for (i3625 in listOf(1, 2)) {
                t(n(3632)!!)
                val r3633 = IntArray(3)
                r3633[Pair(i3625, 1).second % 3] += f2(5, p(3639))
                t(r3633[0] + r3633[1] * 2 + r3633[2] * 3)
            }
        }
        var b3640 = g((n(3643) ?: break@l3620), s(3641))
    }
    return 33
}
suspend fun f34(): Int {
    val a3648 = early((if (c(3650) && 2 > (sn(3653) ?: return 8)) p(3657) else 9)) { x3649 -> f2(x3649, g(p(3660), s(3659))) }
    l3661@ for (i3661 in 1..3) {
        var b3665 = (if (c(3666)) 3 else break@l3661)
        l3671@ for (i3671 in 1..2) {
            l3674@ for (i3674 in listOf(1, 2)) {
                val r3676 = IntArray(3)
                r3676[n(3678).let { if (it == null) throw Boom("x3681"); it + i3671 } % 3] = run { if (c(3683)) return@run i3674; b3665 }
                t(r3676[0] + r3676[1] * 2 + r3676[2] * 3)
            }
            var b3686 = f3(i3671, i3671, a3648)
            t((i3671 + b3665 * 2) % 97)
        }
        val r3695 = IntArray(3)
        r3695["${b3665}-${i3661}".length % 3] = "${i3661}-${p(3701)}".length
        t(r3695[0] + r3695[1] * 2 + r3695[2] * 3)
    }
    val o3702 = box(3702)
    o3702.v = box(3703).put(V(p(3705)).plus2(a3648, p(3707)), listOf(7, p(3710)).last()).v
    o3702.w["${s(3712)}-${listOf(a3648, a3648).last()}".length % 3] += chk(c(3716), p(3717)) { "m3716" }.toLong()
    t(o3702.v); t(o3702.w[0] + o3702.w[1] + o3702.w[2])
    l3718@ for (i3718 in intArrayOf(3, 4)) {
        if (c(3721)) {
            val a3722 = listOf(f3(6, a3648, i3718), n(3728)!!).last()
            l3729@ for (i3729 in 1..3) {
                t((n(3736) ?: i3729))
            }
            if (c(3738)) {
                check(c(3739) || c(3740))
            } else {
                var b3740 = early(i3718) { x3741 -> f2(x3741, p(3743)) }
            }
        } else {
            repeat(3) { i3744 ->
                var b3745 = (n(3747) ?: break@l3718)
                b3745 = (if (c(3752)) V(i3744).plus2(4, p(3756)) else continue@l3718)
            }
        }
        val o3761 = box(3761)
        o3761.v += (n(3763) ?: return a3648)
        o3761.w[chk(c(3767), f3(a3648, p(3770), a3648)) { "m3767" } % 3] += n(3773).let { if (it == null) throw Boom("x3776"); it + p(3778) }.toLong()
        t(o3761.v); t(o3761.w[0] + o3761.w[1] + o3761.w[2])
        try {
            t(box(3781).put(i3718, a3648).v)
            var b3784 = (when (f3(i3718, 7, a3648) % 3) { 0 -> n(3791).let { if (it == null) return i3718; it + p(3795) }; 1 -> run { if (c(3796)) return@run p(3797); 4 }; else -> return a3648 })
        } catch (e: Boom) { t(e.message) }
    }
    return 34
}
val f35: suspend () -> Int = f35@{
    var b3803 = f2(3, p(3806))
    val r3807 = IntArray(3)
    r3807[(if (c(3808)) f3(p(3810), b3803, b3803) else V(p(3814)).plus2(7, b3803)) % 3] = (n(3818) ?: throw Boom("x3821"))
    t(r3807[0] + r3807[1] * 2 + r3807[2] * 3)
    val a3823 = f2(b3803, run { b3803 = listOf(7, b3803).last(); b3803 + 1 })
    val a3828 = (n(3830) ?: return@f35 p(3831))
    35
}
suspend fun f36(): Int {
    if (c(3835)) {
        l3836@ for (i3836 in intArrayOf(3, 4)) {
            t(listOf(p(3842), p(3843)).last())
        }
    } else {
        l3844@ for (i3844 in intArrayOf(3, 4)) {
            if (c(3848)) {
                var b3849 = f2(run { if (c(3851)) return@run i3844; i3844 }, g(i3844, p(3856)))
                val a3857 = (if (c(3858) && early(4) { x3859 -> f2(x3859, p(3861)) } > (n(3862) ?: throw Boom("x3866"))) g(0, s(3868)) else f2(b3849, run { b3849 = b3849; b3849 + 1 }))
            } else {
                require(c(3872) || c(3873)) { t(9); 1 }
            }
            val r3873 = IntArray(3)
            r3873[early(i3844) { x3874 -> f2(x3874, p(3876)) } % 3] = early((try { p(3879) } catch (e: Boom) { t(e.message); p(3880) })) { x3877 -> f2(x3877, run { if (c(3881)) return@run i3844; p(3883) }) }
            t(r3873[0] + r3873[1] * 2 + r3873[2] * 3)
            l3884@ for (i3884 in 0..(when (i3844 % 3) { 0 -> 1; 1 -> 9; else -> continue@l3844 }) % 3) {
                t(s2(g(p(3895).toLong(), i3884).toInt(), V(9).plus2(p(3899), i3884)))
                var b3901 = (if (c(3902) && p(3903) > (sn(3905) ?: continue@l3844)) i3884 else p(3910))
            }
        }
    }
    l3911@ for (i3911 in listOf(1, 2)) {
        var i3916 = 0
        l3916@ while (i3916++ < 2) {
            repeat(2) { i3917 ->
                val a3918 = n(3920).let { if (it == null) continue@l3916; it + i3916 }
            }
            try {
                val r3926 = IntArray(3)
                r3926[(try { 8 } catch (e: Boom) { t(e.message); i3911 }) % 3] = (n(3931) ?: return 5)
                t(r3926[0] + r3926[1] * 2 + r3926[2] * 3)
                val a3935 = n(3937).let { if (it == null) return p(3938); it + i3911 }
            } catch (e: Boom) { t(e.message) }
            val a3943 = (n(3945) ?: break@l3911)
        }
    }
    val a3949 = (if (c(3950)) p(3951) else p(3952))
    var i3953 = 0
    l3953@ while (i3953++ < 3) {
        t((when (p(3956) % 3) { 0 -> p(3957); 1 -> a3949; else -> continue@l3953 }))
    }
    return 36
}
suspend fun f37(): Int {
    l3962@ for (i3962 in intArrayOf(3, 4)) {
        t(f3(p(3968), i3962, 3))
    }
    var b3971 = (n(3973) ?: throw Boom("x3977"))
    try {
        l3980@ for (i3980 in 0..(when (b3971 % 3) { 0 -> 1; 1 -> b3971; else -> return b3971 }) % 3) {
            check(c(3988) || c(3989))
        }
        repeat(2) { i3989 ->
            l3990@ for (i3990 in intArrayOf(3, 4)) {
                var b3995 = f3(0, i3989, p(3999))
                check(c(4000) || c(4001)) { t(9); 1 }
            }
            val r4001 = IntArray(3)
            r4001[V(i3989).plus2(p(4004), i3989) % 3] = V(f3(b3971, b3971++, i3989)).plus2(f2(b3971, run { b3971 = i3989; b3971 + 1 }), early(i3989) { x4011 -> f2(x4011, p(4013)) })
            t(r4001[0] + r4001[1] * 2 + r4001[2] * 3)
            var b4014 = (try { i3989 } catch (e: Boom) { t(e.message); p(4017) })
        }
        l4018@ for (i4018 in 2 downTo 1) {
            l4022@ for (i4022 in 1..3) {
                var b4026 = f3(b3971, b3971++, n(4029).let { if (it == null) continue@l4018; it + i4018 })
            }
            l4034@ for (i4034 in intArrayOf(3, 4)) {
                val a4038 = (if (c(4039)) i4034 else return 5)
                val a4044 = V(box(4046).put(i4034, i4018).v).plus2(g(b3971.toLong(), i4018).toInt(), n(4052)!!)
            }
        }
    } catch (e: Boom) { t(e.message) }
    try {
        l4054@ for (i4054 in 0..g(p(4056), 2) % 3) {
            var i4058 = 0
            l4058@ while (i4058++ < 2) {
                val a4059 = s2(i4058, b3971)
                val a4063 = n(4064)!!
            }
            val r4065 = IntArray(3)
            r4065[sn(4068).let { if (it == null) throw Boom("x4071"); it + p(4072) } % 3] += ((n(4075) ?: throw Boom("x4079")) + early(b3971) { x4080 -> f2(x4080, i4054) } * 2) % 97
            t(r4065[0] + r4065[1] * 2 + r4065[2] * 3)
        }
        l4083@ for (i4083 in intArrayOf(3, 4)) {
            l4086@ for (i4086 in 0..run { if (c(4087)) return@run b3971; 1 } % 3) {
                t(chk(c(4091), i4083) { "m4091" })
                b3971 = ("${b3971}-${i4086}".length + (when (b3971 % 3) { 0 -> i4086; 1 -> i4086; else -> return i4086 }) * 2) % 97
            }
        }
        var i4105 = 0
        l4105@ while (i4105++ < 3) {
            if (c(4106)) {
                require(c(4107) || c(4108))
                var b4108 = (n(4110) ?: chk(c(4111), b3971) { "m4111" })
                var b4113 = intArrayOf((try { i4105 } catch (e: Boom) { t(e.message); i4105 }), f2(b4108, b3971))[g(b3971, 0) % 2]
            } else {
                t(chk(c(4125), Pair(i4105, b3971).second) { "m4125" })
            }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f4053") }
    return 37
}
suspend fun f38(): Int {
    times(3) { i4129 ->
        if (c(4130)) {
            try {
                check(c(4132) || c(4133))
                require(c(4133) || c(4134))
            } catch (e: Boom) { t(e.message) } finally { t("f4131") }
        } else {
            l4134@ for (i4134 in 2 downTo 1) {
                val r4140 = IntArray(3)
                r4140[(5 + 8 * 2) % 97 % 3] += (if (c(4144) && 5 > (n(4146) ?: continue@l4134)) i4129 else i4134)
                t(r4140[0] + r4140[1] * 2 + r4140[2] * 3)
            }
        }
    }
    val a4152 = g(p(4154), 2)
    val r4156 = IntArray(3)
    r4156[(sn(4159) ?: throw Boom("x4162")) % 3] = chk(c(4163), V(p(4165)).plus2(a4152, a4152)) { "m4163" }
    t(r4156[0] + r4156[1] * 2 + r4156[2] * 3)
    var b4168 = box(4169).put(g(p(4171), s(4170)), listOf(a4152, a4152).last()).v
    return 38
}
val f39: suspend () -> Int = f39@{
    times(2) { i4175 ->
        l4176@ for (i4176 in intArrayOf(3, 4)) {
            l4180@ for (i4180 in listOf(1, 2)) {
                val a4186 = V((n(4189) ?: i4175)).plus2((if (c(4191)) i4176 else i4176), f3(i4175, i4180, i4180))
                val r4198 = IntArray(3)
                r4198[listOf(f2(i4176, i4175), (when (i4175 % 3) { 0 -> i4180; 1 -> 6; else -> break@l4176 })).last() % 3] += Pair(box(4211).put(i4175, i4176).v, n(4214)!!).second
                t(r4198[0] + r4198[1] * 2 + r4198[2] * 3)
                val r4215 = IntArray(3)
                r4215[g((n(4218) ?: return@f39 i4175).toLong(), Pair(p(4223), i4180).second).toInt() % 3] += ((if (c(4226)) 5 else i4180) + n(4229)!! * 2) % 97
                t(r4215[0] + r4215[1] * 2 + r4215[2] * 3)
            }
        }
    }
    val a4230 = "${9}-${3}".length
    if (c(4234)) {
        intArrayOf(4, 5).forEach { i4235 ->
            var b4236 = chk(c(4237), a4230) { "m4237" }
            l4239@ for (i4239 in listOf(1, 2)) {
                val a4243 = "${a4230}-${p(4246)}".length
            }
            val o4247 = box(4247)
            o4247.v += (n(4249) ?: i4235)
            o4247.w[n(4251)!! % 3] += (if (c(4252) && b4236 > (n(4254) ?: throw Boom("x4257"))) b4236 else i4235).toLong()
            t(o4247.v); t(o4247.w[0] + o4247.w[1] + o4247.w[2])
        }
        val a4260 = s(4261)
    } else {
        val a4262 = "${p(4264)}-${p(4265)}".length
    }
    val r4266 = IntArray(3)
    r4266[(try { 8 } catch (e: Boom) { t(e.message); p(4269) }) % 3] += early(2) { x4270 -> f2(x4270, p(4272)) }
    t(r4266[0] + r4266[1] * 2 + r4266[2] * 3)
    39
}
suspend fun f40(): Int {
    intArrayOf(4, 5).forEach { i4273 ->
        val o4274 = box(4274)
        o4274.v = "${p(4276)}-${6}".length
        o4274.w[(n(4279) ?: (n(4281) ?: 4)) % 3] += Pair(i4273, 5).second.toLong()
        t(o4274.v); t(o4274.w[0] + o4274.w[1] + o4274.w[2])
        l4286@ for (i4286 in 0..early(i4273) { x4287 -> f2(x4287, i4273) } % 3) {
            l4290@ for (i4290 in 2 downTo 1) {
                val r4296 = IntArray(3)
                r4296[chk(c(4297), 1) { "m4297" } % 3] = (n(4300) ?: continue@l4286)
                t(r4296[0] + r4296[1] * 2 + r4296[2] * 3)
                val a4304 = (if (c(4305)) 9 else p(4307))
                val a4308 = "${g(8.toLong(), a4304).toInt()}-${V(4).plus2(6, p(4316))}".length
            }
        }
        intArrayOf(4, 5).forEach { i4317 ->
            t((when (p(4320) % 3) { 0 -> p(4321); 1 -> i4273; else -> return p(4323) }))
        }
    }
    t(n(4327)!!)
    l4328@ for (i4328 in listOf(1, 2)) {
        val a4338 = s(4339)
    }
    if (c(4340)) {
        val a4341 = (sn(4344) ?: return p(4348))
    } else {
        val r4349 = IntArray(3)
        r4349[(if (c(4350) && s(4351) > (n(4352) ?: return 5)) early(p(4359)) { x4358 -> f2(x4358, p(4360)) } else box(4361).sput(0).v) % 3] = (g(7.toLong(), 1).toInt() + (sn(4369) ?: return 6) * 2) % 97
        t(r4349[0] + r4349[1] * 2 + r4349[2] * 3)
    }
    return 40
}
suspend fun f41(): Int {
    t(intArrayOf(p(4375), p(4376))[0 % 2])
    l4378@ for (i4378 in listOf(1, 2)) {
        l4382@ for (i4382 in 1..2) {
            var i4389 = 0
            l4389@ while (i4389++ < 3) {
                var b4390 = g(3.toLong(), p(4393)).toInt()
                b4390 = g((i4382 + i4382 * 2) % 97.toLong(), n(4400).let { if (it == null) return i4382; it + i4382 }).toInt()
            }
        }
    }
    var b4405 = chk(c(4406), (6 + p(4409) * 2) % 97) { "m4406" }
    l4410@ for (i4410 in 0..(n(4412) ?: return b4405) % 3) {
        l4416@ for (i4416 in intArrayOf(3, 4)) {
            intArrayOf(4, 5).forEach { i4421 ->
                val o4422 = box(4422)
                o4422.v = (when (box(4424).put(2, b4405).v % 3) { 0 -> (n(4428) ?: break@l4416); 1 -> intArrayOf(i4410, p(4434))[p(4435) % 2]; else -> return i4416 })
                o4422.w[listOf(b4405, i4416).last() % 3] += f3(b4405, b4405++, V(b4405).plus2(i4410, 0)).toLong()
                t(o4422.v); t(o4422.w[0] + o4422.w[1] + o4422.w[2])
                val a4448 = (i4416 + i4410 * 2) % 97
                b4405 += (try { b4405 } catch (e: Boom) { t(e.message); 2 })
            }
            val o4456 = box(4456)
            o4456.v += f2(p(4458), b4405)
            o4456.w[f2(i4410, 8) % 3] += (7 + i4416 * 2) % 97.toLong()
            t(o4456.v); t(o4456.w[0] + o4456.w[1] + o4456.w[2])
            val a4466 = n(4467)!!
        }
        require(c(4468) || c(4469))
        l4469@ for (i4469 in listOf(1, 2)) {
            var b4473 = (if (c(4474) && (n(4476) ?: break@l4410) > (n(4480) ?: break@l4410)) (n(4486) ?: return i4469) else "${i4469}-${i4410}".length)
            require(c(4493) || c(4494))
            l4494@ for (i4494 in 0..box(4495).put(i4469, 3).v % 3) {
                val a4498 = intArrayOf((n(4501) ?: b4473), (n(4504) ?: throw Boom("x4507")))[chk(c(4508), b4405) { "m4508" } % 2]
            }
        }
    }
    pause()
    return 41
}
suspend fun f42(): Int {
    val a4510 = intArrayOf(p(4512), p(4513))[7 % 2]
    val a4515 = g(s(4517), s(4516))
    intArrayOf(4, 5).forEach { i4518 ->
        var i4519 = 0
        l4519@ while (i4519++ < 3) {
            val r4520 = IntArray(3)
            r4520[listOf(g(i4518.toLong(), i4518).toInt(), n(4525)!!).last() % 3] = (if (c(4526)) i4519 else i4519)
            t(r4520[0] + r4520[1] * 2 + r4520[2] * 3)
        }
        try {
            val a4530 = g(Pair(7, p(4534)).second.toLong(), run { if (c(4535)) return@run a4510; a4510 }).toInt()
            if (c(4538)) {
                check(c(4539) || c(4540))
                check(c(4540) || c(4541))
            } else {
                check(c(4541) || c(4542))
            }
        } catch (e: Boom) { t(e.message) }
        intArrayOf(4, 5).forEach { i4542 ->
            val o4543 = box(4543)
            o4543.v = (if (c(4544)) i4542 else a4510)
            o4543.w[chk(c(4547), a4510) { "m4547" } % 3] += listOf((if (c(4550) && i4542 > (n(4552) ?: return p(4554))) a4510 else p(4557)), (if (c(4558) && i4542 > (n(4560) ?: return i4542)) i4542 else a4510)).last().toLong()
            t(o4543.v); t(o4543.w[0] + o4543.w[1] + o4543.w[2])
            val r4566 = IntArray(3)
            r4566[f3(a4515, i4518, a4510) % 3] += (if (c(4571)) p(4572) else 8)
            t(r4566[0] + r4566[1] * 2 + r4566[2] * 3)
            l4574@ for (i4574 in 0 until 2) {
                val a4579 = (n(4581) ?: p(4582))
                val a4583 = box(4584).put(g(i4542.toLong(), i4574).toInt(), listOf(1, i4518).last()).v
                t(g(g(i4574.toLong(), p(4595)).toInt(), n(4596)!!))
            }
        }
    }
    if (c(4597)) {
        try {
            val o4599 = box(4599)
            o4599.v = g(p(4601), s(4600))
            o4599.w["${box(4603).put(a4515, p(4605)).v}-${f3(1, a4510, a4515)}".length % 3] += V(s2(a4510, a4515)).plus2(f3(1, a4510, a4515), f3(8, a4515, a4510)).toLong()
            t(o4599.v); t(o4599.w[0] + o4599.w[1] + o4599.w[2])
        } catch (e: Boom) { t(e.message) }
    } else {
        l4622@ for (i4622 in 1..2) {
            val o4626 = box(4626)
            o4626.v = run { if (c(4627)) return@run a4515; 0 }
            o4626.w[box(4630).put("${a4515}-${a4510}".length, s2(a4510, a4510)).v % 3] += g(intArrayOf(a4510, p(4640))[a4515 % 2], s(4637)).toLong()
            t(o4626.v); t(o4626.w[0] + o4626.w[1] + o4626.w[2])
            if (c(4642)) {
                val r4643 = IntArray(3)
                r4643[g(intArrayOf(i4622, p(4647))[6 % 2], s(4644)) % 3] = s(4649)
                t(r4643[0] + r4643[1] * 2 + r4643[2] * 3)
            } else {
                val a4650 = Pair((if (c(4652)) 8 else a4510), V(a4510).plus2(p(4657), i4622)).second
            }
        }
    }
    return 42
}
val f43: suspend () -> Int = f43@{
    if (c(4659)) {
        t((try { intArrayOf(8, p(4664))[p(4665) % 2] } catch (e: Boom) { t(e.message); (if (c(4666) && 2 > (n(4668) ?: return@f43 1)) 1 else 6) }))
    } else {
        intArrayOf(4, 5).forEach { i4674 ->
            if (c(4675)) {
                require(c(4676) || c(4677))
            } else {
                var b4677 = Pair((if (c(4679)) 9 else p(4681)), intArrayOf(p(4683), p(4684))[5 % 2]).second
            }
            if (c(4686)) {
                t(g(s(4689).toLong(), g(p(4691).toLong(), 0).toInt()).toInt())
            } else {
                t((when ((p(4696) + i4674 * 2) % 97 % 3) { 0 -> s(4698); 1 -> early(3) { x4699 -> f2(x4699, 0) }; else -> return@f43 i4674 }))
            }
        }
    }
    val o4706 = box(4706)
    o4706.v = f2(p(4708), 8)
    o4706.w[n(4711).let { if (it == null) throw Boom("x4715"); it + p(4717) } % 3] += (n(4719) ?: (p(4722) + p(4723) * 2) % 97).toLong()
    t(o4706.v); t(o4706.w[0] + o4706.w[1] + o4706.w[2])
    var b4724 = box(4725).sput(2).v
    var i4727 = 0
    l4727@ while (i4727++ < 2) {
        b4724 += box(4729).put((if (c(4730) && p(4731) > (n(4732) ?: throw Boom("x4736"))) i4727 else i4727), (if (c(4739)) 4 else break@l4727)).v
    }
    43
}
suspend fun f44(): Int {
    t(Pair(f2(0, 5), f3(p(4750), 5, p(4752))).second)
    val o4753 = box(4753)
    o4753.v += n(4755).let { if (it == null) throw Boom("x4759"); it + p(4760) }
    o4753.w[n(4761)!! % 3] += (if (c(4762) && (if (c(4763) && 4 > (sn(4766) ?: return 1)) p(4770) else p(4771)) > (n(4772) ?: return p(4777))) (if (c(4778)) 0 else p(4780)) else (3 + p(4783) * 2) % 97).toLong()
    t(o4753.v); t(o4753.w[0] + o4753.w[1] + o4753.w[2])
    val o4784 = box(4784)
    o4784.v = (if (c(4785)) (n(4787) ?: 2) else return p(4791))
    o4784.w[(if (c(4794)) 2 else return 5) % 3] += (if (c(4799)) (if (c(4800)) p(4801) else return p(4802)) else return 2).toLong()
    t(o4784.v); t(o4784.w[0] + o4784.w[1] + o4784.w[2])
    require(c(4809) || c(4810))
    return 44
}
suspend fun f45(): Int {
    l4810@ for (i4810 in listOf(1, 2)) {
        var b4814 = n(4815)!!
        t(listOf((0 + b4814 * 2) % 97, "${p(4822)}-${6}".length).last())
    }
    val a4824 = intArrayOf(s2(p(4827), p(4828)), box(4829).sput(1).v)[intArrayOf(p(4832), p(4833))[5 % 2] % 2]
    val r4835 = IntArray(3)
    r4835[s(4836) % 3] = (if (c(4837)) 5 else 3)
    t(r4835[0] + r4835[1] * 2 + r4835[2] * 3)
    l4840@ for (i4840 in 1..2) {
        var b4845 = s2((when (p(4848) % 3) { 0 -> 0; 1 -> a4824; else -> return p(4852) }), f2(i4840, a4824))
    }
    return 45
}
suspend fun f46(): Int {
    t(f3((try { p(4860) } catch (e: Boom) { t(e.message); 4 }), V(1).plus2(3, p(4865)), (if (c(4866) && 9 > (n(4868) ?: return 7)) p(4873) else 5)))
    var b4875 = Pair(7, 0).second
    require(c(4879) || c(4880))
    val o4880 = box(4880)
    o4880.v += (if (c(4881)) Pair(b4875, 8).second else (if (c(4885) && 2 > (n(4887) ?: throw Boom("x4891"))) b4875 else p(4893)))
    o4880.w[V(p(4895)).plus2(b4875, b4875) % 3] += (if (c(4898)) p(4899) else 5).toLong()
    t(o4880.v); t(o4880.w[0] + o4880.w[1] + o4880.w[2])
    return 46
}
val f47: suspend () -> Int = f47@{
    try {
        val r4902 = IntArray(3)
        r4902[f2(p(4904), p(4905)) % 3] += ((6 + 1 * 2) % 97 + g(p(4911), 3) * 2) % 97
        t(r4902[0] + r4902[1] * 2 + r4902[2] * 3)
    } catch (e: Boom) { t(e.message) }
    try {
        try {
            val o4915 = box(4915)
            o4915.v = (n(4917) ?: return@f47 p(4918))
            o4915.w[V(8).plus2(p(4924), p(4925)) % 3] += (n(4927) ?: 5).toLong()
            t(o4915.v); t(o4915.w[0] + o4915.w[1] + o4915.w[2])
        } catch (e: Boom) { t(e.message) } finally { t("f4914") }
    } catch (e: Boom) { t(e.message) }
    l4929@ for (i4929 in 0 until 2) {
        if (c(4934)) {
            val o4935 = box(4935)
            o4935.v = run { if (c(4936)) return@run 6; 7 }
            o4935.w[run { if (c(4939)) return@run intArrayOf(p(4941), p(4942))[p(4943) % 2]; (if (c(4944)) p(4945) else 2) } % 3] += g(run { if (c(4948)) return@run 6; i4929 }.toLong(), "${7}-${8}".length).toInt().toLong()
            t(o4935.v); t(o4935.w[0] + o4935.w[1] + o4935.w[2])
            try {
                var b4955 = (if (c(4956)) "${i4929}-${p(4959)}".length else V(9).plus2(i4929, p(4963)))
                val o4964 = box(4964)
                o4964.v += run { if (c(4965)) return@run f2(b4955, i4929); chk(c(4969), 7) { "m4969" } }
                o4964.w["${V(8).plus2(9, i4929)}-${n(4977).let { if (it == null) return@f47 i4929; it + 5 }}".length % 3] += (intArrayOf(b4955, b4955)[p(4986) % 2] + (i4929 + p(4989) * 2) % 97 * 2) % 97.toLong()
                t(o4964.v); t(o4964.w[0] + o4964.w[1] + o4964.w[2])
            } catch (e: Boom) { t(e.message) } finally { t("f4954") }
            t(n(4992).let { if (it == null) break@l4929; it + p(4997) })
        } else {
            require(c(4998) || c(4999))
        }
        val o4999 = box(4999)
        o4999.v = listOf(9, i4929).last()
        o4999.w[early((if (c(5004) && p(5005) > (n(5006) ?: return@f47 p(5007))) p(5010) else i4929)) { x5003 -> f2(x5003, f2(p(5013), 0)) } % 3] += g(run { if (c(5016)) return@run 1; i4929 }, f2(i4929, 9)).toLong()
        t(o4999.v); t(o4999.w[0] + o4999.w[1] + o4999.w[2])
        l5022@ for (i5022 in 0..g(p(5024), 5) % 3) {
            t(n(5027)!!)
            try {
                val r5029 = IntArray(3)
                r5029[(n(5031) ?: return@f47 p(5035)) % 3] = f2(V(i4929).plus2(i5022, i4929), (n(5042) ?: throw Boom("x5045")))
                t(r5029[0] + r5029[1] * 2 + r5029[2] * 3)
                var b5046 = V(f3(i5022, p(5050), i5022)).plus2(g(4.toLong(), p(5054)).toInt(), g(6, i4929))
            } catch (e: Boom) { t(e.message) }
        }
    }
    l5058@ for (i5058 in 0 until 3) {
        check(c(5060) || c(5061)) { t(9); 1 }
    }
    47
}
suspend fun f48(): Int {
    l5061@ for (i5061 in listOf(1, 2)) {
        l5066@ for (i5066 in listOf(1, 2)) {
            t(intArrayOf((try { i5066 } catch (e: Boom) { t(e.message); i5061 }), f2(p(5076), i5061))[(n(5079) ?: i5066) % 2])
            var b5081 = listOf((if (c(5083)) i5061 else i5061), g(i5066, i5066)).last()
            l5089@ for (i5089 in intArrayOf(3, 4)) {
                var b5095 = f2(i5089, b5081)
            }
        }
        if (c(5099)) {
            repeat(2) { i5100 ->
                val a5101 = run { if (c(5102)) return@run f2(5, i5100); (if (c(5106)) 3 else 5) }
                val r5109 = IntArray(3)
                r5109[g(7.toLong(), i5100).toInt() % 3] = n(5114).let { if (it == null) throw Boom("x5117"); it + a5101 }
                t(r5109[0] + r5109[1] * 2 + r5109[2] * 3)
                val o5119 = box(5119)
                o5119.v = f2(V(i5100).plus2(p(5123), i5061), listOf(i5061, p(5127)).last())
                o5119.w[(if (c(5128)) intArrayOf(a5101, i5061)[p(5132) % 2] else listOf(7, p(5135)).last()) % 3] += g(i5100, a5101).toLong()
                t(o5119.v); t(o5119.w[0] + o5119.w[1] + o5119.w[2])
            }
            t(chk(c(5140), (try { p(5142) } catch (e: Boom) { t(e.message); i5061 })) { "m5140" })
        } else {
            val r5144 = IntArray(3)
            r5144[(if (c(5145)) box(5146).put(p(5147), i5061).v else intArrayOf(8, i5061)[7 % 2]) % 3] += (n(5154) ?: p(5155))
            t(r5144[0] + r5144[1] * 2 + r5144[2] * 3)
        }
    }
    if (c(5156)) {
        var b5157 = g((if (c(5159)) p(5160) else return 8), s(5158))
    } else {
        val a5164 = (n(5166) ?: return p(5168))
    }
    l5172@ for (i5172 in listOf(1, 2)) {
        require(c(5179) || c(5180)) { t(9); 1 }
    }
    val o5180 = box(5180)
    o5180.v = s2(s2(p(5183), 8), intArrayOf(9, 5)[0 % 2])
    o5180.w[box(5189).put(p(5190), 4).v % 3] += "${box(5193).put(p(5194), p(5195)).v}-${intArrayOf(3, 0)[6 % 2]}".length.toLong()
    t(o5180.v); t(o5180.w[0] + o5180.w[1] + o5180.w[2])
    return 48
}
suspend fun f49(): Int {
    intArrayOf(4, 5).forEach { i5200 ->
        intArrayOf(4, 5).forEach { i5201 ->
            l5202@ for (i5202 in listOf(1, 2)) {
                var b5206 = (if (c(5207) && i5202 > (n(5209) ?: break@l5202)) 7 else i5201)
                check(c(5215) || c(5216))
            }
            var b5216 = box(5217).put(chk(c(5218), 2) { "m5218" }, listOf(5, p(5222)).last()).v
        }
        val a5223 = n(5224)!!
        val r5225 = IntArray(3)
        r5225[early(3) { x5226 -> f2(x5226, p(5228)) } % 3] += (n(5230) ?: return a5223)
        t(r5225[0] + r5225[1] * 2 + r5225[2] * 3)
    }
    val r5235 = IntArray(3)
    r5235[n(5237).let { if (it == null) return p(5242); it + p(5243) } % 3] += listOf(s(5245), (when (3 % 3) { 0 -> p(5248); 1 -> 5; else -> throw Boom("x5252") })).last()
    t(r5235[0] + r5235[1] * 2 + r5235[2] * 3)
    var b5253 = s2(4, p(5256))
    val o5257 = box(5257)
    o5257.v = V(1).plus2(6, 1)
    o5257.w[(n(5263) ?: (n(5266) ?: b5253)) % 3] += box(5269).sput(3).v.toLong()
    t(o5257.v); t(o5257.w[0] + o5257.w[1] + o5257.w[2])
    return 49
}
suspend fun f50(): Int {
    if (c(5271)) {
        l5272@ for (i5272 in 0..box(5273).put(p(5274), 1).v % 3) {
            val r5276 = IntArray(3)
            r5276[g(i5272, s(5277)) % 3] += (if (c(5279)) listOf(p(5281), i5272).last() else (try { p(5284) } catch (e: Boom) { t(e.message); p(5285) }))
            t(r5276[0] + r5276[1] * 2 + r5276[2] * 3)
        }
        var b5286 = intArrayOf(box(5288).sput(p(5289)).v, n(5291).let { if (it == null) return p(5294); it + 2 })[V(9).plus2(3, 6) % 2]
        l5301@ for (i5301 in listOf(1, 2)) {
            val a5305 = n(5306)!!
            if (c(5307)) {
                val a5308 = (if (c(5309) && (n(5311) ?: return 7) > (n(5316) ?: break@l5301)) f2(p(5323), 8) else s(5325))
                t((when (n(5329).let { if (it == null) return a5305; it + a5308 } % 3) { 0 -> f3(p(5336), p(5337), 6); 1 -> f2(a5308, 3); else -> break@l5301 }))
            } else {
                t((sn(5349) ?: f2(b5286, run { b5286 = i5301; b5286 + 1 })))
            }
        }
    } else {
        val a5352 = early((when (p(5355) % 3) { 0 -> 3; 1 -> p(5357); else -> return 1 })) { x5353 -> f2(x5353, f2(8, 3)) }
    }
    if (c(5364)) {
        intArrayOf(4, 5).forEach { i5365 ->
            val r5366 = IntArray(3)
            r5366[Pair(g(8.toLong(), i5365).toInt(), (i5365 + i5365 * 2) % 97).second % 3] = early(listOf(i5365, p(5377)).last()) { x5374 -> f2(x5374, (n(5379) ?: return p(5381))) }
            t(r5366[0] + r5366[1] * 2 + r5366[2] * 3)
            try {
                t((n(5386) ?: return p(5387)))
            } catch (e: Boom) { t(e.message) } finally { t("f5383") }
        }
        t(chk(c(5392), chk(c(5393), p(5394)) { "m5393" }) { "m5392" })
        var i5395 = 0
        l5395@ while (i5395++ < 2) {
            val a5396 = n(5397)!!
        }
    } else {
        t(f2(p(5400), p(5401)))
    }
    try {
        t("${p(5405)}-${7}".length)
        t(g(p(5409).toLong(), p(5410)).toInt())
        val o5411 = box(5411)
        o5411.v = g(9, 2)
        o5411.w[(try { "${p(5417)}-${p(5418)}".length } catch (e: Boom) { t(e.message); intArrayOf(p(5420), p(5421))[p(5422) % 2] }) % 3] += (try { (try { 3 } catch (e: Boom) { t(e.message); p(5426) }) } catch (e: Boom) { t(e.message); intArrayOf(2, 2)[0 % 2] }).toLong()
        t(o5411.v); t(o5411.w[0] + o5411.w[1] + o5411.w[2])
    } catch (e: Boom) { t(e.message) }
    val a5431 = g(9, s(5432))
    return 50
}
val f51: suspend () -> Int = f51@{
    l5434@ for (i5434 in 0..chk(c(5435), p(5436)) { "m5435" } % 3) {
        t(Pair(Pair(p(5440), 1).second, run { if (c(5442)) return@run i5434; i5434 }).second)
        l5445@ for (i5445 in 0..run { if (c(5446)) return@run i5434; p(5448) } % 3) {
            l5449@ for (i5449 in intArrayOf(3, 4)) {
                val o5453 = box(5453)
                o5453.v = (if (c(5454)) i5445 else p(5456))
                o5453.w[chk(c(5457), p(5458)) { "m5457" } % 3] += box(5459).put(1, i5449).v.toLong()
                t(o5453.v); t(o5453.w[0] + o5453.w[1] + o5453.w[2])
                t(n(5463)!!)
                val r5464 = IntArray(3)
                r5464[(try { g(i5445.toLong(), p(5468)).toInt() } catch (e: Boom) { t(e.message); (n(5470) ?: throw Boom("x5473")) }) % 3] += (if (c(5474) && Pair(0, i5449).second > (n(5478) ?: continue@l5449)) (if (c(5483)) 5 else throw Boom("x5487")) else g(i5434.toLong(), i5449).toInt())
                t(r5464[0] + r5464[1] * 2 + r5464[2] * 3)
            }
        }
        try {
            var b5492 = run { if (c(5493)) return@run intArrayOf(p(5495), p(5496))[6 % 2]; chk(c(5498), i5434) { "m5498" } }
            l5500@ for (i5500 in intArrayOf(3, 4)) {
                val o5504 = box(5504)
                o5504.v += early(i5500) { x5505 -> f2(x5505, b5492) }
                o5504.w[f2(g(p(5510).toLong(), i5500).toInt(), chk(c(5512), p(5513)) { "m5512" }) % 3] += intArrayOf(n(5515)!!, (n(5517) ?: return@f51 b5492))[listOf(b5492, 2).last() % 2].toLong()
                t(o5504.v); t(o5504.w[0] + o5504.w[1] + o5504.w[2])
                val a5524 = (when (i5500 % 3) { 0 -> p(5527); 1 -> b5492; else -> return@f51 0 })
                val a5532 = chk(c(5533), 9) { "m5533" }
            }
        } catch (e: Boom) { t(e.message) }
    }
    l5535@ for (i5535 in 1..2) {
        val r5538 = IntArray(3)
        r5538[box(5539).put((when (5 % 3) { 0 -> p(5542); 1 -> p(5543); else -> break@l5535 }), early(i5535) { x5547 -> f2(x5547, 4) }).v % 3] += (n(5551) ?: return@f51 7)
        t(r5538[0] + r5538[1] * 2 + r5538[2] * 3)
        check(c(5556) || c(5557)) { t(9); 1 }
        l5557@ for (i5557 in 3 downTo 1) {
            t(f3(p(5563), i5557, p(5565)))
        }
    }
    intArrayOf(4, 5).forEach { i5566 ->
        val o5567 = box(5567)
        o5567.v = (n(5569) ?: throw Boom("x5572"))
        o5567.w[V((n(5576) ?: return@f51 i5566)).plus2("${p(5581)}-${3}".length, n(5583)!!) % 3] += (n(5585) ?: throw Boom("x5588")).toLong()
        t(o5567.v); t(o5567.w[0] + o5567.w[1] + o5567.w[2])
        l5590@ for (i5590 in 3 downTo 1) {
            if (c(5596)) {
                check(c(5597) || c(5598))
            } else {
                val a5598 = (i5566 + 1 * 2) % 97
            }
        }
    }
    t((if (c(5603)) 9 else 2))
    51
}
suspend fun f52(): Int {
    val a5606 = (when (4 % 3) { 0 -> p(5609); 1 -> 5; else -> return 2 })
    val a5614 = box(5615).put(g(8, p(5618)), f2(p(5620), a5606)).v
    l5622@ for (i5622 in 0 until 3) {
        t(box(5627).put(i5622, 0).v)
        try {
            l5631@ for (i5631 in 2 downTo 1) {
                val a5639 = (n(5641) ?: a5606)
                val o5643 = box(5643)
                o5643.v += (when (a5639 % 3) { 0 -> p(5646); 1 -> 5; else -> return a5639 })
                o5643.w[intArrayOf(p(5652), a5614)[p(5654) % 2] % 3] += (if (c(5655)) a5639 else a5639).toLong()
                t(o5643.v); t(o5643.w[0] + o5643.w[1] + o5643.w[2])
            }
            if (c(5658)) {
                require(c(5659) || c(5660)) { t(9); 1 }
            } else {
                val a5660 = run { if (c(5661)) return@run 5; a5614 }
            }
        } catch (e: Boom) { t(e.message) } finally { t("f5630") }
        l5664@ for (i5664 in 0..g(p(5666), i5622) % 3) {
            val r5668 = IntArray(3)
            r5668[n(5670).let { if (it == null) continue@l5664; it + i5622 } % 3] += n(5678).let { if (it == null) return a5606; it + a5614 }
            t(r5668[0] + r5668[1] * 2 + r5668[2] * 3)
            val a5684 = (n(5686) ?: 3)
            val a5689 = listOf(0, p(5692)).last()
        }
    }
    t((when ((if (c(5695)) 4 else a5606) % 3) { 0 -> (try { p(5699) } catch (e: Boom) { t(e.message); 8 }); 1 -> V(p(5702)).plus2(0, p(5704)); else -> throw Boom("x5707") }))
    return 52
}
suspend fun f53(): Int {
    try {
        val a5710 = (p(5712) + p(5713) * 2) % 97
        if (c(5714)) {
            repeat(3) { i5715 ->
                val a5716 = chk(c(5717), listOf(8, i5715).last()) { "m5717" }
            }
            l5721@ for (i5721 in 1..2) {
                val a5727 = (n(5729) ?: break@l5721)
                require(c(5734) || c(5735))
                t(listOf(i5721, 8).last())
            }
        } else {
            times(3) { i5739 ->
                val a5740 = (n(5742) ?: return p(5746))
                require(c(5747) || c(5748)) { t(9); 1 }
            }
        }
    } catch (e: Boom) { t(e.message) }
    try {
        try {
            l5750@ for (i5750 in listOf(1, 2)) {
                t((if (c(5756)) p(5757) else return i5750))
            }
        } catch (e: Boom) { t(e.message) }
        var i5761 = 0
        l5761@ while (i5761++ < 3) {
            l5762@ for (i5762 in 0..(i5761 + 3 * 2) % 97 % 3) {
                val a5766 = Pair(n(5769).let { if (it == null) return i5761; it + p(5773) }, g(4.toLong(), p(5776)).toInt()).second
                var b5777 = (n(5779) ?: i5762)
                t(f3(run { if (c(5783)) return@run b5777; i5762 }, f2(b5777, 0), listOf(i5761, i5762).last()))
            }
            if (c(5792)) {
                val r5793 = IntArray(3)
                r5793[intArrayOf(n(5796).let { if (it == null) return i5761; it + p(5800) }, (n(5802) ?: return p(5804)))[run { if (c(5806)) return@run p(5807); i5761 } % 2] % 3] += n(5809)!!
                t(r5793[0] + r5793[1] * 2 + r5793[2] * 3)
            } else {
                t(f3(7, p(5813), i5761))
            }
            l5815@ for (i5815 in 2 downTo 1) {
                val a5821 = (if (c(5822) && run { if (c(5823)) return@run 4; p(5825) } > (n(5826) ?: throw Boom("x5829"))) n(5831)!! else (if (c(5832)) p(5833) else throw Boom("x5836")))
                var b5837 = run { if (c(5838)) return@run V(i5815).plus2(a5821, a5821); chk(c(5843), i5815) { "m5843" } }
            }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f5748") }
    l5845@ for (i5845 in 2 downTo 1) {
        if (c(5849)) {
            if (c(5850)) {
                val o5851 = box(5851)
                o5851.v += V(p(5853)).plus2(p(5854), p(5855))
                o5851.w[n(5856)!! % 3] += V(p(5858)).plus2(1, p(5860)).toLong()
                t(o5851.v); t(o5851.w[0] + o5851.w[1] + o5851.w[2])
                require(c(5861) || c(5862))
            } else {
                t((n(5864) ?: g(p(5866), i5845)))
            }
        } else {
            t((n(5870) ?: return 9))
        }
        times(2) { i5875 ->
            l5876@ for (i5876 in 1..3) {
                var b5880 = "${i5845}-${9}".length
                b5880 = n(5885)!!
            }
        }
        intArrayOf(4, 5).forEach { i5886 ->
            val o5887 = box(5887)
            o5887.v = intArrayOf(box(5889).put(5, p(5891)).v, n(5892)!!)[g(i5845, i5845) % 2]
            o5887.w[chk(c(5896), 7) { "m5896" } % 3] += intArrayOf(p(5899), 0)[5 % 2].toLong()
            t(o5887.v); t(o5887.w[0] + o5887.w[1] + o5887.w[2])
            if (c(5902)) {
                t(chk(c(5904), i5845) { "m5904" })
                require(c(5906) || c(5907))
            } else {
                var b5907 = f3((if (c(5909)) 9 else p(5911)), (when (i5845 % 3) { 0 -> i5845; 1 -> i5845; else -> break@l5845 }), (n(5920) ?: i5845))
            }
            l5922@ for (i5922 in 0 until 3) {
                val a5930 = ((when (i5886 % 3) { 0 -> i5886; 1 -> 0; else -> throw Boom("x5938") }) + "${p(5940)}-${p(5941)}".length * 2) % 97
            }
        }
    }
    val a5942 = n(5944).let { if (it == null) return 4; it + p(5949) }
    pause()
    return 53
}
suspend fun f54(): Int {
    var b5950 = s2(3, p(5953))
    val o5954 = box(5954)
    o5954.v = (chk(c(5956), 9) { "m5956" } + g(b5950.toLong(), p(5960)).toInt() * 2) % 97
    o5954.w[f3(b5950, b5950++, 6) % 3] += f3(b5950, b5950++, p(5964)).toLong()
    t(o5954.v); t(o5954.w[0] + o5954.w[1] + o5954.w[2])
    intArrayOf(4, 5).forEach { i5965 ->
        var i5966 = 0
        l5966@ while (i5966++ < 2) {
            var b5967 = run { if (c(5968)) return@run (if (c(5969)) i5965 else b5950); run { if (c(5972)) return@run p(5973); b5950 } }
            t(intArrayOf(i5966, i5966)[b5967 % 2])
        }
    }
    val a5980 = f3((when (p(5983) % 3) { 0 -> b5950; 1 -> 6; else -> return b5950 }), f2(p(5990), p(5991)), g(b5950, 3))
    return 54
}
val f55: suspend () -> Int = f55@{
    val a5995 = s(5996)
    require(c(5997) || c(5998)) { t(9); 1 }
    val a5998 = intArrayOf(p(6000), p(6001))[p(6002) % 2]
    var b6003 = s2(a5995, p(6006))
    55
}
suspend fun f56(): Int {
    l6007@ for (i6007 in intArrayOf(3, 4)) {
        val a6011 = "${4}-${1}".length
        if (c(6015)) {
            if (c(6016)) {
                var b6017 = listOf(V(a6011).plus2(p(6021), a6011), n(6024).let { if (it == null) return 1; it + p(6028) }).last()
            } else {
                t(f2(i6007, i6007))
            }
            val r6033 = IntArray(3)
            r6033[n(6035).let { if (it == null) return p(6037); it + i6007 } % 3] += (when (p(6041) % 3) { 0 -> 4; 1 -> p(6043); else -> break@l6007 })
            t(r6033[0] + r6033[1] * 2 + r6033[2] * 3)
        } else {
            t(Pair(6, a6011).second)
        }
    }
    require(c(6051) || c(6052))
    val o6052 = box(6052)
    o6052.v += (if (c(6053)) g(p(6055).toLong(), p(6056)).toInt() else "${4}-${4}".length)
    o6052.w[Pair(f3(0, 3, p(6064)), run { if (c(6065)) return@run 8; p(6067) }).second % 3] += "${V(p(6070)).plus2(p(6071), p(6072))}-${"${0}-${p(6075)}".length}".length.toLong()
    t(o6052.v); t(o6052.w[0] + o6052.w[1] + o6052.w[2])
    l6076@ for (i6076 in intArrayOf(3, 4)) {
        times(2) { i6084 ->
            try {
                var b6086 = Pair(p(6088), p(6089)).second
            } catch (e: Boom) { t(e.message) } finally { t("f6085") }
            val a6090 = n(6091)!!
            val r6092 = IntArray(3)
            r6092[box(6093).put(g(5.toLong(), 1).toInt(), (if (c(6097)) i6084 else continue@l6076)).v % 3] = (n(6103) ?: p(6104))
            t(r6092[0] + r6092[1] * 2 + r6092[2] * 3)
        }
        var b6105 = g(n(6107)!!, (if (c(6108) && i6076 > (n(6110) ?: break@l6076)) i6076 else i6076))
        val r6116 = IntArray(3)
        r6116[(try { g(2.toLong(), p(6120)).toInt() } catch (e: Boom) { t(e.message); listOf(b6105, p(6123)).last() }) % 3] = n(6124)!!
        t(r6116[0] + r6116[1] * 2 + r6116[2] * 3)
    }
    return 56
}
suspend fun f57(): Int {
    try {
        l6126@ for (i6126 in 0..chk(c(6127), p(6128)) { "m6127" } % 3) {
            check(c(6129) || c(6130))
        }
    } catch (e: Boom) { t(e.message) }
    var b6130 = (box(6132).put(p(6133), 9).v + (n(6136) ?: 2) * 2) % 97
    t(f2(b6130, run { b6130 = (try { b6130 } catch (e: Boom) { t(e.message); b6130 }); b6130 + 1 }))
    if (c(6144)) {
        var b6145 = f2((sn(6149) ?: throw Boom("x6152")), f2(p(6154), b6130))
        try {
            b6130 += (when (run { if (c(6159)) return@run b6145; b6145 } % 3) { 0 -> "${b6145}-${p(6164)}".length; 1 -> (b6130 + b6130 * 2) % 97; else -> return 0 })
            if (c(6172)) {
                val a6173 = f2((if (c(6175)) 7 else return p(6177)), g(p(6181), b6130))
                t(early((try { a6173 } catch (e: Boom) { t(e.message); a6173 })) { x6184 -> f2(x6184, f2(a6173, 4)) })
            } else {
                require(c(6191) || c(6192)) { t(9); 1 }
            }
            t(f2(b6130, run { b6130 = f2(b6130, 4); b6130 + 1 }))
        } catch (e: Boom) { t(e.message) }
    } else {
        var b6197 = g(p(6199), s(6198))
    }
    return 57
}
suspend fun f58(): Int {
    var b6200 = run { if (c(6201)) return@run 6; 4 }
    t((if (c(6205)) (if (c(6206)) p(6207) else 1) else return 3))
    t(g(run { if (c(6215)) return@run p(6216); p(6217) }, s(6214)))
    l6218@ for (i6218 in 0 until 3) {
        times(2) { i6223 ->
            require(c(6224) || c(6225))
            val a6225 = (3 + p(6228) * 2) % 97
            val a6229 = f3(i6218, p(6232), i6223)
        }
    }
    return 58
}
val f59: suspend () -> Int = f59@{
    val a6234 = g(chk(c(6236), 2) { "m6236" }, V(2).plus2(p(6240), p(6241)))
    val a6242 = (when (p(6244) % 3) { 0 -> a6234; 1 -> p(6246); else -> throw Boom("x6249") })
    var b6250 = V(a6234).plus2(p(6253), a6234)
    var i6255 = 0
    l6255@ while (i6255++ < 2) {
        t(f2(b6250, run { b6250 = a6234; b6250 + 1 }))
        times(3) { i6259 ->
            val r6260 = IntArray(3)
            r6260[f2(intArrayOf(b6250, a6242)[a6242 % 2], (n(6267) ?: return@f59 5)) % 3] = box(6271).put((if (c(6272) && a6242 > (n(6274) ?: continue@l6255)) i6255 else 4), (when (p(6281) % 3) { 0 -> b6250; 1 -> 8; else -> break@l6255 })).v
            t(r6260[0] + r6260[1] * 2 + r6260[2] * 3)
            val a6287 = "${chk(c(6289), i6259) { "m6289" }}-${run { if (c(6291)) return@run a6242; p(6293) }}".length
            if (c(6294)) {
                val a6295 = run { if (c(6296)) return@run b6250; a6287 }
            } else {
                val a6299 = "${"${b6250}-${i6259}".length}-${Pair(b6250, p(6306)).second}".length
            }
        }
        check(c(6307) || c(6308)) { t(9); 1 }
    }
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
