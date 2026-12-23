val p_Long_get: Map<String, Long>? = mapOf("a" to 4294967301L)
var q_Long_get: Map<String, Long>? = mapOf("a" to 4294967301L)
fun c_Long_get(o: Boolean): Map<String, Long>? = if (o) mapOf("a" to 4294967301L) else null
fun rPar_Long_get(m: Map<String, Long>?): Long? = m?.get("a")
fun rVal_Long_get(): Long? { val m: Map<String, Long>? = c_Long_get(true); return m?.get("a") }
fun rVar_Long_get(): Long? { var m: Map<String, Long>? = null; m = c_Long_get(true); return m?.get("a") }
fun rProp_Long_get(): Long? = p_Long_get?.get("a")
fun rCall_Long_get(o: Boolean): Long? = c_Long_get(o)?.get("a")
fun iPar_Long_get(m: Map<String, Long>?): Long? = run { m?.get("a") }
fun iProp_Long_get(): Long? = run { p_Long_get?.get("a") }
fun iCall_Long_get(o: Boolean): Long? = libRun { c_Long_get(o)?.get("a") }
fun x_typedVal_Long_get(m: Map<String, Long>?): Long? { val r: Long? = m?.get("a"); return r }
fun x_val_Long_get(m: Map<String, Long>?): Long? { val r = m?.get("a"); return r }
fun x_var_Long_get(m: Map<String, Long>?): Long? { var r: Long? = null; r = m?.get("a"); return r }
fun x_elvis_Long_get(m: Map<String, Long>?): Long = m?.get("a") ?: 4294967396L
fun x_elvisOther_Long_get(m: Map<String, Long>?): Any = m?.get("a") ?: "none"
fun x_elvisRet_Long_get(m: Map<String, Long>?): Any { val r = m?.get("a") ?: return "ret"; return r }
fun x_elvisThrow_Long_get(m: Map<String, Long>?): Any = m?.get("a") ?: throw IllegalStateException()
fun x_any_Long_get(m: Map<String, Long>?): Any? = m?.get("a")
fun x_anyVal_Long_get(m: Map<String, Long>?): Any? { val r: Any? = m?.get("a"); return r }
fun x_generic_Long_get(m: Map<String, Long>?): Any? = libId(m?.get("a"))
fun x_genericT_Long_get(m: Map<String, Long>?): Long? = libId<Long>(m?.get("a"))
fun x_list_Long_get(m: Map<String, Long>?): Any? = listOf(m?.get("a"))
fun x_template_Long_get(m: Map<String, Long>?): String = "<${m?.get("a") == null}>"
fun x_smart_Long_get(m: Map<String, Long>?): Any? { val r = m?.get("a"); if (r != null) { val s: Long = r; return s }; return "none" }
fun x_chainLet_Long_get(m: Map<String, Long>?): Any? = m?.get("a")?.let { libId(it) }
fun x_chainLet2_Long_get(m: Map<String, Long>?): Long? = m?.get("a")?.let { x -> m?.get("a")?.let { x } }
fun x_eq_Long_get(m: Map<String, Long>?): Boolean = m?.get("a") == 4294967301L
fun x_bang_Long_get(m: Map<String, Long>?): Long = m?.get("a")!!
fun x_ifv_Long_get(m: Map<String, Long>?): Long? = if (m === null) null else m?.get("a")
fun x_whenv_Long_get(m: Map<String, Long>?): Any? = when (val r = m?.get("a")) { null -> "none"; 4294967301L -> r; else -> "other" }
fun x_tryv_Long_get(m: Map<String, Long>?): Long? = try { m?.get("a") } finally { }
fun x_lam_Long_get(m: Map<String, Long>?): Any? { val f = { m?.get("a") }; return f() }
fun x_vararg_Long_get(m: Map<String, Long>?): Any? = listOf<Long?>(4294967396L, m?.get("a"))
fun x_takeIf_Long_get(m: Map<String, Long>?): Long? = m?.get("a")?.takeIf { it == 4294967301L }
fun x_box_Long_get(m: Map<String, Long>?): Any? = Box(m?.get("a")).item
fun x_asQ_Long_get(m: Map<String, Long>?): Any? = (m?.get("a") as Any?) as? Long
fun x_text_Long_get(m: Map<String, Long>?): String = "<${m?.get("a") ?: "none"}>"
fun x_arith_Long_get(m: Map<String, Long>?): Any? { val r = m?.get("a") ?: 4294967396L; return r+1 }
fun x_arithSmart_Long_get(m: Map<String, Long>?): Any? { val r = m?.get("a"); return if (r != null) r+1 else null }
val p_Long_idx: List<Long>? = listOf(4294967301L)
var q_Long_idx: List<Long>? = listOf(4294967301L)
fun c_Long_idx(o: Boolean): List<Long>? = if (o) listOf(4294967301L) else null
fun rPar_Long_idx(m: List<Long>?): Long? = m?.getOrNull(0)
fun rVal_Long_idx(): Long? { val m: List<Long>? = c_Long_idx(true); return m?.getOrNull(0) }
fun rVar_Long_idx(): Long? { var m: List<Long>? = null; m = c_Long_idx(true); return m?.getOrNull(0) }
fun rProp_Long_idx(): Long? = p_Long_idx?.getOrNull(0)
fun rCall_Long_idx(o: Boolean): Long? = c_Long_idx(o)?.getOrNull(0)
fun iPar_Long_idx(m: List<Long>?): Long? = run { m?.getOrNull(0) }
fun iProp_Long_idx(): Long? = run { p_Long_idx?.getOrNull(0) }
fun iCall_Long_idx(o: Boolean): Long? = libRun { c_Long_idx(o)?.getOrNull(0) }
val p_Long_first: List<Long>? = listOf(4294967301L)
var q_Long_first: List<Long>? = listOf(4294967301L)
fun c_Long_first(o: Boolean): List<Long>? = if (o) listOf(4294967301L) else null
fun rPar_Long_first(m: List<Long>?): Long? = m?.firstOrNull()
fun rVal_Long_first(): Long? { val m: List<Long>? = c_Long_first(true); return m?.firstOrNull() }
fun rVar_Long_first(): Long? { var m: List<Long>? = null; m = c_Long_first(true); return m?.firstOrNull() }
fun rProp_Long_first(): Long? = p_Long_first?.firstOrNull()
fun rCall_Long_first(o: Boolean): Long? = c_Long_first(o)?.firstOrNull()
fun iPar_Long_first(m: List<Long>?): Long? = run { m?.firstOrNull() }
fun iProp_Long_first(): Long? = run { p_Long_first?.firstOrNull() }
fun iCall_Long_first(o: Boolean): Long? = libRun { c_Long_first(o)?.firstOrNull() }
val p_Long_item: Box<Long>? = Box<Long>(4294967301L)
var q_Long_item: Box<Long>? = Box<Long>(4294967301L)
fun c_Long_item(o: Boolean): Box<Long>? = if (o) Box<Long>(4294967301L) else null
fun rPar_Long_item(m: Box<Long>?): Long? = m?.item
fun rVal_Long_item(): Long? { val m: Box<Long>? = c_Long_item(true); return m?.item }
fun rVar_Long_item(): Long? { var m: Box<Long>? = null; m = c_Long_item(true); return m?.item }
fun rProp_Long_item(): Long? = p_Long_item?.item
fun rCall_Long_item(o: Boolean): Long? = c_Long_item(o)?.item
fun iPar_Long_item(m: Box<Long>?): Long? = run { m?.item }
fun iProp_Long_item(): Long? = run { p_Long_item?.item }
fun iCall_Long_item(o: Boolean): Long? = libRun { c_Long_item(o)?.item }
fun x_typedVal_Long_item(m: Box<Long>?): Long? { val r: Long? = m?.item; return r }
fun x_val_Long_item(m: Box<Long>?): Long? { val r = m?.item; return r }
fun x_var_Long_item(m: Box<Long>?): Long? { var r: Long? = null; r = m?.item; return r }
fun x_elvis_Long_item(m: Box<Long>?): Long = m?.item ?: 4294967396L
fun x_elvisOther_Long_item(m: Box<Long>?): Any = m?.item ?: "none"
fun x_elvisRet_Long_item(m: Box<Long>?): Any { val r = m?.item ?: return "ret"; return r }
fun x_elvisThrow_Long_item(m: Box<Long>?): Any = m?.item ?: throw IllegalStateException()
fun x_any_Long_item(m: Box<Long>?): Any? = m?.item
fun x_anyVal_Long_item(m: Box<Long>?): Any? { val r: Any? = m?.item; return r }
fun x_generic_Long_item(m: Box<Long>?): Any? = libId(m?.item)
fun x_genericT_Long_item(m: Box<Long>?): Long? = libId<Long>(m?.item)
fun x_list_Long_item(m: Box<Long>?): Any? = listOf(m?.item)
fun x_template_Long_item(m: Box<Long>?): String = "<${m?.item == null}>"
fun x_smart_Long_item(m: Box<Long>?): Any? { val r = m?.item; if (r != null) { val s: Long = r; return s }; return "none" }
fun x_chainLet_Long_item(m: Box<Long>?): Any? = m?.item?.let { libId(it) }
fun x_chainLet2_Long_item(m: Box<Long>?): Long? = m?.item?.let { x -> m?.item?.let { x } }
fun x_eq_Long_item(m: Box<Long>?): Boolean = m?.item == 4294967301L
fun x_bang_Long_item(m: Box<Long>?): Long = m?.item!!
fun x_ifv_Long_item(m: Box<Long>?): Long? = if (m === null) null else m?.item
fun x_whenv_Long_item(m: Box<Long>?): Any? = when (val r = m?.item) { null -> "none"; 4294967301L -> r; else -> "other" }
fun x_tryv_Long_item(m: Box<Long>?): Long? = try { m?.item } finally { }
fun x_lam_Long_item(m: Box<Long>?): Any? { val f = { m?.item }; return f() }
fun x_vararg_Long_item(m: Box<Long>?): Any? = listOf<Long?>(4294967396L, m?.item)
fun x_takeIf_Long_item(m: Box<Long>?): Long? = m?.item?.takeIf { it == 4294967301L }
fun x_box_Long_item(m: Box<Long>?): Any? = Box(m?.item).item
fun x_asQ_Long_item(m: Box<Long>?): Any? = (m?.item as Any?) as? Long
fun x_text_Long_item(m: Box<Long>?): String = "<${m?.item ?: "none"}>"
fun x_arith_Long_item(m: Box<Long>?): Any? { val r = m?.item ?: 4294967396L; return r+1 }
fun x_arithSmart_Long_item(m: Box<Long>?): Any? { val r = m?.item; return if (r != null) r+1 else null }
val p_Long_slot: Box<Long>? = Box<Long>(4294967301L)
var q_Long_slot: Box<Long>? = Box<Long>(4294967301L)
fun c_Long_slot(o: Boolean): Box<Long>? = if (o) Box<Long>(4294967301L) else null
fun rPar_Long_slot(m: Box<Long>?): Long? = m?.slot
fun rVal_Long_slot(): Long? { val m: Box<Long>? = c_Long_slot(true); return m?.slot }
fun rVar_Long_slot(): Long? { var m: Box<Long>? = null; m = c_Long_slot(true); return m?.slot }
fun rProp_Long_slot(): Long? = p_Long_slot?.slot
fun rCall_Long_slot(o: Boolean): Long? = c_Long_slot(o)?.slot
fun iPar_Long_slot(m: Box<Long>?): Long? = run { m?.slot }
fun iProp_Long_slot(): Long? = run { p_Long_slot?.slot }
fun iCall_Long_slot(o: Boolean): Long? = libRun { c_Long_slot(o)?.slot }
val p_Long_fn: Box<Long>? = Box<Long>(4294967301L)
var q_Long_fn: Box<Long>? = Box<Long>(4294967301L)
fun c_Long_fn(o: Boolean): Box<Long>? = if (o) Box<Long>(4294967301L) else null
fun rPar_Long_fn(m: Box<Long>?): Long? = m?.get()
fun rVal_Long_fn(): Long? { val m: Box<Long>? = c_Long_fn(true); return m?.get() }
fun rVar_Long_fn(): Long? { var m: Box<Long>? = null; m = c_Long_fn(true); return m?.get() }
fun rProp_Long_fn(): Long? = p_Long_fn?.get()
fun rCall_Long_fn(o: Boolean): Long? = c_Long_fn(o)?.get()
fun iPar_Long_fn(m: Box<Long>?): Long? = run { m?.get() }
fun iProp_Long_fn(): Long? = run { p_Long_fn?.get() }
fun iCall_Long_fn(o: Boolean): Long? = libRun { c_Long_fn(o)?.get() }
val p_Long_put: MutableMap<String, Long>? = mutableMapOf("a" to 4294967301L)
var q_Long_put: MutableMap<String, Long>? = mutableMapOf("a" to 4294967301L)
fun c_Long_put(o: Boolean): MutableMap<String, Long>? = if (o) mutableMapOf("a" to 4294967301L) else null
fun rPar_Long_put(m: MutableMap<String, Long>?): Long? = m?.put("a", 4294967396L)
fun rVal_Long_put(): Long? { val m: MutableMap<String, Long>? = c_Long_put(true); return m?.put("a", 4294967396L) }
fun rVar_Long_put(): Long? { var m: MutableMap<String, Long>? = null; m = c_Long_put(true); return m?.put("a", 4294967396L) }
fun rProp_Long_put(): Long? = p_Long_put?.put("a", 4294967396L)
fun rCall_Long_put(o: Boolean): Long? = c_Long_put(o)?.put("a", 4294967396L)
fun iPar_Long_put(m: MutableMap<String, Long>?): Long? = run { m?.put("a", 4294967396L) }
fun iProp_Long_put(): Long? = run { p_Long_put?.put("a", 4294967396L) }
fun iCall_Long_put(o: Boolean): Long? = libRun { c_Long_put(o)?.put("a", 4294967396L) }
fun <R> Long_ext(x: R): R? = x
fun Long.e_Long(): Long? = libId(this)
fun vr_Long(a: Long?): Long? = a?.e_Long()
fun vl_Long(a: Long?): Long? = a?.let { libId(it) }
fun vh_Long(a: Long?): Int? = a?.let { 1 }
fun lg_Long(m: Map<String, Long>?): Long? = libGet(m, "a")
fun lo_Long(a: Long?): Long = a.libOr { 4294967396L }
fun el_Long_same(a: Long?): Any? = a ?: 4294967396L
fun el_Long_txt(a: Long?): Any? = a ?: "none"
fun el_Long_lng(a: Long?): Any? = a ?: 4294967296L
fun el_Long_dbl(a: Long?): Any? = a ?: 1.5
fun el_Long_int(a: Long?): Any? = a ?: 7
fun el_Long_bool(a: Long?): Any? = a ?: true
fun el_Long_null(a: Long?): Any? = a ?: null
fun el_Long_list(a: Long?): Any? = a ?: listOf(1)
fun el_Long_en(a: Long?): Any? = a ?: Level.A
fun en_Long(a: Long?, b: Long?): Long? = a ?: b
fun e3_Long(a: Long?, b: Long?): Long = a ?: b ?: 4294967396L
fun ega_Long(a: Long?, m: Map<String, Long>): Long? = a ?: m["a"]
fun esm_Long(a: Long?, b: Long?): Long { if (b != null) return a ?: b; return 4294967396L }
fun esa_Long(a: Any?, b: Long?): Any? = if (a is Long?) a ?: b else 1
fun er_Long(a: Long?): Any? { val x = a ?: return "r"; return x }
fun et_Long(a: Long?): Long = a ?: throw IllegalStateException()
fun ei_Long(a: Long?, b: Long?): Any? = libId(run { a ?: b })
fun ev_Long(a: Long?): Long? = a ?: run { null }
fun ek_Long(a: Long?): Long? = a ?: 4294967396L.takeIf { it == 4294967301L }
fun eb_Long(a: Long?): Long = a!!
fun ebg_Long(m: Map<String, Long>): Long = m["a"]!!
fun ebi_Long(m: Map<String, Long>): Any? = run { m["a"]!! }
fun ec_Long(a: Any?): Long? = a as? Long
fun ece_Long(a: Any?): Any = a as? Long ?: "none"
fun ji_Long(c: Boolean, m: Map<String, Long>): Long? = if (c) m["a"] else null
fun jj_Long(c: Boolean, a: Long?): Any? = if (c) a else "none"
fun jw_Long(c: Int, m: Map<String, Long>, a: Long?): Any? = run { when (c) { 0 -> m["a"]; 1 -> a; 2 -> 4294967396L; 3 -> null; else -> "t" } }
fun jt_Long(m: Map<String, Long>): Long? = try { m["a"] } catch (e: Exception) { null }
class G_Long(val b: Box<Long>?, var n: Long?) { fun a(): Long? = b?.item; fun s(): Long? = n ?: b?.item; fun d() = b?.orElse(4294967396L) }
val p_Char_get: Map<String, Char>? = mapOf("a" to 'x')
var q_Char_get: Map<String, Char>? = mapOf("a" to 'x')
fun c_Char_get(o: Boolean): Map<String, Char>? = if (o) mapOf("a" to 'x') else null
fun rPar_Char_get(m: Map<String, Char>?): Char? = m?.get("a")
fun rVal_Char_get(): Char? { val m: Map<String, Char>? = c_Char_get(true); return m?.get("a") }
fun rVar_Char_get(): Char? { var m: Map<String, Char>? = null; m = c_Char_get(true); return m?.get("a") }
fun rProp_Char_get(): Char? = p_Char_get?.get("a")
fun rCall_Char_get(o: Boolean): Char? = c_Char_get(o)?.get("a")
fun iPar_Char_get(m: Map<String, Char>?): Char? = run { m?.get("a") }
fun iProp_Char_get(): Char? = run { p_Char_get?.get("a") }
fun iCall_Char_get(o: Boolean): Char? = libRun { c_Char_get(o)?.get("a") }
fun x_typedVal_Char_get(m: Map<String, Char>?): Char? { val r: Char? = m?.get("a"); return r }
fun x_val_Char_get(m: Map<String, Char>?): Char? { val r = m?.get("a"); return r }
fun x_var_Char_get(m: Map<String, Char>?): Char? { var r: Char? = null; r = m?.get("a"); return r }
fun x_elvis_Char_get(m: Map<String, Char>?): Char = m?.get("a") ?: '\u4e2d'
fun x_elvisOther_Char_get(m: Map<String, Char>?): Any = m?.get("a") ?: "none"
fun x_elvisRet_Char_get(m: Map<String, Char>?): Any { val r = m?.get("a") ?: return "ret"; return r }
fun x_elvisThrow_Char_get(m: Map<String, Char>?): Any = m?.get("a") ?: throw IllegalStateException()
fun x_any_Char_get(m: Map<String, Char>?): Any? = m?.get("a")
fun x_anyVal_Char_get(m: Map<String, Char>?): Any? { val r: Any? = m?.get("a"); return r }
fun x_generic_Char_get(m: Map<String, Char>?): Any? = libId(m?.get("a"))
fun x_genericT_Char_get(m: Map<String, Char>?): Char? = libId<Char>(m?.get("a"))
fun x_list_Char_get(m: Map<String, Char>?): Any? = listOf(m?.get("a"))
fun x_template_Char_get(m: Map<String, Char>?): String = "<${m?.get("a") == null}>"
fun x_smart_Char_get(m: Map<String, Char>?): Any? { val r = m?.get("a"); if (r != null) { val s: Char = r; return s }; return "none" }
fun x_chainLet_Char_get(m: Map<String, Char>?): Any? = m?.get("a")?.let { libId(it) }
fun x_chainLet2_Char_get(m: Map<String, Char>?): Char? = m?.get("a")?.let { x -> m?.get("a")?.let { x } }
fun x_eq_Char_get(m: Map<String, Char>?): Boolean = m?.get("a") == 'x'
fun x_bang_Char_get(m: Map<String, Char>?): Char = m?.get("a")!!
fun x_ifv_Char_get(m: Map<String, Char>?): Char? = if (m === null) null else m?.get("a")
fun x_whenv_Char_get(m: Map<String, Char>?): Any? = when (val r = m?.get("a")) { null -> "none"; 'x' -> r; else -> "other" }
fun x_tryv_Char_get(m: Map<String, Char>?): Char? = try { m?.get("a") } finally { }
fun x_lam_Char_get(m: Map<String, Char>?): Any? { val f = { m?.get("a") }; return f() }
fun x_vararg_Char_get(m: Map<String, Char>?): Any? = listOf<Char?>('\u4e2d', m?.get("a"))
fun x_takeIf_Char_get(m: Map<String, Char>?): Char? = m?.get("a")?.takeIf { it == 'x' }
fun x_box_Char_get(m: Map<String, Char>?): Any? = Box(m?.get("a")).item
fun x_asQ_Char_get(m: Map<String, Char>?): Any? = (m?.get("a") as Any?) as? Char
fun x_text_Char_get(m: Map<String, Char>?): String = "<${m?.get("a") ?: "none"}>"
fun x_arith_Char_get(m: Map<String, Char>?): Any? { val r = m?.get("a") ?: '\u4e2d'; return r+1 }
fun x_arithSmart_Char_get(m: Map<String, Char>?): Any? { val r = m?.get("a"); return if (r != null) r+1 else null }
val p_Char_idx: List<Char>? = listOf('x')
var q_Char_idx: List<Char>? = listOf('x')
fun c_Char_idx(o: Boolean): List<Char>? = if (o) listOf('x') else null
fun rPar_Char_idx(m: List<Char>?): Char? = m?.getOrNull(0)
fun rVal_Char_idx(): Char? { val m: List<Char>? = c_Char_idx(true); return m?.getOrNull(0) }
fun rVar_Char_idx(): Char? { var m: List<Char>? = null; m = c_Char_idx(true); return m?.getOrNull(0) }
fun rProp_Char_idx(): Char? = p_Char_idx?.getOrNull(0)
fun rCall_Char_idx(o: Boolean): Char? = c_Char_idx(o)?.getOrNull(0)
fun iPar_Char_idx(m: List<Char>?): Char? = run { m?.getOrNull(0) }
fun iProp_Char_idx(): Char? = run { p_Char_idx?.getOrNull(0) }
fun iCall_Char_idx(o: Boolean): Char? = libRun { c_Char_idx(o)?.getOrNull(0) }
val p_Char_first: List<Char>? = listOf('x')
var q_Char_first: List<Char>? = listOf('x')
fun c_Char_first(o: Boolean): List<Char>? = if (o) listOf('x') else null
fun rPar_Char_first(m: List<Char>?): Char? = m?.firstOrNull()
fun rVal_Char_first(): Char? { val m: List<Char>? = c_Char_first(true); return m?.firstOrNull() }
fun rVar_Char_first(): Char? { var m: List<Char>? = null; m = c_Char_first(true); return m?.firstOrNull() }
fun rProp_Char_first(): Char? = p_Char_first?.firstOrNull()
fun rCall_Char_first(o: Boolean): Char? = c_Char_first(o)?.firstOrNull()
fun iPar_Char_first(m: List<Char>?): Char? = run { m?.firstOrNull() }
fun iProp_Char_first(): Char? = run { p_Char_first?.firstOrNull() }
fun iCall_Char_first(o: Boolean): Char? = libRun { c_Char_first(o)?.firstOrNull() }
val p_Char_item: Box<Char>? = Box<Char>('x')
var q_Char_item: Box<Char>? = Box<Char>('x')
fun c_Char_item(o: Boolean): Box<Char>? = if (o) Box<Char>('x') else null
fun rPar_Char_item(m: Box<Char>?): Char? = m?.item
fun rVal_Char_item(): Char? { val m: Box<Char>? = c_Char_item(true); return m?.item }
fun rVar_Char_item(): Char? { var m: Box<Char>? = null; m = c_Char_item(true); return m?.item }
fun rProp_Char_item(): Char? = p_Char_item?.item
fun rCall_Char_item(o: Boolean): Char? = c_Char_item(o)?.item
fun iPar_Char_item(m: Box<Char>?): Char? = run { m?.item }
fun iProp_Char_item(): Char? = run { p_Char_item?.item }
fun iCall_Char_item(o: Boolean): Char? = libRun { c_Char_item(o)?.item }
fun x_typedVal_Char_item(m: Box<Char>?): Char? { val r: Char? = m?.item; return r }
fun x_val_Char_item(m: Box<Char>?): Char? { val r = m?.item; return r }
fun x_var_Char_item(m: Box<Char>?): Char? { var r: Char? = null; r = m?.item; return r }
fun x_elvis_Char_item(m: Box<Char>?): Char = m?.item ?: '\u4e2d'
fun x_elvisOther_Char_item(m: Box<Char>?): Any = m?.item ?: "none"
fun x_elvisRet_Char_item(m: Box<Char>?): Any { val r = m?.item ?: return "ret"; return r }
fun x_elvisThrow_Char_item(m: Box<Char>?): Any = m?.item ?: throw IllegalStateException()
fun x_any_Char_item(m: Box<Char>?): Any? = m?.item
fun x_anyVal_Char_item(m: Box<Char>?): Any? { val r: Any? = m?.item; return r }
fun x_generic_Char_item(m: Box<Char>?): Any? = libId(m?.item)
fun x_genericT_Char_item(m: Box<Char>?): Char? = libId<Char>(m?.item)
fun x_list_Char_item(m: Box<Char>?): Any? = listOf(m?.item)
fun x_template_Char_item(m: Box<Char>?): String = "<${m?.item == null}>"
fun x_smart_Char_item(m: Box<Char>?): Any? { val r = m?.item; if (r != null) { val s: Char = r; return s }; return "none" }
fun x_chainLet_Char_item(m: Box<Char>?): Any? = m?.item?.let { libId(it) }
fun x_chainLet2_Char_item(m: Box<Char>?): Char? = m?.item?.let { x -> m?.item?.let { x } }
fun x_eq_Char_item(m: Box<Char>?): Boolean = m?.item == 'x'
fun x_bang_Char_item(m: Box<Char>?): Char = m?.item!!
fun x_ifv_Char_item(m: Box<Char>?): Char? = if (m === null) null else m?.item
fun x_whenv_Char_item(m: Box<Char>?): Any? = when (val r = m?.item) { null -> "none"; 'x' -> r; else -> "other" }
fun x_tryv_Char_item(m: Box<Char>?): Char? = try { m?.item } finally { }
fun x_lam_Char_item(m: Box<Char>?): Any? { val f = { m?.item }; return f() }
fun x_vararg_Char_item(m: Box<Char>?): Any? = listOf<Char?>('\u4e2d', m?.item)
fun x_takeIf_Char_item(m: Box<Char>?): Char? = m?.item?.takeIf { it == 'x' }
fun x_box_Char_item(m: Box<Char>?): Any? = Box(m?.item).item
fun x_asQ_Char_item(m: Box<Char>?): Any? = (m?.item as Any?) as? Char
fun x_text_Char_item(m: Box<Char>?): String = "<${m?.item ?: "none"}>"
fun x_arith_Char_item(m: Box<Char>?): Any? { val r = m?.item ?: '\u4e2d'; return r+1 }
fun x_arithSmart_Char_item(m: Box<Char>?): Any? { val r = m?.item; return if (r != null) r+1 else null }
val p_Char_slot: Box<Char>? = Box<Char>('x')
var q_Char_slot: Box<Char>? = Box<Char>('x')
fun c_Char_slot(o: Boolean): Box<Char>? = if (o) Box<Char>('x') else null
fun rPar_Char_slot(m: Box<Char>?): Char? = m?.slot
fun rVal_Char_slot(): Char? { val m: Box<Char>? = c_Char_slot(true); return m?.slot }
fun rVar_Char_slot(): Char? { var m: Box<Char>? = null; m = c_Char_slot(true); return m?.slot }
fun rProp_Char_slot(): Char? = p_Char_slot?.slot
fun rCall_Char_slot(o: Boolean): Char? = c_Char_slot(o)?.slot
fun iPar_Char_slot(m: Box<Char>?): Char? = run { m?.slot }
fun iProp_Char_slot(): Char? = run { p_Char_slot?.slot }
fun iCall_Char_slot(o: Boolean): Char? = libRun { c_Char_slot(o)?.slot }
val p_Char_fn: Box<Char>? = Box<Char>('x')
var q_Char_fn: Box<Char>? = Box<Char>('x')
fun c_Char_fn(o: Boolean): Box<Char>? = if (o) Box<Char>('x') else null
fun rPar_Char_fn(m: Box<Char>?): Char? = m?.get()
fun rVal_Char_fn(): Char? { val m: Box<Char>? = c_Char_fn(true); return m?.get() }
fun rVar_Char_fn(): Char? { var m: Box<Char>? = null; m = c_Char_fn(true); return m?.get() }
fun rProp_Char_fn(): Char? = p_Char_fn?.get()
fun rCall_Char_fn(o: Boolean): Char? = c_Char_fn(o)?.get()
fun iPar_Char_fn(m: Box<Char>?): Char? = run { m?.get() }
fun iProp_Char_fn(): Char? = run { p_Char_fn?.get() }
fun iCall_Char_fn(o: Boolean): Char? = libRun { c_Char_fn(o)?.get() }
val p_Char_put: MutableMap<String, Char>? = mutableMapOf("a" to 'x')
var q_Char_put: MutableMap<String, Char>? = mutableMapOf("a" to 'x')
fun c_Char_put(o: Boolean): MutableMap<String, Char>? = if (o) mutableMapOf("a" to 'x') else null
fun rPar_Char_put(m: MutableMap<String, Char>?): Char? = m?.put("a", '\u4e2d')
fun rVal_Char_put(): Char? { val m: MutableMap<String, Char>? = c_Char_put(true); return m?.put("a", '\u4e2d') }
fun rVar_Char_put(): Char? { var m: MutableMap<String, Char>? = null; m = c_Char_put(true); return m?.put("a", '\u4e2d') }
fun rProp_Char_put(): Char? = p_Char_put?.put("a", '\u4e2d')
fun rCall_Char_put(o: Boolean): Char? = c_Char_put(o)?.put("a", '\u4e2d')
fun iPar_Char_put(m: MutableMap<String, Char>?): Char? = run { m?.put("a", '\u4e2d') }
fun iProp_Char_put(): Char? = run { p_Char_put?.put("a", '\u4e2d') }
fun iCall_Char_put(o: Boolean): Char? = libRun { c_Char_put(o)?.put("a", '\u4e2d') }
fun <R> Char_ext(x: R): R? = x
fun Char.e_Char(): Char? = libId(this)
fun vr_Char(a: Char?): Char? = a?.e_Char()
fun vl_Char(a: Char?): Char? = a?.let { libId(it) }
fun vh_Char(a: Char?): Int? = a?.let { 1 }
fun lg_Char(m: Map<String, Char>?): Char? = libGet(m, "a")
fun lo_Char(a: Char?): Char = a.libOr { '\u4e2d' }
fun el_Char_same(a: Char?): Any? = a ?: '\u4e2d'
fun el_Char_txt(a: Char?): Any? = a ?: "none"
fun el_Char_lng(a: Char?): Any? = a ?: 4294967296L
fun el_Char_dbl(a: Char?): Any? = a ?: 1.5
fun el_Char_int(a: Char?): Any? = a ?: 7
fun el_Char_bool(a: Char?): Any? = a ?: true
fun el_Char_null(a: Char?): Any? = a ?: null
fun el_Char_list(a: Char?): Any? = a ?: listOf(1)
fun el_Char_en(a: Char?): Any? = a ?: Level.A
fun en_Char(a: Char?, b: Char?): Char? = a ?: b
fun e3_Char(a: Char?, b: Char?): Char = a ?: b ?: '\u4e2d'
fun ega_Char(a: Char?, m: Map<String, Char>): Char? = a ?: m["a"]
fun esm_Char(a: Char?, b: Char?): Char { if (b != null) return a ?: b; return '\u4e2d' }
fun esa_Char(a: Any?, b: Char?): Any? = if (a is Char?) a ?: b else 1
fun er_Char(a: Char?): Any? { val x = a ?: return "r"; return x }
fun et_Char(a: Char?): Char = a ?: throw IllegalStateException()
fun ei_Char(a: Char?, b: Char?): Any? = libId(run { a ?: b })
fun ev_Char(a: Char?): Char? = a ?: run { null }
fun ek_Char(a: Char?): Char? = a ?: '\u4e2d'.takeIf { it == 'x' }
fun eb_Char(a: Char?): Char = a!!
fun ebg_Char(m: Map<String, Char>): Char = m["a"]!!
fun ebi_Char(m: Map<String, Char>): Any? = run { m["a"]!! }
fun ec_Char(a: Any?): Char? = a as? Char
fun ece_Char(a: Any?): Any = a as? Char ?: "none"
fun ji_Char(c: Boolean, m: Map<String, Char>): Char? = if (c) m["a"] else null
fun jj_Char(c: Boolean, a: Char?): Any? = if (c) a else "none"
fun jw_Char(c: Int, m: Map<String, Char>, a: Char?): Any? = run { when (c) { 0 -> m["a"]; 1 -> a; 2 -> '\u4e2d'; 3 -> null; else -> "t" } }
fun jt_Char(m: Map<String, Char>): Char? = try { m["a"] } catch (e: Exception) { null }
class G_Char(val b: Box<Char>?, var n: Char?) { fun a(): Char? = b?.item; fun s(): Char? = n ?: b?.item; fun d() = b?.orElse('\u4e2d') }
val p_ULong_get: Map<String, ULong>? = mapOf("a" to 18446744073709551615uL)
var q_ULong_get: Map<String, ULong>? = mapOf("a" to 18446744073709551615uL)
fun c_ULong_get(o: Boolean): Map<String, ULong>? = if (o) mapOf("a" to 18446744073709551615uL) else null
fun rPar_ULong_get(m: Map<String, ULong>?): ULong? = m?.get("a")
fun rVal_ULong_get(): ULong? { val m: Map<String, ULong>? = c_ULong_get(true); return m?.get("a") }
fun rVar_ULong_get(): ULong? { var m: Map<String, ULong>? = null; m = c_ULong_get(true); return m?.get("a") }
fun rProp_ULong_get(): ULong? = p_ULong_get?.get("a")
fun rCall_ULong_get(o: Boolean): ULong? = c_ULong_get(o)?.get("a")
fun iPar_ULong_get(m: Map<String, ULong>?): ULong? = run { m?.get("a") }
fun iProp_ULong_get(): ULong? = run { p_ULong_get?.get("a") }
fun iCall_ULong_get(o: Boolean): ULong? = libRun { c_ULong_get(o)?.get("a") }
fun x_typedVal_ULong_get(m: Map<String, ULong>?): ULong? { val r: ULong? = m?.get("a"); return r }
fun x_val_ULong_get(m: Map<String, ULong>?): ULong? { val r = m?.get("a"); return r }
fun x_var_ULong_get(m: Map<String, ULong>?): ULong? { var r: ULong? = null; r = m?.get("a"); return r }
fun x_elvis_ULong_get(m: Map<String, ULong>?): ULong = m?.get("a") ?: 9uL
fun x_elvisOther_ULong_get(m: Map<String, ULong>?): Any = m?.get("a") ?: "none"
fun x_elvisRet_ULong_get(m: Map<String, ULong>?): Any { val r = m?.get("a") ?: return "ret"; return r }
fun x_elvisThrow_ULong_get(m: Map<String, ULong>?): Any = m?.get("a") ?: throw IllegalStateException()
fun x_any_ULong_get(m: Map<String, ULong>?): Any? = m?.get("a")
fun x_anyVal_ULong_get(m: Map<String, ULong>?): Any? { val r: Any? = m?.get("a"); return r }
fun x_generic_ULong_get(m: Map<String, ULong>?): Any? = libId(m?.get("a"))
fun x_genericT_ULong_get(m: Map<String, ULong>?): ULong? = libId<ULong>(m?.get("a"))
fun x_list_ULong_get(m: Map<String, ULong>?): Any? = listOf(m?.get("a"))
fun x_template_ULong_get(m: Map<String, ULong>?): String = "<${m?.get("a") == null}>"
fun x_smart_ULong_get(m: Map<String, ULong>?): Any? { val r = m?.get("a"); if (r != null) { val s: ULong = r; return s }; return "none" }
fun x_chainLet_ULong_get(m: Map<String, ULong>?): Any? = m?.get("a")?.let { libId(it) }
fun x_chainLet2_ULong_get(m: Map<String, ULong>?): ULong? = m?.get("a")?.let { x -> m?.get("a")?.let { x } }
fun x_eq_ULong_get(m: Map<String, ULong>?): Boolean = m?.get("a") == 18446744073709551615uL
fun x_bang_ULong_get(m: Map<String, ULong>?): ULong = m?.get("a")!!
fun x_ifv_ULong_get(m: Map<String, ULong>?): ULong? = if (m === null) null else m?.get("a")
fun x_whenv_ULong_get(m: Map<String, ULong>?): Any? = when (val r = m?.get("a")) { null -> "none"; 18446744073709551615uL -> r; else -> "other" }
fun x_tryv_ULong_get(m: Map<String, ULong>?): ULong? = try { m?.get("a") } finally { }
fun x_lam_ULong_get(m: Map<String, ULong>?): Any? { val f = { m?.get("a") }; return f() }
fun x_vararg_ULong_get(m: Map<String, ULong>?): Any? = listOf<ULong?>(9uL, m?.get("a"))
fun x_takeIf_ULong_get(m: Map<String, ULong>?): ULong? = m?.get("a")?.takeIf { it == 18446744073709551615uL }
fun x_box_ULong_get(m: Map<String, ULong>?): Any? = Box(m?.get("a")).item
fun x_asQ_ULong_get(m: Map<String, ULong>?): Any? = (m?.get("a") as Any?) as? ULong
fun x_text_ULong_get(m: Map<String, ULong>?): String = "<${m?.get("a") ?: "none"}>"
fun x_arith_ULong_get(m: Map<String, ULong>?): Any? { val r = m?.get("a") ?: 9uL; return r-1uL }
fun x_arithSmart_ULong_get(m: Map<String, ULong>?): Any? { val r = m?.get("a"); return if (r != null) r-1uL else null }
val p_ULong_idx: List<ULong>? = listOf(18446744073709551615uL)
var q_ULong_idx: List<ULong>? = listOf(18446744073709551615uL)
fun c_ULong_idx(o: Boolean): List<ULong>? = if (o) listOf(18446744073709551615uL) else null
fun rPar_ULong_idx(m: List<ULong>?): ULong? = m?.getOrNull(0)
fun rVal_ULong_idx(): ULong? { val m: List<ULong>? = c_ULong_idx(true); return m?.getOrNull(0) }
fun rVar_ULong_idx(): ULong? { var m: List<ULong>? = null; m = c_ULong_idx(true); return m?.getOrNull(0) }
fun rProp_ULong_idx(): ULong? = p_ULong_idx?.getOrNull(0)
fun rCall_ULong_idx(o: Boolean): ULong? = c_ULong_idx(o)?.getOrNull(0)
fun iPar_ULong_idx(m: List<ULong>?): ULong? = run { m?.getOrNull(0) }
fun iProp_ULong_idx(): ULong? = run { p_ULong_idx?.getOrNull(0) }
fun iCall_ULong_idx(o: Boolean): ULong? = libRun { c_ULong_idx(o)?.getOrNull(0) }
val p_ULong_first: List<ULong>? = listOf(18446744073709551615uL)
var q_ULong_first: List<ULong>? = listOf(18446744073709551615uL)
fun c_ULong_first(o: Boolean): List<ULong>? = if (o) listOf(18446744073709551615uL) else null
fun rPar_ULong_first(m: List<ULong>?): ULong? = m?.firstOrNull()
fun rVal_ULong_first(): ULong? { val m: List<ULong>? = c_ULong_first(true); return m?.firstOrNull() }
fun rVar_ULong_first(): ULong? { var m: List<ULong>? = null; m = c_ULong_first(true); return m?.firstOrNull() }
fun rProp_ULong_first(): ULong? = p_ULong_first?.firstOrNull()
fun rCall_ULong_first(o: Boolean): ULong? = c_ULong_first(o)?.firstOrNull()
fun iPar_ULong_first(m: List<ULong>?): ULong? = run { m?.firstOrNull() }
fun iProp_ULong_first(): ULong? = run { p_ULong_first?.firstOrNull() }
fun iCall_ULong_first(o: Boolean): ULong? = libRun { c_ULong_first(o)?.firstOrNull() }
val p_ULong_item: Box<ULong>? = Box<ULong>(18446744073709551615uL)
var q_ULong_item: Box<ULong>? = Box<ULong>(18446744073709551615uL)
fun c_ULong_item(o: Boolean): Box<ULong>? = if (o) Box<ULong>(18446744073709551615uL) else null
fun rPar_ULong_item(m: Box<ULong>?): ULong? = m?.item
fun rVal_ULong_item(): ULong? { val m: Box<ULong>? = c_ULong_item(true); return m?.item }
fun rVar_ULong_item(): ULong? { var m: Box<ULong>? = null; m = c_ULong_item(true); return m?.item }
fun rProp_ULong_item(): ULong? = p_ULong_item?.item
fun rCall_ULong_item(o: Boolean): ULong? = c_ULong_item(o)?.item
fun iPar_ULong_item(m: Box<ULong>?): ULong? = run { m?.item }
fun iProp_ULong_item(): ULong? = run { p_ULong_item?.item }
fun iCall_ULong_item(o: Boolean): ULong? = libRun { c_ULong_item(o)?.item }
fun x_typedVal_ULong_item(m: Box<ULong>?): ULong? { val r: ULong? = m?.item; return r }
fun x_val_ULong_item(m: Box<ULong>?): ULong? { val r = m?.item; return r }
fun x_var_ULong_item(m: Box<ULong>?): ULong? { var r: ULong? = null; r = m?.item; return r }
fun x_elvis_ULong_item(m: Box<ULong>?): ULong = m?.item ?: 9uL
fun x_elvisOther_ULong_item(m: Box<ULong>?): Any = m?.item ?: "none"
fun x_elvisRet_ULong_item(m: Box<ULong>?): Any { val r = m?.item ?: return "ret"; return r }
fun x_elvisThrow_ULong_item(m: Box<ULong>?): Any = m?.item ?: throw IllegalStateException()
fun x_any_ULong_item(m: Box<ULong>?): Any? = m?.item
fun x_anyVal_ULong_item(m: Box<ULong>?): Any? { val r: Any? = m?.item; return r }
fun x_generic_ULong_item(m: Box<ULong>?): Any? = libId(m?.item)
fun x_genericT_ULong_item(m: Box<ULong>?): ULong? = libId<ULong>(m?.item)
fun x_list_ULong_item(m: Box<ULong>?): Any? = listOf(m?.item)
fun x_template_ULong_item(m: Box<ULong>?): String = "<${m?.item == null}>"
fun x_smart_ULong_item(m: Box<ULong>?): Any? { val r = m?.item; if (r != null) { val s: ULong = r; return s }; return "none" }
fun x_chainLet_ULong_item(m: Box<ULong>?): Any? = m?.item?.let { libId(it) }
fun x_chainLet2_ULong_item(m: Box<ULong>?): ULong? = m?.item?.let { x -> m?.item?.let { x } }
fun x_eq_ULong_item(m: Box<ULong>?): Boolean = m?.item == 18446744073709551615uL
fun x_bang_ULong_item(m: Box<ULong>?): ULong = m?.item!!
fun x_ifv_ULong_item(m: Box<ULong>?): ULong? = if (m === null) null else m?.item
fun x_whenv_ULong_item(m: Box<ULong>?): Any? = when (val r = m?.item) { null -> "none"; 18446744073709551615uL -> r; else -> "other" }
fun x_tryv_ULong_item(m: Box<ULong>?): ULong? = try { m?.item } finally { }
fun x_lam_ULong_item(m: Box<ULong>?): Any? { val f = { m?.item }; return f() }
fun x_vararg_ULong_item(m: Box<ULong>?): Any? = listOf<ULong?>(9uL, m?.item)
fun x_takeIf_ULong_item(m: Box<ULong>?): ULong? = m?.item?.takeIf { it == 18446744073709551615uL }
fun x_box_ULong_item(m: Box<ULong>?): Any? = Box(m?.item).item
fun x_asQ_ULong_item(m: Box<ULong>?): Any? = (m?.item as Any?) as? ULong
fun x_text_ULong_item(m: Box<ULong>?): String = "<${m?.item ?: "none"}>"
fun x_arith_ULong_item(m: Box<ULong>?): Any? { val r = m?.item ?: 9uL; return r-1uL }
fun x_arithSmart_ULong_item(m: Box<ULong>?): Any? { val r = m?.item; return if (r != null) r-1uL else null }
val p_ULong_slot: Box<ULong>? = Box<ULong>(18446744073709551615uL)
var q_ULong_slot: Box<ULong>? = Box<ULong>(18446744073709551615uL)
fun c_ULong_slot(o: Boolean): Box<ULong>? = if (o) Box<ULong>(18446744073709551615uL) else null
fun rPar_ULong_slot(m: Box<ULong>?): ULong? = m?.slot
fun rVal_ULong_slot(): ULong? { val m: Box<ULong>? = c_ULong_slot(true); return m?.slot }
fun rVar_ULong_slot(): ULong? { var m: Box<ULong>? = null; m = c_ULong_slot(true); return m?.slot }
fun rProp_ULong_slot(): ULong? = p_ULong_slot?.slot
fun rCall_ULong_slot(o: Boolean): ULong? = c_ULong_slot(o)?.slot
fun iPar_ULong_slot(m: Box<ULong>?): ULong? = run { m?.slot }
fun iProp_ULong_slot(): ULong? = run { p_ULong_slot?.slot }
fun iCall_ULong_slot(o: Boolean): ULong? = libRun { c_ULong_slot(o)?.slot }
val p_ULong_fn: Box<ULong>? = Box<ULong>(18446744073709551615uL)
var q_ULong_fn: Box<ULong>? = Box<ULong>(18446744073709551615uL)
fun c_ULong_fn(o: Boolean): Box<ULong>? = if (o) Box<ULong>(18446744073709551615uL) else null
fun rPar_ULong_fn(m: Box<ULong>?): ULong? = m?.get()
fun rVal_ULong_fn(): ULong? { val m: Box<ULong>? = c_ULong_fn(true); return m?.get() }
fun rVar_ULong_fn(): ULong? { var m: Box<ULong>? = null; m = c_ULong_fn(true); return m?.get() }
fun rProp_ULong_fn(): ULong? = p_ULong_fn?.get()
fun rCall_ULong_fn(o: Boolean): ULong? = c_ULong_fn(o)?.get()
fun iPar_ULong_fn(m: Box<ULong>?): ULong? = run { m?.get() }
fun iProp_ULong_fn(): ULong? = run { p_ULong_fn?.get() }
fun iCall_ULong_fn(o: Boolean): ULong? = libRun { c_ULong_fn(o)?.get() }
val p_ULong_put: MutableMap<String, ULong>? = mutableMapOf("a" to 18446744073709551615uL)
var q_ULong_put: MutableMap<String, ULong>? = mutableMapOf("a" to 18446744073709551615uL)
fun c_ULong_put(o: Boolean): MutableMap<String, ULong>? = if (o) mutableMapOf("a" to 18446744073709551615uL) else null
fun rPar_ULong_put(m: MutableMap<String, ULong>?): ULong? = m?.put("a", 9uL)
fun rVal_ULong_put(): ULong? { val m: MutableMap<String, ULong>? = c_ULong_put(true); return m?.put("a", 9uL) }
fun rVar_ULong_put(): ULong? { var m: MutableMap<String, ULong>? = null; m = c_ULong_put(true); return m?.put("a", 9uL) }
fun rProp_ULong_put(): ULong? = p_ULong_put?.put("a", 9uL)
fun rCall_ULong_put(o: Boolean): ULong? = c_ULong_put(o)?.put("a", 9uL)
fun iPar_ULong_put(m: MutableMap<String, ULong>?): ULong? = run { m?.put("a", 9uL) }
fun iProp_ULong_put(): ULong? = run { p_ULong_put?.put("a", 9uL) }
fun iCall_ULong_put(o: Boolean): ULong? = libRun { c_ULong_put(o)?.put("a", 9uL) }
fun <R> ULong_ext(x: R): R? = x
fun ULong.e_ULong(): ULong? = libId(this)
fun vr_ULong(a: ULong?): ULong? = a?.e_ULong()
fun vl_ULong(a: ULong?): ULong? = a?.let { libId(it) }
fun vh_ULong(a: ULong?): Int? = a?.let { 1 }
fun lg_ULong(m: Map<String, ULong>?): ULong? = libGet(m, "a")
fun lo_ULong(a: ULong?): ULong = a.libOr { 9uL }
fun el_ULong_same(a: ULong?): Any? = a ?: 9uL
fun el_ULong_txt(a: ULong?): Any? = a ?: "none"
fun el_ULong_lng(a: ULong?): Any? = a ?: 4294967296L
fun el_ULong_dbl(a: ULong?): Any? = a ?: 1.5
fun el_ULong_int(a: ULong?): Any? = a ?: 7
fun el_ULong_bool(a: ULong?): Any? = a ?: true
fun el_ULong_null(a: ULong?): Any? = a ?: null
fun el_ULong_list(a: ULong?): Any? = a ?: listOf(1)
fun el_ULong_en(a: ULong?): Any? = a ?: Level.A
fun en_ULong(a: ULong?, b: ULong?): ULong? = a ?: b
fun e3_ULong(a: ULong?, b: ULong?): ULong = a ?: b ?: 9uL
fun ega_ULong(a: ULong?, m: Map<String, ULong>): ULong? = a ?: m["a"]
fun esm_ULong(a: ULong?, b: ULong?): ULong { if (b != null) return a ?: b; return 9uL }
fun esa_ULong(a: Any?, b: ULong?): Any? = if (a is ULong?) a ?: b else 1
fun er_ULong(a: ULong?): Any? { val x = a ?: return "r"; return x }
fun et_ULong(a: ULong?): ULong = a ?: throw IllegalStateException()
fun ei_ULong(a: ULong?, b: ULong?): Any? = libId(run { a ?: b })
fun ev_ULong(a: ULong?): ULong? = a ?: run { null }
fun ek_ULong(a: ULong?): ULong? = a ?: 9uL.takeIf { it == 18446744073709551615uL }
fun eb_ULong(a: ULong?): ULong = a!!
fun ebg_ULong(m: Map<String, ULong>): ULong = m["a"]!!
fun ebi_ULong(m: Map<String, ULong>): Any? = run { m["a"]!! }
fun ec_ULong(a: Any?): ULong? = a as? ULong
fun ece_ULong(a: Any?): Any = a as? ULong ?: "none"
fun ji_ULong(c: Boolean, m: Map<String, ULong>): ULong? = if (c) m["a"] else null
fun jj_ULong(c: Boolean, a: ULong?): Any? = if (c) a else "none"
fun jw_ULong(c: Int, m: Map<String, ULong>, a: ULong?): Any? = run { when (c) { 0 -> m["a"]; 1 -> a; 2 -> 9uL; 3 -> null; else -> "t" } }
fun jt_ULong(m: Map<String, ULong>): ULong? = try { m["a"] } catch (e: Exception) { null }
class G_ULong(val b: Box<ULong>?, var n: ULong?) { fun a(): ULong? = b?.item; fun s(): ULong? = n ?: b?.item; fun d() = b?.orElse(9uL) }
val p_Str_get: Map<String, String>? = mapOf("a" to "v")
var q_Str_get: Map<String, String>? = mapOf("a" to "v")
fun c_Str_get(o: Boolean): Map<String, String>? = if (o) mapOf("a" to "v") else null
fun rPar_Str_get(m: Map<String, String>?): String? = m?.get("a")
fun rVal_Str_get(): String? { val m: Map<String, String>? = c_Str_get(true); return m?.get("a") }
fun rVar_Str_get(): String? { var m: Map<String, String>? = null; m = c_Str_get(true); return m?.get("a") }
fun rProp_Str_get(): String? = p_Str_get?.get("a")
fun rCall_Str_get(o: Boolean): String? = c_Str_get(o)?.get("a")
fun iPar_Str_get(m: Map<String, String>?): String? = run { m?.get("a") }
fun iProp_Str_get(): String? = run { p_Str_get?.get("a") }
fun iCall_Str_get(o: Boolean): String? = libRun { c_Str_get(o)?.get("a") }
fun x_typedVal_Str_get(m: Map<String, String>?): String? { val r: String? = m?.get("a"); return r }
fun x_val_Str_get(m: Map<String, String>?): String? { val r = m?.get("a"); return r }
fun x_var_Str_get(m: Map<String, String>?): String? { var r: String? = null; r = m?.get("a"); return r }
fun x_elvis_Str_get(m: Map<String, String>?): String = m?.get("a") ?: "w"
fun x_elvisOther_Str_get(m: Map<String, String>?): Any = m?.get("a") ?: "none"
fun x_elvisRet_Str_get(m: Map<String, String>?): Any { val r = m?.get("a") ?: return "ret"; return r }
fun x_elvisThrow_Str_get(m: Map<String, String>?): Any = m?.get("a") ?: throw IllegalStateException()
fun x_any_Str_get(m: Map<String, String>?): Any? = m?.get("a")
fun x_anyVal_Str_get(m: Map<String, String>?): Any? { val r: Any? = m?.get("a"); return r }
fun x_generic_Str_get(m: Map<String, String>?): Any? = libId(m?.get("a"))
fun x_genericT_Str_get(m: Map<String, String>?): String? = libId<String>(m?.get("a"))
fun x_list_Str_get(m: Map<String, String>?): Any? = listOf(m?.get("a"))
fun x_template_Str_get(m: Map<String, String>?): String = "<${m?.get("a") == null}>"
fun x_smart_Str_get(m: Map<String, String>?): Any? { val r = m?.get("a"); if (r != null) { val s: String = r; return s }; return "none" }
fun x_chainLet_Str_get(m: Map<String, String>?): Any? = m?.get("a")?.let { libId(it) }
fun x_chainLet2_Str_get(m: Map<String, String>?): String? = m?.get("a")?.let { x -> m?.get("a")?.let { x } }
fun x_eq_Str_get(m: Map<String, String>?): Boolean = m?.get("a") == "v"
fun x_bang_Str_get(m: Map<String, String>?): String = m?.get("a")!!
fun x_ifv_Str_get(m: Map<String, String>?): String? = if (m === null) null else m?.get("a")
fun x_whenv_Str_get(m: Map<String, String>?): Any? = when (val r = m?.get("a")) { null -> "none"; "v" -> r; else -> "other" }
fun x_tryv_Str_get(m: Map<String, String>?): String? = try { m?.get("a") } finally { }
fun x_lam_Str_get(m: Map<String, String>?): Any? { val f = { m?.get("a") }; return f() }
fun x_vararg_Str_get(m: Map<String, String>?): Any? = listOf<String?>("w", m?.get("a"))
fun x_takeIf_Str_get(m: Map<String, String>?): String? = m?.get("a")?.takeIf { it == "v" }
fun x_box_Str_get(m: Map<String, String>?): Any? = Box(m?.get("a")).item
fun x_asQ_Str_get(m: Map<String, String>?): Any? = (m?.get("a") as Any?) as? String
fun x_text_Str_get(m: Map<String, String>?): String = "<${m?.get("a") ?: "none"}>"
fun x_arith_Str_get(m: Map<String, String>?): Any? { val r = m?.get("a") ?: "w"; return r+"!" }
fun x_arithSmart_Str_get(m: Map<String, String>?): Any? { val r = m?.get("a"); return if (r != null) r+"!" else null }
val p_Str_idx: List<String>? = listOf("v")
var q_Str_idx: List<String>? = listOf("v")
fun c_Str_idx(o: Boolean): List<String>? = if (o) listOf("v") else null
fun rPar_Str_idx(m: List<String>?): String? = m?.getOrNull(0)
fun rVal_Str_idx(): String? { val m: List<String>? = c_Str_idx(true); return m?.getOrNull(0) }
fun rVar_Str_idx(): String? { var m: List<String>? = null; m = c_Str_idx(true); return m?.getOrNull(0) }
fun rProp_Str_idx(): String? = p_Str_idx?.getOrNull(0)
fun rCall_Str_idx(o: Boolean): String? = c_Str_idx(o)?.getOrNull(0)
fun iPar_Str_idx(m: List<String>?): String? = run { m?.getOrNull(0) }
fun iProp_Str_idx(): String? = run { p_Str_idx?.getOrNull(0) }
fun iCall_Str_idx(o: Boolean): String? = libRun { c_Str_idx(o)?.getOrNull(0) }
val p_Str_first: List<String>? = listOf("v")
var q_Str_first: List<String>? = listOf("v")
fun c_Str_first(o: Boolean): List<String>? = if (o) listOf("v") else null
fun rPar_Str_first(m: List<String>?): String? = m?.firstOrNull()
fun rVal_Str_first(): String? { val m: List<String>? = c_Str_first(true); return m?.firstOrNull() }
fun rVar_Str_first(): String? { var m: List<String>? = null; m = c_Str_first(true); return m?.firstOrNull() }
fun rProp_Str_first(): String? = p_Str_first?.firstOrNull()
fun rCall_Str_first(o: Boolean): String? = c_Str_first(o)?.firstOrNull()
fun iPar_Str_first(m: List<String>?): String? = run { m?.firstOrNull() }
fun iProp_Str_first(): String? = run { p_Str_first?.firstOrNull() }
fun iCall_Str_first(o: Boolean): String? = libRun { c_Str_first(o)?.firstOrNull() }
val p_Str_item: Box<String>? = Box<String>("v")
var q_Str_item: Box<String>? = Box<String>("v")
fun c_Str_item(o: Boolean): Box<String>? = if (o) Box<String>("v") else null
fun rPar_Str_item(m: Box<String>?): String? = m?.item
fun rVal_Str_item(): String? { val m: Box<String>? = c_Str_item(true); return m?.item }
fun rVar_Str_item(): String? { var m: Box<String>? = null; m = c_Str_item(true); return m?.item }
fun rProp_Str_item(): String? = p_Str_item?.item
fun rCall_Str_item(o: Boolean): String? = c_Str_item(o)?.item
fun iPar_Str_item(m: Box<String>?): String? = run { m?.item }
fun iProp_Str_item(): String? = run { p_Str_item?.item }
fun iCall_Str_item(o: Boolean): String? = libRun { c_Str_item(o)?.item }
fun x_typedVal_Str_item(m: Box<String>?): String? { val r: String? = m?.item; return r }
fun x_val_Str_item(m: Box<String>?): String? { val r = m?.item; return r }
fun x_var_Str_item(m: Box<String>?): String? { var r: String? = null; r = m?.item; return r }
fun x_elvis_Str_item(m: Box<String>?): String = m?.item ?: "w"
fun x_elvisOther_Str_item(m: Box<String>?): Any = m?.item ?: "none"
fun x_elvisRet_Str_item(m: Box<String>?): Any { val r = m?.item ?: return "ret"; return r }
fun x_elvisThrow_Str_item(m: Box<String>?): Any = m?.item ?: throw IllegalStateException()
fun x_any_Str_item(m: Box<String>?): Any? = m?.item
fun x_anyVal_Str_item(m: Box<String>?): Any? { val r: Any? = m?.item; return r }
fun x_generic_Str_item(m: Box<String>?): Any? = libId(m?.item)
fun x_genericT_Str_item(m: Box<String>?): String? = libId<String>(m?.item)
fun x_list_Str_item(m: Box<String>?): Any? = listOf(m?.item)
fun x_template_Str_item(m: Box<String>?): String = "<${m?.item == null}>"
fun x_smart_Str_item(m: Box<String>?): Any? { val r = m?.item; if (r != null) { val s: String = r; return s }; return "none" }
fun x_chainLet_Str_item(m: Box<String>?): Any? = m?.item?.let { libId(it) }
fun x_chainLet2_Str_item(m: Box<String>?): String? = m?.item?.let { x -> m?.item?.let { x } }
fun x_eq_Str_item(m: Box<String>?): Boolean = m?.item == "v"
fun x_bang_Str_item(m: Box<String>?): String = m?.item!!
fun x_ifv_Str_item(m: Box<String>?): String? = if (m === null) null else m?.item
fun x_whenv_Str_item(m: Box<String>?): Any? = when (val r = m?.item) { null -> "none"; "v" -> r; else -> "other" }
fun x_tryv_Str_item(m: Box<String>?): String? = try { m?.item } finally { }
fun x_lam_Str_item(m: Box<String>?): Any? { val f = { m?.item }; return f() }
fun x_vararg_Str_item(m: Box<String>?): Any? = listOf<String?>("w", m?.item)
fun x_takeIf_Str_item(m: Box<String>?): String? = m?.item?.takeIf { it == "v" }
fun x_box_Str_item(m: Box<String>?): Any? = Box(m?.item).item
fun x_asQ_Str_item(m: Box<String>?): Any? = (m?.item as Any?) as? String
fun x_text_Str_item(m: Box<String>?): String = "<${m?.item ?: "none"}>"
fun x_arith_Str_item(m: Box<String>?): Any? { val r = m?.item ?: "w"; return r+"!" }
fun x_arithSmart_Str_item(m: Box<String>?): Any? { val r = m?.item; return if (r != null) r+"!" else null }
val p_Str_slot: Box<String>? = Box<String>("v")
var q_Str_slot: Box<String>? = Box<String>("v")
fun c_Str_slot(o: Boolean): Box<String>? = if (o) Box<String>("v") else null
fun rPar_Str_slot(m: Box<String>?): String? = m?.slot
fun rVal_Str_slot(): String? { val m: Box<String>? = c_Str_slot(true); return m?.slot }
fun rVar_Str_slot(): String? { var m: Box<String>? = null; m = c_Str_slot(true); return m?.slot }
fun rProp_Str_slot(): String? = p_Str_slot?.slot
fun rCall_Str_slot(o: Boolean): String? = c_Str_slot(o)?.slot
fun iPar_Str_slot(m: Box<String>?): String? = run { m?.slot }
fun iProp_Str_slot(): String? = run { p_Str_slot?.slot }
fun iCall_Str_slot(o: Boolean): String? = libRun { c_Str_slot(o)?.slot }
val p_Str_fn: Box<String>? = Box<String>("v")
var q_Str_fn: Box<String>? = Box<String>("v")
fun c_Str_fn(o: Boolean): Box<String>? = if (o) Box<String>("v") else null
fun rPar_Str_fn(m: Box<String>?): String? = m?.get()
fun rVal_Str_fn(): String? { val m: Box<String>? = c_Str_fn(true); return m?.get() }
fun rVar_Str_fn(): String? { var m: Box<String>? = null; m = c_Str_fn(true); return m?.get() }
fun rProp_Str_fn(): String? = p_Str_fn?.get()
fun rCall_Str_fn(o: Boolean): String? = c_Str_fn(o)?.get()
fun iPar_Str_fn(m: Box<String>?): String? = run { m?.get() }
fun iProp_Str_fn(): String? = run { p_Str_fn?.get() }
fun iCall_Str_fn(o: Boolean): String? = libRun { c_Str_fn(o)?.get() }
val p_Str_put: MutableMap<String, String>? = mutableMapOf("a" to "v")
var q_Str_put: MutableMap<String, String>? = mutableMapOf("a" to "v")
fun c_Str_put(o: Boolean): MutableMap<String, String>? = if (o) mutableMapOf("a" to "v") else null
fun rPar_Str_put(m: MutableMap<String, String>?): String? = m?.put("a", "w")
fun rVal_Str_put(): String? { val m: MutableMap<String, String>? = c_Str_put(true); return m?.put("a", "w") }
fun rVar_Str_put(): String? { var m: MutableMap<String, String>? = null; m = c_Str_put(true); return m?.put("a", "w") }
fun rProp_Str_put(): String? = p_Str_put?.put("a", "w")
fun rCall_Str_put(o: Boolean): String? = c_Str_put(o)?.put("a", "w")
fun iPar_Str_put(m: MutableMap<String, String>?): String? = run { m?.put("a", "w") }
fun iProp_Str_put(): String? = run { p_Str_put?.put("a", "w") }
fun iCall_Str_put(o: Boolean): String? = libRun { c_Str_put(o)?.put("a", "w") }
fun <R> Str_ext(x: R): R? = x
fun String.e_Str(): String? = libId(this)
fun vr_Str(a: String?): String? = a?.e_Str()
fun vl_Str(a: String?): String? = a?.let { libId(it) }
fun vh_Str(a: String?): Int? = a?.let { 1 }
fun lg_Str(m: Map<String, String>?): String? = libGet(m, "a")
fun lo_Str(a: String?): String = a.libOr { "w" }
fun el_Str_same(a: String?): Any? = a ?: "w"
fun el_Str_txt(a: String?): Any? = a ?: "none"
fun el_Str_lng(a: String?): Any? = a ?: 4294967296L
fun el_Str_dbl(a: String?): Any? = a ?: 1.5
fun el_Str_int(a: String?): Any? = a ?: 7
fun el_Str_bool(a: String?): Any? = a ?: true
fun el_Str_null(a: String?): Any? = a ?: null
fun el_Str_list(a: String?): Any? = a ?: listOf(1)
fun el_Str_en(a: String?): Any? = a ?: Level.A
fun en_Str(a: String?, b: String?): String? = a ?: b
fun e3_Str(a: String?, b: String?): String = a ?: b ?: "w"
fun ega_Str(a: String?, m: Map<String, String>): String? = a ?: m["a"]
fun esm_Str(a: String?, b: String?): String { if (b != null) return a ?: b; return "w" }
fun esa_Str(a: Any?, b: String?): Any? = if (a is String?) a ?: b else 1
fun er_Str(a: String?): Any? { val x = a ?: return "r"; return x }
fun et_Str(a: String?): String = a ?: throw IllegalStateException()
fun ei_Str(a: String?, b: String?): Any? = libId(run { a ?: b })
fun ev_Str(a: String?): String? = a ?: run { null }
fun ek_Str(a: String?): String? = a ?: "w".takeIf { it == "v" }
fun eb_Str(a: String?): String = a!!
fun ebg_Str(m: Map<String, String>): String = m["a"]!!
fun ebi_Str(m: Map<String, String>): Any? = run { m["a"]!! }
fun ec_Str(a: Any?): String? = a as? String
fun ece_Str(a: Any?): Any = a as? String ?: "none"
fun ji_Str(c: Boolean, m: Map<String, String>): String? = if (c) m["a"] else null
fun jj_Str(c: Boolean, a: String?): Any? = if (c) a else "none"
fun jw_Str(c: Int, m: Map<String, String>, a: String?): Any? = run { when (c) { 0 -> m["a"]; 1 -> a; 2 -> "w"; 3 -> null; else -> "t" } }
fun jt_Str(m: Map<String, String>): String? = try { m["a"] } catch (e: Exception) { null }
class G_Str(val b: Box<String>?, var n: String?) { fun a(): String? = b?.item; fun s(): String? = n ?: b?.item; fun d() = b?.orElse("w") }
fun <T> gs(x: Box<T>?): T? = x?.item
fun <T> ge(x: T?, y: T?): T? = x ?: y
fun <T> gd(x: Box<T>?, d: T): T = x?.item ?: d
var evals = 0
fun once(x: Long?): Long? { evals++; return x }
fun counted(): String { evals = 0; val r = once(null) ?: once(3L) ?: once(4L); return "$r $evals" }
fun part0() {
    check("Long_get param") { rPar_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get param null") { rPar_Long_get(null) }
    check("Long_get val") { rVal_Long_get() }
    check("Long_get var") { rVar_Long_get() }
    check("Long_get prop") { rProp_Long_get() }
    check("Long_get call") { rCall_Long_get(true) }
    check("Long_get call null") { rCall_Long_get(false) }
    check("Long_get inlined param") { iPar_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get inlined prop") { iProp_Long_get() }
    check("Long_get inlined lib call") { iCall_Long_get(true) }
    check("Long_get inlined lib call null") { iCall_Long_get(false) }
    check("Long_get typedVal") { x_typedVal_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get typedVal null") { x_typedVal_Long_get(null) }
    check("Long_get val") { x_val_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get val null") { x_val_Long_get(null) }
    check("Long_get var") { x_var_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get var null") { x_var_Long_get(null) }
    check("Long_get elvis") { x_elvis_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get elvis null") { x_elvis_Long_get(null) }
    check("Long_get elvisOther") { x_elvisOther_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get elvisOther null") { x_elvisOther_Long_get(null) }
    check("Long_get elvisRet") { x_elvisRet_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get elvisRet null") { x_elvisRet_Long_get(null) }
    check("Long_get elvisThrow") { x_elvisThrow_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get elvisThrow null") { x_elvisThrow_Long_get(null) }
    check("Long_get any") { x_any_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get any null") { x_any_Long_get(null) }
    check("Long_get anyVal") { x_anyVal_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get anyVal null") { x_anyVal_Long_get(null) }
    check("Long_get generic") { x_generic_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get generic null") { x_generic_Long_get(null) }
    check("Long_get genericT") { x_genericT_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get genericT null") { x_genericT_Long_get(null) }
    check("Long_get list") { x_list_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get list null") { x_list_Long_get(null) }
    check("Long_get template") { x_template_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get template null") { x_template_Long_get(null) }
    check("Long_get smart") { x_smart_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get smart null") { x_smart_Long_get(null) }
    check("Long_get chainLet") { x_chainLet_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get chainLet null") { x_chainLet_Long_get(null) }
    check("Long_get chainLet2") { x_chainLet2_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get chainLet2 null") { x_chainLet2_Long_get(null) }
    check("Long_get eq") { x_eq_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get eq null") { x_eq_Long_get(null) }
    check("Long_get bang") { x_bang_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get bang null") { x_bang_Long_get(null) }
    check("Long_get ifv") { x_ifv_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get ifv null") { x_ifv_Long_get(null) }
    check("Long_get whenv") { x_whenv_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get whenv null") { x_whenv_Long_get(null) }
    check("Long_get tryv") { x_tryv_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get tryv null") { x_tryv_Long_get(null) }
    check("Long_get lam") { x_lam_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get lam null") { x_lam_Long_get(null) }
    check("Long_get vararg") { x_vararg_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get vararg null") { x_vararg_Long_get(null) }
    check("Long_get takeIf") { x_takeIf_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get takeIf null") { x_takeIf_Long_get(null) }
    check("Long_get box") { x_box_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get box null") { x_box_Long_get(null) }
    check("Long_get asQ") { x_asQ_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get asQ null") { x_asQ_Long_get(null) }
    check("Long_get text") { x_text_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get text null") { x_text_Long_get(null) }
    check("Long_get arith") { x_arith_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get arith null") { x_arith_Long_get(null) }
    check("Long_get arithSmart") { x_arithSmart_Long_get(mapOf("a" to 4294967301L)) }
    check("Long_get arithSmart null") { x_arithSmart_Long_get(null) }
    check("Long_idx param") { rPar_Long_idx(listOf(4294967301L)) }
    check("Long_idx param null") { rPar_Long_idx(null) }
    check("Long_idx val") { rVal_Long_idx() }
    check("Long_idx var") { rVar_Long_idx() }
    check("Long_idx prop") { rProp_Long_idx() }
    check("Long_idx call") { rCall_Long_idx(true) }
    check("Long_idx call null") { rCall_Long_idx(false) }
    check("Long_idx inlined param") { iPar_Long_idx(listOf(4294967301L)) }
    check("Long_idx inlined prop") { iProp_Long_idx() }
    check("Long_idx inlined lib call") { iCall_Long_idx(true) }
    check("Long_idx inlined lib call null") { iCall_Long_idx(false) }
    check("Long_first param") { rPar_Long_first(listOf(4294967301L)) }
    check("Long_first param null") { rPar_Long_first(null) }
    check("Long_first val") { rVal_Long_first() }
    check("Long_first var") { rVar_Long_first() }
    check("Long_first prop") { rProp_Long_first() }
    check("Long_first call") { rCall_Long_first(true) }
    check("Long_first call null") { rCall_Long_first(false) }
    check("Long_first inlined param") { iPar_Long_first(listOf(4294967301L)) }
    check("Long_first inlined prop") { iProp_Long_first() }
    check("Long_first inlined lib call") { iCall_Long_first(true) }
    check("Long_first inlined lib call null") { iCall_Long_first(false) }
    check("Long_item param") { rPar_Long_item(Box<Long>(4294967301L)) }
    check("Long_item param null") { rPar_Long_item(null) }
    check("Long_item val") { rVal_Long_item() }
    check("Long_item var") { rVar_Long_item() }
    check("Long_item prop") { rProp_Long_item() }
    check("Long_item call") { rCall_Long_item(true) }
    check("Long_item call null") { rCall_Long_item(false) }
    check("Long_item inlined param") { iPar_Long_item(Box<Long>(4294967301L)) }
    check("Long_item inlined prop") { iProp_Long_item() }
    check("Long_item inlined lib call") { iCall_Long_item(true) }
    check("Long_item inlined lib call null") { iCall_Long_item(false) }
    check("Long_item typedVal") { x_typedVal_Long_item(Box<Long>(4294967301L)) }
    check("Long_item typedVal null") { x_typedVal_Long_item(null) }
    check("Long_item val") { x_val_Long_item(Box<Long>(4294967301L)) }
    check("Long_item val null") { x_val_Long_item(null) }
    check("Long_item var") { x_var_Long_item(Box<Long>(4294967301L)) }
    check("Long_item var null") { x_var_Long_item(null) }
    check("Long_item elvis") { x_elvis_Long_item(Box<Long>(4294967301L)) }
    check("Long_item elvis null") { x_elvis_Long_item(null) }
    check("Long_item elvisOther") { x_elvisOther_Long_item(Box<Long>(4294967301L)) }
    check("Long_item elvisOther null") { x_elvisOther_Long_item(null) }
    check("Long_item elvisRet") { x_elvisRet_Long_item(Box<Long>(4294967301L)) }
    check("Long_item elvisRet null") { x_elvisRet_Long_item(null) }
    check("Long_item elvisThrow") { x_elvisThrow_Long_item(Box<Long>(4294967301L)) }
    check("Long_item elvisThrow null") { x_elvisThrow_Long_item(null) }
    check("Long_item any") { x_any_Long_item(Box<Long>(4294967301L)) }
    check("Long_item any null") { x_any_Long_item(null) }
    check("Long_item anyVal") { x_anyVal_Long_item(Box<Long>(4294967301L)) }
    check("Long_item anyVal null") { x_anyVal_Long_item(null) }
    check("Long_item generic") { x_generic_Long_item(Box<Long>(4294967301L)) }
    check("Long_item generic null") { x_generic_Long_item(null) }
    check("Long_item genericT") { x_genericT_Long_item(Box<Long>(4294967301L)) }
    check("Long_item genericT null") { x_genericT_Long_item(null) }
    check("Long_item list") { x_list_Long_item(Box<Long>(4294967301L)) }
    check("Long_item list null") { x_list_Long_item(null) }
    check("Long_item template") { x_template_Long_item(Box<Long>(4294967301L)) }
    check("Long_item template null") { x_template_Long_item(null) }
    check("Long_item smart") { x_smart_Long_item(Box<Long>(4294967301L)) }
    check("Long_item smart null") { x_smart_Long_item(null) }
    check("Long_item chainLet") { x_chainLet_Long_item(Box<Long>(4294967301L)) }
    check("Long_item chainLet null") { x_chainLet_Long_item(null) }
    check("Long_item chainLet2") { x_chainLet2_Long_item(Box<Long>(4294967301L)) }
    check("Long_item chainLet2 null") { x_chainLet2_Long_item(null) }
    check("Long_item eq") { x_eq_Long_item(Box<Long>(4294967301L)) }
    check("Long_item eq null") { x_eq_Long_item(null) }
    check("Long_item bang") { x_bang_Long_item(Box<Long>(4294967301L)) }
    check("Long_item bang null") { x_bang_Long_item(null) }
    check("Long_item ifv") { x_ifv_Long_item(Box<Long>(4294967301L)) }
    check("Long_item ifv null") { x_ifv_Long_item(null) }
    check("Long_item whenv") { x_whenv_Long_item(Box<Long>(4294967301L)) }
    check("Long_item whenv null") { x_whenv_Long_item(null) }
    check("Long_item tryv") { x_tryv_Long_item(Box<Long>(4294967301L)) }
    check("Long_item tryv null") { x_tryv_Long_item(null) }
    check("Long_item lam") { x_lam_Long_item(Box<Long>(4294967301L)) }
    check("Long_item lam null") { x_lam_Long_item(null) }
    check("Long_item vararg") { x_vararg_Long_item(Box<Long>(4294967301L)) }
    check("Long_item vararg null") { x_vararg_Long_item(null) }
    check("Long_item takeIf") { x_takeIf_Long_item(Box<Long>(4294967301L)) }
    check("Long_item takeIf null") { x_takeIf_Long_item(null) }
}
fun part150() {
    check("Long_item box") { x_box_Long_item(Box<Long>(4294967301L)) }
    check("Long_item box null") { x_box_Long_item(null) }
    check("Long_item asQ") { x_asQ_Long_item(Box<Long>(4294967301L)) }
    check("Long_item asQ null") { x_asQ_Long_item(null) }
    check("Long_item text") { x_text_Long_item(Box<Long>(4294967301L)) }
    check("Long_item text null") { x_text_Long_item(null) }
    check("Long_item arith") { x_arith_Long_item(Box<Long>(4294967301L)) }
    check("Long_item arith null") { x_arith_Long_item(null) }
    check("Long_item arithSmart") { x_arithSmart_Long_item(Box<Long>(4294967301L)) }
    check("Long_item arithSmart null") { x_arithSmart_Long_item(null) }
    check("Long_slot param") { rPar_Long_slot(Box<Long>(4294967301L)) }
    check("Long_slot param null") { rPar_Long_slot(null) }
    check("Long_slot val") { rVal_Long_slot() }
    check("Long_slot var") { rVar_Long_slot() }
    check("Long_slot prop") { rProp_Long_slot() }
    check("Long_slot call") { rCall_Long_slot(true) }
    check("Long_slot call null") { rCall_Long_slot(false) }
    check("Long_slot inlined param") { iPar_Long_slot(Box<Long>(4294967301L)) }
    check("Long_slot inlined prop") { iProp_Long_slot() }
    check("Long_slot inlined lib call") { iCall_Long_slot(true) }
    check("Long_slot inlined lib call null") { iCall_Long_slot(false) }
    check("Long_fn param") { rPar_Long_fn(Box<Long>(4294967301L)) }
    check("Long_fn param null") { rPar_Long_fn(null) }
    check("Long_fn val") { rVal_Long_fn() }
    check("Long_fn var") { rVar_Long_fn() }
    check("Long_fn prop") { rProp_Long_fn() }
    check("Long_fn call") { rCall_Long_fn(true) }
    check("Long_fn call null") { rCall_Long_fn(false) }
    check("Long_fn inlined param") { iPar_Long_fn(Box<Long>(4294967301L)) }
    check("Long_fn inlined prop") { iProp_Long_fn() }
    check("Long_fn inlined lib call") { iCall_Long_fn(true) }
    check("Long_fn inlined lib call null") { iCall_Long_fn(false) }
    check("Long_put param") { rPar_Long_put(mutableMapOf("a" to 4294967301L)) }
    check("Long_put param null") { rPar_Long_put(null) }
    check("Long_put val") { rVal_Long_put() }
    check("Long_put var") { rVar_Long_put() }
    check("Long_put prop") { rProp_Long_put() }
    check("Long_put call") { rCall_Long_put(true) }
    check("Long_put call null") { rCall_Long_put(false) }
    check("Long_put inlined param") { iPar_Long_put(mutableMapOf("a" to 4294967301L)) }
    check("Long_put inlined prop") { iProp_Long_put() }
    check("Long_put inlined lib call") { iCall_Long_put(true) }
    check("Long_put inlined lib call null") { iCall_Long_put(false) }
    check("Long ext on nullable") { vr_Long(4294967301L) }
    check("Long ext on nullable null") { vr_Long(null) }
    check("Long let libId") { vl_Long(4294967301L) }
    check("Long let libId null") { vl_Long(null) }
    check("Long let 1") { vh_Long(4294967301L) }
    check("Long libGet") { lg_Long(mapOf("a" to 4294967301L)) }
    check("Long libGet null") { lg_Long(null) }
    check("Long libOr") { lo_Long(4294967301L) }
    check("Long libOr null") { lo_Long(null) }
    check("Long ?: same") { el_Long_same(4294967301L) }
    check("Long ?: same null") { el_Long_same(null) }
    check("Long ?: txt") { el_Long_txt(4294967301L) }
    check("Long ?: txt null") { el_Long_txt(null) }
    check("Long ?: lng") { el_Long_lng(4294967301L) }
    check("Long ?: lng null") { el_Long_lng(null) }
    check("Long ?: dbl") { el_Long_dbl(4294967301L) }
    check("Long ?: dbl null") { el_Long_dbl(null) }
    check("Long ?: int") { el_Long_int(4294967301L) }
    check("Long ?: int null") { el_Long_int(null) }
    check("Long ?: bool") { el_Long_bool(4294967301L) }
    check("Long ?: bool null") { el_Long_bool(null) }
    check("Long ?: null") { el_Long_null(4294967301L) }
    check("Long ?: null null") { el_Long_null(null) }
    check("Long ?: list") { el_Long_list(4294967301L) }
    check("Long ?: list null") { el_Long_list(null) }
    check("Long ?: en") { el_Long_en(4294967301L) }
    check("Long ?: en null") { el_Long_en(null) }
    check("Long ?: nullable") { en_Long(4294967301L, 4294967396L) }
    check("Long ?: nullable 2") { en_Long(null, 4294967396L) }
    check("Long ?: nullable 3") { en_Long(null, null) }
    check("Long chain") { e3_Long(null, 4294967301L) }
    check("Long chain 2") { e3_Long(null, null) }
    check("Long ?: generic") { ega_Long(null, mapOf("a" to 4294967301L)) }
    check("Long ?: generic 2") { ega_Long(4294967396L, mapOf("a" to 4294967301L)) }
    check("Long ?: smart") { esm_Long(null, 4294967301L) }
    check("Long ?: smart 2") { esm_Long(4294967396L, 4294967301L) }
    check("Long is-smart ?:") { esa_Long(4294967301L, null) }
    check("Long is-smart ?: 2") { esa_Long(null, 4294967301L) }
    check("Long ?: return") { er_Long(4294967301L) }
    check("Long ?: return null") { er_Long(null) }
    check("Long ?: throw") { et_Long(4294967301L) }
    check("Long ?: throw null") { et_Long(null) }
    check("Long inlined ?:") { ei_Long(null, 4294967301L) }
    check("Long ?: run null") { ev_Long(null) }
    check("Long ?: takeIf") { ek_Long(null) }
    check("Long ?: takeIf 2") { ek_Long(4294967301L) }
    check("Long !!") { eb_Long(4294967301L) }
    check("Long !! null") { eb_Long(null) }
    check("Long !! generic") { ebg_Long(mapOf("a" to 4294967301L)) }
    check("Long !! generic null") { ebg_Long(mapOf()) }
    check("Long !! inlined") { ebi_Long(mapOf("a" to 4294967301L)) }
    check("Long as?") { ec_Long(4294967301L) }
    check("Long as? miss") { ec_Long(listOf(1)) }
    check("Long as? ?:") { ece_Long(4294967301L) }
    check("Long as? ?: miss") { ece_Long(listOf(1)) }
    check("Long if generic") { ji_Long(true, mapOf("a" to 4294967301L)) }
    check("Long if generic null") { ji_Long(false, mapOf("a" to 4294967301L)) }
    check("Long if any") { jj_Long(true, 4294967301L) }
    check("Long if any null") { jj_Long(true, null) }
    check("Long when 0") { jw_Long(0, mapOf("a" to 4294967301L), 4294967301L) }
    check("Long when 1") { jw_Long(1, mapOf("a" to 4294967301L), 4294967301L) }
    check("Long when 2") { jw_Long(2, mapOf("a" to 4294967301L), 4294967301L) }
    check("Long when 3") { jw_Long(3, mapOf("a" to 4294967301L), 4294967301L) }
    check("Long when 4") { jw_Long(4, mapOf("a" to 4294967301L), 4294967301L) }
    check("Long try") { jt_Long(mapOf("a" to 4294967301L)) }
    check("Long member a") { G_Long(Box(4294967301L), null).a() }
    check("Long member a null") { G_Long(null, null).a() }
    check("Long member s") { G_Long(Box(4294967301L), null).s() }
    check("Long member s null") { G_Long(null, null).s() }
    check("Long member d") { G_Long(Box(4294967301L), null).d() }
    check("Long member d null") { G_Long(null, null).d() }
    check("Char_get param") { rPar_Char_get(mapOf("a" to 'x')) }
    check("Char_get param null") { rPar_Char_get(null) }
    check("Char_get val") { rVal_Char_get() }
    check("Char_get var") { rVar_Char_get() }
    check("Char_get prop") { rProp_Char_get() }
    check("Char_get call") { rCall_Char_get(true) }
    check("Char_get call null") { rCall_Char_get(false) }
    check("Char_get inlined param") { iPar_Char_get(mapOf("a" to 'x')) }
    check("Char_get inlined prop") { iProp_Char_get() }
    check("Char_get inlined lib call") { iCall_Char_get(true) }
    check("Char_get inlined lib call null") { iCall_Char_get(false) }
    check("Char_get typedVal") { x_typedVal_Char_get(mapOf("a" to 'x')) }
    check("Char_get typedVal null") { x_typedVal_Char_get(null) }
    check("Char_get val") { x_val_Char_get(mapOf("a" to 'x')) }
    check("Char_get val null") { x_val_Char_get(null) }
    check("Char_get var") { x_var_Char_get(mapOf("a" to 'x')) }
    check("Char_get var null") { x_var_Char_get(null) }
    check("Char_get elvis") { x_elvis_Char_get(mapOf("a" to 'x')) }
    check("Char_get elvis null") { x_elvis_Char_get(null) }
    check("Char_get elvisOther") { x_elvisOther_Char_get(mapOf("a" to 'x')) }
    check("Char_get elvisOther null") { x_elvisOther_Char_get(null) }
    check("Char_get elvisRet") { x_elvisRet_Char_get(mapOf("a" to 'x')) }
    check("Char_get elvisRet null") { x_elvisRet_Char_get(null) }
    check("Char_get elvisThrow") { x_elvisThrow_Char_get(mapOf("a" to 'x')) }
    check("Char_get elvisThrow null") { x_elvisThrow_Char_get(null) }
    check("Char_get any") { x_any_Char_get(mapOf("a" to 'x')) }
    check("Char_get any null") { x_any_Char_get(null) }
    check("Char_get anyVal") { x_anyVal_Char_get(mapOf("a" to 'x')) }
    check("Char_get anyVal null") { x_anyVal_Char_get(null) }
    check("Char_get generic") { x_generic_Char_get(mapOf("a" to 'x')) }
    check("Char_get generic null") { x_generic_Char_get(null) }
    check("Char_get genericT") { x_genericT_Char_get(mapOf("a" to 'x')) }
    check("Char_get genericT null") { x_genericT_Char_get(null) }
    check("Char_get list") { x_list_Char_get(mapOf("a" to 'x')) }
    check("Char_get list null") { x_list_Char_get(null) }
    check("Char_get template") { x_template_Char_get(mapOf("a" to 'x')) }
}
fun part300() {
    check("Char_get template null") { x_template_Char_get(null) }
    check("Char_get smart") { x_smart_Char_get(mapOf("a" to 'x')) }
    check("Char_get smart null") { x_smart_Char_get(null) }
    check("Char_get chainLet") { x_chainLet_Char_get(mapOf("a" to 'x')) }
    check("Char_get chainLet null") { x_chainLet_Char_get(null) }
    check("Char_get chainLet2") { x_chainLet2_Char_get(mapOf("a" to 'x')) }
    check("Char_get chainLet2 null") { x_chainLet2_Char_get(null) }
    check("Char_get eq") { x_eq_Char_get(mapOf("a" to 'x')) }
    check("Char_get eq null") { x_eq_Char_get(null) }
    check("Char_get bang") { x_bang_Char_get(mapOf("a" to 'x')) }
    check("Char_get bang null") { x_bang_Char_get(null) }
    check("Char_get ifv") { x_ifv_Char_get(mapOf("a" to 'x')) }
    check("Char_get ifv null") { x_ifv_Char_get(null) }
    check("Char_get whenv") { x_whenv_Char_get(mapOf("a" to 'x')) }
    check("Char_get whenv null") { x_whenv_Char_get(null) }
    check("Char_get tryv") { x_tryv_Char_get(mapOf("a" to 'x')) }
    check("Char_get tryv null") { x_tryv_Char_get(null) }
    check("Char_get lam") { x_lam_Char_get(mapOf("a" to 'x')) }
    check("Char_get lam null") { x_lam_Char_get(null) }
    check("Char_get vararg") { x_vararg_Char_get(mapOf("a" to 'x')) }
    check("Char_get vararg null") { x_vararg_Char_get(null) }
    check("Char_get takeIf") { x_takeIf_Char_get(mapOf("a" to 'x')) }
    check("Char_get takeIf null") { x_takeIf_Char_get(null) }
    check("Char_get box") { x_box_Char_get(mapOf("a" to 'x')) }
    check("Char_get box null") { x_box_Char_get(null) }
    check("Char_get asQ") { x_asQ_Char_get(mapOf("a" to 'x')) }
    check("Char_get asQ null") { x_asQ_Char_get(null) }
    check("Char_get text") { x_text_Char_get(mapOf("a" to 'x')) }
    check("Char_get text null") { x_text_Char_get(null) }
    check("Char_get arith") { x_arith_Char_get(mapOf("a" to 'x')) }
    check("Char_get arith null") { x_arith_Char_get(null) }
    check("Char_get arithSmart") { x_arithSmart_Char_get(mapOf("a" to 'x')) }
    check("Char_get arithSmart null") { x_arithSmart_Char_get(null) }
    check("Char_idx param") { rPar_Char_idx(listOf('x')) }
    check("Char_idx param null") { rPar_Char_idx(null) }
    check("Char_idx val") { rVal_Char_idx() }
    check("Char_idx var") { rVar_Char_idx() }
    check("Char_idx prop") { rProp_Char_idx() }
    check("Char_idx call") { rCall_Char_idx(true) }
    check("Char_idx call null") { rCall_Char_idx(false) }
    check("Char_idx inlined param") { iPar_Char_idx(listOf('x')) }
    check("Char_idx inlined prop") { iProp_Char_idx() }
    check("Char_idx inlined lib call") { iCall_Char_idx(true) }
    check("Char_idx inlined lib call null") { iCall_Char_idx(false) }
    check("Char_first param") { rPar_Char_first(listOf('x')) }
    check("Char_first param null") { rPar_Char_first(null) }
    check("Char_first val") { rVal_Char_first() }
    check("Char_first var") { rVar_Char_first() }
    check("Char_first prop") { rProp_Char_first() }
    check("Char_first call") { rCall_Char_first(true) }
    check("Char_first call null") { rCall_Char_first(false) }
    check("Char_first inlined param") { iPar_Char_first(listOf('x')) }
    check("Char_first inlined prop") { iProp_Char_first() }
    check("Char_first inlined lib call") { iCall_Char_first(true) }
    check("Char_first inlined lib call null") { iCall_Char_first(false) }
    check("Char_item param") { rPar_Char_item(Box<Char>('x')) }
    check("Char_item param null") { rPar_Char_item(null) }
    check("Char_item val") { rVal_Char_item() }
    check("Char_item var") { rVar_Char_item() }
    check("Char_item prop") { rProp_Char_item() }
    check("Char_item call") { rCall_Char_item(true) }
    check("Char_item call null") { rCall_Char_item(false) }
    check("Char_item inlined param") { iPar_Char_item(Box<Char>('x')) }
    check("Char_item inlined prop") { iProp_Char_item() }
    check("Char_item inlined lib call") { iCall_Char_item(true) }
    check("Char_item inlined lib call null") { iCall_Char_item(false) }
    check("Char_item typedVal") { x_typedVal_Char_item(Box<Char>('x')) }
    check("Char_item typedVal null") { x_typedVal_Char_item(null) }
    check("Char_item val") { x_val_Char_item(Box<Char>('x')) }
    check("Char_item val null") { x_val_Char_item(null) }
    check("Char_item var") { x_var_Char_item(Box<Char>('x')) }
    check("Char_item var null") { x_var_Char_item(null) }
    check("Char_item elvis") { x_elvis_Char_item(Box<Char>('x')) }
    check("Char_item elvis null") { x_elvis_Char_item(null) }
    check("Char_item elvisOther") { x_elvisOther_Char_item(Box<Char>('x')) }
    check("Char_item elvisOther null") { x_elvisOther_Char_item(null) }
    check("Char_item elvisRet") { x_elvisRet_Char_item(Box<Char>('x')) }
    check("Char_item elvisRet null") { x_elvisRet_Char_item(null) }
    check("Char_item elvisThrow") { x_elvisThrow_Char_item(Box<Char>('x')) }
    check("Char_item elvisThrow null") { x_elvisThrow_Char_item(null) }
    check("Char_item any") { x_any_Char_item(Box<Char>('x')) }
    check("Char_item any null") { x_any_Char_item(null) }
    check("Char_item anyVal") { x_anyVal_Char_item(Box<Char>('x')) }
    check("Char_item anyVal null") { x_anyVal_Char_item(null) }
    check("Char_item generic") { x_generic_Char_item(Box<Char>('x')) }
    check("Char_item generic null") { x_generic_Char_item(null) }
    check("Char_item genericT") { x_genericT_Char_item(Box<Char>('x')) }
    check("Char_item genericT null") { x_genericT_Char_item(null) }
    check("Char_item list") { x_list_Char_item(Box<Char>('x')) }
    check("Char_item list null") { x_list_Char_item(null) }
    check("Char_item template") { x_template_Char_item(Box<Char>('x')) }
    check("Char_item template null") { x_template_Char_item(null) }
    check("Char_item smart") { x_smart_Char_item(Box<Char>('x')) }
    check("Char_item smart null") { x_smart_Char_item(null) }
    check("Char_item chainLet") { x_chainLet_Char_item(Box<Char>('x')) }
    check("Char_item chainLet null") { x_chainLet_Char_item(null) }
    check("Char_item chainLet2") { x_chainLet2_Char_item(Box<Char>('x')) }
    check("Char_item chainLet2 null") { x_chainLet2_Char_item(null) }
    check("Char_item eq") { x_eq_Char_item(Box<Char>('x')) }
    check("Char_item eq null") { x_eq_Char_item(null) }
    check("Char_item bang") { x_bang_Char_item(Box<Char>('x')) }
    check("Char_item bang null") { x_bang_Char_item(null) }
    check("Char_item ifv") { x_ifv_Char_item(Box<Char>('x')) }
    check("Char_item ifv null") { x_ifv_Char_item(null) }
    check("Char_item whenv") { x_whenv_Char_item(Box<Char>('x')) }
    check("Char_item whenv null") { x_whenv_Char_item(null) }
    check("Char_item tryv") { x_tryv_Char_item(Box<Char>('x')) }
    check("Char_item tryv null") { x_tryv_Char_item(null) }
    check("Char_item lam") { x_lam_Char_item(Box<Char>('x')) }
    check("Char_item lam null") { x_lam_Char_item(null) }
    check("Char_item vararg") { x_vararg_Char_item(Box<Char>('x')) }
    check("Char_item vararg null") { x_vararg_Char_item(null) }
    check("Char_item takeIf") { x_takeIf_Char_item(Box<Char>('x')) }
    check("Char_item takeIf null") { x_takeIf_Char_item(null) }
    check("Char_item box") { x_box_Char_item(Box<Char>('x')) }
    check("Char_item box null") { x_box_Char_item(null) }
    check("Char_item asQ") { x_asQ_Char_item(Box<Char>('x')) }
    check("Char_item asQ null") { x_asQ_Char_item(null) }
    check("Char_item text") { x_text_Char_item(Box<Char>('x')) }
    check("Char_item text null") { x_text_Char_item(null) }
    check("Char_item arith") { x_arith_Char_item(Box<Char>('x')) }
    check("Char_item arith null") { x_arith_Char_item(null) }
    check("Char_item arithSmart") { x_arithSmart_Char_item(Box<Char>('x')) }
    check("Char_item arithSmart null") { x_arithSmart_Char_item(null) }
    check("Char_slot param") { rPar_Char_slot(Box<Char>('x')) }
    check("Char_slot param null") { rPar_Char_slot(null) }
    check("Char_slot val") { rVal_Char_slot() }
    check("Char_slot var") { rVar_Char_slot() }
    check("Char_slot prop") { rProp_Char_slot() }
    check("Char_slot call") { rCall_Char_slot(true) }
    check("Char_slot call null") { rCall_Char_slot(false) }
    check("Char_slot inlined param") { iPar_Char_slot(Box<Char>('x')) }
    check("Char_slot inlined prop") { iProp_Char_slot() }
    check("Char_slot inlined lib call") { iCall_Char_slot(true) }
    check("Char_slot inlined lib call null") { iCall_Char_slot(false) }
    check("Char_fn param") { rPar_Char_fn(Box<Char>('x')) }
    check("Char_fn param null") { rPar_Char_fn(null) }
    check("Char_fn val") { rVal_Char_fn() }
    check("Char_fn var") { rVar_Char_fn() }
    check("Char_fn prop") { rProp_Char_fn() }
    check("Char_fn call") { rCall_Char_fn(true) }
    check("Char_fn call null") { rCall_Char_fn(false) }
    check("Char_fn inlined param") { iPar_Char_fn(Box<Char>('x')) }
    check("Char_fn inlined prop") { iProp_Char_fn() }
    check("Char_fn inlined lib call") { iCall_Char_fn(true) }
    check("Char_fn inlined lib call null") { iCall_Char_fn(false) }
    check("Char_put param") { rPar_Char_put(mutableMapOf("a" to 'x')) }
    check("Char_put param null") { rPar_Char_put(null) }
    check("Char_put val") { rVal_Char_put() }
    check("Char_put var") { rVar_Char_put() }
}
fun part450() {
    check("Char_put prop") { rProp_Char_put() }
    check("Char_put call") { rCall_Char_put(true) }
    check("Char_put call null") { rCall_Char_put(false) }
    check("Char_put inlined param") { iPar_Char_put(mutableMapOf("a" to 'x')) }
    check("Char_put inlined prop") { iProp_Char_put() }
    check("Char_put inlined lib call") { iCall_Char_put(true) }
    check("Char_put inlined lib call null") { iCall_Char_put(false) }
    check("Char ext on nullable") { vr_Char('x') }
    check("Char ext on nullable null") { vr_Char(null) }
    check("Char let libId") { vl_Char('x') }
    check("Char let libId null") { vl_Char(null) }
    check("Char let 1") { vh_Char('x') }
    check("Char libGet") { lg_Char(mapOf("a" to 'x')) }
    check("Char libGet null") { lg_Char(null) }
    check("Char libOr") { lo_Char('x') }
    check("Char libOr null") { lo_Char(null) }
    check("Char ?: same") { el_Char_same('x') }
    check("Char ?: same null") { el_Char_same(null) }
    check("Char ?: txt") { el_Char_txt('x') }
    check("Char ?: txt null") { el_Char_txt(null) }
    check("Char ?: lng") { el_Char_lng('x') }
    check("Char ?: lng null") { el_Char_lng(null) }
    check("Char ?: dbl") { el_Char_dbl('x') }
    check("Char ?: dbl null") { el_Char_dbl(null) }
    check("Char ?: int") { el_Char_int('x') }
    check("Char ?: int null") { el_Char_int(null) }
    check("Char ?: bool") { el_Char_bool('x') }
    check("Char ?: bool null") { el_Char_bool(null) }
    check("Char ?: null") { el_Char_null('x') }
    check("Char ?: null null") { el_Char_null(null) }
    check("Char ?: list") { el_Char_list('x') }
    check("Char ?: list null") { el_Char_list(null) }
    check("Char ?: en") { el_Char_en('x') }
    check("Char ?: en null") { el_Char_en(null) }
    check("Char ?: nullable") { en_Char('x', '\u4e2d') }
    check("Char ?: nullable 2") { en_Char(null, '\u4e2d') }
    check("Char ?: nullable 3") { en_Char(null, null) }
    check("Char chain") { e3_Char(null, 'x') }
    check("Char chain 2") { e3_Char(null, null) }
    check("Char ?: generic") { ega_Char(null, mapOf("a" to 'x')) }
    check("Char ?: generic 2") { ega_Char('\u4e2d', mapOf("a" to 'x')) }
    check("Char ?: smart") { esm_Char(null, 'x') }
    check("Char ?: smart 2") { esm_Char('\u4e2d', 'x') }
    check("Char is-smart ?:") { esa_Char('x', null) }
    check("Char is-smart ?: 2") { esa_Char(null, 'x') }
    check("Char ?: return") { er_Char('x') }
    check("Char ?: return null") { er_Char(null) }
    check("Char ?: throw") { et_Char('x') }
    check("Char ?: throw null") { et_Char(null) }
    check("Char inlined ?:") { ei_Char(null, 'x') }
    check("Char ?: run null") { ev_Char(null) }
    check("Char ?: takeIf") { ek_Char(null) }
    check("Char ?: takeIf 2") { ek_Char('x') }
    check("Char !!") { eb_Char('x') }
    check("Char !! null") { eb_Char(null) }
    check("Char !! generic") { ebg_Char(mapOf("a" to 'x')) }
    check("Char !! generic null") { ebg_Char(mapOf()) }
    check("Char !! inlined") { ebi_Char(mapOf("a" to 'x')) }
    check("Char as?") { ec_Char('x') }
    check("Char as? miss") { ec_Char(listOf(1)) }
    check("Char as? ?:") { ece_Char('x') }
    check("Char as? ?: miss") { ece_Char(listOf(1)) }
    check("Char if generic") { ji_Char(true, mapOf("a" to 'x')) }
    check("Char if generic null") { ji_Char(false, mapOf("a" to 'x')) }
    check("Char if any") { jj_Char(true, 'x') }
    check("Char if any null") { jj_Char(true, null) }
    check("Char when 0") { jw_Char(0, mapOf("a" to 'x'), 'x') }
    check("Char when 1") { jw_Char(1, mapOf("a" to 'x'), 'x') }
    check("Char when 2") { jw_Char(2, mapOf("a" to 'x'), 'x') }
    check("Char when 3") { jw_Char(3, mapOf("a" to 'x'), 'x') }
    check("Char when 4") { jw_Char(4, mapOf("a" to 'x'), 'x') }
    check("Char try") { jt_Char(mapOf("a" to 'x')) }
    check("Char member a") { G_Char(Box('x'), null).a() }
    check("Char member a null") { G_Char(null, null).a() }
    check("Char member s") { G_Char(Box('x'), null).s() }
    check("Char member s null") { G_Char(null, null).s() }
    check("Char member d") { G_Char(Box('x'), null).d() }
    check("Char member d null") { G_Char(null, null).d() }
    check("ULong_get param") { rPar_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get param null") { rPar_ULong_get(null) }
    check("ULong_get val") { rVal_ULong_get() }
    check("ULong_get var") { rVar_ULong_get() }
    check("ULong_get prop") { rProp_ULong_get() }
    check("ULong_get call") { rCall_ULong_get(true) }
    check("ULong_get call null") { rCall_ULong_get(false) }
    check("ULong_get inlined param") { iPar_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get inlined prop") { iProp_ULong_get() }
    check("ULong_get inlined lib call") { iCall_ULong_get(true) }
    check("ULong_get inlined lib call null") { iCall_ULong_get(false) }
    check("ULong_get typedVal") { x_typedVal_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get typedVal null") { x_typedVal_ULong_get(null) }
    check("ULong_get val") { x_val_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get val null") { x_val_ULong_get(null) }
    check("ULong_get var") { x_var_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get var null") { x_var_ULong_get(null) }
    check("ULong_get elvis") { x_elvis_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get elvis null") { x_elvis_ULong_get(null) }
    check("ULong_get elvisOther") { x_elvisOther_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get elvisOther null") { x_elvisOther_ULong_get(null) }
    check("ULong_get elvisRet") { x_elvisRet_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get elvisRet null") { x_elvisRet_ULong_get(null) }
    check("ULong_get elvisThrow") { x_elvisThrow_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get elvisThrow null") { x_elvisThrow_ULong_get(null) }
    check("ULong_get any") { x_any_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get any null") { x_any_ULong_get(null) }
    check("ULong_get anyVal") { x_anyVal_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get anyVal null") { x_anyVal_ULong_get(null) }
    check("ULong_get generic") { x_generic_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get generic null") { x_generic_ULong_get(null) }
    check("ULong_get genericT") { x_genericT_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get genericT null") { x_genericT_ULong_get(null) }
    check("ULong_get list") { x_list_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get list null") { x_list_ULong_get(null) }
    check("ULong_get template") { x_template_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get template null") { x_template_ULong_get(null) }
    check("ULong_get smart") { x_smart_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get smart null") { x_smart_ULong_get(null) }
    check("ULong_get chainLet") { x_chainLet_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get chainLet null") { x_chainLet_ULong_get(null) }
    check("ULong_get chainLet2") { x_chainLet2_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get chainLet2 null") { x_chainLet2_ULong_get(null) }
    check("ULong_get eq") { x_eq_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get eq null") { x_eq_ULong_get(null) }
    check("ULong_get bang") { x_bang_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get bang null") { x_bang_ULong_get(null) }
    check("ULong_get ifv") { x_ifv_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get ifv null") { x_ifv_ULong_get(null) }
    check("ULong_get whenv") { x_whenv_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get whenv null") { x_whenv_ULong_get(null) }
    check("ULong_get tryv") { x_tryv_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get tryv null") { x_tryv_ULong_get(null) }
    check("ULong_get lam") { x_lam_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get lam null") { x_lam_ULong_get(null) }
    check("ULong_get vararg") { x_vararg_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get vararg null") { x_vararg_ULong_get(null) }
    check("ULong_get takeIf") { x_takeIf_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get takeIf null") { x_takeIf_ULong_get(null) }
    check("ULong_get box") { x_box_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get box null") { x_box_ULong_get(null) }
    check("ULong_get asQ") { x_asQ_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get asQ null") { x_asQ_ULong_get(null) }
    check("ULong_get text") { x_text_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get text null") { x_text_ULong_get(null) }
    check("ULong_get arith") { x_arith_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get arith null") { x_arith_ULong_get(null) }
    check("ULong_get arithSmart") { x_arithSmart_ULong_get(mapOf("a" to 18446744073709551615uL)) }
    check("ULong_get arithSmart null") { x_arithSmart_ULong_get(null) }
    check("ULong_idx param") { rPar_ULong_idx(listOf(18446744073709551615uL)) }
    check("ULong_idx param null") { rPar_ULong_idx(null) }
    check("ULong_idx val") { rVal_ULong_idx() }
}
fun part600() {
    check("ULong_idx var") { rVar_ULong_idx() }
    check("ULong_idx prop") { rProp_ULong_idx() }
    check("ULong_idx call") { rCall_ULong_idx(true) }
    check("ULong_idx call null") { rCall_ULong_idx(false) }
    check("ULong_idx inlined param") { iPar_ULong_idx(listOf(18446744073709551615uL)) }
    check("ULong_idx inlined prop") { iProp_ULong_idx() }
    check("ULong_idx inlined lib call") { iCall_ULong_idx(true) }
    check("ULong_idx inlined lib call null") { iCall_ULong_idx(false) }
    check("ULong_first param") { rPar_ULong_first(listOf(18446744073709551615uL)) }
    check("ULong_first param null") { rPar_ULong_first(null) }
    check("ULong_first val") { rVal_ULong_first() }
    check("ULong_first var") { rVar_ULong_first() }
    check("ULong_first prop") { rProp_ULong_first() }
    check("ULong_first call") { rCall_ULong_first(true) }
    check("ULong_first call null") { rCall_ULong_first(false) }
    check("ULong_first inlined param") { iPar_ULong_first(listOf(18446744073709551615uL)) }
    check("ULong_first inlined prop") { iProp_ULong_first() }
    check("ULong_first inlined lib call") { iCall_ULong_first(true) }
    check("ULong_first inlined lib call null") { iCall_ULong_first(false) }
    check("ULong_item param") { rPar_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item param null") { rPar_ULong_item(null) }
    check("ULong_item val") { rVal_ULong_item() }
    check("ULong_item var") { rVar_ULong_item() }
    check("ULong_item prop") { rProp_ULong_item() }
    check("ULong_item call") { rCall_ULong_item(true) }
    check("ULong_item call null") { rCall_ULong_item(false) }
    check("ULong_item inlined param") { iPar_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item inlined prop") { iProp_ULong_item() }
    check("ULong_item inlined lib call") { iCall_ULong_item(true) }
    check("ULong_item inlined lib call null") { iCall_ULong_item(false) }
    check("ULong_item typedVal") { x_typedVal_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item typedVal null") { x_typedVal_ULong_item(null) }
    check("ULong_item val") { x_val_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item val null") { x_val_ULong_item(null) }
    check("ULong_item var") { x_var_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item var null") { x_var_ULong_item(null) }
    check("ULong_item elvis") { x_elvis_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item elvis null") { x_elvis_ULong_item(null) }
    check("ULong_item elvisOther") { x_elvisOther_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item elvisOther null") { x_elvisOther_ULong_item(null) }
    check("ULong_item elvisRet") { x_elvisRet_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item elvisRet null") { x_elvisRet_ULong_item(null) }
    check("ULong_item elvisThrow") { x_elvisThrow_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item elvisThrow null") { x_elvisThrow_ULong_item(null) }
    check("ULong_item any") { x_any_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item any null") { x_any_ULong_item(null) }
    check("ULong_item anyVal") { x_anyVal_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item anyVal null") { x_anyVal_ULong_item(null) }
    check("ULong_item generic") { x_generic_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item generic null") { x_generic_ULong_item(null) }
    check("ULong_item genericT") { x_genericT_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item genericT null") { x_genericT_ULong_item(null) }
    check("ULong_item list") { x_list_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item list null") { x_list_ULong_item(null) }
    check("ULong_item template") { x_template_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item template null") { x_template_ULong_item(null) }
    check("ULong_item smart") { x_smart_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item smart null") { x_smart_ULong_item(null) }
    check("ULong_item chainLet") { x_chainLet_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item chainLet null") { x_chainLet_ULong_item(null) }
    check("ULong_item chainLet2") { x_chainLet2_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item chainLet2 null") { x_chainLet2_ULong_item(null) }
    check("ULong_item eq") { x_eq_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item eq null") { x_eq_ULong_item(null) }
    check("ULong_item bang") { x_bang_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item bang null") { x_bang_ULong_item(null) }
    check("ULong_item ifv") { x_ifv_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item ifv null") { x_ifv_ULong_item(null) }
    check("ULong_item whenv") { x_whenv_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item whenv null") { x_whenv_ULong_item(null) }
    check("ULong_item tryv") { x_tryv_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item tryv null") { x_tryv_ULong_item(null) }
    check("ULong_item lam") { x_lam_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item lam null") { x_lam_ULong_item(null) }
    check("ULong_item vararg") { x_vararg_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item vararg null") { x_vararg_ULong_item(null) }
    check("ULong_item takeIf") { x_takeIf_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item takeIf null") { x_takeIf_ULong_item(null) }
    check("ULong_item box") { x_box_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item box null") { x_box_ULong_item(null) }
    check("ULong_item asQ") { x_asQ_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item asQ null") { x_asQ_ULong_item(null) }
    check("ULong_item text") { x_text_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item text null") { x_text_ULong_item(null) }
    check("ULong_item arith") { x_arith_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item arith null") { x_arith_ULong_item(null) }
    check("ULong_item arithSmart") { x_arithSmart_ULong_item(Box<ULong>(18446744073709551615uL)) }
    check("ULong_item arithSmart null") { x_arithSmart_ULong_item(null) }
    check("ULong_slot param") { rPar_ULong_slot(Box<ULong>(18446744073709551615uL)) }
    check("ULong_slot param null") { rPar_ULong_slot(null) }
    check("ULong_slot val") { rVal_ULong_slot() }
    check("ULong_slot var") { rVar_ULong_slot() }
    check("ULong_slot prop") { rProp_ULong_slot() }
    check("ULong_slot call") { rCall_ULong_slot(true) }
    check("ULong_slot call null") { rCall_ULong_slot(false) }
    check("ULong_slot inlined param") { iPar_ULong_slot(Box<ULong>(18446744073709551615uL)) }
    check("ULong_slot inlined prop") { iProp_ULong_slot() }
    check("ULong_slot inlined lib call") { iCall_ULong_slot(true) }
    check("ULong_slot inlined lib call null") { iCall_ULong_slot(false) }
    check("ULong_fn param") { rPar_ULong_fn(Box<ULong>(18446744073709551615uL)) }
    check("ULong_fn param null") { rPar_ULong_fn(null) }
    check("ULong_fn val") { rVal_ULong_fn() }
    check("ULong_fn var") { rVar_ULong_fn() }
    check("ULong_fn prop") { rProp_ULong_fn() }
    check("ULong_fn call") { rCall_ULong_fn(true) }
    check("ULong_fn call null") { rCall_ULong_fn(false) }
    check("ULong_fn inlined param") { iPar_ULong_fn(Box<ULong>(18446744073709551615uL)) }
    check("ULong_fn inlined prop") { iProp_ULong_fn() }
    check("ULong_fn inlined lib call") { iCall_ULong_fn(true) }
    check("ULong_fn inlined lib call null") { iCall_ULong_fn(false) }
    check("ULong_put param") { rPar_ULong_put(mutableMapOf("a" to 18446744073709551615uL)) }
    check("ULong_put param null") { rPar_ULong_put(null) }
    check("ULong_put val") { rVal_ULong_put() }
    check("ULong_put var") { rVar_ULong_put() }
    check("ULong_put prop") { rProp_ULong_put() }
    check("ULong_put call") { rCall_ULong_put(true) }
    check("ULong_put call null") { rCall_ULong_put(false) }
    check("ULong_put inlined param") { iPar_ULong_put(mutableMapOf("a" to 18446744073709551615uL)) }
    check("ULong_put inlined prop") { iProp_ULong_put() }
    check("ULong_put inlined lib call") { iCall_ULong_put(true) }
    check("ULong_put inlined lib call null") { iCall_ULong_put(false) }
    check("ULong ext on nullable") { vr_ULong(18446744073709551615uL) }
    check("ULong ext on nullable null") { vr_ULong(null) }
    check("ULong let libId") { vl_ULong(18446744073709551615uL) }
    check("ULong let libId null") { vl_ULong(null) }
    check("ULong let 1") { vh_ULong(18446744073709551615uL) }
    check("ULong libGet") { lg_ULong(mapOf("a" to 18446744073709551615uL)) }
    check("ULong libGet null") { lg_ULong(null) }
    check("ULong libOr") { lo_ULong(18446744073709551615uL) }
    check("ULong libOr null") { lo_ULong(null) }
    check("ULong ?: same") { el_ULong_same(18446744073709551615uL) }
    check("ULong ?: same null") { el_ULong_same(null) }
    check("ULong ?: txt") { el_ULong_txt(18446744073709551615uL) }
    check("ULong ?: txt null") { el_ULong_txt(null) }
    check("ULong ?: lng") { el_ULong_lng(18446744073709551615uL) }
    check("ULong ?: lng null") { el_ULong_lng(null) }
    check("ULong ?: dbl") { el_ULong_dbl(18446744073709551615uL) }
    check("ULong ?: dbl null") { el_ULong_dbl(null) }
    check("ULong ?: int") { el_ULong_int(18446744073709551615uL) }
    check("ULong ?: int null") { el_ULong_int(null) }
    check("ULong ?: bool") { el_ULong_bool(18446744073709551615uL) }
    check("ULong ?: bool null") { el_ULong_bool(null) }
    check("ULong ?: null") { el_ULong_null(18446744073709551615uL) }
    check("ULong ?: null null") { el_ULong_null(null) }
    check("ULong ?: list") { el_ULong_list(18446744073709551615uL) }
    check("ULong ?: list null") { el_ULong_list(null) }
    check("ULong ?: en") { el_ULong_en(18446744073709551615uL) }
    check("ULong ?: en null") { el_ULong_en(null) }
    check("ULong ?: nullable") { en_ULong(18446744073709551615uL, 9uL) }
    check("ULong ?: nullable 2") { en_ULong(null, 9uL) }
}
fun part750() {
    check("ULong ?: nullable 3") { en_ULong(null, null) }
    check("ULong chain") { e3_ULong(null, 18446744073709551615uL) }
    check("ULong chain 2") { e3_ULong(null, null) }
    check("ULong ?: generic") { ega_ULong(null, mapOf("a" to 18446744073709551615uL)) }
    check("ULong ?: generic 2") { ega_ULong(9uL, mapOf("a" to 18446744073709551615uL)) }
    check("ULong ?: smart") { esm_ULong(null, 18446744073709551615uL) }
    check("ULong ?: smart 2") { esm_ULong(9uL, 18446744073709551615uL) }
    check("ULong is-smart ?:") { esa_ULong(18446744073709551615uL, null) }
    check("ULong is-smart ?: 2") { esa_ULong(null, 18446744073709551615uL) }
    check("ULong ?: return") { er_ULong(18446744073709551615uL) }
    check("ULong ?: return null") { er_ULong(null) }
    check("ULong ?: throw") { et_ULong(18446744073709551615uL) }
    check("ULong ?: throw null") { et_ULong(null) }
    check("ULong inlined ?:") { ei_ULong(null, 18446744073709551615uL) }
    check("ULong ?: run null") { ev_ULong(null) }
    check("ULong ?: takeIf") { ek_ULong(null) }
    check("ULong ?: takeIf 2") { ek_ULong(18446744073709551615uL) }
    check("ULong !!") { eb_ULong(18446744073709551615uL) }
    check("ULong !! null") { eb_ULong(null) }
    check("ULong !! generic") { ebg_ULong(mapOf("a" to 18446744073709551615uL)) }
    check("ULong !! generic null") { ebg_ULong(mapOf()) }
    check("ULong !! inlined") { ebi_ULong(mapOf("a" to 18446744073709551615uL)) }
    check("ULong as?") { ec_ULong(18446744073709551615uL) }
    check("ULong as? miss") { ec_ULong(listOf(1)) }
    check("ULong as? ?:") { ece_ULong(18446744073709551615uL) }
    check("ULong as? ?: miss") { ece_ULong(listOf(1)) }
    check("ULong if generic") { ji_ULong(true, mapOf("a" to 18446744073709551615uL)) }
    check("ULong if generic null") { ji_ULong(false, mapOf("a" to 18446744073709551615uL)) }
    check("ULong if any") { jj_ULong(true, 18446744073709551615uL) }
    check("ULong if any null") { jj_ULong(true, null) }
    check("ULong when 0") { jw_ULong(0, mapOf("a" to 18446744073709551615uL), 18446744073709551615uL) }
    check("ULong when 1") { jw_ULong(1, mapOf("a" to 18446744073709551615uL), 18446744073709551615uL) }
    check("ULong when 2") { jw_ULong(2, mapOf("a" to 18446744073709551615uL), 18446744073709551615uL) }
    check("ULong when 3") { jw_ULong(3, mapOf("a" to 18446744073709551615uL), 18446744073709551615uL) }
    check("ULong when 4") { jw_ULong(4, mapOf("a" to 18446744073709551615uL), 18446744073709551615uL) }
    check("ULong try") { jt_ULong(mapOf("a" to 18446744073709551615uL)) }
    check("ULong member a") { G_ULong(Box(18446744073709551615uL), null).a() }
    check("ULong member a null") { G_ULong(null, null).a() }
    check("ULong member s") { G_ULong(Box(18446744073709551615uL), null).s() }
    check("ULong member s null") { G_ULong(null, null).s() }
    check("ULong member d") { G_ULong(Box(18446744073709551615uL), null).d() }
    check("ULong member d null") { G_ULong(null, null).d() }
    check("Str_get param") { rPar_Str_get(mapOf("a" to "v")) }
    check("Str_get param null") { rPar_Str_get(null) }
    check("Str_get val") { rVal_Str_get() }
    check("Str_get var") { rVar_Str_get() }
    check("Str_get prop") { rProp_Str_get() }
    check("Str_get call") { rCall_Str_get(true) }
    check("Str_get call null") { rCall_Str_get(false) }
    check("Str_get inlined param") { iPar_Str_get(mapOf("a" to "v")) }
    check("Str_get inlined prop") { iProp_Str_get() }
    check("Str_get inlined lib call") { iCall_Str_get(true) }
    check("Str_get inlined lib call null") { iCall_Str_get(false) }
    check("Str_get typedVal") { x_typedVal_Str_get(mapOf("a" to "v")) }
    check("Str_get typedVal null") { x_typedVal_Str_get(null) }
    check("Str_get val") { x_val_Str_get(mapOf("a" to "v")) }
    check("Str_get val null") { x_val_Str_get(null) }
    check("Str_get var") { x_var_Str_get(mapOf("a" to "v")) }
    check("Str_get var null") { x_var_Str_get(null) }
    check("Str_get elvis") { x_elvis_Str_get(mapOf("a" to "v")) }
    check("Str_get elvis null") { x_elvis_Str_get(null) }
    check("Str_get elvisOther") { x_elvisOther_Str_get(mapOf("a" to "v")) }
    check("Str_get elvisOther null") { x_elvisOther_Str_get(null) }
    check("Str_get elvisRet") { x_elvisRet_Str_get(mapOf("a" to "v")) }
    check("Str_get elvisRet null") { x_elvisRet_Str_get(null) }
    check("Str_get elvisThrow") { x_elvisThrow_Str_get(mapOf("a" to "v")) }
    check("Str_get elvisThrow null") { x_elvisThrow_Str_get(null) }
    check("Str_get any") { x_any_Str_get(mapOf("a" to "v")) }
    check("Str_get any null") { x_any_Str_get(null) }
    check("Str_get anyVal") { x_anyVal_Str_get(mapOf("a" to "v")) }
    check("Str_get anyVal null") { x_anyVal_Str_get(null) }
    check("Str_get generic") { x_generic_Str_get(mapOf("a" to "v")) }
    check("Str_get generic null") { x_generic_Str_get(null) }
    check("Str_get genericT") { x_genericT_Str_get(mapOf("a" to "v")) }
    check("Str_get genericT null") { x_genericT_Str_get(null) }
    check("Str_get list") { x_list_Str_get(mapOf("a" to "v")) }
    check("Str_get list null") { x_list_Str_get(null) }
    check("Str_get template") { x_template_Str_get(mapOf("a" to "v")) }
    check("Str_get template null") { x_template_Str_get(null) }
    check("Str_get smart") { x_smart_Str_get(mapOf("a" to "v")) }
    check("Str_get smart null") { x_smart_Str_get(null) }
    check("Str_get chainLet") { x_chainLet_Str_get(mapOf("a" to "v")) }
    check("Str_get chainLet null") { x_chainLet_Str_get(null) }
    check("Str_get chainLet2") { x_chainLet2_Str_get(mapOf("a" to "v")) }
    check("Str_get chainLet2 null") { x_chainLet2_Str_get(null) }
    check("Str_get eq") { x_eq_Str_get(mapOf("a" to "v")) }
    check("Str_get eq null") { x_eq_Str_get(null) }
    check("Str_get bang") { x_bang_Str_get(mapOf("a" to "v")) }
    check("Str_get bang null") { x_bang_Str_get(null) }
    check("Str_get ifv") { x_ifv_Str_get(mapOf("a" to "v")) }
    check("Str_get ifv null") { x_ifv_Str_get(null) }
    check("Str_get whenv") { x_whenv_Str_get(mapOf("a" to "v")) }
    check("Str_get whenv null") { x_whenv_Str_get(null) }
    check("Str_get tryv") { x_tryv_Str_get(mapOf("a" to "v")) }
    check("Str_get tryv null") { x_tryv_Str_get(null) }
    check("Str_get lam") { x_lam_Str_get(mapOf("a" to "v")) }
    check("Str_get lam null") { x_lam_Str_get(null) }
    check("Str_get vararg") { x_vararg_Str_get(mapOf("a" to "v")) }
    check("Str_get vararg null") { x_vararg_Str_get(null) }
    check("Str_get takeIf") { x_takeIf_Str_get(mapOf("a" to "v")) }
    check("Str_get takeIf null") { x_takeIf_Str_get(null) }
    check("Str_get box") { x_box_Str_get(mapOf("a" to "v")) }
    check("Str_get box null") { x_box_Str_get(null) }
    check("Str_get asQ") { x_asQ_Str_get(mapOf("a" to "v")) }
    check("Str_get asQ null") { x_asQ_Str_get(null) }
    check("Str_get text") { x_text_Str_get(mapOf("a" to "v")) }
    check("Str_get text null") { x_text_Str_get(null) }
    check("Str_get arith") { x_arith_Str_get(mapOf("a" to "v")) }
    check("Str_get arith null") { x_arith_Str_get(null) }
    check("Str_get arithSmart") { x_arithSmart_Str_get(mapOf("a" to "v")) }
    check("Str_get arithSmart null") { x_arithSmart_Str_get(null) }
    check("Str_idx param") { rPar_Str_idx(listOf("v")) }
    check("Str_idx param null") { rPar_Str_idx(null) }
    check("Str_idx val") { rVal_Str_idx() }
    check("Str_idx var") { rVar_Str_idx() }
    check("Str_idx prop") { rProp_Str_idx() }
    check("Str_idx call") { rCall_Str_idx(true) }
    check("Str_idx call null") { rCall_Str_idx(false) }
    check("Str_idx inlined param") { iPar_Str_idx(listOf("v")) }
    check("Str_idx inlined prop") { iProp_Str_idx() }
    check("Str_idx inlined lib call") { iCall_Str_idx(true) }
    check("Str_idx inlined lib call null") { iCall_Str_idx(false) }
    check("Str_first param") { rPar_Str_first(listOf("v")) }
    check("Str_first param null") { rPar_Str_first(null) }
    check("Str_first val") { rVal_Str_first() }
    check("Str_first var") { rVar_Str_first() }
    check("Str_first prop") { rProp_Str_first() }
    check("Str_first call") { rCall_Str_first(true) }
    check("Str_first call null") { rCall_Str_first(false) }
    check("Str_first inlined param") { iPar_Str_first(listOf("v")) }
    check("Str_first inlined prop") { iProp_Str_first() }
    check("Str_first inlined lib call") { iCall_Str_first(true) }
    check("Str_first inlined lib call null") { iCall_Str_first(false) }
    check("Str_item param") { rPar_Str_item(Box<String>("v")) }
    check("Str_item param null") { rPar_Str_item(null) }
    check("Str_item val") { rVal_Str_item() }
    check("Str_item var") { rVar_Str_item() }
    check("Str_item prop") { rProp_Str_item() }
    check("Str_item call") { rCall_Str_item(true) }
    check("Str_item call null") { rCall_Str_item(false) }
    check("Str_item inlined param") { iPar_Str_item(Box<String>("v")) }
    check("Str_item inlined prop") { iProp_Str_item() }
    check("Str_item inlined lib call") { iCall_Str_item(true) }
    check("Str_item inlined lib call null") { iCall_Str_item(false) }
    check("Str_item typedVal") { x_typedVal_Str_item(Box<String>("v")) }
    check("Str_item typedVal null") { x_typedVal_Str_item(null) }
    check("Str_item val") { x_val_Str_item(Box<String>("v")) }
    check("Str_item val null") { x_val_Str_item(null) }
    check("Str_item var") { x_var_Str_item(Box<String>("v")) }
    check("Str_item var null") { x_var_Str_item(null) }
}
fun part900() {
    check("Str_item elvis") { x_elvis_Str_item(Box<String>("v")) }
    check("Str_item elvis null") { x_elvis_Str_item(null) }
    check("Str_item elvisOther") { x_elvisOther_Str_item(Box<String>("v")) }
    check("Str_item elvisOther null") { x_elvisOther_Str_item(null) }
    check("Str_item elvisRet") { x_elvisRet_Str_item(Box<String>("v")) }
    check("Str_item elvisRet null") { x_elvisRet_Str_item(null) }
    check("Str_item elvisThrow") { x_elvisThrow_Str_item(Box<String>("v")) }
    check("Str_item elvisThrow null") { x_elvisThrow_Str_item(null) }
    check("Str_item any") { x_any_Str_item(Box<String>("v")) }
    check("Str_item any null") { x_any_Str_item(null) }
    check("Str_item anyVal") { x_anyVal_Str_item(Box<String>("v")) }
    check("Str_item anyVal null") { x_anyVal_Str_item(null) }
    check("Str_item generic") { x_generic_Str_item(Box<String>("v")) }
    check("Str_item generic null") { x_generic_Str_item(null) }
    check("Str_item genericT") { x_genericT_Str_item(Box<String>("v")) }
    check("Str_item genericT null") { x_genericT_Str_item(null) }
    check("Str_item list") { x_list_Str_item(Box<String>("v")) }
    check("Str_item list null") { x_list_Str_item(null) }
    check("Str_item template") { x_template_Str_item(Box<String>("v")) }
    check("Str_item template null") { x_template_Str_item(null) }
    check("Str_item smart") { x_smart_Str_item(Box<String>("v")) }
    check("Str_item smart null") { x_smart_Str_item(null) }
    check("Str_item chainLet") { x_chainLet_Str_item(Box<String>("v")) }
    check("Str_item chainLet null") { x_chainLet_Str_item(null) }
    check("Str_item chainLet2") { x_chainLet2_Str_item(Box<String>("v")) }
    check("Str_item chainLet2 null") { x_chainLet2_Str_item(null) }
    check("Str_item eq") { x_eq_Str_item(Box<String>("v")) }
    check("Str_item eq null") { x_eq_Str_item(null) }
    check("Str_item bang") { x_bang_Str_item(Box<String>("v")) }
    check("Str_item bang null") { x_bang_Str_item(null) }
    check("Str_item ifv") { x_ifv_Str_item(Box<String>("v")) }
    check("Str_item ifv null") { x_ifv_Str_item(null) }
    check("Str_item whenv") { x_whenv_Str_item(Box<String>("v")) }
    check("Str_item whenv null") { x_whenv_Str_item(null) }
    check("Str_item tryv") { x_tryv_Str_item(Box<String>("v")) }
    check("Str_item tryv null") { x_tryv_Str_item(null) }
    check("Str_item lam") { x_lam_Str_item(Box<String>("v")) }
    check("Str_item lam null") { x_lam_Str_item(null) }
    check("Str_item vararg") { x_vararg_Str_item(Box<String>("v")) }
    check("Str_item vararg null") { x_vararg_Str_item(null) }
    check("Str_item takeIf") { x_takeIf_Str_item(Box<String>("v")) }
    check("Str_item takeIf null") { x_takeIf_Str_item(null) }
    check("Str_item box") { x_box_Str_item(Box<String>("v")) }
    check("Str_item box null") { x_box_Str_item(null) }
    check("Str_item asQ") { x_asQ_Str_item(Box<String>("v")) }
    check("Str_item asQ null") { x_asQ_Str_item(null) }
    check("Str_item text") { x_text_Str_item(Box<String>("v")) }
    check("Str_item text null") { x_text_Str_item(null) }
    check("Str_item arith") { x_arith_Str_item(Box<String>("v")) }
    check("Str_item arith null") { x_arith_Str_item(null) }
    check("Str_item arithSmart") { x_arithSmart_Str_item(Box<String>("v")) }
    check("Str_item arithSmart null") { x_arithSmart_Str_item(null) }
    check("Str_slot param") { rPar_Str_slot(Box<String>("v")) }
    check("Str_slot param null") { rPar_Str_slot(null) }
    check("Str_slot val") { rVal_Str_slot() }
    check("Str_slot var") { rVar_Str_slot() }
    check("Str_slot prop") { rProp_Str_slot() }
    check("Str_slot call") { rCall_Str_slot(true) }
    check("Str_slot call null") { rCall_Str_slot(false) }
    check("Str_slot inlined param") { iPar_Str_slot(Box<String>("v")) }
    check("Str_slot inlined prop") { iProp_Str_slot() }
    check("Str_slot inlined lib call") { iCall_Str_slot(true) }
    check("Str_slot inlined lib call null") { iCall_Str_slot(false) }
    check("Str_fn param") { rPar_Str_fn(Box<String>("v")) }
    check("Str_fn param null") { rPar_Str_fn(null) }
    check("Str_fn val") { rVal_Str_fn() }
    check("Str_fn var") { rVar_Str_fn() }
    check("Str_fn prop") { rProp_Str_fn() }
    check("Str_fn call") { rCall_Str_fn(true) }
    check("Str_fn call null") { rCall_Str_fn(false) }
    check("Str_fn inlined param") { iPar_Str_fn(Box<String>("v")) }
    check("Str_fn inlined prop") { iProp_Str_fn() }
    check("Str_fn inlined lib call") { iCall_Str_fn(true) }
    check("Str_fn inlined lib call null") { iCall_Str_fn(false) }
    check("Str_put param") { rPar_Str_put(mutableMapOf("a" to "v")) }
    check("Str_put param null") { rPar_Str_put(null) }
    check("Str_put val") { rVal_Str_put() }
    check("Str_put var") { rVar_Str_put() }
    check("Str_put prop") { rProp_Str_put() }
    check("Str_put call") { rCall_Str_put(true) }
    check("Str_put call null") { rCall_Str_put(false) }
    check("Str_put inlined param") { iPar_Str_put(mutableMapOf("a" to "v")) }
    check("Str_put inlined prop") { iProp_Str_put() }
    check("Str_put inlined lib call") { iCall_Str_put(true) }
    check("Str_put inlined lib call null") { iCall_Str_put(false) }
    check("Str ext on nullable") { vr_Str("v") }
    check("Str ext on nullable null") { vr_Str(null) }
    check("Str let libId") { vl_Str("v") }
    check("Str let libId null") { vl_Str(null) }
    check("Str let 1") { vh_Str("v") }
    check("Str libGet") { lg_Str(mapOf("a" to "v")) }
    check("Str libGet null") { lg_Str(null) }
    check("Str libOr") { lo_Str("v") }
    check("Str libOr null") { lo_Str(null) }
    check("Str ?: same") { el_Str_same("v") }
    check("Str ?: same null") { el_Str_same(null) }
    check("Str ?: txt") { el_Str_txt("v") }
    check("Str ?: txt null") { el_Str_txt(null) }
    check("Str ?: lng") { el_Str_lng("v") }
    check("Str ?: lng null") { el_Str_lng(null) }
    check("Str ?: dbl") { el_Str_dbl("v") }
    check("Str ?: dbl null") { el_Str_dbl(null) }
    check("Str ?: int") { el_Str_int("v") }
    check("Str ?: int null") { el_Str_int(null) }
    check("Str ?: bool") { el_Str_bool("v") }
    check("Str ?: bool null") { el_Str_bool(null) }
    check("Str ?: null") { el_Str_null("v") }
    check("Str ?: null null") { el_Str_null(null) }
    check("Str ?: list") { el_Str_list("v") }
    check("Str ?: list null") { el_Str_list(null) }
    check("Str ?: en") { el_Str_en("v") }
    check("Str ?: en null") { el_Str_en(null) }
    check("Str ?: nullable") { en_Str("v", "w") }
    check("Str ?: nullable 2") { en_Str(null, "w") }
    check("Str ?: nullable 3") { en_Str(null, null) }
    check("Str chain") { e3_Str(null, "v") }
    check("Str chain 2") { e3_Str(null, null) }
    check("Str ?: generic") { ega_Str(null, mapOf("a" to "v")) }
    check("Str ?: generic 2") { ega_Str("w", mapOf("a" to "v")) }
    check("Str ?: smart") { esm_Str(null, "v") }
    check("Str ?: smart 2") { esm_Str("w", "v") }
    check("Str is-smart ?:") { esa_Str("v", null) }
    check("Str is-smart ?: 2") { esa_Str(null, "v") }
    check("Str ?: return") { er_Str("v") }
    check("Str ?: return null") { er_Str(null) }
    check("Str ?: throw") { et_Str("v") }
    check("Str ?: throw null") { et_Str(null) }
    check("Str inlined ?:") { ei_Str(null, "v") }
    check("Str ?: run null") { ev_Str(null) }
    check("Str ?: takeIf") { ek_Str(null) }
    check("Str ?: takeIf 2") { ek_Str("v") }
    check("Str !!") { eb_Str("v") }
    check("Str !! null") { eb_Str(null) }
    check("Str !! generic") { ebg_Str(mapOf("a" to "v")) }
    check("Str !! generic null") { ebg_Str(mapOf()) }
    check("Str !! inlined") { ebi_Str(mapOf("a" to "v")) }
    check("Str as?") { ec_Str("v") }
    check("Str as? miss") { ec_Str(listOf(1)) }
    check("Str as? ?:") { ece_Str("v") }
    check("Str as? ?: miss") { ece_Str(listOf(1)) }
    check("Str if generic") { ji_Str(true, mapOf("a" to "v")) }
    check("Str if generic null") { ji_Str(false, mapOf("a" to "v")) }
    check("Str if any") { jj_Str(true, "v") }
    check("Str if any null") { jj_Str(true, null) }
    check("Str when 0") { jw_Str(0, mapOf("a" to "v"), "v") }
    check("Str when 1") { jw_Str(1, mapOf("a" to "v"), "v") }
    check("Str when 2") { jw_Str(2, mapOf("a" to "v"), "v") }
    check("Str when 3") { jw_Str(3, mapOf("a" to "v"), "v") }
    check("Str when 4") { jw_Str(4, mapOf("a" to "v"), "v") }
    check("Str try") { jt_Str(mapOf("a" to "v")) }
}
fun part1050() {
    check("Str member a") { G_Str(Box("v"), null).a() }
    check("Str member a null") { G_Str(null, null).a() }
    check("Str member s") { G_Str(Box("v"), null).s() }
    check("Str member s null") { G_Str(null, null).s() }
    check("Str member d") { G_Str(Box("v"), null).d() }
    check("Str member d null") { G_Str(null, null).d() }
    check("Long gen safe") { gs(Box<Long>(4294967301L)) }
    check("Long gen safe null") { gs<Long>(null) }
    check("Long gen elvis") { ge<Long>(null, 4294967301L) }
    check("Long gen def") { gd(null, 4294967301L) }
    check("Char gen safe") { gs(Box<Char>('x')) }
    check("Char gen safe null") { gs<Char>(null) }
    check("Char gen elvis") { ge<Char>(null, 'x') }
    check("Char gen def") { gd(null, 'x') }
    check("ULong gen safe") { gs(Box<ULong>(18446744073709551615uL)) }
    check("ULong gen safe null") { gs<ULong>(null) }
    check("ULong gen elvis") { ge<ULong>(null, 18446744073709551615uL) }
    check("ULong gen def") { gd(null, 18446744073709551615uL) }
    check("Str gen safe") { gs(Box<String>("v")) }
    check("Str gen safe null") { gs<String>(null) }
    check("Str gen elvis") { ge<String>(null, "v") }
    check("Str gen def") { gd(null, "v") }
    check("evaluation count") { counted() }
}
fun main() {
    part0()
    part150()
    part300()
    part450()
    part600()
    part750()
    part900()
    part1050()
}
