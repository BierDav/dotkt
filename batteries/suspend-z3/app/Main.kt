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
    r1[Pair(p(3), 9).second % 3] = box(5).put(n(7).let { if (it == null) return p(10); it + 2 }, chk(c(13), p(14)) { "m13" }).v
    t(r1[0] + r1[1] * 2 + r1[2] * 3)
    val a15 = (n(17) ?: 4)
    val o20 = box(20)
    o20.v += (try { s2(p(23), p(24)) } catch (e: Boom) { t(e.message); (n(26) ?: return 1) })
    o20.w[n(30)!! % 3] += s(31).toLong()
    t(o20.v); t(o20.w[0] + o20.w[1] + o20.w[2])
    var i32 = 0
    l32@ while (i32++ < 3) {
        l33@ for (i33 in intArrayOf(3, 4)) {
            l37@ for (i37 in intArrayOf(3, 4)) {
                val a40 = g(7.toLong(), 5).toInt()
                check(c(44) || c(45))
            }
            var i45 = 0
            l45@ while (i45++ < 3) {
                val a46 = intArrayOf(a15, a15)[p(50) % 2]
            }
            val a51 = f2((i33 + 8 * 2) % 97, (if (c(56)) a15 else throw Boom("x60")))
        }
        t(intArrayOf("${i32}-${9}".length, early(a15) { x66 -> f2(x66, p(68)) })[V(a15).plus2(a15, a15) % 2])
        val a73 = (when (g(i32, p(77)) % 3) { 0 -> f3(i32, a15, a15); 1 -> (if (c(82) && 7 > (n(84) ?: continue@l32)) a15 else a15); else -> continue@l32 })
    }
    return 0
}
suspend fun f1(): Int {
    t(run { if (c(95)) return@run (if (c(96)) 4 else 5); n(99)!! })
    l100@ for (i100 in 0..g(p(102), 2) % 3) {
        require(c(104) || c(105)) { t(9); 1 }
        val r105 = IntArray(3)
        r105[f3(8, i100, p(109)) % 3] += s2(p(111), 9)
        t(r105[0] + r105[1] * 2 + r105[2] * 3)
    }
    l113@ for (i113 in listOf(1, 2)) {
        var i117 = 0
        l117@ while (i117++ < 2) {
            check(c(118) || c(119)) { t(9); 1 }
        }
        try {
            val r120 = IntArray(3)
            r120[(if (c(121) && i113 > (n(123) ?: return p(124))) i113 else 4) % 3] = f3(8, i113, 0)
            t(r120[0] + r120[1] * 2 + r120[2] * 3)
            if (c(133)) {
                val a134 = run { if (c(135)) return@run 4; i113 }
                val o138 = box(138)
                o138.v += early(i113) { x139 -> f2(x139, i113) }
                o138.w[f3(Pair(p(144), 1).second, (n(147) ?: p(148)), f2(a134, i113)) % 3] += box(152).put(a134, a134).v.toLong()
                t(o138.v); t(o138.w[0] + o138.w[1] + o138.w[2])
                t(f3(2, 1, a134))
            } else {
                val a160 = run { if (c(161)) return@run p(162); 5 }
            }
        } catch (e: Boom) { t(e.message) } finally { t("f119") }
        var i164 = 0
        l164@ while (i164++ < 3) {
            l165@ for (i165 in listOf(1, 2)) {
                val a171 = "${early(i164) { x173 -> f2(x173, i165) }}-${listOf(i113, i113).last()}".length
            }
            repeat(3) { i179 ->
                var b180 = (try { (when (i164 % 3) { 0 -> i164; 1 -> 2; else -> break@l164 }) } catch (e: Boom) { t(e.message); (n(190) ?: break@l113) })
            }
            t(intArrayOf(0, 9)[p(198) % 2])
        }
    }
    val a199 = s2(box(201).sput(1).v, box(203).sput(p(204)).v)
    return 1
}
suspend fun f2(): Int {
    l205@ for (i205 in 0 until 3) {
        try {
            val r208 = IntArray(3)
            r208[n(210).let { if (it == null) return i205; it + 9 } % 3] = (n(216) ?: p(217))
            t(r208[0] + r208[1] * 2 + r208[2] * 3)
            l218@ for (i218 in 0..early(p(220)) { x219 -> f2(x219, p(221)) } % 3) {
                check(c(222) || c(223)) { t(9); 1 }
            }
            t((try { (when (i205 % 3) { 0 -> i205; 1 -> 7; else -> return 2 }) } catch (e: Boom) { t(e.message); (if (c(232) && i205 > (n(234) ?: return 2)) 3 else i205) }))
        } catch (e: Boom) { t(e.message) } finally { t("f207") }
        val r240 = IntArray(3)
        r240[n(241)!! % 3] += (if (c(242)) V(p(244)).plus2(p(245), 3) else continue@l205)
        t(r240[0] + r240[1] * 2 + r240[2] * 3)
        require(c(251) || c(252))
    }
    if (c(252)) {
        var b253 = s2((if (c(255) && p(256) > (n(257) ?: return 3)) p(262) else 2), early(p(265)) { x264 -> f2(x264, 2) })
        l267@ for (i267 in 1..2) {
            l271@ for (i271 in 0 until 2) {
                val r275 = IntArray(3)
                r275[n(277).let { if (it == null) return i267; it + i267 } % 3] += n(283)!!
                t(r275[0] + r275[1] * 2 + r275[2] * 3)
            }
            val o284 = box(284)
            o284.v = n(285)!!
            o284.w[f3(n(287)!!, chk(c(288), p(289)) { "m288" }, chk(c(290), 7) { "m290" }) % 3] += g(b253, i267).toLong()
            t(o284.v); t(o284.w[0] + o284.w[1] + o284.w[2])
        }
        t(V((try { 1 } catch (e: Boom) { t(e.message); b253 })).plus2(Pair(p(301), p(302)).second, box(303).sput(2).v))
    } else {
        if (c(305)) {
            val o306 = box(306)
            o306.v = g(g(p(309), 8), s(307))
            o306.w[g(box(312).sput(1).v.toLong(), box(314).put(9, 1).v).toInt() % 3] += (try { p(318) } catch (e: Boom) { t(e.message); 6 }).toLong()
            t(o306.v); t(o306.w[0] + o306.w[1] + o306.w[2])
            t(s2((if (c(322)) 8 else return p(325)), s2(4, p(329))))
            l330@ for (i330 in listOf(1, 2)) {
                val r333 = IntArray(3)
                r333[early(i330) { x334 -> f2(x334, 0) } % 3] = (n(338) ?: chk(c(339), 7) { "m339" })
                t(r333[0] + r333[1] * 2 + r333[2] * 3)
                var b341 = f3(i330, 7, p(345))
                var b346 = f3(b341, b341++, 1)
            }
        } else {
            val a349 = early((if (c(351)) 8 else 7)) { x350 -> f2(x350, g(p(355), 5)) }
        }
    }
    var b357 = (try { p(359) } catch (e: Boom) { t(e.message); 3 })
    require(c(361) || c(362))
    return 2
}
val f3: suspend () -> Int = f3@{
    if (c(362)) {
        var b363 = listOf(1, p(366)).last()
        if (c(367)) {
            var b368 = chk(c(369), V(p(371)).plus2(b363, p(373))) { "m369" }
            t((if (c(375) && Pair(b368, b363).second > (sn(380) ?: return@f3 p(384))) (n(386) ?: p(388)) else run { if (c(389)) return@run 2; 2 }))
        } else {
            t((n(394) ?: intArrayOf(p(397), 6)[0 % 2]))
        }
    } else {
        l400@ for (i400 in 0 until 2) {
            l403@ for (i403 in 0..early(p(405)) { x404 -> f2(x404, i400) } % 3) {
                t(s2("${i403}-${i400}".length, f2(i400, 5)))
            }
        }
    }
    val a415 = ((when (9 % 3) { 0 -> 1; 1 -> 1; else -> return@f3 2 }) + chk(c(424), p(425)) { "m424" } * 2) % 97
    require(c(426) || c(427)) { t(9); 1 }
    if (c(427)) {
        val a428 = V(s(430)).plus2(early(6) { x431 -> f2(x431, 4) }, box(434).sput(6).v)
        try {
            var i437 = 0
            l437@ while (i437++ < 3) {
                t(Pair(a428, a428).second)
                val r442 = IntArray(3)
                r442[box(443).put(s2(i437, a428), g(p(448).toLong(), 2).toInt()).v % 3] += s(450)
                t(r442[0] + r442[1] * 2 + r442[2] * 3)
                val a451 = (if (c(452)) early(i437) { x453 -> f2(x453, a428) } else "${a415}-${0}".length)
            }
            require(c(459) || c(460))
        } catch (e: Boom) { t(e.message) } finally { t("f436") }
    } else {
        l460@ for (i460 in intArrayOf(3, 4)) {
            var b464 = V(p(466)).plus2(i460, a415)
        }
    }
    3
}
suspend fun f4(): Int {
    require(c(469) || c(470))
    var b470 = s2(1, 1)
    val o474 = box(474)
    o474.v = intArrayOf(b470, 9)[b470 % 2]
    o474.w[early(s(480)) { x479 -> f2(x479, V(p(482)).plus2(6, b470)) } % 3] += V(p(486)).plus2(5, 7).toLong()
    t(o474.v); t(o474.w[0] + o474.w[1] + o474.w[2])
    l489@ for (i489 in 1..3) {
        if (c(493)) {
            val o494 = box(494)
            o494.v = (if (c(495) && (if (c(496) && b470 > (n(498) ?: continue@l489)) 7 else 4) > (n(504) ?: break@l489)) box(509).put(b470, i489).v else (if (c(512) && i489 > (n(514) ?: return b470)) b470 else b470))
            o494.w[listOf("${p(522)}-${i489}".length, f2(i489, i489)).last() % 3] += f2(p(528), 8).toLong()
            t(o494.v); t(o494.w[0] + o494.w[1] + o494.w[2])
        } else {
            t((if (c(531)) i489 else throw Boom("x535")))
        }
        l536@ for (i536 in 0 until 3) {
            val o540 = box(540)
            o540.v += listOf(p(542), p(543)).last()
            o540.w[run { if (c(544)) return@run b470; i489 } % 3] += f3(i536, i536, b470).toLong()
            t(o540.v); t(o540.w[0] + o540.w[1] + o540.w[2])
            try {
                t((n(554) ?: b470))
                val a556 = "${box(558).put(i536, b470).v}-${(when (p(562) % 3) { 0 -> 8; 1 -> i536; else -> return b470 })}".length
            } catch (e: Boom) { t(e.message) } finally { t("f551") }
        }
    }
    return 4
}
suspend fun f5(): Int {
    var b568 = (n(570) ?: return 5)
    if (c(575)) {
        l576@ for (i576 in 3 downTo 1) {
            l581@ for (i581 in 0 until 3) {
                b568 = V(i581).plus2(i581, i576)
            }
            l590@ for (i590 in 2 downTo 1) {
                val r594 = IntArray(3)
                r594[(n(596) ?: break@l576) % 3] = f2(b568, run { b568 = i590; b568 + 1 })
                t(r594[0] + r594[1] * 2 + r594[2] * 3)
                check(c(603) || c(604))
                t((n(606) ?: return p(607)))
            }
        }
    } else {
        repeat(2) { i610 ->
            l611@ for (i611 in 1..3) {
                require(c(615) || c(616)) { t(9); 1 }
                val r616 = IntArray(3)
                r616[intArrayOf(b568, p(619))[p(620) % 2] % 3] += (n(622) ?: return b568)
                t(r616[0] + r616[1] * 2 + r616[2] * 3)
                val a627 = run { if (c(628)) return@run (b568 + i611 * 2) % 97; (n(633) ?: continue@l611) }
            }
        }
    }
    l637@ for (i637 in 0..V(4).plus2(b568, 8) % 3) {
        l642@ for (i642 in listOf(1, 2)) {
            t((listOf(b568, 4).last() + intArrayOf(p(652), i637)[p(654) % 2] * 2) % 97)
            val a655 = listOf((try { i637 } catch (e: Boom) { t(e.message); i637 }), run { if (c(660)) return@run i642; i637 }).last()
            b568 = f2((9 + 2 * 2) % 97, g(i637, 3))
        }
        val a671 = (if (c(672) && (if (c(673) && b568 > (n(675) ?: return b568)) i637 else p(680)) > (n(681) ?: return b568)) g(p(687).toLong(), p(688)).toInt() else (when (b568 % 3) { 0 -> 4; 1 -> 1; else -> continue@l637 }))
        b568 += (if (c(697)) 6 else return b568)
    }
    val r702 = IntArray(3)
    r702[V("${8}-${b568}".length).plus2(g(9, b568), early(p(711)) { x710 -> f2(x710, b568) }) % 3] = (if (c(713) && V(p(715)).plus2(3, p(717)) > (n(718) ?: throw Boom("x721"))) (if (c(723)) b568 else 0) else Pair(6, p(728)).second)
    t(r702[0] + r702[1] * 2 + r702[2] * 3)
    pause()
    return 5
}
suspend fun f6(): Int {
    val o729 = box(729)
    o729.v += f3((try { 5 } catch (e: Boom) { t(e.message); 3 }), V(7).plus2(9, p(737)), (try { 3 } catch (e: Boom) { t(e.message); 5 }))
    o729.w[n(741)!! % 3] += early(sn(745).let { if (it == null) return p(747); it + 0 }) { x742 -> f2(x742, s2(p(751), 7)) }.toLong()
    t(o729.v); t(o729.w[0] + o729.w[1] + o729.w[2])
    t(run { if (c(754)) return@run g(p(756), s(755)); (if (c(757)) p(758) else p(759)) })
    if (c(760)) {
        var b761 = g(box(763).sput(p(764)).v, (n(766) ?: throw Boom("x770")))
    } else {
        t(Pair(g(p(774).toLong(), 3).toInt(), (try { p(777) } catch (e: Boom) { t(e.message); p(778) })).second)
    }
    l779@ for (i779 in listOf(1, 2)) {
        t(V(i779).plus2(i779, p(787)))
        t((if (c(789) && g(i779.toLong(), p(792)).toInt() > (n(793) ?: break@l779)) (if (c(798)) i779 else break@l779) else run { if (c(803)) return@run p(804); 4 }))
    }
    return 6
}
val f7: suspend () -> Int = f7@{
    if (c(806)) {
        l807@ for (i807 in 1..2) {
            t((when (run { if (c(815)) return@run i807; 3 } % 3) { 0 -> box(818).put(i807, 5).v; 1 -> (n(822) ?: throw Boom("x825")); else -> throw Boom("x828") }))
            if (c(830)) {
                require(c(831) || c(832)) { t(9); 1 }
                t(n(834).let { if (it == null) return@f7 p(835); it + 3 })
                val o840 = box(840)
                o840.v = box(841).put(f3(i807, 5, 1), (if (c(846)) p(847) else break@l807)).v
                o840.w[box(851).put(2, 9).v % 3] += (n(855) ?: throw Boom("x858")).toLong()
                t(o840.v); t(o840.w[0] + o840.w[1] + o840.w[2])
            } else {
                var b859 = (i807 + 6 * 2) % 97
            }
            val a863 = g(i807, p(866))
        }
        var b867 = s2(p(869), p(870))
    } else {
        l871@ for (i871 in intArrayOf(3, 4)) {
            l875@ for (i875 in 1..3) {
                val a880 = intArrayOf(i871, p(883))[i871 % 2]
                check(c(885) || c(886)) { t(9); 1 }
            }
        }
    }
    repeat(2) { i886 ->
        t(run { if (c(888)) return@run (n(890) ?: throw Boom("x894")); V(1).plus2(7, 7) })
        repeat(2) { i899 ->
            try {
                val a901 = Pair(i886, i899).second
                t(s2((n(908) ?: return@f7 9), n(913)!!))
            } catch (e: Boom) { t(e.message) } finally { t("f900") }
        }
    }
    var b914 = (if (c(915) && 6 > (n(917) ?: return@f7 8)) p(922) else 7)
    var i924 = 0
    l924@ while (i924++ < 3) {
        if (c(925)) {
            val a926 = g(f3(b914, b914++, i924).toLong(), Pair(i924, b914).second).toInt()
            if (c(933)) {
                t((when (b914 % 3) { 0 -> p(937); 1 -> p(938); else -> continue@l924 }))
            } else {
                require(c(942) || c(943)) { t(9); 1 }
            }
        } else {
            l943@ for (i943 in 0..Pair(i924, p(946)).second % 3) {
                b914 = early(g(i943.toLong(), b914).toInt()) { x948 -> f2(x948, early(i943) { x952 -> f2(x952, 6) }) }
            }
        }
        t((when (p(957) % 3) { 0 -> 6; 1 -> 1; else -> return@f7 p(961) }))
    }
    7
}
suspend fun f8(): Int {
    t((try { p(965) } catch (e: Boom) { t(e.message); p(966) }))
    try {
        val o968 = box(968)
        o968.v = g(sn(972).let { if (it == null) return 3; it + p(976) }, (if (c(977)) p(978) else 3))
        o968.w[n(981).let { if (it == null) return p(984); it + p(987) } % 3] += s2(p(989), p(990)).toLong()
        t(o968.v); t(o968.w[0] + o968.w[1] + o968.w[2])
    } catch (e: Boom) { t(e.message) } finally { t("f967") }
    check(c(991) || c(992))
    if (c(992)) {
        val o993 = box(993)
        o993.v = box(994).put((when (4 % 3) { 0 -> 7; 1 -> p(998); else -> throw Boom("x1001") }), Pair(9, 4).second).v
        o993.w[f2(p(1006), 5) % 3] += g(0, 5).toLong()
        t(o993.v); t(o993.w[0] + o993.w[1] + o993.w[2])
        l1011@ for (i1011 in 0 until 3) {
            var b1015 = Pair(p(1017), i1011).second
        }
    } else {
        require(c(1019) || c(1020)) { t(9); 1 }
    }
    return 8
}
suspend fun f9(): Int {
    if (c(1020)) {
        l1021@ for (i1021 in 0..g(p(1023).toLong(), p(1024)).toInt() % 3) {
            if (c(1025)) {
                t((if (c(1027)) 8 else 2))
            } else {
                t((Pair(8, p(1034)).second + f2(9, 6) * 2) % 97)
            }
        }
        var b1038 = Pair((if (c(1040) && 7 > (sn(1043) ?: throw Boom("x1046"))) 1 else p(1048)), (5 + 3 * 2) % 97).second
    } else {
        if (c(1052)) {
            var b1053 = g(p(1055), 5)
        } else {
            check(c(1057) || c(1058))
        }
    }
    l1058@ for (i1058 in 0.."${p(1060)}-${7}".length % 3) {
        l1062@ for (i1062 in 1..3) {
            val r1066 = IntArray(3)
            r1066[V(g(p(1069), i1058)).plus2((i1062 + i1062 * 2) % 97, intArrayOf(i1062, 3)[5 % 2]) % 3] += f3(chk(c(1079), i1058) { "m1079" }, early(i1062) { x1081 -> f2(x1081, i1058) }, (i1062 + i1062 * 2) % 97)
            t(r1066[0] + r1066[1] * 2 + r1066[2] * 3)
            t(box(1088).put(i1058, p(1090)).v)
        }
        check(c(1091) || c(1092)) { t(9); 1 }
        var b1092 = Pair(n(1094)!!, (if (c(1095)) i1058 else continue@l1058)).second
    }
    val a1100 = s2(V(p(1103)).plus2(p(1104), p(1105)), g(3, 3))
    l1109@ for (i1109 in 0 until 2) {
        var b1114 = box(1115).sput(p(1116)).v
        if (c(1117)) {
            try {
                val o1119 = box(1119)
                o1119.v = n(1120)!!
                o1119.w[(when (n(1123).let { if (it == null) return a1100; it + i1109 } % 3) { 0 -> f3(i1109, b1114, a1100); 1 -> V(5).plus2(p(1135), i1109); else -> return i1109 }) % 3] += (sn(1143) ?: g(6, s(1144))).toLong()
                t(o1119.v); t(o1119.w[0] + o1119.w[1] + o1119.w[2])
                b1114 = (try { V(p(1149)).plus2(a1100, p(1151)) } catch (e: Boom) { t(e.message); g(p(1153).toLong(), b1114).toInt() })
                val r1155 = IntArray(3)
                r1155[s(1156) % 3] += s(1157)
                t(r1155[0] + r1155[1] * 2 + r1155[2] * 3)
            } catch (e: Boom) { t(e.message) }
            var b1158 = chk(c(1159), p(1160)) { "m1159" }
            var i1161 = 0
            l1161@ while (i1161++ < 3) {
                val o1162 = box(1162)
                o1162.v += run { if (c(1163)) return@run i1109; b1114 }
                o1162.w[(if (c(1166)) chk(c(1167), b1158) { "m1167" } else return b1158) % 3] += run { if (c(1173)) return@run 9; i1161 }.toLong()
                t(o1162.v); t(o1162.w[0] + o1162.w[1] + o1162.w[2])
                val a1176 = early((n(1179) ?: continue@l1161)) { x1177 -> f2(x1177, (sn(1186) ?: p(1187))) }
                t(box(1189).sput(b1114).v)
            }
        } else {
            var i1191 = 0
            l1191@ while (i1191++ < 3) {
                require(c(1192) || c(1193)) { t(9); 1 }
                check(c(1193) || c(1194)) { t(9); 1 }
            }
        }
    }
    return 9
}
suspend fun f10(): Int {
    check(c(1194) || c(1195)) { t(9); 1 }
    if (c(1195)) {
        var b1196 = n(1198).let { if (it == null) return p(1203); it + 0 }
        val a1205 = early(b1196) { x1206 -> f2(x1206, 1) }
        l1209@ for (i1209 in 1..2) {
            l1214@ for (i1214 in 1..2) {
                val r1218 = IntArray(3)
                r1218[(try { 5 } catch (e: Boom) { t(e.message); i1214 }) % 3] = (if (c(1222)) a1205 else b1196)
                t(r1218[0] + r1218[1] * 2 + r1218[2] * 3)
            }
            val a1225 = n(1226)!!
        }
    } else {
        l1227@ for (i1227 in 2 downTo 1) {
            var b1230 = (n(1232) ?: return i1227)
            repeat(2) { i1236 ->
                val r1237 = IntArray(3)
                r1237[intArrayOf(b1230, p(1240))[i1227 % 2] % 3] = f3(b1230, b1230++, 6)
                t(r1237[0] + r1237[1] * 2 + r1237[2] * 3)
                check(c(1244) || c(1245))
                val o1245 = box(1245)
                o1245.v += (7 + p(1248) * 2) % 97
                o1245.w[g(V(1).plus2(b1230, 9).toLong(), Pair(5, p(1256)).second).toInt() % 3] += f2(n(1258)!!, chk(c(1259), i1236) { "m1259" }).toLong()
                t(o1245.v); t(o1245.w[0] + o1245.w[1] + o1245.w[2])
            }
        }
    }
    l1261@ for (i1261 in 2 downTo 1) {
        var b1264 = s2((when (i1261 % 3) { 0 -> 6; 1 -> p(1269); else -> continue@l1261 }), V(i1261).plus2(i1261, i1261))
    }
    val r1277 = IntArray(3)
    r1277[(if (c(1278)) p(1279) else p(1280)) % 3] = (try { 9 } catch (e: Boom) { t(e.message); 3 })
    t(r1277[0] + r1277[1] * 2 + r1277[2] * 3)
    return 10
}
val f11: suspend () -> Int = f11@{
    try {
        var i1285 = 0
        l1285@ while (i1285++ < 3) {
            if (c(1286)) {
                val o1287 = box(1287)
                o1287.v += n(1289).let { if (it == null) continue@l1285; it + p(1294) }
                o1287.w[V((n(1297) ?: break@l1285)).plus2(intArrayOf(7, p(1303))[i1285 % 2], (when (i1285 % 3) { 0 -> 4; 1 -> i1285; else -> continue@l1285 })) % 3] += early(intArrayOf(6, 2)[p(1316) % 2]) { x1312 -> f2(x1312, "${1}-${i1285}".length) }.toLong()
                t(o1287.v); t(o1287.w[0] + o1287.w[1] + o1287.w[2])
                var b1320 = (n(1322) ?: return@f11 p(1323))
                t(f2(b1320, run { b1320 = (if (c(1329)) 6 else return@f11 4); b1320 + 1 }))
            } else {
                val r1334 = IntArray(3)
                r1334[f2(intArrayOf(p(1337), i1285)[i1285 % 2], intArrayOf(3, i1285)[1 % 2]) % 3] = (if (c(1344)) 0 else p(1346))
                t(r1334[0] + r1334[1] * 2 + r1334[2] * 3)
            }
            if (c(1347)) {
                val a1348 = (if (c(1349)) (5 + i1285 * 2) % 97 else (try { p(1354) } catch (e: Boom) { t(e.message); p(1355) }))
                var b1356 = Pair(n(1359).let { if (it == null) throw Boom("x1362"); it + 3 }, (n(1365) ?: continue@l1285)).second
                val a1369 = (p(1371) + i1285 * 2) % 97
            } else {
                var b1373 = (n(1375) ?: i1285)
            }
            var b1377 = (if (c(1378)) i1285 else break@l1285)
        }
        val a1383 = box(1384).put(4, p(1386)).v
    } catch (e: Boom) { t(e.message) }
    intArrayOf(4, 5).forEach { i1387 ->
        l1388@ for (i1388 in 1..3) {
            val r1392 = IntArray(3)
            r1392[V((try { i1387 } catch (e: Boom) { t(e.message); i1388 })).plus2((n(1398) ?: return@f11 p(1399)), early(4) { x1402 -> f2(x1402, i1387) }) % 3] += (n(1406) ?: "${p(1408)}-${i1387}".length)
            t(r1392[0] + r1392[1] * 2 + r1392[2] * 3)
            try {
                t(listOf((try { i1388 } catch (e: Boom) { t(e.message); 3 }), box(1416).put(9, 2).v).last())
            } catch (e: Boom) { t(e.message) } finally { t("f1410") }
        }
        val o1419 = box(1419)
        o1419.v += (if (c(1420)) V(i1387).plus2(1, i1387) else return@f11 9)
        o1419.w[box(1429).put(i1387, i1387).v % 3] += intArrayOf(3, i1387)[p(1435) % 2].toLong()
        t(o1419.v); t(o1419.w[0] + o1419.w[1] + o1419.w[2])
    }
    l1436@ for (i1436 in 3 downTo 1) {
        check(c(1440) || c(1441)) { t(9); 1 }
    }
    val a1441 = listOf((try { p(1444) } catch (e: Boom) { t(e.message); 3 }), g(p(1447), p(1448))).last()
    11
}
suspend fun f12(): Int {
    val a1449 = (when (p(1451) % 3) { 0 -> p(1452); 1 -> 9; else -> return 5 })
    var b1457 = s2(f2(p(1460), p(1461)), g(a1449, 1))
    val o1465 = box(1465)
    o1465.v = "${b1457}-${7}".length
    o1465.w[f3(listOf(p(1471), p(1472)).last(), g(a1449.toLong(), 1).toInt(), sn(1478).let { if (it == null) throw Boom("x1481"); it + b1457 }) % 3] += "${s2(b1457, 8)}-${(when (p(1488) % 3) { 0 -> a1449; 1 -> p(1490); else -> return a1449 })}".length.toLong()
    t(o1465.v); t(o1465.w[0] + o1465.w[1] + o1465.w[2])
    check(c(1494) || c(1495))
    return 12
}
suspend fun f13(): Int {
    if (c(1495)) {
        var i1496 = 0
        l1496@ while (i1496++ < 3) {
            t(Pair(1, i1496).second)
        }
    } else {
        check(c(1501) || c(1502)) { t(9); 1 }
    }
    if (c(1502)) {
        require(c(1503) || c(1504)) { t(9); 1 }
        intArrayOf(4, 5).forEach { i1504 ->
            require(c(1505) || c(1506)) { t(9); 1 }
            t(chk(c(1507), box(1508).put(p(1509), p(1510)).v) { "m1507" })
            if (c(1511)) {
                val r1512 = IntArray(3)
                r1512[(p(1514) + p(1515) * 2) % 97 % 3] += V("${5}-${4}".length).plus2((n(1521) ?: return p(1523)), run { if (c(1525)) return@run i1504; 5 })
                t(r1512[0] + r1512[1] * 2 + r1512[2] * 3)
                val a1528 = V(i1504).plus2(p(1531), p(1532))
                var b1533 = intArrayOf(Pair(a1528, p(1537)).second, run { if (c(1538)) return@run p(1539); i1504 })[(if (c(1541) && i1504 > (n(1543) ?: throw Boom("x1546"))) a1528 else p(1548)) % 2]
            } else {
                val a1549 = (box(1551).put(1, 6).v + (if (c(1554) && 7 > (n(1556) ?: throw Boom("x1559"))) p(1560) else i1504) * 2) % 97
            }
        }
    } else {
        l1562@ for (i1562 in listOf(1, 2)) {
            val r1565 = IntArray(3)
            r1565[n(1567).let { if (it == null) continue@l1562; it + p(1572) } % 3] += s2(p(1574), p(1575))
            t(r1565[0] + r1565[1] * 2 + r1565[2] * 3)
            l1576@ for (i1576 in 3 downTo 1) {
                var b1581 = (when ((if (c(1583)) 5 else i1562) % 3) { 0 -> (if (c(1586)) p(1587) else continue@l1562); 1 -> f3(i1576, i1562, p(1594)); else -> continue@l1562 })
            }
        }
    }
    check(c(1599) || c(1600)) { t(9); 1 }
    l1600@ for (i1600 in 0..g(1, p(1603)) % 3) {
        val o1604 = box(1604)
        o1604.v += Pair(listOf(i1600, i1600).last(), early(6) { x1609 -> f2(x1609, p(1611)) }).second
        o1604.w[g((try { p(1614) } catch (e: Boom) { t(e.message); 0 }).toLong(), "${i1600}-${1}".length).toInt() % 3] += Pair(p(1620), p(1621)).second.toLong()
        t(o1604.v); t(o1604.w[0] + o1604.w[1] + o1604.w[2])
    }
    return 13
}
suspend fun f14(): Int {
    check(c(1622) || c(1623)) { t(9); 1 }
    if (c(1623)) {
        try {
            l1625@ for (i1625 in 0 until 3) {
                val r1629 = IntArray(3)
                r1629[g(p(1631), 5) % 3] = f2(run { if (c(1634)) return@run 6; i1625 }, (n(1638) ?: 5))
                t(r1629[0] + r1629[1] * 2 + r1629[2] * 3)
                check(c(1640) || c(1641))
                t((try { 9 } catch (e: Boom) { t(e.message); p(1644) }))
            }
            var b1645 = V(p(1647)).plus2(p(1648), p(1649))
            val o1650 = box(1650)
            o1650.v = (n(1652) ?: b1645)
            o1650.w[chk(c(1655), f2(p(1657), p(1658))) { "m1655" } % 3] += (n(1660) ?: throw Boom("x1664")).toLong()
            t(o1650.v); t(o1650.w[0] + o1650.w[1] + o1650.w[2])
        } catch (e: Boom) { t(e.message) }
        l1666@ for (i1666 in 1..2) {
            val a1669 = (if (c(1670)) (n(1672) ?: i1666) else continue@l1666)
        }
        t(early((n(1681) ?: p(1683))) { x1679 -> f2(x1679, g(8.toLong(), 6).toInt()) })
    } else {
        if (c(1687)) {
            require(c(1688) || c(1689)) { t(9); 1 }
            var b1689 = intArrayOf(V(p(1692)).plus2(8, 5), (if (c(1695)) 1 else 8))[(if (c(1698)) p(1699) else throw Boom("x1702")) % 2]
            t((n(1705) ?: f3(b1689, b1689++, p(1708))))
        } else {
            l1709@ for (i1709 in intArrayOf(3, 4)) {
                val r1712 = IntArray(3)
                r1712[n(1714).let { if (it == null) break@l1709; it + 1 } % 3] = (n(1721) ?: return 9)
                t(r1712[0] + r1712[1] * 2 + r1712[2] * 3)
                check(c(1725) || c(1726))
                t("${i1709}-${p(1729)}".length)
            }
        }
    }
    val a1730 = box(1731).put(p(1732), p(1733)).v
    t(early(6) { x1735 -> f2(x1735, a1730) })
    return 14
}
val f15: suspend () -> Int = f15@{
    var b1738 = V((try { 2 } catch (e: Boom) { t(e.message); p(1742) })).plus2(run { if (c(1743)) return@run 3; 9 }, (if (c(1746)) p(1747) else p(1748)))
    l1749@ for (i1749 in intArrayOf(3, 4)) {
        times(3) { i1753 ->
            require(c(1754) || c(1755))
            l1755@ for (i1755 in listOf(1, 2)) {
                t((if (c(1760) && b1738 > (n(1762) ?: return@f15 i1755)) i1749 else p(1767)))
            }
            if (c(1768)) {
                val o1769 = box(1769)
                o1769.v += box(1770).put(p(1771), i1749).v
                o1769.w["${n(1774)!!}-${g(2, i1753)}".length % 3] += n(1779).let { if (it == null) return@f15 i1753; it + i1749 }.toLong()
                t(o1769.v); t(o1769.w[0] + o1769.w[1] + o1769.w[2])
                var b1785 = f2(b1738, run { b1738 = f3(b1738, b1738++, i1749); b1738 + 1 })
            } else {
                val a1789 = listOf((try { b1738 } catch (e: Boom) { t(e.message); 4 }), listOf(b1738, i1749).last()).last()
            }
        }
        b1738 = early(chk(c(1799), i1749) { "m1799" }) { x1798 -> f2(x1798, (if (c(1801)) p(1802) else i1749)) }
    }
    var b1804 = (if (c(1805) && g(b1738, s(1806)) > (n(1808) ?: return@f15 b1738)) n(1815).let { if (it == null) return@f15 b1738; it + b1738 } else (when (p(1822) % 3) { 0 -> 4; 1 -> b1738; else -> return@f15 2 }))
    try {
        val a1829 = (when (b1804 % 3) { 0 -> b1804; 1 -> b1804; else -> throw Boom("x1836") })
        b1738 = f2("${p(1840)}-${p(1841)}".length, box(1842).sput(b1738).v)
    } catch (e: Boom) { t(e.message) } finally { t("f1828") }
    15
}
suspend fun f16(): Int {
    try {
        t((try { 0 } catch (e: Boom) { t(e.message); 6 }))
    } catch (e: Boom) { t(e.message) }
    var b1849 = (n(1851) ?: return 7)
    val a1857 = Pair(b1849, 4).second
    b1849 += n(1862)!!
    return 16
}
suspend fun f17(): Int {
    l1863@ for (i1863 in 2 downTo 1) {
        val o1867 = box(1867)
        o1867.v += n(1868)!!
        o1867.w[g(Pair(p(1871), i1863).second.toLong(), (try { 8 } catch (e: Boom) { t(e.message); p(1875) })).toInt() % 3] += (when ("${i1863}-${p(1879)}".length % 3) { 0 -> V(i1863).plus2(i1863, p(1883)); 1 -> (if (c(1884)) p(1885) else continue@l1863); else -> continue@l1863 }).toLong()
        t(o1867.v); t(o1867.w[0] + o1867.w[1] + o1867.w[2])
    }
    val r1893 = IntArray(3)
    r1893[(if (c(1894)) 1 else throw Boom("x1898")) % 3] = n(1900).let { if (it == null) return 8; it + p(1904) }
    t(r1893[0] + r1893[1] * 2 + r1893[2] * 3)
    try {
        val a1906 = (n(1908) ?: return p(1909))
        val o1912 = box(1912)
        o1912.v += intArrayOf(chk(c(1914), 7) { "m1914" }, chk(c(1916), p(1917)) { "m1916" })[f2(2, p(1920)) % 2]
        o1912.w[n(1921)!! % 3] += run { if (c(1922)) return@run a1906; p(1924) }.toLong()
        t(o1912.v); t(o1912.w[0] + o1912.w[1] + o1912.w[2])
    } catch (e: Boom) { t(e.message) } finally { t("f1905") }
    if (c(1925)) {
        l1926@ for (i1926 in 2 downTo 1) {
            t(listOf(6, i1926).last())
            intArrayOf(4, 5).forEach { i1934 ->
                t(Pair(listOf(1, i1934).last(), (n(1941) ?: 7)).second)
                check(c(1943) || c(1944)) { t(9); 1 }
            }
            var b1944 = Pair("${4}-${i1926}".length, box(1949).put(p(1950), p(1951)).v).second
        }
    } else {
        var b1952 = (if (c(1953)) "${0}-${p(1956)}".length else return p(1957))
    }
    pause()
    return 17
}
suspend fun f18(): Int {
    l1961@ for (i1961 in 1..3) {
        l1964@ for (i1964 in 0..n(1965)!! % 3) {
            l1966@ for (i1966 in listOf(1, 2)) {
                var b1968 = f2(i1964, i1966)
            }
        }
        var b1972 = (when (chk(c(1974), 1) { "m1974" } % 3) { 0 -> box(1976).sput(p(1977)).v; 1 -> box(1978).put(p(1979), 1).v; else -> return 7 })
    }
    t("${chk(c(1987), 8) { "m1987" }}-${(when (p(1990) % 3) { 0 -> p(1991); 1 -> 1; else -> return p(1994) })}".length)
    l1996@ for (i1996 in intArrayOf(3, 4)) {
        l2000@ for (i2000 in 0 until 2) {
            try {
                t(V(i2000).plus2(p(2008), i1996))
                val a2010 = listOf(i1996, i2000).last()
                val r2014 = IntArray(3)
                r2014[(intArrayOf(i2000, a2010)[2 % 2] + "${i2000}-${i2000}".length * 2) % 97 % 3] += (if (c(2023)) i1996 else return i1996)
                t(r2014[0] + r2014[1] * 2 + r2014[2] * 3)
            } catch (e: Boom) { t(e.message) }
            val o2028 = box(2028)
            o2028.v = box(2029).put(i1996, 1).v
            o2028.w[f2(p(2033), 2) % 3] += early(i2000) { x2035 -> f2(x2035, i2000) }.toLong()
            t(o2028.v); t(o2028.w[0] + o2028.w[1] + o2028.w[2])
        }
    }
    l2038@ for (i2038 in intArrayOf(3, 4)) {
        val a2048 = box(2049).sput(3).v
    }
    return 18
}
val f19: suspend () -> Int = f19@{
    var b2051 = n(2053).let { if (it == null) return@f19 4; it + p(2059) }
    var b2060 = (if (c(2061) && p(2062) > (n(2063) ?: return@f19 p(2066))) b2051 else p(2069))
    l2070@ for (i2070 in intArrayOf(3, 4)) {
        check(c(2077) || c(2078))
    }
    val o2078 = box(2078)
    o2078.v = Pair(6, b2060).second
    o2078.w[chk(c(2082), (b2051 + 5 * 2) % 97) { "m2082" } % 3] += s2(1, b2051).toLong()
    t(o2078.v); t(o2078.w[0] + o2078.w[1] + o2078.w[2])
    19
}
suspend fun f20(): Int {
    repeat(3) { i2089 ->
        var b2090 = f2(2, i2089)
        l2094@ for (i2094 in 1..2) {
            l2102@ for (i2102 in 0 until 2) {
                val o2108 = box(2108)
                o2108.v += run { if (c(2109)) return@run chk(c(2110), i2089) { "m2110" }; Pair(p(2113), i2094).second }
                o2108.w[(n(2116) ?: i2102) % 3] += (try { f3(b2090, b2090++, b2090) } catch (e: Boom) { t(e.message); (n(2122) ?: return 1) }).toLong()
                t(o2108.v); t(o2108.w[0] + o2108.w[1] + o2108.w[2])
                val a2126 = intArrayOf(listOf(8, 1).last(), intArrayOf(p(2132), i2089)[p(2134) % 2])[(if (c(2135)) p(2136) else 0) % 2]
            }
            check(c(2138) || c(2139))
            val o2139 = box(2139)
            o2139.v += (when (b2090 % 3) { 0 -> i2089; 1 -> p(2143); else -> throw Boom("x2146") })
            o2139.w[n(2148).let { if (it == null) break@l2094; it + i2089 } % 3] += g(chk(c(2155), p(2156)) { "m2155" }.toLong(), f2(b2090, run { b2090 = b2090; b2090 + 1 })).toInt().toLong()
            t(o2139.v); t(o2139.w[0] + o2139.w[1] + o2139.w[2])
        }
        l2159@ for (i2159 in listOf(1, 2)) {
            if (c(2165)) {
                require(c(2166) || c(2167)) { t(9); 1 }
                require(c(2167) || c(2168)) { t(9); 1 }
            } else {
                val r2168 = IntArray(3)
                r2168[(if (c(2169)) n(2170)!! else (n(2172) ?: b2090)) % 3] = (n(2175) ?: break@l2159)
                t(r2168[0] + r2168[1] * 2 + r2168[2] * 3)
            }
            try {
                val r2180 = IntArray(3)
                r2180[box(2181).put(p(2182), p(2183)).v % 3] = n(2184)!!
                t(r2180[0] + r2180[1] * 2 + r2180[2] * 3)
            } catch (e: Boom) { t(e.message) } finally { t("f2179") }
            val r2185 = IntArray(3)
            r2185[Pair((if (c(2187)) p(2188) else i2089), (n(2191) ?: continue@l2159)).second % 3] = (when (i2089 % 3) { 0 -> i2089; 1 -> p(2198); else -> return i2089 })
            t(r2185[0] + r2185[1] * 2 + r2185[2] * 3)
        }
    }
    val a2202 = box(2203).sput(box(2204).sput(p(2205)).v).v
    val r2206 = IntArray(3)
    r2206[s(2207) % 3] = g(intArrayOf(p(2210), 2)[5 % 2], g(8, s(2213)))
    t(r2206[0] + r2206[1] * 2 + r2206[2] * 3)
    var i2215 = 0
    l2215@ while (i2215++ < 3) {
        var i2216 = 0
        l2216@ while (i2216++ < 2) {
            val r2217 = IntArray(3)
            r2217[(if (c(2218)) run { if (c(2219)) return@run i2216; i2216 } else early(a2202) { x2222 -> f2(x2222, 6) }) % 3] = f2(g(i2216.toLong(), a2202).toInt(), (if (c(2229)) i2216 else 4))
            t(r2217[0] + r2217[1] * 2 + r2217[2] * 3)
            times(2) { i2232 ->
                t((n(2235) ?: throw Boom("x2238")))
            }
            if (c(2239)) {
                val r2240 = IntArray(3)
                r2240[n(2242).let { if (it == null) throw Boom("x2245"); it + p(2246) } % 3] = (if (c(2247)) run { if (c(2248)) return@run 1; i2216 } else return i2216)
                t(r2240[0] + r2240[1] * 2 + r2240[2] * 3)
                t((n(2257) ?: Pair(a2202, a2202).second))
                var b2261 = (if (c(2262)) i2216 else break@l2215)
            } else {
                val r2267 = IntArray(3)
                r2267[intArrayOf(i2215, p(2270))[p(2271) % 2] % 3] += (if (c(2272)) 5 else throw Boom("x2276"))
                t(r2267[0] + r2267[1] * 2 + r2267[2] * 3)
            }
        }
        if (c(2277)) {
            var i2278 = 0
            l2278@ while (i2278++ < 3) {
                t((if (c(2280)) (if (c(2281)) i2215 else continue@l2278) else (a2202 + p(2288) * 2) % 97))
                t(g(a2202.toLong(), i2278).toInt())
            }
            val r2293 = IntArray(3)
            r2293[(6 + 2 * 2) % 97 % 3] += box(2297).put(p(2298), 9).v
            t(r2293[0] + r2293[1] * 2 + r2293[2] * 3)
        } else {
            l2300@ for (i2300 in 3 downTo 1) {
                t((if (c(2307) && i2300 > (n(2309) ?: continue@l2215)) p(2313) else i2215))
                t((n(2317) ?: break@l2300))
            }
        }
    }
    return 20
}
suspend fun f21(): Int {
    l2321@ for (i2321 in 0 until 2) {
        val a2325 = Pair(intArrayOf(8, i2321)[i2321 % 2], (if (c(2331)) p(2332) else 3)).second
    }
    var b2334 = s2(3, p(2337))
    val r2338 = IntArray(3)
    r2338[g((when (6 % 3) { 0 -> p(2342); 1 -> b2334; else -> return p(2344) }), s(2339)) % 3] = (when (Pair(p(2349), 0).second % 3) { 0 -> g(b2334, 5); 1 -> n(2355).let { if (it == null) throw Boom("x2359"); it + p(2360) }; else -> throw Boom("x2363") })
    t(r2338[0] + r2338[1] * 2 + r2338[2] * 3)
    l2365@ for (i2365 in intArrayOf(3, 4)) {
        l2372@ for (i2372 in 2 downTo 1) {
            l2376@ for (i2376 in listOf(1, 2)) {
                val a2380 = (n(2382) ?: V(b2334).plus2(i2365, p(2386)))
                b2334 = f3(b2334, b2334++, listOf(3, 8).last())
            }
            try {
                val o2393 = box(2393)
                o2393.v = g(f3(b2334, b2334++, b2334).toLong(), (n(2398) ?: return b2334)).toInt()
                o2393.w[(n(2403) ?: return 7) % 3] += n(2407)!!.toLong()
                t(o2393.v); t(o2393.w[0] + o2393.w[1] + o2393.w[2])
                require(c(2408) || c(2409)) { t(9); 1 }
            } catch (e: Boom) { t(e.message) } finally { t("f2392") }
            val o2409 = box(2409)
            o2409.v += f3(5, i2372, i2372)
            o2409.w[box(2414).put(f3(b2334, b2334++, 1), g(6.toLong(), i2365).toInt()).v % 3] += listOf(intArrayOf(3, 6)[6 % 2], n(2425)!!).last().toLong()
            t(o2409.v); t(o2409.w[0] + o2409.w[1] + o2409.w[2])
        }
    }
    return 21
}
suspend fun f22(): Int {
    l2426@ for (i2426 in 0 until 3) {
        val r2434 = IntArray(3)
        r2434[chk(c(2435), p(2436)) { "m2435" } % 3] = chk(c(2437), box(2438).sput(p(2439)).v) { "m2437" }
        t(r2434[0] + r2434[1] * 2 + r2434[2] * 3)
        val a2440 = (when ((sn(2444) ?: break@l2426) % 3) { 0 -> listOf(i2426, 8).last(); 1 -> n(2452).let { if (it == null) throw Boom("x2456"); it + 9 }; else -> break@l2426 })
    }
    val r2462 = IntArray(3)
    r2462[box(2463).put(9, 0).v % 3] = run { if (c(2466)) return@run 4; p(2468) }
    t(r2462[0] + r2462[1] * 2 + r2462[2] * 3)
    var i2469 = 0
    l2469@ while (i2469++ < 3) {
        val a2470 = listOf(run { if (c(2472)) return@run p(2473); 0 }, f3(7, p(2477), i2469)).last()
        val o2479 = box(2479)
        o2479.v = f2(i2469, a2470)
        o2479.w[Pair(n(2485).let { if (it == null) return i2469; it + a2470 }, chk(c(2490), p(2491)) { "m2490" }).second % 3] += f3(3, a2470, a2470).toLong()
        t(o2479.v); t(o2479.w[0] + o2479.w[1] + o2479.w[2])
    }
    if (c(2496)) {
        var b2497 = Pair(intArrayOf(p(2500), 4)[p(2502) % 2], "${0}-${p(2505)}".length).second
        require(c(2506) || c(2507)) { t(9); 1 }
        try {
            var b2508 = box(2509).sput(g(3, s(2510))).v
            repeat(3) { i2512 ->
                t(s2(p(2515), 5))
                t((try { b2497 } catch (e: Boom) { t(e.message); p(2520) }))
                t(f3(g(i2512, s(2523)), g(b2508, i2512), s2(4, b2497)))
            }
        } catch (e: Boom) { t(e.message) }
    } else {
        l2531@ for (i2531 in 1..2) {
            var b2535 = (5 + p(2538) * 2) % 97
            l2539@ for (i2539 in 3 downTo 1) {
                val o2543 = box(2543)
                o2543.v += (when (i2531 % 3) { 0 -> p(2546); 1 -> p(2547); else -> continue@l2539 })
                o2543.w[run { if (c(2551)) return@run (when (p(2553) % 3) { 0 -> b2535; 1 -> b2535; else -> continue@l2531 }); (if (c(2559)) 3 else 3) } % 3] += s2(i2531, i2531).toLong()
                t(o2543.v); t(o2543.w[0] + o2543.w[1] + o2543.w[2])
                t(box(2566).sput(i2539).v)
                t(g(s(2570), (if (c(2571)) p(2572) else throw Boom("x2575"))))
            }
        }
    }
    return 22
}
val f23: suspend () -> Int = f23@{
    t(f3(V(9).plus2(p(2580), p(2581)), (when (p(2583) % 3) { 0 -> p(2584); 1 -> p(2585); else -> throw Boom("x2588") }), intArrayOf(9, 8)[2 % 2]))
    val o2593 = box(2593)
    o2593.v += run { if (c(2594)) return@run 6; 8 }
    o2593.w[n(2598).let { if (it == null) return@f23 3; it + 4 } % 3] += listOf((n(2605) ?: return@f23 4), g(p(2610), 7)).last().toLong()
    t(o2593.v); t(o2593.w[0] + o2593.w[1] + o2593.w[2])
    l2612@ for (i2612 in listOf(1, 2)) {
        val a2618 = f3(V(p(2621)).plus2(i2612, 6), V(p(2625)).plus2(p(2626), i2612), "${i2612}-${2}".length)
        var b2631 = (if (c(2632)) early(i2612) { x2633 -> f2(x2633, 3) } else return@f23 p(2639))
    }
    val a2640 = chk(c(2641), n(2642)!!) { "m2641" }
    23
}
suspend fun f24(): Int {
    var b2643 = run { if (c(2644)) return@run 3; p(2646) }
    var i2647 = 0
    l2647@ while (i2647++ < 2) {
        if (c(2648)) {
            val a2649 = "${b2643}-${p(2652)}".length
            t(intArrayOf(intArrayOf(9, b2643)[p(2658) % 2], (n(2660) ?: throw Boom("x2663")))[n(2664)!! % 2])
            l2665@ for (i2665 in 0..(if (c(2666)) 3 else return b2643) % 3) {
                val o2671 = box(2671)
                o2671.v = n(2672)!!
                o2671.w[early(intArrayOf(b2643, p(2676))[a2649 % 2]) { x2673 -> f2(x2673, Pair(a2649, p(2680)).second) } % 3] += (n(2682) ?: return i2647).toLong()
                t(o2671.v); t(o2671.w[0] + o2671.w[1] + o2671.w[2])
                var b2687 = f3(g(p(2690).toLong(), i2647).toInt(), (n(2693) ?: continue@l2647), (try { p(2698) } catch (e: Boom) { t(e.message); a2649 }))
            }
        } else {
            b2643 = ((n(2703) ?: throw Boom("x2706")) + intArrayOf(p(2708), i2647)[p(2710) % 2] * 2) % 97
        }
        t((try { i2647 } catch (e: Boom) { t(e.message); i2647 }))
    }
    var b2715 = g(2.toLong(), b2643).toInt()
    intArrayOf(4, 5).forEach { i2719 ->
        l2720@ for (i2720 in listOf(1, 2)) {
            val r2724 = IntArray(3)
            r2724[g(i2719, i2720) % 3] = (if (c(2728) && i2720 > (n(2730) ?: break@l2720)) p(2735) else p(2736))
            t(r2724[0] + r2724[1] * 2 + r2724[2] * 3)
            val a2737 = chk(c(2738), f2(b2643, run { b2643 = p(2740); b2643 + 1 })) { "m2738" }
        }
        l2741@ for (i2741 in 1..2) {
            l2744@ for (i2744 in 0 until 3) {
                require(c(2748) || c(2749))
                b2643 = g(b2715, s(2750))
                var b2752 = f2(p(2754), b2643)
            }
        }
    }
    return 24
}
suspend fun f25(): Int {
    t(f3(s2(7, 4), g(4.toLong(), p(2763)).toInt(), g(p(2765), s(2764))))
    if (c(2766)) {
        var b2767 = box(2768).sput(p(2769)).v
        val r2770 = IntArray(3)
        r2770[s(2771) % 3] += listOf(p(2773), b2767).last()
        t(r2770[0] + r2770[1] * 2 + r2770[2] * 3)
    } else {
        t((n(2777) ?: return p(2779)))
    }
    t((when (4 % 3) { 0 -> p(2786); 1 -> p(2787); else -> return 2 }))
    if (c(2791)) {
        if (c(2792)) {
            val r2793 = IntArray(3)
            r2793[s2(p(2795), 0) % 3] += listOf(3, p(2799)).last()
            t(r2793[0] + r2793[1] * 2 + r2793[2] * 3)
            if (c(2800)) {
                check(c(2801) || c(2802))
                val a2802 = (when ((n(2805) ?: throw Boom("x2809")) % 3) { 0 -> n(2811).let { if (it == null) return p(2814); it + p(2816) }; 1 -> box(2817).sput(p(2818)).v; else -> return p(2822) })
                t((when (a2802 % 3) { 0 -> a2802; 1 -> 3; else -> return a2802 }))
            } else {
                t(Pair(box(2833).sput(6).v, (if (c(2835)) 6 else throw Boom("x2839"))).second)
            }
        } else {
            l2840@ for (i2840 in 0 until 2) {
                val o2845 = box(2845)
                o2845.v += run { if (c(2846)) return@run p(2847); p(2848) }
                o2845.w[(8 + p(2851) * 2) % 97 % 3] += Pair(n(2853)!!, "${8}-${7}".length).second.toLong()
                t(o2845.v); t(o2845.w[0] + o2845.w[1] + o2845.w[2])
                val o2857 = box(2857)
                o2857.v = f3(early(p(2860)) { x2859 -> f2(x2859, 6) }, (if (c(2862)) p(2863) else p(2864)), g(i2840, i2840))
                o2857.w[(if (c(2868)) p(2869) else return i2840) % 3] += g(intArrayOf(3, i2840)[i2840 % 2].toLong(), run { if (c(2878)) return@run 2; 2 }).toInt().toLong()
                t(o2857.v); t(o2857.w[0] + o2857.w[1] + o2857.w[2])
                var b2881 = (try { i2840 } catch (e: Boom) { t(e.message); i2840 })
            }
        }
        t(s(2886))
        var b2887 = (if (c(2888) && p(2889) > (sn(2891) ?: return p(2892))) 5 else 8)
    } else {
        val o2897 = box(2897)
        o2897.v = (when (Pair(p(2900), p(2901)).second % 3) { 0 -> box(2902).sput(p(2903)).v; 1 -> (sn(2906) ?: return 7); else -> throw Boom("x2912") })
        o2897.w[intArrayOf(run { if (c(2915)) return@run p(2916); p(2917) }, f3(p(2919), p(2920), p(2921)))[g(p(2923), s(2922)) % 2] % 3] += early(0) { x2924 -> f2(x2924, 3) }.toLong()
        t(o2897.v); t(o2897.w[0] + o2897.w[1] + o2897.w[2])
    }
    return 25
}
suspend fun f26(): Int {
    l2927@ for (i2927 in listOf(1, 2)) {
        check(c(2932) || c(2933))
        val o2933 = box(2933)
        o2933.v = (if (c(2934) && Pair(i2927, 4).second > (n(2938) ?: break@l2927)) Pair(i2927, i2927).second else sn(2949).let { if (it == null) continue@l2927; it + i2927 })
        o2933.w[early(9) { x2954 -> f2(x2954, p(2956)) } % 3] += V((if (c(2958)) i2927 else continue@l2927)).plus2((i2927 + p(2965) * 2) % 97, (if (c(2966)) i2927 else break@l2927)).toLong()
        t(o2933.v); t(o2933.w[0] + o2933.w[1] + o2933.w[2])
        val a2971 = listOf(5, i2927).last()
    }
    if (c(2975)) {
        l2976@ for (i2976 in 3 downTo 1) {
            val o2980 = box(2980)
            o2980.v += n(2982).let { if (it == null) return i2976; it + i2976 }
            o2980.w[g(box(2988).put(p(2989), p(2990)).v, (n(2992) ?: i2976)) % 3] += box(2994).put((if (c(2995)) 1 else 1), "${i2976}-${p(3000)}".length).v.toLong()
            t(o2980.v); t(o2980.w[0] + o2980.w[1] + o2980.w[2])
            check(c(3001) || c(3002))
            check(c(3002) || c(3003))
        }
        t(chk(c(3004), listOf(6, 6).last()) { "m3004" })
    } else {
        if (c(3008)) {
            check(c(3009) || c(3010))
        } else {
            require(c(3010) || c(3011))
        }
    }
    if (c(3011)) {
        var b3012 = box(3013).put(8, p(3015)).v
        intArrayOf(4, 5).forEach { i3016 ->
            val a3017 = listOf(f2(b3012, run { b3012 = b3012; b3012 + 1 }), (if (c(3021)) i3016 else b3012)).last()
        }
        l3024@ for (i3024 in intArrayOf(3, 4)) {
            try {
                val o3032 = box(3032)
                o3032.v = g(0.toLong(), i3024).toInt()
                o3032.w[f3(b3012, b3012, i3024) % 3] += (g(i3024, i3024) + (if (c(3044)) i3024 else 5) * 2) % 97.toLong()
                t(o3032.v); t(o3032.w[0] + o3032.w[1] + o3032.w[2])
            } catch (e: Boom) { t(e.message) }
            var i3047 = 0
            l3047@ while (i3047++ < 2) {
                b3012 += (if (c(3049)) g(b3012.toLong(), i3047).toInt() else intArrayOf(i3024, i3024)[p(3056) % 2])
                t(f2(b3012, run { b3012 = Pair(b3012, i3047).second; b3012 + 1 }))
            }
            l3062@ for (i3062 in intArrayOf(3, 4)) {
                val a3069 = (b3012 + i3024 * 2) % 97
                t((try { i3024 } catch (e: Boom) { t(e.message); b3012 }))
            }
        }
    } else {
        if (c(3077)) {
            val o3078 = box(3078)
            o3078.v = (sn(3081) ?: return p(3082))
            o3078.w[(try { early(p(3087)) { x3086 -> f2(x3086, p(3088)) } } catch (e: Boom) { t(e.message); "${7}-${1}".length }) % 3] += (try { 3 } catch (e: Boom) { t(e.message); p(3094) }).toLong()
            t(o3078.v); t(o3078.w[0] + o3078.w[1] + o3078.w[2])
            if (c(3095)) {
                t(box(3097).sput(s2(p(3099), p(3100))).v)
                val r3101 = IntArray(3)
                r3101[(try { 6 } catch (e: Boom) { t(e.message); 4 }) % 3] = box(3105).sput((n(3107) ?: 3)).v
                t(r3101[0] + r3101[1] * 2 + r3101[2] * 3)
            } else {
                require(c(3110) || c(3111)) { t(9); 1 }
            }
        } else {
            var b3111 = box(3112).put(box(3113).put(7, 7).v, n(3117).let { if (it == null) return p(3119); it + p(3122) }).v
        }
    }
    t((n(3125) ?: return 2))
    return 26
}
val f27: suspend () -> Int = f27@{
    var b3131 = Pair(p(3133), 8).second
    val a3135 = f3(b3131, b3131++, (if (c(3137)) p(3138) else b3131))
    if (c(3140)) {
        l3141@ for (i3141 in 0 until 2) {
            t(chk(c(3145), b3131) { "m3145" })
        }
        times(2) { i3147 ->
            l3148@ for (i3148 in 1..2) {
                var b3152 = listOf(b3131, b3131).last()
            }
            b3131 += (if (c(3157)) f3(b3131, b3131++, i3147) else return@f27 b3131)
        }
        intArrayOf(4, 5).forEach { i3164 ->
            val r3165 = IntArray(3)
            r3165[g(f3(b3131, b3131++, b3131).toLong(), chk(c(3169), p(3170)) { "m3169" }).toInt() % 3] = g(f3(1, b3131, a3135), f2(i3164, p(3178)))
            t(r3165[0] + r3165[1] * 2 + r3165[2] * 3)
            if (c(3179)) {
                t(g(Pair(a3135, p(3184)).second.toLong(), (if (c(3185) && i3164 > (n(3187) ?: throw Boom("x3190"))) 4 else a3135)).toInt())
                require(c(3193) || c(3194))
            } else {
                b3131 = (if (c(3195)) f3(a3135, i3164, 0) else f3(a3135, 2, p(3203)))
            }
            try {
                val o3205 = box(3205)
                o3205.v = (n(3207) ?: return@f27 1)
                o3205.w[chk(c(3211), i3164) { "m3211" } % 3] += V(i3164).plus2(p(3215), 3).toLong()
                t(o3205.v); t(o3205.w[0] + o3205.w[1] + o3205.w[2])
            } catch (e: Boom) { t(e.message) }
        }
    } else {
        var b3217 = box(3218).sput(7).v
    }
    l3220@ for (i3220 in listOf(1, 2)) {
        try {
            if (c(3225)) {
                var b3226 = (when (a3135 % 3) { 0 -> 9; 1 -> a3135; else -> throw Boom("x3233") })
                var b3234 = (if (c(3235)) a3135 else return@f27 3)
            } else {
                require(c(3240) || c(3241))
            }
            val a3241 = Pair((if (c(3243) && i3220 > (n(3245) ?: throw Boom("x3248"))) b3131 else i3220), (if (c(3251)) i3220 else return@f27 b3131)).second
        } catch (e: Boom) { t(e.message) }
        l3256@ for (i3256 in 1..2) {
            l3260@ for (i3260 in listOf(1, 2)) {
                var b3265 = f3(b3131, b3131++, i3256)
                require(c(3268) || c(3269)) { t(9); 1 }
                val a3269 = run { if (c(3270)) return@run b3265; b3131 }
            }
            if (c(3273)) {
                require(c(3274) || c(3275))
                val o3275 = box(3275)
                o3275.v += Pair(f3(b3131, b3131++, p(3278)), (when (a3135 % 3) { 0 -> p(3281); 1 -> i3256; else -> continue@l3220 })).second
                o3275.w[(if (c(3286)) (i3256 + a3135 * 2) % 97 else box(3290).put(b3131, i3256).v) % 3] += listOf(a3135, b3131).last().toLong()
                t(o3275.v); t(o3275.w[0] + o3275.w[1] + o3275.w[2])
            } else {
                t(box(3297).put(i3256, i3256).v)
            }
            l3300@ for (i3300 in 1..3) {
                val a3303 = "${(n(3306) ?: return@f27 3)}-${listOf(i3300, p(3312)).last()}".length
                b3131 += box(3314).put(i3300, a3303).v
            }
        }
        require(c(3317) || c(3318))
    }
    27
}
suspend fun f28(): Int {
    try {
        val o3319 = box(3319)
        o3319.v = early(p(3321)) { x3320 -> f2(x3320, p(3322)) }
        o3319.w[f2(8, 0) % 3] += (if (c(3326)) p(3327) else return p(3329)).toLong()
        t(o3319.v); t(o3319.w[0] + o3319.w[1] + o3319.w[2])
    } catch (e: Boom) { t(e.message) } finally { t("f3318") }
    l3331@ for (i3331 in 3 downTo 1) {
        l3336@ for (i3336 in listOf(1, 2)) {
            if (c(3343)) {
                var b3344 = listOf((n(3347) ?: 3), chk(c(3349), 0) { "m3349" }).last()
                t((when (intArrayOf(2, i3331)[p(3356) % 2] % 3) { 0 -> Pair(b3344, i3331).second; 1 -> Pair(i3336, i3336).second; else -> return i3336 }))
            } else {
                val r3367 = IntArray(3)
                r3367[g(early(i3331) { x3369 -> f2(x3369, p(3371)) }, (try { i3331 } catch (e: Boom) { t(e.message); i3336 })) % 3] = V(i3331).plus2(i3336, i3331)
                t(r3367[0] + r3367[1] * 2 + r3367[2] * 3)
            }
            try {
                var b3380 = Pair(n(3383).let { if (it == null) return i3336; it + i3336 }, (n(3389) ?: p(3390))).second
                val o3391 = box(3391)
                o3391.v = n(3392)!!
                o3391.w[(if (c(3393)) n(3395).let { if (it == null) return i3331; it + b3380 } else return p(3400)) % 3] += (if (c(3404)) Pair(p(3406), i3331).second else V(b3380).plus2(b3380, i3336)).toLong()
                t(o3391.v); t(o3391.w[0] + o3391.w[1] + o3391.w[2])
            } catch (e: Boom) { t(e.message) } finally { t("f3379") }
        }
        l3412@ for (i3412 in listOf(1, 2)) {
            val o3416 = box(3416)
            o3416.v += n(3417)!!
            o3416.w[Pair(n(3419)!!, Pair(i3331, p(3422)).second).second % 3] += intArrayOf((n(3425) ?: break@l3412), f3(4, i3412, i3412))[(n(3434) ?: throw Boom("x3437")) % 2].toLong()
            t(o3416.v); t(o3416.w[0] + o3416.w[1] + o3416.w[2])
        }
        t(intArrayOf((if (c(3440)) i3331 else continue@l3331), Pair(3, i3331).second)[f3(i3331, i3331, 4) % 2])
    }
    val o3452 = box(3452)
    o3452.v += (n(3454) ?: chk(c(3456), p(3457)) { "m3456" })
    o3452.w[intArrayOf((try { 6 } catch (e: Boom) { t(e.message); p(3461) }), f2(0, p(3464)))[s(3465) % 2] % 3] += g(n(3468).let { if (it == null) return 6; it + 2 }.toLong(), early(p(3475)) { x3474 -> f2(x3474, p(3476)) }).toInt().toLong()
    t(o3452.v); t(o3452.w[0] + o3452.w[1] + o3452.w[2])
    l3477@ for (i3477 in 3 downTo 1) {
        val r3479 = IntArray(3)
        r3479[box(3480).sput(i3477).v % 3] += f3(0, i3477, p(3485))
        t(r3479[0] + r3479[1] * 2 + r3479[2] * 3)
        var i3486 = 0
        l3486@ while (i3486++ < 2) {
            if (c(3487)) {
                var b3488 = g(i3486, p(3491))
            } else {
                val o3492 = box(3492)
                o3492.v += f2(i3486, i3477)
                o3492.w[g(4, i3477) % 3] += intArrayOf(0, 2)[p(3502) % 2].toLong()
                t(o3492.v); t(o3492.w[0] + o3492.w[1] + o3492.w[2])
            }
            l3503@ for (i3503 in 0..run { if (c(3504)) return@run i3486; i3486 } % 3) {
                var b3507 = "${i3486}-${p(3510)}".length
                t(Pair(n(3514).let { if (it == null) throw Boom("x3517"); it + i3486 }, (n(3520) ?: p(3521))).second)
            }
        }
    }
    return 28
}
suspend fun f29(): Int {
    val o3522 = box(3522)
    o3522.v += "${f3(p(3525), p(3526), p(3527))}-${n(3528)!!}".length
    o3522.w[listOf(9, 0).last() % 3] += V(early(p(3534)) { x3533 -> f2(x3533, 8) }).plus2(listOf(p(3537), p(3538)).last(), box(3539).put(0, p(3541)).v).toLong()
    t(o3522.v); t(o3522.w[0] + o3522.w[1] + o3522.w[2])
    val o3542 = box(3542)
    o3542.v += intArrayOf((4 + p(3546) * 2) % 97, f3(p(3548), p(3549), p(3550)))[intArrayOf(p(3552), p(3553))[9 % 2] % 2]
    o3542.w[f2((n(3557) ?: throw Boom("x3560")), intArrayOf(2, p(3563))[p(3564) % 2]) % 3] += (4 + 4 * 2) % 97.toLong()
    t(o3542.v); t(o3542.w[0] + o3542.w[1] + o3542.w[2])
    var b3568 = Pair(listOf(1, p(3572)).last(), (p(3574) + p(3575) * 2) % 97).second
    val a3576 = n(3578).let { if (it == null) return b3568; it + b3568 }
    pause()
    return 29
}
suspend fun f30(): Int {
    val a3583 = chk(c(3584), listOf(p(3586), p(3587)).last()) { "m3584" }
    val a3588 = chk(c(3589), a3583) { "m3589" }
    val r3591 = IntArray(3)
    r3591[chk(c(3592), "${9}-${a3588}".length) { "m3592" } % 3] = g(a3583, 9)
    t(r3591[0] + r3591[1] * 2 + r3591[2] * 3)
    l3599@ for (i3599 in intArrayOf(3, 4)) {
        intArrayOf(4, 5).forEach { i3604 ->
            var i3605 = 0
            l3605@ while (i3605++ < 3) {
                val a3606 = (try { i3605 } catch (e: Boom) { t(e.message); p(3609) })
                val o3610 = box(3610)
                o3610.v = (if (c(3611) && (n(3613) ?: p(3614)) > (n(3615) ?: continue@l3599)) n(3621).let { if (it == null) break@l3599; it + i3604 } else g(i3604, i3605))
                o3610.w[g(early(p(3631)) { x3630 -> f2(x3630, a3606) }, "${i3604}-${p(3635)}".length) % 3] += (i3605 + i3605 * 2) % 97.toLong()
                t(o3610.v); t(o3610.w[0] + o3610.w[1] + o3610.w[2])
            }
        }
        t((if (c(3640) && p(3641) > (sn(3643) ?: throw Boom("x3646"))) p(3647) else i3599))
    }
    return 30
}
val f31: suspend () -> Int = f31@{
    l3649@ for (i3649 in listOf(1, 2)) {
        if (c(3653)) {
            val r3654 = IntArray(3)
            r3654[listOf(Pair(p(3657), p(3658)).second, Pair(i3649, i3649).second).last() % 3] = chk(c(3662), (if (c(3663)) p(3664) else 8)) { "m3662" }
            t(r3654[0] + r3654[1] * 2 + r3654[2] * 3)
        } else {
            val a3666 = early((if (c(3668)) 3 else continue@l3649)) { x3667 -> f2(x3667, listOf(p(3674), p(3675)).last()) }
        }
        t(f3((when (9 % 3) { 0 -> 0; 1 -> i3649; else -> break@l3649 }), (sn(3687) ?: continue@l3649), s2(9, i3649)))
    }
    intArrayOf(4, 5).forEach { i3694 ->
        var b3695 = Pair(p(3697), 3).second
        val a3699 = n(3700)!!
        l3701@ for (i3701 in 1..3) {
            val o3705 = box(3705)
            o3705.v += n(3707).let { if (it == null) throw Boom("x3710"); it + i3694 }
            o3705.w[f2(b3695, run { b3695 = a3699; b3695 + 1 }) % 3] += early(p(3715)) { x3714 -> f2(x3714, a3699) }.toLong()
            t(o3705.v); t(o3705.w[0] + o3705.w[1] + o3705.w[2])
        }
    }
    l3717@ for (i3717 in 1..2) {
        val o3721 = box(3721)
        o3721.v += (if (c(3722) && i3717 > (n(3724) ?: continue@l3717)) p(3728) else 4)
        o3721.w[V((n(3732) ?: p(3733))).plus2((try { 4 } catch (e: Boom) { t(e.message); i3717 }), box(3737).put(3, p(3739)).v) % 3] += (if (c(3740)) 5 else continue@l3717).toLong()
        t(o3721.v); t(o3721.w[0] + o3721.w[1] + o3721.w[2])
        var b3745 = intArrayOf((try { i3717 } catch (e: Boom) { t(e.message); p(3749) }), intArrayOf(2, 7)[5 % 2])[n(3755).let { if (it == null) continue@l3717; it + p(3759) } % 2]
    }
    var b3760 = listOf(p(3762), p(3763)).last()
    31
}
suspend fun f32(): Int {
    t(g(early(p(3767)) { x3766 -> f2(x3766, p(3768)) }, f3(8, 7, p(3772))))
    l3773@ for (i3773 in 0 until 2) {
        var i3776 = 0
        l3776@ while (i3776++ < 3) {
            if (c(3777)) {
                check(c(3778) || c(3779))
            } else {
                check(c(3779) || c(3780))
            }
            val o3780 = box(3780)
            o3780.v = s2(g(i3776, i3776), s2(i3776, i3773))
            o3780.w[f3(listOf(2, i3776).last(), f2(8, i3773), early(i3773) { x3795 -> f2(x3795, 1) }) % 3] += "${n(3799)!!}-${s2(i3776, p(3802))}".length.toLong()
            t(o3780.v); t(o3780.w[0] + o3780.w[1] + o3780.w[2])
        }
    }
    val a3803 = (sn(3806) ?: p(3807))
    if (c(3808)) {
        l3809@ for (i3809 in intArrayOf(3, 4)) {
            l3813@ for (i3813 in 1..3) {
                val r3820 = IntArray(3)
                r3820[listOf(i3813, 0).last() % 3] = ((n(3826) ?: i3809) + (when (i3809 % 3) { 0 -> 4; 1 -> p(3831); else -> return 4 }) * 2) % 97
                t(r3820[0] + r3820[1] * 2 + r3820[2] * 3)
            }
            require(c(3835) || c(3836)) { t(9); 1 }
        }
    } else {
        val o3836 = box(3836)
        o3836.v += (p(3838) + p(3839) * 2) % 97
        o3836.w[f3(V(p(3842)).plus2(6, 7), (if (c(3845)) a3803 else 1), (sn(3850) ?: p(3851))) % 3] += f3(a3803, a3803, p(3855)).toLong()
        t(o3836.v); t(o3836.w[0] + o3836.w[1] + o3836.w[2])
    }
    return 32
}
suspend fun f33(): Int {
    l3856@ for (i3856 in 1..3) {
        val a3859 = run { if (c(3860)) return@run 1; i3856 }
        intArrayOf(4, 5).forEach { i3863 ->
            var b3864 = (when ((n(3867) ?: i3856) % 3) { 0 -> (if (c(3869)) p(3870) else break@l3856); 1 -> g(p(3875), i3856); else -> continue@l3856 })
        }
        var b3881 = g(i3856, a3859)
    }
    l3885@ for (i3885 in intArrayOf(3, 4)) {
        l3889@ for (i3889 in 2 downTo 1) {
            if (c(3897)) {
                val a3898 = g(f3(i3885, p(3902), p(3903)).toLong(), (if (c(3904)) p(3905) else break@l3885)).toInt()
                t(V("${0}-${a3898}".length).plus2(run { if (c(3914)) return@run p(3915); a3898 }, "${i3885}-${3}".length))
                val a3920 = (if (c(3921)) i3889 else p(3923))
            } else {
                val r3924 = IntArray(3)
                r3924[early((if (c(3926)) p(3927) else throw Boom("x3930"))) { x3925 -> f2(x3925, (n(3932) ?: break@l3889)) } % 3] = ((n(3938) ?: continue@l3889) + "${i3889}-${i3885}".length * 2) % 97
                t(r3924[0] + r3924[1] * 2 + r3924[2] * 3)
            }
            l3945@ for (i3945 in intArrayOf(3, 4)) {
                val a3953 = f2(i3945, i3889)
                t(box(3958).put(4, i3945).v)
                var b3961 = box(3962).put(i3945, p(3964)).v
            }
        }
        val a3965 = (9 + i3885 * 2) % 97
        if (c(3969)) {
            intArrayOf(4, 5).forEach { i3970 ->
                val a3971 = n(3972)!!
                val a3973 = f3(g(a3965, i3970), f2(a3965, i3885), early(a3971) { x3981 -> f2(x3981, 3) })
            }
        } else {
            val a3984 = (if (c(3985)) a3965 else a3965)
        }
    }
    t(n(3989)!!)
    l3990@ for (i3990 in 0..(if (c(3991)) p(3992) else throw Boom("x3995")) % 3) {
        var b3996 = listOf((if (c(3998) && i3990 > (sn(4001) ?: return 4)) i3990 else p(4006)), f3(p(4008), i3990, 5)).last()
    }
    return 33
}
suspend fun f34(): Int {
    repeat(2) { i4011 ->
        if (c(4012)) {
            require(c(4013) || c(4014)) { t(9); 1 }
        } else {
            if (c(4014)) {
                val o4015 = box(4015)
                o4015.v += V("${i4011}-${p(4019)}".length).plus2(f3(6, p(4022), i4011), (when (p(4025) % 3) { 0 -> p(4026); 1 -> p(4027); else -> throw Boom("x4030") }))
                o4015.w[(n(4032) ?: return i4011) % 3] += (when (0 % 3) { 0 -> i4011; 1 -> 3; else -> return p(4041) }).toLong()
                t(o4015.v); t(o4015.w[0] + o4015.w[1] + o4015.w[2])
                t((n(4045) ?: (n(4047) ?: return 3)))
            } else {
                check(c(4051) || c(4052)) { t(9); 1 }
            }
        }
        val o4052 = box(4052)
        o4052.v += run { if (c(4053)) return@run "${i4011}-${1}".length; f3(9, i4011, i4011) }
        o4052.w[(n(4062) ?: return p(4063)) % 3] += (try { i4011 } catch (e: Boom) { t(e.message); 9 }).toLong()
        t(o4052.v); t(o4052.w[0] + o4052.w[1] + o4052.w[2])
        l4069@ for (i4069 in 3 downTo 1) {
            intArrayOf(4, 5).forEach { i4073 ->
                val a4074 = chk(c(4075), chk(c(4076), p(4077)) { "m4076" }) { "m4075" }
                val o4078 = box(4078)
                o4078.v += f2(p(4080), i4073)
                o4078.w[g((try { p(4084) } catch (e: Boom) { t(e.message); i4073 }).toLong(), f2(i4011, p(4088))).toInt() % 3] += intArrayOf((a4074 + 0 * 2) % 97, (if (c(4093)) i4011 else break@l4069))[(when (i4069 % 3) { 0 -> p(4100); 1 -> i4011; else -> continue@l4069 }) % 2].toLong()
                t(o4078.v); t(o4078.w[0] + o4078.w[1] + o4078.w[2])
                val o4105 = box(4105)
                o4105.v = listOf(i4011, a4074).last()
                o4105.w[f3(a4074, a4074, a4074) % 3] += (try { run { if (c(4114)) return@run a4074; i4069 } } catch (e: Boom) { t(e.message); n(4118).let { if (it == null) return i4011; it + p(4122) } }).toLong()
                t(o4105.v); t(o4105.w[0] + o4105.w[1] + o4105.w[2])
            }
            if (c(4123)) {
                t((n(4126) ?: i4069))
                val a4128 = f3(p(4130), i4011, p(4132))
                t(chk(c(4134), (when (i4011 % 3) { 0 -> p(4137); 1 -> p(4138); else -> continue@l4069 })) { "m4134" })
            } else {
                check(c(4142) || c(4143)) { t(9); 1 }
            }
            l4143@ for (i4143 in 2 downTo 1) {
                t(g(i4069, i4011))
                val r4151 = IntArray(3)
                r4151[f3(i4143, i4011, p(4155)) % 3] = "${p(4157)}-${0}".length
                t(r4151[0] + r4151[1] * 2 + r4151[2] * 3)
                t(g(8.toLong(), i4069).toInt())
            }
        }
    }
    t(listOf(s(4165), Pair(4, 8).second).last())
    intArrayOf(4, 5).forEach { i4169 ->
        intArrayOf(4, 5).forEach { i4170 ->
            if (c(4171)) {
                val o4172 = box(4172)
                o4172.v += (when (box(4174).put(i4170, p(4176)).v % 3) { 0 -> (n(4178) ?: return 7); 1 -> (i4169 + i4169 * 2) % 97; else -> return i4169 })
                o4172.w[(n(4190) ?: f3(i4169, i4170, p(4194))) % 3] += (i4170 + p(4197) * 2) % 97.toLong()
                t(o4172.v); t(o4172.w[0] + o4172.w[1] + o4172.w[2])
            } else {
                t((if (c(4199)) p(4200) else return i4169))
            }
            t(intArrayOf(p(4206), i4170)[p(4208) % 2])
            val a4209 = Pair((if (c(4211) && p(4212) > (n(4213) ?: throw Boom("x4216"))) 3 else 6), run { if (c(4219)) return@run 3; i4169 }).second
        }
        check(c(4222) || c(4223)) { t(9); 1 }
        l4223@ for (i4223 in 0 until 3) {
            l4232@ for (i4232 in listOf(1, 2)) {
                check(c(4236) || c(4237)) { t(9); 1 }
            }
        }
    }
    repeat(2) { i4237 ->
        l4238@ for (i4238 in 3 downTo 1) {
            require(c(4242) || c(4243))
            l4243@ for (i4243 in intArrayOf(3, 4)) {
                var b4247 = intArrayOf(i4243, i4238)[0 % 2]
            }
        }
    }
    return 34
}
val f35: suspend () -> Int = f35@{
    if (c(4252)) {
        var i4253 = 0
        l4253@ while (i4253++ < 3) {
            var b4254 = listOf((try { 1 } catch (e: Boom) { t(e.message); p(4258) }), (if (c(4259)) i4253 else throw Boom("x4263"))).last()
        }
    } else {
        require(c(4264) || c(4265))
    }
    val a4265 = (if (c(4266)) p(4267) else throw Boom("x4270"))
    val a4271 = f2(a4265, a4265)
    try {
        var b4276 = ((if (c(4278) && a4271 > (n(4280) ?: return@f35 a4271)) a4265 else p(4285)) + n(4287).let { if (it == null) return@f35 p(4288); it + a4265 } * 2) % 97
        l4292@ for (i4292 in 0 until 3) {
            val o4296 = box(4296)
            o4296.v += V(b4276).plus2(i4292, b4276)
            o4296.w[((if (c(4302)) 3 else throw Boom("x4306")) + (if (c(4307)) a4271 else return@f35 i4292) * 2) % 97 % 3] += n(4313).let { if (it == null) break@l4292; it + a4265 }.toLong()
            t(o4296.v); t(o4296.w[0] + o4296.w[1] + o4296.w[2])
            val a4318 = (if (c(4319)) g(b4276, a4271) else return@f35 a4265)
            if (c(4327)) {
                require(c(4328) || c(4329))
            } else {
                var b4329 = g(b4276.toLong(), b4276).toInt()
            }
        }
        if (c(4333)) {
            if (c(4334)) {
                t(early(a4271) { x4336 -> f2(x4336, a4271) })
                t(Pair(V(a4271).plus2(a4265, p(4344)), f2(b4276, run { b4276 = 6; b4276 + 1 })).second)
                check(c(4347) || c(4348)) { t(9); 1 }
            } else {
                check(c(4348) || c(4349))
            }
            check(c(4349) || c(4350))
            l4350@ for (i4350 in intArrayOf(3, 4)) {
                val a4353 = intArrayOf(a4265, a4265)[a4271 % 2]
            }
        } else {
            val r4358 = IntArray(3)
            r4358[Pair(p(4360), p(4361)).second % 3] += "${V(0).plus2(b4276, p(4366))}-${(if (c(4367) && a4271 > (n(4369) ?: throw Boom("x4372"))) p(4373) else a4271)}".length
            t(r4358[0] + r4358[1] * 2 + r4358[2] * 3)
        }
    } catch (e: Boom) { t(e.message) } finally { t("f4275") }
    35
}
suspend fun f36(): Int {
    l4375@ for (i4375 in intArrayOf(3, 4)) {
        l4377@ for (i4377 in 0 until 3) {
            if (c(4384)) {
                val r4385 = IntArray(3)
                r4385[n(4386)!! % 3] += box(4387).put(i4375, p(4389)).v
                t(r4385[0] + r4385[1] * 2 + r4385[2] * 3)
                var b4390 = f3(7, 2, i4377)
            } else {
                var b4395 = (n(4397) ?: p(4398))
            }
            var i4399 = 0
            l4399@ while (i4399++ < 3) {
                require(c(4400) || c(4401))
                t(g((if (c(4403)) i4377 else throw Boom("x4407")), g(6, i4399)))
                val a4411 = (if (c(4412)) intArrayOf(i4375, i4375)[i4399 % 2] else return i4377)
            }
        }
    }
    val o4421 = box(4421)
    o4421.v += s2(s2(6, 9), s(4426))
    o4421.w[listOf(s(4428), f2(p(4430), p(4431))).last() % 3] += g(n(4433)!!, Pair(p(4435), 7).second).toLong()
    t(o4421.v); t(o4421.w[0] + o4421.w[1] + o4421.w[2])
    var b4437 = n(4439).let { if (it == null) return 1; it + 1 }
    l4446@ for (i4446 in 3 downTo 1) {
        t((if (c(4451) && b4437 > (n(4453) ?: return b4437)) 7 else i4446))
        val a4459 = f2(b4437, run { b4437 = f3(b4437, b4437++, i4446); b4437 + 1 })
        l4463@ for (i4463 in 0 until 3) {
            val a4467 = chk(c(4468), n(4470).let { if (it == null) break@l4463; it + b4437 }) { "m4468" }
            t(n(4476)!!)
            t(V(intArrayOf(a4459, a4467)[i4463 % 2]).plus2(f3(p(4484), a4467, p(4486)), listOf(a4467, i4463).last()))
        }
    }
    return 36
}
suspend fun f37(): Int {
    l4490@ for (i4490 in intArrayOf(3, 4)) {
        val a4493 = f2(4, p(4496))
        if (c(4497)) {
            if (c(4498)) {
                val a4499 = (if (c(4500)) "${p(4502)}-${a4493}".length else break@l4490)
            } else {
                val o4508 = box(4508)
                o4508.v += (if (c(4509)) i4490 else break@l4490)
                o4508.w[n(4515).let { if (it == null) break@l4490; it + 9 } % 3] += intArrayOf(p(4521), 3)[p(4523) % 2].toLong()
                t(o4508.v); t(o4508.w[0] + o4508.w[1] + o4508.w[2])
            }
        } else {
            l4524@ for (i4524 in 0..run { if (c(4525)) return@run p(4526); p(4527) } % 3) {
                t(n(4529)!!)
                val o4530 = box(4530)
                o4530.v = (when (8 % 3) { 0 -> p(4533); 1 -> p(4534); else -> throw Boom("x4537") })
                o4530.w[V(g(i4524, a4493)).plus2(early(i4524) { x4542 -> f2(x4542, i4490) }, Pair(i4490, i4524).second) % 3] += (box(4549).put(i4524, i4490).v + (if (c(4552) && 5 > (n(4554) ?: break@l4490)) p(4558) else i4524) * 2) % 97.toLong()
                t(o4530.v); t(o4530.w[0] + o4530.w[1] + o4530.w[2])
                var b4560 = n(4561)!!
            }
        }
        l4562@ for (i4562 in intArrayOf(3, 4)) {
            check(c(4566) || c(4567))
            try {
                val r4568 = IntArray(3)
                r4568["${Pair(i4562, i4562).second}-${n(4574).let { if (it == null) throw Boom("x4577"); it + 4 }}".length % 3] = (n(4580) ?: i4562)
                t(r4568[0] + r4568[1] * 2 + r4568[2] * 3)
            } catch (e: Boom) { t(e.message) } finally { t("f4567") }
            if (c(4582)) {
                var b4583 = f3(V(a4493).plus2(i4562, i4490), f2(p(4590), i4490), listOf(a4493, 2).last())
            } else {
                var b4595 = "${(if (c(4597)) p(4598) else return a4493)}-${V(i4562).plus2(i4562, p(4605))}".length
            }
        }
    }
    val a4606 = f2(n(4609).let { if (it == null) throw Boom("x4613"); it + p(4614) }, (try { 6 } catch (e: Boom) { t(e.message); p(4617) }))
    val r4618 = IntArray(3)
    r4618[V(2).plus2(6, p(4622)) % 3] = s2(p(4624), p(4625))
    t(r4618[0] + r4618[1] * 2 + r4618[2] * 3)
    l4626@ for (i4626 in 2 downTo 1) {
        l4630@ for (i4630 in 0..box(4631).put(p(4632), 3).v % 3) {
            val a4634 = Pair(p(4636), i4630).second
        }
        l4638@ for (i4638 in listOf(1, 2)) {
            var b4644 = V(chk(c(4646), i4638) { "m4646" }).plus2(n(4648)!!, listOf(a4606, i4638).last())
            times(3) { i4652 ->
                val a4653 = f3(p(4655), 4, i4652)
            }
            l4658@ for (i4658 in 3 downTo 1) {
                val a4666 = n(4667)!!
                t((try { listOf(0, 7).last() } catch (e: Boom) { t(e.message); f2(i4658, i4638) }))
            }
        }
    }
    return 37
}
suspend fun f38(): Int {
    var b4676 = s2(7, 4)
    times(3) { i4680 ->
        t(f3(early(i4680) { x4683 -> f2(x4683, 9) }, Pair(8, b4676).second, Pair(i4680, i4680).second))
        repeat(2) { i4692 ->
            var i4693 = 0
            l4693@ while (i4693++ < 3) {
                val a4694 = f3(b4676, b4676++, i4680)
            }
            b4676 = Pair(intArrayOf(p(4700), i4692)[6 % 2], early(b4676) { x4703 -> f2(x4703, p(4705)) }).second
        }
    }
    val a4706 = f2(b4676, run { b4676 = n(4708)!!; b4676 + 1 })
    if (c(4709)) {
        t((try { f3(b4676, b4676++, p(4713)) } catch (e: Boom) { t(e.message); early(b4676) { x4714 -> f2(x4714, 5) } }))
        try {
            check(c(4718) || c(4719))
            l4719@ for (i4719 in 0 until 2) {
                val a4723 = f3(b4676, b4676++, (n(4726) ?: return p(4728)))
                t(listOf(a4706, b4676).last())
            }
        } catch (e: Boom) { t(e.message) }
        var i4734 = 0
        l4734@ while (i4734++ < 2) {
            intArrayOf(4, 5).forEach { i4735 ->
                b4676 += (n(4738) ?: f2(i4734, i4735))
                t(box(4743).put((when (5 % 3) { 0 -> 9; 1 -> b4676; else -> continue@l4734 }), box(4751).put(i4735, b4676).v).v)
            }
            t(s(4755))
            l4756@ for (i4756 in 2 downTo 1) {
                val a4758 = g((if (c(4760)) a4706 else break@l4734).toLong(), g(b4676, s(4765))).toInt()
                val o4767 = box(4767)
                o4767.v += intArrayOf(s(4769), Pair(a4758, i4734).second)[(if (c(4773)) 5 else a4758) % 2]
                o4767.w[f3(f3(b4676, b4676++, i4756), "${i4734}-${9}".length, (8 + i4756 * 2) % 97) % 3] += (sn(4787) ?: throw Boom("x4790")).toLong()
                t(o4767.v); t(o4767.w[0] + o4767.w[1] + o4767.w[2])
                require(c(4792) || c(4793))
            }
        }
    } else {
        if (c(4793)) {
            l4794@ for (i4794 in 1..2) {
                b4676 += s2((try { b4676 } catch (e: Boom) { t(e.message); b4676 }), box(4803).sput(b4676).v)
                val a4805 = (if (c(4806) && s2(b4676, i4794) > (n(4810) ?: return p(4812))) V(b4676).plus2(a4706, a4706) else (if (c(4820)) p(4821) else break@l4794))
                val a4825 = g(b4676, s(4826))
            }
            var i4828 = 0
            l4828@ while (i4828++ < 3) {
                val a4829 = s2((b4676 + i4828 * 2) % 97, box(4834).put(b4676, i4828).v)
            }
        } else {
            if (c(4837)) {
                t(n(4840).let { if (it == null) return 1; it + b4676 })
                val r4846 = IntArray(3)
                r4846[listOf(6, a4706).last() % 3] += (when (p(4851) % 3) { 0 -> 1; 1 -> a4706; else -> throw Boom("x4856") })
                t(r4846[0] + r4846[1] * 2 + r4846[2] * 3)
                var b4857 = run { if (c(4858)) return@run n(4860).let { if (it == null) throw Boom("x4864"); it + p(4865) }; early(a4706) { x4866 -> f2(x4866, b4676) } }
            } else {
                val o4869 = box(4869)
                o4869.v = f3(chk(c(4871), 2) { "m4871" }, box(4873).sput(a4706).v, early(p(4876)) { x4875 -> f2(x4875, p(4877)) })
                o4869.w[(when (f3(b4676, b4676++, a4706) % 3) { 0 -> listOf(a4706, 6).last(); 1 -> sn(4886).let { if (it == null) return 7; it + b4676 }; else -> throw Boom("x4893") }) % 3] += (if (c(4895)) a4706 else return a4706).toLong()
                t(o4869.v); t(o4869.w[0] + o4869.w[1] + o4869.w[2])
            }
        }
    }
    return 38
}
val f39: suspend () -> Int = f39@{
    if (c(4900)) {
        l4901@ for (i4901 in listOf(1, 2)) {
            var b4905 = (try { i4901 } catch (e: Boom) { t(e.message); p(4908) })
            l4909@ for (i4909 in 0..(if (c(4910) && 8 > (n(4912) ?: continue@l4901)) b4905 else i4901) % 3) {
                val a4918 = Pair(n(4920)!!, (try { i4909 } catch (e: Boom) { t(e.message); 4 })).second
            }
        }
        val r4924 = IntArray(3)
        r4924[(when (s(4926) % 3) { 0 -> n(4927)!!; 1 -> g(p(4929), s(4928)); else -> throw Boom("x4932") }) % 3] = chk(c(4934), 5) { "m4934" }
        t(r4924[0] + r4924[1] * 2 + r4924[2] * 3)
    } else {
        repeat(2) { i4936 ->
            if (c(4937)) {
                var b4938 = chk(c(4939), intArrayOf(p(4941), 8)[i4936 % 2]) { "m4939" }
                t(chk(c(4945), 7) { "m4945" })
                val r4947 = IntArray(3)
                r4947[f2(n(4949)!!, (7 + b4938 * 2) % 97) % 3] = g(4.toLong(), i4936).toInt()
                t(r4947[0] + r4947[1] * 2 + r4947[2] * 3)
            } else {
                var b4956 = (when (i4936 % 3) { 0 -> i4936; 1 -> 8; else -> return@f39 p(4961) })
            }
        }
    }
    if (c(4964)) {
        try {
            times(2) { i4966 ->
                val a4967 = (n(4969) ?: return@f39 i4966)
                val a4974 = V(0).plus2(a4967, i4966)
                val o4979 = box(4979)
                o4979.v += early(7) { x4980 -> f2(x4980, a4974) }
                o4979.w[box(4983).put(a4974, p(4985)).v % 3] += chk(c(4986), 8) { "m4986" }.toLong()
                t(o4979.v); t(o4979.w[0] + o4979.w[1] + o4979.w[2])
            }
            val a4988 = s(4989)
            val o4990 = box(4990)
            o4990.v += (n(4992) ?: (p(4995) + a4988 * 2) % 97)
            o4990.w[intArrayOf("${a4988}-${a4988}".length, (try { a4988 } catch (e: Boom) { t(e.message); 0 }))[intArrayOf(a4988, a4988)[p(5007) % 2] % 2] % 3] += run { if (c(5008)) return@run (if (c(5009)) p(5010) else p(5011)); f2(p(5013), 4) }.toLong()
            t(o4990.v); t(o4990.w[0] + o4990.w[1] + o4990.w[2])
        } catch (e: Boom) { t(e.message) } finally { t("f4965") }
        val o5015 = box(5015)
        o5015.v += f3(6, 7, 8)
        o5015.w[intArrayOf(V(5).plus2(1, p(5024)), Pair(9, 5).second)[(if (c(5028)) 3 else throw Boom("x5032")) % 2] % 3] += box(5033).put(p(5034), p(5035)).v.toLong()
        t(o5015.v); t(o5015.w[0] + o5015.w[1] + o5015.w[2])
    } else {
        if (c(5036)) {
            if (c(5037)) {
                t(g(g(4, 6), (try { 3 } catch (e: Boom) { t(e.message); 6 })))
                val a5046 = f2(2, 2)
                var b5050 = early(Pair(a5046, p(5054)).second) { x5051 -> f2(x5051, n(5055)!!) }
            } else {
                var b5056 = (p(5058) + p(5059) * 2) % 97
            }
            times(2) { i5060 ->
                t(listOf(run { if (c(5063)) return@run 0; 4 }, chk(c(5066), p(5067)) { "m5066" }).last())
                val o5068 = box(5068)
                o5068.v = (n(5070) ?: return@f39 p(5071))
                o5068.w[g(i5060, 2) % 3] += box(5077).put((n(5079) ?: p(5080)), (n(5082) ?: i5060)).v.toLong()
                t(o5068.v); t(o5068.w[0] + o5068.w[1] + o5068.w[2])
            }
            times(2) { i5084 ->
                var b5085 = s2(run { if (c(5087)) return@run i5084; 4 }, V(p(5091)).plus2(8, 8))
                b5085 = (p(5096) + p(5097) * 2) % 97
                t(f2(i5084, 6))
            }
        } else {
            try {
                t(g((9 + p(5107) * 2) % 97, (n(5109) ?: throw Boom("x5113"))))
            } catch (e: Boom) { t(e.message) }
        }
    }
    var b5114 = (6 + p(5117) * 2) % 97
    val a5118 = g(p(5120), s(5119))
    39
}
suspend fun f40(): Int {
    l5121@ for (i5121 in 1..3) {
        t((sn(5131) ?: return i5121))
        l5136@ for (i5136 in intArrayOf(3, 4)) {
            var b5139 = f3(p(5141), i5121, i5121)
        }
        l5144@ for (i5144 in 3 downTo 1) {
            var b5151 = early(n(5154).let { if (it == null) return i5121; it + i5121 }) { x5152 -> f2(x5152, (try { p(5160) } catch (e: Boom) { t(e.message); p(5161) })) }
            l5162@ for (i5162 in 1..2) {
                check(c(5166) || c(5167))
            }
            val r5167 = IntArray(3)
            r5167[intArrayOf(b5151, p(5170))[8 % 2] % 3] = (n(5173) ?: return b5151)
            t(r5167[0] + r5167[1] * 2 + r5167[2] * 3)
        }
    }
    if (c(5177)) {
        l5178@ for (i5178 in listOf(1, 2)) {
            if (c(5181)) {
                var b5182 = g(box(5184).put(i5178, 8).v, f3(p(5188), i5178, p(5190)))
                t(Pair(b5182, 1).second)
            } else {
                val r5195 = IntArray(3)
                r5195[(try { i5178 } catch (e: Boom) { t(e.message); i5178 }) % 3] += intArrayOf((when (i5178 % 3) { 0 -> 9; 1 -> i5178; else -> break@l5178 }), box(5207).sput(p(5208)).v)[(when (p(5210) % 3) { 0 -> 8; 1 -> 4; else -> continue@l5178 }) % 2]
                t(r5195[0] + r5195[1] * 2 + r5195[2] * 3)
            }
            var b5216 = listOf(early(p(5219)) { x5218 -> f2(x5218, i5178) }, s2(i5178, p(5223))).last()
        }
    } else {
        t("${8}-${p(5227)}".length)
    }
    intArrayOf(4, 5).forEach { i5228 ->
        var b5229 = (n(5231) ?: g(9, i5228))
        val o5235 = box(5235)
        o5235.v += (if (c(5236)) p(5237) else i5228)
        o5235.w[f2(b5229, run { b5229 = p(5240); b5229 + 1 }) % 3] += chk(c(5241), f2(b5229, run { b5229 = i5228; b5229 + 1 })) { "m5241" }.toLong()
        t(o5235.v); t(o5235.w[0] + o5235.w[1] + o5235.w[2])
    }
    var b5244 = "${0}-${p(5247)}".length
    return 40
}
suspend fun f41(): Int {
    if (c(5248)) {
        l5249@ for (i5249 in listOf(1, 2)) {
            var b5254 = (when (p(5256) % 3) { 0 -> i5249; 1 -> i5249; else -> continue@l5249 })
            try {
                val o5263 = box(5263)
                o5263.v = (n(5265) ?: return p(5266))
                o5263.w[(if (c(5269)) p(5270) else throw Boom("x5273")) % 3] += (n(5275) ?: throw Boom("x5278")).toLong()
                t(o5263.v); t(o5263.w[0] + o5263.w[1] + o5263.w[2])
            } catch (e: Boom) { t(e.message) }
            intArrayOf(4, 5).forEach { i5280 ->
                t((if (c(5282)) run { if (c(5283)) return@run b5254; i5280 } else continue@l5249))
                val o5290 = box(5290)
                o5290.v = box(5291).put(i5280, b5254).v
                o5290.w["${i5280}-${p(5296)}".length % 3] += early(7) { x5297 -> f2(x5297, i5280) }.toLong()
                t(o5290.v); t(o5290.w[0] + o5290.w[1] + o5290.w[2])
            }
        }
        val a5300 = n(5302).let { if (it == null) return p(5303); it + p(5307) }
    } else {
        l5308@ for (i5308 in 0..box(5309).put(p(5310), p(5311)).v % 3) {
            val o5312 = box(5312)
            o5312.v = run { if (c(5313)) return@run (n(5315) ?: i5308); intArrayOf(p(5318), 2)[0 % 2] }
            o5312.w[n(5321)!! % 3] += g(p(5323).toLong(), i5308).toInt().toLong()
            t(o5312.v); t(o5312.w[0] + o5312.w[1] + o5312.w[2])
            if (c(5325)) {
                t(f3(chk(c(5328), i5308) { "m5328" }, f3(4, 5, i5308), g(i5308.toLong(), i5308).toInt()))
                val r5337 = IntArray(3)
                r5337[(i5308 + p(5340) * 2) % 97 % 3] = run { if (c(5341)) return@run p(5342); p(5343) }
                t(r5337[0] + r5337[1] * 2 + r5337[2] * 3)
            } else {
                val a5344 = g(i5308, 1)
            }
        }
    }
    val o5348 = box(5348)
    o5348.v += intArrayOf((2 + 1 * 2) % 97, g(3, p(5355)))["${p(5357)}-${0}".length % 2]
    o5348.w["${4}-${0}".length % 3] += (when (2 % 3) { 0 -> 7; 1 -> 8; else -> return p(5366) }).toLong()
    t(o5348.v); t(o5348.w[0] + o5348.w[1] + o5348.w[2])
    var b5369 = intArrayOf(listOf(p(5372), p(5373)).last(), f3(p(5375), p(5376), p(5377)))[(if (c(5378) && 8 > (n(5380) ?: throw Boom("x5383"))) 7 else p(5385)) % 2]
    l5386@ for (i5386 in 3 downTo 1) {
        t(intArrayOf(b5369, p(5397))[8 % 2])
        var b5399 = f2(6, i5386)
        val a5403 = f2(b5399, run { b5399 = (when (b5369 % 3) { 0 -> 8; 1 -> 5; else -> throw Boom("x5411") }); b5399 + 1 })
    }
    pause()
    return 41
}
suspend fun f42(): Int {
    l5412@ for (i5412 in listOf(1, 2)) {
        l5416@ for (i5416 in 0 until 3) {
            t(early(8) { x5421 -> f2(x5421, 7) })
            l5424@ for (i5424 in listOf(1, 2)) {
                t(box(5429).put(early(i5424) { x5430 -> f2(x5430, p(5432)) }, g(8.toLong(), i5412).toInt()).v)
                val a5436 = (n(5438) ?: break@l5424)
                val a5442 = (n(5444) ?: run { if (c(5445)) return@run i5412; i5412 })
            }
        }
        if (c(5448)) {
            if (c(5449)) {
                t((if (c(5451)) early(p(5453)) { x5452 -> f2(x5452, i5412) } else n(5455)!!))
                check(c(5456) || c(5457))
                t(n(5459).let { if (it == null) return 0; it + 1 })
            } else {
                check(c(5465) || c(5466))
            }
            l5466@ for (i5466 in 3 downTo 1) {
                var b5470 = n(5471)!!
                val r5472 = IntArray(3)
                r5472[(if (c(5473) && b5470 > (n(5475) ?: continue@l5412)) i5412 else 7) % 3] = (try { n(5482)!! } catch (e: Boom) { t(e.message); intArrayOf(i5412, b5470)[i5466 % 2] })
                t(r5472[0] + r5472[1] * 2 + r5472[2] * 3)
                t(g(chk(c(5489), p(5490)) { "m5489" }, (when (p(5492) % 3) { 0 -> p(5493); 1 -> b5470; else -> continue@l5466 })))
            }
        } else {
            if (c(5498)) {
                val o5499 = box(5499)
                o5499.v += (if (c(5500)) n(5502).let { if (it == null) continue@l5412; it + 3 } else (if (c(5507)) i5412 else 2))
                o5499.w[intArrayOf(0, i5412)[0 % 2] % 3] += Pair((if (c(5515)) p(5516) else p(5517)), (when (7 % 3) { 0 -> i5412; 1 -> p(5521); else -> break@l5412 })).second.toLong()
                t(o5499.v); t(o5499.w[0] + o5499.w[1] + o5499.w[2])
                var b5525 = (when (n(5527)!! % 3) { 0 -> intArrayOf(p(5529), i5412)[7 % 2]; 1 -> (n(5533) ?: p(5534)); else -> continue@l5412 })
            } else {
                var b5539 = n(5541).let { if (it == null) break@l5412; it + i5412 }
            }
        }
        t(Pair(V(i5412).plus2(6, p(5552)), n(5554).let { if (it == null) break@l5412; it + i5412 }).second)
    }
    repeat(3) { i5559 ->
        var b5560 = box(5561).put(p(5562), i5559).v
    }
    val a5564 = s2(1, 7)
    if (c(5568)) {
        val o5569 = box(5569)
        o5569.v += g(p(5571).toLong(), 4).toInt()
        o5569.w[(n(5574) ?: return p(5577)) % 3] += n(5580).let { if (it == null) throw Boom("x5584"); it + a5564 }.toLong()
        t(o5569.v); t(o5569.w[0] + o5569.w[1] + o5569.w[2])
    } else {
        l5587@ for (i5587 in 0..early(a5564) { x5588 -> f2(x5588, a5564) } % 3) {
            l5591@ for (i5591 in 3 downTo 1) {
                val a5595 = (9 + 1 * 2) % 97
                var b5599 = (if (c(5600)) 7 else i5591)
            }
            t(n(5605).let { if (it == null) continue@l5587; it + 9 })
        }
    }
    return 42
}
val f43: suspend () -> Int = f43@{
    l5611@ for (i5611 in intArrayOf(3, 4)) {
        var b5616 = box(5617).put(1, p(5619)).v
    }
    t((if (c(5621)) p(5622) else return@f43 p(5623)))
    t(n(5627)!!)
    val a5628 = g(g(p(5631), 0).toLong(), n(5633)!!).toInt()
    43
}
suspend fun f44(): Int {
    val o5634 = box(5634)
    o5634.v += s2((n(5637) ?: return p(5640)), g(0, s(5642)))
    o5634.w[f3(2, 8, 7) % 3] += (n(5649) ?: V(0).plus2(p(5653), 4)).toLong()
    t(o5634.v); t(o5634.w[0] + o5634.w[1] + o5634.w[2])
    check(c(5655) || c(5656)) { t(9); 1 }
    val a5656 = (n(5658) ?: "${p(5661)}-${2}".length)
    if (c(5663)) {
        val r5664 = IntArray(3)
        r5664[V(s2(p(5667), a5656)).plus2((p(5670) + p(5671) * 2) % 97, run { if (c(5672)) return@run p(5673); a5656 }) % 3] = box(5675).put(a5656, a5656).v
        t(r5664[0] + r5664[1] * 2 + r5664[2] * 3)
        val o5678 = box(5678)
        o5678.v += Pair(a5656, p(5681)).second
        o5678.w[n(5682)!! % 3] += (sn(5685) ?: p(5686)).toLong()
        t(o5678.v); t(o5678.w[0] + o5678.w[1] + o5678.w[2])
        try {
            val r5688 = IntArray(3)
            r5688[f2((n(5691) ?: 5), "${4}-${1}".length) % 3] = f2(p(5698), 4)
            t(r5688[0] + r5688[1] * 2 + r5688[2] * 3)
            if (c(5700)) {
                t((try { 9 } catch (e: Boom) { t(e.message); p(5704) }))
            } else {
                val o5705 = box(5705)
                o5705.v = (if (c(5706)) 2 else p(5708))
                o5705.w[(if (c(5709)) box(5710).sput(8).v else g(p(5713), s(5712))) % 3] += box(5714).sput(intArrayOf(7, a5656)[a5656 % 2]).v.toLong()
                t(o5705.v); t(o5705.w[0] + o5705.w[1] + o5705.w[2])
            }
            val r5719 = IntArray(3)
            r5719[(n(5721) ?: return 6) % 3] += (if (c(5727) && Pair(2, 6).second > (n(5731) ?: return a5656)) n(5737)!! else Pair(p(5739), a5656).second)
            t(r5719[0] + r5719[1] * 2 + r5719[2] * 3)
        } catch (e: Boom) { t(e.message) } finally { t("f5687") }
    } else {
        intArrayOf(4, 5).forEach { i5741 ->
            check(c(5742) || c(5743))
            var b5743 = (try { 0 } catch (e: Boom) { t(e.message); i5741 })
            l5747@ for (i5747 in 3 downTo 1) {
                b5743 += s(5752)
                var b5753 = f2(box(5755).sput(b5743).v, intArrayOf(i5747, i5741)[a5656 % 2])
            }
        }
    }
    return 44
}
suspend fun f45(): Int {
    var b5761 = f3(p(5763), p(5764), p(5765))
    repeat(3) { i5766 ->
        require(c(5767) || c(5768))
        t((if (c(5769)) 4 else p(5771)))
        val r5772 = IntArray(3)
        r5772[f2(f3(b5761, b5761++, p(5775)), s2(b5761, b5761)) % 3] = intArrayOf(s2(1, p(5782)), g(i5766, i5766))[f2(i5766, i5766) % 2]
        t(r5772[0] + r5772[1] * 2 + r5772[2] * 3)
    }
    val a5789 = f3(b5761, b5761++, 5)
    var b5792 = sn(5795).let { if (it == null) return a5789; it + b5761 }
    return 45
}
suspend fun f46(): Int {
    val a5801 = g(s2(3, 8), (n(5807) ?: return 1))
    t(n(5813)!!)
    l5814@ for (i5814 in 0 until 2) {
        val a5819 = (when (p(5821) % 3) { 0 -> i5814; 1 -> p(5823); else -> break@l5814 })
        val r5827 = IntArray(3)
        r5827[f2(Pair(i5814, p(5831)).second, (if (c(5832)) p(5833) else a5801)) % 3] += (g(i5814, a5801) + (n(5840) ?: return a5801) * 2) % 97
        t(r5827[0] + r5827[1] * 2 + r5827[2] * 3)
        l5844@ for (i5844 in 0..(n(5846) ?: a5819) % 3) {
            l5848@ for (i5848 in 1..3) {
                val o5852 = box(5852)
                o5852.v += (g(i5814, 3) + (n(5858) ?: return i5814) * 2) % 97
                o5852.w[(n(5863) ?: break@l5844) % 3] += (n(5868) ?: break@l5814).toLong()
                t(o5852.v); t(o5852.w[0] + o5852.w[1] + o5852.w[2])
                val o5872 = box(5872)
                o5872.v += chk(c(5873), i5848) { "m5873" }
                o5872.w[early(g(p(5877), p(5878))) { x5875 -> f2(x5875, "${1}-${a5819}".length) } % 3] += "${i5814}-${i5844}".length.toLong()
                t(o5872.v); t(o5872.w[0] + o5872.w[1] + o5872.w[2])
                val a5885 = run { if (c(5886)) return@run listOf(p(5888), 5).last(); chk(c(5890), i5814) { "m5890" } }
            }
            try {
                val a5893 = early(3) { x5894 -> f2(x5894, i5814) }
                val a5897 = early(box(5899).put(a5819, a5819).v) { x5898 -> f2(x5898, (if (c(5902)) i5814 else return i5814)) }
                var b5907 = f3(a5893, a5819, p(5911))
            } catch (e: Boom) { t(e.message) }
        }
    }
    try {
        l5913@ for (i5913 in 2 downTo 1) {
            l5917@ for (i5917 in 1..2) {
                val a5919 = early(i5917) { x5920 -> f2(x5920, i5917) }
            }
            require(c(5923) || c(5924)) { t(9); 1 }
        }
        t(run { if (c(5925)) return@run early(p(5927)) { x5926 -> f2(x5926, p(5928)) }; chk(c(5929), 1) { "m5929" } })
        l5931@ for (i5931 in 1..2) {
            l5935@ for (i5935 in 1..3) {
                val r5940 = IntArray(3)
                r5940[(if (c(5941)) (if (c(5942)) a5801 else 2) else (if (c(5945)) i5931 else a5801)) % 3] = early(f3(i5931, i5931, 7)) { x5948 -> f2(x5948, intArrayOf(a5801, 8)[i5931 % 2]) }
                t(r5940[0] + r5940[1] * 2 + r5940[2] * 3)
                t((if (c(5958)) 7 else throw Boom("x5962")))
                var b5963 = chk(c(5964), p(5965)) { "m5964" }
            }
            l5966@ for (i5966 in listOf(1, 2)) {
                val o5970 = box(5970)
                o5970.v += (f3(9, p(5974), 0) + box(5976).put(p(5977), 0).v * 2) % 97
                o5970.w[intArrayOf(i5966, p(5981))[a5801 % 2] % 3] += g((n(5985) ?: break@l5966), (if (c(5989)) i5931 else i5931)).toLong()
                t(o5970.v); t(o5970.w[0] + o5970.w[1] + o5970.w[2])
                val o5992 = box(5992)
                o5992.v += (box(5994).put(4, 2).v + early(p(5998)) { x5997 -> f2(x5997, 8) } * 2) % 97
                o5992.w[f2(i5966, p(6002)) % 3] += (n(6004) ?: return 8).toLong()
                t(o5992.v); t(o5992.w[0] + o5992.w[1] + o5992.w[2])
                val a6008 = f3(a5801, i5966, i5931)
            }
        }
    } catch (e: Boom) { t(e.message) }
    return 46
}
val f47: suspend () -> Int = f47@{
    t((if (c(6014)) (when (p(6016) % 3) { 0 -> p(6017); 1 -> p(6018); else -> return@f47 1 }) else throw Boom("x6024")))
    val r6026 = IntArray(3)
    r6026[(if (c(6027)) g(8.toLong(), p(6030)).toInt() else return@f47 p(6032)) % 3] += g(p(6036), 9)
    t(r6026[0] + r6026[1] * 2 + r6026[2] * 3)
    try {
        val o6039 = box(6039)
        o6039.v = Pair(f2(p(6042), 2), n(6045).let { if (it == null) throw Boom("x6048"); it + p(6049) }).second
        o6039.w[(if (c(6050)) 1 else p(6052)) % 3] += f3(f2(p(6055), p(6056)), run { if (c(6057)) return@run p(6058); p(6059) }, chk(c(6060), 4) { "m6060" }).toLong()
        t(o6039.v); t(o6039.w[0] + o6039.w[1] + o6039.w[2])
        t(early(V(p(6065)).plus2(p(6066), p(6067))) { x6063 -> f2(x6063, (n(6069) ?: p(6070))) })
    } catch (e: Boom) { t(e.message) }
    try {
        try {
            t(early(0) { x6074 -> f2(x6074, 7) })
            intArrayOf(4, 5).forEach { i6077 ->
                val o6078 = box(6078)
                o6078.v += Pair(p(6080), 0).second
                o6078.w[listOf((when (8 % 3) { 0 -> p(6085); 1 -> p(6086); else -> return@f47 5 }), (when (i6077 % 3) { 0 -> p(6092); 1 -> p(6093); else -> return@f47 p(6094) })).last() % 3] += (try { i6077 } catch (e: Boom) { t(e.message); i6077 }).toLong()
                t(o6078.v); t(o6078.w[0] + o6078.w[1] + o6078.w[2])
            }
        } catch (e: Boom) { t(e.message) } finally { t("f6072") }
        val o6100 = box(6100)
        o6100.v += (n(6102) ?: (when (4 % 3) { 0 -> 8; 1 -> p(6106); else -> throw Boom("x6109") }))
        o6100.w[(n(6111) ?: throw Boom("x6114")) % 3] += g((if (c(6116)) p(6117) else throw Boom("x6120")).toLong(), (try { p(6122) } catch (e: Boom) { t(e.message); 9 })).toInt().toLong()
        t(o6100.v); t(o6100.w[0] + o6100.w[1] + o6100.w[2])
    } catch (e: Boom) { t(e.message) } finally { t("f6071") }
    47
}
suspend fun f48(): Int {
    if (c(6124)) {
        l6125@ for (i6125 in 0..(when (p(6127) % 3) { 0 -> p(6128); 1 -> p(6129); else -> return p(6131) }) % 3) {
            l6133@ for (i6133 in 1..2) {
                val r6142 = IntArray(3)
                r6142[(when (i6125 % 3) { 0 -> i6133; 1 -> 1; else -> return p(6148) }) % 3] = Pair(6, i6133).second
                t(r6142[0] + r6142[1] * 2 + r6142[2] * 3)
                val a6153 = f2(i6133, i6133)
            }
            try {
                var b6158 = (if (c(6159)) g(p(6161), i6125) else n(6163)!!)
            } catch (e: Boom) { t(e.message) } finally { t("f6157") }
        }
    } else {
        val r6164 = IntArray(3)
        r6164[f3((n(6167) ?: return p(6169)), s2(0, 3), f3(5, 3, p(6178))) % 3] = s2(p(6180), 1)
        t(r6164[0] + r6164[1] * 2 + r6164[2] * 3)
    }
    require(c(6182) || c(6183)) { t(9); 1 }
    var b6183 = box(6184).sput(0).v
    val a6186 = (if (c(6187)) s2(p(6189), b6183) else f2(b6183, b6183))
    return 48
}
suspend fun f49(): Int {
    val o6194 = box(6194)
    o6194.v = "${intArrayOf(p(6197), p(6198))[3 % 2]}-${s2(p(6201), 4)}".length
    o6194.w[early(s(6204)) { x6203 -> f2(x6203, s2(9, p(6207))) } % 3] += V(g(0, p(6211))).plus2(box(6212).sput(7).v, f3(p(6215), p(6216), 8)).toLong()
    t(o6194.v); t(o6194.w[0] + o6194.w[1] + o6194.w[2])
    require(c(6218) || c(6219))
    l6219@ for (i6219 in 3 downTo 1) {
        val a6224 = g(chk(c(6226), 8) { "m6226" }, s(6225))
        val a6228 = f3((if (c(6230) && 8 > (sn(6233) ?: throw Boom("x6236"))) a6224 else a6224), s(6239), early(a6224) { x6240 -> f2(x6240, i6219) })
        t(listOf((if (c(6245) && a6228 > (n(6247) ?: return i6219)) a6228 else 4), (if (c(6254)) p(6255) else continue@l6219)).last())
    }
    val r6259 = IntArray(3)
    r6259[early(4) { x6260 -> f2(x6260, 0) } % 3] += "${8}-${9}".length
    t(r6259[0] + r6259[1] * 2 + r6259[2] * 3)
    return 49
}
suspend fun f50(): Int {
    require(c(6266) || c(6267)) { t(9); 1 }
    val a6267 = listOf((sn(6271) ?: 9), V(p(6274)).plus2(7, 3)).last()
    l6277@ for (i6277 in 0..listOf(a6267, 5).last() % 3) {
        val a6281 = (if (c(6282)) listOf(i6277, p(6285)).last() else continue@l6277)
        l6290@ for (i6290 in 3 downTo 1) {
            val o6295 = box(6295)
            o6295.v += (n(6297) ?: return 7)
            o6295.w[(if (c(6302)) a6267 else i6290) % 3] += (6 + 9 * 2) % 97.toLong()
            t(o6295.v); t(o6295.w[0] + o6295.w[1] + o6295.w[2])
            val r6308 = IntArray(3)
            r6308[box(6309).put(p(6310), 7).v % 3] = (if (c(6312) && a6267 > (n(6314) ?: break@l6290)) i6290 else i6277)
            t(r6308[0] + r6308[1] * 2 + r6308[2] * 3)
        }
        l6320@ for (i6320 in 1..3) {
            try {
                t((if (c(6326)) box(6327).put(a6267, 6).v else return a6267))
            } catch (e: Boom) { t(e.message) } finally { t("f6324") }
            val a6334 = (if (c(6335)) p(6336) else i6277)
        }
    }
    try {
        if (c(6339)) {
            t(V(n(6342)!!).plus2(chk(c(6343), p(6344)) { "m6343" }, g(p(6346).toLong(), p(6347)).toInt()))
            repeat(2) { i6348 ->
                val o6349 = box(6349)
                o6349.v = (if (c(6350)) chk(c(6351), 6) { "m6351" } else return 0)
                o6349.w[chk(c(6357), 0) { "m6357" } % 3] += f2(Pair(7, p(6362)).second, (if (c(6363) && 2 > (n(6365) ?: return p(6367))) a6267 else i6348)).toLong()
                t(o6349.v); t(o6349.w[0] + o6349.w[1] + o6349.w[2])
                var b6371 = V(p(6373)).plus2(i6348, i6348)
            }
            check(c(6376) || c(6377))
        } else {
            try {
                val a6378 = (sn(6381) ?: return 2)
                require(c(6385) || c(6386))
            } catch (e: Boom) { t(e.message) } finally { t("f6377") }
        }
        var b6386 = (sn(6389) ?: a6267)
        require(c(6391) || c(6392)) { t(9); 1 }
    } catch (e: Boom) { t(e.message) }
    return 50
}
val f51: suspend () -> Int = f51@{
    val a6392 = f3(p(6394), p(6395), p(6396))
    check(c(6397) || c(6398))
    if (c(6398)) {
        repeat(3) { i6399 ->
            var b6400 = (if (c(6401)) 7 else 7)
        }
    } else {
        if (c(6404)) {
            val a6405 = intArrayOf((if (c(6407)) p(6408) else return@f51 p(6410)), V(p(6413)).plus2(5, p(6415)))[(if (c(6416)) a6392 else p(6418)) % 2]
            var b6419 = (try { p(6421) } catch (e: Boom) { t(e.message); a6405 })
        } else {
            val a6423 = (sn(6426) ?: return@f51 3)
        }
    }
    var b6431 = s2(a6392, a6392)
    51
}
suspend fun f52(): Int {
    if (c(6435)) {
        t(n(6437)!!)
    } else {
        require(c(6438) || c(6439)) { t(9); 1 }
    }
    val o6439 = box(6439)
    o6439.v += run { if (c(6440)) return@run p(6441); 9 }
    o6439.w[s2(2, p(6445)) % 3] += chk(c(6446), f2(p(6448), 3)) { "m6446" }.toLong()
    t(o6439.v); t(o6439.w[0] + o6439.w[1] + o6439.w[2])
    var b6450 = s(6451)
    val o6452 = box(6452)
    o6452.v += f2(chk(c(6454), b6450) { "m6454" }, (if (c(6456)) p(6457) else throw Boom("x6460")))
    o6452.w[s2(g(5.toLong(), b6450).toInt(), (sn(6467) ?: throw Boom("x6470"))) % 3] += (n(6472) ?: g(p(6475).toLong(), b6450).toInt()).toLong()
    t(o6452.v); t(o6452.w[0] + o6452.w[1] + o6452.w[2])
    return 52
}
suspend fun f53(): Int {
    val o6477 = box(6477)
    o6477.v += (n(6479) ?: return 7)
    o6477.w[Pair(p(6484), 9).second % 3] += Pair(p(6487), p(6488)).second.toLong()
    t(o6477.v); t(o6477.w[0] + o6477.w[1] + o6477.w[2])
    l6489@ for (i6489 in 0..n(6491).let { if (it == null) return p(6493); it + 9 } % 3) {
        try {
            times(2) { i6497 ->
                val o6498 = box(6498)
                o6498.v = (if (c(6499)) g(i6489, 6) else chk(c(6503), i6489) { "m6503" })
                o6498.w[V(V(i6497).plus2(8, i6489)).plus2(n(6511).let { if (it == null) return p(6512); it + p(6515) }, (n(6517) ?: throw Boom("x6520"))) % 3] += (if (c(6521)) p(6522) else i6489).toLong()
                t(o6498.v); t(o6498.w[0] + o6498.w[1] + o6498.w[2])
                val r6524 = IntArray(3)
                r6524[f3(i6489, p(6527), i6489) % 3] += n(6529)!!
                t(r6524[0] + r6524[1] * 2 + r6524[2] * 3)
            }
            intArrayOf(4, 5).forEach { i6530 ->
                require(c(6531) || c(6532)) { t(9); 1 }
                val o6532 = box(6532)
                o6532.v += (if (c(6533)) p(6534) else throw Boom("x6537"))
                o6532.w[intArrayOf(4, 1)[8 % 2] % 3] += box(6542).put(V(i6489).plus2(i6530, i6489), box(6547).put(5, i6489).v).v.toLong()
                t(o6532.v); t(o6532.w[0] + o6532.w[1] + o6532.w[2])
            }
        } catch (e: Boom) { t(e.message) }
    }
    intArrayOf(4, 5).forEach { i6550 ->
        var b6551 = (if (c(6552)) 8 else return p(6554))
    }
    l6557@ for (i6557 in 3 downTo 1) {
        require(c(6563) || c(6564)) { t(9); 1 }
    }
    pause()
    return 53
}
suspend fun f54(): Int {
    check(c(6564) || c(6565))
    require(c(6565) || c(6566)) { t(9); 1 }
    val a6566 = f2(0, 4)
    val a6570 = (if (c(6571)) a6566 else throw Boom("x6575"))
    return 54
}
val f55: suspend () -> Int = f55@{
    var b6576 = n(6577)!!
    val a6578 = s2((if (c(6580)) b6576 else 9), "${b6576}-${p(6585)}".length)
    try {
        l6587@ for (i6587 in intArrayOf(3, 4)) {
            val r6591 = IntArray(3)
            r6591[(n(6593) ?: return@f55 4) % 3] += s(6598)
            t(r6591[0] + r6591[1] * 2 + r6591[2] * 3)
        }
        l6599@ for (i6599 in 3 downTo 1) {
            check(c(6609) || c(6610))
        }
        val a6610 = Pair(b6576, b6576).second
    } catch (e: Boom) { t(e.message) } finally { t("f6586") }
    val o6614 = box(6614)
    o6614.v += run { if (c(6615)) return@run g(5.toLong(), a6578).toInt(); chk(c(6619), p(6620)) { "m6619" } }
    o6614.w[intArrayOf(b6576, b6576)[a6578 % 2] % 3] += f3(3, p(6627), a6578).toLong()
    t(o6614.v); t(o6614.w[0] + o6614.w[1] + o6614.w[2])
    55
}
suspend fun f56(): Int {
    l6629@ for (i6629 in 0 until 3) {
        var i6633 = 0
        l6633@ while (i6633++ < 3) {
            check(c(6634) || c(6635))
            var b6635 = Pair(chk(c(6637), 0) { "m6637" }, Pair(p(6640), i6629).second).second
            l6642@ for (i6642 in 1..2) {
                val o6646 = box(6646)
                o6646.v += (try { (i6633 + b6635 * 2) % 97 } catch (e: Boom) { t(e.message); n(6652).let { if (it == null) return i6642; it + i6642 } })
                o6646.w[f3(i6642, i6633, p(6660)) % 3] += intArrayOf(i6633, i6642)[i6629 % 2].toLong()
                t(o6646.v); t(o6646.w[0] + o6646.w[1] + o6646.w[2])
                val a6665 = early((n(6668) ?: break@l6642)) { x6666 -> f2(x6666, n(6673).let { if (it == null) return i6629; it + i6629 }) }
            }
        }
    }
    check(c(6678) || c(6679)) { t(9); 1 }
    l6679@ for (i6679 in 2 downTo 1) {
        var i6686 = 0
        l6686@ while (i6686++ < 2) {
            l6687@ for (i6687 in intArrayOf(3, 4)) {
                var b6691 = (try { (n(6694) ?: throw Boom("x6697")) } catch (e: Boom) { t(e.message); (if (c(6698) && 7 > (n(6700) ?: throw Boom("x6703"))) i6686 else p(6705)) })
                val a6706 = n(6708).let { if (it == null) return b6691; it + 5 }
                val a6714 = (when (run { if (c(6716)) return@run a6706; a6706 } % 3) { 0 -> n(6720).let { if (it == null) break@l6687; it + b6691 }; 1 -> chk(c(6725), p(6726)) { "m6725" }; else -> return 7 })
            }
            try {
                val o6732 = box(6732)
                o6732.v += n(6734).let { if (it == null) return i6679; it + i6686 }
                o6732.w[g(early(6) { x6741 -> f2(x6741, p(6743)) }, n(6745).let { if (it == null) return i6679; it + i6686 }) % 3] += (try { p(6751) } catch (e: Boom) { t(e.message); i6686 }).toLong()
                t(o6732.v); t(o6732.w[0] + o6732.w[1] + o6732.w[2])
            } catch (e: Boom) { t(e.message) }
        }
        val o6753 = box(6753)
        o6753.v = chk(c(6754), (n(6756) ?: return p(6758))) { "m6754" }
        o6753.w[n(6760)!! % 3] += n(6761)!!.toLong()
        t(o6753.v); t(o6753.w[0] + o6753.w[1] + o6753.w[2])
        intArrayOf(4, 5).forEach { i6762 ->
            if (c(6763)) {
                val o6764 = box(6764)
                o6764.v = early((i6679 + i6679 * 2) % 97) { x6765 -> f2(x6765, (i6762 + i6762 * 2) % 97) }
                o6764.w[(if (c(6772) && i6762 > (n(6774) ?: continue@l6679)) p(6778) else i6679) % 3] += g(early(p(6782)) { x6781 -> f2(x6781, p(6783)) }, (if (c(6784) && 9 > (n(6786) ?: break@l6679)) 1 else i6679)).toLong()
                t(o6764.v); t(o6764.w[0] + o6764.w[1] + o6764.w[2])
                val a6792 = (try { p(6794) } catch (e: Boom) { t(e.message); i6762 })
                var b6796 = (if (c(6797)) (if (c(6798) && i6679 > (n(6800) ?: break@l6679)) i6679 else p(6805)) else return p(6809))
            } else {
                t((if (c(6811)) p(6812) else i6762))
            }
            repeat(3) { i6814 ->
                require(c(6815) || c(6816))
            }
        }
    }
    val o6816 = box(6816)
    o6816.v += f2(early(p(6819)) { x6818 -> f2(x6818, p(6820)) }, (if (c(6821)) 2 else 0))
    o6816.w[n(6824)!! % 3] += Pair(p(6826), 5).second.toLong()
    t(o6816.v); t(o6816.w[0] + o6816.w[1] + o6816.w[2])
    return 56
}
suspend fun f57(): Int {
    val o6828 = box(6828)
    o6828.v += g(s(6830).toLong(), (n(6832) ?: 0)).toInt()
    o6828.w[g(p(6836), s(6835)) % 3] += (n(6838) ?: 2).toLong()
    t(o6828.v); t(o6828.w[0] + o6828.w[1] + o6828.w[2])
    val a6841 = chk(c(6842), Pair(p(6844), p(6845)).second) { "m6842" }
    times(2) { i6846 ->
        val o6847 = box(6847)
        o6847.v += f2(p(6849), 2)
        o6847.w[g(p(6852), p(6853)) % 3] += run { if (c(6854)) return@run s2(p(6856), a6841); g(i6846, s(6858)) }.toLong()
        t(o6847.v); t(o6847.w[0] + o6847.w[1] + o6847.w[2])
        var i6860 = 0
        l6860@ while (i6860++ < 2) {
            t(box(6862).sput(s(6863)).v)
        }
    }
    var b6864 = (n(6866) ?: p(6868))
    return 57
}
suspend fun f58(): Int {
    intArrayOf(4, 5).forEach { i6869 ->
        val a6870 = box(6871).put(p(6872), i6869).v
        try {
            l6875@ for (i6875 in listOf(1, 2)) {
                check(c(6879) || c(6880))
                t((sn(6883) ?: throw Boom("x6886")))
                val o6887 = box(6887)
                o6887.v += (if (c(6888)) (if (c(6889) && a6870 > (sn(6892) ?: continue@l6875)) p(6896) else i6875) else return 2)
                o6887.w[(if (c(6902)) a6870 else return p(6905)) % 3] += (if (c(6907)) i6875 else throw Boom("x6911")).toLong()
                t(o6887.v); t(o6887.w[0] + o6887.w[1] + o6887.w[2])
            }
            check(c(6912) || c(6913)) { t(9); 1 }
        } catch (e: Boom) { t(e.message) } finally { t("f6874") }
    }
    if (c(6913)) {
        val a6914 = V(f3(8, p(6918), 1)).plus2((p(6921) + p(6922) * 2) % 97, (8 + 3 * 2) % 97)
        val o6926 = box(6926)
        o6926.v += V(f2(1, 6)).plus2(sn(6933).let { if (it == null) return p(6934); it + 7 }, n(6938)!!)
        o6926.w[(if (c(6939) && 2 > (n(6941) ?: return p(6943))) a6914 else a6914) % 3] += n(6948)!!.toLong()
        t(o6926.v); t(o6926.w[0] + o6926.w[1] + o6926.w[2])
    } else {
        t(intArrayOf(listOf(p(6952), 1).last(), g(7, p(6956)))[(if (c(6957) && 7 > (sn(6960) ?: return 9)) p(6964) else 2) % 2])
    }
    check(c(6966) || c(6967))
    try {
        t(n(6970).let { if (it == null) return 5; it + p(6976) })
        var b6977 = chk(c(6978), (if (c(6979) && 2 > (sn(6982) ?: throw Boom("x6985"))) 3 else p(6987))) { "m6978" }
        val a6988 = chk(c(6989), (try { 0 } catch (e: Boom) { t(e.message); 4 })) { "m6989" }
    } catch (e: Boom) { t(e.message) }
    return 58
}
val f59: suspend () -> Int = f59@{
    if (c(6993)) {
        val a6994 = f3(p(6996), p(6997), 3)
        l6999@ for (i6999 in listOf(1, 2)) {
            try {
                val o7009 = box(7009)
                o7009.v = (box(7011).put(i6999, p(7013)).v + f3(p(7015), a6994, p(7017)) * 2) % 97
                o7009.w[(when (a6994 % 3) { 0 -> i6999; 1 -> a6994; else -> return@f59 a6994 }) % 3] += box(7025).put((if (c(7026)) i6999 else throw Boom("x7030")), n(7032).let { if (it == null) return@f59 a6994; it + 5 }).v.toLong()
                t(o7009.v); t(o7009.w[0] + o7009.w[1] + o7009.w[2])
                t((try { f3(i6999, 8, 9) } catch (e: Boom) { t(e.message); (if (c(7043)) i6999 else p(7045)) }))
                t(((try { p(7049) } catch (e: Boom) { t(e.message); 1 }) + Pair(1, 3).second * 2) % 97)
            } catch (e: Boom) { t(e.message) }
            l7054@ for (i7054 in 1..3) {
                val a7059 = (n(7061) ?: break@l6999)
                val r7065 = IntArray(3)
                r7065[f2(intArrayOf(p(7068), 5)[i6999 % 2], f3(3, a6994, a6994)) % 3] = "${box(7076).put(4, 1).v}-${(a6994 + i6999 * 2) % 97}".length
                t(r7065[0] + r7065[1] * 2 + r7065[2] * 3)
                t(n(7083)!!)
            }
            if (c(7084)) {
                t(g(a6994, 2))
                var b7089 = g("${9}-${a6994}".length.toLong(), Pair(3, 7).second).toInt()
                b7089 = V(n(7099)!!).plus2(box(7100).put(b7089, p(7102)).v, Pair(2, a6994).second)
            } else {
                val a7106 = ((n(7109) ?: return@f59 a6994) + (n(7114) ?: p(7115)) * 2) % 97
            }
        }
    } else {
        l7116@ for (i7116 in listOf(1, 2)) {
            val a7120 = intArrayOf(p(7122), 8)[i7116 % 2]
            try {
                var b7126 = g(a7120.toLong(), p(7129)).toInt()
            } catch (e: Boom) { t(e.message) } finally { t("f7125") }
        }
    }
    val o7130 = box(7130)
    o7130.v = (n(7132) ?: (if (c(7133) && p(7134) > (n(7135) ?: return@f59 p(7137))) p(7139) else p(7140)))
    o7130.w[chk(c(7141), box(7142).put(8, p(7144)).v) { "m7141" } % 3] += listOf(2, 3).last().toLong()
    t(o7130.v); t(o7130.w[0] + o7130.w[1] + o7130.w[2])
    try {
        t(box(7150).put(5, p(7152)).v)
        check(c(7153) || c(7154))
    } catch (e: Boom) { t(e.message) }
    try {
        val a7155 = n(7157).let { if (it == null) return@f59 3; it + 2 }
    } catch (e: Boom) { t(e.message) }
    59
}
suspend fun f60(): Int {
    val o7163 = box(7163)
    o7163.v = (if (c(7164) && g(2, p(7167)) > (sn(7169) ?: throw Boom("x7172"))) run { if (c(7174)) return@run p(7175); 2 } else box(7177).put(p(7178), 7).v)
    o7163.w[sn(7182).let { if (it == null) throw Boom("x7185"); it + 9 } % 3] += g(p(7188).toLong(), 5).toInt().toLong()
    t(o7163.v); t(o7163.w[0] + o7163.w[1] + o7163.w[2])
    val a7190 = (n(7192) ?: p(7194))
    val o7195 = box(7195)
    o7195.v = (if (c(7196)) (n(7198) ?: p(7200)) else return a7190)
    o7195.w[g((if (c(7206) && a7190 > (sn(7209) ?: return 3)) p(7213) else p(7214)), V(p(7216)).plus2(a7190, a7190)) % 3] += s2(p(7220), p(7221)).toLong()
    t(o7195.v); t(o7195.w[0] + o7195.w[1] + o7195.w[2])
    l7222@ for (i7222 in 3 downTo 1) {
        t((n(7232) ?: box(7233).put(a7190, p(7235)).v))
        repeat(2) { i7236 ->
            require(c(7237) || c(7238)) { t(9); 1 }
            check(c(7238) || c(7239))
        }
        t(run { if (c(7240)) return@run p(7241); p(7242) })
    }
    return 60
}
suspend fun f61(): Int {
    t((n(7245) ?: return p(7248)))
    var b7250 = run { if (c(7251)) return@run g(p(7253), s(7252)); "${p(7255)}-${p(7256)}".length }
    if (c(7257)) {
        if (c(7258)) {
            val a7259 = run { if (c(7260)) return@run b7250; 9 }
            if (c(7263)) {
                val o7264 = box(7264)
                o7264.v = f3(b7250, b7250++, b7250)
                o7264.w[(if (c(7267)) p(7268) else throw Boom("x7271")) % 3] += s(7272).toLong()
                t(o7264.v); t(o7264.w[0] + o7264.w[1] + o7264.w[2])
            } else {
                val a7273 = (if (c(7274) && a7259 > (n(7276) ?: throw Boom("x7280"))) p(7281) else 4)
            }
        } else {
            b7250 = s(7284)
        }
        var i7285 = 0
        l7285@ while (i7285++ < 2) {
            t(f3(p(7288), b7250, b7250))
        }
        intArrayOf(4, 5).forEach { i7291 ->
            val a7292 = (n(7294) ?: return b7250)
        }
    } else {
        val a7300 = box(7301).put((if (c(7302) && 4 > (n(7304) ?: return p(7306))) b7250 else 2), (when (b7250 % 3) { 0 -> p(7313); 1 -> b7250; else -> throw Boom("x7317") })).v
    }
    b7250 += f2((try { p(7321) } catch (e: Boom) { t(e.message); p(7322) }), (if (c(7323)) p(7324) else return p(7325)))
    return 61
}
suspend fun f62(): Int {
    t((try { p(7330) } catch (e: Boom) { t(e.message); 4 }))
    val a7332 = (sn(7335) ?: return p(7337))
    var i7339 = 0
    l7339@ while (i7339++ < 2) {
        l7340@ for (i7340 in 1..2) {
            val a7349 = (n(7351) ?: return i7340)
        }
    }
    val o7355 = box(7355)
    o7355.v = (n(7357) ?: return a7332)
    o7355.w[(if (c(7362) && box(7363).put(7, a7332).v > (n(7366) ?: throw Boom("x7370"))) g(a7332, s(7372)) else (if (c(7374) && p(7375) > (sn(7377) ?: return 9)) 7 else p(7382))) % 3] += listOf(intArrayOf(a7332, 6)[p(7387) % 2], (if (c(7388) && 2 > (n(7390) ?: return a7332)) a7332 else a7332)).last().toLong()
    t(o7355.v); t(o7355.w[0] + o7355.w[1] + o7355.w[2])
    return 62
}
val f63: suspend () -> Int = f63@{
    val r7397 = IntArray(3)
    r7397[early(8) { x7398 -> f2(x7398, p(7400)) } % 3] = n(7402).let { if (it == null) return@f63 p(7405); it + 0 }
    t(r7397[0] + r7397[1] * 2 + r7397[2] * 3)
    var b7408 = listOf(p(7410), p(7411)).last()
    t("${box(7414).sput(p(7415)).v}-${(if (c(7416)) p(7417) else b7408)}".length)
    if (c(7419)) {
        val a7420 = (if (c(7421)) (try { b7408 } catch (e: Boom) { t(e.message); p(7424) }) else return@f63 b7408)
        try {
            require(c(7430) || c(7431)) { t(9); 1 }
            b7408 = intArrayOf((n(7434) ?: return@f63 a7420), f2(b7408, run { b7408 = a7420; b7408 + 1 }))[(a7420 + b7408 * 2) % 97 % 2]
            if (c(7444)) {
                b7408 += (when (f3(1, b7408, b7408) % 3) { 0 -> (sn(7453) ?: throw Boom("x7456")); 1 -> "${a7420}-${b7408}".length; else -> return@f63 b7408 })
            } else {
                t("${p(7466)}-${p(7467)}".length)
            }
        } catch (e: Boom) { t(e.message) }
    } else {
        t(s2(f3(1, p(7472), p(7473)), (if (c(7474)) p(7475) else b7408)))
    }
    63
}
suspend fun f64(): Int {
    intArrayOf(4, 5).forEach { i7477 ->
        val o7478 = box(7478)
        o7478.v += (when (p(7480) % 3) { 0 -> i7477; 1 -> p(7482); else -> throw Boom("x7485") })
        o7478.w[(when (p(7487) % 3) { 0 -> i7477; 1 -> 8; else -> throw Boom("x7492") }) % 3] += (try { i7477 } catch (e: Boom) { t(e.message); 2 }).toLong()
        t(o7478.v); t(o7478.w[0] + o7478.w[1] + o7478.w[2])
    }
    t(s2(p(7498), 5))
    val a7500 = box(7501).put("${6}-${p(7504)}".length, s2(p(7506), 6)).v
    l7508@ for (i7508 in 0 until 3) {
        check(c(7516) || c(7517))
        require(c(7517) || c(7518))
    }
    return 64
}
suspend fun f65(): Int {
    if (c(7518)) {
        var b7519 = (n(7521) ?: return p(7525))
        val o7526 = box(7526)
        o7526.v = (try { b7519 } catch (e: Boom) { t(e.message); p(7529) })
        o7526.w[(n(7531) ?: throw Boom("x7534")) % 3] += (if (c(7536) && 3 > (n(7538) ?: return p(7540))) p(7542) else 4).toLong()
        t(o7526.v); t(o7526.w[0] + o7526.w[1] + o7526.w[2])
        val a7544 = g(p(7546), p(7547))
    } else {
        try {
            val o7549 = box(7549)
            o7549.v += early(run { if (c(7551)) return@run p(7552); 6 }) { x7550 -> f2(x7550, (n(7555) ?: throw Boom("x7558"))) }
            o7549.w[n(7559)!! % 3] += run { if (c(7560)) return@run 9; p(7562) }.toLong()
            t(o7549.v); t(o7549.w[0] + o7549.w[1] + o7549.w[2])
            l7563@ for (i7563 in 0..(n(7565) ?: return 0) % 3) {
                t((n(7571) ?: continue@l7563))
                val o7575 = box(7575)
                o7575.v = (n(7577) ?: return i7563)
                o7575.w[(n(7583) ?: continue@l7563) % 3] += (if (c(7587)) box(7588).put(i7563, p(7590)).v else return i7563).toLong()
                t(o7575.v); t(o7575.w[0] + o7575.w[1] + o7575.w[2])
                require(c(7595) || c(7596)) { t(9); 1 }
            }
        } catch (e: Boom) { t(e.message) }
    }
    val o7596 = box(7596)
    o7596.v += (when (early(2) { x7598 -> f2(x7598, 1) } % 3) { 0 -> run { if (c(7601)) return@run p(7602); p(7603) }; 1 -> (try { p(7605) } catch (e: Boom) { t(e.message); 7 }); else -> return p(7610) })
    o7596.w[g(g(p(7613), 9).toLong(), (p(7616) + 3 * 2) % 97).toInt() % 3] += f2(f3(5, 6, p(7622)), (n(7624) ?: return 5)).toLong()
    t(o7596.v); t(o7596.w[0] + o7596.w[1] + o7596.w[2])
    val o7628 = box(7628)
    o7628.v = (if (c(7629) && p(7630) > (n(7631) ?: throw Boom("x7634"))) p(7635) else p(7636))
    o7628.w[run { if (c(7637)) return@run g(9, p(7640)); n(7642).let { if (it == null) throw Boom("x7645"); it + 5 } } % 3] += (n(7648) ?: g(p(7650).toLong(), 8).toInt()).toLong()
    t(o7628.v); t(o7628.w[0] + o7628.w[1] + o7628.w[2])
    val r7652 = IntArray(3)
    r7652[(n(7654) ?: return 5) % 3] += run { if (c(7659)) return@run intArrayOf(7, 7)[p(7663) % 2]; intArrayOf(p(7665), p(7666))[p(7667) % 2] }
    t(r7652[0] + r7652[1] * 2 + r7652[2] * 3)
    pause()
    return 65
}
suspend fun f66(): Int {
    var b7668 = listOf(s2(p(7671), 9), (n(7674) ?: return p(7676))).last()
    intArrayOf(4, 5).forEach { i7679 ->
        try {
            l7681@ for (i7681 in intArrayOf(3, 4)) {
                t(f3(chk(c(7688), i7681) { "m7688" }, (if (c(7690)) i7679 else break@l7681), (n(7696) ?: 6)))
                var b7698 = f2(b7668, run { b7668 = b7668; b7668 + 1 })
            }
            b7668 = (if (c(7702) && i7679 > (n(7704) ?: return i7679)) 2 else b7668)
            if (c(7710)) {
                val a7711 = (if (c(7712)) n(7713)!! else (if (c(7714)) b7668 else p(7716)))
                t((n(7719) ?: return b7668))
                val a7724 = chk(c(7725), i7679) { "m7725" }
            } else {
                b7668 = "${5}-${b7668}".length
            }
        } catch (e: Boom) { t(e.message) }
    }
    l7731@ for (i7731 in 0.."${3}-${b7668}".length % 3) {
        if (c(7735)) {
            intArrayOf(4, 5).forEach { i7736 ->
                b7668 += g(i7731, i7736)
            }
            l7741@ for (i7741 in 0..f3(p(7743), b7668, 2) % 3) {
                t(early(8) { x7747 -> f2(x7747, i7731) })
            }
            var b7750 = Pair(b7668, i7731).second
        } else {
            repeat(3) { i7754 ->
                var b7755 = (if (c(7756) && i7754 > (n(7758) ?: throw Boom("x7761"))) i7754 else p(7763))
                val o7764 = box(7764)
                o7764.v = "${i7754}-${i7731}".length
                o7764.w[(when (b7668 % 3) { 0 -> i7731; 1 -> b7668; else -> return i7731 }) % 3] += g((if (c(7776)) p(7777) else continue@l7731).toLong(), (b7668 + p(7783) * 2) % 97).toInt().toLong()
                t(o7764.v); t(o7764.w[0] + o7764.w[1] + o7764.w[2])
            }
        }
        if (c(7784)) {
            val a7785 = (n(7787) ?: continue@l7731)
            if (c(7793)) {
                b7668 = box(7795).sput(n(7797).let { if (it == null) continue@l7731; it + i7731 }).v
                t(s2("${i7731}-${i7731}".length, early(i7731) { x7808 -> f2(x7808, p(7810)) }))
                val r7811 = IntArray(3)
                r7811[s2(i7731, b7668) % 3] = f2(b7668, run { b7668 = b7668; b7668 + 1 })
                t(r7811[0] + r7811[1] * 2 + r7811[2] * 3)
            } else {
                val o7817 = box(7817)
                o7817.v += s2("${p(7820)}-${p(7821)}".length, (if (c(7822) && 8 > (sn(7825) ?: return p(7827))) a7785 else a7785))
                o7817.w[(p(7832) + b7668 * 2) % 97 % 3] += n(7835).let { if (it == null) return 1; it + b7668 }.toLong()
                t(o7817.v); t(o7817.w[0] + o7817.w[1] + o7817.w[2])
            }
        } else {
            if (c(7841)) {
                val o7842 = box(7842)
                o7842.v = f3(V(b7668).plus2(b7668, b7668), (when (p(7849) % 3) { 0 -> i7731; 1 -> p(7851); else -> continue@l7731 }), (try { b7668 } catch (e: Boom) { t(e.message); i7731 }))
                o7842.w[intArrayOf(g(b7668, s(7859)), g(b7668.toLong(), b7668).toInt())[box(7864).sput(i7731).v % 2] % 3] += g(4, i7731).toLong()
                t(o7842.v); t(o7842.w[0] + o7842.w[1] + o7842.w[2])
                val a7869 = s2(intArrayOf(1, b7668)[4 % 2], box(7875).sput(3).v)
            } else {
                val o7877 = box(7877)
                o7877.v = (sn(7880) ?: continue@l7731)
                o7877.w[g(i7731.toLong(), b7668).toInt() % 3] += chk(c(7887), 3) { "m7887" }.toLong()
                t(o7877.v); t(o7877.w[0] + o7877.w[1] + o7877.w[2])
            }
        }
    }
    if (c(7889)) {
        l7890@ for (i7890 in 3 downTo 1) {
            l7895@ for (i7895 in 1..3) {
                val r7899 = IntArray(3)
                r7899[f3(b7668, b7668++, 1) % 3] += run { if (c(7902)) return@run g(i7895, 2); run { if (c(7906)) return@run 0; 1 } }
                t(r7899[0] + r7899[1] * 2 + r7899[2] * 3)
            }
        }
        var b7909 = (try { f3(1, b7668, p(7914)) } catch (e: Boom) { t(e.message); early(b7668) { x7915 -> f2(x7915, 0) } })
        t("${sn(7922).let { if (it == null) return b7909; it + b7668 }}-${early(4) { x7927 -> f2(x7927, b7909) }}".length)
    } else {
        if (c(7930)) {
            l7931@ for (i7931 in 0..(if (c(7932)) 0 else b7668) % 3) {
                val a7935 = run { if (c(7936)) return@run b7668; b7668 }
            }
            if (c(7939)) {
                t(box(7941).put((when (p(7943) % 3) { 0 -> 8; 1 -> 3; else -> return b7668 }), chk(c(7949), p(7950)) { "m7949" }).v)
                var b7951 = box(7952).put(5, p(7954)).v
            } else {
                val o7955 = box(7955)
                o7955.v += g(8, s(7956))
                o7955.w[s2(s2(1, b7668), (if (c(7962)) p(7963) else return p(7964))) % 3] += box(7967).put(5, 2).v.toLong()
                t(o7955.v); t(o7955.w[0] + o7955.w[1] + o7955.w[2])
            }
        } else {
            t(g(p(7972).toLong(), b7668).toInt())
        }
    }
    return 66
}
val f67: suspend () -> Int = f67@{
    try {
        val a7975 = early(p(7977)) { x7976 -> f2(x7976, 3) }
    } catch (e: Boom) { t(e.message) } finally { t("f7974") }
    val a7979 = s(7980)
    l7981@ for (i7981 in 0 until 3) {
        if (c(7985)) {
            l7986@ for (i7986 in 3 downTo 1) {
                val a7991 = (if (c(7992)) i7986 else throw Boom("x7996"))
                val o7997 = box(7997)
                o7997.v = chk(c(7998), a7979) { "m7998" }
                o7997.w[n(8000)!! % 3] += f3((when (i7981 % 3) { 0 -> a7991; 1 -> a7979; else -> continue@l7981 }), n(8010).let { if (it == null) continue@l7986; it + i7981 }, f2(i7986, i7981)).toLong()
                t(o7997.v); t(o7997.w[0] + o7997.w[1] + o7997.w[2])
                t((n(8020) ?: throw Boom("x8023")))
            }
        } else {
            l8025@ for (i8025 in 3 downTo 1) {
                val r8034 = IntArray(3)
                r8034[g(chk(c(8036), 0) { "m8036" }, (n(8039) ?: break@l8025)) % 3] += (n(8044) ?: p(8045))
                t(r8034[0] + r8034[1] * 2 + r8034[2] * 3)
                t(early(a7979) { x8047 -> f2(x8047, p(8049)) })
            }
        }
        val a8050 = box(8051).put((when (a7979 % 3) { 0 -> p(8054); 1 -> i7981; else -> continue@l7981 }), early(5) { x8059 -> f2(x8059, p(8061)) }).v
    }
    t(s2((try { 7 } catch (e: Boom) { t(e.message); 9 }), box(8067).put(a7979, a7979).v))
    67
}
suspend fun f68(): Int {
    val a8070 = n(8071)!!
    val a8072 = (n(8074) ?: return a8070)
    repeat(3) { i8080 ->
        l8081@ for (i8081 in 2 downTo 1) {
            try {
                t(g(early(8) { x8087 -> f2(x8087, i8081) }.toLong(), (if (c(8090)) i8081 else return i8081)).toInt())
            } catch (e: Boom) { t(e.message) }
            val r8095 = IntArray(3)
            r8095[(if (c(8096)) (try { i8081 } catch (e: Boom) { t(e.message); 1 }) else Pair(a8072, a8072).second) % 3] += (when (g(a8072.toLong(), p(8106)).toInt() % 3) { 0 -> Pair(i8081, p(8109)).second; 1 -> n(8111).let { if (it == null) return a8070; it + 7 }; else -> throw Boom("x8118") })
            t(r8095[0] + r8095[1] * 2 + r8095[2] * 3)
        }
        t((try { a8070 } catch (e: Boom) { t(e.message); p(8123) }))
    }
    l8124@ for (i8124 in 0..box(8125).put(a8072, p(8127)).v % 3) {
        check(c(8128) || c(8129))
        val o8129 = box(8129)
        o8129.v = (if (c(8130)) p(8131) else break@l8124)
        o8129.w[(if (c(8135) && (when (a8070 % 3) { 0 -> i8124; 1 -> a8070; else -> continue@l8124 }) > (n(8143) ?: return a8072)) (n(8149) ?: continue@l8124) else f3(0, 5, p(8156))) % 3] += (if (c(8157) && a8072 > (n(8159) ?: return a8072)) a8072 else p(8164)).toLong()
        t(o8129.v); t(o8129.w[0] + o8129.w[1] + o8129.w[2])
        l8165@ for (i8165 in 1..3) {
            l8169@ for (i8169 in 1..3) {
                var b8173 = (if (c(8174)) 3 else i8169)
                var b8177 = (listOf(i8169, i8124).last() + (try { p(8183) } catch (e: Boom) { t(e.message); b8173 }) * 2) % 97
            }
            l8185@ for (i8185 in 0..f2(i8165, p(8188)) % 3) {
                var b8189 = V((if (c(8191)) i8185 else i8185)).plus2(chk(c(8194), i8124) { "m8194" }, (i8185 + i8124 * 2) % 97)
                t(run { if (c(8200)) return@run (when (b8189 % 3) { 0 -> i8124; 1 -> i8185; else -> break@l8165 }); (n(8209) ?: break@l8165) })
                val r8213 = IntArray(3)
                r8213[g("${i8165}-${b8189}".length, g(0.toLong(), p(8220)).toInt()) % 3] += n(8221)!!
                t(r8213[0] + r8213[1] * 2 + r8213[2] * 3)
            }
            t((n(8224) ?: a8070))
        }
    }
    return 68
}
suspend fun f69(): Int {
    var b8226 = chk(c(8227), 0) { "m8227" }
    val r8229 = IntArray(3)
    r8229[run { if (c(8230)) return@run Pair(8, 7).second; V(0).plus2(p(8236), b8226) } % 3] += V(p(8239)).plus2(2, 4)
    t(r8229[0] + r8229[1] * 2 + r8229[2] * 3)
    if (c(8242)) {
        b8226 += (n(8245)!! + s(8246) * 2) % 97
        val o8247 = box(8247)
        o8247.v = f2(b8226, run { b8226 = s2(9, 3); b8226 + 1 })
        o8247.w[(when (b8226 % 3) { 0 -> b8226; 1 -> p(8255); else -> throw Boom("x8258") }) % 3] += (try { 7 } catch (e: Boom) { t(e.message); p(8261) }).toLong()
        t(o8247.v); t(o8247.w[0] + o8247.w[1] + o8247.w[2])
    } else {
        val a8262 = box(8263).put((n(8265) ?: return b8226), (n(8271) ?: throw Boom("x8275"))).v
    }
    val a8276 = (when (chk(c(8278), 3) { "m8278" } % 3) { 0 -> chk(c(8280), p(8281)) { "m8280" }; 1 -> (if (c(8282) && b8226 > (n(8284) ?: return p(8287))) p(8289) else 8); else -> throw Boom("x8293") })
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
