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
    val r1 = IntArray(3)
    r1[(sn(4) ?: throw Boom("x7")) % 3] = run { if (c(9)) return@run p(10); 4 }
    t(r1[0] + r1[1] * 2 + r1[2] * 3)
    var b12 = (if (c(13)) f2(p(15), 3) else return p(20))
    try {
        t(box(23).put(b12, 4).v)
    } catch (e: Boom) { t(e.message) }
    l26@ for (i26 in listOf(1, 2)) {
        var b30 = chk(c(31), b12) { "m31" }
    }
    return 0
}
suspend fun f1(): Int {
    l33@ for (i33 in intArrayOf(3, 4)) {
        l37@ for (i37 in 0..chk(c(38), 8) { "m38" } % 3) {
            var b40 = (try { i33 } catch (e: Boom) { t(e.message); p(43) })
            b40 = f2(Pair(i33, 5).second, V(p(50)).plus2(b40, i33))
        }
    }
    require(c(53) || c(54)) { t(9); 1 }
    t(intArrayOf(early(p(57)) { x56 -> f2(x56, 9) }, Pair(p(60), p(61)).second)[s2(p(63), 9) % 2])
    if (c(65)) {
        l66@ for (i66 in 0 until 2) {
            val r71 = IntArray(3)
            r71[f3((n(74) ?: break@l66), listOf(7, p(81)).last(), "${i66}-${6}".length) % 3] += f3(p(86), 4, 8)
            t(r71[0] + r71[1] * 2 + r71[2] * 3)
            val r89 = IntArray(3)
            r89[box(90).sput(box(91).put(p(92), p(93)).v).v % 3] = g(chk(c(95), p(96)) { "m95" }, s(94))
            t(r89[0] + r89[1] * 2 + r89[2] * 3)
            l97@ for (i97 in 2 downTo 1) {
                check(c(101) || c(102)) { t(9); 1 }
                t(g((p(105) + i97 * 2) % 97.toLong(), early(i66) { x107 -> f2(x107, p(109)) }).toInt())
            }
        }
    } else {
        if (c(110)) {
            if (c(111)) {
                require(c(112) || c(113))
                val a113 = (n(115) ?: p(117))
                val a118 = s2(s(120), s2(6, 8))
            } else {
                var b124 = n(125)!!
            }
            repeat(3) { i126 ->
                val a127 = g(p(129).toLong(), 9).toInt()
            }
            val a131 = (s(133) + g(8, s(134)) * 2) % 97
        } else {
            l136@ for (i136 in 1..3) {
                val a144 = early(i136) { x145 -> f2(x145, p(147)) }
            }
        }
    }
    return 1
}
suspend fun f2(): Int {
    if (c(148)) {
        require(c(149) || c(150)) { t(9); 1 }
    } else {
        l150@ for (i150 in 2 downTo 1) {
            intArrayOf(4, 5).forEach { i154 ->
                var b155 = chk(c(156), 4) { "m156" }
            }
            var b158 = (try { early(i150) { x160 -> f2(x160, i150) } } catch (e: Boom) { t(e.message); (if (c(163)) p(164) else 5) })
        }
    }
    t(n(167)!!)
    val a168 = sn(171).let { if (it == null) return p(175); it + p(176) }
    l177@ for (i177 in 1..3) {
        l181@ for (i181 in 0..n(182)!! % 3) {
            var b183 = intArrayOf(a168, a168)[a168 % 2]
            val a188 = f3(b183, b183++, 5)
            t(n(192)!!)
        }
        var b193 = (sn(196) ?: a168)
    }
    return 2
}
val f3: suspend () -> Int = f3@{
    l198@ for (i198 in intArrayOf(3, 4)) {
        var i203 = 0
        l203@ while (i203++ < 3) {
            val a204 = (n(206) ?: "${i198}-${i203}".length)
            val a210 = run { if (c(211)) return@run i203; a204 }
            l214@ for (i214 in listOf(1, 2)) {
                var b218 = (p(220) + p(221) * 2) % 97
            }
        }
        l222@ for (i222 in 0 until 3) {
            l226@ for (i226 in 1..2) {
                var b230 = (n(232) ?: return@f3 5)
                t(intArrayOf((n(240) ?: i222), intArrayOf(p(243), 6)[6 % 2])[n(246)!! % 2])
                val a247 = ((n(250) ?: break@l222) + "${i198}-${i226}".length * 2) % 97
            }
        }
    }
    check(c(257) || c(258)) { t(9); 1 }
    var i258 = 0
    l258@ while (i258++ < 3) {
        val a259 = box(260).put(i258, p(262)).v
        if (c(263)) {
            l264@ for (i264 in intArrayOf(3, 4)) {
                val r268 = IntArray(3)
                r268[((n(271) ?: a259) + run { if (c(273)) return@run i264; 3 } * 2) % 97 % 3] = g(p(277), 4)
                t(r268[0] + r268[1] * 2 + r268[2] * 3)
                val o279 = box(279)
                o279.v = (if (c(280)) i258 else 9)
                o279.w[f2(p(284), i258) % 3] += (if (c(286) && i258 > (n(288) ?: return@f3 a259)) i264 else i264).toLong()
                t(o279.v); t(o279.w[0] + o279.w[1] + o279.w[2])
                t((try { i258 } catch (e: Boom) { t(e.message); p(297) }))
            }
            val a298 = listOf(box(300).put(a259, i258).v, early(i258) { x303 -> f2(x303, 4) }).last()
            val a306 = box(307).put(early(p(309)) { x308 -> f2(x308, i258) }, (a298 + p(313) * 2) % 97).v
        } else {
            val o314 = box(314)
            o314.v = (n(316) ?: return@f3 5)
            o314.w[V((when (p(323) % 3) { 0 -> p(324); 1 -> p(325); else -> return@f3 i258 })).plus2((n(330) ?: 0), (n(333) ?: i258)) % 3] += (n(336) ?: return@f3 a259).toLong()
            t(o314.v); t(o314.w[0] + o314.w[1] + o314.w[2])
        }
        val a341 = (n(343) ?: p(344))
    }
    l345@ for (i345 in intArrayOf(3, 4)) {
        require(c(349) || c(350))
    }
    3
}
suspend fun f4(): Int {
    check(c(350) || c(351))
    var b351 = V(p(353)).plus2(p(354), 6)
    t(Pair(f2(b351, p(360)), (if (c(361) && 6 > (n(363) ?: return p(365))) p(368) else b351)).second)
    try {
        t(early(b351) { x372 -> f2(x372, p(374)) })
    } catch (e: Boom) { t(e.message) } finally { t("f370") }
    return 4
}
suspend fun f5(): Int {
    t((n(377) ?: throw Boom("x380")))
    l381@ for (i381 in 3 downTo 1) {
        if (c(390)) {
            var b391 = (n(393) ?: i381)
        } else {
            t(n(397).let { if (it == null) throw Boom("x400"); it + 9 })
        }
        l402@ for (i402 in listOf(1, 2)) {
            l408@ for (i408 in 1..3) {
                val a414 = f2(i381, i408)
                val o418 = box(418)
                o418.v += (a414 + a414 * 2) % 97
                o418.w[chk(c(422), i408) { "m422" } % 3] += (try { 0 } catch (e: Boom) { t(e.message); i402 }).toLong()
                t(o418.v); t(o418.w[0] + o418.w[1] + o418.w[2])
                var b427 = run { if (c(428)) return@run i408; a414 }
            }
        }
    }
    val o431 = box(431)
    o431.v = (when (9 % 3) { 0 -> 9; 1 -> 2; else -> return p(436) })
    o431.w[n(440).let { if (it == null) return p(442); it + p(445) } % 3] += (n(447) ?: (n(449) ?: p(450))).toLong()
    t(o431.v); t(o431.w[0] + o431.w[1] + o431.w[2])
    require(c(451) || c(452)) { t(9); 1 }
    pause()
    return 5
}
suspend fun f6(): Int {
    val o452 = box(452)
    o452.v += g(1, 5)
    o452.w["${p(457)}-${0}".length % 3] += box(459).sput(0).v.toLong()
    t(o452.v); t(o452.w[0] + o452.w[1] + o452.w[2])
    val r461 = IntArray(3)
    r461[Pair(p(463), p(464)).second % 3] += run { if (c(465)) return@run (5 + 1 * 2) % 97; f3(6, 6, 6) }
    t(r461[0] + r461[1] * 2 + r461[2] * 3)
    val r473 = IntArray(3)
    r473[g(run { if (c(475)) return@run 5; p(477) }, Pair(p(479), 9).second) % 3] += (when (listOf(8, 6).last() % 3) { 0 -> (p(486) + 8 * 2) % 97; 1 -> s(488); else -> return 2 })
    t(r473[0] + r473[1] * 2 + r473[2] * 3)
    if (c(493)) {
        l494@ for (i494 in listOf(1, 2)) {
            var i497 = 0
            l497@ while (i497++ < 2) {
                t((when (p(500) % 3) { 0 -> i494; 1 -> i494; else -> return p(504) }))
                val o506 = box(506)
                o506.v += "${listOf(8, 7).last()}-${(try { i494 } catch (e: Boom) { t(e.message); i494 })}".length
                o506.w[(n(515) ?: break@l497) % 3] += Pair(early(8) { x520 -> f2(x520, i494) }, (when (p(524) % 3) { 0 -> p(525); 1 -> i497; else -> throw Boom("x529") })).second.toLong()
                t(o506.v); t(o506.w[0] + o506.w[1] + o506.w[2])
                var b530 = g("${p(533)}-${4}".length, n(535)!!)
            }
            var b536 = "${i494}-${3}".length
        }
        if (c(540)) {
            var b541 = (n(543) ?: 0)
            try {
                b541 += box(548).put((when (b541 % 3) { 0 -> b541; 1 -> b541; else -> return 1 }), g(6, s(556))).v
            } catch (e: Boom) { t(e.message) } finally { t("f546") }
            val r558 = IntArray(3)
            r558[(if (c(559) && p(560) > (n(561) ?: throw Boom("x565"))) b541 else b541) % 3] = f3(b541, b541, p(571))
            t(r558[0] + r558[1] * 2 + r558[2] * 3)
        } else {
            if (c(572)) {
                check(c(573) || c(574)) { t(9); 1 }
                t(box(575).put(p(576), 4).v)
            } else {
                var b578 = (sn(581) ?: 8)
            }
        }
        t(n(585).let { if (it == null) return 8; it + p(590) })
    } else {
        var b591 = box(592).put(4, 3).v
    }
    return 6
}
val f7: suspend () -> Int = f7@{
    val o595 = box(595)
    o595.v += run { if (c(596)) return@run box(597).put(0, p(599)).v; early(p(601)) { x600 -> f2(x600, p(602)) } }
    o595.w[box(603).sput(7).v % 3] += s(605).toLong()
    t(o595.v); t(o595.w[0] + o595.w[1] + o595.w[2])
    t((if (c(607) && f3(3, p(610), p(611)) > (n(612) ?: throw Boom("x616"))) (try { p(619) } catch (e: Boom) { t(e.message); p(620) }) else box(621).put(2, p(623)).v))
    try {
        if (c(625)) {
            if (c(626)) {
                t((if (c(628) && n(630).let { if (it == null) return@f7 p(632); it + 6 } > (sn(637) ?: return@f7 3)) n(643).let { if (it == null) return@f7 p(646); it + p(648) } else listOf(3, 9).last()))
            } else {
                val o652 = box(652)
                o652.v = run { if (c(653)) return@run p(654); 4 }
                o652.w[Pair(p(657), p(658)).second % 3] += Pair(p(660), 6).second.toLong()
                t(o652.v); t(o652.w[0] + o652.w[1] + o652.w[2])
            }
            var i662 = 0
            l662@ while (i662++ < 2) {
                var b663 = run { if (c(664)) return@run Pair(i662, 1).second; (n(669) ?: continue@l662) }
                t(listOf(i662, p(677)).last())
            }
            val a678 = (sn(681) ?: return@f7 p(683))
        } else {
            if (c(685)) {
                val a686 = box(687).put(box(688).put(p(689), 5).v, (when (9 % 3) { 0 -> p(693); 1 -> 9; else -> throw Boom("x697") })).v
            } else {
                t(g((if (c(700) && p(701) > (sn(703) ?: throw Boom("x706"))) 7 else p(708)), s(699)))
            }
        }
        val o709 = box(709)
        o709.v = n(710)!!
        o709.w[V(p(712)).plus2(p(713), p(714)) % 3] += g(p(716), p(717)).toLong()
        t(o709.v); t(o709.w[0] + o709.w[1] + o709.w[2])
        t((if (c(719)) p(720) else 9))
    } catch (e: Boom) { t(e.message) }
    var i722 = 0
    l722@ while (i722++ < 3) {
        t((if (c(724)) box(725).sput(p(726)).v else s2(i722, p(729))))
        if (c(730)) {
            require(c(731) || c(732))
        } else {
            if (c(732)) {
                var b733 = box(734).put(9, p(736)).v
                require(c(737) || c(738)) { t(9); 1 }
                var b738 = "${p(740)}-${i722}".length
            } else {
                val a742 = run { if (c(743)) return@run n(745).let { if (it == null) return@f7 i722; it + p(750) }; box(751).sput(i722).v }
            }
        }
        l753@ for (i753 in 3 downTo 1) {
            intArrayOf(4, 5).forEach { i758 ->
                t(n(761).let { if (it == null) break@l753; it + 6 })
            }
            val a766 = run { if (c(767)) return@run V(i753).plus2(i722, p(771)); early(i722) { x772 -> f2(x772, 1) } }
            t(early(p(777)) { x776 -> f2(x776, i722) })
        }
    }
    7
}
suspend fun f8(): Int {
    t(n(780)!!)
    times(3) { i781 ->
        var b782 = V(early(i781) { x784 -> f2(x784, 4) }).plus2(run { if (c(787)) return@run i781; i781 }, box(790).put(i781, 5).v)
    }
    val o793 = box(793)
    o793.v = s2(n(795)!!, (p(797) + p(798) * 2) % 97)
    o793.w[g((when (0 % 3) { 0 -> 9; 1 -> p(803); else -> return 7 }), (sn(809) ?: return p(810))) % 3] += box(813).put((try { p(815) } catch (e: Boom) { t(e.message); 1 }), box(817).sput(1).v).v.toLong()
    t(o793.v); t(o793.w[0] + o793.w[1] + o793.w[2])
    if (c(819)) {
        l820@ for (i820 in intArrayOf(3, 4)) {
            var b828 = intArrayOf("${i820}-${6}".length, (p(834) + i820 * 2) % 97)[s(836) % 2]
            try {
                t((if (c(839)) (if (c(840)) p(841) else return i820) else return p(848)))
                val a849 = run { if (c(850)) return@run 8; i820 }
            } catch (e: Boom) { t(e.message) } finally { t("f837") }
            l853@ for (i853 in listOf(1, 2)) {
                val a855 = (if (c(856)) p(857) else break@l820)
            }
        }
    } else {
        require(c(861) || c(862)) { t(9); 1 }
    }
    return 8
}
suspend fun f9(): Int {
    val o862 = box(862)
    o862.v = intArrayOf(s2(p(865), 4), listOf(p(868), 1).last())[(if (c(870)) p(871) else p(872)) % 2]
    o862.w[(if (c(873)) (n(875) ?: p(877)) else return p(879)) % 3] += (if (c(882) && n(883)!! > (n(884) ?: return p(886))) s(890) else (n(892) ?: throw Boom("x896"))).toLong()
    t(o862.v); t(o862.w[0] + o862.w[1] + o862.w[2])
    repeat(2) { i897 ->
        l898@ for (i898 in intArrayOf(3, 4)) {
            val o902 = box(902)
            o902.v += (n(904) ?: s2(0, 1))
            o902.w[(n(910)!! + (if (c(911) && p(912) > (n(913) ?: return 6)) i898 else i897) * 2) % 97 % 3] += (if (c(920)) g(i898.toLong(), 7).toInt() else (if (c(924) && i897 > (n(926) ?: return i898)) p(931) else p(932))).toLong()
            t(o902.v); t(o902.w[0] + o902.w[1] + o902.w[2])
        }
    }
    var i933 = 0
    l933@ while (i933++ < 2) {
        l934@ for (i934 in 0..(n(936) ?: return 2) % 3) {
            val o940 = box(940)
            o940.v += f3(i934, 0, i934)
            o940.w[n(945)!! % 3] += (n(947) ?: (if (c(948) && i934 > (n(950) ?: continue@l934)) p(954) else 2)).toLong()
            t(o940.v); t(o940.w[0] + o940.w[1] + o940.w[2])
            require(c(956) || c(957))
        }
        l957@ for (i957 in 0 until 3) {
            try {
                var b962 = run { if (c(963)) return@run V(p(965)).plus2(i957, p(967)); (n(969) ?: return 4) }
                val a973 = run { if (c(974)) return@run listOf(i957, 3).last(); (n(979) ?: b962) }
            } catch (e: Boom) { t(e.message) }
            t(run { if (c(982)) return@run (i933 + p(985) * 2) % 97; early(p(987)) { x986 -> f2(x986, p(988)) } })
        }
        try {
            val a990 = g(i933, i933)
        } catch (e: Boom) { t(e.message) } finally { t("f989") }
    }
    var i994 = 0
    l994@ while (i994++ < 2) {
        times(2) { i995 ->
            t(box(997).put(Pair(p(999), p(1000)).second, g(p(1002), 0)).v)
            val a1004 = (if (c(1005) && i994 > (n(1007) ?: continue@l994)) i994 else 5)
        }
        t((n(1015) ?: return 8))
    }
    return 9
}
suspend fun f10(): Int {
    if (c(1020)) {
        val a1021 = intArrayOf(box(1023).put(p(1024), p(1025)).v, intArrayOf(8, 4)[2 % 2])[box(1030).sput(p(1031)).v % 2]
        var b1032 = g(early(a1021) { x1034 -> f2(x1034, 7) }, s(1033))
        l1037@ for (i1037 in 1..2) {
            if (c(1039)) {
                val o1040 = box(1040)
                o1040.v = f3(b1032, b1032++, a1021)
                o1040.w[chk(c(1043), a1021) { "m1043" } % 3] += f2(n(1046)!!, (when (i1037 % 3) { 0 -> p(1049); 1 -> a1021; else -> return 2 })).toLong()
                t(o1040.v); t(o1040.w[0] + o1040.w[1] + o1040.w[2])
            } else {
                var b1054 = f3(p(1056), p(1057), i1037)
            }
        }
    } else {
        intArrayOf(4, 5).forEach { i1059 ->
            var b1060 = s2(f3(i1059, 5, i1059), g(i1059.toLong(), i1059).toInt())
            val o1069 = box(1069)
            o1069.v = listOf((n(1072) ?: i1059), s(1075)).last()
            o1069.w[(n(1077) ?: return b1060) % 3] += (n(1084) ?: g(i1059.toLong(), 0).toInt()).toLong()
            t(o1069.v); t(o1069.w[0] + o1069.w[1] + o1069.w[2])
        }
    }
    t(run { if (c(1090)) return@run p(1091); 4 })
    try {
        l1094@ for (i1094 in 0 until 2) {
            l1098@ for (i1098 in 3 downTo 1) {
                t((when (i1094 % 3) { 0 -> 5; 1 -> p(1106); else -> continue@l1094 }))
                var b1110 = f3(i1094, 6, i1094)
                t((n(1117) ?: return 6))
            }
            l1121@ for (i1121 in listOf(1, 2)) {
                var b1127 = g(n(1129)!!, (if (c(1130)) i1121 else continue@l1121))
            }
            val a1135 = V(g(p(1138), p(1139))).plus2((when (3 % 3) { 0 -> 7; 1 -> p(1143); else -> continue@l1094 }), g(p(1148), 2))
        }
        try {
            l1151@ for (i1151 in listOf(1, 2)) {
                require(c(1155) || c(1156)) { t(9); 1 }
                t(s2(f2(7, 5), (sn(1163) ?: continue@l1151)))
                t(f3(8, p(1170), 4))
            }
        } catch (e: Boom) { t(e.message) } finally { t("f1150") }
    } catch (e: Boom) { t(e.message) } finally { t("f1093") }
    val a1172 = n(1174).let { if (it == null) throw Boom("x1178"); it + 3 }
    return 10
}
val f11: suspend () -> Int = f11@{
    val a1181 = (n(1183) ?: return@f11 p(1185))
    l1188@ for (i1188 in listOf(1, 2)) {
        var i1193 = 0
        l1193@ while (i1193++ < 2) {
            try {
                val a1195 = g(i1188.toLong(), i1188).toInt()
                val r1199 = IntArray(3)
                r1199[(f3(i1188, a1181, a1195) + g(i1193, 9) * 2) % 97 % 3] += Pair((when (0 % 3) { 0 -> a1195; 1 -> 9; else -> return@f11 a1181 }), (p(1217) + 8 * 2) % 97).second
                t(r1199[0] + r1199[1] * 2 + r1199[2] * 3)
                val a1219 = (try { i1188 } catch (e: Boom) { t(e.message); a1195 })
            } catch (e: Boom) { t(e.message) }
            if (c(1223)) {
                check(c(1224) || c(1225))
                val a1225 = chk(c(1226), i1193) { "m1226" }
            } else {
                val r1228 = IntArray(3)
                r1228[f3(listOf(p(1231), a1181).last(), f3(2, i1193, 8), (a1181 + a1181 * 2) % 97) % 3] += (n(1241) ?: i1188)
                t(r1228[0] + r1228[1] * 2 + r1228[2] * 3)
            }
        }
        if (c(1243)) {
            val o1244 = box(1244)
            o1244.v = f2((n(1247) ?: 1), (if (c(1249)) 9 else throw Boom("x1253")))
            o1244.w[(if (c(1254) && i1188 > (n(1256) ?: break@l1188)) p(1260) else a1181) % 3] += early((a1181 + 1 * 2) % 97) { x1262 -> f2(x1262, chk(c(1266), 8) { "m1266" }) }.toLong()
            t(o1244.v); t(o1244.w[0] + o1244.w[1] + o1244.w[2])
        } else {
            l1268@ for (i1268 in 1..2) {
                check(c(1271) || c(1272))
                t(intArrayOf(9, i1188)[a1181 % 2])
                val a1277 = listOf((when (p(1280) % 3) { 0 -> i1188; 1 -> p(1282); else -> break@l1188 }), f2(9, 1)).last()
            }
        }
        val a1289 = n(1291).let { if (it == null) throw Boom("x1294"); it + a1181 }
    }
    var b1297 = f3(a1181, p(1300), a1181)
    val a1302 = Pair(early(a1181) { x1304 -> f2(x1304, p(1306)) }, box(1307).put(p(1308), 6).v).second
    11
}
suspend fun f12(): Int {
    var b1310 = n(1311)!!
    b1310 = f2(b1310, run { b1310 = s2(b1310, b1310); b1310 + 1 })
    val a1317 = (n(1319) ?: throw Boom("x1323"))
    l1324@ for (i1324 in 0 until 2) {
        val a1328 = f2(b1310, run { b1310 = (n(1331) ?: return p(1334)); b1310 + 1 })
    }
    return 12
}
suspend fun f13(): Int {
    l1336@ for (i1336 in 0..chk(c(1337), 3) { "m1337" } % 3) {
        val a1339 = g(s2(1, p(1343)).toLong(), (try { 9 } catch (e: Boom) { t(e.message); p(1346) })).toInt()
        t(f2("${i1336}-${8}".length, (if (c(1352) && a1339 > (n(1354) ?: break@l1336)) i1336 else i1336)))
        if (c(1361)) {
            l1362@ for (i1362 in 0..chk(c(1363), a1339) { "m1363" } % 3) {
                var b1365 = box(1366).put(Pair(i1362, i1362).second, g(i1362, p(1372))).v
                var b1373 = f3(V(6).plus2(0, i1362), (if (c(1379) && i1336 > (n(1381) ?: break@l1336)) p(1385) else i1362), early(3) { x1387 -> f2(x1387, a1339) })
            }
            check(c(1390) || c(1391))
        } else {
            check(c(1391) || c(1392))
        }
    }
    var i1392 = 0
    l1392@ while (i1392++ < 2) {
        require(c(1393) || c(1394)) { t(9); 1 }
        try {
            try {
                t(((n(1399) ?: throw Boom("x1402")) + Pair(i1392, i1392).second * 2) % 97)
            } catch (e: Boom) { t(e.message) } finally { t("f1395") }
            t(g(box(1408).put(p(1409), 4).v, f2(p(1412), p(1413))))
        } catch (e: Boom) { t(e.message) }
        require(c(1414) || c(1415))
    }
    val r1415 = IntArray(3)
    r1415[run { if (c(1416)) return@run listOf(9, 6).last(); run { if (c(1420)) return@run 1; 9 } } % 3] = (if (c(1423)) 9 else return p(1426))
    t(r1415[0] + r1415[1] * 2 + r1415[2] * 3)
    val o1428 = box(1428)
    o1428.v += (sn(1432).let { if (it == null) throw Boom("x1435"); it + p(1436) } + (sn(1439) ?: throw Boom("x1442")) * 2) % 97
    o1428.w[f2(2, p(1445)) % 3] += (if (c(1446) && Pair(9, p(1449)).second > (n(1450) ?: return 5)) box(1456).sput(1).v else (n(1459) ?: p(1461))).toLong()
    t(o1428.v); t(o1428.w[0] + o1428.w[1] + o1428.w[2])
    return 13
}
suspend fun f14(): Int {
    val o1462 = box(1462)
    o1462.v += (if (c(1463)) p(1464) else return p(1465))
    o1462.w[box(1468).sput((sn(1471) ?: p(1472))).v % 3] += s2(g(9, s(1474)), intArrayOf(p(1477), 9)[p(1479) % 2]).toLong()
    t(o1462.v); t(o1462.w[0] + o1462.w[1] + o1462.w[2])
    if (c(1480)) {
        val o1481 = box(1481)
        o1481.v = chk(c(1482), g(3, s(1483))) { "m1482" }
        o1481.w[box(1485).put(V(p(1487)).plus2(p(1488), p(1489)), (if (c(1490)) p(1491) else 9)).v % 3] += "${n(1494)!!}-${V(8).plus2(9, p(1498))}".length.toLong()
        t(o1481.v); t(o1481.w[0] + o1481.w[1] + o1481.w[2])
    } else {
        var b1499 = s(1500)
    }
    try {
        if (c(1502)) {
            t((if (c(1504) && p(1505) > (n(1506) ?: throw Boom("x1510"))) 6 else p(1512)))
        } else {
            t(V(box(1515).put(p(1516), p(1517)).v).plus2(early(p(1519)) { x1518 -> f2(x1518, p(1520)) }, box(1521).sput(p(1522)).v))
        }
    } catch (e: Boom) { t(e.message) }
    l1523@ for (i1523 in listOf(1, 2)) {
        check(c(1527) || c(1528))
        t("${run { if (c(1530)) return@run p(1531); 6 }}-${early(p(1534)) { x1533 -> f2(x1533, i1523) }}".length)
        var b1536 = run { if (c(1537)) return@run n(1539).let { if (it == null) return 2; it + i1523 }; box(1544).put(i1523, i1523).v }
    }
    return 14
}
val f15: suspend () -> Int = f15@{
    var b1547 = n(1549).let { if (it == null) throw Boom("x1553"); it + p(1555) }
    try {
        l1557@ for (i1557 in 0 until 2) {
            val o1562 = box(1562)
            o1562.v += n(1563)!!
            o1562.w[(early(b1547) { x1565 -> f2(x1565, b1547) } + (b1547 + p(1570) * 2) % 97 * 2) % 97 % 3] += n(1571)!!.toLong()
            t(o1562.v); t(o1562.w[0] + o1562.w[1] + o1562.w[2])
            if (c(1572)) {
                val a1573 = intArrayOf(4, b1547)[p(1577) % 2]
            } else {
                val o1578 = box(1578)
                o1578.v = chk(c(1579), i1557) { "m1579" }
                o1578.w[(try { p(1582) } catch (e: Boom) { t(e.message); 7 }) % 3] += (n(1585) ?: throw Boom("x1588")).toLong()
                t(o1578.v); t(o1578.w[0] + o1578.w[1] + o1578.w[2])
            }
            l1589@ for (i1589 in 0..(if (c(1590)) b1547 else break@l1557) % 3) {
                val r1595 = IntArray(3)
                r1595[n(1596)!! % 3] = (if (c(1597)) f3(b1547, b1547++, i1557) else return@f15 3)
                t(r1595[0] + r1595[1] * 2 + r1595[2] * 3)
                t(f2(b1547, run { b1547 = (when (p(1607) % 3) { 0 -> 3; 1 -> i1557; else -> break@l1557 }); b1547 + 1 }))
            }
        }
        intArrayOf(4, 5).forEach { i1613 ->
            var i1614 = 0
            l1614@ while (i1614++ < 3) {
                t(run { if (c(1616)) return@run listOf(1, b1547).last(); n(1621).let { if (it == null) break@l1614; it + i1613 } })
                t((if (c(1627) && p(1628) > (n(1629) ?: throw Boom("x1632"))) b1547 else i1613))
                require(c(1635) || c(1636))
            }
            check(c(1636) || c(1637)) { t(9); 1 }
        }
        t((n(1639) ?: chk(c(1641), b1547) { "m1641" }))
    } catch (e: Boom) { t(e.message) }
    l1643@ for (i1643 in 0..box(1644).put(b1547, b1547).v % 3) {
        val r1647 = IntArray(3)
        r1647[(if (c(1648)) i1643 else p(1650)) % 3] = ((try { 8 } catch (e: Boom) { t(e.message); p(1654) }) + f3(2, p(1657), p(1658)) * 2) % 97
        t(r1647[0] + r1647[1] * 2 + r1647[2] * 3)
        val o1659 = box(1659)
        o1659.v = g(p(1661), i1643)
        o1659.w[(n(1664) ?: b1547) % 3] += box(1666).put(i1643, b1547).v.toLong()
        t(o1659.v); t(o1659.w[0] + o1659.w[1] + o1659.w[2])
        val o1669 = box(1669)
        o1669.v += V(f2(p(1672), p(1673))).plus2(g(i1643, i1643), (n(1678) ?: break@l1643))
        o1669.w["${intArrayOf(7, 6)[b1547 % 2]}-${early(i1643) { x1687 -> f2(x1687, b1547) }}".length % 3] += (5 + i1643 * 2) % 97.toLong()
        t(o1669.v); t(o1669.w[0] + o1669.w[1] + o1669.w[2])
    }
    if (c(1693)) {
        intArrayOf(4, 5).forEach { i1694 ->
            l1695@ for (i1695 in listOf(1, 2)) {
                val r1699 = IntArray(3)
                r1699[(if (c(1700)) p(1701) else 2) % 3] = f3(b1547, b1547++, (when (b1547 % 3) { 0 -> 4; 1 -> i1695; else -> throw Boom("x1710") }))
                t(r1699[0] + r1699[1] * 2 + r1699[2] * 3)
            }
            val r1711 = IntArray(3)
            r1711["${2}-${0}".length % 3] += f3(b1547, b1547++, p(1716))
            t(r1711[0] + r1711[1] * 2 + r1711[2] * 3)
        }
    } else {
        var i1717 = 0
        l1717@ while (i1717++ < 2) {
            b1547 = "${chk(c(1720), b1547) { "m1720" }}-${(when (1 % 3) { 0 -> p(1724); 1 -> p(1725); else -> break@l1717 })}".length
        }
    }
    15
}
suspend fun f16(): Int {
    if (c(1729)) {
        var b1730 = (if (c(1731)) 2 else return 4)
        if (c(1736)) {
            val a1737 = n(1739).let { if (it == null) return p(1742); it + b1730 }
            b1730 = (if (c(1746) && a1737 > (n(1748) ?: return p(1751))) b1730 else 4)
        } else {
            val a1755 = chk(c(1756), intArrayOf(9, 6)[2 % 2]) { "m1756" }
        }
    } else {
        l1761@ for (i1761 in listOf(1, 2)) {
            times(2) { i1765 ->
                require(c(1766) || c(1767))
                var b1767 = (early(i1765) { x1769 -> f2(x1769, p(1771)) } + (n(1773) ?: return p(1774)) * 2) % 97
            }
            var b1777 = (if (c(1778) && 7 > (n(1780) ?: continue@l1761)) 3 else i1761)
        }
    }
    val o1786 = box(1786)
    o1786.v = s2(s2(p(1789), 3), intArrayOf(1, 8)[p(1794) % 2])
    o1786.w[g(1.toLong(), p(1797)).toInt() % 3] += listOf((n(1800) ?: 9), (if (c(1803)) 1 else return p(1805))).last().toLong()
    t(o1786.v); t(o1786.w[0] + o1786.w[1] + o1786.w[2])
    t((if (c(1809) && 6 > (sn(1812) ?: return 0)) p(1816) else 4))
    val a1818 = V(5).plus2(6, 1)
    return 16
}
suspend fun f17(): Int {
    var i1823 = 0
    l1823@ while (i1823++ < 2) {
        l1824@ for (i1824 in intArrayOf(3, 4)) {
            val a1828 = (if (c(1829) && i1823 > (n(1831) ?: break@l1824)) 5 else i1823)
            var b1837 = V(p(1839)).plus2(2, p(1841))
        }
        val a1842 = (try { n(1845).let { if (it == null) continue@l1823; it + 8 } } catch (e: Boom) { t(e.message); (if (c(1850)) i1823 else p(1852)) })
    }
    var b1853 = (try { p(1855) } catch (e: Boom) { t(e.message); 8 })
    val a1857 = (if (c(1858)) b1853 else throw Boom("x1862"))
    if (c(1863)) {
        if (c(1864)) {
            val a1865 = n(1867).let { if (it == null) return p(1869); it + p(1871) }
        } else {
            l1872@ for (i1872 in 0 until 2) {
                val o1876 = box(1876)
                o1876.v = f2((if (c(1878)) 7 else b1853), "${i1872}-${i1872}".length)
                o1876.w[(if (c(1884)) "${i1872}-${i1872}".length else continue@l1872) % 3] += chk(c(1892), b1853) { "m1892" }.toLong()
                t(o1876.v); t(o1876.w[0] + o1876.w[1] + o1876.w[2])
                val a1894 = (try { (if (c(1896) && p(1897) > (n(1898) ?: break@l1872)) 5 else 6) } catch (e: Boom) { t(e.message); (n(1905) ?: continue@l1872) })
            }
        }
    } else {
        var b1909 = box(1910).put(early(a1857) { x1911 -> f2(x1911, p(1913)) }, (when (a1857 % 3) { 0 -> 4; 1 -> 9; else -> return a1857 })).v
    }
    pause()
    return 17
}
suspend fun f18(): Int {
    l1921@ for (i1921 in 3 downTo 1) {
        if (c(1928)) {
            if (c(1929)) {
                val a1930 = chk(c(1931), n(1932)!!) { "m1931" }
            } else {
                t((if (c(1934)) p(1935) else p(1936)))
            }
            if (c(1937)) {
                val o1938 = box(1938)
                o1938.v += V(i1921).plus2(6, i1921)
                o1938.w["${p(1944)}-${i1921}".length % 3] += (when (p(1947) % 3) { 0 -> p(1948); 1 -> p(1949); else -> return 9 }).toLong()
                t(o1938.v); t(o1938.w[0] + o1938.w[1] + o1938.w[2])
                val o1953 = box(1953)
                o1953.v += n(1955).let { if (it == null) return p(1956); it + i1921 }
                o1953.w[f3(p(1962), 9, p(1964)) % 3] += (p(1966) + 0 * 2) % 97.toLong()
                t(o1953.v); t(o1953.w[0] + o1953.w[1] + o1953.w[2])
                val r1968 = IntArray(3)
                r1968[g((n(1971) ?: continue@l1921), intArrayOf(9, 2)[p(1978) % 2]) % 3] += (n(1980) ?: throw Boom("x1983"))
                t(r1968[0] + r1968[1] * 2 + r1968[2] * 3)
            } else {
                t((n(1987) ?: p(1988)))
            }
            if (c(1989)) {
                t((p(1992) + p(1993) * 2) % 97)
            } else {
                val o1994 = box(1994)
                o1994.v = (if (c(1995) && "${2}-${p(1998)}".length > (n(1999) ?: return 5)) n(2005).let { if (it == null) continue@l1921; it + p(2009) } else box(2010).put(p(2011), p(2012)).v)
                o1994.w[box(2013).put("${i1921}-${0}".length, n(2017)!!).v % 3] += (if (c(2018)) (n(2020) ?: i1921) else return p(2025)).toLong()
                t(o1994.v); t(o1994.w[0] + o1994.w[1] + o1994.w[2])
            }
        } else {
            var i2026 = 0
            l2026@ while (i2026++ < 2) {
                val a2027 = box(2028).put((p(2030) + i2026 * 2) % 97, (when (6 % 3) { 0 -> p(2034); 1 -> p(2035); else -> return p(2036) })).v
                t(chk(c(2040), g(a2027, i2026)) { "m2040" })
                val r2044 = IntArray(3)
                r2044[box(2045).put(intArrayOf(i1921, p(2048))[i1921 % 2], f3(i1921, i1921, i1921)).v % 3] += (n(2055) ?: return i1921)
                t(r2044[0] + r2044[1] * 2 + r2044[2] * 3)
            }
        }
        val o2059 = box(2059)
        o2059.v += early(early(2) { x2061 -> f2(x2061, p(2063)) }) { x2060 -> f2(x2060, (if (c(2064)) p(2065) else return i1921)) }
        o2059.w[(if (c(2069)) intArrayOf(i1921, 8)[6 % 2] else (try { 9 } catch (e: Boom) { t(e.message); p(2076) })) % 3] += "${p(2078)}-${i1921}".length.toLong()
        t(o2059.v); t(o2059.w[0] + o2059.w[1] + o2059.w[2])
    }
    t((if (c(2081) && p(2082) > (n(2083) ?: throw Boom("x2087"))) p(2088) else p(2089)))
    t((if (c(2091) && box(2092).sput(p(2093)).v > (n(2094) ?: return 7)) n(2100)!! else g(p(2102), p(2103))))
    intArrayOf(4, 5).forEach { i2104 ->
        val r2105 = IntArray(3)
        r2105[s2(i2104, 6) % 3] += f3(3, 5, 2)
        t(r2105[0] + r2105[1] * 2 + r2105[2] * 3)
    }
    return 18
}
val f19: suspend () -> Int = f19@{
    l2113@ for (i2113 in 1..2) {
        t(s2(3, i2113))
        l2121@ for (i2121 in 0 until 2) {
            l2125@ for (i2125 in 2 downTo 1) {
                var b2129 = (if (c(2130)) p(2131) else i2121)
            }
        }
        var b2133 = box(2134).sput(f2(i2113, p(2137))).v
    }
    l2138@ for (i2138 in 1..3) {
        l2142@ for (i2142 in 0 until 3) {
            if (c(2148)) {
                val a2149 = run { if (c(2150)) return@run p(2151); 7 }
                var b2153 = chk(c(2154), V(i2138).plus2(8, a2149)) { "m2154" }
            } else {
                t(box(2160).put(i2142, 4).v)
            }
            val r2163 = IntArray(3)
            r2163[(if (c(2164)) i2138 else return@f19 p(2166)) % 3] += (n(2170) ?: (i2138 + i2138 * 2) % 97)
            t(r2163[0] + r2163[1] * 2 + r2163[2] * 3)
        }
        var b2174 = (n(2176) ?: return@f19 p(2177))
        l2181@ for (i2181 in 0..f2(b2174, run { b2174 = i2138; b2174 + 1 }) % 3) {
            try {
                var b2185 = (if (c(2186)) i2181 else p(2188))
                val o2189 = box(2189)
                o2189.v = (n(2191) ?: return@f19 b2185)
                o2189.w[n(2197).let { if (it == null) return@f19 i2181; it + i2138 } % 3] += V(b2174).plus2(p(2205), i2181).toLong()
                t(o2189.v); t(o2189.w[0] + o2189.w[1] + o2189.w[2])
            } catch (e: Boom) { t(e.message) }
            var b2207 = V((if (c(2209)) 7 else p(2211))).plus2(f2(b2174, i2138), f3(i2138, i2138, i2138))
            b2207 += (when (Pair(b2207, p(2223)).second % 3) { 0 -> n(2224)!!; 1 -> intArrayOf(i2138, p(2227))[p(2228) % 2]; else -> return@f19 i2138 })
        }
    }
    var i2233 = 0
    l2233@ while (i2233++ < 3) {
        val a2234 = "${(when (7 % 3) { 0 -> i2233; 1 -> i2233; else -> break@l2233 })}-${f2(p(2244), 2)}".length
    }
    l2246@ for (i2246 in 1..2) {
        if (c(2250)) {
            if (c(2251)) {
                val a2252 = (n(2254) ?: 5)
                t(f2(6, p(2259)))
            } else {
                var b2260 = g(9, 2)
            }
        } else {
            var i2264 = 0
            l2264@ while (i2264++ < 2) {
                check(c(2265) || c(2266))
                val o2266 = box(2266)
                o2266.v = Pair(i2264, i2264).second
                o2266.w[box(2270).put((n(2272) ?: return@f19 i2246), "${i2264}-${i2246}".length).v % 3] += Pair(p(2280), i2264).second.toLong()
                t(o2266.v); t(o2266.w[0] + o2266.w[1] + o2266.w[2])
                val a2282 = g(box(2284).put(i2264, p(2286)).v, f2(i2246, p(2289)))
            }
        }
    }
    19
}
suspend fun f20(): Int {
    val a2290 = intArrayOf(g(p(2293), s(2292)), early(p(2295)) { x2294 -> f2(x2294, 6) })[(if (c(2297) && p(2298) > (n(2299) ?: return p(2301))) p(2304) else p(2305)) % 2]
    l2306@ for (i2306 in listOf(1, 2)) {
        t(chk(c(2311), (when (i2306 % 3) { 0 -> i2306; 1 -> a2290; else -> return a2290 })) { "m2311" })
        var b2319 = (if (c(2320)) 5 else throw Boom("x2324"))
        val r2325 = IntArray(3)
        r2325[(if (c(2326) && b2319 > (n(2328) ?: return a2290)) b2319 else i2306) % 3] = g(b2319.toLong(), 3).toInt()
        t(r2325[0] + r2325[1] * 2 + r2325[2] * 3)
    }
    try {
        try {
            intArrayOf(4, 5).forEach { i2339 ->
                var b2340 = intArrayOf(a2290, i2339)[i2339 % 2]
                t(g((if (c(2347) && 7 > (n(2349) ?: throw Boom("x2352"))) b2340 else a2290).toLong(), V(p(2356)).plus2(b2340, b2340)).toInt())
            }
        } catch (e: Boom) { t(e.message) }
        var i2359 = 0
        l2359@ while (i2359++ < 3) {
            if (c(2360)) {
                val r2361 = IntArray(3)
                r2361[(if (c(2362)) s2(p(2364), i2359) else break@l2359) % 3] = f2(i2359, a2290)
                t(r2361[0] + r2361[1] * 2 + r2361[2] * 3)
                t((sn(2376) ?: return 2))
            } else {
                t(Pair(early(a2290) { x2382 -> f2(x2382, p(2384)) }, (when (a2290 % 3) { 0 -> a2290; 1 -> i2359; else -> continue@l2359 })).second)
            }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f2337") }
    l2392@ for (i2392 in 3 downTo 1) {
        var b2396 = box(2397).put(box(2398).put(8, a2290).v, listOf(3, p(2403)).last()).v
    }
    return 20
}
suspend fun f21(): Int {
    var b2404 = (when (intArrayOf(p(2407), 2)[p(2409) % 2] % 3) { 0 -> (if (c(2410)) 9 else throw Boom("x2414")); 1 -> (when (p(2416) % 3) { 0 -> 1; 1 -> p(2418); else -> return p(2420) }); else -> return 9 })
    t(g(p(2428).toLong(), b2404).toInt())
    intArrayOf(4, 5).forEach { i2430 ->
        val a2431 = (n(2433) ?: throw Boom("x2437"))
        val a2439 = intArrayOf(run { if (c(2441)) return@run a2431; b2404 }, n(2444)!!)[(try { 0 } catch (e: Boom) { t(e.message); i2430 }) % 2]
        val a2448 = intArrayOf(i2430, i2430)[p(2452) % 2]
    }
    l2453@ for (i2453 in 3 downTo 1) {
        l2458@ for (i2458 in 0..(if (c(2459)) b2404 else break@l2453) % 3) {
            val a2464 = f2(b2404, run { b2404 = V(i2453).plus2(b2404, p(2469)); b2404 + 1 })
            var i2470 = 0
            l2470@ while (i2470++ < 2) {
                val a2471 = (n(2473) ?: 1)
                val a2475 = (if (c(2476) && (n(2478) ?: b2404) > (n(2480) ?: return a2464)) g(a2464.toLong(), a2471).toInt() else early(i2470) { x2488 -> f2(x2488, p(2490)) })
                val a2491 = (a2471 + p(2494) * 2) % 97
            }
        }
    }
    return 21
}
suspend fun f22(): Int {
    val o2495 = box(2495)
    o2495.v += (if (c(2496) && run { if (c(2497)) return@run p(2498); 6 } > (n(2500) ?: return 2)) (if (c(2506) && 6 > (sn(2509) ?: return 1)) 1 else 2) else box(2515).put(p(2516), 2).v)
    o2495.w[(p(2519) + 7 * 2) % 97 % 3] += (if (c(2521)) p(2522) else throw Boom("x2525")).toLong()
    t(o2495.v); t(o2495.w[0] + o2495.w[1] + o2495.w[2])
    l2526@ for (i2526 in 0 until 3) {
        t((if (c(2531)) Pair(i2526, i2526).second else box(2535).put(p(2536), 7).v))
        val a2538 = (n(2540) ?: p(2541))
        l2542@ for (i2542 in 0 until 2) {
            val r2546 = IntArray(3)
            r2546[(try { g(i2526.toLong(), i2542).toInt() } catch (e: Boom) { t(e.message); g(5, i2542) }) % 3] = Pair(i2526, i2526).second
            t(r2546[0] + r2546[1] * 2 + r2546[2] * 3)
        }
    }
    l2557@ for (i2557 in 1..2) {
        if (c(2564)) {
            l2565@ for (i2565 in 0..Pair(p(2567), p(2568)).second % 3) {
                val a2569 = box(2570).put((if (c(2571) && p(2572) > (n(2573) ?: return 4)) i2565 else 1), f3(i2565, 0, i2565)).v
                val a2583 = V(p(2585)).plus2(i2557, i2557)
                t(n(2590).let { if (it == null) break@l2557; it + a2583 })
            }
            var b2595 = Pair((n(2598) ?: p(2599)), (p(2601) + p(2602) * 2) % 97).second
        } else {
            repeat(2) { i2603 ->
                val r2604 = IntArray(3)
                r2604[(4 + 7 * 2) % 97 % 3] += (n(2609) ?: return 1)
                t(r2604[0] + r2604[1] * 2 + r2604[2] * 3)
                var b2614 = listOf(i2557, p(2617)).last()
                val a2618 = f2(b2614, run { b2614 = b2614; b2614 + 1 })
            }
        }
        check(c(2621) || c(2622))
        l2622@ for (i2622 in 1..2) {
            val o2626 = box(2626)
            o2626.v = (n(2628) ?: return i2622)
            o2626.w[(when (2 % 3) { 0 -> 1; 1 -> p(2635); else -> break@l2557 }) % 3] += (n(2640) ?: break@l2622).toLong()
            t(o2626.v); t(o2626.w[0] + o2626.w[1] + o2626.w[2])
            if (c(2645)) {
                var b2646 = g(i2622.toLong(), i2622).toInt()
            } else {
                t((when (3 % 3) { 0 -> p(2653); 1 -> p(2654); else -> throw Boom("x2657") }))
            }
        }
    }
    t(V((when (p(2661) % 3) { 0 -> 6; 1 -> 4; else -> return 9 })).plus2(box(2667).sput(p(2668)).v, Pair(4, 5).second))
    return 22
}
val f23: suspend () -> Int = f23@{
    val r2672 = IntArray(3)
    r2672[run { if (c(2673)) return@run (n(2675) ?: return@f23 4); g(p(2680), 1) } % 3] = box(2682).put(n(2683)!!, g(3, 8)).v
    t(r2672[0] + r2672[1] * 2 + r2672[2] * 3)
    val r2687 = IntArray(3)
    r2687[f3("${9}-${3}".length, intArrayOf(8, p(2694))[p(2695) % 2], (9 + 4 * 2) % 97) % 3] = (if (c(2699)) (if (c(2700)) p(2701) else 8) else box(2703).put(6, p(2705)).v)
    t(r2687[0] + r2687[1] * 2 + r2687[2] * 3)
    require(c(2706) || c(2707)) { t(9); 1 }
    val a2707 = Pair((n(2710) ?: return@f23 0), V(p(2715)).plus2(p(2716), 5)).second
    23
}
suspend fun f24(): Int {
    l2718@ for (i2718 in listOf(1, 2)) {
        if (c(2722)) {
            l2723@ for (i2723 in 0..V(5).plus2(i2718, 5) % 3) {
                check(c(2728) || c(2729)) { t(9); 1 }
                val a2729 = (4 + 4 * 2) % 97
                val o2733 = box(2733)
                o2733.v += g(p(2735), 2)
                o2733.w[g(i2718.toLong(), a2729).toInt() % 3] += n(2741).let { if (it == null) break@l2723; it + i2718 }.toLong()
                t(o2733.v); t(o2733.w[0] + o2733.w[1] + o2733.w[2])
            }
            val a2747 = intArrayOf(s(2749), (if (c(2750)) i2718 else 2))[(p(2754) + 8 * 2) % 97 % 2]
        } else {
            val r2756 = IntArray(3)
            r2756[n(2757)!! % 3] = (if (c(2758)) p(2759) else break@l2718)
            t(r2756[0] + r2756[1] * 2 + r2756[2] * 3)
        }
    }
    l2763@ for (i2763 in 0..s2(p(2765), 7) % 3) {
        var b2767 = (if (c(2768) && chk(c(2769), 7) { "m2769" } > (sn(2772) ?: return p(2774))) (if (c(2777) && i2763 > (sn(2780) ?: continue@l2763)) i2763 else i2763) else s(2786))
        b2767 += f2(b2767, run { b2767 = p(2789); b2767 + 1 })
        if (c(2790)) {
            try {
                var b2792 = s2(box(2794).sput(8).v, s2(p(2797), p(2798)))
            } catch (e: Boom) { t(e.message) }
            val a2799 = g(b2767, p(2802))
            if (c(2803)) {
                val o2804 = box(2804)
                o2804.v = sn(2807).let { if (it == null) break@l2763; it + i2763 }
                o2804.w[f3(box(2813).put(0, p(2815)).v, (sn(2818) ?: break@l2763), chk(c(2822), a2799) { "m2822" }) % 3] += chk(c(2824), f2(b2767, run { b2767 = p(2826); b2767 + 1 })) { "m2824" }.toLong()
                t(o2804.v); t(o2804.w[0] + o2804.w[1] + o2804.w[2])
                val r2827 = IntArray(3)
                r2827[(if (c(2828) && a2799 > (n(2830) ?: continue@l2763)) 2 else 3) % 3] += box(2837).put(run { if (c(2838)) return@run a2799; a2799 }, f2(a2799, b2767)).v
                t(r2827[0] + r2827[1] * 2 + r2827[2] * 3)
            } else {
                require(c(2844) || c(2845))
            }
        } else {
            if (c(2845)) {
                val a2846 = box(2847).sput((n(2849) ?: continue@l2763)).v
                check(c(2854) || c(2855)) { t(9); 1 }
            } else {
                t("${(n(2858) ?: continue@l2763)}-${(if (c(2863) && i2763 > (n(2865) ?: return i2763)) p(2870) else b2767)}".length)
            }
        }
    }
    var b2872 = n(2873)!!
    if (c(2874)) {
        val o2875 = box(2875)
        o2875.v = s2(p(2877), p(2878))
        o2875.w[g(p(2880), 4) % 3] += (if (c(2882) && f2(b2872, run { b2872 = p(2884); b2872 + 1 }) > (n(2885) ?: throw Boom("x2889"))) (n(2892) ?: p(2894)) else chk(c(2895), 4) { "m2895" }).toLong()
        t(o2875.v); t(o2875.w[0] + o2875.w[1] + o2875.w[2])
        t(g(p(2899), s(2898)))
    } else {
        intArrayOf(4, 5).forEach { i2900 ->
            val r2901 = IntArray(3)
            r2901[(if (c(2902)) (3 + 2 * 2) % 97 else throw Boom("x2908")) % 3] += s2(5, i2900)
            t(r2901[0] + r2901[1] * 2 + r2901[2] * 3)
            intArrayOf(4, 5).forEach { i2913 ->
                t(f3(b2872, b2872++, 2))
            }
        }
    }
    return 24
}
suspend fun f25(): Int {
    t(sn(2920).let { if (it == null) throw Boom("x2923"); it + 9 })
    val o2925 = box(2925)
    o2925.v += g((if (c(2927)) 0 else return p(2930)), run { if (c(2932)) return@run 4; p(2934) })
    o2925.w[(sn(2937) ?: throw Boom("x2940")) % 3] += f2(g(p(2943), s(2942)), (7 + p(2946) * 2) % 97).toLong()
    t(o2925.v); t(o2925.w[0] + o2925.w[1] + o2925.w[2])
    val o2947 = box(2947)
    o2947.v += g(p(2949).toLong(), 1).toInt()
    o2947.w[run { if (c(2951)) return@run p(2952); 8 } % 3] += (if (c(2954) && (sn(2957) ?: p(2958)) > (n(2959) ?: return p(2964))) early(6) { x2965 -> f2(x2965, p(2967)) } else box(2968).sput(0).v).toLong()
    t(o2947.v); t(o2947.w[0] + o2947.w[1] + o2947.w[2])
    if (c(2970)) {
        val o2971 = box(2971)
        o2971.v = s2(box(2973).sput(p(2974)).v, g(p(2976), p(2977)))
        o2971.w[sn(2980).let { if (it == null) return 8; it + p(2985) } % 3] += (if (c(2986)) p(2987) else return 5).toLong()
        t(o2971.v); t(o2971.w[0] + o2971.w[1] + o2971.w[2])
        var i2991 = 0
        l2991@ while (i2991++ < 2) {
            l2992@ for (i2992 in 0..g(i2991, i2991) % 3) {
                val a2996 = (n(2998) ?: continue@l2991)
                val a3003 = (if (c(3004)) (p(3006) + i2992 * 2) % 97 else f2(i2992, p(3010)))
                t((when ((try { i2992 } catch (e: Boom) { t(e.message); a3003 }) % 3) { 0 -> (n(3017) ?: break@l2991); 1 -> (n(3022) ?: a3003); else -> return 1 }))
            }
            val r3028 = IntArray(3)
            r3028[box(3029).put((n(3031) ?: continue@l2991), g(p(3036).toLong(), 4).toInt()).v % 3] += early(n(3039)!!) { x3038 -> f2(x3038, f3(p(3041), i2991, p(3043))) }
            t(r3028[0] + r3028[1] * 2 + r3028[2] * 3)
            val r3044 = IntArray(3)
            r3044[(n(3046) ?: continue@l2991) % 3] += (try { "${p(3052)}-${6}".length } catch (e: Boom) { t(e.message); n(3054)!! })
            t(r3044[0] + r3044[1] * 2 + r3044[2] * 3)
        }
    } else {
        val o3055 = box(3055)
        o3055.v = run { if (c(3056)) return@run 4; p(3058) }
        o3055.w[box(3059).sput(p(3060)).v % 3] += (if (c(3061)) 3 else return p(3064)).toLong()
        t(o3055.v); t(o3055.w[0] + o3055.w[1] + o3055.w[2])
    }
    return 25
}
suspend fun f26(): Int {
    t((if (c(3067)) "${7}-${p(3070)}".length else s(3071)))
    intArrayOf(4, 5).forEach { i3072 ->
        l3073@ for (i3073 in 2 downTo 1) {
            val o3076 = box(3076)
            o3076.v = (try { listOf(2, 1).last() } catch (e: Boom) { t(e.message); (7 + p(3083) * 2) % 97 })
            o3076.w[box(3084).sput(n(3085)!!).v % 3] += (if (c(3086)) 5 else p(3088)).toLong()
            t(o3076.v); t(o3076.w[0] + o3076.w[1] + o3076.w[2])
            var i3089 = 0
            l3089@ while (i3089++ < 3) {
                require(c(3090) || c(3091)) { t(9); 1 }
            }
            t(f3(n(3093)!!, (n(3095) ?: 7), box(3098).sput(2).v))
        }
        t(g(intArrayOf(i3072, i3072)[p(3105) % 2], s2(p(3107), p(3108))))
        if (c(3109)) {
            l3110@ for (i3110 in 1..3) {
                val r3118 = IntArray(3)
                r3118[run { if (c(3119)) return@run intArrayOf(i3110, i3110)[8 % 2]; run { if (c(3124)) return@run i3110; i3110 } } % 3] = (if (c(3127) && Pair(i3072, i3072).second > (n(3131) ?: return i3110)) run { if (c(3137)) return@run i3072; i3110 } else sn(3142).let { if (it == null) continue@l3110; it + 4 })
                t(r3118[0] + r3118[1] * 2 + r3118[2] * 3)
                var b3147 = (when (s2(i3110, p(3151)) % 3) { 0 -> (try { p(3153) } catch (e: Boom) { t(e.message); 3 }); 1 -> run { if (c(3155)) return@run p(3156); i3072 }; else -> throw Boom("x3160") })
            }
            var b3162 = run { if (c(3163)) return@run p(3164); i3072 }
        } else {
            require(c(3166) || c(3167)) { t(9); 1 }
        }
    }
    val o3167 = box(3167)
    o3167.v = s(3168)
    o3167.w[box(3169).sput(g(4, s(3170))).v % 3] += n(3172)!!.toLong()
    t(o3167.v); t(o3167.w[0] + o3167.w[1] + o3167.w[2])
    val a3173 = early(Pair(9, 3).second) { x3174 -> f2(x3174, (if (c(3178)) p(3179) else return 2)) }
    return 26
}
val f27: suspend () -> Int = f27@{
    val o3183 = box(3183)
    o3183.v += run { if (c(3184)) return@run Pair(0, p(3187)).second; f2(p(3189), 4) }
    o3183.w[(sn(3193) ?: return@f27 p(3194)) % 3] += box(3197).sput(9).v.toLong()
    t(o3183.v); t(o3183.w[0] + o3183.w[1] + o3183.w[2])
    var b3199 = chk(c(3200), p(3201)) { "m3200" }
    if (c(3202)) {
        var i3203 = 0
        l3203@ while (i3203++ < 2) {
            b3199 += (when ((n(3207) ?: break@l3203) % 3) { 0 -> g(p(3213).toLong(), p(3214)).toInt(); 1 -> (if (c(3215)) 8 else throw Boom("x3219")); else -> throw Boom("x3222") })
            val a3224 = listOf(g(p(3227).toLong(), b3199).toInt(), (if (c(3229)) 4 else b3199)).last()
            val a3232 = (n(3234) ?: a3224)
        }
        l3237@ for (i3237 in 0..Pair(p(3239), b3199).second % 3) {
            val o3241 = box(3241)
            o3241.v = box(3242).sput(i3237).v
            o3241.w[n(3245).let { if (it == null) throw Boom("x3249"); it + i3237 } % 3] += (n(3253) ?: return@f27 p(3256)).toLong()
            t(o3241.v); t(o3241.w[0] + o3241.w[1] + o3241.w[2])
        }
        l3258@ for (i3258 in 0..s2(b3199, 4) % 3) {
            b3199 = (when (p(3264) % 3) { 0 -> i3258; 1 -> i3258; else -> throw Boom("x3269") })
        }
    } else {
        if (c(3270)) {
            if (c(3271)) {
                require(c(3272) || c(3273)) { t(9); 1 }
            } else {
                require(c(3273) || c(3274))
            }
        } else {
            val a3274 = listOf(g(p(3277).toLong(), 3).toInt(), s(3279)).last()
        }
    }
    repeat(3) { i3280 ->
        intArrayOf(4, 5).forEach { i3281 ->
            l3282@ for (i3282 in 1..3) {
                val o3286 = box(3286)
                o3286.v = intArrayOf(f2(b3199, run { b3199 = i3280; b3199 + 1 }), (n(3291) ?: throw Boom("x3294")))[f3(i3281, p(3297), 8) % 2]
                o3286.w[intArrayOf(chk(c(3300), p(3301)) { "m3300" }, V(i3280).plus2(8, b3199))[Pair(p(3307), i3281).second % 2] % 3] += (box(3310).put(i3280, b3199).v + "${i3281}-${b3199}".length * 2) % 97.toLong()
                t(o3286.v); t(o3286.w[0] + o3286.w[1] + o3286.w[2])
            }
        }
    }
    27
}
suspend fun f28(): Int {
    try {
        t(s2(p(3319), 1))
        try {
            l3322@ for (i3322 in intArrayOf(3, 4)) {
                val a3327 = chk(c(3328), "${p(3330)}-${4}".length) { "m3328" }
                t(sn(3335).let { if (it == null) break@l3322; it + i3322 })
                val a3340 = (try { a3327 } catch (e: Boom) { t(e.message); i3322 })
            }
        } catch (e: Boom) { t(e.message) }
    } catch (e: Boom) { t(e.message) } finally { t("f3316") }
    val a3344 = s2((try { 3 } catch (e: Boom) { t(e.message); p(3348) }), (try { 7 } catch (e: Boom) { t(e.message); 8 }))
    try {
        check(c(3353) || c(3354))
        t(box(3355).put((if (c(3356) && 1 > (sn(3359) ?: throw Boom("x3362"))) p(3363) else 2), s2(p(3366), p(3367))).v)
    } catch (e: Boom) { t(e.message) } finally { t("f3352") }
    val r3368 = IntArray(3)
    r3368[(s(3370) + (try { a3344 } catch (e: Boom) { t(e.message); a3344 }) * 2) % 97 % 3] = intArrayOf(g(a3344, s(3375)), g(p(3378), s(3377)))[s2(a3344, p(3381)) % 2]
    t(r3368[0] + r3368[1] * 2 + r3368[2] * 3)
    return 28
}
suspend fun f29(): Int {
    l3382@ for (i3382 in listOf(1, 2)) {
        val a3387 = early(0) { x3388 -> f2(x3388, i3382) }
        try {
            val a3392 = chk(c(3393), f3(i3382, a3387, 4)) { "m3393" }
        } catch (e: Boom) { t(e.message) }
        l3398@ for (i3398 in 2 downTo 1) {
            if (c(3401)) {
                val a3402 = "${box(3404).put(i3382, p(3406)).v}-${(if (c(3407)) p(3408) else throw Boom("x3411"))}".length
            } else {
                var b3412 = early(i3398) { x3413 -> f2(x3413, 7) }
            }
            l3416@ for (i3416 in intArrayOf(3, 4)) {
                var b3420 = n(3422).let { if (it == null) continue@l3398; it + i3382 }
            }
        }
    }
    l3428@ for (i3428 in 0 until 2) {
        times(3) { i3432 ->
            try {
                val r3434 = IntArray(3)
                r3434[n(3436).let { if (it == null) return 4; it + p(3441) } % 3] = g(i3428, 4)
                t(r3434[0] + r3434[1] * 2 + r3434[2] * 3)
                t((n(3447) ?: return i3428))
            } catch (e: Boom) { t(e.message) }
        }
    }
    l3451@ for (i3451 in 0 until 2) {
        if (c(3457)) {
            if (c(3458)) {
                check(c(3459) || c(3460))
                var b3460 = early(f2(p(3463), 4)) { x3461 -> f2(x3461, f2(8, 8)) }
            } else {
                val r3468 = IntArray(3)
                r3468[early(f3(5, p(3472), p(3473))) { x3469 -> f2(x3469, Pair(p(3475), p(3476)).second) } % 3] = run { if (c(3477)) return@run (if (c(3478)) p(3479) else throw Boom("x3482")); intArrayOf(p(3484), p(3485))[p(3486) % 2] }
                t(r3468[0] + r3468[1] * 2 + r3468[2] * 3)
            }
            val o3487 = box(3487)
            o3487.v += (i3451 + i3451 * 2) % 97
            o3487.w[(if (c(3491)) p(3492) else i3451) % 3] += (try { i3451 } catch (e: Boom) { t(e.message); i3451 }).toLong()
            t(o3487.v); t(o3487.w[0] + o3487.w[1] + o3487.w[2])
        } else {
            intArrayOf(4, 5).forEach { i3497 ->
                val a3498 = (n(3500) ?: return 9)
                val a3505 = chk(c(3506), i3451) { "m3506" }
                val a3508 = (try { 7 } catch (e: Boom) { t(e.message); i3451 })
            }
        }
        var b3512 = (if (c(3513)) i3451 else throw Boom("x3517"))
        t((if (c(3519)) f2(b3512, run { b3512 = i3451; b3512 + 1 }) else continue@l3451))
    }
    intArrayOf(4, 5).forEach { i3526 ->
        t("${p(3529)}-${p(3530)}".length)
        times(3) { i3531 ->
            val a3532 = intArrayOf((try { 0 } catch (e: Boom) { t(e.message); i3531 }), f2(7, i3526))[(n(3541) ?: throw Boom("x3544")) % 2]
        }
        if (c(3545)) {
            l3546@ for (i3546 in 1..3) {
                val a3554 = V(Pair(8, i3526).second).plus2(chk(c(3559), i3526) { "m3559" }, f2(6, p(3563)))
                val a3564 = (try { p(3566) } catch (e: Boom) { t(e.message); 3 })
            }
            times(3) { i3568 ->
                val a3569 = Pair(i3568, 4).second
            }
        } else {
            t(chk(c(3574), i3526) { "m3574" })
        }
    }
    pause()
    return 29
}
suspend fun f30(): Int {
    l3576@ for (i3576 in intArrayOf(3, 4)) {
        var b3583 = g(i3576.toLong(), 0).toInt()
        t(g(Pair(b3583, 8).second.toLong(), listOf(b3583, i3576).last()).toInt())
    }
    val o3595 = box(3595)
    o3595.v += box(3596).sput(intArrayOf(p(3598), p(3599))[1 % 2]).v
    o3595.w[(n(3602) ?: 8) % 3] += f2(box(3606).put(p(3607), p(3608)).v, "${p(3610)}-${9}".length).toLong()
    t(o3595.v); t(o3595.w[0] + o3595.w[1] + o3595.w[2])
    if (c(3612)) {
        var b3613 = (if (c(3614) && (p(3616) + 5 * 2) % 97 > (n(3618) ?: throw Boom("x3622"))) (sn(3626) ?: throw Boom("x3629")) else s(3630))
    } else {
        intArrayOf(4, 5).forEach { i3631 ->
            var b3632 = (n(3634) ?: return i3631)
        }
    }
    val a3640 = (if (c(3641) && g(1, 4) > (n(3645) ?: return 8)) (when (8 % 3) { 0 -> 8; 1 -> 1; else -> return 4 }) else s2(p(3659), p(3660)))
    return 30
}
val f31: suspend () -> Int = f31@{
    val a3661 = s2(2, 2)
    times(3) { i3665 ->
        val a3666 = (n(3668) ?: return@f31 i3665)
        times(2) { i3672 ->
            l3673@ for (i3673 in listOf(1, 2)) {
                t(listOf(i3672, a3666).last())
            }
            t(g(8, a3666))
        }
        try {
            l3687@ for (i3687 in listOf(1, 2)) {
                t(g(n(3693)!!, (n(3695) ?: return@f31 a3661)))
                val o3699 = box(3699)
                o3699.v = (n(3701) ?: continue@l3687)
                o3699.w[n(3707).let { if (it == null) return@f31 i3687; it + a3661 } % 3] += "${i3665}-${i3665}".length.toLong()
                t(o3699.v); t(o3699.w[0] + o3699.w[1] + o3699.w[2])
            }
            t(n(3718).let { if (it == null) return@f31 i3665; it + a3666 })
        } catch (e: Boom) { t(e.message) }
    }
    l3723@ for (i3723 in 0..f2(p(3725), p(3726)) % 3) {
        if (c(3727)) {
            t(box(3729).sput(i3723).v)
            require(c(3731) || c(3732)) { t(9); 1 }
        } else {
            l3732@ for (i3732 in listOf(1, 2)) {
                var b3736 = (n(3738) ?: return@f31 i3723)
                var b3743 = (try { (if (c(3745) && a3661 > (n(3747) ?: return@f31 i3723)) p(3751) else 3) } catch (e: Boom) { t(e.message); f2(p(3754), 4) })
            }
        }
        t((sn(3759) ?: throw Boom("x3762")))
        val a3764 = (try { 3 } catch (e: Boom) { t(e.message); 5 })
    }
    l3768@ for (i3768 in 3 downTo 1) {
        l3770@ for (i3770 in 3 downTo 1) {
            val a3774 = (n(3776) ?: continue@l3770)
        }
        t(n(3781)!!)
        l3782@ for (i3782 in 1..3) {
            l3785@ for (i3785 in 0 until 3) {
                val a3790 = early(intArrayOf(i3782, 6)[a3661 % 2]) { x3791 -> f2(x3791, run { if (c(3796)) return@run a3661; p(3798) }) }
                require(c(3799) || c(3800))
            }
            val a3800 = n(3802).let { if (it == null) break@l3782; it + 6 }
            repeat(2) { i3807 ->
                var b3808 = (n(3810) ?: return@f31 i3782)
                check(c(3814) || c(3815))
                var b3815 = f3(b3808, b3808++, listOf(6, 0).last())
            }
        }
    }
    31
}
suspend fun f32(): Int {
    intArrayOf(4, 5).forEach { i3820 ->
        val o3821 = box(3821)
        o3821.v += g(p(3823).toLong(), 8).toInt()
        o3821.w[s2(s2(p(3827), i3820), s(3829)) % 3] += n(3831).let { if (it == null) return 8; it + i3820 }.toLong()
        t(o3821.v); t(o3821.w[0] + o3821.w[1] + o3821.w[2])
        if (c(3838)) {
            try {
                require(c(3840) || c(3841)) { t(9); 1 }
                val a3841 = (if (c(3842)) i3820 else throw Boom("x3846"))
            } catch (e: Boom) { t(e.message) }
            l3847@ for (i3847 in 2 downTo 1) {
                var b3851 = run { if (c(3852)) return@run g(i3847, i3820); (when (i3820 % 3) { 0 -> p(3858); 1 -> 9; else -> break@l3847 }) }
                t(n(3864)!!)
            }
            check(c(3865) || c(3866))
        } else {
            if (c(3866)) {
                t((n(3869) ?: V(4).plus2(p(3873), 4)))
            } else {
                val a3875 = g(7.toLong(), i3820).toInt()
            }
        }
    }
    var i3879 = 0
    l3879@ while (i3879++ < 2) {
        val o3880 = box(3880)
        o3880.v += n(3881)!!
        o3880.w[(if (c(3882)) listOf(i3879, p(3885)).last() else early(i3879) { x3886 -> f2(x3886, i3879) }) % 3] += (n(3890) ?: continue@l3879).toLong()
        t(o3880.v); t(o3880.w[0] + o3880.w[1] + o3880.w[2])
        t(chk(c(3896), s2(i3879, p(3899))) { "m3896" })
    }
    times(2) { i3900 ->
        val a3901 = n(3902)!!
    }
    t(early(6) { x3904 -> f2(x3904, p(3906)) })
    return 32
}
suspend fun f33(): Int {
    var b3907 = n(3909).let { if (it == null) throw Boom("x3913"); it + 2 }
    try {
        if (c(3916)) {
            if (c(3917)) {
                b3907 = listOf(n(3921).let { if (it == null) return 3; it + b3907 }, sn(3929).let { if (it == null) throw Boom("x3932"); it + p(3933) }).last()
            } else {
                val o3934 = box(3934)
                o3934.v += (n(3936) ?: throw Boom("x3940"))
                o3934.w["${b3907}-${p(3944)}".length % 3] += run { if (c(3945)) return@run b3907; b3907 }.toLong()
                t(o3934.v); t(o3934.w[0] + o3934.w[1] + o3934.w[2])
            }
            l3948@ for (i3948 in listOf(1, 2)) {
                val a3954 = (n(3956) ?: break@l3948)
            }
            t((if (c(3961)) n(3962)!! else g(b3907.toLong(), p(3965)).toInt()))
        } else {
            try {
                val a3967 = intArrayOf((1 + b3907 * 2) % 97, g(1.toLong(), b3907).toInt())[s(3975) % 2]
            } catch (e: Boom) { t(e.message) }
        }
        var b3976 = f3("${p(3979)}-${b3907}".length, (try { 8 } catch (e: Boom) { t(e.message); p(3983) }), s(3984))
        var b3985 = (n(3987) ?: n(3989)!!)
    } catch (e: Boom) { t(e.message) }
    l3990@ for (i3990 in 0..box(3991).sput(4).v % 3) {
        if (c(3993)) {
            t((try { i3990 } catch (e: Boom) { t(e.message); b3907 }))
        } else {
            t((n(4000) ?: continue@l3990))
        }
        l4005@ for (i4005 in intArrayOf(3, 4)) {
            val o4008 = box(4008)
            o4008.v = (b3907 + i4005 * 2) % 97
            o4008.w[g(g(i4005.toLong(), 5).toInt(), (i3990 + 0 * 2) % 97) % 3] += s2(5, 4).toLong()
            t(o4008.v); t(o4008.w[0] + o4008.w[1] + o4008.w[2])
        }
    }
    check(c(4022) || c(4023)) { t(9); 1 }
    return 33
}
suspend fun f34(): Int {
    var b4023 = (when (f3(3, p(4027), 2) % 3) { 0 -> s2(6, 9); 1 -> box(4032).sput(p(4033)).v; else -> return p(4037) })
    l4038@ for (i4038 in 0..g(b4023, s(4039)) % 3) {
        if (c(4041)) {
            if (c(4042)) {
                val a4043 = (try { V(b4023).plus2(b4023, 0) } catch (e: Boom) { t(e.message); g(b4023, i4038) })
                b4023 = (if (c(4053)) p(4054) else throw Boom("x4057"))
                t(chk(c(4059), box(4060).put(b4023, p(4062)).v) { "m4059" })
            } else {
                t(n(4065).let { if (it == null) return 2; it + p(4070) })
            }
            l4071@ for (i4071 in 3 downTo 1) {
                val o4074 = box(4074)
                o4074.v += f3(6, p(4077), b4023)
                o4074.w[Pair((if (c(4080)) b4023 else b4023), (if (c(4083) && b4023 > (n(4085) ?: return i4071)) i4038 else b4023)).second % 3] += early(f2(9, 1)) { x4091 -> f2(x4091, (9 + p(4097) * 2) % 97) }.toLong()
                t(o4074.v); t(o4074.w[0] + o4074.w[1] + o4074.w[2])
                val o4098 = box(4098)
                o4098.v += run { if (c(4099)) return@run g(b4023, p(4102)); g(p(4104).toLong(), p(4105)).toInt() }
                o4098.w[f2(p(4107), 1) % 3] += g(p(4110).toLong(), 1).toInt().toLong()
                t(o4098.v); t(o4098.w[0] + o4098.w[1] + o4098.w[2])
            }
            var b4112 = V(i4038).plus2(i4038, p(4116))
        } else {
            l4117@ for (i4117 in 0..(if (c(4118)) p(4119) else throw Boom("x4122")) % 3) {
                val r4123 = IntArray(3)
                r4123[intArrayOf(early(p(4126)) { x4125 -> f2(x4125, i4038) }, (try { 1 } catch (e: Boom) { t(e.message); i4117 }))[(if (c(4131)) p(4132) else throw Boom("x4135")) % 2] % 3] += (if (c(4136)) i4117 else break@l4117)
                t(r4123[0] + r4123[1] * 2 + r4123[2] * 3)
                t(V(b4023).plus2(p(4144), 2))
                t(f2(b4023, i4038))
            }
        }
        t(g((if (c(4152)) 6 else b4023).toLong(), f2(b4023, run { b4023 = i4038; b4023 + 1 })).toInt())
        if (c(4157)) {
            if (c(4158)) {
                var b4159 = f3(n(4162).let { if (it == null) continue@l4038; it + p(4166) }, (try { b4023 } catch (e: Boom) { t(e.message); i4038 }), early(i4038) { x4170 -> f2(x4170, 3) })
                t(run { if (c(4174)) return@run (try { i4038 } catch (e: Boom) { t(e.message); b4023 }); "${4}-${b4023}".length })
            } else {
                t(early(p(4183)) { x4182 -> f2(x4182, b4023) })
            }
            val a4185 = (n(4187) ?: return i4038)
        } else {
            val r4192 = IntArray(3)
            r4192[run { if (c(4193)) return@run i4038; b4023 } % 3] = listOf(V(i4038).plus2(p(4199), b4023), n(4202).let { if (it == null) break@l4038; it + b4023 }).last()
            t(r4192[0] + r4192[1] * 2 + r4192[2] * 3)
        }
    }
    val a4207 = (if (c(4208) && b4023 > (sn(4211) ?: throw Boom("x4214"))) 4 else p(4216))
    t(box(4218).put(sn(4221).let { if (it == null) return b4023; it + 4 }, g(a4207, a4207)).v)
    return 34
}
val f35: suspend () -> Int = f35@{
    if (c(4229)) {
        var i4230 = 0
        l4230@ while (i4230++ < 2) {
            val r4231 = IntArray(3)
            r4231[g(g(0.toLong(), p(4235)).toInt().toLong(), early(i4230) { x4236 -> f2(x4236, i4230) }).toInt() % 3] += (n(4240) ?: return@f35 p(4242))
            t(r4231[0] + r4231[1] * 2 + r4231[2] * 3)
            t(n(4245)!!)
        }
        l4246@ for (i4246 in 1..2) {
            l4254@ for (i4254 in 2 downTo 1) {
                var b4258 = (if (c(4259)) 4 else p(4261))
                t((n(4264) ?: 3))
                b4258 += Pair(early(i4254) { x4268 -> f2(x4268, p(4270)) }, (try { i4246 } catch (e: Boom) { t(e.message); p(4273) })).second
            }
        }
        l4274@ for (i4274 in 2 downTo 1) {
            val o4278 = box(4278)
            o4278.v = early(3) { x4279 -> f2(x4279, p(4281)) }
            o4278.w[n(4282)!! % 3] += n(4284).let { if (it == null) throw Boom("x4287"); it + i4274 }.toLong()
            t(o4278.v); t(o4278.w[0] + o4278.w[1] + o4278.w[2])
            require(c(4290) || c(4291)) { t(9); 1 }
        }
    } else {
        val a4291 = run { if (c(4292)) return@run f2(p(4294), p(4295)); (if (c(4296)) p(4297) else return@f35 p(4298)) }
    }
    l4301@ for (i4301 in 0..f2(p(4303), 5) % 3) {
        if (c(4305)) {
            repeat(3) { i4306 ->
                val a4307 = (n(4309) ?: continue@l4301)
            }
            l4314@ for (i4314 in 3 downTo 1) {
                val o4318 = box(4318)
                o4318.v = Pair(i4301, i4301).second
                o4318.w[g((if (c(4323)) i4301 else i4301), f3(p(4327), p(4328), i4301)) % 3] += "${chk(c(4331), i4301) { "m4331" }}-${(if (c(4333) && p(4334) > (n(4335) ?: throw Boom("x4338"))) 8 else i4314)}".length.toLong()
                t(o4318.v); t(o4318.w[0] + o4318.w[1] + o4318.w[2])
                t(V((when (i4314 % 3) { 0 -> i4301; 1 -> i4314; else -> break@l4314 })).plus2("${0}-${4}".length, chk(c(4353), i4314) { "m4353" }))
                val o4355 = box(4355)
                o4355.v = V(i4314).plus2(i4314, i4314)
                o4355.w[g(box(4361).put(7, i4301).v.toLong(), (if (c(4364)) i4301 else break@l4314)).toInt() % 3] += g(g(i4301, i4314).toLong(), box(4373).put(p(4374), 2).v).toInt().toLong()
                t(o4355.v); t(o4355.w[0] + o4355.w[1] + o4355.w[2])
            }
        } else {
            val a4376 = n(4378).let { if (it == null) return@f35 i4301; it + 8 }
        }
        l4384@ for (i4384 in 0 until 2) {
            repeat(2) { i4389 ->
                t((g(i4389.toLong(), p(4394)).toInt() + listOf(p(4396), i4389).last() * 2) % 97)
                val o4398 = box(4398)
                o4398.v = n(4399)!!
                o4398.w[g(4.toLong(), 6).toInt() % 3] += early(g(4.toLong(), p(4406)).toInt()) { x4403 -> f2(x4403, listOf(i4301, p(4409)).last()) }.toLong()
                t(o4398.v); t(o4398.w[0] + o4398.w[1] + o4398.w[2])
            }
            t((n(4412) ?: continue@l4301))
            val a4416 = chk(c(4417), 5) { "m4417" }
        }
        try {
            if (c(4420)) {
                val a4421 = f3(i4301, i4301, i4301)
                var b4426 = Pair(6, a4421).second
            } else {
                val o4430 = box(4430)
                o4430.v = (try { (3 + p(4434) * 2) % 97 } catch (e: Boom) { t(e.message); f3(p(4436), 3, 4) })
                o4430.w["${(n(4441) ?: return@f35 5)}-${n(4446).let { if (it == null) return@f35 p(4448); it + 2 }}".length % 3] += (n(4452) ?: n(4454).let { if (it == null) return@f35 p(4456); it + 7 }).toLong()
                t(o4430.v); t(o4430.w[0] + o4430.w[1] + o4430.w[2])
            }
            if (c(4459)) {
                t(run { if (c(4461)) return@run (if (c(4462)) p(4463) else p(4464)); g(i4301.toLong(), 0).toInt() })
            } else {
                var b4468 = "${f2(6, i4301)}-${(if (c(4473)) i4301 else throw Boom("x4477"))}".length
            }
        } catch (e: Boom) { t(e.message) } finally { t("f4419") }
    }
    if (c(4478)) {
        check(c(4479) || c(4480)) { t(9); 1 }
    } else {
        if (c(4480)) {
            if (c(4481)) {
                var b4482 = (when (p(4484) % 3) { 0 -> 3; 1 -> p(4486); else -> return@f35 p(4488) })
                val a4490 = f2(b4482, run { b4482 = intArrayOf(p(4493), 3)[b4482 % 2]; b4482 + 1 })
                t((if (c(4497) && a4490 > (n(4499) ?: return@f35 p(4501))) a4490 else 7))
            } else {
                val r4505 = IntArray(3)
                r4505[Pair(p(4507), 3).second % 3] += Pair(2, p(4511)).second
                t(r4505[0] + r4505[1] * 2 + r4505[2] * 3)
            }
            check(c(4512) || c(4513)) { t(9); 1 }
        } else {
            var b4513 = (n(4515) ?: return@f35 p(4517))
        }
    }
    intArrayOf(4, 5).forEach { i4519 ->
        try {
            t((if (c(4522)) i4519 else 6))
            l4525@ for (i4525 in intArrayOf(3, 4)) {
                val a4530 = (n(4532) ?: continue@l4525)
                check(c(4536) || c(4537)) { t(9); 1 }
            }
            if (c(4537)) {
                check(c(4538) || c(4539)) { t(9); 1 }
                t((n(4541) ?: return@f35 9))
            } else {
                val a4545 = g((when (i4519 % 3) { 0 -> 2; 1 -> 5; else -> throw Boom("x4553") }).toLong(), intArrayOf(9, 1)[p(4557) % 2]).toInt()
            }
        } catch (e: Boom) { t(e.message) }
        var i4558 = 0
        l4558@ while (i4558++ < 2) {
            if (c(4559)) {
                var b4560 = (p(4562) + i4558 * 2) % 97
                var b4564 = (try { i4558 } catch (e: Boom) { t(e.message); i4558 })
                b4564 = g(g(p(4571), b4564), run { if (c(4573)) return@run i4519; 1 })
            } else {
                val o4576 = box(4576)
                o4576.v = g(i4519, i4519)
                o4576.w[((try { i4519 } catch (e: Boom) { t(e.message); p(4583) }) + early(5) { x4584 -> f2(x4584, i4558) } * 2) % 97 % 3] += f3(run { if (c(4588)) return@run p(4589); i4558 }, Pair(i4558, 9).second, (when (p(4595) % 3) { 0 -> p(4596); 1 -> i4519; else -> continue@l4558 })).toLong()
                t(o4576.v); t(o4576.w[0] + o4576.w[1] + o4576.w[2])
            }
        }
        if (c(4601)) {
            var i4602 = 0
            l4602@ while (i4602++ < 2) {
                val o4603 = box(4603)
                o4603.v += n(4604)!!
                o4603.w[g(f3(p(4607), p(4608), i4519).toLong(), (n(4611) ?: break@l4602)).toInt() % 3] += (g(i4602.toLong(), p(4618)).toInt() + n(4619)!! * 2) % 97.toLong()
                t(o4603.v); t(o4603.w[0] + o4603.w[1] + o4603.w[2])
            }
            if (c(4620)) {
                var b4621 = listOf(i4519, i4519).last()
            } else {
                val r4625 = IntArray(3)
                r4625[listOf(chk(c(4627), 1) { "m4627" }, box(4629).put(p(4630), p(4631)).v).last() % 3] += (p(4633) + p(4634) * 2) % 97
                t(r4625[0] + r4625[1] * 2 + r4625[2] * 3)
            }
        } else {
            l4635@ for (i4635 in 0..(n(4637) ?: return@f35 p(4639)) % 3) {
                val o4641 = box(4641)
                o4641.v = (try { 1 } catch (e: Boom) { t(e.message); i4635 })
                o4641.w[(if (c(4645)) run { if (c(4646)) return@run i4519; i4519 } else g(i4519.toLong(), i4519).toInt()) % 3] += run { if (c(4652)) return@run (n(4654) ?: 5); "${i4519}-${i4635}".length }.toLong()
                t(o4641.v); t(o4641.w[0] + o4641.w[1] + o4641.w[2])
            }
        }
    }
    35
}
suspend fun f36(): Int {
    l4659@ for (i4659 in 3 downTo 1) {
        try {
            val a4664 = box(4665).put(p(4666), p(4667)).v
        } catch (e: Boom) { t(e.message) }
        if (c(4668)) {
            var b4669 = (n(4671) ?: throw Boom("x4675"))
            val r4676 = IntArray(3)
            r4676[s2((try { i4659 } catch (e: Boom) { t(e.message); p(4680) }), (if (c(4681) && b4669 > (n(4683) ?: throw Boom("x4687"))) p(4688) else i4659)) % 3] = f2(4, 3)
            t(r4676[0] + r4676[1] * 2 + r4676[2] * 3)
        } else {
            intArrayOf(4, 5).forEach { i4693 ->
                val o4694 = box(4694)
                o4694.v = n(4695)!!
                o4694.w[f2(p(4697), i4693) % 3] += n(4699)!!.toLong()
                t(o4694.v); t(o4694.w[0] + o4694.w[1] + o4694.w[2])
            }
        }
        var i4700 = 0
        l4700@ while (i4700++ < 2) {
            require(c(4701) || c(4702)) { t(9); 1 }
        }
    }
    l4702@ for (i4702 in 0..g(4, p(4705)) % 3) {
        val a4706 = (n(4708) ?: return 9)
    }
    l4712@ for (i4712 in 2 downTo 1) {
        var b4716 = f2(n(4719).let { if (it == null) return i4712; it + i4712 }, g(i4712, 4))
    }
    l4727@ for (i4727 in 2 downTo 1) {
        val a4734 = box(4735).put(g(i4727.toLong(), p(4738)).toInt(), listOf(0, i4727).last()).v
    }
    return 36
}
suspend fun f37(): Int {
    if (c(4742)) {
        var b4743 = listOf(p(4745), p(4746)).last()
    } else {
        val o4747 = box(4747)
        o4747.v += (intArrayOf(1, 9)[p(4752) % 2] + Pair(p(4754), p(4755)).second * 2) % 97
        o4747.w["${p(4757)}-${6}".length % 3] += (when (9 % 3) { 0 -> p(4761); 1 -> p(4762); else -> return p(4763) }).toLong()
        t(o4747.v); t(o4747.w[0] + o4747.w[1] + o4747.w[2])
    }
    val o4766 = box(4766)
    o4766.v = g(f2(5, 5).toLong(), (if (c(4771)) p(4772) else p(4773))).toInt()
    o4766.w[g(p(4775).toLong(), 9).toInt() % 3] += (when ((if (c(4778) && p(4779) > (n(4780) ?: throw Boom("x4784"))) 5 else p(4786)) % 3) { 0 -> box(4787).sput(5).v; 1 -> (if (c(4789)) p(4790) else return p(4791)); else -> return 4 }).toLong()
    t(o4766.v); t(o4766.w[0] + o4766.w[1] + o4766.w[2])
    var b4798 = g(g(p(4801).toLong(), 0).toInt(), s(4799))
    l4803@ for (i4803 in listOf(1, 2)) {
        l4807@ for (i4807 in 0 until 3) {
            val r4810 = IntArray(3)
            r4810[n(4812).let { if (it == null) continue@l4803; it + b4798 } % 3] = listOf(i4803, i4807).last()
            t(r4810[0] + r4810[1] * 2 + r4810[2] * 3)
        }
        l4821@ for (i4821 in 0 until 3) {
            l4829@ for (i4829 in 1..2) {
                val o4834 = box(4834)
                o4834.v += box(4835).put(i4803, p(4837)).v
                o4834.w[chk(c(4838), (if (c(4839) && i4803 > (n(4841) ?: throw Boom("x4844"))) 8 else i4803)) { "m4838" } % 3] += (if (c(4847)) i4821 else throw Boom("x4851")).toLong()
                t(o4834.v); t(o4834.w[0] + o4834.w[1] + o4834.w[2])
                t(Pair(p(4854), i4829).second)
                val a4856 = f3(b4798, b4798++, i4803)
            }
        }
    }
    return 37
}
suspend fun f38(): Int {
    check(c(4859) || c(4860)) { t(9); 1 }
    l4860@ for (i4860 in intArrayOf(3, 4)) {
        t((n(4867) ?: continue@l4860))
        t(V((if (c(4873)) i4860 else break@l4860)).plus2(listOf(i4860, p(4880)).last(), V(i4860).plus2(7, p(4884))))
        var b4885 = f3(run { if (c(4887)) return@run i4860; i4860 }, (if (c(4890) && i4860 > (n(4892) ?: throw Boom("x4895"))) 5 else 2), (n(4899) ?: continue@l4860))
    }
    try {
        repeat(3) { i4904 ->
            var b4905 = f3(f2(p(4908), i4904), (if (c(4910) && i4904 > (n(4912) ?: throw Boom("x4915"))) p(4916) else 0), f2(p(4919), 5))
            val a4921 = f3(b4905, p(4924), 1)
        }
    } catch (e: Boom) { t(e.message) } finally { t("f4903") }
    val r4926 = IntArray(3)
    r4926[intArrayOf(6, 4)[1 % 2] % 3] += listOf(p(4932), p(4933)).last()
    t(r4926[0] + r4926[1] * 2 + r4926[2] * 3)
    return 38
}
val f39: suspend () -> Int = f39@{
    var i4934 = 0
    l4934@ while (i4934++ < 2) {
        val a4935 = Pair(p(4937), p(4938)).second
        t(g(run { if (c(4941)) return@run p(4942); i4934 }, g(2.toLong(), a4935).toInt()))
        l4947@ for (i4947 in 0 until 3) {
            if (c(4951)) {
                t((if (c(4953)) f2(2, a4935) else (if (c(4957)) a4935 else a4935)))
            } else {
                var b4960 = g(i4934.toLong(), a4935).toInt()
            }
            t((when (g(i4947, i4947) % 3) { 0 -> box(4969).put(a4935, p(4971)).v; 1 -> V(a4935).plus2(4, i4947); else -> break@l4947 }))
            var b4980 = g(intArrayOf(i4934, 6)[a4935 % 2], listOf(p(4987), a4935).last())
        }
    }
    t((n(4991) ?: 4))
    val r4994 = IntArray(3)
    r4994[f3(3, p(4997), 3) % 3] = "${box(5000).sput(p(5001)).v}-${(if (c(5002)) 7 else return@f39 p(5005))}".length
    t(r4994[0] + r4994[1] * 2 + r4994[2] * 3)
    require(c(5007) || c(5008)) { t(9); 1 }
    39
}
suspend fun f40(): Int {
    val r5008 = IntArray(3)
    r5008[V(box(5010).put(0, 2).v).plus2(s2(7, 3), intArrayOf(2, p(5018))[p(5019) % 2]) % 3] += f2(s2(2, 5), n(5024)!!)
    t(r5008[0] + r5008[1] * 2 + r5008[2] * 3)
    l5025@ for (i5025 in 0..sn(5028).let { if (it == null) return p(5029); it + p(5032) } % 3) {
        val r5033 = IntArray(3)
        r5033[(f2(i5025, 4) + (n(5039) ?: continue@l5025) * 2) % 97 % 3] = (i5025 + 1 * 2) % 97
        t(r5033[0] + r5033[1] * 2 + r5033[2] * 3)
        var i5046 = 0
        l5046@ while (i5046++ < 3) {
            check(c(5047) || c(5048))
            val o5048 = box(5048)
            o5048.v = (try { i5025 } catch (e: Boom) { t(e.message); i5025 })
            o5048.w[Pair(i5025, 5).second % 3] += (when (p(5056) % 3) { 0 -> i5025; 1 -> p(5058); else -> return i5046 }).toLong()
            t(o5048.v); t(o5048.w[0] + o5048.w[1] + o5048.w[2])
            l5062@ for (i5062 in intArrayOf(3, 4)) {
                val r5066 = IntArray(3)
                r5066[run { if (c(5067)) return@run p(5068); p(5069) } % 3] += (when (i5025 % 3) { 0 -> 7; 1 -> i5025; else -> return p(5074) })
                t(r5066[0] + r5066[1] * 2 + r5066[2] * 3)
                var b5077 = intArrayOf(listOf(i5025, 6).last(), (n(5083) ?: break@l5025))[run { if (c(5087)) return@run i5046; 6 } % 2]
            }
        }
        val a5090 = (n(5092) ?: continue@l5025)
    }
    var i5096 = 0
    l5096@ while (i5096++ < 2) {
        var i5097 = 0
        l5097@ while (i5097++ < 3) {
            times(3) { i5098 ->
                t((if (c(5100)) (if (c(5101)) i5097 else throw Boom("x5105")) else continue@l5097))
                val o5110 = box(5110)
                o5110.v += g(f2(p(5113), i5097).toLong(), box(5115).put(3, i5097).v).toInt()
                o5110.w[box(5118).put(Pair(i5098, i5096).second, (if (c(5122)) i5098 else 7)).v % 3] += (n(5126) ?: continue@l5097).toLong()
                t(o5110.v); t(o5110.w[0] + o5110.w[1] + o5110.w[2])
                var b5130 = n(5132).let { if (it == null) return i5096; it + 9 }
            }
            if (c(5137)) {
                var b5138 = f2(Pair(i5097, i5096).second, g(7, i5096))
                val r5146 = IntArray(3)
                r5146[f2((i5097 + p(5150) * 2) % 97, box(5151).put(i5097, i5097).v) % 3] += f2(b5138, run { b5138 = p(5155); b5138 + 1 })
                t(r5146[0] + r5146[1] * 2 + r5146[2] * 3)
                b5138 = intArrayOf((i5096 + i5097 * 2) % 97, n(5162).let { if (it == null) return 3; it + i5097 })[(n(5168) ?: continue@l5097) % 2]
            } else {
                t((n(5174) ?: return i5096))
            }
        }
    }
    val a5179 = s(5180)
    return 40
}
suspend fun f41(): Int {
    try {
        require(c(5182) || c(5183))
    } catch (e: Boom) { t(e.message) } finally { t("f5181") }
    try {
        val a5184 = (try { p(5186) } catch (e: Boom) { t(e.message); p(5187) })
        times(2) { i5188 ->
            var b5189 = box(5190).put(box(5191).put(a5184, 1).v, (n(5195) ?: throw Boom("x5198"))).v
            l5199@ for (i5199 in listOf(1, 2)) {
                val a5202 = (try { g(b5189.toLong(), i5188).toInt() } catch (e: Boom) { t(e.message); g(0.toLong(), 1).toInt() })
                t(run { if (c(5211)) return@run f2(b5189, run { b5189 = a5202; b5189 + 1 }); "${i5188}-${b5189}".length })
                var b5217 = (if (c(5218) && (n(5220) ?: return 5) > (n(5224) ?: return i5199)) g(a5202, b5189) else intArrayOf(i5199, i5199)[b5189 % 2])
            }
            repeat(3) { i5236 ->
                val a5237 = g(p(5239).toLong(), a5184).toInt()
                b5189 = (n(5243) ?: (n(5245) ?: throw Boom("x5248")))
            }
        }
    } catch (e: Boom) { t(e.message) } finally { t("f5183") }
    val o5249 = box(5249)
    o5249.v = (if (c(5250) && "${5}-${1}".length > (n(5254) ?: return 1)) n(5259)!! else f3(p(5261), 6, 8))
    o5249.w[(when (5 % 3) { 0 -> 9; 1 -> p(5267); else -> return 4 }) % 3] += (when (f3(9, 3, p(5275)) % 3) { 0 -> f3(3, 9, p(5279)); 1 -> (n(5281) ?: throw Boom("x5284")); else -> return p(5286) }).toLong()
    t(o5249.v); t(o5249.w[0] + o5249.w[1] + o5249.w[2])
    check(c(5289) || c(5290)) { t(9); 1 }
    pause()
    return 41
}
suspend fun f42(): Int {
    var b5290 = "${(n(5293) ?: 5)}-${early(p(5297)) { x5296 -> f2(x5296, 4) }}".length
    try {
        val a5300 = run { if (c(5301)) return@run b5290; 7 }
    } catch (e: Boom) { t(e.message) } finally { t("f5299") }
    val a5304 = f3(b5290, b5290++, 0)
    l5307@ for (i5307 in 0 until 2) {
        l5310@ for (i5310 in intArrayOf(3, 4)) {
            if (c(5313)) {
                t((if (c(5315) && 3 > (n(5317) ?: return i5310)) i5310 else a5304))
                b5290 += early(run { if (c(5325)) return@run 7; b5290 }) { x5324 -> f2(x5324, n(5329).let { if (it == null) return p(5330); it + b5290 }) }
                val o5334 = box(5334)
                o5334.v += f2(b5290, i5310)
                o5334.w[box(5338).put(n(5339)!!, f2(a5304, a5304)).v % 3] += (if (c(5343)) (if (c(5344)) p(5345) else break@l5307) else continue@l5307).toLong()
                t(o5334.v); t(o5334.w[0] + o5334.w[1] + o5334.w[2])
            } else {
                val o5353 = box(5353)
                o5353.v = n(5354)!!
                o5353.w[(n(5356) ?: break@l5310) % 3] += box(5361).put(9, 2).v.toLong()
                t(o5353.v); t(o5353.w[0] + o5353.w[1] + o5353.w[2])
            }
            val o5364 = box(5364)
            o5364.v = ((if (c(5366) && p(5367) > (n(5368) ?: continue@l5310)) i5310 else i5307) + (n(5375) ?: continue@l5307) * 2) % 97
            o5364.w[chk(c(5379), i5307) { "m5379" } % 3] += "${n(5383).let { if (it == null) throw Boom("x5386"); it + p(5387) }}-${(if (c(5388)) a5304 else a5304)}".length.toLong()
            t(o5364.v); t(o5364.w[0] + o5364.w[1] + o5364.w[2])
            l5391@ for (i5391 in 0..chk(c(5392), i5307) { "m5392" } % 3) {
                val o5394 = box(5394)
                o5394.v += (if (c(5395)) p(5396) else break@l5310)
                o5394.w[n(5401).let { if (it == null) continue@l5310; it + 6 } % 3] += (if (c(5407)) i5307 else continue@l5310).toLong()
                t(o5394.v); t(o5394.w[0] + o5394.w[1] + o5394.w[2])
                val a5412 = (if (c(5413)) b5290 else break@l5310)
            }
        }
        if (c(5418)) {
            if (c(5419)) {
                val a5420 = V(p(5422)).plus2(b5290, p(5424))
                t((n(5427) ?: a5420))
            } else {
                val o5429 = box(5429)
                o5429.v += f3(i5307, a5304, i5307)
                o5429.w[(if (c(5434)) g(a5304.toLong(), 8).toInt() else (n(5439) ?: return b5290)) % 3] += listOf(intArrayOf(b5290, a5304)[a5304 % 2], g(b5290, p(5450))).last().toLong()
                t(o5429.v); t(o5429.w[0] + o5429.w[1] + o5429.w[2])
            }
            if (c(5451)) {
                t((when (b5290 % 3) { 0 -> a5304; 1 -> a5304; else -> continue@l5307 }))
                b5290 += (n(5462) ?: return 4)
            } else {
                val r5467 = IntArray(3)
                r5467[V((when (p(5470) % 3) { 0 -> p(5471); 1 -> p(5472); else -> throw Boom("x5475") })).plus2(f2(b5290, run { b5290 = b5290; b5290 + 1 }), (try { a5304 } catch (e: Boom) { t(e.message); p(5480) })) % 3] += f2(b5290, run { b5290 = i5307; b5290 + 1 })
                t(r5467[0] + r5467[1] * 2 + r5467[2] * 3)
            }
            val o5483 = box(5483)
            o5483.v = chk(c(5484), listOf(2, i5307).last()) { "m5484" }
            o5483.w[f3(i5307, a5304, a5304) % 3] += f3(b5290, b5290++, (1 + 6 * 2) % 97).toLong()
            t(o5483.v); t(o5483.w[0] + o5483.w[1] + o5483.w[2])
        } else {
            l5496@ for (i5496 in listOf(1, 2)) {
                check(c(5500) || c(5501)) { t(9); 1 }
            }
        }
        t(intArrayOf(i5307, i5307)[5 % 2])
    }
    return 42
}
val f43: suspend () -> Int = f43@{
    t((if (c(5507)) run { if (c(5508)) return@run 7; p(5510) } else (if (c(5511) && p(5512) > (n(5513) ?: return@f43 p(5515))) 8 else p(5519))))
    val o5520 = box(5520)
    o5520.v = (sn(5523) ?: (try { 5 } catch (e: Boom) { t(e.message); p(5526) }))
    o5520.w[(if (c(5527) && chk(c(5528), 5) { "m5528" } > (n(5530) ?: return@f43 p(5532))) s2(7, p(5538)) else run { if (c(5539)) return@run p(5540); 0 }) % 3] += f2(2, 4).toLong()
    t(o5520.v); t(o5520.w[0] + o5520.w[1] + o5520.w[2])
    l5545@ for (i5545 in 0..V(p(5547)).plus2(3, 4) % 3) {
        val o5550 = box(5550)
        o5550.v += ("${i5545}-${i5545}".length + box(5555).put(p(5556), 2).v * 2) % 97
        o5550.w[(if (c(5558)) p(5559) else 1) % 3] += (if (c(5561)) g(i5545.toLong(), p(5564)).toInt() else return@f43 i5545).toLong()
        t(o5550.v); t(o5550.w[0] + o5550.w[1] + o5550.w[2])
    }
    var b5569 = early(p(5571)) { x5570 -> f2(x5570, p(5572)) }
    43
}
suspend fun f44(): Int {
    require(c(5573) || c(5574))
    var i5574 = 0
    l5574@ while (i5574++ < 3) {
        val a5575 = intArrayOf(Pair(2, 5).second, box(5580).sput(9).v)[g(4.toLong(), i5574).toInt() % 2]
    }
    l5585@ for (i5585 in 0..V(p(5587)).plus2(p(5588), p(5589)) % 3) {
        l5590@ for (i5590 in 0 until 3) {
            val a5596 = "${p(5598)}-${p(5599)}".length
            try {
                t(Pair(intArrayOf(i5590, i5590)[i5585 % 2], f2(i5590, a5596)).second)
                var b5610 = early(p(5612)) { x5611 -> f2(x5611, p(5613)) }
            } catch (e: Boom) { t(e.message) } finally { t("f5600") }
            val o5614 = box(5614)
            o5614.v += f2(i5590, i5590)
            o5614.w[Pair(run { if (c(5619)) return@run i5585; 9 }, run { if (c(5622)) return@run a5596; 3 }).second % 3] += chk(c(5625), (if (c(5626) && 7 > (n(5628) ?: throw Boom("x5631"))) a5596 else p(5633))) { "m5625" }.toLong()
            t(o5614.v); t(o5614.w[0] + o5614.w[1] + o5614.w[2])
        }
    }
    try {
        check(c(5635) || c(5636)) { t(9); 1 }
        val r5636 = IntArray(3)
        r5636[(sn(5639) ?: return 8) % 3] = (sn(5646) ?: return p(5648))
        t(r5636[0] + r5636[1] * 2 + r5636[2] * 3)
    } catch (e: Boom) { t(e.message) } finally { t("f5634") }
    return 44
}
suspend fun f45(): Int {
    val a5650 = f2(g(p(5653).toLong(), p(5654)).toInt(), n(5656).let { if (it == null) return 4; it + 0 })
    l5662@ for (i5662 in intArrayOf(3, 4)) {
        if (c(5669)) {
            val o5670 = box(5670)
            o5670.v += listOf(a5650, 3).last()
            o5670.w["${f3(p(5676), 8, i5662)}-${(n(5680) ?: return 3)}".length % 3] += (when (f3(p(5686), i5662, a5650) % 3) { 0 -> (if (c(5689)) 0 else break@l5662); 1 -> early(a5650) { x5694 -> f2(x5694, a5650) }; else -> throw Boom("x5699") }).toLong()
            t(o5670.v); t(o5670.w[0] + o5670.w[1] + o5670.w[2])
        } else {
            check(c(5701) || c(5702)) { t(9); 1 }
        }
    }
    try {
        val o5703 = box(5703)
        o5703.v = (if (c(5704)) a5650 else 6)
        o5703.w[Pair(s(5708), f2(6, a5650)).second % 3] += (try { chk(c(5713), 9) { "m5713" } } catch (e: Boom) { t(e.message); chk(c(5715), 2) { "m5715" } }).toLong()
        t(o5703.v); t(o5703.w[0] + o5703.w[1] + o5703.w[2])
        val a5717 = g(p(5719).toLong(), a5650).toInt()
    } catch (e: Boom) { t(e.message) }
    l5721@ for (i5721 in 1..3) {
        if (c(5725)) {
            val o5726 = box(5726)
            o5726.v = V(a5650).plus2(a5650, a5650)
            o5726.w[g(8.toLong(), 9).toInt() % 3] += g((if (c(5735)) 6 else return 6), s(5734)).toLong()
            t(o5726.v); t(o5726.w[0] + o5726.w[1] + o5726.w[2])
            l5740@ for (i5740 in 0..(if (c(5741)) p(5742) else continue@l5721) % 3) {
                require(c(5746) || c(5747)) { t(9); 1 }
                val o5747 = box(5747)
                o5747.v = (n(5749) ?: continue@l5721)
                o5747.w[f2(i5721, i5721) % 3] += (n(5757) ?: return i5721).toLong()
                t(o5747.v); t(o5747.w[0] + o5747.w[1] + o5747.w[2])
                val o5761 = box(5761)
                o5761.v += Pair(7, i5721).second
                o5761.w[listOf(i5721, i5740).last() % 3] += (i5740 + p(5770) * 2) % 97.toLong()
                t(o5761.v); t(o5761.w[0] + o5761.w[1] + o5761.w[2])
            }
            val o5771 = box(5771)
            o5771.v = g(8, s(5772))
            o5771.w[Pair(6, p(5776)).second % 3] += Pair(run { if (c(5778)) return@run p(5779); p(5780) }, (n(5782) ?: p(5784))).second.toLong()
            t(o5771.v); t(o5771.w[0] + o5771.w[1] + o5771.w[2])
        } else {
            l5785@ for (i5785 in 0 until 3) {
                t(intArrayOf(V(p(5792)).plus2(i5785, p(5794)), "${p(5796)}-${p(5797)}".length)[f2(p(5799), i5785) % 2])
                val o5801 = box(5801)
                o5801.v += box(5802).put(a5650, a5650).v
                o5801.w[f2((when (i5785 % 3) { 0 -> i5785; 1 -> 0; else -> continue@l5721 }), chk(c(5813), i5721) { "m5813" }) % 3] += chk(c(5815), f3(7, 4, i5785)) { "m5815" }.toLong()
                t(o5801.v); t(o5801.w[0] + o5801.w[1] + o5801.w[2])
                t((when (a5650 % 3) { 0 -> 2; 1 -> p(5824); else -> continue@l5721 }))
            }
        }
    }
    return 45
}
suspend fun f46(): Int {
    require(c(5828) || c(5829)) { t(9); 1 }
    l5829@ for (i5829 in intArrayOf(3, 4)) {
        t((if (c(5834) && i5829 > (n(5836) ?: return p(5837))) 6 else i5829))
        l5842@ for (i5842 in intArrayOf(3, 4)) {
            var b5846 = box(5847).put(listOf(i5829, 1).last(), f3(1, i5829, p(5854))).v
        }
    }
    intArrayOf(4, 5).forEach { i5855 ->
        t((try { (if (c(5858)) p(5859) else p(5860)) } catch (e: Boom) { t(e.message); intArrayOf(9, i5855)[p(5864) % 2] }))
    }
    try {
        if (c(5866)) {
            val a5867 = run { if (c(5868)) return@run (if (c(5869)) p(5870) else return 0); (try { p(5875) } catch (e: Boom) { t(e.message); p(5876) }) }
        } else {
            if (c(5877)) {
                val a5878 = (when (p(5880) % 3) { 0 -> 6; 1 -> 1; else -> return 5 })
            } else {
                var b5886 = g(p(5888), s(5887))
            }
        }
    } catch (e: Boom) { t(e.message) }
    return 46
}
val f47: suspend () -> Int = f47@{
    l5889@ for (i5889 in intArrayOf(3, 4)) {
        val o5898 = box(5898)
        o5898.v = chk(c(5899), (try { i5889 } catch (e: Boom) { t(e.message); p(5902) })) { "m5899" }
        o5898.w[(if (c(5903)) 0 else throw Boom("x5907")) % 3] += listOf(listOf(i5889, i5889).last(), n(5912)!!).last().toLong()
        t(o5898.v); t(o5898.w[0] + o5898.w[1] + o5898.w[2])
    }
    var b5913 = (p(5915) + p(5916) * 2) % 97
    require(c(5917) || c(5918))
    val r5918 = IntArray(3)
    r5918[g(b5913.toLong(), b5913).toInt() % 3] += f3(b5913, b5913++, f2(p(5924), p(5925)))
    t(r5918[0] + r5918[1] * 2 + r5918[2] * 3)
    47
}
suspend fun f48(): Int {
    if (c(5926)) {
        l5927@ for (i5927 in 3 downTo 1) {
            val a5931 = f3(box(5933).put(p(5934), i5927).v, (try { i5927 } catch (e: Boom) { t(e.message); 9 }), (if (c(5939)) p(5940) else p(5941)))
            l5942@ for (i5942 in 0..n(5944).let { if (it == null) break@l5927; it + i5927 } % 3) {
                check(c(5949) || c(5950))
            }
        }
    } else {
        l5950@ for (i5950 in 0..n(5951)!! % 3) {
            try {
                val a5953 = f2(4, p(5956))
            } catch (e: Boom) { t(e.message) }
            var i5957 = 0
            l5957@ while (i5957++ < 3) {
                val o5958 = box(5958)
                o5958.v += (if (c(5959) && box(5960).sput(i5950).v > (sn(5963) ?: throw Boom("x5966"))) (p(5969) + i5957 * 2) % 97 else listOf(i5957, i5950).last())
                o5958.w[(sn(5976) ?: break@l5950) % 3] += chk(c(5980), "${3}-${i5957}".length) { "m5980" }.toLong()
                t(o5958.v); t(o5958.w[0] + o5958.w[1] + o5958.w[2])
            }
            t((n(5986) ?: g(i5950.toLong(), i5950).toInt()))
        }
    }
    val o5991 = box(5991)
    o5991.v += chk(c(5992), (if (c(5993)) 4 else 8)) { "m5992" }
    o5991.w[f3(p(5997), 5, p(5999)) % 3] += chk(c(6000), g(6.toLong(), 8).toInt()) { "m6000" }.toLong()
    t(o5991.v); t(o5991.w[0] + o5991.w[1] + o5991.w[2])
    val r6004 = IntArray(3)
    r6004[(if (c(6005) && p(6006) > (sn(6008) ?: return 7)) p(6012) else p(6013)) % 3] += n(6015).let { if (it == null) return p(6020); it + p(6021) }
    t(r6004[0] + r6004[1] * 2 + r6004[2] * 3)
    if (c(6022)) {
        try {
            val r6024 = IntArray(3)
            r6024[listOf(g(9, 6), early(9) { x6029 -> f2(x6029, 4) }).last() % 3] = f3(listOf(4, p(6035)).last(), (if (c(6036) && 3 > (n(6038) ?: throw Boom("x6042"))) p(6043) else p(6044)), (if (c(6045)) p(6046) else 5))
            t(r6024[0] + r6024[1] * 2 + r6024[2] * 3)
            val a6048 = f2(g(3, p(6052)), V(0).plus2(p(6055), p(6056)))
        } catch (e: Boom) { t(e.message) } finally { t("f6023") }
        l6057@ for (i6057 in 0 until 3) {
            l6063@ for (i6063 in intArrayOf(3, 4)) {
                var b6067 = f3(9, 5, p(6071))
            }
            try {
                t(s(6074))
            } catch (e: Boom) { t(e.message) } finally { t("f6072") }
            try {
                val a6076 = (if (c(6077) && i6057 > (n(6079) ?: return i6057)) p(6084) else 8)
                val a6086 = listOf(i6057, a6076).last()
            } catch (e: Boom) { t(e.message) }
        }
    } else {
        val a6090 = s(6091)
    }
    return 48
}
suspend fun f49(): Int {
    val o6092 = box(6092)
    o6092.v = listOf(n(6095).let { if (it == null) throw Boom("x6099"); it + 9 }, s2(p(6102), 6)).last()
    o6092.w[listOf(p(6105), 2).last() % 3] += Pair((if (c(6108) && p(6109) > (n(6110) ?: return p(6113))) p(6115) else p(6116)), n(6117)!!).second.toLong()
    t(o6092.v); t(o6092.w[0] + o6092.w[1] + o6092.w[2])
    var i6118 = 0
    l6118@ while (i6118++ < 3) {
        l6119@ for (i6119 in 3 downTo 1) {
            check(c(6125) || c(6126)) { t(9); 1 }
            if (c(6126)) {
                var b6127 = listOf((n(6130) ?: break@l6118), n(6135).let { if (it == null) break@l6118; it + p(6139) }).last()
                var b6140 = (n(6142) ?: break@l6118)
                val a6146 = n(6147)!!
            } else {
                var b6148 = g(Pair(i6118, p(6152)).second, (n(6154) ?: break@l6119))
            }
        }
    }
    intArrayOf(4, 5).forEach { i6158 ->
        if (c(6159)) {
            l6160@ for (i6160 in 0..n(6161)!! % 3) {
                check(c(6162) || c(6163)) { t(9); 1 }
                t(intArrayOf(i6158, 9)[i6158 % 2])
                val r6168 = IntArray(3)
                r6168[Pair((if (c(6170)) i6158 else i6160), intArrayOf(i6158, p(6175))[2 % 2]).second % 3] += (try { n(6178)!! } catch (e: Boom) { t(e.message); f3(i6160, i6158, i6160) })
                t(r6168[0] + r6168[1] * 2 + r6168[2] * 3)
            }
        } else {
            t(chk(c(6184), g(7.toLong(), p(6187)).toInt()) { "m6184" })
        }
        intArrayOf(4, 5).forEach { i6188 ->
            val r6189 = IntArray(3)
            r6189[g(chk(c(6191), p(6192)) { "m6191" }, run { if (c(6193)) return@run i6158; 9 }) % 3] = early(n(6198).let { if (it == null) throw Boom("x6201"); it + i6158 }) { x6196 -> f2(x6196, run { if (c(6203)) return@run 3; 7 }) }
            t(r6189[0] + r6189[1] * 2 + r6189[2] * 3)
            var b6206 = V(i6188).plus2(p(6209), i6188)
            val r6211 = IntArray(3)
            r6211[f3(Pair(p(6214), p(6215)).second, (if (c(6216) && i6188 > (n(6218) ?: return p(6219))) i6188 else i6158), (if (c(6224) && i6188 > (n(6226) ?: throw Boom("x6229"))) p(6230) else 0)) % 3] += "${p(6233)}-${p(6234)}".length
            t(r6211[0] + r6211[1] * 2 + r6211[2] * 3)
        }
        var b6235 = box(6236).sput((if (c(6237)) p(6238) else p(6239))).v
    }
    var b6240 = (if (c(6241)) p(6242) else p(6243))
    return 49
}
suspend fun f50(): Int {
    var b6244 = s(6245)
    t(f3(b6244, b6244++, listOf(p(6249), b6244).last()))
    t((try { p(6253) } catch (e: Boom) { t(e.message); 4 }))
    if (c(6255)) {
        t((n(6258) ?: return p(6260)))
    } else {
        times(3) { i6263 ->
            if (c(6264)) {
                t(n(6266)!!)
                var b6267 = g(s(6269), s2(i6263, b6244))
                var b6273 = (if (c(6274) && p(6275) > (n(6276) ?: return 9)) p(6281) else 8)
            } else {
                t(f2(b6244, run { b6244 = b6244; b6244 + 1 }))
            }
            if (c(6286)) {
                t(g((if (c(6289) && p(6290) > (n(6291) ?: return b6244)) b6244 else 6), "${b6244}-${p(6300)}".length))
                val a6301 = (early(b6244) { x6303 -> f2(x6303, i6263) } + (n(6307) ?: throw Boom("x6311")) * 2) % 97
                t(intArrayOf(a6301, i6263)[b6244 % 2])
            } else {
                val a6317 = (n(6319) ?: throw Boom("x6323"))
            }
            t("${Pair(1, p(6329)).second}-${(when (p(6331) % 3) { 0 -> p(6332); 1 -> p(6333); else -> return b6244 })}".length)
        }
    }
    return 50
}
val f51: suspend () -> Int = f51@{
    l6337@ for (i6337 in 0 until 3) {
        val a6341 = (if (c(6342)) V(3).plus2(i6337, 1) else f2(p(6348), 9))
    }
    t(box(6351).put("${0}-${7}".length, box(6355).put(3, 1).v).v)
    val r6358 = IntArray(3)
    r6358[s(6359) % 3] = g(7.toLong(), p(6362)).toInt()
    t(r6358[0] + r6358[1] * 2 + r6358[2] * 3)
    t(s2(n(6366).let { if (it == null) throw Boom("x6370"); it + 3 }, box(6372).put(9, p(6374)).v))
    51
}
suspend fun f52(): Int {
    val o6375 = box(6375)
    o6375.v = box(6376).sput(0).v
    o6375.w[run { if (c(6378)) return@run f3(7, p(6381), p(6382)); (try { 1 } catch (e: Boom) { t(e.message); p(6385) }) } % 3] += s2(8, p(6388)).toLong()
    t(o6375.v); t(o6375.w[0] + o6375.w[1] + o6375.w[2])
    val a6389 = "${(n(6392) ?: 3)}-${f2(7, p(6397))}".length
    t(f2(p(6400), a6389))
    l6402@ for (i6402 in 0..Pair(6, a6389).second % 3) {
        val r6406 = IntArray(3)
        r6406[(n(6408) ?: return a6389) % 3] = chk(c(6412), g(p(6414).toLong(), a6389).toInt()) { "m6412" }
        t(r6406[0] + r6406[1] * 2 + r6406[2] * 3)
        l6416@ for (i6416 in 3 downTo 1) {
            var i6424 = 0
            l6424@ while (i6424++ < 2) {
                var b6425 = (when (i6416 % 3) { 0 -> a6389; 1 -> i6402; else -> return a6389 })
                require(c(6433) || c(6434)) { t(9); 1 }
            }
        }
    }
    return 52
}
suspend fun f53(): Int {
    t(early(p(6436)) { x6435 -> f2(x6435, 4) })
    l6438@ for (i6438 in 0 until 2) {
        var b6444 = (n(6446) ?: early(9) { x6447 -> f2(x6447, 9) })
    }
    var i6450 = 0
    l6450@ while (i6450++ < 2) {
        var b6451 = early(7) { x6452 -> f2(x6452, 6) }
        val a6455 = ((if (c(6457) && p(6458) > (n(6459) ?: continue@l6450)) i6450 else 3) + f2(b6451, run { b6451 = i6450; b6451 + 1 }) * 2) % 97
    }
    var b6467 = (if (c(6468) && 1 > (n(6470) ?: return p(6471))) 8 else p(6475))
    pause()
    return 53
}
suspend fun f54(): Int {
    l6476@ for (i6476 in 0 until 2) {
        val o6482 = box(6482)
        o6482.v = f3(3, 8, p(6486))
        o6482.w["${early(p(6489)) { x6488 -> f2(x6488, i6476) }}-${listOf(4, 0).last()}".length % 3] += (p(6495) + 7 * 2) % 97.toLong()
        t(o6482.v); t(o6482.w[0] + o6482.w[1] + o6482.w[2])
        var b6497 = n(6498)!!
        if (c(6499)) {
            var b6500 = s2(p(6502), p(6503))
            val a6504 = (n(6506) ?: throw Boom("x6510"))
            l6512@ for (i6512 in 0..(try { i6476 } catch (e: Boom) { t(e.message); b6500 }) % 3) {
                t(early((b6497 + b6497 * 2) % 97) { x6517 -> f2(x6517, f2(b6500, p(6523))) })
                val a6524 = g(p(6526).toLong(), a6504).toInt()
            }
        } else {
            require(c(6528) || c(6529))
        }
    }
    var i6529 = 0
    l6529@ while (i6529++ < 3) {
        t(run { if (c(6531)) return@run 6; p(6533) })
    }
    var b6534 = f3(p(6536), p(6537), 9)
    val r6539 = IntArray(3)
    r6539[box(6540).put(s(6541), (try { b6534 } catch (e: Boom) { t(e.message); 0 })).v % 3] = listOf((n(6547) ?: b6534), s2(4, p(6552))).last()
    t(r6539[0] + r6539[1] * 2 + r6539[2] * 3)
    return 54
}
val f55: suspend () -> Int = f55@{
    times(2) { i6553 ->
        val a6554 = g(n(6557).let { if (it == null) throw Boom("x6560"); it + i6553 }.toLong(), g(0.toLong(), i6553).toInt()).toInt()
    }
    val a6565 = listOf(p(6567), 8).last()
    l6569@ for (i6569 in 0..run { if (c(6570)) return@run a6565; 5 } % 3) {
        times(2) { i6573 ->
            try {
                t(g(i6569, a6565))
            } catch (e: Boom) { t(e.message) } finally { t("f6574") }
            t(f3((n(6582) ?: break@l6569), f3(i6573, p(6588), a6565), (n(6591) ?: return@f55 p(6593))))
        }
    }
    l6595@ for (i6595 in intArrayOf(3, 4)) {
        l6600@ for (i6600 in 2 downTo 1) {
            l6602@ for (i6602 in 0..f3(i6595, i6600, a6565) % 3) {
                val r6607 = IntArray(3)
                r6607[n(6609).let { if (it == null) return@f55 i6600; it + i6595 } % 3] += (if (c(6615)) g(i6600, i6595) else f2(i6595, i6595))
                t(r6607[0] + r6607[1] * 2 + r6607[2] * 3)
                t(n(6623)!!)
                require(c(6624) || c(6625))
            }
            if (c(6625)) {
                val a6626 = box(6627).put(i6600, p(6629)).v
                val o6630 = box(6630)
                o6630.v += (n(6632) ?: return@f55 5)
                o6630.w[intArrayOf((n(6639) ?: break@l6600), n(6643)!!)[early(a6565) { x6644 -> f2(x6644, a6626) } % 2] % 3] += n(6648).let { if (it == null) return@f55 a6626; it + a6565 }.toLong()
                t(o6630.v); t(o6630.w[0] + o6630.w[1] + o6630.w[2])
                var b6654 = chk(c(6655), f3(i6600, i6595, a6565)) { "m6655" }
            } else {
                var b6660 = g(chk(c(6662), i6595) { "m6662" }.toLong(), (n(6665) ?: i6600)).toInt()
            }
        }
        try {
            l6668@ for (i6668 in listOf(1, 2)) {
                var b6672 = listOf(i6668, i6595).last()
                b6672 = chk(c(6677), n(6679).let { if (it == null) break@l6668; it + b6672 }) { "m6677" }
            }
        } catch (e: Boom) { t(e.message) } finally { t("f6667") }
    }
    55
}
suspend fun f56(): Int {
    try {
        var b6685 = intArrayOf(6, p(6688))[p(6689) % 2]
        t(g(b6685.toLong(), p(6693)).toInt())
    } catch (e: Boom) { t(e.message) }
    val a6694 = (5 + p(6697) * 2) % 97
    intArrayOf(4, 5).forEach { i6698 ->
        var i6699 = 0
        l6699@ while (i6699++ < 2) {
            l6700@ for (i6700 in listOf(1, 2)) {
                val a6704 = f2(p(6706), a6694)
                val r6708 = IntArray(3)
                r6708[Pair(i6698, i6698).second % 3] = g(a6704, i6700)
                t(r6708[0] + r6708[1] * 2 + r6708[2] * 3)
                t((if (c(6716)) p(6717) else i6700))
            }
        }
        var b6719 = g(i6698, 6)
        val a6723 = listOf(b6719, a6694).last()
    }
    val r6727 = IntArray(3)
    r6727[g(0, p(6730)) % 3] = (if (c(6731) && a6694 > (n(6733) ?: return 6)) a6694 else 9)
    t(r6727[0] + r6727[1] * 2 + r6727[2] * 3)
    return 56
}
suspend fun f57(): Int {
    check(c(6740) || c(6741)) { t(9); 1 }
    var i6741 = 0
    l6741@ while (i6741++ < 2) {
        t(f3(p(6744), i6741, p(6746)))
        val o6747 = box(6747)
        o6747.v += f2(4, p(6750))
        o6747.w[Pair(5, 9).second % 3] += (if (c(6754)) p(6755) else continue@l6741).toLong()
        t(o6747.v); t(o6747.w[0] + o6747.w[1] + o6747.w[2])
        val a6759 = n(6760)!!
    }
    l6761@ for (i6761 in 1..3) {
        val a6765 = n(6767).let { if (it == null) break@l6761; it + i6761 }
        val a6772 = V(V(a6765).plus2(3, 7)).plus2(f2(a6765, 6), (n(6782) ?: break@l6761))
        l6786@ for (i6786 in intArrayOf(3, 4)) {
            l6795@ for (i6795 in 0 until 2) {
                t(g(p(6801), i6786))
                require(c(6803) || c(6804)) { t(9); 1 }
            }
            l6804@ for (i6804 in 0 until 2) {
                var b6809 = n(6810)!!
                val o6811 = box(6811)
                o6811.v = (n(6813) ?: continue@l6804)
                o6811.w[chk(c(6817), p(6818)) { "m6817" } % 3] += (if (c(6819)) b6809 else continue@l6804).toLong()
                t(o6811.v); t(o6811.w[0] + o6811.w[1] + o6811.w[2])
                check(c(6824) || c(6825)) { t(9); 1 }
            }
            try {
                val r6826 = IntArray(3)
                r6826[g(8, i6786) % 3] = Pair(intArrayOf(a6765, a6765)[a6765 % 2], (if (c(6835)) i6761 else 3)).second
                t(r6826[0] + r6826[1] * 2 + r6826[2] * 3)
                val a6838 = (try { i6786 } catch (e: Boom) { t(e.message); p(6841) })
            } catch (e: Boom) { t(e.message) }
        }
    }
    require(c(6842) || c(6843)) { t(9); 1 }
    return 57
}
suspend fun f58(): Int {
    l6843@ for (i6843 in listOf(1, 2)) {
        val o6846 = box(6846)
        o6846.v = (when (run { if (c(6848)) return@run i6843; 4 } % 3) { 0 -> Pair(i6843, p(6853)).second; 1 -> chk(c(6854), 3) { "m6854" }; else -> continue@l6843 })
        o6846.w["${(try { 9 } catch (e: Boom) { t(e.message); p(6863) })}-${listOf(i6843, i6843).last()}".length % 3] += listOf(box(6868).put(p(6869), 5).v, (n(6872) ?: i6843)).last().toLong()
        t(o6846.v); t(o6846.w[0] + o6846.w[1] + o6846.w[2])
    }
    l6874@ for (i6874 in listOf(1, 2)) {
        var b6878 = early((try { 8 } catch (e: Boom) { t(e.message); p(6882) })) { x6879 -> f2(x6879, sn(6885).let { if (it == null) break@l6874; it + i6874 }) }
        l6890@ for (i6890 in 0 until 2) {
            t((n(6896) ?: (when (i6890 % 3) { 0 -> 4; 1 -> i6874; else -> continue@l6890 })))
            l6904@ for (i6904 in listOf(1, 2)) {
                t((n(6910) ?: b6878))
                b6878 += "${b6878}-${i6904}".length
                var b6916 = (n(6918) ?: return i6890)
            }
        }
    }
    times(2) { i6923 ->
        var b6924 = (if (c(6925)) p(6926) else p(6927))
    }
    t(g(listOf(5, 9).last(), f3(1, p(6935), p(6936))))
    return 58
}
val f59: suspend () -> Int = f59@{
    val o6937 = box(6937)
    o6937.v = "${p(6939)}-${p(6940)}".length
    o6937.w[g(early(2) { x6942 -> f2(x6942, 4) }.toLong(), (p(6946) + p(6947) * 2) % 97).toInt() % 3] += (try { 7 } catch (e: Boom) { t(e.message); 7 }).toLong()
    t(o6937.v); t(o6937.w[0] + o6937.w[1] + o6937.w[2])
    l6951@ for (i6951 in 2 downTo 1) {
        if (c(6956)) {
            l6957@ for (i6957 in 0..(n(6959) ?: return@f59 7) % 3) {
                val a6963 = (when (i6957 % 3) { 0 -> i6957; 1 -> i6951; else -> continue@l6957 })
            }
        } else {
            require(c(6971) || c(6972)) { t(9); 1 }
        }
        if (c(6972)) {
            l6973@ for (i6973 in intArrayOf(3, 4)) {
                var b6979 = g(p(6981).toLong(), p(6982)).toInt()
                val a6983 = (when (p(6985) % 3) { 0 -> i6973; 1 -> p(6987); else -> throw Boom("x6990") })
            }
            try {
                val r6992 = IntArray(3)
                r6992[n(6993)!! % 3] = (if (c(6994)) g(i6951, 4) else throw Boom("x7000"))
                t(r6992[0] + r6992[1] * 2 + r6992[2] * 3)
                var b7002 = box(7003).put(n(7004)!!, (try { 6 } catch (e: Boom) { t(e.message); i6951 })).v
            } catch (e: Boom) { t(e.message) } finally { t("f6991") }
            var b7008 = (n(7010) ?: break@l6951)
        } else {
            val r7014 = IntArray(3)
            r7014[(try { (n(7017) ?: i6951) } catch (e: Boom) { t(e.message); (if (c(7019)) p(7020) else p(7021)) }) % 3] += "${early(p(7024)) { x7023 -> f2(x7023, p(7025)) }}-${listOf(p(7027), i6951).last()}".length
            t(r7014[0] + r7014[1] * 2 + r7014[2] * 3)
        }
    }
    var i7029 = 0
    l7029@ while (i7029++ < 2) {
        try {
            if (c(7031)) {
                check(c(7032) || c(7033)) { t(9); 1 }
                t((try { n(7035)!! } catch (e: Boom) { t(e.message); early(i7029) { x7036 -> f2(x7036, p(7038)) } }))
                var b7039 = g((when (i7029 % 3) { 0 -> 7; 1 -> p(7044); else -> throw Boom("x7047") }), (when (p(7049) % 3) { 0 -> i7029; 1 -> i7029; else -> return@f59 p(7052) }))
            } else {
                var b7055 = chk(c(7056), box(7057).put(i7029, i7029).v) { "m7056" }
            }
            val o7060 = box(7060)
            o7060.v += chk(c(7061), (when (p(7063) % 3) { 0 -> p(7064); 1 -> 5; else -> return@f59 9 })) { "m7061" }
            o7060.w[intArrayOf(early(1) { x7070 -> f2(x7070, i7029) }, g(i7029.toLong(), i7029).toInt())[V(p(7077)).plus2(6, p(7079)) % 2] % 3] += box(7080).put(9, i7029).v.toLong()
            t(o7060.v); t(o7060.w[0] + o7060.w[1] + o7060.w[2])
        } catch (e: Boom) { t(e.message) }
        var b7083 = (try { i7029 } catch (e: Boom) { t(e.message); p(7086) })
        intArrayOf(4, 5).forEach { i7087 ->
            val a7088 = early(n(7090)!!) { x7089 -> f2(x7089, early(p(7092)) { x7091 -> f2(x7091, p(7093)) }) }
        }
    }
    l7094@ for (i7094 in listOf(1, 2)) {
        l7098@ for (i7098 in 0..Pair(i7094, 2).second % 3) {
            if (c(7102)) {
                t(box(7104).put(9, i7098).v)
            } else {
                t(intArrayOf(i7094, p(7110))[p(7111) % 2])
            }
            try {
                val a7113 = f2(p(7115), i7094)
            } catch (e: Boom) { t(e.message) }
        }
        t((if (c(7118)) (4 + 0 * 2) % 97 else run { if (c(7122)) return@run 9; p(7124) }))
    }
    59
}
suspend fun f60(): Int {
    l7125@ for (i7125 in listOf(1, 2)) {
        t((sn(7132) ?: early(p(7134)) { x7133 -> f2(x7133, p(7135)) }))
    }
    t(s2(6, 6))
    var b7140 = ((if (c(7142) && 2 > (n(7144) ?: return 9)) p(7149) else 3) + (n(7152) ?: return 5) * 2) % 97
    l7157@ for (i7157 in 0..intArrayOf(7, 0)[b7140 % 2] % 3) {
        l7162@ for (i7162 in 1..2) {
            var i7166 = 0
            l7166@ while (i7166++ < 3) {
                b7140 = (if (c(7168)) g(i7166, p(7171)) else return p(7173))
                var b7176 = (if (c(7177)) i7162 else b7140)
            }
        }
    }
    return 60
}
suspend fun f61(): Int {
    if (c(7180)) {
        check(c(7181) || c(7182)) { t(9); 1 }
        l7182@ for (i7182 in 1..2) {
            if (c(7186)) {
                t("${i7182}-${i7182}".length)
                t(n(7193).let { if (it == null) break@l7182; it + i7182 })
                val a7199 = early(f2(i7182, 3)) { x7200 -> f2(x7200, intArrayOf(p(7205), 1)[4 % 2]) }
            } else {
                t(chk(c(7209), p(7210)) { "m7209" })
            }
            if (c(7211)) {
                t(n(7214).let { if (it == null) continue@l7182; it + p(7218) })
            } else {
                val a7219 = intArrayOf(p(7221), 7)[i7182 % 2]
            }
        }
    } else {
        if (c(7224)) {
            t(n(7226)!!)
            val o7227 = box(7227)
            o7227.v += n(7229).let { if (it == null) return p(7232); it + 3 }
            o7227.w[s2(9, p(7238)) % 3] += n(7240).let { if (it == null) return 4; it + 4 }.toLong()
            t(o7227.v); t(o7227.w[0] + o7227.w[1] + o7227.w[2])
            require(c(7247) || c(7248))
        } else {
            val r7248 = IntArray(3)
            r7248[f2(9, 1) % 3] = f3(n(7253)!!, s2(p(7255), 7), f2(9, 5))
            t(r7248[0] + r7248[1] * 2 + r7248[2] * 3)
        }
    }
    var b7260 = g(p(7262).toLong(), p(7263)).toInt()
    var b7264 = V(b7260).plus2(b7260, p(7268))
    try {
        val o7270 = box(7270)
        o7270.v += f3((n(7273) ?: return b7264), s2(b7264, p(7280)), (n(7282) ?: return 4))
        o7270.w[chk(c(7287), box(7288).sput(p(7289)).v) { "m7287" } % 3] += g(g(b7260, b7264).toLong(), (if (c(7294) && b7260 > (n(7296) ?: return b7264)) b7264 else b7260)).toInt().toLong()
        t(o7270.v); t(o7270.w[0] + o7270.w[1] + o7270.w[2])
    } catch (e: Boom) { t(e.message) } finally { t("f7269") }
    return 61
}
suspend fun f62(): Int {
    repeat(3) { i7303 ->
        l7304@ for (i7304 in intArrayOf(3, 4)) {
            val o7308 = box(7308)
            o7308.v += Pair(V(9).plus2(p(7312), i7303), "${p(7315)}-${i7304}".length).second
            o7308.w[(if (c(7317)) listOf(5, i7303).last() else return i7304) % 3] += f3(4, p(7327), i7304).toLong()
            t(o7308.v); t(o7308.w[0] + o7308.w[1] + o7308.w[2])
            var b7329 = (if (c(7330)) p(7331) else continue@l7304)
        }
    }
    t(g(p(7337).toLong(), p(7338)).toInt())
    val r7339 = IntArray(3)
    r7339[box(7340).sput(3).v % 3] += run { if (c(7342)) return@run (if (c(7343)) p(7344) else return p(7345)); listOf(p(7349), p(7350)).last() }
    t(r7339[0] + r7339[1] * 2 + r7339[2] * 3)
    try {
        intArrayOf(4, 5).forEach { i7352 ->
            val a7353 = g(p(7355).toLong(), 4).toInt()
            t(n(7359).let { if (it == null) return i7352; it + 8 })
        }
        val a7364 = intArrayOf(9, p(7367))[5 % 2]
        if (c(7369)) {
            val a7370 = sn(7373).let { if (it == null) return 9; it + a7364 }
        } else {
            val a7378 = g(a7364.toLong(), 9).toInt()
        }
    } catch (e: Boom) { t(e.message) }
    return 62
}
val f63: suspend () -> Int = f63@{
    if (c(7382)) {
        val a7383 = f2(p(7385), p(7386))
        val a7387 = (n(7389) ?: a7383)
    } else {
        repeat(3) { i7392 ->
            val a7393 = intArrayOf(listOf(i7392, i7392).last(), n(7398)!!)[f3(p(7400), 2, i7392) % 2]
            var i7403 = 0
            l7403@ while (i7403++ < 2) {
                val r7404 = IntArray(3)
                r7404[early((if (c(7406)) p(7407) else i7403)) { x7405 -> f2(x7405, g(a7393, i7392)) } % 3] += box(7412).sput(7).v
                t(r7404[0] + r7404[1] * 2 + r7404[2] * 3)
            }
        }
    }
    l7414@ for (i7414 in 0 until 3) {
        check(c(7418) || c(7419)) { t(9); 1 }
        l7419@ for (i7419 in 0..Pair(i7414, p(7422)).second % 3) {
            try {
                var b7424 = (try { (n(7427) ?: 4) } catch (e: Boom) { t(e.message); n(7429)!! })
                t((n(7432) ?: return@f63 b7424))
                check(c(7436) || c(7437))
            } catch (e: Boom) { t(e.message) } finally { t("f7423") }
            t(n(7438)!!)
        }
        intArrayOf(4, 5).forEach { i7439 ->
            t("${i7439}-${i7414}".length)
            val r7444 = IntArray(3)
            r7444[listOf(p(7446), 4).last() % 3] += early(i7414) { x7448 -> f2(x7448, 9) }
            t(r7444[0] + r7444[1] * 2 + r7444[2] * 3)
            var b7451 = run { if (c(7452)) return@run 7; 1 }
        }
    }
    if (c(7455)) {
        val o7456 = box(7456)
        o7456.v += (n(7458) ?: p(7460))
        o7456.w[V(p(7462)).plus2(p(7463), 8) % 3] += (sn(7467) ?: throw Boom("x7470")).toLong()
        t(o7456.v); t(o7456.w[0] + o7456.w[1] + o7456.w[2])
    } else {
        val a7471 = f3(g(p(7474), s(7473)), n(7475)!!, (try { p(7477) } catch (e: Boom) { t(e.message); 4 }))
    }
    if (c(7479)) {
        l7480@ for (i7480 in 1..3) {
            require(c(7483) || c(7484)) { t(9); 1 }
            var b7484 = (when (i7480 % 3) { 0 -> i7480; 1 -> p(7488); else -> continue@l7480 })
            l7492@ for (i7492 in 1..2) {
                b7484 += f3(i7492, b7484, i7480)
            }
        }
        l7499@ for (i7499 in 1..3) {
            try {
                t((if (c(7505) && p(7506) > (n(7507) ?: return@f63 0)) 5 else 5))
            } catch (e: Boom) { t(e.message) } finally { t("f7503") }
        }
        val a7513 = box(7514).sput(run { if (c(7515)) return@run 3; p(7517) }).v
    } else {
        l7518@ for (i7518 in listOf(1, 2)) {
            if (c(7523)) {
                t((when (p(7526) % 3) { 0 -> p(7527); 1 -> p(7528); else -> break@l7518 }))
                t(V((if (c(7534) && i7518 > (n(7536) ?: throw Boom("x7539"))) i7518 else p(7541))).plus2(n(7542)!!, early(7) { x7543 -> f2(x7543, i7518) }))
                val r7546 = IntArray(3)
                r7546[(n(7548) ?: throw Boom("x7551")) % 3] += (n(7553) ?: break@l7518)
                t(r7546[0] + r7546[1] * 2 + r7546[2] * 3)
            } else {
                var b7557 = g(n(7559)!!.toLong(), (if (c(7560) && 7 > (n(7562) ?: continue@l7518)) 1 else p(7567))).toInt()
            }
        }
    }
    63
}
suspend fun f64(): Int {
    var b7568 = early(p(7570)) { x7569 -> f2(x7569, 6) }
    l7572@ for (i7572 in listOf(1, 2)) {
        l7582@ for (i7582 in 3 downTo 1) {
            val o7587 = box(7587)
            o7587.v += Pair(g(p(7590), i7572), early(i7582) { x7592 -> f2(x7592, p(7594)) }).second
            o7587.w["${(if (c(7596)) b7568 else continue@l7572)}-${listOf(p(7602), i7582).last()}".length % 3] += g(run { if (c(7605)) return@run p(7606); 1 }, V(i7582).plus2(i7582, b7568)).toLong()
            t(o7587.v); t(o7587.w[0] + o7587.w[1] + o7587.w[2])
        }
    }
    val o7612 = box(7612)
    o7612.v += run { if (c(7613)) return@run p(7614); p(7615) }
    o7612.w[f3(b7568, b7568++, b7568) % 3] += (if (c(7618) && p(7619) > (sn(7621) ?: throw Boom("x7624"))) b7568 else p(7626)).toLong()
    t(o7612.v); t(o7612.w[0] + o7612.w[1] + o7612.w[2])
    check(c(7627) || c(7628))
    return 64
}
suspend fun f65(): Int {
    val a7628 = box(7629).put((8 + 2 * 2) % 97, f2(p(7634), p(7635))).v
    l7636@ for (i7636 in 3 downTo 1) {
        l7640@ for (i7640 in listOf(1, 2)) {
            var b7646 = n(7648).let { if (it == null) continue@l7640; it + a7628 }
            l7653@ for (i7653 in 0 until 3) {
                require(c(7662) || c(7663))
            }
        }
        t(listOf(listOf(i7636, p(7667)).last(), (1 + 1 * 2) % 97).last())
        l7671@ for (i7671 in 1..3) {
            if (c(7675)) {
                var b7676 = Pair(n(7679).let { if (it == null) return i7671; it + 4 }, (n(7685) ?: break@l7671)).second
            } else {
                val a7689 = (when (i7671 % 3) { 0 -> p(7692); 1 -> p(7693); else -> return 5 })
            }
            try {
                check(c(7698) || c(7699))
            } catch (e: Boom) { t(e.message) }
            var i7699 = 0
            l7699@ while (i7699++ < 3) {
                var b7700 = (n(7702) ?: break@l7699)
                val a7707 = chk(c(7708), i7671) { "m7708" }
                check(c(7710) || c(7711)) { t(9); 1 }
            }
        }
    }
    t(g(7.toLong(), p(7714)).toInt())
    repeat(3) { i7715 ->
        times(3) { i7716 ->
            val o7717 = box(7717)
            o7717.v = V(i7716).plus2(i7716, i7716)
            o7717.w[V((try { i7716 } catch (e: Boom) { t(e.message); i7716 })).plus2((i7715 + i7715 * 2) % 97, intArrayOf(i7716, a7628)[i7715 % 2]) % 3] += chk(c(7733), i7715) { "m7733" }.toLong()
            t(o7717.v); t(o7717.w[0] + o7717.w[1] + o7717.w[2])
        }
    }
    pause()
    return 65
}
suspend fun f66(): Int {
    t((n(7737) ?: throw Boom("x7741")))
    val a7743 = n(7745).let { if (it == null) throw Boom("x7749"); it + p(7751) }
    t(s(7753))
    val a7754 = g(f2(p(7757), a7743).toLong(), n(7760).let { if (it == null) return p(7763); it + 5 }).toInt()
    return 66
}
val f67: suspend () -> Int = f67@{
    l7766@ for (i7766 in listOf(1, 2)) {
        times(3) { i7770 ->
            if (c(7771)) {
                val o7772 = box(7772)
                o7772.v += (if (c(7773)) 1 else i7770)
                o7772.w["${p(7777)}-${6}".length % 3] += n(7780).let { if (it == null) continue@l7766; it + i7766 }.toLong()
                t(o7772.v); t(o7772.w[0] + o7772.w[1] + o7772.w[2])
            } else {
                val o7785 = box(7785)
                o7785.v = box(7786).put((if (c(7787) && i7766 > (n(7789) ?: break@l7766)) 7 else i7770), f2(i7770, p(7797))).v
                o7785.w[intArrayOf(g(i7770, 7), f2(p(7803), i7770))[early(9) { x7805 -> f2(x7805, i7770) } % 2] % 3] += (when (Pair(i7766, 7).second % 3) { 0 -> (n(7813) ?: return@f67 i7766); 1 -> (try { p(7818) } catch (e: Boom) { t(e.message); i7770 }); else -> return@f67 i7770 }).toLong()
                t(o7785.v); t(o7785.w[0] + o7785.w[1] + o7785.w[2])
            }
            t((n(7826) ?: throw Boom("x7829")))
            val o7831 = box(7831)
            o7831.v = (if (c(7832)) 3 else p(7834))
            o7831.w[V(i7770).plus2(i7770, 8) % 3] += (try { listOf(p(7841), i7766).last() } catch (e: Boom) { t(e.message); (if (c(7843) && i7766 > (n(7845) ?: return@f67 p(7846))) i7770 else i7770) }).toLong()
            t(o7831.v); t(o7831.w[0] + o7831.w[1] + o7831.w[2])
        }
        l7851@ for (i7851 in listOf(1, 2)) {
            try {
                var b7859 = n(7861).let { if (it == null) throw Boom("x7864"); it + p(7865) }
                val a7866 = (if (c(7867)) p(7868) else throw Boom("x7871"))
                val a7872 = f3(b7859, b7859++, (when (i7766 % 3) { 0 -> i7766; 1 -> i7851; else -> return@f67 5 }))
            } catch (e: Boom) { t(e.message) } finally { t("f7858") }
            l7881@ for (i7881 in 0.."${i7766}-${i7851}".length % 3) {
                val a7885 = V(chk(c(7887), i7766) { "m7887" }).plus2(intArrayOf(i7766, 0)[i7851 % 2], V(i7881).plus2(i7851, i7881))
                t(f3(a7885, i7766, i7881))
            }
            l7902@ for (i7902 in 0..(i7851 + i7766 * 2) % 97 % 3) {
                t(f2(intArrayOf(i7902, i7766)[i7766 % 2], box(7912).put(i7851, i7851).v))
                val a7915 = (n(7917) ?: continue@l7902)
                t((try { p(7924) } catch (e: Boom) { t(e.message); i7851 }))
            }
        }
        if (c(7926)) {
            if (c(7927)) {
                check(c(7928) || c(7929))
                t(intArrayOf(7, p(7932))[i7766 % 2])
                val o7934 = box(7934)
                o7934.v = f3(2, 3, p(7938))
                o7934.w[n(7939)!! % 3] += (if (c(7940) && n(7941)!! > (n(7942) ?: throw Boom("x7945"))) (n(7948) ?: continue@l7766) else (n(7953) ?: return@f67 6)).toLong()
                t(o7934.v); t(o7934.w[0] + o7934.w[1] + o7934.w[2])
            } else {
                val a7957 = (if (c(7958) && (n(7960) ?: continue@l7766) > (n(7964) ?: continue@l7766)) (when (p(7970) % 3) { 0 -> p(7971); 1 -> i7766; else -> return@f67 i7766 }) else (0 + i7766 * 2) % 97)
            }
            val o7979 = box(7979)
            o7979.v += f2(3, p(7982))
            o7979.w[f3(p(7984), p(7985), p(7986)) % 3] += n(7988).let { if (it == null) return@f67 i7766; it + i7766 }.toLong()
            t(o7979.v); t(o7979.w[0] + o7979.w[1] + o7979.w[2])
            val a7994 = (n(7996) ?: continue@l7766)
        } else {
            check(c(8000) || c(8001))
        }
    }
    val a8001 = g(p(8003).toLong(), p(8004)).toInt()
    if (c(8005)) {
        repeat(3) { i8006 ->
            l8007@ for (i8007 in 2 downTo 1) {
                val a8011 = (try { p(8013) } catch (e: Boom) { t(e.message); 4 })
                require(c(8015) || c(8016))
            }
        }
        l8016@ for (i8016 in 2 downTo 1) {
            repeat(2) { i8020 ->
                t(box(8022).put((if (c(8023)) i8020 else a8001), box(8026).put(a8001, a8001).v).v)
                t("${(n(8032) ?: continue@l8016)}-${Pair(a8001, 9).second}".length)
            }
        }
        t(V(Pair(a8001, 8).second).plus2((if (c(8044) && 0 > (n(8046) ?: return@f67 a8001)) p(8051) else p(8052)), n(8053)!!))
    } else {
        repeat(3) { i8054 ->
            if (c(8055)) {
                val r8056 = IntArray(3)
                r8056[box(8057).put(n(8058)!!, g(i8054.toLong(), p(8061)).toInt()).v % 3] += (if (c(8062)) a8001 else i8054)
                t(r8056[0] + r8056[1] * 2 + r8056[2] * 3)
                var b8065 = (n(8067) ?: return@f67 a8001)
            } else {
                var b8071 = box(8072).put(8, a8001).v
            }
            l8075@ for (i8075 in 1..2) {
                t(run { if (c(8080)) return@run run { if (c(8081)) return@run p(8082); 2 }; intArrayOf(4, a8001)[0 % 2] })
                val r8088 = IntArray(3)
                r8088[(n(8090) ?: p(8091)) % 3] += (when ((if (c(8093) && p(8094) > (n(8095) ?: continue@l8075)) p(8099) else i8075) % 3) { 0 -> f2(i8054, a8001); 1 -> n(8104)!!; else -> throw Boom("x8107") })
                t(r8088[0] + r8088[1] * 2 + r8088[2] * 3)
                val o8109 = box(8109)
                o8109.v = n(8111).let { if (it == null) throw Boom("x8114"); it + 0 }
                o8109.w[(n(8118) ?: throw Boom("x8121")) % 3] += (n(8123) ?: throw Boom("x8126")).toLong()
                t(o8109.v); t(o8109.w[0] + o8109.w[1] + o8109.w[2])
            }
        }
    }
    t(box(8129).put(p(8130), 3).v)
    67
}
suspend fun f68(): Int {
    l8132@ for (i8132 in intArrayOf(3, 4)) {
        l8139@ for (i8139 in 3 downTo 1) {
            l8143@ for (i8143 in 1..3) {
                var b8147 = g(V(i8143).plus2(4, 2), f2(i8139, 1))
            }
        }
    }
    var b8156 = (if (c(8157)) 5 else return p(8159))
    t(f2(b8156, run { b8156 = box(8164).sput(b8156).v; b8156 + 1 }))
    var i8166 = 0
    l8166@ while (i8166++ < 2) {
        l8167@ for (i8167 in listOf(1, 2)) {
            if (c(8169)) {
                val o8170 = box(8170)
                o8170.v += (n(8172) ?: throw Boom("x8175"))
                o8170.w[(if (c(8176)) f3(4, i8166, 3) else continue@l8166) % 3] += f3(b8156, b8156++, (b8156 + 6 * 2) % 97).toLong()
                t(o8170.v); t(o8170.w[0] + o8170.w[1] + o8170.w[2])
            } else {
                val o8189 = box(8189)
                o8189.v += Pair(f3(b8156, b8156++, p(8192)), listOf(i8167, 5).last()).second
                o8189.w[box(8196).put(i8167, i8166).v % 3] += chk(c(8199), b8156) { "m8199" }.toLong()
                t(o8189.v); t(o8189.w[0] + o8189.w[1] + o8189.w[2])
            }
            val o8201 = box(8201)
            o8201.v += g(chk(c(8203), 0) { "m8203" }.toLong(), (n(8206) ?: i8166)).toInt()
            o8201.w[box(8208).put(i8166, 1).v % 3] += f2(i8167, i8167).toLong()
            t(o8201.v); t(o8201.w[0] + o8201.w[1] + o8201.w[2])
            var i8214 = 0
            l8214@ while (i8214++ < 2) {
                val r8215 = IntArray(3)
                r8215[n(8216)!! % 3] += (if (c(8217)) b8156 else continue@l8167)
                t(r8215[0] + r8215[1] * 2 + r8215[2] * 3)
                var b8222 = run { if (c(8223)) return@run i8214; i8166 }
            }
        }
        l8226@ for (i8226 in 2 downTo 1) {
            if (c(8229)) {
                val a8230 = f3((try { 1 } catch (e: Boom) { t(e.message); i8166 }), Pair(4, i8166).second, f3(b8156, b8156++, p(8239)))
            } else {
                var b8240 = (if (c(8241)) listOf(i8226, i8166).last() else Pair(i8226, i8226).second)
            }
            val a8248 = f2(p(8250), 6)
        }
    }
    return 68
}
suspend fun f69(): Int {
    var b8252 = (when (early(5) { x8254 -> f2(x8254, p(8256)) } % 3) { 0 -> (if (c(8257)) p(8258) else p(8259)); 1 -> run { if (c(8260)) return@run 5; p(8262) }; else -> return 6 })
    var i8267 = 0
    l8267@ while (i8267++ < 2) {
        var b8268 = (if (c(8269)) i8267 else b8252)
    }
    if (c(8272)) {
        check(c(8273) || c(8274))
        val a8274 = (try { f2(p(8277), 1) } catch (e: Boom) { t(e.message); chk(c(8279), b8252) { "m8279" } })
    } else {
        if (c(8281)) {
            check(c(8282) || c(8283)) { t(9); 1 }
            check(c(8283) || c(8284)) { t(9); 1 }
        } else {
            l8284@ for (i8284 in 0 until 3) {
                t((n(8290) ?: n(8292).let { if (it == null) return b8252; it + b8252 }))
            }
        }
    }
    var b8297 = f2((try { p(8300) } catch (e: Boom) { t(e.message); b8252 }), (n(8303) ?: return b8252))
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
