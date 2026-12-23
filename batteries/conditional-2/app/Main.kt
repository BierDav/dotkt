val p_Int_get: Map<String, Int>? = mapOf("a" to 5)
var q_Int_get: Map<String, Int>? = mapOf("a" to 5)
fun c_Int_get(o: Boolean): Map<String, Int>? = if (o) mapOf("a" to 5) else null
fun rPar_Int_get(m: Map<String, Int>?): Int? = m?.get("a")
fun rVal_Int_get(): Int? { val m: Map<String, Int>? = c_Int_get(true); return m?.get("a") }
fun rVar_Int_get(): Int? { var m: Map<String, Int>? = null; m = c_Int_get(true); return m?.get("a") }
fun rProp_Int_get(): Int? = p_Int_get?.get("a")
fun rCall_Int_get(o: Boolean): Int? = c_Int_get(o)?.get("a")
fun iPar_Int_get(m: Map<String, Int>?): Int? = run { m?.get("a") }
fun iProp_Int_get(): Int? = run { p_Int_get?.get("a") }
fun iCall_Int_get(o: Boolean): Int? = libRun { c_Int_get(o)?.get("a") }
fun x_typedVal_Int_get(m: Map<String, Int>?): Int? { val r: Int? = m?.get("a"); return r }
fun x_val_Int_get(m: Map<String, Int>?): Int? { val r = m?.get("a"); return r }
fun x_var_Int_get(m: Map<String, Int>?): Int? { var r: Int? = null; r = m?.get("a"); return r }
fun x_elvis_Int_get(m: Map<String, Int>?): Int = m?.get("a") ?: 9
fun x_elvisOther_Int_get(m: Map<String, Int>?): Any = m?.get("a") ?: "none"
fun x_elvisRet_Int_get(m: Map<String, Int>?): Any { val r = m?.get("a") ?: return "ret"; return r }
fun x_elvisThrow_Int_get(m: Map<String, Int>?): Any = m?.get("a") ?: throw IllegalStateException()
fun x_any_Int_get(m: Map<String, Int>?): Any? = m?.get("a")
fun x_anyVal_Int_get(m: Map<String, Int>?): Any? { val r: Any? = m?.get("a"); return r }
fun x_generic_Int_get(m: Map<String, Int>?): Any? = libId(m?.get("a"))
fun x_genericT_Int_get(m: Map<String, Int>?): Int? = libId<Int>(m?.get("a"))
fun x_list_Int_get(m: Map<String, Int>?): Any? = listOf(m?.get("a"))
fun x_template_Int_get(m: Map<String, Int>?): String = "<${m?.get("a") == null}>"
fun x_smart_Int_get(m: Map<String, Int>?): Any? { val r = m?.get("a"); if (r != null) { val s: Int = r; return s }; return "none" }
fun x_chainLet_Int_get(m: Map<String, Int>?): Any? = m?.get("a")?.let { libId(it) }
fun x_chainLet2_Int_get(m: Map<String, Int>?): Int? = m?.get("a")?.let { x -> m?.get("a")?.let { x } }
fun x_eq_Int_get(m: Map<String, Int>?): Boolean = m?.get("a") == 5
fun x_bang_Int_get(m: Map<String, Int>?): Int = m?.get("a")!!
fun x_ifv_Int_get(m: Map<String, Int>?): Int? = if (m === null) null else m?.get("a")
fun x_whenv_Int_get(m: Map<String, Int>?): Any? = when (val r = m?.get("a")) { null -> "none"; 5 -> r; else -> "other" }
fun x_tryv_Int_get(m: Map<String, Int>?): Int? = try { m?.get("a") } finally { }
fun x_lam_Int_get(m: Map<String, Int>?): Any? { val f = { m?.get("a") }; return f() }
fun x_vararg_Int_get(m: Map<String, Int>?): Any? = listOf<Int?>(9, m?.get("a"))
fun x_takeIf_Int_get(m: Map<String, Int>?): Int? = m?.get("a")?.takeIf { it == 5 }
fun x_box_Int_get(m: Map<String, Int>?): Any? = Box(m?.get("a")).item
fun x_asQ_Int_get(m: Map<String, Int>?): Any? = (m?.get("a") as Any?) as? Int
fun x_text_Int_get(m: Map<String, Int>?): String = "<${m?.get("a") ?: "none"}>"
fun x_arith_Int_get(m: Map<String, Int>?): Any? { val r = m?.get("a") ?: 9; return r+1 }
fun x_arithSmart_Int_get(m: Map<String, Int>?): Any? { val r = m?.get("a"); return if (r != null) r+1 else null }
val p_Int_idx: List<Int>? = listOf(5)
var q_Int_idx: List<Int>? = listOf(5)
fun c_Int_idx(o: Boolean): List<Int>? = if (o) listOf(5) else null
fun rPar_Int_idx(m: List<Int>?): Int? = m?.getOrNull(0)
fun rVal_Int_idx(): Int? { val m: List<Int>? = c_Int_idx(true); return m?.getOrNull(0) }
fun rVar_Int_idx(): Int? { var m: List<Int>? = null; m = c_Int_idx(true); return m?.getOrNull(0) }
fun rProp_Int_idx(): Int? = p_Int_idx?.getOrNull(0)
fun rCall_Int_idx(o: Boolean): Int? = c_Int_idx(o)?.getOrNull(0)
fun iPar_Int_idx(m: List<Int>?): Int? = run { m?.getOrNull(0) }
fun iProp_Int_idx(): Int? = run { p_Int_idx?.getOrNull(0) }
fun iCall_Int_idx(o: Boolean): Int? = libRun { c_Int_idx(o)?.getOrNull(0) }
val p_Int_first: List<Int>? = listOf(5)
var q_Int_first: List<Int>? = listOf(5)
fun c_Int_first(o: Boolean): List<Int>? = if (o) listOf(5) else null
fun rPar_Int_first(m: List<Int>?): Int? = m?.firstOrNull()
fun rVal_Int_first(): Int? { val m: List<Int>? = c_Int_first(true); return m?.firstOrNull() }
fun rVar_Int_first(): Int? { var m: List<Int>? = null; m = c_Int_first(true); return m?.firstOrNull() }
fun rProp_Int_first(): Int? = p_Int_first?.firstOrNull()
fun rCall_Int_first(o: Boolean): Int? = c_Int_first(o)?.firstOrNull()
fun iPar_Int_first(m: List<Int>?): Int? = run { m?.firstOrNull() }
fun iProp_Int_first(): Int? = run { p_Int_first?.firstOrNull() }
fun iCall_Int_first(o: Boolean): Int? = libRun { c_Int_first(o)?.firstOrNull() }
val p_Int_item: Box<Int>? = Box<Int>(5)
var q_Int_item: Box<Int>? = Box<Int>(5)
fun c_Int_item(o: Boolean): Box<Int>? = if (o) Box<Int>(5) else null
fun rPar_Int_item(m: Box<Int>?): Int? = m?.item
fun rVal_Int_item(): Int? { val m: Box<Int>? = c_Int_item(true); return m?.item }
fun rVar_Int_item(): Int? { var m: Box<Int>? = null; m = c_Int_item(true); return m?.item }
fun rProp_Int_item(): Int? = p_Int_item?.item
fun rCall_Int_item(o: Boolean): Int? = c_Int_item(o)?.item
fun iPar_Int_item(m: Box<Int>?): Int? = run { m?.item }
fun iProp_Int_item(): Int? = run { p_Int_item?.item }
fun iCall_Int_item(o: Boolean): Int? = libRun { c_Int_item(o)?.item }
fun x_typedVal_Int_item(m: Box<Int>?): Int? { val r: Int? = m?.item; return r }
fun x_val_Int_item(m: Box<Int>?): Int? { val r = m?.item; return r }
fun x_var_Int_item(m: Box<Int>?): Int? { var r: Int? = null; r = m?.item; return r }
fun x_elvis_Int_item(m: Box<Int>?): Int = m?.item ?: 9
fun x_elvisOther_Int_item(m: Box<Int>?): Any = m?.item ?: "none"
fun x_elvisRet_Int_item(m: Box<Int>?): Any { val r = m?.item ?: return "ret"; return r }
fun x_elvisThrow_Int_item(m: Box<Int>?): Any = m?.item ?: throw IllegalStateException()
fun x_any_Int_item(m: Box<Int>?): Any? = m?.item
fun x_anyVal_Int_item(m: Box<Int>?): Any? { val r: Any? = m?.item; return r }
fun x_generic_Int_item(m: Box<Int>?): Any? = libId(m?.item)
fun x_genericT_Int_item(m: Box<Int>?): Int? = libId<Int>(m?.item)
fun x_list_Int_item(m: Box<Int>?): Any? = listOf(m?.item)
fun x_template_Int_item(m: Box<Int>?): String = "<${m?.item == null}>"
fun x_smart_Int_item(m: Box<Int>?): Any? { val r = m?.item; if (r != null) { val s: Int = r; return s }; return "none" }
fun x_chainLet_Int_item(m: Box<Int>?): Any? = m?.item?.let { libId(it) }
fun x_chainLet2_Int_item(m: Box<Int>?): Int? = m?.item?.let { x -> m?.item?.let { x } }
fun x_eq_Int_item(m: Box<Int>?): Boolean = m?.item == 5
fun x_bang_Int_item(m: Box<Int>?): Int = m?.item!!
fun x_ifv_Int_item(m: Box<Int>?): Int? = if (m === null) null else m?.item
fun x_whenv_Int_item(m: Box<Int>?): Any? = when (val r = m?.item) { null -> "none"; 5 -> r; else -> "other" }
fun x_tryv_Int_item(m: Box<Int>?): Int? = try { m?.item } finally { }
fun x_lam_Int_item(m: Box<Int>?): Any? { val f = { m?.item }; return f() }
fun x_vararg_Int_item(m: Box<Int>?): Any? = listOf<Int?>(9, m?.item)
fun x_takeIf_Int_item(m: Box<Int>?): Int? = m?.item?.takeIf { it == 5 }
fun x_box_Int_item(m: Box<Int>?): Any? = Box(m?.item).item
fun x_asQ_Int_item(m: Box<Int>?): Any? = (m?.item as Any?) as? Int
fun x_text_Int_item(m: Box<Int>?): String = "<${m?.item ?: "none"}>"
fun x_arith_Int_item(m: Box<Int>?): Any? { val r = m?.item ?: 9; return r+1 }
fun x_arithSmart_Int_item(m: Box<Int>?): Any? { val r = m?.item; return if (r != null) r+1 else null }
val p_Int_slot: Box<Int>? = Box<Int>(5)
var q_Int_slot: Box<Int>? = Box<Int>(5)
fun c_Int_slot(o: Boolean): Box<Int>? = if (o) Box<Int>(5) else null
fun rPar_Int_slot(m: Box<Int>?): Int? = m?.slot
fun rVal_Int_slot(): Int? { val m: Box<Int>? = c_Int_slot(true); return m?.slot }
fun rVar_Int_slot(): Int? { var m: Box<Int>? = null; m = c_Int_slot(true); return m?.slot }
fun rProp_Int_slot(): Int? = p_Int_slot?.slot
fun rCall_Int_slot(o: Boolean): Int? = c_Int_slot(o)?.slot
fun iPar_Int_slot(m: Box<Int>?): Int? = run { m?.slot }
fun iProp_Int_slot(): Int? = run { p_Int_slot?.slot }
fun iCall_Int_slot(o: Boolean): Int? = libRun { c_Int_slot(o)?.slot }
val p_Int_fn: Box<Int>? = Box<Int>(5)
var q_Int_fn: Box<Int>? = Box<Int>(5)
fun c_Int_fn(o: Boolean): Box<Int>? = if (o) Box<Int>(5) else null
fun rPar_Int_fn(m: Box<Int>?): Int? = m?.get()
fun rVal_Int_fn(): Int? { val m: Box<Int>? = c_Int_fn(true); return m?.get() }
fun rVar_Int_fn(): Int? { var m: Box<Int>? = null; m = c_Int_fn(true); return m?.get() }
fun rProp_Int_fn(): Int? = p_Int_fn?.get()
fun rCall_Int_fn(o: Boolean): Int? = c_Int_fn(o)?.get()
fun iPar_Int_fn(m: Box<Int>?): Int? = run { m?.get() }
fun iProp_Int_fn(): Int? = run { p_Int_fn?.get() }
fun iCall_Int_fn(o: Boolean): Int? = libRun { c_Int_fn(o)?.get() }
val p_Int_put: MutableMap<String, Int>? = mutableMapOf("a" to 5)
var q_Int_put: MutableMap<String, Int>? = mutableMapOf("a" to 5)
fun c_Int_put(o: Boolean): MutableMap<String, Int>? = if (o) mutableMapOf("a" to 5) else null
fun rPar_Int_put(m: MutableMap<String, Int>?): Int? = m?.put("a", 9)
fun rVal_Int_put(): Int? { val m: MutableMap<String, Int>? = c_Int_put(true); return m?.put("a", 9) }
fun rVar_Int_put(): Int? { var m: MutableMap<String, Int>? = null; m = c_Int_put(true); return m?.put("a", 9) }
fun rProp_Int_put(): Int? = p_Int_put?.put("a", 9)
fun rCall_Int_put(o: Boolean): Int? = c_Int_put(o)?.put("a", 9)
fun iPar_Int_put(m: MutableMap<String, Int>?): Int? = run { m?.put("a", 9) }
fun iProp_Int_put(): Int? = run { p_Int_put?.put("a", 9) }
fun iCall_Int_put(o: Boolean): Int? = libRun { c_Int_put(o)?.put("a", 9) }
fun <R> Int_ext(x: R): R? = x
fun Int.e_Int(): Int? = libId(this)
fun vr_Int(a: Int?): Int? = a?.e_Int()
fun vl_Int(a: Int?): Int? = a?.let { libId(it) }
fun vh_Int(a: Int?): Int? = a?.let { 1 }
fun lg_Int(m: Map<String, Int>?): Int? = libGet(m, "a")
fun lo_Int(a: Int?): Int = a.libOr { 9 }
fun el_Int_same(a: Int?): Any? = a ?: 9
fun el_Int_txt(a: Int?): Any? = a ?: "none"
fun el_Int_lng(a: Int?): Any? = a ?: 4294967296L
fun el_Int_dbl(a: Int?): Any? = a ?: 1.5
fun el_Int_int(a: Int?): Any? = a ?: 7
fun el_Int_bool(a: Int?): Any? = a ?: true
fun el_Int_null(a: Int?): Any? = a ?: null
fun el_Int_list(a: Int?): Any? = a ?: listOf(1)
fun el_Int_en(a: Int?): Any? = a ?: Level.A
fun en_Int(a: Int?, b: Int?): Int? = a ?: b
fun e3_Int(a: Int?, b: Int?): Int = a ?: b ?: 9
fun ega_Int(a: Int?, m: Map<String, Int>): Int? = a ?: m["a"]
fun esm_Int(a: Int?, b: Int?): Int { if (b != null) return a ?: b; return 9 }
fun esa_Int(a: Any?, b: Int?): Any? = if (a is Int?) a ?: b else 1
fun er_Int(a: Int?): Any? { val x = a ?: return "r"; return x }
fun et_Int(a: Int?): Int = a ?: throw IllegalStateException()
fun ei_Int(a: Int?, b: Int?): Any? = libId(run { a ?: b })
fun ev_Int(a: Int?): Int? = a ?: run { null }
fun ek_Int(a: Int?): Int? = a ?: 9.takeIf { it == 5 }
fun eb_Int(a: Int?): Int = a!!
fun ebg_Int(m: Map<String, Int>): Int = m["a"]!!
fun ebi_Int(m: Map<String, Int>): Any? = run { m["a"]!! }
fun ec_Int(a: Any?): Int? = a as? Int
fun ece_Int(a: Any?): Any = a as? Int ?: "none"
fun ji_Int(c: Boolean, m: Map<String, Int>): Int? = if (c) m["a"] else null
fun jj_Int(c: Boolean, a: Int?): Any? = if (c) a else "none"
fun jw_Int(c: Int, m: Map<String, Int>, a: Int?): Any? = run { when (c) { 0 -> m["a"]; 1 -> a; 2 -> 9; 3 -> null; else -> "t" } }
fun jt_Int(m: Map<String, Int>): Int? = try { m["a"] } catch (e: Exception) { null }
class G_Int(val b: Box<Int>?, var n: Int?) { fun a(): Int? = b?.item; fun s(): Int? = n ?: b?.item; fun d() = b?.orElse(9) }
val p_Boolean_get: Map<String, Boolean>? = mapOf("a" to true)
var q_Boolean_get: Map<String, Boolean>? = mapOf("a" to true)
fun c_Boolean_get(o: Boolean): Map<String, Boolean>? = if (o) mapOf("a" to true) else null
fun rPar_Boolean_get(m: Map<String, Boolean>?): Boolean? = m?.get("a")
fun rVal_Boolean_get(): Boolean? { val m: Map<String, Boolean>? = c_Boolean_get(true); return m?.get("a") }
fun rVar_Boolean_get(): Boolean? { var m: Map<String, Boolean>? = null; m = c_Boolean_get(true); return m?.get("a") }
fun rProp_Boolean_get(): Boolean? = p_Boolean_get?.get("a")
fun rCall_Boolean_get(o: Boolean): Boolean? = c_Boolean_get(o)?.get("a")
fun iPar_Boolean_get(m: Map<String, Boolean>?): Boolean? = run { m?.get("a") }
fun iProp_Boolean_get(): Boolean? = run { p_Boolean_get?.get("a") }
fun iCall_Boolean_get(o: Boolean): Boolean? = libRun { c_Boolean_get(o)?.get("a") }
fun x_typedVal_Boolean_get(m: Map<String, Boolean>?): Boolean? { val r: Boolean? = m?.get("a"); return r }
fun x_val_Boolean_get(m: Map<String, Boolean>?): Boolean? { val r = m?.get("a"); return r }
fun x_var_Boolean_get(m: Map<String, Boolean>?): Boolean? { var r: Boolean? = null; r = m?.get("a"); return r }
fun x_elvis_Boolean_get(m: Map<String, Boolean>?): Boolean = m?.get("a") ?: false
fun x_elvisOther_Boolean_get(m: Map<String, Boolean>?): Any = m?.get("a") ?: "none"
fun x_elvisRet_Boolean_get(m: Map<String, Boolean>?): Any { val r = m?.get("a") ?: return "ret"; return r }
fun x_elvisThrow_Boolean_get(m: Map<String, Boolean>?): Any = m?.get("a") ?: throw IllegalStateException()
fun x_any_Boolean_get(m: Map<String, Boolean>?): Any? = m?.get("a")
fun x_anyVal_Boolean_get(m: Map<String, Boolean>?): Any? { val r: Any? = m?.get("a"); return r }
fun x_generic_Boolean_get(m: Map<String, Boolean>?): Any? = libId(m?.get("a"))
fun x_genericT_Boolean_get(m: Map<String, Boolean>?): Boolean? = libId<Boolean>(m?.get("a"))
fun x_list_Boolean_get(m: Map<String, Boolean>?): Any? = listOf(m?.get("a"))
fun x_template_Boolean_get(m: Map<String, Boolean>?): String = "<${m?.get("a") == null}>"
fun x_smart_Boolean_get(m: Map<String, Boolean>?): Any? { val r = m?.get("a"); if (r != null) { val s: Boolean = r; return s }; return "none" }
fun x_chainLet_Boolean_get(m: Map<String, Boolean>?): Any? = m?.get("a")?.let { libId(it) }
fun x_chainLet2_Boolean_get(m: Map<String, Boolean>?): Boolean? = m?.get("a")?.let { x -> m?.get("a")?.let { x } }
fun x_eq_Boolean_get(m: Map<String, Boolean>?): Boolean = m?.get("a") == true
fun x_bang_Boolean_get(m: Map<String, Boolean>?): Boolean = m?.get("a")!!
fun x_ifv_Boolean_get(m: Map<String, Boolean>?): Boolean? = if (m === null) null else m?.get("a")
fun x_whenv_Boolean_get(m: Map<String, Boolean>?): Any? = when (val r = m?.get("a")) { null -> "none"; true -> r; else -> "other" }
fun x_tryv_Boolean_get(m: Map<String, Boolean>?): Boolean? = try { m?.get("a") } finally { }
fun x_lam_Boolean_get(m: Map<String, Boolean>?): Any? { val f = { m?.get("a") }; return f() }
fun x_vararg_Boolean_get(m: Map<String, Boolean>?): Any? = listOf<Boolean?>(false, m?.get("a"))
fun x_takeIf_Boolean_get(m: Map<String, Boolean>?): Boolean? = m?.get("a")?.takeIf { it == true }
fun x_box_Boolean_get(m: Map<String, Boolean>?): Any? = Box(m?.get("a")).item
fun x_asQ_Boolean_get(m: Map<String, Boolean>?): Any? = (m?.get("a") as Any?) as? Boolean
fun x_arith_Boolean_get(m: Map<String, Boolean>?): Any? { val r = m?.get("a") ?: false; return !r }
fun x_arithSmart_Boolean_get(m: Map<String, Boolean>?): Any? { val r = m?.get("a"); return if (r != null) !r else null }
val p_Boolean_idx: List<Boolean>? = listOf(true)
var q_Boolean_idx: List<Boolean>? = listOf(true)
fun c_Boolean_idx(o: Boolean): List<Boolean>? = if (o) listOf(true) else null
fun rPar_Boolean_idx(m: List<Boolean>?): Boolean? = m?.getOrNull(0)
fun rVal_Boolean_idx(): Boolean? { val m: List<Boolean>? = c_Boolean_idx(true); return m?.getOrNull(0) }
fun rVar_Boolean_idx(): Boolean? { var m: List<Boolean>? = null; m = c_Boolean_idx(true); return m?.getOrNull(0) }
fun rProp_Boolean_idx(): Boolean? = p_Boolean_idx?.getOrNull(0)
fun rCall_Boolean_idx(o: Boolean): Boolean? = c_Boolean_idx(o)?.getOrNull(0)
fun iPar_Boolean_idx(m: List<Boolean>?): Boolean? = run { m?.getOrNull(0) }
fun iProp_Boolean_idx(): Boolean? = run { p_Boolean_idx?.getOrNull(0) }
fun iCall_Boolean_idx(o: Boolean): Boolean? = libRun { c_Boolean_idx(o)?.getOrNull(0) }
val p_Boolean_first: List<Boolean>? = listOf(true)
var q_Boolean_first: List<Boolean>? = listOf(true)
fun c_Boolean_first(o: Boolean): List<Boolean>? = if (o) listOf(true) else null
fun rPar_Boolean_first(m: List<Boolean>?): Boolean? = m?.firstOrNull()
fun rVal_Boolean_first(): Boolean? { val m: List<Boolean>? = c_Boolean_first(true); return m?.firstOrNull() }
fun rVar_Boolean_first(): Boolean? { var m: List<Boolean>? = null; m = c_Boolean_first(true); return m?.firstOrNull() }
fun rProp_Boolean_first(): Boolean? = p_Boolean_first?.firstOrNull()
fun rCall_Boolean_first(o: Boolean): Boolean? = c_Boolean_first(o)?.firstOrNull()
fun iPar_Boolean_first(m: List<Boolean>?): Boolean? = run { m?.firstOrNull() }
fun iProp_Boolean_first(): Boolean? = run { p_Boolean_first?.firstOrNull() }
fun iCall_Boolean_first(o: Boolean): Boolean? = libRun { c_Boolean_first(o)?.firstOrNull() }
val p_Boolean_item: Box<Boolean>? = Box<Boolean>(true)
var q_Boolean_item: Box<Boolean>? = Box<Boolean>(true)
fun c_Boolean_item(o: Boolean): Box<Boolean>? = if (o) Box<Boolean>(true) else null
fun rPar_Boolean_item(m: Box<Boolean>?): Boolean? = m?.item
fun rVal_Boolean_item(): Boolean? { val m: Box<Boolean>? = c_Boolean_item(true); return m?.item }
fun rVar_Boolean_item(): Boolean? { var m: Box<Boolean>? = null; m = c_Boolean_item(true); return m?.item }
fun rProp_Boolean_item(): Boolean? = p_Boolean_item?.item
fun rCall_Boolean_item(o: Boolean): Boolean? = c_Boolean_item(o)?.item
fun iPar_Boolean_item(m: Box<Boolean>?): Boolean? = run { m?.item }
fun iProp_Boolean_item(): Boolean? = run { p_Boolean_item?.item }
fun iCall_Boolean_item(o: Boolean): Boolean? = libRun { c_Boolean_item(o)?.item }
fun x_typedVal_Boolean_item(m: Box<Boolean>?): Boolean? { val r: Boolean? = m?.item; return r }
fun x_val_Boolean_item(m: Box<Boolean>?): Boolean? { val r = m?.item; return r }
fun x_var_Boolean_item(m: Box<Boolean>?): Boolean? { var r: Boolean? = null; r = m?.item; return r }
fun x_elvis_Boolean_item(m: Box<Boolean>?): Boolean = m?.item ?: false
fun x_elvisOther_Boolean_item(m: Box<Boolean>?): Any = m?.item ?: "none"
fun x_elvisRet_Boolean_item(m: Box<Boolean>?): Any { val r = m?.item ?: return "ret"; return r }
fun x_elvisThrow_Boolean_item(m: Box<Boolean>?): Any = m?.item ?: throw IllegalStateException()
fun x_any_Boolean_item(m: Box<Boolean>?): Any? = m?.item
fun x_anyVal_Boolean_item(m: Box<Boolean>?): Any? { val r: Any? = m?.item; return r }
fun x_generic_Boolean_item(m: Box<Boolean>?): Any? = libId(m?.item)
fun x_genericT_Boolean_item(m: Box<Boolean>?): Boolean? = libId<Boolean>(m?.item)
fun x_list_Boolean_item(m: Box<Boolean>?): Any? = listOf(m?.item)
fun x_template_Boolean_item(m: Box<Boolean>?): String = "<${m?.item == null}>"
fun x_smart_Boolean_item(m: Box<Boolean>?): Any? { val r = m?.item; if (r != null) { val s: Boolean = r; return s }; return "none" }
fun x_chainLet_Boolean_item(m: Box<Boolean>?): Any? = m?.item?.let { libId(it) }
fun x_chainLet2_Boolean_item(m: Box<Boolean>?): Boolean? = m?.item?.let { x -> m?.item?.let { x } }
fun x_eq_Boolean_item(m: Box<Boolean>?): Boolean = m?.item == true
fun x_bang_Boolean_item(m: Box<Boolean>?): Boolean = m?.item!!
fun x_ifv_Boolean_item(m: Box<Boolean>?): Boolean? = if (m === null) null else m?.item
fun x_whenv_Boolean_item(m: Box<Boolean>?): Any? = when (val r = m?.item) { null -> "none"; true -> r; else -> "other" }
fun x_tryv_Boolean_item(m: Box<Boolean>?): Boolean? = try { m?.item } finally { }
fun x_lam_Boolean_item(m: Box<Boolean>?): Any? { val f = { m?.item }; return f() }
fun x_vararg_Boolean_item(m: Box<Boolean>?): Any? = listOf<Boolean?>(false, m?.item)
fun x_takeIf_Boolean_item(m: Box<Boolean>?): Boolean? = m?.item?.takeIf { it == true }
fun x_box_Boolean_item(m: Box<Boolean>?): Any? = Box(m?.item).item
fun x_asQ_Boolean_item(m: Box<Boolean>?): Any? = (m?.item as Any?) as? Boolean
fun x_arith_Boolean_item(m: Box<Boolean>?): Any? { val r = m?.item ?: false; return !r }
fun x_arithSmart_Boolean_item(m: Box<Boolean>?): Any? { val r = m?.item; return if (r != null) !r else null }
val p_Boolean_slot: Box<Boolean>? = Box<Boolean>(true)
var q_Boolean_slot: Box<Boolean>? = Box<Boolean>(true)
fun c_Boolean_slot(o: Boolean): Box<Boolean>? = if (o) Box<Boolean>(true) else null
fun rPar_Boolean_slot(m: Box<Boolean>?): Boolean? = m?.slot
fun rVal_Boolean_slot(): Boolean? { val m: Box<Boolean>? = c_Boolean_slot(true); return m?.slot }
fun rVar_Boolean_slot(): Boolean? { var m: Box<Boolean>? = null; m = c_Boolean_slot(true); return m?.slot }
fun rProp_Boolean_slot(): Boolean? = p_Boolean_slot?.slot
fun rCall_Boolean_slot(o: Boolean): Boolean? = c_Boolean_slot(o)?.slot
fun iPar_Boolean_slot(m: Box<Boolean>?): Boolean? = run { m?.slot }
fun iProp_Boolean_slot(): Boolean? = run { p_Boolean_slot?.slot }
fun iCall_Boolean_slot(o: Boolean): Boolean? = libRun { c_Boolean_slot(o)?.slot }
val p_Boolean_fn: Box<Boolean>? = Box<Boolean>(true)
var q_Boolean_fn: Box<Boolean>? = Box<Boolean>(true)
fun c_Boolean_fn(o: Boolean): Box<Boolean>? = if (o) Box<Boolean>(true) else null
fun rPar_Boolean_fn(m: Box<Boolean>?): Boolean? = m?.get()
fun rVal_Boolean_fn(): Boolean? { val m: Box<Boolean>? = c_Boolean_fn(true); return m?.get() }
fun rVar_Boolean_fn(): Boolean? { var m: Box<Boolean>? = null; m = c_Boolean_fn(true); return m?.get() }
fun rProp_Boolean_fn(): Boolean? = p_Boolean_fn?.get()
fun rCall_Boolean_fn(o: Boolean): Boolean? = c_Boolean_fn(o)?.get()
fun iPar_Boolean_fn(m: Box<Boolean>?): Boolean? = run { m?.get() }
fun iProp_Boolean_fn(): Boolean? = run { p_Boolean_fn?.get() }
fun iCall_Boolean_fn(o: Boolean): Boolean? = libRun { c_Boolean_fn(o)?.get() }
val p_Boolean_put: MutableMap<String, Boolean>? = mutableMapOf("a" to true)
var q_Boolean_put: MutableMap<String, Boolean>? = mutableMapOf("a" to true)
fun c_Boolean_put(o: Boolean): MutableMap<String, Boolean>? = if (o) mutableMapOf("a" to true) else null
fun rPar_Boolean_put(m: MutableMap<String, Boolean>?): Boolean? = m?.put("a", false)
fun rVal_Boolean_put(): Boolean? { val m: MutableMap<String, Boolean>? = c_Boolean_put(true); return m?.put("a", false) }
fun rVar_Boolean_put(): Boolean? { var m: MutableMap<String, Boolean>? = null; m = c_Boolean_put(true); return m?.put("a", false) }
fun rProp_Boolean_put(): Boolean? = p_Boolean_put?.put("a", false)
fun rCall_Boolean_put(o: Boolean): Boolean? = c_Boolean_put(o)?.put("a", false)
fun iPar_Boolean_put(m: MutableMap<String, Boolean>?): Boolean? = run { m?.put("a", false) }
fun iProp_Boolean_put(): Boolean? = run { p_Boolean_put?.put("a", false) }
fun iCall_Boolean_put(o: Boolean): Boolean? = libRun { c_Boolean_put(o)?.put("a", false) }
fun <R> Boolean_ext(x: R): R? = x
fun Boolean.e_Boolean(): Boolean? = libId(this)
fun vr_Boolean(a: Boolean?): Boolean? = a?.e_Boolean()
fun vl_Boolean(a: Boolean?): Boolean? = a?.let { libId(it) }
fun vh_Boolean(a: Boolean?): Int? = a?.let { 1 }
fun lg_Boolean(m: Map<String, Boolean>?): Boolean? = libGet(m, "a")
fun lo_Boolean(a: Boolean?): Boolean = a.libOr { false }
fun el_Boolean_same(a: Boolean?): Any? = a ?: false
fun el_Boolean_txt(a: Boolean?): Any? = a ?: "none"
fun el_Boolean_lng(a: Boolean?): Any? = a ?: 4294967296L
fun el_Boolean_dbl(a: Boolean?): Any? = a ?: 1.5
fun el_Boolean_int(a: Boolean?): Any? = a ?: 7
fun el_Boolean_bool(a: Boolean?): Any? = a ?: true
fun el_Boolean_null(a: Boolean?): Any? = a ?: null
fun el_Boolean_list(a: Boolean?): Any? = a ?: listOf(1)
fun el_Boolean_en(a: Boolean?): Any? = a ?: Level.A
fun en_Boolean(a: Boolean?, b: Boolean?): Boolean? = a ?: b
fun e3_Boolean(a: Boolean?, b: Boolean?): Boolean = a ?: b ?: false
fun ega_Boolean(a: Boolean?, m: Map<String, Boolean>): Boolean? = a ?: m["a"]
fun esm_Boolean(a: Boolean?, b: Boolean?): Boolean { if (b != null) return a ?: b; return false }
fun esa_Boolean(a: Any?, b: Boolean?): Any? = if (a is Boolean?) a ?: b else 1
fun er_Boolean(a: Boolean?): Any? { val x = a ?: return "r"; return x }
fun et_Boolean(a: Boolean?): Boolean = a ?: throw IllegalStateException()
fun ei_Boolean(a: Boolean?, b: Boolean?): Any? = libId(run { a ?: b })
fun ev_Boolean(a: Boolean?): Boolean? = a ?: run { null }
fun ek_Boolean(a: Boolean?): Boolean? = a ?: false.takeIf { it == true }
fun eb_Boolean(a: Boolean?): Boolean = a!!
fun ebg_Boolean(m: Map<String, Boolean>): Boolean = m["a"]!!
fun ebi_Boolean(m: Map<String, Boolean>): Any? = run { m["a"]!! }
fun ec_Boolean(a: Any?): Boolean? = a as? Boolean
fun ece_Boolean(a: Any?): Any = a as? Boolean ?: "none"
fun ji_Boolean(c: Boolean, m: Map<String, Boolean>): Boolean? = if (c) m["a"] else null
fun jj_Boolean(c: Boolean, a: Boolean?): Any? = if (c) a else "none"
fun jw_Boolean(c: Int, m: Map<String, Boolean>, a: Boolean?): Any? = run { when (c) { 0 -> m["a"]; 1 -> a; 2 -> false; 3 -> null; else -> "t" } }
fun jt_Boolean(m: Map<String, Boolean>): Boolean? = try { m["a"] } catch (e: Exception) { null }
class G_Boolean(val b: Box<Boolean>?, var n: Boolean?) { fun a(): Boolean? = b?.item; fun s(): Boolean? = n ?: b?.item; fun d() = b?.orElse(false) }
val p_UInt_get: Map<String, UInt>? = mapOf("a" to 4000000000u)
var q_UInt_get: Map<String, UInt>? = mapOf("a" to 4000000000u)
fun c_UInt_get(o: Boolean): Map<String, UInt>? = if (o) mapOf("a" to 4000000000u) else null
fun rPar_UInt_get(m: Map<String, UInt>?): UInt? = m?.get("a")
fun rVal_UInt_get(): UInt? { val m: Map<String, UInt>? = c_UInt_get(true); return m?.get("a") }
fun rVar_UInt_get(): UInt? { var m: Map<String, UInt>? = null; m = c_UInt_get(true); return m?.get("a") }
fun rProp_UInt_get(): UInt? = p_UInt_get?.get("a")
fun rCall_UInt_get(o: Boolean): UInt? = c_UInt_get(o)?.get("a")
fun iPar_UInt_get(m: Map<String, UInt>?): UInt? = run { m?.get("a") }
fun iProp_UInt_get(): UInt? = run { p_UInt_get?.get("a") }
fun iCall_UInt_get(o: Boolean): UInt? = libRun { c_UInt_get(o)?.get("a") }
fun x_typedVal_UInt_get(m: Map<String, UInt>?): UInt? { val r: UInt? = m?.get("a"); return r }
fun x_val_UInt_get(m: Map<String, UInt>?): UInt? { val r = m?.get("a"); return r }
fun x_var_UInt_get(m: Map<String, UInt>?): UInt? { var r: UInt? = null; r = m?.get("a"); return r }
fun x_elvis_UInt_get(m: Map<String, UInt>?): UInt = m?.get("a") ?: 9u
fun x_elvisOther_UInt_get(m: Map<String, UInt>?): Any = m?.get("a") ?: "none"
fun x_elvisRet_UInt_get(m: Map<String, UInt>?): Any { val r = m?.get("a") ?: return "ret"; return r }
fun x_elvisThrow_UInt_get(m: Map<String, UInt>?): Any = m?.get("a") ?: throw IllegalStateException()
fun x_any_UInt_get(m: Map<String, UInt>?): Any? = m?.get("a")
fun x_anyVal_UInt_get(m: Map<String, UInt>?): Any? { val r: Any? = m?.get("a"); return r }
fun x_generic_UInt_get(m: Map<String, UInt>?): Any? = libId(m?.get("a"))
fun x_genericT_UInt_get(m: Map<String, UInt>?): UInt? = libId<UInt>(m?.get("a"))
fun x_list_UInt_get(m: Map<String, UInt>?): Any? = listOf(m?.get("a"))
fun x_template_UInt_get(m: Map<String, UInt>?): String = "<${m?.get("a") == null}>"
fun x_smart_UInt_get(m: Map<String, UInt>?): Any? { val r = m?.get("a"); if (r != null) { val s: UInt = r; return s }; return "none" }
fun x_chainLet_UInt_get(m: Map<String, UInt>?): Any? = m?.get("a")?.let { libId(it) }
fun x_chainLet2_UInt_get(m: Map<String, UInt>?): UInt? = m?.get("a")?.let { x -> m?.get("a")?.let { x } }
fun x_eq_UInt_get(m: Map<String, UInt>?): Boolean = m?.get("a") == 4000000000u
fun x_bang_UInt_get(m: Map<String, UInt>?): UInt = m?.get("a")!!
fun x_ifv_UInt_get(m: Map<String, UInt>?): UInt? = if (m === null) null else m?.get("a")
fun x_whenv_UInt_get(m: Map<String, UInt>?): Any? = when (val r = m?.get("a")) { null -> "none"; 4000000000u -> r; else -> "other" }
fun x_tryv_UInt_get(m: Map<String, UInt>?): UInt? = try { m?.get("a") } finally { }
fun x_lam_UInt_get(m: Map<String, UInt>?): Any? { val f = { m?.get("a") }; return f() }
fun x_vararg_UInt_get(m: Map<String, UInt>?): Any? = listOf<UInt?>(9u, m?.get("a"))
fun x_takeIf_UInt_get(m: Map<String, UInt>?): UInt? = m?.get("a")?.takeIf { it == 4000000000u }
fun x_box_UInt_get(m: Map<String, UInt>?): Any? = Box(m?.get("a")).item
fun x_asQ_UInt_get(m: Map<String, UInt>?): Any? = (m?.get("a") as Any?) as? UInt
fun x_text_UInt_get(m: Map<String, UInt>?): String = "<${m?.get("a") ?: "none"}>"
fun x_arith_UInt_get(m: Map<String, UInt>?): Any? { val r = m?.get("a") ?: 9u; return r+1u }
fun x_arithSmart_UInt_get(m: Map<String, UInt>?): Any? { val r = m?.get("a"); return if (r != null) r+1u else null }
val p_UInt_idx: List<UInt>? = listOf(4000000000u)
var q_UInt_idx: List<UInt>? = listOf(4000000000u)
fun c_UInt_idx(o: Boolean): List<UInt>? = if (o) listOf(4000000000u) else null
fun rPar_UInt_idx(m: List<UInt>?): UInt? = m?.getOrNull(0)
fun rVal_UInt_idx(): UInt? { val m: List<UInt>? = c_UInt_idx(true); return m?.getOrNull(0) }
fun rVar_UInt_idx(): UInt? { var m: List<UInt>? = null; m = c_UInt_idx(true); return m?.getOrNull(0) }
fun rProp_UInt_idx(): UInt? = p_UInt_idx?.getOrNull(0)
fun rCall_UInt_idx(o: Boolean): UInt? = c_UInt_idx(o)?.getOrNull(0)
fun iPar_UInt_idx(m: List<UInt>?): UInt? = run { m?.getOrNull(0) }
fun iProp_UInt_idx(): UInt? = run { p_UInt_idx?.getOrNull(0) }
fun iCall_UInt_idx(o: Boolean): UInt? = libRun { c_UInt_idx(o)?.getOrNull(0) }
val p_UInt_first: List<UInt>? = listOf(4000000000u)
var q_UInt_first: List<UInt>? = listOf(4000000000u)
fun c_UInt_first(o: Boolean): List<UInt>? = if (o) listOf(4000000000u) else null
fun rPar_UInt_first(m: List<UInt>?): UInt? = m?.firstOrNull()
fun rVal_UInt_first(): UInt? { val m: List<UInt>? = c_UInt_first(true); return m?.firstOrNull() }
fun rVar_UInt_first(): UInt? { var m: List<UInt>? = null; m = c_UInt_first(true); return m?.firstOrNull() }
fun rProp_UInt_first(): UInt? = p_UInt_first?.firstOrNull()
fun rCall_UInt_first(o: Boolean): UInt? = c_UInt_first(o)?.firstOrNull()
fun iPar_UInt_first(m: List<UInt>?): UInt? = run { m?.firstOrNull() }
fun iProp_UInt_first(): UInt? = run { p_UInt_first?.firstOrNull() }
fun iCall_UInt_first(o: Boolean): UInt? = libRun { c_UInt_first(o)?.firstOrNull() }
val p_UInt_item: Box<UInt>? = Box<UInt>(4000000000u)
var q_UInt_item: Box<UInt>? = Box<UInt>(4000000000u)
fun c_UInt_item(o: Boolean): Box<UInt>? = if (o) Box<UInt>(4000000000u) else null
fun rPar_UInt_item(m: Box<UInt>?): UInt? = m?.item
fun rVal_UInt_item(): UInt? { val m: Box<UInt>? = c_UInt_item(true); return m?.item }
fun rVar_UInt_item(): UInt? { var m: Box<UInt>? = null; m = c_UInt_item(true); return m?.item }
fun rProp_UInt_item(): UInt? = p_UInt_item?.item
fun rCall_UInt_item(o: Boolean): UInt? = c_UInt_item(o)?.item
fun iPar_UInt_item(m: Box<UInt>?): UInt? = run { m?.item }
fun iProp_UInt_item(): UInt? = run { p_UInt_item?.item }
fun iCall_UInt_item(o: Boolean): UInt? = libRun { c_UInt_item(o)?.item }
fun x_typedVal_UInt_item(m: Box<UInt>?): UInt? { val r: UInt? = m?.item; return r }
fun x_val_UInt_item(m: Box<UInt>?): UInt? { val r = m?.item; return r }
fun x_var_UInt_item(m: Box<UInt>?): UInt? { var r: UInt? = null; r = m?.item; return r }
fun x_elvis_UInt_item(m: Box<UInt>?): UInt = m?.item ?: 9u
fun x_elvisOther_UInt_item(m: Box<UInt>?): Any = m?.item ?: "none"
fun x_elvisRet_UInt_item(m: Box<UInt>?): Any { val r = m?.item ?: return "ret"; return r }
fun x_elvisThrow_UInt_item(m: Box<UInt>?): Any = m?.item ?: throw IllegalStateException()
fun x_any_UInt_item(m: Box<UInt>?): Any? = m?.item
fun x_anyVal_UInt_item(m: Box<UInt>?): Any? { val r: Any? = m?.item; return r }
fun x_generic_UInt_item(m: Box<UInt>?): Any? = libId(m?.item)
fun x_genericT_UInt_item(m: Box<UInt>?): UInt? = libId<UInt>(m?.item)
fun x_list_UInt_item(m: Box<UInt>?): Any? = listOf(m?.item)
fun x_template_UInt_item(m: Box<UInt>?): String = "<${m?.item == null}>"
fun x_smart_UInt_item(m: Box<UInt>?): Any? { val r = m?.item; if (r != null) { val s: UInt = r; return s }; return "none" }
fun x_chainLet_UInt_item(m: Box<UInt>?): Any? = m?.item?.let { libId(it) }
fun x_chainLet2_UInt_item(m: Box<UInt>?): UInt? = m?.item?.let { x -> m?.item?.let { x } }
fun x_eq_UInt_item(m: Box<UInt>?): Boolean = m?.item == 4000000000u
fun x_bang_UInt_item(m: Box<UInt>?): UInt = m?.item!!
fun x_ifv_UInt_item(m: Box<UInt>?): UInt? = if (m === null) null else m?.item
fun x_whenv_UInt_item(m: Box<UInt>?): Any? = when (val r = m?.item) { null -> "none"; 4000000000u -> r; else -> "other" }
fun x_tryv_UInt_item(m: Box<UInt>?): UInt? = try { m?.item } finally { }
fun x_lam_UInt_item(m: Box<UInt>?): Any? { val f = { m?.item }; return f() }
fun x_vararg_UInt_item(m: Box<UInt>?): Any? = listOf<UInt?>(9u, m?.item)
fun x_takeIf_UInt_item(m: Box<UInt>?): UInt? = m?.item?.takeIf { it == 4000000000u }
fun x_box_UInt_item(m: Box<UInt>?): Any? = Box(m?.item).item
fun x_asQ_UInt_item(m: Box<UInt>?): Any? = (m?.item as Any?) as? UInt
fun x_text_UInt_item(m: Box<UInt>?): String = "<${m?.item ?: "none"}>"
fun x_arith_UInt_item(m: Box<UInt>?): Any? { val r = m?.item ?: 9u; return r+1u }
fun x_arithSmart_UInt_item(m: Box<UInt>?): Any? { val r = m?.item; return if (r != null) r+1u else null }
val p_UInt_slot: Box<UInt>? = Box<UInt>(4000000000u)
var q_UInt_slot: Box<UInt>? = Box<UInt>(4000000000u)
fun c_UInt_slot(o: Boolean): Box<UInt>? = if (o) Box<UInt>(4000000000u) else null
fun rPar_UInt_slot(m: Box<UInt>?): UInt? = m?.slot
fun rVal_UInt_slot(): UInt? { val m: Box<UInt>? = c_UInt_slot(true); return m?.slot }
fun rVar_UInt_slot(): UInt? { var m: Box<UInt>? = null; m = c_UInt_slot(true); return m?.slot }
fun rProp_UInt_slot(): UInt? = p_UInt_slot?.slot
fun rCall_UInt_slot(o: Boolean): UInt? = c_UInt_slot(o)?.slot
fun iPar_UInt_slot(m: Box<UInt>?): UInt? = run { m?.slot }
fun iProp_UInt_slot(): UInt? = run { p_UInt_slot?.slot }
fun iCall_UInt_slot(o: Boolean): UInt? = libRun { c_UInt_slot(o)?.slot }
val p_UInt_fn: Box<UInt>? = Box<UInt>(4000000000u)
var q_UInt_fn: Box<UInt>? = Box<UInt>(4000000000u)
fun c_UInt_fn(o: Boolean): Box<UInt>? = if (o) Box<UInt>(4000000000u) else null
fun rPar_UInt_fn(m: Box<UInt>?): UInt? = m?.get()
fun rVal_UInt_fn(): UInt? { val m: Box<UInt>? = c_UInt_fn(true); return m?.get() }
fun rVar_UInt_fn(): UInt? { var m: Box<UInt>? = null; m = c_UInt_fn(true); return m?.get() }
fun rProp_UInt_fn(): UInt? = p_UInt_fn?.get()
fun rCall_UInt_fn(o: Boolean): UInt? = c_UInt_fn(o)?.get()
fun iPar_UInt_fn(m: Box<UInt>?): UInt? = run { m?.get() }
fun iProp_UInt_fn(): UInt? = run { p_UInt_fn?.get() }
fun iCall_UInt_fn(o: Boolean): UInt? = libRun { c_UInt_fn(o)?.get() }
val p_UInt_put: MutableMap<String, UInt>? = mutableMapOf("a" to 4000000000u)
var q_UInt_put: MutableMap<String, UInt>? = mutableMapOf("a" to 4000000000u)
fun c_UInt_put(o: Boolean): MutableMap<String, UInt>? = if (o) mutableMapOf("a" to 4000000000u) else null
fun rPar_UInt_put(m: MutableMap<String, UInt>?): UInt? = m?.put("a", 9u)
fun rVal_UInt_put(): UInt? { val m: MutableMap<String, UInt>? = c_UInt_put(true); return m?.put("a", 9u) }
fun rVar_UInt_put(): UInt? { var m: MutableMap<String, UInt>? = null; m = c_UInt_put(true); return m?.put("a", 9u) }
fun rProp_UInt_put(): UInt? = p_UInt_put?.put("a", 9u)
fun rCall_UInt_put(o: Boolean): UInt? = c_UInt_put(o)?.put("a", 9u)
fun iPar_UInt_put(m: MutableMap<String, UInt>?): UInt? = run { m?.put("a", 9u) }
fun iProp_UInt_put(): UInt? = run { p_UInt_put?.put("a", 9u) }
fun iCall_UInt_put(o: Boolean): UInt? = libRun { c_UInt_put(o)?.put("a", 9u) }
fun <R> UInt_ext(x: R): R? = x
fun UInt.e_UInt(): UInt? = libId(this)
fun vr_UInt(a: UInt?): UInt? = a?.e_UInt()
fun vl_UInt(a: UInt?): UInt? = a?.let { libId(it) }
fun vh_UInt(a: UInt?): Int? = a?.let { 1 }
fun lg_UInt(m: Map<String, UInt>?): UInt? = libGet(m, "a")
fun lo_UInt(a: UInt?): UInt = a.libOr { 9u }
fun el_UInt_same(a: UInt?): Any? = a ?: 9u
fun el_UInt_txt(a: UInt?): Any? = a ?: "none"
fun el_UInt_lng(a: UInt?): Any? = a ?: 4294967296L
fun el_UInt_dbl(a: UInt?): Any? = a ?: 1.5
fun el_UInt_int(a: UInt?): Any? = a ?: 7
fun el_UInt_bool(a: UInt?): Any? = a ?: true
fun el_UInt_null(a: UInt?): Any? = a ?: null
fun el_UInt_list(a: UInt?): Any? = a ?: listOf(1)
fun el_UInt_en(a: UInt?): Any? = a ?: Level.A
fun en_UInt(a: UInt?, b: UInt?): UInt? = a ?: b
fun e3_UInt(a: UInt?, b: UInt?): UInt = a ?: b ?: 9u
fun ega_UInt(a: UInt?, m: Map<String, UInt>): UInt? = a ?: m["a"]
fun esm_UInt(a: UInt?, b: UInt?): UInt { if (b != null) return a ?: b; return 9u }
fun esa_UInt(a: Any?, b: UInt?): Any? = if (a is UInt?) a ?: b else 1
fun er_UInt(a: UInt?): Any? { val x = a ?: return "r"; return x }
fun et_UInt(a: UInt?): UInt = a ?: throw IllegalStateException()
fun ei_UInt(a: UInt?, b: UInt?): Any? = libId(run { a ?: b })
fun ev_UInt(a: UInt?): UInt? = a ?: run { null }
fun ek_UInt(a: UInt?): UInt? = a ?: 9u.takeIf { it == 4000000000u }
fun eb_UInt(a: UInt?): UInt = a!!
fun ebg_UInt(m: Map<String, UInt>): UInt = m["a"]!!
fun ebi_UInt(m: Map<String, UInt>): Any? = run { m["a"]!! }
fun ec_UInt(a: Any?): UInt? = a as? UInt
fun ece_UInt(a: Any?): Any = a as? UInt ?: "none"
fun ji_UInt(c: Boolean, m: Map<String, UInt>): UInt? = if (c) m["a"] else null
fun jj_UInt(c: Boolean, a: UInt?): Any? = if (c) a else "none"
fun jw_UInt(c: Int, m: Map<String, UInt>, a: UInt?): Any? = run { when (c) { 0 -> m["a"]; 1 -> a; 2 -> 9u; 3 -> null; else -> "t" } }
fun jt_UInt(m: Map<String, UInt>): UInt? = try { m["a"] } catch (e: Exception) { null }
class G_UInt(val b: Box<UInt>?, var n: UInt?) { fun a(): UInt? = b?.item; fun s(): UInt? = n ?: b?.item; fun d() = b?.orElse(9u) }
val p_VStr_get: Map<String, VStr>? = mapOf("a" to VStr("v"))
var q_VStr_get: Map<String, VStr>? = mapOf("a" to VStr("v"))
fun c_VStr_get(o: Boolean): Map<String, VStr>? = if (o) mapOf("a" to VStr("v")) else null
fun rPar_VStr_get(m: Map<String, VStr>?): VStr? = m?.get("a")
fun rVal_VStr_get(): VStr? { val m: Map<String, VStr>? = c_VStr_get(true); return m?.get("a") }
fun rVar_VStr_get(): VStr? { var m: Map<String, VStr>? = null; m = c_VStr_get(true); return m?.get("a") }
fun rProp_VStr_get(): VStr? = p_VStr_get?.get("a")
fun rCall_VStr_get(o: Boolean): VStr? = c_VStr_get(o)?.get("a")
fun iPar_VStr_get(m: Map<String, VStr>?): VStr? = run { m?.get("a") }
fun iProp_VStr_get(): VStr? = run { p_VStr_get?.get("a") }
fun iCall_VStr_get(o: Boolean): VStr? = libRun { c_VStr_get(o)?.get("a") }
fun x_typedVal_VStr_get(m: Map<String, VStr>?): VStr? { val r: VStr? = m?.get("a"); return r }
fun x_val_VStr_get(m: Map<String, VStr>?): VStr? { val r = m?.get("a"); return r }
fun x_var_VStr_get(m: Map<String, VStr>?): VStr? { var r: VStr? = null; r = m?.get("a"); return r }
fun x_elvis_VStr_get(m: Map<String, VStr>?): VStr = m?.get("a") ?: VStr("w")
fun x_elvisOther_VStr_get(m: Map<String, VStr>?): Any = m?.get("a") ?: "none"
fun x_elvisRet_VStr_get(m: Map<String, VStr>?): Any { val r = m?.get("a") ?: return "ret"; return r }
fun x_elvisThrow_VStr_get(m: Map<String, VStr>?): Any = m?.get("a") ?: throw IllegalStateException()
fun x_any_VStr_get(m: Map<String, VStr>?): Any? = m?.get("a")
fun x_anyVal_VStr_get(m: Map<String, VStr>?): Any? { val r: Any? = m?.get("a"); return r }
fun x_generic_VStr_get(m: Map<String, VStr>?): Any? = libId(m?.get("a"))
fun x_genericT_VStr_get(m: Map<String, VStr>?): VStr? = libId<VStr>(m?.get("a"))
fun x_list_VStr_get(m: Map<String, VStr>?): Any? = listOf(m?.get("a"))
fun x_template_VStr_get(m: Map<String, VStr>?): String = "<${m?.get("a") == null}>"
fun x_smart_VStr_get(m: Map<String, VStr>?): Any? { val r = m?.get("a"); if (r != null) { val s: VStr = r; return s }; return "none" }
fun x_chainLet_VStr_get(m: Map<String, VStr>?): Any? = m?.get("a")?.let { libId(it) }
fun x_chainLet2_VStr_get(m: Map<String, VStr>?): VStr? = m?.get("a")?.let { x -> m?.get("a")?.let { x } }
fun x_eq_VStr_get(m: Map<String, VStr>?): Boolean = m?.get("a") == VStr("v")
fun x_bang_VStr_get(m: Map<String, VStr>?): VStr = m?.get("a")!!
fun x_ifv_VStr_get(m: Map<String, VStr>?): VStr? = if (m === null) null else m?.get("a")
fun x_whenv_VStr_get(m: Map<String, VStr>?): Any? = when (val r = m?.get("a")) { null -> "none"; VStr("v") -> r; else -> "other" }
fun x_tryv_VStr_get(m: Map<String, VStr>?): VStr? = try { m?.get("a") } finally { }
fun x_lam_VStr_get(m: Map<String, VStr>?): Any? { val f = { m?.get("a") }; return f() }
fun x_vararg_VStr_get(m: Map<String, VStr>?): Any? = listOf<VStr?>(VStr("w"), m?.get("a"))
fun x_takeIf_VStr_get(m: Map<String, VStr>?): VStr? = m?.get("a")?.takeIf { it == VStr("v") }
fun x_box_VStr_get(m: Map<String, VStr>?): Any? = Box(m?.get("a")).item
fun x_asQ_VStr_get(m: Map<String, VStr>?): Any? = (m?.get("a") as Any?) as? VStr
val p_VStr_idx: List<VStr>? = listOf(VStr("v"))
var q_VStr_idx: List<VStr>? = listOf(VStr("v"))
fun c_VStr_idx(o: Boolean): List<VStr>? = if (o) listOf(VStr("v")) else null
fun rPar_VStr_idx(m: List<VStr>?): VStr? = m?.getOrNull(0)
fun rVal_VStr_idx(): VStr? { val m: List<VStr>? = c_VStr_idx(true); return m?.getOrNull(0) }
fun rVar_VStr_idx(): VStr? { var m: List<VStr>? = null; m = c_VStr_idx(true); return m?.getOrNull(0) }
fun rProp_VStr_idx(): VStr? = p_VStr_idx?.getOrNull(0)
fun rCall_VStr_idx(o: Boolean): VStr? = c_VStr_idx(o)?.getOrNull(0)
fun iPar_VStr_idx(m: List<VStr>?): VStr? = run { m?.getOrNull(0) }
fun iProp_VStr_idx(): VStr? = run { p_VStr_idx?.getOrNull(0) }
fun iCall_VStr_idx(o: Boolean): VStr? = libRun { c_VStr_idx(o)?.getOrNull(0) }
val p_VStr_first: List<VStr>? = listOf(VStr("v"))
var q_VStr_first: List<VStr>? = listOf(VStr("v"))
fun c_VStr_first(o: Boolean): List<VStr>? = if (o) listOf(VStr("v")) else null
fun rPar_VStr_first(m: List<VStr>?): VStr? = m?.firstOrNull()
fun rVal_VStr_first(): VStr? { val m: List<VStr>? = c_VStr_first(true); return m?.firstOrNull() }
fun rVar_VStr_first(): VStr? { var m: List<VStr>? = null; m = c_VStr_first(true); return m?.firstOrNull() }
fun rProp_VStr_first(): VStr? = p_VStr_first?.firstOrNull()
fun rCall_VStr_first(o: Boolean): VStr? = c_VStr_first(o)?.firstOrNull()
fun iPar_VStr_first(m: List<VStr>?): VStr? = run { m?.firstOrNull() }
fun iProp_VStr_first(): VStr? = run { p_VStr_first?.firstOrNull() }
fun iCall_VStr_first(o: Boolean): VStr? = libRun { c_VStr_first(o)?.firstOrNull() }
val p_VStr_item: Box<VStr>? = Box<VStr>(VStr("v"))
var q_VStr_item: Box<VStr>? = Box<VStr>(VStr("v"))
fun c_VStr_item(o: Boolean): Box<VStr>? = if (o) Box<VStr>(VStr("v")) else null
fun rPar_VStr_item(m: Box<VStr>?): VStr? = m?.item
fun rVal_VStr_item(): VStr? { val m: Box<VStr>? = c_VStr_item(true); return m?.item }
fun rVar_VStr_item(): VStr? { var m: Box<VStr>? = null; m = c_VStr_item(true); return m?.item }
fun rProp_VStr_item(): VStr? = p_VStr_item?.item
fun rCall_VStr_item(o: Boolean): VStr? = c_VStr_item(o)?.item
fun iPar_VStr_item(m: Box<VStr>?): VStr? = run { m?.item }
fun iProp_VStr_item(): VStr? = run { p_VStr_item?.item }
fun iCall_VStr_item(o: Boolean): VStr? = libRun { c_VStr_item(o)?.item }
fun x_typedVal_VStr_item(m: Box<VStr>?): VStr? { val r: VStr? = m?.item; return r }
fun x_val_VStr_item(m: Box<VStr>?): VStr? { val r = m?.item; return r }
fun x_var_VStr_item(m: Box<VStr>?): VStr? { var r: VStr? = null; r = m?.item; return r }
fun x_elvis_VStr_item(m: Box<VStr>?): VStr = m?.item ?: VStr("w")
fun x_elvisOther_VStr_item(m: Box<VStr>?): Any = m?.item ?: "none"
fun x_elvisRet_VStr_item(m: Box<VStr>?): Any { val r = m?.item ?: return "ret"; return r }
fun x_elvisThrow_VStr_item(m: Box<VStr>?): Any = m?.item ?: throw IllegalStateException()
fun x_any_VStr_item(m: Box<VStr>?): Any? = m?.item
fun x_anyVal_VStr_item(m: Box<VStr>?): Any? { val r: Any? = m?.item; return r }
fun x_generic_VStr_item(m: Box<VStr>?): Any? = libId(m?.item)
fun x_genericT_VStr_item(m: Box<VStr>?): VStr? = libId<VStr>(m?.item)
fun x_list_VStr_item(m: Box<VStr>?): Any? = listOf(m?.item)
fun x_template_VStr_item(m: Box<VStr>?): String = "<${m?.item == null}>"
fun x_smart_VStr_item(m: Box<VStr>?): Any? { val r = m?.item; if (r != null) { val s: VStr = r; return s }; return "none" }
fun x_chainLet_VStr_item(m: Box<VStr>?): Any? = m?.item?.let { libId(it) }
fun x_chainLet2_VStr_item(m: Box<VStr>?): VStr? = m?.item?.let { x -> m?.item?.let { x } }
fun x_eq_VStr_item(m: Box<VStr>?): Boolean = m?.item == VStr("v")
fun x_bang_VStr_item(m: Box<VStr>?): VStr = m?.item!!
fun x_ifv_VStr_item(m: Box<VStr>?): VStr? = if (m === null) null else m?.item
fun x_whenv_VStr_item(m: Box<VStr>?): Any? = when (val r = m?.item) { null -> "none"; VStr("v") -> r; else -> "other" }
fun x_tryv_VStr_item(m: Box<VStr>?): VStr? = try { m?.item } finally { }
fun x_lam_VStr_item(m: Box<VStr>?): Any? { val f = { m?.item }; return f() }
fun x_vararg_VStr_item(m: Box<VStr>?): Any? = listOf<VStr?>(VStr("w"), m?.item)
fun x_takeIf_VStr_item(m: Box<VStr>?): VStr? = m?.item?.takeIf { it == VStr("v") }
fun x_box_VStr_item(m: Box<VStr>?): Any? = Box(m?.item).item
fun x_asQ_VStr_item(m: Box<VStr>?): Any? = (m?.item as Any?) as? VStr
val p_VStr_slot: Box<VStr>? = Box<VStr>(VStr("v"))
var q_VStr_slot: Box<VStr>? = Box<VStr>(VStr("v"))
fun c_VStr_slot(o: Boolean): Box<VStr>? = if (o) Box<VStr>(VStr("v")) else null
fun rPar_VStr_slot(m: Box<VStr>?): VStr? = m?.slot
fun rVal_VStr_slot(): VStr? { val m: Box<VStr>? = c_VStr_slot(true); return m?.slot }
fun rVar_VStr_slot(): VStr? { var m: Box<VStr>? = null; m = c_VStr_slot(true); return m?.slot }
fun rProp_VStr_slot(): VStr? = p_VStr_slot?.slot
fun rCall_VStr_slot(o: Boolean): VStr? = c_VStr_slot(o)?.slot
fun iPar_VStr_slot(m: Box<VStr>?): VStr? = run { m?.slot }
fun iProp_VStr_slot(): VStr? = run { p_VStr_slot?.slot }
fun iCall_VStr_slot(o: Boolean): VStr? = libRun { c_VStr_slot(o)?.slot }
val p_VStr_fn: Box<VStr>? = Box<VStr>(VStr("v"))
var q_VStr_fn: Box<VStr>? = Box<VStr>(VStr("v"))
fun c_VStr_fn(o: Boolean): Box<VStr>? = if (o) Box<VStr>(VStr("v")) else null
fun rPar_VStr_fn(m: Box<VStr>?): VStr? = m?.get()
fun rVal_VStr_fn(): VStr? { val m: Box<VStr>? = c_VStr_fn(true); return m?.get() }
fun rVar_VStr_fn(): VStr? { var m: Box<VStr>? = null; m = c_VStr_fn(true); return m?.get() }
fun rProp_VStr_fn(): VStr? = p_VStr_fn?.get()
fun rCall_VStr_fn(o: Boolean): VStr? = c_VStr_fn(o)?.get()
fun iPar_VStr_fn(m: Box<VStr>?): VStr? = run { m?.get() }
fun iProp_VStr_fn(): VStr? = run { p_VStr_fn?.get() }
fun iCall_VStr_fn(o: Boolean): VStr? = libRun { c_VStr_fn(o)?.get() }
val p_VStr_put: MutableMap<String, VStr>? = mutableMapOf("a" to VStr("v"))
var q_VStr_put: MutableMap<String, VStr>? = mutableMapOf("a" to VStr("v"))
fun c_VStr_put(o: Boolean): MutableMap<String, VStr>? = if (o) mutableMapOf("a" to VStr("v")) else null
fun rPar_VStr_put(m: MutableMap<String, VStr>?): VStr? = m?.put("a", VStr("w"))
fun rVal_VStr_put(): VStr? { val m: MutableMap<String, VStr>? = c_VStr_put(true); return m?.put("a", VStr("w")) }
fun rVar_VStr_put(): VStr? { var m: MutableMap<String, VStr>? = null; m = c_VStr_put(true); return m?.put("a", VStr("w")) }
fun rProp_VStr_put(): VStr? = p_VStr_put?.put("a", VStr("w"))
fun rCall_VStr_put(o: Boolean): VStr? = c_VStr_put(o)?.put("a", VStr("w"))
fun iPar_VStr_put(m: MutableMap<String, VStr>?): VStr? = run { m?.put("a", VStr("w")) }
fun iProp_VStr_put(): VStr? = run { p_VStr_put?.put("a", VStr("w")) }
fun iCall_VStr_put(o: Boolean): VStr? = libRun { c_VStr_put(o)?.put("a", VStr("w")) }
fun <R> VStr_ext(x: R): R? = x
fun VStr.e_VStr(): VStr? = libId(this)
fun vr_VStr(a: VStr?): VStr? = a?.e_VStr()
fun vl_VStr(a: VStr?): VStr? = a?.let { libId(it) }
fun vh_VStr(a: VStr?): Int? = a?.let { 1 }
fun lg_VStr(m: Map<String, VStr>?): VStr? = libGet(m, "a")
fun lo_VStr(a: VStr?): VStr = a.libOr { VStr("w") }
fun el_VStr_same(a: VStr?): Any? = a ?: VStr("w")
fun el_VStr_txt(a: VStr?): Any? = a ?: "none"
fun el_VStr_lng(a: VStr?): Any? = a ?: 4294967296L
fun el_VStr_dbl(a: VStr?): Any? = a ?: 1.5
fun el_VStr_int(a: VStr?): Any? = a ?: 7
fun el_VStr_bool(a: VStr?): Any? = a ?: true
fun el_VStr_null(a: VStr?): Any? = a ?: null
fun el_VStr_list(a: VStr?): Any? = a ?: listOf(1)
fun el_VStr_en(a: VStr?): Any? = a ?: Level.A
fun en_VStr(a: VStr?, b: VStr?): VStr? = a ?: b
fun e3_VStr(a: VStr?, b: VStr?): VStr = a ?: b ?: VStr("w")
fun ega_VStr(a: VStr?, m: Map<String, VStr>): VStr? = a ?: m["a"]
fun esm_VStr(a: VStr?, b: VStr?): VStr { if (b != null) return a ?: b; return VStr("w") }
fun esa_VStr(a: Any?, b: VStr?): Any? = if (a is VStr?) a ?: b else 1
fun er_VStr(a: VStr?): Any? { val x = a ?: return "r"; return x }
fun et_VStr(a: VStr?): VStr = a ?: throw IllegalStateException()
fun ei_VStr(a: VStr?, b: VStr?): Any? = libId(run { a ?: b })
fun ev_VStr(a: VStr?): VStr? = a ?: run { null }
fun ek_VStr(a: VStr?): VStr? = a ?: VStr("w").takeIf { it == VStr("v") }
fun eb_VStr(a: VStr?): VStr = a!!
fun ebg_VStr(m: Map<String, VStr>): VStr = m["a"]!!
fun ebi_VStr(m: Map<String, VStr>): Any? = run { m["a"]!! }
fun ec_VStr(a: Any?): VStr? = a as? VStr
fun ece_VStr(a: Any?): Any = a as? VStr ?: "none"
fun ji_VStr(c: Boolean, m: Map<String, VStr>): VStr? = if (c) m["a"] else null
fun jj_VStr(c: Boolean, a: VStr?): Any? = if (c) a else "none"
fun jw_VStr(c: Int, m: Map<String, VStr>, a: VStr?): Any? = run { when (c) { 0 -> m["a"]; 1 -> a; 2 -> VStr("w"); 3 -> null; else -> "t" } }
fun jt_VStr(m: Map<String, VStr>): VStr? = try { m["a"] } catch (e: Exception) { null }
class G_VStr(val b: Box<VStr>?, var n: VStr?) { fun a(): VStr? = b?.item; fun s(): VStr? = n ?: b?.item; fun d() = b?.orElse(VStr("w")) }
fun <T> gs(x: Box<T>?): T? = x?.item
fun <T> ge(x: T?, y: T?): T? = x ?: y
fun <T> gd(x: Box<T>?, d: T): T = x?.item ?: d
var evals = 0
fun once(x: Long?): Long? { evals++; return x }
fun counted(): String { evals = 0; val r = once(null) ?: once(3L) ?: once(4L); return "$r $evals" }
fun part0() {
    check("Int_get param") { rPar_Int_get(mapOf("a" to 5)) }
    check("Int_get param null") { rPar_Int_get(null) }
    check("Int_get val") { rVal_Int_get() }
    check("Int_get var") { rVar_Int_get() }
    check("Int_get prop") { rProp_Int_get() }
    check("Int_get call") { rCall_Int_get(true) }
    check("Int_get call null") { rCall_Int_get(false) }
    check("Int_get inlined param") { iPar_Int_get(mapOf("a" to 5)) }
    check("Int_get inlined prop") { iProp_Int_get() }
    check("Int_get inlined lib call") { iCall_Int_get(true) }
    check("Int_get inlined lib call null") { iCall_Int_get(false) }
    check("Int_get typedVal") { x_typedVal_Int_get(mapOf("a" to 5)) }
    check("Int_get typedVal null") { x_typedVal_Int_get(null) }
    check("Int_get val") { x_val_Int_get(mapOf("a" to 5)) }
    check("Int_get val null") { x_val_Int_get(null) }
    check("Int_get var") { x_var_Int_get(mapOf("a" to 5)) }
    check("Int_get var null") { x_var_Int_get(null) }
    check("Int_get elvis") { x_elvis_Int_get(mapOf("a" to 5)) }
    check("Int_get elvis null") { x_elvis_Int_get(null) }
    check("Int_get elvisOther") { x_elvisOther_Int_get(mapOf("a" to 5)) }
    check("Int_get elvisOther null") { x_elvisOther_Int_get(null) }
    check("Int_get elvisRet") { x_elvisRet_Int_get(mapOf("a" to 5)) }
    check("Int_get elvisRet null") { x_elvisRet_Int_get(null) }
    check("Int_get elvisThrow") { x_elvisThrow_Int_get(mapOf("a" to 5)) }
    check("Int_get elvisThrow null") { x_elvisThrow_Int_get(null) }
    check("Int_get any") { x_any_Int_get(mapOf("a" to 5)) }
    check("Int_get any null") { x_any_Int_get(null) }
    check("Int_get anyVal") { x_anyVal_Int_get(mapOf("a" to 5)) }
    check("Int_get anyVal null") { x_anyVal_Int_get(null) }
    check("Int_get generic") { x_generic_Int_get(mapOf("a" to 5)) }
    check("Int_get generic null") { x_generic_Int_get(null) }
    check("Int_get genericT") { x_genericT_Int_get(mapOf("a" to 5)) }
    check("Int_get genericT null") { x_genericT_Int_get(null) }
    check("Int_get list") { x_list_Int_get(mapOf("a" to 5)) }
    check("Int_get list null") { x_list_Int_get(null) }
    check("Int_get template") { x_template_Int_get(mapOf("a" to 5)) }
    check("Int_get template null") { x_template_Int_get(null) }
    check("Int_get smart") { x_smart_Int_get(mapOf("a" to 5)) }
    check("Int_get smart null") { x_smart_Int_get(null) }
    check("Int_get chainLet") { x_chainLet_Int_get(mapOf("a" to 5)) }
    check("Int_get chainLet null") { x_chainLet_Int_get(null) }
    check("Int_get chainLet2") { x_chainLet2_Int_get(mapOf("a" to 5)) }
    check("Int_get chainLet2 null") { x_chainLet2_Int_get(null) }
    check("Int_get eq") { x_eq_Int_get(mapOf("a" to 5)) }
    check("Int_get eq null") { x_eq_Int_get(null) }
    check("Int_get bang") { x_bang_Int_get(mapOf("a" to 5)) }
    check("Int_get bang null") { x_bang_Int_get(null) }
    check("Int_get ifv") { x_ifv_Int_get(mapOf("a" to 5)) }
    check("Int_get ifv null") { x_ifv_Int_get(null) }
    check("Int_get whenv") { x_whenv_Int_get(mapOf("a" to 5)) }
    check("Int_get whenv null") { x_whenv_Int_get(null) }
    check("Int_get tryv") { x_tryv_Int_get(mapOf("a" to 5)) }
    check("Int_get tryv null") { x_tryv_Int_get(null) }
    check("Int_get lam") { x_lam_Int_get(mapOf("a" to 5)) }
    check("Int_get lam null") { x_lam_Int_get(null) }
    check("Int_get vararg") { x_vararg_Int_get(mapOf("a" to 5)) }
    check("Int_get vararg null") { x_vararg_Int_get(null) }
    check("Int_get takeIf") { x_takeIf_Int_get(mapOf("a" to 5)) }
    check("Int_get takeIf null") { x_takeIf_Int_get(null) }
    check("Int_get box") { x_box_Int_get(mapOf("a" to 5)) }
    check("Int_get box null") { x_box_Int_get(null) }
    check("Int_get asQ") { x_asQ_Int_get(mapOf("a" to 5)) }
    check("Int_get asQ null") { x_asQ_Int_get(null) }
    check("Int_get text") { x_text_Int_get(mapOf("a" to 5)) }
    check("Int_get text null") { x_text_Int_get(null) }
    check("Int_get arith") { x_arith_Int_get(mapOf("a" to 5)) }
    check("Int_get arith null") { x_arith_Int_get(null) }
    check("Int_get arithSmart") { x_arithSmart_Int_get(mapOf("a" to 5)) }
    check("Int_get arithSmart null") { x_arithSmart_Int_get(null) }
    check("Int_idx param") { rPar_Int_idx(listOf(5)) }
    check("Int_idx param null") { rPar_Int_idx(null) }
    check("Int_idx val") { rVal_Int_idx() }
    check("Int_idx var") { rVar_Int_idx() }
    check("Int_idx prop") { rProp_Int_idx() }
    check("Int_idx call") { rCall_Int_idx(true) }
    check("Int_idx call null") { rCall_Int_idx(false) }
    check("Int_idx inlined param") { iPar_Int_idx(listOf(5)) }
    check("Int_idx inlined prop") { iProp_Int_idx() }
    check("Int_idx inlined lib call") { iCall_Int_idx(true) }
    check("Int_idx inlined lib call null") { iCall_Int_idx(false) }
    check("Int_first param") { rPar_Int_first(listOf(5)) }
    check("Int_first param null") { rPar_Int_first(null) }
    check("Int_first val") { rVal_Int_first() }
    check("Int_first var") { rVar_Int_first() }
    check("Int_first prop") { rProp_Int_first() }
    check("Int_first call") { rCall_Int_first(true) }
    check("Int_first call null") { rCall_Int_first(false) }
    check("Int_first inlined param") { iPar_Int_first(listOf(5)) }
    check("Int_first inlined prop") { iProp_Int_first() }
    check("Int_first inlined lib call") { iCall_Int_first(true) }
    check("Int_first inlined lib call null") { iCall_Int_first(false) }
    check("Int_item param") { rPar_Int_item(Box<Int>(5)) }
    check("Int_item param null") { rPar_Int_item(null) }
    check("Int_item val") { rVal_Int_item() }
    check("Int_item var") { rVar_Int_item() }
    check("Int_item prop") { rProp_Int_item() }
    check("Int_item call") { rCall_Int_item(true) }
    check("Int_item call null") { rCall_Int_item(false) }
    check("Int_item inlined param") { iPar_Int_item(Box<Int>(5)) }
    check("Int_item inlined prop") { iProp_Int_item() }
    check("Int_item inlined lib call") { iCall_Int_item(true) }
    check("Int_item inlined lib call null") { iCall_Int_item(false) }
    check("Int_item typedVal") { x_typedVal_Int_item(Box<Int>(5)) }
    check("Int_item typedVal null") { x_typedVal_Int_item(null) }
    check("Int_item val") { x_val_Int_item(Box<Int>(5)) }
    check("Int_item val null") { x_val_Int_item(null) }
    check("Int_item var") { x_var_Int_item(Box<Int>(5)) }
    check("Int_item var null") { x_var_Int_item(null) }
    check("Int_item elvis") { x_elvis_Int_item(Box<Int>(5)) }
    check("Int_item elvis null") { x_elvis_Int_item(null) }
    check("Int_item elvisOther") { x_elvisOther_Int_item(Box<Int>(5)) }
    check("Int_item elvisOther null") { x_elvisOther_Int_item(null) }
    check("Int_item elvisRet") { x_elvisRet_Int_item(Box<Int>(5)) }
    check("Int_item elvisRet null") { x_elvisRet_Int_item(null) }
    check("Int_item elvisThrow") { x_elvisThrow_Int_item(Box<Int>(5)) }
    check("Int_item elvisThrow null") { x_elvisThrow_Int_item(null) }
    check("Int_item any") { x_any_Int_item(Box<Int>(5)) }
    check("Int_item any null") { x_any_Int_item(null) }
    check("Int_item anyVal") { x_anyVal_Int_item(Box<Int>(5)) }
    check("Int_item anyVal null") { x_anyVal_Int_item(null) }
    check("Int_item generic") { x_generic_Int_item(Box<Int>(5)) }
    check("Int_item generic null") { x_generic_Int_item(null) }
    check("Int_item genericT") { x_genericT_Int_item(Box<Int>(5)) }
    check("Int_item genericT null") { x_genericT_Int_item(null) }
    check("Int_item list") { x_list_Int_item(Box<Int>(5)) }
    check("Int_item list null") { x_list_Int_item(null) }
    check("Int_item template") { x_template_Int_item(Box<Int>(5)) }
    check("Int_item template null") { x_template_Int_item(null) }
    check("Int_item smart") { x_smart_Int_item(Box<Int>(5)) }
    check("Int_item smart null") { x_smart_Int_item(null) }
    check("Int_item chainLet") { x_chainLet_Int_item(Box<Int>(5)) }
    check("Int_item chainLet null") { x_chainLet_Int_item(null) }
    check("Int_item chainLet2") { x_chainLet2_Int_item(Box<Int>(5)) }
    check("Int_item chainLet2 null") { x_chainLet2_Int_item(null) }
    check("Int_item eq") { x_eq_Int_item(Box<Int>(5)) }
    check("Int_item eq null") { x_eq_Int_item(null) }
    check("Int_item bang") { x_bang_Int_item(Box<Int>(5)) }
    check("Int_item bang null") { x_bang_Int_item(null) }
    check("Int_item ifv") { x_ifv_Int_item(Box<Int>(5)) }
    check("Int_item ifv null") { x_ifv_Int_item(null) }
    check("Int_item whenv") { x_whenv_Int_item(Box<Int>(5)) }
    check("Int_item whenv null") { x_whenv_Int_item(null) }
    check("Int_item tryv") { x_tryv_Int_item(Box<Int>(5)) }
    check("Int_item tryv null") { x_tryv_Int_item(null) }
    check("Int_item lam") { x_lam_Int_item(Box<Int>(5)) }
    check("Int_item lam null") { x_lam_Int_item(null) }
    check("Int_item vararg") { x_vararg_Int_item(Box<Int>(5)) }
    check("Int_item vararg null") { x_vararg_Int_item(null) }
    check("Int_item takeIf") { x_takeIf_Int_item(Box<Int>(5)) }
    check("Int_item takeIf null") { x_takeIf_Int_item(null) }
}
fun part150() {
    check("Int_item box") { x_box_Int_item(Box<Int>(5)) }
    check("Int_item box null") { x_box_Int_item(null) }
    check("Int_item asQ") { x_asQ_Int_item(Box<Int>(5)) }
    check("Int_item asQ null") { x_asQ_Int_item(null) }
    check("Int_item text") { x_text_Int_item(Box<Int>(5)) }
    check("Int_item text null") { x_text_Int_item(null) }
    check("Int_item arith") { x_arith_Int_item(Box<Int>(5)) }
    check("Int_item arith null") { x_arith_Int_item(null) }
    check("Int_item arithSmart") { x_arithSmart_Int_item(Box<Int>(5)) }
    check("Int_item arithSmart null") { x_arithSmart_Int_item(null) }
    check("Int_slot param") { rPar_Int_slot(Box<Int>(5)) }
    check("Int_slot param null") { rPar_Int_slot(null) }
    check("Int_slot val") { rVal_Int_slot() }
    check("Int_slot var") { rVar_Int_slot() }
    check("Int_slot prop") { rProp_Int_slot() }
    check("Int_slot call") { rCall_Int_slot(true) }
    check("Int_slot call null") { rCall_Int_slot(false) }
    check("Int_slot inlined param") { iPar_Int_slot(Box<Int>(5)) }
    check("Int_slot inlined prop") { iProp_Int_slot() }
    check("Int_slot inlined lib call") { iCall_Int_slot(true) }
    check("Int_slot inlined lib call null") { iCall_Int_slot(false) }
    check("Int_fn param") { rPar_Int_fn(Box<Int>(5)) }
    check("Int_fn param null") { rPar_Int_fn(null) }
    check("Int_fn val") { rVal_Int_fn() }
    check("Int_fn var") { rVar_Int_fn() }
    check("Int_fn prop") { rProp_Int_fn() }
    check("Int_fn call") { rCall_Int_fn(true) }
    check("Int_fn call null") { rCall_Int_fn(false) }
    check("Int_fn inlined param") { iPar_Int_fn(Box<Int>(5)) }
    check("Int_fn inlined prop") { iProp_Int_fn() }
    check("Int_fn inlined lib call") { iCall_Int_fn(true) }
    check("Int_fn inlined lib call null") { iCall_Int_fn(false) }
    check("Int_put param") { rPar_Int_put(mutableMapOf("a" to 5)) }
    check("Int_put param null") { rPar_Int_put(null) }
    check("Int_put val") { rVal_Int_put() }
    check("Int_put var") { rVar_Int_put() }
    check("Int_put prop") { rProp_Int_put() }
    check("Int_put call") { rCall_Int_put(true) }
    check("Int_put call null") { rCall_Int_put(false) }
    check("Int_put inlined param") { iPar_Int_put(mutableMapOf("a" to 5)) }
    check("Int_put inlined prop") { iProp_Int_put() }
    check("Int_put inlined lib call") { iCall_Int_put(true) }
    check("Int_put inlined lib call null") { iCall_Int_put(false) }
    check("Int ext on nullable") { vr_Int(5) }
    check("Int ext on nullable null") { vr_Int(null) }
    check("Int let libId") { vl_Int(5) }
    check("Int let libId null") { vl_Int(null) }
    check("Int let 1") { vh_Int(5) }
    check("Int libGet") { lg_Int(mapOf("a" to 5)) }
    check("Int libGet null") { lg_Int(null) }
    check("Int libOr") { lo_Int(5) }
    check("Int libOr null") { lo_Int(null) }
    check("Int ?: same") { el_Int_same(5) }
    check("Int ?: same null") { el_Int_same(null) }
    check("Int ?: txt") { el_Int_txt(5) }
    check("Int ?: txt null") { el_Int_txt(null) }
    check("Int ?: lng") { el_Int_lng(5) }
    check("Int ?: lng null") { el_Int_lng(null) }
    check("Int ?: dbl") { el_Int_dbl(5) }
    check("Int ?: dbl null") { el_Int_dbl(null) }
    check("Int ?: int") { el_Int_int(5) }
    check("Int ?: int null") { el_Int_int(null) }
    check("Int ?: bool") { el_Int_bool(5) }
    check("Int ?: bool null") { el_Int_bool(null) }
    check("Int ?: null") { el_Int_null(5) }
    check("Int ?: null null") { el_Int_null(null) }
    check("Int ?: list") { el_Int_list(5) }
    check("Int ?: list null") { el_Int_list(null) }
    check("Int ?: en") { el_Int_en(5) }
    check("Int ?: en null") { el_Int_en(null) }
    check("Int ?: nullable") { en_Int(5, 9) }
    check("Int ?: nullable 2") { en_Int(null, 9) }
    check("Int ?: nullable 3") { en_Int(null, null) }
    check("Int chain") { e3_Int(null, 5) }
    check("Int chain 2") { e3_Int(null, null) }
    check("Int ?: generic") { ega_Int(null, mapOf("a" to 5)) }
    check("Int ?: generic 2") { ega_Int(9, mapOf("a" to 5)) }
    check("Int ?: smart") { esm_Int(null, 5) }
    check("Int ?: smart 2") { esm_Int(9, 5) }
    check("Int is-smart ?:") { esa_Int(5, null) }
    check("Int is-smart ?: 2") { esa_Int(null, 5) }
    check("Int ?: return") { er_Int(5) }
    check("Int ?: return null") { er_Int(null) }
    check("Int ?: throw") { et_Int(5) }
    check("Int ?: throw null") { et_Int(null) }
    check("Int inlined ?:") { ei_Int(null, 5) }
    check("Int ?: run null") { ev_Int(null) }
    check("Int ?: takeIf") { ek_Int(null) }
    check("Int ?: takeIf 2") { ek_Int(5) }
    check("Int !!") { eb_Int(5) }
    check("Int !! null") { eb_Int(null) }
    check("Int !! generic") { ebg_Int(mapOf("a" to 5)) }
    check("Int !! generic null") { ebg_Int(mapOf()) }
    check("Int !! inlined") { ebi_Int(mapOf("a" to 5)) }
    check("Int as?") { ec_Int(5) }
    check("Int as? miss") { ec_Int(listOf(1)) }
    check("Int as? ?:") { ece_Int(5) }
    check("Int as? ?: miss") { ece_Int(listOf(1)) }
    check("Int if generic") { ji_Int(true, mapOf("a" to 5)) }
    check("Int if generic null") { ji_Int(false, mapOf("a" to 5)) }
    check("Int if any") { jj_Int(true, 5) }
    check("Int if any null") { jj_Int(true, null) }
    check("Int when 0") { jw_Int(0, mapOf("a" to 5), 5) }
    check("Int when 1") { jw_Int(1, mapOf("a" to 5), 5) }
    check("Int when 2") { jw_Int(2, mapOf("a" to 5), 5) }
    check("Int when 3") { jw_Int(3, mapOf("a" to 5), 5) }
    check("Int when 4") { jw_Int(4, mapOf("a" to 5), 5) }
    check("Int try") { jt_Int(mapOf("a" to 5)) }
    check("Int member a") { G_Int(Box(5), null).a() }
    check("Int member a null") { G_Int(null, null).a() }
    check("Int member s") { G_Int(Box(5), null).s() }
    check("Int member s null") { G_Int(null, null).s() }
    check("Int member d") { G_Int(Box(5), null).d() }
    check("Int member d null") { G_Int(null, null).d() }
    check("Boolean_get param") { rPar_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get param null") { rPar_Boolean_get(null) }
    check("Boolean_get val") { rVal_Boolean_get() }
    check("Boolean_get var") { rVar_Boolean_get() }
    check("Boolean_get prop") { rProp_Boolean_get() }
    check("Boolean_get call") { rCall_Boolean_get(true) }
    check("Boolean_get call null") { rCall_Boolean_get(false) }
    check("Boolean_get inlined param") { iPar_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get inlined prop") { iProp_Boolean_get() }
    check("Boolean_get inlined lib call") { iCall_Boolean_get(true) }
    check("Boolean_get inlined lib call null") { iCall_Boolean_get(false) }
    check("Boolean_get typedVal") { x_typedVal_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get typedVal null") { x_typedVal_Boolean_get(null) }
    check("Boolean_get val") { x_val_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get val null") { x_val_Boolean_get(null) }
    check("Boolean_get var") { x_var_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get var null") { x_var_Boolean_get(null) }
    check("Boolean_get elvis") { x_elvis_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get elvis null") { x_elvis_Boolean_get(null) }
    check("Boolean_get elvisOther") { x_elvisOther_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get elvisOther null") { x_elvisOther_Boolean_get(null) }
    check("Boolean_get elvisRet") { x_elvisRet_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get elvisRet null") { x_elvisRet_Boolean_get(null) }
    check("Boolean_get elvisThrow") { x_elvisThrow_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get elvisThrow null") { x_elvisThrow_Boolean_get(null) }
    check("Boolean_get any") { x_any_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get any null") { x_any_Boolean_get(null) }
    check("Boolean_get anyVal") { x_anyVal_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get anyVal null") { x_anyVal_Boolean_get(null) }
    check("Boolean_get generic") { x_generic_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get generic null") { x_generic_Boolean_get(null) }
    check("Boolean_get genericT") { x_genericT_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get genericT null") { x_genericT_Boolean_get(null) }
    check("Boolean_get list") { x_list_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get list null") { x_list_Boolean_get(null) }
    check("Boolean_get template") { x_template_Boolean_get(mapOf("a" to true)) }
}
fun part300() {
    check("Boolean_get template null") { x_template_Boolean_get(null) }
    check("Boolean_get smart") { x_smart_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get smart null") { x_smart_Boolean_get(null) }
    check("Boolean_get chainLet") { x_chainLet_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get chainLet null") { x_chainLet_Boolean_get(null) }
    check("Boolean_get chainLet2") { x_chainLet2_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get chainLet2 null") { x_chainLet2_Boolean_get(null) }
    check("Boolean_get eq") { x_eq_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get eq null") { x_eq_Boolean_get(null) }
    check("Boolean_get bang") { x_bang_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get bang null") { x_bang_Boolean_get(null) }
    check("Boolean_get ifv") { x_ifv_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get ifv null") { x_ifv_Boolean_get(null) }
    check("Boolean_get whenv") { x_whenv_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get whenv null") { x_whenv_Boolean_get(null) }
    check("Boolean_get tryv") { x_tryv_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get tryv null") { x_tryv_Boolean_get(null) }
    check("Boolean_get lam") { x_lam_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get lam null") { x_lam_Boolean_get(null) }
    check("Boolean_get vararg") { x_vararg_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get vararg null") { x_vararg_Boolean_get(null) }
    check("Boolean_get takeIf") { x_takeIf_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get takeIf null") { x_takeIf_Boolean_get(null) }
    check("Boolean_get box") { x_box_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get box null") { x_box_Boolean_get(null) }
    check("Boolean_get asQ") { x_asQ_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get asQ null") { x_asQ_Boolean_get(null) }
    check("Boolean_get arith") { x_arith_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get arith null") { x_arith_Boolean_get(null) }
    check("Boolean_get arithSmart") { x_arithSmart_Boolean_get(mapOf("a" to true)) }
    check("Boolean_get arithSmart null") { x_arithSmart_Boolean_get(null) }
    check("Boolean_idx param") { rPar_Boolean_idx(listOf(true)) }
    check("Boolean_idx param null") { rPar_Boolean_idx(null) }
    check("Boolean_idx val") { rVal_Boolean_idx() }
    check("Boolean_idx var") { rVar_Boolean_idx() }
    check("Boolean_idx prop") { rProp_Boolean_idx() }
    check("Boolean_idx call") { rCall_Boolean_idx(true) }
    check("Boolean_idx call null") { rCall_Boolean_idx(false) }
    check("Boolean_idx inlined param") { iPar_Boolean_idx(listOf(true)) }
    check("Boolean_idx inlined prop") { iProp_Boolean_idx() }
    check("Boolean_idx inlined lib call") { iCall_Boolean_idx(true) }
    check("Boolean_idx inlined lib call null") { iCall_Boolean_idx(false) }
    check("Boolean_first param") { rPar_Boolean_first(listOf(true)) }
    check("Boolean_first param null") { rPar_Boolean_first(null) }
    check("Boolean_first val") { rVal_Boolean_first() }
    check("Boolean_first var") { rVar_Boolean_first() }
    check("Boolean_first prop") { rProp_Boolean_first() }
    check("Boolean_first call") { rCall_Boolean_first(true) }
    check("Boolean_first call null") { rCall_Boolean_first(false) }
    check("Boolean_first inlined param") { iPar_Boolean_first(listOf(true)) }
    check("Boolean_first inlined prop") { iProp_Boolean_first() }
    check("Boolean_first inlined lib call") { iCall_Boolean_first(true) }
    check("Boolean_first inlined lib call null") { iCall_Boolean_first(false) }
    check("Boolean_item param") { rPar_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item param null") { rPar_Boolean_item(null) }
    check("Boolean_item val") { rVal_Boolean_item() }
    check("Boolean_item var") { rVar_Boolean_item() }
    check("Boolean_item prop") { rProp_Boolean_item() }
    check("Boolean_item call") { rCall_Boolean_item(true) }
    check("Boolean_item call null") { rCall_Boolean_item(false) }
    check("Boolean_item inlined param") { iPar_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item inlined prop") { iProp_Boolean_item() }
    check("Boolean_item inlined lib call") { iCall_Boolean_item(true) }
    check("Boolean_item inlined lib call null") { iCall_Boolean_item(false) }
    check("Boolean_item typedVal") { x_typedVal_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item typedVal null") { x_typedVal_Boolean_item(null) }
    check("Boolean_item val") { x_val_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item val null") { x_val_Boolean_item(null) }
    check("Boolean_item var") { x_var_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item var null") { x_var_Boolean_item(null) }
    check("Boolean_item elvis") { x_elvis_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item elvis null") { x_elvis_Boolean_item(null) }
    check("Boolean_item elvisOther") { x_elvisOther_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item elvisOther null") { x_elvisOther_Boolean_item(null) }
    check("Boolean_item elvisRet") { x_elvisRet_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item elvisRet null") { x_elvisRet_Boolean_item(null) }
    check("Boolean_item elvisThrow") { x_elvisThrow_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item elvisThrow null") { x_elvisThrow_Boolean_item(null) }
    check("Boolean_item any") { x_any_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item any null") { x_any_Boolean_item(null) }
    check("Boolean_item anyVal") { x_anyVal_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item anyVal null") { x_anyVal_Boolean_item(null) }
    check("Boolean_item generic") { x_generic_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item generic null") { x_generic_Boolean_item(null) }
    check("Boolean_item genericT") { x_genericT_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item genericT null") { x_genericT_Boolean_item(null) }
    check("Boolean_item list") { x_list_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item list null") { x_list_Boolean_item(null) }
    check("Boolean_item template") { x_template_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item template null") { x_template_Boolean_item(null) }
    check("Boolean_item smart") { x_smart_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item smart null") { x_smart_Boolean_item(null) }
    check("Boolean_item chainLet") { x_chainLet_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item chainLet null") { x_chainLet_Boolean_item(null) }
    check("Boolean_item chainLet2") { x_chainLet2_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item chainLet2 null") { x_chainLet2_Boolean_item(null) }
    check("Boolean_item eq") { x_eq_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item eq null") { x_eq_Boolean_item(null) }
    check("Boolean_item bang") { x_bang_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item bang null") { x_bang_Boolean_item(null) }
    check("Boolean_item ifv") { x_ifv_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item ifv null") { x_ifv_Boolean_item(null) }
    check("Boolean_item whenv") { x_whenv_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item whenv null") { x_whenv_Boolean_item(null) }
    check("Boolean_item tryv") { x_tryv_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item tryv null") { x_tryv_Boolean_item(null) }
    check("Boolean_item lam") { x_lam_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item lam null") { x_lam_Boolean_item(null) }
    check("Boolean_item vararg") { x_vararg_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item vararg null") { x_vararg_Boolean_item(null) }
    check("Boolean_item takeIf") { x_takeIf_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item takeIf null") { x_takeIf_Boolean_item(null) }
    check("Boolean_item box") { x_box_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item box null") { x_box_Boolean_item(null) }
    check("Boolean_item asQ") { x_asQ_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item asQ null") { x_asQ_Boolean_item(null) }
    check("Boolean_item arith") { x_arith_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item arith null") { x_arith_Boolean_item(null) }
    check("Boolean_item arithSmart") { x_arithSmart_Boolean_item(Box<Boolean>(true)) }
    check("Boolean_item arithSmart null") { x_arithSmart_Boolean_item(null) }
    check("Boolean_slot param") { rPar_Boolean_slot(Box<Boolean>(true)) }
    check("Boolean_slot param null") { rPar_Boolean_slot(null) }
    check("Boolean_slot val") { rVal_Boolean_slot() }
    check("Boolean_slot var") { rVar_Boolean_slot() }
    check("Boolean_slot prop") { rProp_Boolean_slot() }
    check("Boolean_slot call") { rCall_Boolean_slot(true) }
    check("Boolean_slot call null") { rCall_Boolean_slot(false) }
    check("Boolean_slot inlined param") { iPar_Boolean_slot(Box<Boolean>(true)) }
    check("Boolean_slot inlined prop") { iProp_Boolean_slot() }
    check("Boolean_slot inlined lib call") { iCall_Boolean_slot(true) }
    check("Boolean_slot inlined lib call null") { iCall_Boolean_slot(false) }
    check("Boolean_fn param") { rPar_Boolean_fn(Box<Boolean>(true)) }
    check("Boolean_fn param null") { rPar_Boolean_fn(null) }
    check("Boolean_fn val") { rVal_Boolean_fn() }
    check("Boolean_fn var") { rVar_Boolean_fn() }
    check("Boolean_fn prop") { rProp_Boolean_fn() }
    check("Boolean_fn call") { rCall_Boolean_fn(true) }
    check("Boolean_fn call null") { rCall_Boolean_fn(false) }
    check("Boolean_fn inlined param") { iPar_Boolean_fn(Box<Boolean>(true)) }
    check("Boolean_fn inlined prop") { iProp_Boolean_fn() }
    check("Boolean_fn inlined lib call") { iCall_Boolean_fn(true) }
    check("Boolean_fn inlined lib call null") { iCall_Boolean_fn(false) }
    check("Boolean_put param") { rPar_Boolean_put(mutableMapOf("a" to true)) }
    check("Boolean_put param null") { rPar_Boolean_put(null) }
    check("Boolean_put val") { rVal_Boolean_put() }
    check("Boolean_put var") { rVar_Boolean_put() }
    check("Boolean_put prop") { rProp_Boolean_put() }
    check("Boolean_put call") { rCall_Boolean_put(true) }
    check("Boolean_put call null") { rCall_Boolean_put(false) }
    check("Boolean_put inlined param") { iPar_Boolean_put(mutableMapOf("a" to true)) }
}
fun part450() {
    check("Boolean_put inlined prop") { iProp_Boolean_put() }
    check("Boolean_put inlined lib call") { iCall_Boolean_put(true) }
    check("Boolean_put inlined lib call null") { iCall_Boolean_put(false) }
    check("Boolean ext on nullable") { vr_Boolean(true) }
    check("Boolean ext on nullable null") { vr_Boolean(null) }
    check("Boolean let libId") { vl_Boolean(true) }
    check("Boolean let libId null") { vl_Boolean(null) }
    check("Boolean let 1") { vh_Boolean(true) }
    check("Boolean libGet") { lg_Boolean(mapOf("a" to true)) }
    check("Boolean libGet null") { lg_Boolean(null) }
    check("Boolean libOr") { lo_Boolean(true) }
    check("Boolean libOr null") { lo_Boolean(null) }
    check("Boolean ?: same") { el_Boolean_same(true) }
    check("Boolean ?: same null") { el_Boolean_same(null) }
    check("Boolean ?: txt") { el_Boolean_txt(true) }
    check("Boolean ?: txt null") { el_Boolean_txt(null) }
    check("Boolean ?: lng") { el_Boolean_lng(true) }
    check("Boolean ?: lng null") { el_Boolean_lng(null) }
    check("Boolean ?: dbl") { el_Boolean_dbl(true) }
    check("Boolean ?: dbl null") { el_Boolean_dbl(null) }
    check("Boolean ?: int") { el_Boolean_int(true) }
    check("Boolean ?: int null") { el_Boolean_int(null) }
    check("Boolean ?: bool") { el_Boolean_bool(true) }
    check("Boolean ?: bool null") { el_Boolean_bool(null) }
    check("Boolean ?: null") { el_Boolean_null(true) }
    check("Boolean ?: null null") { el_Boolean_null(null) }
    check("Boolean ?: list") { el_Boolean_list(true) }
    check("Boolean ?: list null") { el_Boolean_list(null) }
    check("Boolean ?: en") { el_Boolean_en(true) }
    check("Boolean ?: en null") { el_Boolean_en(null) }
    check("Boolean ?: nullable") { en_Boolean(true, false) }
    check("Boolean ?: nullable 2") { en_Boolean(null, false) }
    check("Boolean ?: nullable 3") { en_Boolean(null, null) }
    check("Boolean chain") { e3_Boolean(null, true) }
    check("Boolean chain 2") { e3_Boolean(null, null) }
    check("Boolean ?: generic") { ega_Boolean(null, mapOf("a" to true)) }
    check("Boolean ?: generic 2") { ega_Boolean(false, mapOf("a" to true)) }
    check("Boolean ?: smart") { esm_Boolean(null, true) }
    check("Boolean ?: smart 2") { esm_Boolean(false, true) }
    check("Boolean is-smart ?:") { esa_Boolean(true, null) }
    check("Boolean is-smart ?: 2") { esa_Boolean(null, true) }
    check("Boolean ?: return") { er_Boolean(true) }
    check("Boolean ?: return null") { er_Boolean(null) }
    check("Boolean ?: throw") { et_Boolean(true) }
    check("Boolean ?: throw null") { et_Boolean(null) }
    check("Boolean inlined ?:") { ei_Boolean(null, true) }
    check("Boolean ?: run null") { ev_Boolean(null) }
    check("Boolean ?: takeIf") { ek_Boolean(null) }
    check("Boolean ?: takeIf 2") { ek_Boolean(true) }
    check("Boolean !!") { eb_Boolean(true) }
    check("Boolean !! null") { eb_Boolean(null) }
    check("Boolean !! generic") { ebg_Boolean(mapOf("a" to true)) }
    check("Boolean !! generic null") { ebg_Boolean(mapOf()) }
    check("Boolean !! inlined") { ebi_Boolean(mapOf("a" to true)) }
    check("Boolean as?") { ec_Boolean(true) }
    check("Boolean as? miss") { ec_Boolean(listOf(1)) }
    check("Boolean as? ?:") { ece_Boolean(true) }
    check("Boolean as? ?: miss") { ece_Boolean(listOf(1)) }
    check("Boolean if generic") { ji_Boolean(true, mapOf("a" to true)) }
    check("Boolean if generic null") { ji_Boolean(false, mapOf("a" to true)) }
    check("Boolean if any") { jj_Boolean(true, true) }
    check("Boolean if any null") { jj_Boolean(true, null) }
    check("Boolean when 0") { jw_Boolean(0, mapOf("a" to true), true) }
    check("Boolean when 1") { jw_Boolean(1, mapOf("a" to true), true) }
    check("Boolean when 2") { jw_Boolean(2, mapOf("a" to true), true) }
    check("Boolean when 3") { jw_Boolean(3, mapOf("a" to true), true) }
    check("Boolean when 4") { jw_Boolean(4, mapOf("a" to true), true) }
    check("Boolean try") { jt_Boolean(mapOf("a" to true)) }
    check("Boolean member a") { G_Boolean(Box(true), null).a() }
    check("Boolean member a null") { G_Boolean(null, null).a() }
    check("Boolean member s") { G_Boolean(Box(true), null).s() }
    check("Boolean member s null") { G_Boolean(null, null).s() }
    check("Boolean member d") { G_Boolean(Box(true), null).d() }
    check("Boolean member d null") { G_Boolean(null, null).d() }
    check("UInt_get param") { rPar_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get param null") { rPar_UInt_get(null) }
    check("UInt_get val") { rVal_UInt_get() }
    check("UInt_get var") { rVar_UInt_get() }
    check("UInt_get prop") { rProp_UInt_get() }
    check("UInt_get call") { rCall_UInt_get(true) }
    check("UInt_get call null") { rCall_UInt_get(false) }
    check("UInt_get inlined param") { iPar_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get inlined prop") { iProp_UInt_get() }
    check("UInt_get inlined lib call") { iCall_UInt_get(true) }
    check("UInt_get inlined lib call null") { iCall_UInt_get(false) }
    check("UInt_get typedVal") { x_typedVal_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get typedVal null") { x_typedVal_UInt_get(null) }
    check("UInt_get val") { x_val_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get val null") { x_val_UInt_get(null) }
    check("UInt_get var") { x_var_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get var null") { x_var_UInt_get(null) }
    check("UInt_get elvis") { x_elvis_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get elvis null") { x_elvis_UInt_get(null) }
    check("UInt_get elvisOther") { x_elvisOther_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get elvisOther null") { x_elvisOther_UInt_get(null) }
    check("UInt_get elvisRet") { x_elvisRet_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get elvisRet null") { x_elvisRet_UInt_get(null) }
    check("UInt_get elvisThrow") { x_elvisThrow_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get elvisThrow null") { x_elvisThrow_UInt_get(null) }
    check("UInt_get any") { x_any_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get any null") { x_any_UInt_get(null) }
    check("UInt_get anyVal") { x_anyVal_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get anyVal null") { x_anyVal_UInt_get(null) }
    check("UInt_get generic") { x_generic_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get generic null") { x_generic_UInt_get(null) }
    check("UInt_get genericT") { x_genericT_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get genericT null") { x_genericT_UInt_get(null) }
    check("UInt_get list") { x_list_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get list null") { x_list_UInt_get(null) }
    check("UInt_get template") { x_template_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get template null") { x_template_UInt_get(null) }
    check("UInt_get smart") { x_smart_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get smart null") { x_smart_UInt_get(null) }
    check("UInt_get chainLet") { x_chainLet_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get chainLet null") { x_chainLet_UInt_get(null) }
    check("UInt_get chainLet2") { x_chainLet2_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get chainLet2 null") { x_chainLet2_UInt_get(null) }
    check("UInt_get eq") { x_eq_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get eq null") { x_eq_UInt_get(null) }
    check("UInt_get bang") { x_bang_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get bang null") { x_bang_UInt_get(null) }
    check("UInt_get ifv") { x_ifv_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get ifv null") { x_ifv_UInt_get(null) }
    check("UInt_get whenv") { x_whenv_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get whenv null") { x_whenv_UInt_get(null) }
    check("UInt_get tryv") { x_tryv_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get tryv null") { x_tryv_UInt_get(null) }
    check("UInt_get lam") { x_lam_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get lam null") { x_lam_UInt_get(null) }
    check("UInt_get vararg") { x_vararg_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get vararg null") { x_vararg_UInt_get(null) }
    check("UInt_get takeIf") { x_takeIf_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get takeIf null") { x_takeIf_UInt_get(null) }
    check("UInt_get box") { x_box_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get box null") { x_box_UInt_get(null) }
    check("UInt_get asQ") { x_asQ_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get asQ null") { x_asQ_UInt_get(null) }
    check("UInt_get text") { x_text_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get text null") { x_text_UInt_get(null) }
    check("UInt_get arith") { x_arith_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get arith null") { x_arith_UInt_get(null) }
    check("UInt_get arithSmart") { x_arithSmart_UInt_get(mapOf("a" to 4000000000u)) }
    check("UInt_get arithSmart null") { x_arithSmart_UInt_get(null) }
    check("UInt_idx param") { rPar_UInt_idx(listOf(4000000000u)) }
    check("UInt_idx param null") { rPar_UInt_idx(null) }
    check("UInt_idx val") { rVal_UInt_idx() }
    check("UInt_idx var") { rVar_UInt_idx() }
    check("UInt_idx prop") { rProp_UInt_idx() }
    check("UInt_idx call") { rCall_UInt_idx(true) }
    check("UInt_idx call null") { rCall_UInt_idx(false) }
}
fun part600() {
    check("UInt_idx inlined param") { iPar_UInt_idx(listOf(4000000000u)) }
    check("UInt_idx inlined prop") { iProp_UInt_idx() }
    check("UInt_idx inlined lib call") { iCall_UInt_idx(true) }
    check("UInt_idx inlined lib call null") { iCall_UInt_idx(false) }
    check("UInt_first param") { rPar_UInt_first(listOf(4000000000u)) }
    check("UInt_first param null") { rPar_UInt_first(null) }
    check("UInt_first val") { rVal_UInt_first() }
    check("UInt_first var") { rVar_UInt_first() }
    check("UInt_first prop") { rProp_UInt_first() }
    check("UInt_first call") { rCall_UInt_first(true) }
    check("UInt_first call null") { rCall_UInt_first(false) }
    check("UInt_first inlined param") { iPar_UInt_first(listOf(4000000000u)) }
    check("UInt_first inlined prop") { iProp_UInt_first() }
    check("UInt_first inlined lib call") { iCall_UInt_first(true) }
    check("UInt_first inlined lib call null") { iCall_UInt_first(false) }
    check("UInt_item param") { rPar_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item param null") { rPar_UInt_item(null) }
    check("UInt_item val") { rVal_UInt_item() }
    check("UInt_item var") { rVar_UInt_item() }
    check("UInt_item prop") { rProp_UInt_item() }
    check("UInt_item call") { rCall_UInt_item(true) }
    check("UInt_item call null") { rCall_UInt_item(false) }
    check("UInt_item inlined param") { iPar_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item inlined prop") { iProp_UInt_item() }
    check("UInt_item inlined lib call") { iCall_UInt_item(true) }
    check("UInt_item inlined lib call null") { iCall_UInt_item(false) }
    check("UInt_item typedVal") { x_typedVal_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item typedVal null") { x_typedVal_UInt_item(null) }
    check("UInt_item val") { x_val_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item val null") { x_val_UInt_item(null) }
    check("UInt_item var") { x_var_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item var null") { x_var_UInt_item(null) }
    check("UInt_item elvis") { x_elvis_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item elvis null") { x_elvis_UInt_item(null) }
    check("UInt_item elvisOther") { x_elvisOther_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item elvisOther null") { x_elvisOther_UInt_item(null) }
    check("UInt_item elvisRet") { x_elvisRet_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item elvisRet null") { x_elvisRet_UInt_item(null) }
    check("UInt_item elvisThrow") { x_elvisThrow_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item elvisThrow null") { x_elvisThrow_UInt_item(null) }
    check("UInt_item any") { x_any_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item any null") { x_any_UInt_item(null) }
    check("UInt_item anyVal") { x_anyVal_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item anyVal null") { x_anyVal_UInt_item(null) }
    check("UInt_item generic") { x_generic_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item generic null") { x_generic_UInt_item(null) }
    check("UInt_item genericT") { x_genericT_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item genericT null") { x_genericT_UInt_item(null) }
    check("UInt_item list") { x_list_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item list null") { x_list_UInt_item(null) }
    check("UInt_item template") { x_template_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item template null") { x_template_UInt_item(null) }
    check("UInt_item smart") { x_smart_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item smart null") { x_smart_UInt_item(null) }
    check("UInt_item chainLet") { x_chainLet_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item chainLet null") { x_chainLet_UInt_item(null) }
    check("UInt_item chainLet2") { x_chainLet2_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item chainLet2 null") { x_chainLet2_UInt_item(null) }
    check("UInt_item eq") { x_eq_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item eq null") { x_eq_UInt_item(null) }
    check("UInt_item bang") { x_bang_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item bang null") { x_bang_UInt_item(null) }
    check("UInt_item ifv") { x_ifv_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item ifv null") { x_ifv_UInt_item(null) }
    check("UInt_item whenv") { x_whenv_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item whenv null") { x_whenv_UInt_item(null) }
    check("UInt_item tryv") { x_tryv_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item tryv null") { x_tryv_UInt_item(null) }
    check("UInt_item lam") { x_lam_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item lam null") { x_lam_UInt_item(null) }
    check("UInt_item vararg") { x_vararg_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item vararg null") { x_vararg_UInt_item(null) }
    check("UInt_item takeIf") { x_takeIf_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item takeIf null") { x_takeIf_UInt_item(null) }
    check("UInt_item box") { x_box_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item box null") { x_box_UInt_item(null) }
    check("UInt_item asQ") { x_asQ_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item asQ null") { x_asQ_UInt_item(null) }
    check("UInt_item text") { x_text_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item text null") { x_text_UInt_item(null) }
    check("UInt_item arith") { x_arith_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item arith null") { x_arith_UInt_item(null) }
    check("UInt_item arithSmart") { x_arithSmart_UInt_item(Box<UInt>(4000000000u)) }
    check("UInt_item arithSmart null") { x_arithSmart_UInt_item(null) }
    check("UInt_slot param") { rPar_UInt_slot(Box<UInt>(4000000000u)) }
    check("UInt_slot param null") { rPar_UInt_slot(null) }
    check("UInt_slot val") { rVal_UInt_slot() }
    check("UInt_slot var") { rVar_UInt_slot() }
    check("UInt_slot prop") { rProp_UInt_slot() }
    check("UInt_slot call") { rCall_UInt_slot(true) }
    check("UInt_slot call null") { rCall_UInt_slot(false) }
    check("UInt_slot inlined param") { iPar_UInt_slot(Box<UInt>(4000000000u)) }
    check("UInt_slot inlined prop") { iProp_UInt_slot() }
    check("UInt_slot inlined lib call") { iCall_UInt_slot(true) }
    check("UInt_slot inlined lib call null") { iCall_UInt_slot(false) }
    check("UInt_fn param") { rPar_UInt_fn(Box<UInt>(4000000000u)) }
    check("UInt_fn param null") { rPar_UInt_fn(null) }
    check("UInt_fn val") { rVal_UInt_fn() }
    check("UInt_fn var") { rVar_UInt_fn() }
    check("UInt_fn prop") { rProp_UInt_fn() }
    check("UInt_fn call") { rCall_UInt_fn(true) }
    check("UInt_fn call null") { rCall_UInt_fn(false) }
    check("UInt_fn inlined param") { iPar_UInt_fn(Box<UInt>(4000000000u)) }
    check("UInt_fn inlined prop") { iProp_UInt_fn() }
    check("UInt_fn inlined lib call") { iCall_UInt_fn(true) }
    check("UInt_fn inlined lib call null") { iCall_UInt_fn(false) }
    check("UInt_put param") { rPar_UInt_put(mutableMapOf("a" to 4000000000u)) }
    check("UInt_put param null") { rPar_UInt_put(null) }
    check("UInt_put val") { rVal_UInt_put() }
    check("UInt_put var") { rVar_UInt_put() }
    check("UInt_put prop") { rProp_UInt_put() }
    check("UInt_put call") { rCall_UInt_put(true) }
    check("UInt_put call null") { rCall_UInt_put(false) }
    check("UInt_put inlined param") { iPar_UInt_put(mutableMapOf("a" to 4000000000u)) }
    check("UInt_put inlined prop") { iProp_UInt_put() }
    check("UInt_put inlined lib call") { iCall_UInt_put(true) }
    check("UInt_put inlined lib call null") { iCall_UInt_put(false) }
    check("UInt ext on nullable") { vr_UInt(4000000000u) }
    check("UInt ext on nullable null") { vr_UInt(null) }
    check("UInt let libId") { vl_UInt(4000000000u) }
    check("UInt let libId null") { vl_UInt(null) }
    check("UInt let 1") { vh_UInt(4000000000u) }
    check("UInt libGet") { lg_UInt(mapOf("a" to 4000000000u)) }
    check("UInt libGet null") { lg_UInt(null) }
    check("UInt libOr") { lo_UInt(4000000000u) }
    check("UInt libOr null") { lo_UInt(null) }
    check("UInt ?: same") { el_UInt_same(4000000000u) }
    check("UInt ?: same null") { el_UInt_same(null) }
    check("UInt ?: txt") { el_UInt_txt(4000000000u) }
    check("UInt ?: txt null") { el_UInt_txt(null) }
    check("UInt ?: lng") { el_UInt_lng(4000000000u) }
    check("UInt ?: lng null") { el_UInt_lng(null) }
    check("UInt ?: dbl") { el_UInt_dbl(4000000000u) }
    check("UInt ?: dbl null") { el_UInt_dbl(null) }
    check("UInt ?: int") { el_UInt_int(4000000000u) }
    check("UInt ?: int null") { el_UInt_int(null) }
    check("UInt ?: bool") { el_UInt_bool(4000000000u) }
    check("UInt ?: bool null") { el_UInt_bool(null) }
    check("UInt ?: null") { el_UInt_null(4000000000u) }
    check("UInt ?: null null") { el_UInt_null(null) }
    check("UInt ?: list") { el_UInt_list(4000000000u) }
    check("UInt ?: list null") { el_UInt_list(null) }
    check("UInt ?: en") { el_UInt_en(4000000000u) }
    check("UInt ?: en null") { el_UInt_en(null) }
    check("UInt ?: nullable") { en_UInt(4000000000u, 9u) }
    check("UInt ?: nullable 2") { en_UInt(null, 9u) }
    check("UInt ?: nullable 3") { en_UInt(null, null) }
    check("UInt chain") { e3_UInt(null, 4000000000u) }
    check("UInt chain 2") { e3_UInt(null, null) }
    check("UInt ?: generic") { ega_UInt(null, mapOf("a" to 4000000000u)) }
}
fun part750() {
    check("UInt ?: generic 2") { ega_UInt(9u, mapOf("a" to 4000000000u)) }
    check("UInt ?: smart") { esm_UInt(null, 4000000000u) }
    check("UInt ?: smart 2") { esm_UInt(9u, 4000000000u) }
    check("UInt is-smart ?:") { esa_UInt(4000000000u, null) }
    check("UInt is-smart ?: 2") { esa_UInt(null, 4000000000u) }
    check("UInt ?: return") { er_UInt(4000000000u) }
    check("UInt ?: return null") { er_UInt(null) }
    check("UInt ?: throw") { et_UInt(4000000000u) }
    check("UInt ?: throw null") { et_UInt(null) }
    check("UInt inlined ?:") { ei_UInt(null, 4000000000u) }
    check("UInt ?: run null") { ev_UInt(null) }
    check("UInt ?: takeIf") { ek_UInt(null) }
    check("UInt ?: takeIf 2") { ek_UInt(4000000000u) }
    check("UInt !!") { eb_UInt(4000000000u) }
    check("UInt !! null") { eb_UInt(null) }
    check("UInt !! generic") { ebg_UInt(mapOf("a" to 4000000000u)) }
    check("UInt !! generic null") { ebg_UInt(mapOf()) }
    check("UInt !! inlined") { ebi_UInt(mapOf("a" to 4000000000u)) }
    check("UInt as?") { ec_UInt(4000000000u) }
    check("UInt as? miss") { ec_UInt(listOf(1)) }
    check("UInt as? ?:") { ece_UInt(4000000000u) }
    check("UInt as? ?: miss") { ece_UInt(listOf(1)) }
    check("UInt if generic") { ji_UInt(true, mapOf("a" to 4000000000u)) }
    check("UInt if generic null") { ji_UInt(false, mapOf("a" to 4000000000u)) }
    check("UInt if any") { jj_UInt(true, 4000000000u) }
    check("UInt if any null") { jj_UInt(true, null) }
    check("UInt when 0") { jw_UInt(0, mapOf("a" to 4000000000u), 4000000000u) }
    check("UInt when 1") { jw_UInt(1, mapOf("a" to 4000000000u), 4000000000u) }
    check("UInt when 2") { jw_UInt(2, mapOf("a" to 4000000000u), 4000000000u) }
    check("UInt when 3") { jw_UInt(3, mapOf("a" to 4000000000u), 4000000000u) }
    check("UInt when 4") { jw_UInt(4, mapOf("a" to 4000000000u), 4000000000u) }
    check("UInt try") { jt_UInt(mapOf("a" to 4000000000u)) }
    check("UInt member a") { G_UInt(Box(4000000000u), null).a() }
    check("UInt member a null") { G_UInt(null, null).a() }
    check("UInt member s") { G_UInt(Box(4000000000u), null).s() }
    check("UInt member s null") { G_UInt(null, null).s() }
    check("UInt member d") { G_UInt(Box(4000000000u), null).d() }
    check("UInt member d null") { G_UInt(null, null).d() }
    check("VStr_get param") { rPar_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get param null") { rPar_VStr_get(null) }
    check("VStr_get val") { rVal_VStr_get() }
    check("VStr_get var") { rVar_VStr_get() }
    check("VStr_get prop") { rProp_VStr_get() }
    check("VStr_get call") { rCall_VStr_get(true) }
    check("VStr_get call null") { rCall_VStr_get(false) }
    check("VStr_get inlined param") { iPar_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get inlined prop") { iProp_VStr_get() }
    check("VStr_get inlined lib call") { iCall_VStr_get(true) }
    check("VStr_get inlined lib call null") { iCall_VStr_get(false) }
    check("VStr_get typedVal") { x_typedVal_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get typedVal null") { x_typedVal_VStr_get(null) }
    check("VStr_get val") { x_val_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get val null") { x_val_VStr_get(null) }
    check("VStr_get var") { x_var_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get var null") { x_var_VStr_get(null) }
    check("VStr_get elvis") { x_elvis_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get elvis null") { x_elvis_VStr_get(null) }
    check("VStr_get elvisOther") { x_elvisOther_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get elvisOther null") { x_elvisOther_VStr_get(null) }
    check("VStr_get elvisRet") { x_elvisRet_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get elvisRet null") { x_elvisRet_VStr_get(null) }
    check("VStr_get elvisThrow") { x_elvisThrow_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get elvisThrow null") { x_elvisThrow_VStr_get(null) }
    check("VStr_get any") { x_any_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get any null") { x_any_VStr_get(null) }
    check("VStr_get anyVal") { x_anyVal_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get anyVal null") { x_anyVal_VStr_get(null) }
    check("VStr_get generic") { x_generic_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get generic null") { x_generic_VStr_get(null) }
    check("VStr_get genericT") { x_genericT_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get genericT null") { x_genericT_VStr_get(null) }
    check("VStr_get list") { x_list_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get list null") { x_list_VStr_get(null) }
    check("VStr_get template") { x_template_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get template null") { x_template_VStr_get(null) }
    check("VStr_get smart") { x_smart_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get smart null") { x_smart_VStr_get(null) }
    check("VStr_get chainLet") { x_chainLet_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get chainLet null") { x_chainLet_VStr_get(null) }
    check("VStr_get chainLet2") { x_chainLet2_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get chainLet2 null") { x_chainLet2_VStr_get(null) }
    check("VStr_get eq") { x_eq_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get eq null") { x_eq_VStr_get(null) }
    check("VStr_get bang") { x_bang_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get bang null") { x_bang_VStr_get(null) }
    check("VStr_get ifv") { x_ifv_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get ifv null") { x_ifv_VStr_get(null) }
    check("VStr_get whenv") { x_whenv_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get whenv null") { x_whenv_VStr_get(null) }
    check("VStr_get tryv") { x_tryv_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get tryv null") { x_tryv_VStr_get(null) }
    check("VStr_get lam") { x_lam_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get lam null") { x_lam_VStr_get(null) }
    check("VStr_get vararg") { x_vararg_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get vararg null") { x_vararg_VStr_get(null) }
    check("VStr_get takeIf") { x_takeIf_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get takeIf null") { x_takeIf_VStr_get(null) }
    check("VStr_get box") { x_box_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get box null") { x_box_VStr_get(null) }
    check("VStr_get asQ") { x_asQ_VStr_get(mapOf("a" to VStr("v"))) }
    check("VStr_get asQ null") { x_asQ_VStr_get(null) }
    check("VStr_idx param") { rPar_VStr_idx(listOf(VStr("v"))) }
    check("VStr_idx param null") { rPar_VStr_idx(null) }
    check("VStr_idx val") { rVal_VStr_idx() }
    check("VStr_idx var") { rVar_VStr_idx() }
    check("VStr_idx prop") { rProp_VStr_idx() }
    check("VStr_idx call") { rCall_VStr_idx(true) }
    check("VStr_idx call null") { rCall_VStr_idx(false) }
    check("VStr_idx inlined param") { iPar_VStr_idx(listOf(VStr("v"))) }
    check("VStr_idx inlined prop") { iProp_VStr_idx() }
    check("VStr_idx inlined lib call") { iCall_VStr_idx(true) }
    check("VStr_idx inlined lib call null") { iCall_VStr_idx(false) }
    check("VStr_first param") { rPar_VStr_first(listOf(VStr("v"))) }
    check("VStr_first param null") { rPar_VStr_first(null) }
    check("VStr_first val") { rVal_VStr_first() }
    check("VStr_first var") { rVar_VStr_first() }
    check("VStr_first prop") { rProp_VStr_first() }
    check("VStr_first call") { rCall_VStr_first(true) }
    check("VStr_first call null") { rCall_VStr_first(false) }
    check("VStr_first inlined param") { iPar_VStr_first(listOf(VStr("v"))) }
    check("VStr_first inlined prop") { iProp_VStr_first() }
    check("VStr_first inlined lib call") { iCall_VStr_first(true) }
    check("VStr_first inlined lib call null") { iCall_VStr_first(false) }
    check("VStr_item param") { rPar_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item param null") { rPar_VStr_item(null) }
    check("VStr_item val") { rVal_VStr_item() }
    check("VStr_item var") { rVar_VStr_item() }
    check("VStr_item prop") { rProp_VStr_item() }
    check("VStr_item call") { rCall_VStr_item(true) }
    check("VStr_item call null") { rCall_VStr_item(false) }
    check("VStr_item inlined param") { iPar_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item inlined prop") { iProp_VStr_item() }
    check("VStr_item inlined lib call") { iCall_VStr_item(true) }
    check("VStr_item inlined lib call null") { iCall_VStr_item(false) }
    check("VStr_item typedVal") { x_typedVal_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item typedVal null") { x_typedVal_VStr_item(null) }
    check("VStr_item val") { x_val_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item val null") { x_val_VStr_item(null) }
    check("VStr_item var") { x_var_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item var null") { x_var_VStr_item(null) }
    check("VStr_item elvis") { x_elvis_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item elvis null") { x_elvis_VStr_item(null) }
    check("VStr_item elvisOther") { x_elvisOther_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item elvisOther null") { x_elvisOther_VStr_item(null) }
    check("VStr_item elvisRet") { x_elvisRet_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item elvisRet null") { x_elvisRet_VStr_item(null) }
    check("VStr_item elvisThrow") { x_elvisThrow_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item elvisThrow null") { x_elvisThrow_VStr_item(null) }
    check("VStr_item any") { x_any_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item any null") { x_any_VStr_item(null) }
}
fun part900() {
    check("VStr_item anyVal") { x_anyVal_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item anyVal null") { x_anyVal_VStr_item(null) }
    check("VStr_item generic") { x_generic_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item generic null") { x_generic_VStr_item(null) }
    check("VStr_item genericT") { x_genericT_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item genericT null") { x_genericT_VStr_item(null) }
    check("VStr_item list") { x_list_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item list null") { x_list_VStr_item(null) }
    check("VStr_item template") { x_template_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item template null") { x_template_VStr_item(null) }
    check("VStr_item smart") { x_smart_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item smart null") { x_smart_VStr_item(null) }
    check("VStr_item chainLet") { x_chainLet_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item chainLet null") { x_chainLet_VStr_item(null) }
    check("VStr_item chainLet2") { x_chainLet2_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item chainLet2 null") { x_chainLet2_VStr_item(null) }
    check("VStr_item eq") { x_eq_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item eq null") { x_eq_VStr_item(null) }
    check("VStr_item bang") { x_bang_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item bang null") { x_bang_VStr_item(null) }
    check("VStr_item ifv") { x_ifv_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item ifv null") { x_ifv_VStr_item(null) }
    check("VStr_item whenv") { x_whenv_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item whenv null") { x_whenv_VStr_item(null) }
    check("VStr_item tryv") { x_tryv_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item tryv null") { x_tryv_VStr_item(null) }
    check("VStr_item lam") { x_lam_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item lam null") { x_lam_VStr_item(null) }
    check("VStr_item vararg") { x_vararg_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item vararg null") { x_vararg_VStr_item(null) }
    check("VStr_item takeIf") { x_takeIf_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item takeIf null") { x_takeIf_VStr_item(null) }
    check("VStr_item box") { x_box_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item box null") { x_box_VStr_item(null) }
    check("VStr_item asQ") { x_asQ_VStr_item(Box<VStr>(VStr("v"))) }
    check("VStr_item asQ null") { x_asQ_VStr_item(null) }
    check("VStr_slot param") { rPar_VStr_slot(Box<VStr>(VStr("v"))) }
    check("VStr_slot param null") { rPar_VStr_slot(null) }
    check("VStr_slot val") { rVal_VStr_slot() }
    check("VStr_slot var") { rVar_VStr_slot() }
    check("VStr_slot prop") { rProp_VStr_slot() }
    check("VStr_slot call") { rCall_VStr_slot(true) }
    check("VStr_slot call null") { rCall_VStr_slot(false) }
    check("VStr_slot inlined param") { iPar_VStr_slot(Box<VStr>(VStr("v"))) }
    check("VStr_slot inlined prop") { iProp_VStr_slot() }
    check("VStr_slot inlined lib call") { iCall_VStr_slot(true) }
    check("VStr_slot inlined lib call null") { iCall_VStr_slot(false) }
    check("VStr_fn param") { rPar_VStr_fn(Box<VStr>(VStr("v"))) }
    check("VStr_fn param null") { rPar_VStr_fn(null) }
    check("VStr_fn val") { rVal_VStr_fn() }
    check("VStr_fn var") { rVar_VStr_fn() }
    check("VStr_fn prop") { rProp_VStr_fn() }
    check("VStr_fn call") { rCall_VStr_fn(true) }
    check("VStr_fn call null") { rCall_VStr_fn(false) }
    check("VStr_fn inlined param") { iPar_VStr_fn(Box<VStr>(VStr("v"))) }
    check("VStr_fn inlined prop") { iProp_VStr_fn() }
    check("VStr_fn inlined lib call") { iCall_VStr_fn(true) }
    check("VStr_fn inlined lib call null") { iCall_VStr_fn(false) }
    check("VStr_put param") { rPar_VStr_put(mutableMapOf("a" to VStr("v"))) }
    check("VStr_put param null") { rPar_VStr_put(null) }
    check("VStr_put val") { rVal_VStr_put() }
    check("VStr_put var") { rVar_VStr_put() }
    check("VStr_put prop") { rProp_VStr_put() }
    check("VStr_put call") { rCall_VStr_put(true) }
    check("VStr_put call null") { rCall_VStr_put(false) }
    check("VStr_put inlined param") { iPar_VStr_put(mutableMapOf("a" to VStr("v"))) }
    check("VStr_put inlined prop") { iProp_VStr_put() }
    check("VStr_put inlined lib call") { iCall_VStr_put(true) }
    check("VStr_put inlined lib call null") { iCall_VStr_put(false) }
    check("VStr ext on nullable") { vr_VStr(VStr("v")) }
    check("VStr ext on nullable null") { vr_VStr(null) }
    check("VStr let libId") { vl_VStr(VStr("v")) }
    check("VStr let libId null") { vl_VStr(null) }
    check("VStr let 1") { vh_VStr(VStr("v")) }
    check("VStr libGet") { lg_VStr(mapOf("a" to VStr("v"))) }
    check("VStr libGet null") { lg_VStr(null) }
    check("VStr libOr") { lo_VStr(VStr("v")) }
    check("VStr libOr null") { lo_VStr(null) }
    check("VStr ?: same") { el_VStr_same(VStr("v")) }
    check("VStr ?: same null") { el_VStr_same(null) }
    check("VStr ?: txt") { el_VStr_txt(VStr("v")) }
    check("VStr ?: txt null") { el_VStr_txt(null) }
    check("VStr ?: lng") { el_VStr_lng(VStr("v")) }
    check("VStr ?: lng null") { el_VStr_lng(null) }
    check("VStr ?: dbl") { el_VStr_dbl(VStr("v")) }
    check("VStr ?: dbl null") { el_VStr_dbl(null) }
    check("VStr ?: int") { el_VStr_int(VStr("v")) }
    check("VStr ?: int null") { el_VStr_int(null) }
    check("VStr ?: bool") { el_VStr_bool(VStr("v")) }
    check("VStr ?: bool null") { el_VStr_bool(null) }
    check("VStr ?: null") { el_VStr_null(VStr("v")) }
    check("VStr ?: null null") { el_VStr_null(null) }
    check("VStr ?: list") { el_VStr_list(VStr("v")) }
    check("VStr ?: list null") { el_VStr_list(null) }
    check("VStr ?: en") { el_VStr_en(VStr("v")) }
    check("VStr ?: en null") { el_VStr_en(null) }
    check("VStr ?: nullable") { en_VStr(VStr("v"), VStr("w")) }
    check("VStr ?: nullable 2") { en_VStr(null, VStr("w")) }
    check("VStr ?: nullable 3") { en_VStr(null, null) }
    check("VStr chain") { e3_VStr(null, VStr("v")) }
    check("VStr chain 2") { e3_VStr(null, null) }
    check("VStr ?: generic") { ega_VStr(null, mapOf("a" to VStr("v"))) }
    check("VStr ?: generic 2") { ega_VStr(VStr("w"), mapOf("a" to VStr("v"))) }
    check("VStr ?: smart") { esm_VStr(null, VStr("v")) }
    check("VStr ?: smart 2") { esm_VStr(VStr("w"), VStr("v")) }
    check("VStr is-smart ?:") { esa_VStr(VStr("v"), null) }
    check("VStr is-smart ?: 2") { esa_VStr(null, VStr("v")) }
    check("VStr ?: return") { er_VStr(VStr("v")) }
    check("VStr ?: return null") { er_VStr(null) }
    check("VStr ?: throw") { et_VStr(VStr("v")) }
    check("VStr ?: throw null") { et_VStr(null) }
    check("VStr inlined ?:") { ei_VStr(null, VStr("v")) }
    check("VStr ?: run null") { ev_VStr(null) }
    check("VStr ?: takeIf") { ek_VStr(null) }
    check("VStr ?: takeIf 2") { ek_VStr(VStr("v")) }
    check("VStr !!") { eb_VStr(VStr("v")) }
    check("VStr !! null") { eb_VStr(null) }
    check("VStr !! generic") { ebg_VStr(mapOf("a" to VStr("v"))) }
    check("VStr !! generic null") { ebg_VStr(mapOf()) }
    check("VStr !! inlined") { ebi_VStr(mapOf("a" to VStr("v"))) }
    check("VStr as?") { ec_VStr(VStr("v")) }
    check("VStr as? miss") { ec_VStr(listOf(1)) }
    check("VStr as? ?:") { ece_VStr(VStr("v")) }
    check("VStr as? ?: miss") { ece_VStr(listOf(1)) }
    check("VStr if generic") { ji_VStr(true, mapOf("a" to VStr("v"))) }
    check("VStr if generic null") { ji_VStr(false, mapOf("a" to VStr("v"))) }
    check("VStr if any") { jj_VStr(true, VStr("v")) }
    check("VStr if any null") { jj_VStr(true, null) }
    check("VStr when 0") { jw_VStr(0, mapOf("a" to VStr("v")), VStr("v")) }
    check("VStr when 1") { jw_VStr(1, mapOf("a" to VStr("v")), VStr("v")) }
    check("VStr when 2") { jw_VStr(2, mapOf("a" to VStr("v")), VStr("v")) }
    check("VStr when 3") { jw_VStr(3, mapOf("a" to VStr("v")), VStr("v")) }
    check("VStr when 4") { jw_VStr(4, mapOf("a" to VStr("v")), VStr("v")) }
    check("VStr try") { jt_VStr(mapOf("a" to VStr("v"))) }
    check("VStr member a") { G_VStr(Box(VStr("v")), null).a() }
    check("VStr member a null") { G_VStr(null, null).a() }
    check("VStr member s") { G_VStr(Box(VStr("v")), null).s() }
    check("VStr member s null") { G_VStr(null, null).s() }
    check("VStr member d") { G_VStr(Box(VStr("v")), null).d() }
    check("VStr member d null") { G_VStr(null, null).d() }
    check("Int gen safe") { gs(Box<Int>(5)) }
    check("Int gen safe null") { gs<Int>(null) }
    check("Int gen elvis") { ge<Int>(null, 5) }
    check("Int gen def") { gd(null, 5) }
    check("Boolean gen safe") { gs(Box<Boolean>(true)) }
    check("Boolean gen safe null") { gs<Boolean>(null) }
    check("Boolean gen elvis") { ge<Boolean>(null, true) }
    check("Boolean gen def") { gd(null, true) }
    check("UInt gen safe") { gs(Box<UInt>(4000000000u)) }
    check("UInt gen safe null") { gs<UInt>(null) }
}
fun part1050() {
    check("UInt gen elvis") { ge<UInt>(null, 4000000000u) }
    check("UInt gen def") { gd(null, 4000000000u) }
    check("VStr gen safe") { gs(Box<VStr>(VStr("v"))) }
    check("VStr gen safe null") { gs<VStr>(null) }
    check("VStr gen elvis") { ge<VStr>(null, VStr("v")) }
    check("VStr gen def") { gd(null, VStr("v")) }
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
