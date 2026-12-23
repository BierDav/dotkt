val p_Short_get: Map<String, Short>? = mapOf("a" to 500.toShort())
var q_Short_get: Map<String, Short>? = mapOf("a" to 500.toShort())
fun c_Short_get(o: Boolean): Map<String, Short>? = if (o) mapOf("a" to 500.toShort()) else null
fun rPar_Short_get(m: Map<String, Short>?): Short? = m?.get("a")
fun rVal_Short_get(): Short? { val m: Map<String, Short>? = c_Short_get(true); return m?.get("a") }
fun rVar_Short_get(): Short? { var m: Map<String, Short>? = null; m = c_Short_get(true); return m?.get("a") }
fun rProp_Short_get(): Short? = p_Short_get?.get("a")
fun rCall_Short_get(o: Boolean): Short? = c_Short_get(o)?.get("a")
fun iPar_Short_get(m: Map<String, Short>?): Short? = run { m?.get("a") }
fun iProp_Short_get(): Short? = run { p_Short_get?.get("a") }
fun iCall_Short_get(o: Boolean): Short? = libRun { c_Short_get(o)?.get("a") }
fun x_typedVal_Short_get(m: Map<String, Short>?): Short? { val r: Short? = m?.get("a"); return r }
fun x_val_Short_get(m: Map<String, Short>?): Short? { val r = m?.get("a"); return r }
fun x_var_Short_get(m: Map<String, Short>?): Short? { var r: Short? = null; r = m?.get("a"); return r }
fun x_elvis_Short_get(m: Map<String, Short>?): Short = m?.get("a") ?: 9.toShort()
fun x_elvisOther_Short_get(m: Map<String, Short>?): Any = m?.get("a") ?: "none"
fun x_elvisRet_Short_get(m: Map<String, Short>?): Any { val r = m?.get("a") ?: return "ret"; return r }
fun x_elvisThrow_Short_get(m: Map<String, Short>?): Any = m?.get("a") ?: throw IllegalStateException()
fun x_any_Short_get(m: Map<String, Short>?): Any? = m?.get("a")
fun x_anyVal_Short_get(m: Map<String, Short>?): Any? { val r: Any? = m?.get("a"); return r }
fun x_generic_Short_get(m: Map<String, Short>?): Any? = libId(m?.get("a"))
fun x_genericT_Short_get(m: Map<String, Short>?): Short? = libId<Short>(m?.get("a"))
fun x_list_Short_get(m: Map<String, Short>?): Any? = listOf(m?.get("a"))
fun x_template_Short_get(m: Map<String, Short>?): String = "<${m?.get("a") == null}>"
fun x_smart_Short_get(m: Map<String, Short>?): Any? { val r = m?.get("a"); if (r != null) { val s: Short = r; return s }; return "none" }
fun x_chainLet_Short_get(m: Map<String, Short>?): Any? = m?.get("a")?.let { libId(it) }
fun x_chainLet2_Short_get(m: Map<String, Short>?): Short? = m?.get("a")?.let { x -> m?.get("a")?.let { x } }
fun x_eq_Short_get(m: Map<String, Short>?): Boolean = m?.get("a") == 500.toShort()
fun x_bang_Short_get(m: Map<String, Short>?): Short = m?.get("a")!!
fun x_ifv_Short_get(m: Map<String, Short>?): Short? = if (m === null) null else m?.get("a")
fun x_whenv_Short_get(m: Map<String, Short>?): Any? = when (val r = m?.get("a")) { null -> "none"; 500.toShort() -> r; else -> "other" }
fun x_tryv_Short_get(m: Map<String, Short>?): Short? = try { m?.get("a") } finally { }
fun x_lam_Short_get(m: Map<String, Short>?): Any? { val f = { m?.get("a") }; return f() }
fun x_vararg_Short_get(m: Map<String, Short>?): Any? = listOf<Short?>(9.toShort(), m?.get("a"))
fun x_takeIf_Short_get(m: Map<String, Short>?): Short? = m?.get("a")?.takeIf { it == 500.toShort() }
fun x_box_Short_get(m: Map<String, Short>?): Any? = Box(m?.get("a")).item
fun x_asQ_Short_get(m: Map<String, Short>?): Any? = (m?.get("a") as Any?) as? Short
fun x_text_Short_get(m: Map<String, Short>?): String = "<${m?.get("a") ?: "none"}>"
fun x_arith_Short_get(m: Map<String, Short>?): Any? { val r = m?.get("a") ?: 9.toShort(); return r+1 }
fun x_arithSmart_Short_get(m: Map<String, Short>?): Any? { val r = m?.get("a"); return if (r != null) r+1 else null }
val p_Short_idx: List<Short>? = listOf(500.toShort())
var q_Short_idx: List<Short>? = listOf(500.toShort())
fun c_Short_idx(o: Boolean): List<Short>? = if (o) listOf(500.toShort()) else null
fun rPar_Short_idx(m: List<Short>?): Short? = m?.getOrNull(0)
fun rVal_Short_idx(): Short? { val m: List<Short>? = c_Short_idx(true); return m?.getOrNull(0) }
fun rVar_Short_idx(): Short? { var m: List<Short>? = null; m = c_Short_idx(true); return m?.getOrNull(0) }
fun rProp_Short_idx(): Short? = p_Short_idx?.getOrNull(0)
fun rCall_Short_idx(o: Boolean): Short? = c_Short_idx(o)?.getOrNull(0)
fun iPar_Short_idx(m: List<Short>?): Short? = run { m?.getOrNull(0) }
fun iProp_Short_idx(): Short? = run { p_Short_idx?.getOrNull(0) }
fun iCall_Short_idx(o: Boolean): Short? = libRun { c_Short_idx(o)?.getOrNull(0) }
val p_Short_first: List<Short>? = listOf(500.toShort())
var q_Short_first: List<Short>? = listOf(500.toShort())
fun c_Short_first(o: Boolean): List<Short>? = if (o) listOf(500.toShort()) else null
fun rPar_Short_first(m: List<Short>?): Short? = m?.firstOrNull()
fun rVal_Short_first(): Short? { val m: List<Short>? = c_Short_first(true); return m?.firstOrNull() }
fun rVar_Short_first(): Short? { var m: List<Short>? = null; m = c_Short_first(true); return m?.firstOrNull() }
fun rProp_Short_first(): Short? = p_Short_first?.firstOrNull()
fun rCall_Short_first(o: Boolean): Short? = c_Short_first(o)?.firstOrNull()
fun iPar_Short_first(m: List<Short>?): Short? = run { m?.firstOrNull() }
fun iProp_Short_first(): Short? = run { p_Short_first?.firstOrNull() }
fun iCall_Short_first(o: Boolean): Short? = libRun { c_Short_first(o)?.firstOrNull() }
val p_Short_item: Box<Short>? = Box<Short>(500.toShort())
var q_Short_item: Box<Short>? = Box<Short>(500.toShort())
fun c_Short_item(o: Boolean): Box<Short>? = if (o) Box<Short>(500.toShort()) else null
fun rPar_Short_item(m: Box<Short>?): Short? = m?.item
fun rVal_Short_item(): Short? { val m: Box<Short>? = c_Short_item(true); return m?.item }
fun rVar_Short_item(): Short? { var m: Box<Short>? = null; m = c_Short_item(true); return m?.item }
fun rProp_Short_item(): Short? = p_Short_item?.item
fun rCall_Short_item(o: Boolean): Short? = c_Short_item(o)?.item
fun iPar_Short_item(m: Box<Short>?): Short? = run { m?.item }
fun iProp_Short_item(): Short? = run { p_Short_item?.item }
fun iCall_Short_item(o: Boolean): Short? = libRun { c_Short_item(o)?.item }
fun x_typedVal_Short_item(m: Box<Short>?): Short? { val r: Short? = m?.item; return r }
fun x_val_Short_item(m: Box<Short>?): Short? { val r = m?.item; return r }
fun x_var_Short_item(m: Box<Short>?): Short? { var r: Short? = null; r = m?.item; return r }
fun x_elvis_Short_item(m: Box<Short>?): Short = m?.item ?: 9.toShort()
fun x_elvisOther_Short_item(m: Box<Short>?): Any = m?.item ?: "none"
fun x_elvisRet_Short_item(m: Box<Short>?): Any { val r = m?.item ?: return "ret"; return r }
fun x_elvisThrow_Short_item(m: Box<Short>?): Any = m?.item ?: throw IllegalStateException()
fun x_any_Short_item(m: Box<Short>?): Any? = m?.item
fun x_anyVal_Short_item(m: Box<Short>?): Any? { val r: Any? = m?.item; return r }
fun x_generic_Short_item(m: Box<Short>?): Any? = libId(m?.item)
fun x_genericT_Short_item(m: Box<Short>?): Short? = libId<Short>(m?.item)
fun x_list_Short_item(m: Box<Short>?): Any? = listOf(m?.item)
fun x_template_Short_item(m: Box<Short>?): String = "<${m?.item == null}>"
fun x_smart_Short_item(m: Box<Short>?): Any? { val r = m?.item; if (r != null) { val s: Short = r; return s }; return "none" }
fun x_chainLet_Short_item(m: Box<Short>?): Any? = m?.item?.let { libId(it) }
fun x_chainLet2_Short_item(m: Box<Short>?): Short? = m?.item?.let { x -> m?.item?.let { x } }
fun x_eq_Short_item(m: Box<Short>?): Boolean = m?.item == 500.toShort()
fun x_bang_Short_item(m: Box<Short>?): Short = m?.item!!
fun x_ifv_Short_item(m: Box<Short>?): Short? = if (m === null) null else m?.item
fun x_whenv_Short_item(m: Box<Short>?): Any? = when (val r = m?.item) { null -> "none"; 500.toShort() -> r; else -> "other" }
fun x_tryv_Short_item(m: Box<Short>?): Short? = try { m?.item } finally { }
fun x_lam_Short_item(m: Box<Short>?): Any? { val f = { m?.item }; return f() }
fun x_vararg_Short_item(m: Box<Short>?): Any? = listOf<Short?>(9.toShort(), m?.item)
fun x_takeIf_Short_item(m: Box<Short>?): Short? = m?.item?.takeIf { it == 500.toShort() }
fun x_box_Short_item(m: Box<Short>?): Any? = Box(m?.item).item
fun x_asQ_Short_item(m: Box<Short>?): Any? = (m?.item as Any?) as? Short
fun x_text_Short_item(m: Box<Short>?): String = "<${m?.item ?: "none"}>"
fun x_arith_Short_item(m: Box<Short>?): Any? { val r = m?.item ?: 9.toShort(); return r+1 }
fun x_arithSmart_Short_item(m: Box<Short>?): Any? { val r = m?.item; return if (r != null) r+1 else null }
val p_Short_slot: Box<Short>? = Box<Short>(500.toShort())
var q_Short_slot: Box<Short>? = Box<Short>(500.toShort())
fun c_Short_slot(o: Boolean): Box<Short>? = if (o) Box<Short>(500.toShort()) else null
fun rPar_Short_slot(m: Box<Short>?): Short? = m?.slot
fun rVal_Short_slot(): Short? { val m: Box<Short>? = c_Short_slot(true); return m?.slot }
fun rVar_Short_slot(): Short? { var m: Box<Short>? = null; m = c_Short_slot(true); return m?.slot }
fun rProp_Short_slot(): Short? = p_Short_slot?.slot
fun rCall_Short_slot(o: Boolean): Short? = c_Short_slot(o)?.slot
fun iPar_Short_slot(m: Box<Short>?): Short? = run { m?.slot }
fun iProp_Short_slot(): Short? = run { p_Short_slot?.slot }
fun iCall_Short_slot(o: Boolean): Short? = libRun { c_Short_slot(o)?.slot }
val p_Short_fn: Box<Short>? = Box<Short>(500.toShort())
var q_Short_fn: Box<Short>? = Box<Short>(500.toShort())
fun c_Short_fn(o: Boolean): Box<Short>? = if (o) Box<Short>(500.toShort()) else null
fun rPar_Short_fn(m: Box<Short>?): Short? = m?.get()
fun rVal_Short_fn(): Short? { val m: Box<Short>? = c_Short_fn(true); return m?.get() }
fun rVar_Short_fn(): Short? { var m: Box<Short>? = null; m = c_Short_fn(true); return m?.get() }
fun rProp_Short_fn(): Short? = p_Short_fn?.get()
fun rCall_Short_fn(o: Boolean): Short? = c_Short_fn(o)?.get()
fun iPar_Short_fn(m: Box<Short>?): Short? = run { m?.get() }
fun iProp_Short_fn(): Short? = run { p_Short_fn?.get() }
fun iCall_Short_fn(o: Boolean): Short? = libRun { c_Short_fn(o)?.get() }
val p_Short_put: MutableMap<String, Short>? = mutableMapOf("a" to 500.toShort())
var q_Short_put: MutableMap<String, Short>? = mutableMapOf("a" to 500.toShort())
fun c_Short_put(o: Boolean): MutableMap<String, Short>? = if (o) mutableMapOf("a" to 500.toShort()) else null
fun rPar_Short_put(m: MutableMap<String, Short>?): Short? = m?.put("a", 9.toShort())
fun rVal_Short_put(): Short? { val m: MutableMap<String, Short>? = c_Short_put(true); return m?.put("a", 9.toShort()) }
fun rVar_Short_put(): Short? { var m: MutableMap<String, Short>? = null; m = c_Short_put(true); return m?.put("a", 9.toShort()) }
fun rProp_Short_put(): Short? = p_Short_put?.put("a", 9.toShort())
fun rCall_Short_put(o: Boolean): Short? = c_Short_put(o)?.put("a", 9.toShort())
fun iPar_Short_put(m: MutableMap<String, Short>?): Short? = run { m?.put("a", 9.toShort()) }
fun iProp_Short_put(): Short? = run { p_Short_put?.put("a", 9.toShort()) }
fun iCall_Short_put(o: Boolean): Short? = libRun { c_Short_put(o)?.put("a", 9.toShort()) }
fun <R> Short_ext(x: R): R? = x
fun Short.e_Short(): Short? = libId(this)
fun vr_Short(a: Short?): Short? = a?.e_Short()
fun vl_Short(a: Short?): Short? = a?.let { libId(it) }
fun vh_Short(a: Short?): Int? = a?.let { 1 }
fun lg_Short(m: Map<String, Short>?): Short? = libGet(m, "a")
fun lo_Short(a: Short?): Short = a.libOr { 9.toShort() }
fun el_Short_same(a: Short?): Any? = a ?: 9.toShort()
fun el_Short_txt(a: Short?): Any? = a ?: "none"
fun el_Short_lng(a: Short?): Any? = a ?: 4294967296L
fun el_Short_dbl(a: Short?): Any? = a ?: 1.5
fun el_Short_int(a: Short?): Any? = a ?: 7
fun el_Short_bool(a: Short?): Any? = a ?: true
fun el_Short_null(a: Short?): Any? = a ?: null
fun el_Short_list(a: Short?): Any? = a ?: listOf(1)
fun el_Short_en(a: Short?): Any? = a ?: Level.A
fun en_Short(a: Short?, b: Short?): Short? = a ?: b
fun e3_Short(a: Short?, b: Short?): Short = a ?: b ?: 9.toShort()
fun ega_Short(a: Short?, m: Map<String, Short>): Short? = a ?: m["a"]
fun esm_Short(a: Short?, b: Short?): Short { if (b != null) return a ?: b; return 9.toShort() }
fun esa_Short(a: Any?, b: Short?): Any? = if (a is Short?) a ?: b else 1
fun er_Short(a: Short?): Any? { val x = a ?: return "r"; return x }
fun et_Short(a: Short?): Short = a ?: throw IllegalStateException()
fun ei_Short(a: Short?, b: Short?): Any? = libId(run { a ?: b })
fun ev_Short(a: Short?): Short? = a ?: run { null }
fun ek_Short(a: Short?): Short? = a ?: 9.toShort().takeIf { it == 500.toShort() }
fun eb_Short(a: Short?): Short = a!!
fun ebg_Short(m: Map<String, Short>): Short = m["a"]!!
fun ebi_Short(m: Map<String, Short>): Any? = run { m["a"]!! }
fun ec_Short(a: Any?): Short? = a as? Short
fun ece_Short(a: Any?): Any = a as? Short ?: "none"
fun ji_Short(c: Boolean, m: Map<String, Short>): Short? = if (c) m["a"] else null
fun jj_Short(c: Boolean, a: Short?): Any? = if (c) a else "none"
fun jw_Short(c: Int, m: Map<String, Short>, a: Short?): Any? = run { when (c) { 0 -> m["a"]; 1 -> a; 2 -> 9.toShort(); 3 -> null; else -> "t" } }
fun jt_Short(m: Map<String, Short>): Short? = try { m["a"] } catch (e: Exception) { null }
class G_Short(val b: Box<Short>?, var n: Short?) { fun a(): Short? = b?.item; fun s(): Short? = n ?: b?.item; fun d() = b?.orElse(9.toShort()) }
val p_Double_get: Map<String, Double>? = mapOf("a" to 1.25e100)
var q_Double_get: Map<String, Double>? = mapOf("a" to 1.25e100)
fun c_Double_get(o: Boolean): Map<String, Double>? = if (o) mapOf("a" to 1.25e100) else null
fun rPar_Double_get(m: Map<String, Double>?): Double? = m?.get("a")
fun rVal_Double_get(): Double? { val m: Map<String, Double>? = c_Double_get(true); return m?.get("a") }
fun rVar_Double_get(): Double? { var m: Map<String, Double>? = null; m = c_Double_get(true); return m?.get("a") }
fun rProp_Double_get(): Double? = p_Double_get?.get("a")
fun rCall_Double_get(o: Boolean): Double? = c_Double_get(o)?.get("a")
fun iPar_Double_get(m: Map<String, Double>?): Double? = run { m?.get("a") }
fun iProp_Double_get(): Double? = run { p_Double_get?.get("a") }
fun iCall_Double_get(o: Boolean): Double? = libRun { c_Double_get(o)?.get("a") }
fun x_typedVal_Double_get(m: Map<String, Double>?): Double? { val r: Double? = m?.get("a"); return r }
fun x_val_Double_get(m: Map<String, Double>?): Double? { val r = m?.get("a"); return r }
fun x_var_Double_get(m: Map<String, Double>?): Double? { var r: Double? = null; r = m?.get("a"); return r }
fun x_elvis_Double_get(m: Map<String, Double>?): Double = m?.get("a") ?: 7.5
fun x_elvisOther_Double_get(m: Map<String, Double>?): Any = m?.get("a") ?: "none"
fun x_elvisRet_Double_get(m: Map<String, Double>?): Any { val r = m?.get("a") ?: return "ret"; return r }
fun x_elvisThrow_Double_get(m: Map<String, Double>?): Any = m?.get("a") ?: throw IllegalStateException()
fun x_any_Double_get(m: Map<String, Double>?): Any? = m?.get("a")
fun x_anyVal_Double_get(m: Map<String, Double>?): Any? { val r: Any? = m?.get("a"); return r }
fun x_generic_Double_get(m: Map<String, Double>?): Any? = libId(m?.get("a"))
fun x_genericT_Double_get(m: Map<String, Double>?): Double? = libId<Double>(m?.get("a"))
fun x_list_Double_get(m: Map<String, Double>?): Any? = listOf(m?.get("a"))
fun x_template_Double_get(m: Map<String, Double>?): String = "<${m?.get("a") == null}>"
fun x_smart_Double_get(m: Map<String, Double>?): Any? { val r = m?.get("a"); if (r != null) { val s: Double = r; return s }; return "none" }
fun x_chainLet_Double_get(m: Map<String, Double>?): Any? = m?.get("a")?.let { libId(it) }
fun x_chainLet2_Double_get(m: Map<String, Double>?): Double? = m?.get("a")?.let { x -> m?.get("a")?.let { x } }
fun x_eq_Double_get(m: Map<String, Double>?): Boolean = m?.get("a") == 1.25e100
fun x_bang_Double_get(m: Map<String, Double>?): Double = m?.get("a")!!
fun x_ifv_Double_get(m: Map<String, Double>?): Double? = if (m === null) null else m?.get("a")
fun x_whenv_Double_get(m: Map<String, Double>?): Any? = when (val r = m?.get("a")) { null -> "none"; 1.25e100 -> r; else -> "other" }
fun x_tryv_Double_get(m: Map<String, Double>?): Double? = try { m?.get("a") } finally { }
fun x_lam_Double_get(m: Map<String, Double>?): Any? { val f = { m?.get("a") }; return f() }
fun x_vararg_Double_get(m: Map<String, Double>?): Any? = listOf<Double?>(7.5, m?.get("a"))
fun x_takeIf_Double_get(m: Map<String, Double>?): Double? = m?.get("a")?.takeIf { it == 1.25e100 }
fun x_box_Double_get(m: Map<String, Double>?): Any? = Box(m?.get("a")).item
fun x_asQ_Double_get(m: Map<String, Double>?): Any? = (m?.get("a") as Any?) as? Double
fun x_arith_Double_get(m: Map<String, Double>?): Any? { val r = m?.get("a") ?: 7.5; return r*2 }
fun x_arithSmart_Double_get(m: Map<String, Double>?): Any? { val r = m?.get("a"); return if (r != null) r*2 else null }
val p_Double_idx: List<Double>? = listOf(1.25e100)
var q_Double_idx: List<Double>? = listOf(1.25e100)
fun c_Double_idx(o: Boolean): List<Double>? = if (o) listOf(1.25e100) else null
fun rPar_Double_idx(m: List<Double>?): Double? = m?.getOrNull(0)
fun rVal_Double_idx(): Double? { val m: List<Double>? = c_Double_idx(true); return m?.getOrNull(0) }
fun rVar_Double_idx(): Double? { var m: List<Double>? = null; m = c_Double_idx(true); return m?.getOrNull(0) }
fun rProp_Double_idx(): Double? = p_Double_idx?.getOrNull(0)
fun rCall_Double_idx(o: Boolean): Double? = c_Double_idx(o)?.getOrNull(0)
fun iPar_Double_idx(m: List<Double>?): Double? = run { m?.getOrNull(0) }
fun iProp_Double_idx(): Double? = run { p_Double_idx?.getOrNull(0) }
fun iCall_Double_idx(o: Boolean): Double? = libRun { c_Double_idx(o)?.getOrNull(0) }
val p_Double_first: List<Double>? = listOf(1.25e100)
var q_Double_first: List<Double>? = listOf(1.25e100)
fun c_Double_first(o: Boolean): List<Double>? = if (o) listOf(1.25e100) else null
fun rPar_Double_first(m: List<Double>?): Double? = m?.firstOrNull()
fun rVal_Double_first(): Double? { val m: List<Double>? = c_Double_first(true); return m?.firstOrNull() }
fun rVar_Double_first(): Double? { var m: List<Double>? = null; m = c_Double_first(true); return m?.firstOrNull() }
fun rProp_Double_first(): Double? = p_Double_first?.firstOrNull()
fun rCall_Double_first(o: Boolean): Double? = c_Double_first(o)?.firstOrNull()
fun iPar_Double_first(m: List<Double>?): Double? = run { m?.firstOrNull() }
fun iProp_Double_first(): Double? = run { p_Double_first?.firstOrNull() }
fun iCall_Double_first(o: Boolean): Double? = libRun { c_Double_first(o)?.firstOrNull() }
val p_Double_item: Box<Double>? = Box<Double>(1.25e100)
var q_Double_item: Box<Double>? = Box<Double>(1.25e100)
fun c_Double_item(o: Boolean): Box<Double>? = if (o) Box<Double>(1.25e100) else null
fun rPar_Double_item(m: Box<Double>?): Double? = m?.item
fun rVal_Double_item(): Double? { val m: Box<Double>? = c_Double_item(true); return m?.item }
fun rVar_Double_item(): Double? { var m: Box<Double>? = null; m = c_Double_item(true); return m?.item }
fun rProp_Double_item(): Double? = p_Double_item?.item
fun rCall_Double_item(o: Boolean): Double? = c_Double_item(o)?.item
fun iPar_Double_item(m: Box<Double>?): Double? = run { m?.item }
fun iProp_Double_item(): Double? = run { p_Double_item?.item }
fun iCall_Double_item(o: Boolean): Double? = libRun { c_Double_item(o)?.item }
fun x_typedVal_Double_item(m: Box<Double>?): Double? { val r: Double? = m?.item; return r }
fun x_val_Double_item(m: Box<Double>?): Double? { val r = m?.item; return r }
fun x_var_Double_item(m: Box<Double>?): Double? { var r: Double? = null; r = m?.item; return r }
fun x_elvis_Double_item(m: Box<Double>?): Double = m?.item ?: 7.5
fun x_elvisOther_Double_item(m: Box<Double>?): Any = m?.item ?: "none"
fun x_elvisRet_Double_item(m: Box<Double>?): Any { val r = m?.item ?: return "ret"; return r }
fun x_elvisThrow_Double_item(m: Box<Double>?): Any = m?.item ?: throw IllegalStateException()
fun x_any_Double_item(m: Box<Double>?): Any? = m?.item
fun x_anyVal_Double_item(m: Box<Double>?): Any? { val r: Any? = m?.item; return r }
fun x_generic_Double_item(m: Box<Double>?): Any? = libId(m?.item)
fun x_genericT_Double_item(m: Box<Double>?): Double? = libId<Double>(m?.item)
fun x_list_Double_item(m: Box<Double>?): Any? = listOf(m?.item)
fun x_template_Double_item(m: Box<Double>?): String = "<${m?.item == null}>"
fun x_smart_Double_item(m: Box<Double>?): Any? { val r = m?.item; if (r != null) { val s: Double = r; return s }; return "none" }
fun x_chainLet_Double_item(m: Box<Double>?): Any? = m?.item?.let { libId(it) }
fun x_chainLet2_Double_item(m: Box<Double>?): Double? = m?.item?.let { x -> m?.item?.let { x } }
fun x_eq_Double_item(m: Box<Double>?): Boolean = m?.item == 1.25e100
fun x_bang_Double_item(m: Box<Double>?): Double = m?.item!!
fun x_ifv_Double_item(m: Box<Double>?): Double? = if (m === null) null else m?.item
fun x_whenv_Double_item(m: Box<Double>?): Any? = when (val r = m?.item) { null -> "none"; 1.25e100 -> r; else -> "other" }
fun x_tryv_Double_item(m: Box<Double>?): Double? = try { m?.item } finally { }
fun x_lam_Double_item(m: Box<Double>?): Any? { val f = { m?.item }; return f() }
fun x_vararg_Double_item(m: Box<Double>?): Any? = listOf<Double?>(7.5, m?.item)
fun x_takeIf_Double_item(m: Box<Double>?): Double? = m?.item?.takeIf { it == 1.25e100 }
fun x_box_Double_item(m: Box<Double>?): Any? = Box(m?.item).item
fun x_asQ_Double_item(m: Box<Double>?): Any? = (m?.item as Any?) as? Double
fun x_arith_Double_item(m: Box<Double>?): Any? { val r = m?.item ?: 7.5; return r*2 }
fun x_arithSmart_Double_item(m: Box<Double>?): Any? { val r = m?.item; return if (r != null) r*2 else null }
val p_Double_slot: Box<Double>? = Box<Double>(1.25e100)
var q_Double_slot: Box<Double>? = Box<Double>(1.25e100)
fun c_Double_slot(o: Boolean): Box<Double>? = if (o) Box<Double>(1.25e100) else null
fun rPar_Double_slot(m: Box<Double>?): Double? = m?.slot
fun rVal_Double_slot(): Double? { val m: Box<Double>? = c_Double_slot(true); return m?.slot }
fun rVar_Double_slot(): Double? { var m: Box<Double>? = null; m = c_Double_slot(true); return m?.slot }
fun rProp_Double_slot(): Double? = p_Double_slot?.slot
fun rCall_Double_slot(o: Boolean): Double? = c_Double_slot(o)?.slot
fun iPar_Double_slot(m: Box<Double>?): Double? = run { m?.slot }
fun iProp_Double_slot(): Double? = run { p_Double_slot?.slot }
fun iCall_Double_slot(o: Boolean): Double? = libRun { c_Double_slot(o)?.slot }
val p_Double_fn: Box<Double>? = Box<Double>(1.25e100)
var q_Double_fn: Box<Double>? = Box<Double>(1.25e100)
fun c_Double_fn(o: Boolean): Box<Double>? = if (o) Box<Double>(1.25e100) else null
fun rPar_Double_fn(m: Box<Double>?): Double? = m?.get()
fun rVal_Double_fn(): Double? { val m: Box<Double>? = c_Double_fn(true); return m?.get() }
fun rVar_Double_fn(): Double? { var m: Box<Double>? = null; m = c_Double_fn(true); return m?.get() }
fun rProp_Double_fn(): Double? = p_Double_fn?.get()
fun rCall_Double_fn(o: Boolean): Double? = c_Double_fn(o)?.get()
fun iPar_Double_fn(m: Box<Double>?): Double? = run { m?.get() }
fun iProp_Double_fn(): Double? = run { p_Double_fn?.get() }
fun iCall_Double_fn(o: Boolean): Double? = libRun { c_Double_fn(o)?.get() }
val p_Double_put: MutableMap<String, Double>? = mutableMapOf("a" to 1.25e100)
var q_Double_put: MutableMap<String, Double>? = mutableMapOf("a" to 1.25e100)
fun c_Double_put(o: Boolean): MutableMap<String, Double>? = if (o) mutableMapOf("a" to 1.25e100) else null
fun rPar_Double_put(m: MutableMap<String, Double>?): Double? = m?.put("a", 7.5)
fun rVal_Double_put(): Double? { val m: MutableMap<String, Double>? = c_Double_put(true); return m?.put("a", 7.5) }
fun rVar_Double_put(): Double? { var m: MutableMap<String, Double>? = null; m = c_Double_put(true); return m?.put("a", 7.5) }
fun rProp_Double_put(): Double? = p_Double_put?.put("a", 7.5)
fun rCall_Double_put(o: Boolean): Double? = c_Double_put(o)?.put("a", 7.5)
fun iPar_Double_put(m: MutableMap<String, Double>?): Double? = run { m?.put("a", 7.5) }
fun iProp_Double_put(): Double? = run { p_Double_put?.put("a", 7.5) }
fun iCall_Double_put(o: Boolean): Double? = libRun { c_Double_put(o)?.put("a", 7.5) }
fun <R> Double_ext(x: R): R? = x
fun Double.e_Double(): Double? = libId(this)
fun vr_Double(a: Double?): Double? = a?.e_Double()
fun vl_Double(a: Double?): Double? = a?.let { libId(it) }
fun vh_Double(a: Double?): Int? = a?.let { 1 }
fun lg_Double(m: Map<String, Double>?): Double? = libGet(m, "a")
fun lo_Double(a: Double?): Double = a.libOr { 7.5 }
fun el_Double_same(a: Double?): Any? = a ?: 7.5
fun el_Double_txt(a: Double?): Any? = a ?: "none"
fun el_Double_lng(a: Double?): Any? = a ?: 4294967296L
fun el_Double_dbl(a: Double?): Any? = a ?: 1.5
fun el_Double_int(a: Double?): Any? = a ?: 7
fun el_Double_bool(a: Double?): Any? = a ?: true
fun el_Double_null(a: Double?): Any? = a ?: null
fun el_Double_list(a: Double?): Any? = a ?: listOf(1)
fun el_Double_en(a: Double?): Any? = a ?: Level.A
fun en_Double(a: Double?, b: Double?): Double? = a ?: b
fun e3_Double(a: Double?, b: Double?): Double = a ?: b ?: 7.5
fun ega_Double(a: Double?, m: Map<String, Double>): Double? = a ?: m["a"]
fun esm_Double(a: Double?, b: Double?): Double { if (b != null) return a ?: b; return 7.5 }
fun esa_Double(a: Any?, b: Double?): Any? = if (a is Double?) a ?: b else 1
fun er_Double(a: Double?): Any? { val x = a ?: return "r"; return x }
fun et_Double(a: Double?): Double = a ?: throw IllegalStateException()
fun ei_Double(a: Double?, b: Double?): Any? = libId(run { a ?: b })
fun ev_Double(a: Double?): Double? = a ?: run { null }
fun ek_Double(a: Double?): Double? = a ?: 7.5.takeIf { it == 1.25e100 }
fun eb_Double(a: Double?): Double = a!!
fun ebg_Double(m: Map<String, Double>): Double = m["a"]!!
fun ebi_Double(m: Map<String, Double>): Any? = run { m["a"]!! }
fun ec_Double(a: Any?): Double? = a as? Double
fun ece_Double(a: Any?): Any = a as? Double ?: "none"
fun ji_Double(c: Boolean, m: Map<String, Double>): Double? = if (c) m["a"] else null
fun jj_Double(c: Boolean, a: Double?): Any? = if (c) a else "none"
fun jw_Double(c: Int, m: Map<String, Double>, a: Double?): Any? = run { when (c) { 0 -> m["a"]; 1 -> a; 2 -> 7.5; 3 -> null; else -> "t" } }
fun jt_Double(m: Map<String, Double>): Double? = try { m["a"] } catch (e: Exception) { null }
class G_Double(val b: Box<Double>?, var n: Double?) { fun a(): Double? = b?.item; fun s(): Double? = n ?: b?.item; fun d() = b?.orElse(7.5) }
val p_UShort_get: Map<String, UShort>? = mapOf("a" to 60000.toUShort())
var q_UShort_get: Map<String, UShort>? = mapOf("a" to 60000.toUShort())
fun c_UShort_get(o: Boolean): Map<String, UShort>? = if (o) mapOf("a" to 60000.toUShort()) else null
fun rPar_UShort_get(m: Map<String, UShort>?): UShort? = m?.get("a")
fun rVal_UShort_get(): UShort? { val m: Map<String, UShort>? = c_UShort_get(true); return m?.get("a") }
fun rVar_UShort_get(): UShort? { var m: Map<String, UShort>? = null; m = c_UShort_get(true); return m?.get("a") }
fun rProp_UShort_get(): UShort? = p_UShort_get?.get("a")
fun rCall_UShort_get(o: Boolean): UShort? = c_UShort_get(o)?.get("a")
fun iPar_UShort_get(m: Map<String, UShort>?): UShort? = run { m?.get("a") }
fun iProp_UShort_get(): UShort? = run { p_UShort_get?.get("a") }
fun iCall_UShort_get(o: Boolean): UShort? = libRun { c_UShort_get(o)?.get("a") }
fun x_typedVal_UShort_get(m: Map<String, UShort>?): UShort? { val r: UShort? = m?.get("a"); return r }
fun x_val_UShort_get(m: Map<String, UShort>?): UShort? { val r = m?.get("a"); return r }
fun x_var_UShort_get(m: Map<String, UShort>?): UShort? { var r: UShort? = null; r = m?.get("a"); return r }
fun x_elvis_UShort_get(m: Map<String, UShort>?): UShort = m?.get("a") ?: 9.toUShort()
fun x_elvisOther_UShort_get(m: Map<String, UShort>?): Any = m?.get("a") ?: "none"
fun x_elvisRet_UShort_get(m: Map<String, UShort>?): Any { val r = m?.get("a") ?: return "ret"; return r }
fun x_elvisThrow_UShort_get(m: Map<String, UShort>?): Any = m?.get("a") ?: throw IllegalStateException()
fun x_any_UShort_get(m: Map<String, UShort>?): Any? = m?.get("a")
fun x_anyVal_UShort_get(m: Map<String, UShort>?): Any? { val r: Any? = m?.get("a"); return r }
fun x_generic_UShort_get(m: Map<String, UShort>?): Any? = libId(m?.get("a"))
fun x_genericT_UShort_get(m: Map<String, UShort>?): UShort? = libId<UShort>(m?.get("a"))
fun x_list_UShort_get(m: Map<String, UShort>?): Any? = listOf(m?.get("a"))
fun x_template_UShort_get(m: Map<String, UShort>?): String = "<${m?.get("a") == null}>"
fun x_smart_UShort_get(m: Map<String, UShort>?): Any? { val r = m?.get("a"); if (r != null) { val s: UShort = r; return s }; return "none" }
fun x_chainLet_UShort_get(m: Map<String, UShort>?): Any? = m?.get("a")?.let { libId(it) }
fun x_chainLet2_UShort_get(m: Map<String, UShort>?): UShort? = m?.get("a")?.let { x -> m?.get("a")?.let { x } }
fun x_eq_UShort_get(m: Map<String, UShort>?): Boolean = m?.get("a") == 60000.toUShort()
fun x_bang_UShort_get(m: Map<String, UShort>?): UShort = m?.get("a")!!
fun x_ifv_UShort_get(m: Map<String, UShort>?): UShort? = if (m === null) null else m?.get("a")
fun x_whenv_UShort_get(m: Map<String, UShort>?): Any? = when (val r = m?.get("a")) { null -> "none"; 60000.toUShort() -> r; else -> "other" }
fun x_tryv_UShort_get(m: Map<String, UShort>?): UShort? = try { m?.get("a") } finally { }
fun x_lam_UShort_get(m: Map<String, UShort>?): Any? { val f = { m?.get("a") }; return f() }
fun x_vararg_UShort_get(m: Map<String, UShort>?): Any? = listOf<UShort?>(9.toUShort(), m?.get("a"))
fun x_takeIf_UShort_get(m: Map<String, UShort>?): UShort? = m?.get("a")?.takeIf { it == 60000.toUShort() }
fun x_box_UShort_get(m: Map<String, UShort>?): Any? = Box(m?.get("a")).item
fun x_asQ_UShort_get(m: Map<String, UShort>?): Any? = (m?.get("a") as Any?) as? UShort
fun x_text_UShort_get(m: Map<String, UShort>?): String = "<${m?.get("a") ?: "none"}>"
fun x_arith_UShort_get(m: Map<String, UShort>?): Any? { val r = m?.get("a") ?: 9.toUShort(); return r+1u }
fun x_arithSmart_UShort_get(m: Map<String, UShort>?): Any? { val r = m?.get("a"); return if (r != null) r+1u else null }
val p_UShort_idx: List<UShort>? = listOf(60000.toUShort())
var q_UShort_idx: List<UShort>? = listOf(60000.toUShort())
fun c_UShort_idx(o: Boolean): List<UShort>? = if (o) listOf(60000.toUShort()) else null
fun rPar_UShort_idx(m: List<UShort>?): UShort? = m?.getOrNull(0)
fun rVal_UShort_idx(): UShort? { val m: List<UShort>? = c_UShort_idx(true); return m?.getOrNull(0) }
fun rVar_UShort_idx(): UShort? { var m: List<UShort>? = null; m = c_UShort_idx(true); return m?.getOrNull(0) }
fun rProp_UShort_idx(): UShort? = p_UShort_idx?.getOrNull(0)
fun rCall_UShort_idx(o: Boolean): UShort? = c_UShort_idx(o)?.getOrNull(0)
fun iPar_UShort_idx(m: List<UShort>?): UShort? = run { m?.getOrNull(0) }
fun iProp_UShort_idx(): UShort? = run { p_UShort_idx?.getOrNull(0) }
fun iCall_UShort_idx(o: Boolean): UShort? = libRun { c_UShort_idx(o)?.getOrNull(0) }
val p_UShort_first: List<UShort>? = listOf(60000.toUShort())
var q_UShort_first: List<UShort>? = listOf(60000.toUShort())
fun c_UShort_first(o: Boolean): List<UShort>? = if (o) listOf(60000.toUShort()) else null
fun rPar_UShort_first(m: List<UShort>?): UShort? = m?.firstOrNull()
fun rVal_UShort_first(): UShort? { val m: List<UShort>? = c_UShort_first(true); return m?.firstOrNull() }
fun rVar_UShort_first(): UShort? { var m: List<UShort>? = null; m = c_UShort_first(true); return m?.firstOrNull() }
fun rProp_UShort_first(): UShort? = p_UShort_first?.firstOrNull()
fun rCall_UShort_first(o: Boolean): UShort? = c_UShort_first(o)?.firstOrNull()
fun iPar_UShort_first(m: List<UShort>?): UShort? = run { m?.firstOrNull() }
fun iProp_UShort_first(): UShort? = run { p_UShort_first?.firstOrNull() }
fun iCall_UShort_first(o: Boolean): UShort? = libRun { c_UShort_first(o)?.firstOrNull() }
val p_UShort_item: Box<UShort>? = Box<UShort>(60000.toUShort())
var q_UShort_item: Box<UShort>? = Box<UShort>(60000.toUShort())
fun c_UShort_item(o: Boolean): Box<UShort>? = if (o) Box<UShort>(60000.toUShort()) else null
fun rPar_UShort_item(m: Box<UShort>?): UShort? = m?.item
fun rVal_UShort_item(): UShort? { val m: Box<UShort>? = c_UShort_item(true); return m?.item }
fun rVar_UShort_item(): UShort? { var m: Box<UShort>? = null; m = c_UShort_item(true); return m?.item }
fun rProp_UShort_item(): UShort? = p_UShort_item?.item
fun rCall_UShort_item(o: Boolean): UShort? = c_UShort_item(o)?.item
fun iPar_UShort_item(m: Box<UShort>?): UShort? = run { m?.item }
fun iProp_UShort_item(): UShort? = run { p_UShort_item?.item }
fun iCall_UShort_item(o: Boolean): UShort? = libRun { c_UShort_item(o)?.item }
fun x_typedVal_UShort_item(m: Box<UShort>?): UShort? { val r: UShort? = m?.item; return r }
fun x_val_UShort_item(m: Box<UShort>?): UShort? { val r = m?.item; return r }
fun x_var_UShort_item(m: Box<UShort>?): UShort? { var r: UShort? = null; r = m?.item; return r }
fun x_elvis_UShort_item(m: Box<UShort>?): UShort = m?.item ?: 9.toUShort()
fun x_elvisOther_UShort_item(m: Box<UShort>?): Any = m?.item ?: "none"
fun x_elvisRet_UShort_item(m: Box<UShort>?): Any { val r = m?.item ?: return "ret"; return r }
fun x_elvisThrow_UShort_item(m: Box<UShort>?): Any = m?.item ?: throw IllegalStateException()
fun x_any_UShort_item(m: Box<UShort>?): Any? = m?.item
fun x_anyVal_UShort_item(m: Box<UShort>?): Any? { val r: Any? = m?.item; return r }
fun x_generic_UShort_item(m: Box<UShort>?): Any? = libId(m?.item)
fun x_genericT_UShort_item(m: Box<UShort>?): UShort? = libId<UShort>(m?.item)
fun x_list_UShort_item(m: Box<UShort>?): Any? = listOf(m?.item)
fun x_template_UShort_item(m: Box<UShort>?): String = "<${m?.item == null}>"
fun x_smart_UShort_item(m: Box<UShort>?): Any? { val r = m?.item; if (r != null) { val s: UShort = r; return s }; return "none" }
fun x_chainLet_UShort_item(m: Box<UShort>?): Any? = m?.item?.let { libId(it) }
fun x_chainLet2_UShort_item(m: Box<UShort>?): UShort? = m?.item?.let { x -> m?.item?.let { x } }
fun x_eq_UShort_item(m: Box<UShort>?): Boolean = m?.item == 60000.toUShort()
fun x_bang_UShort_item(m: Box<UShort>?): UShort = m?.item!!
fun x_ifv_UShort_item(m: Box<UShort>?): UShort? = if (m === null) null else m?.item
fun x_whenv_UShort_item(m: Box<UShort>?): Any? = when (val r = m?.item) { null -> "none"; 60000.toUShort() -> r; else -> "other" }
fun x_tryv_UShort_item(m: Box<UShort>?): UShort? = try { m?.item } finally { }
fun x_lam_UShort_item(m: Box<UShort>?): Any? { val f = { m?.item }; return f() }
fun x_vararg_UShort_item(m: Box<UShort>?): Any? = listOf<UShort?>(9.toUShort(), m?.item)
fun x_takeIf_UShort_item(m: Box<UShort>?): UShort? = m?.item?.takeIf { it == 60000.toUShort() }
fun x_box_UShort_item(m: Box<UShort>?): Any? = Box(m?.item).item
fun x_asQ_UShort_item(m: Box<UShort>?): Any? = (m?.item as Any?) as? UShort
fun x_text_UShort_item(m: Box<UShort>?): String = "<${m?.item ?: "none"}>"
fun x_arith_UShort_item(m: Box<UShort>?): Any? { val r = m?.item ?: 9.toUShort(); return r+1u }
fun x_arithSmart_UShort_item(m: Box<UShort>?): Any? { val r = m?.item; return if (r != null) r+1u else null }
val p_UShort_slot: Box<UShort>? = Box<UShort>(60000.toUShort())
var q_UShort_slot: Box<UShort>? = Box<UShort>(60000.toUShort())
fun c_UShort_slot(o: Boolean): Box<UShort>? = if (o) Box<UShort>(60000.toUShort()) else null
fun rPar_UShort_slot(m: Box<UShort>?): UShort? = m?.slot
fun rVal_UShort_slot(): UShort? { val m: Box<UShort>? = c_UShort_slot(true); return m?.slot }
fun rVar_UShort_slot(): UShort? { var m: Box<UShort>? = null; m = c_UShort_slot(true); return m?.slot }
fun rProp_UShort_slot(): UShort? = p_UShort_slot?.slot
fun rCall_UShort_slot(o: Boolean): UShort? = c_UShort_slot(o)?.slot
fun iPar_UShort_slot(m: Box<UShort>?): UShort? = run { m?.slot }
fun iProp_UShort_slot(): UShort? = run { p_UShort_slot?.slot }
fun iCall_UShort_slot(o: Boolean): UShort? = libRun { c_UShort_slot(o)?.slot }
val p_UShort_fn: Box<UShort>? = Box<UShort>(60000.toUShort())
var q_UShort_fn: Box<UShort>? = Box<UShort>(60000.toUShort())
fun c_UShort_fn(o: Boolean): Box<UShort>? = if (o) Box<UShort>(60000.toUShort()) else null
fun rPar_UShort_fn(m: Box<UShort>?): UShort? = m?.get()
fun rVal_UShort_fn(): UShort? { val m: Box<UShort>? = c_UShort_fn(true); return m?.get() }
fun rVar_UShort_fn(): UShort? { var m: Box<UShort>? = null; m = c_UShort_fn(true); return m?.get() }
fun rProp_UShort_fn(): UShort? = p_UShort_fn?.get()
fun rCall_UShort_fn(o: Boolean): UShort? = c_UShort_fn(o)?.get()
fun iPar_UShort_fn(m: Box<UShort>?): UShort? = run { m?.get() }
fun iProp_UShort_fn(): UShort? = run { p_UShort_fn?.get() }
fun iCall_UShort_fn(o: Boolean): UShort? = libRun { c_UShort_fn(o)?.get() }
val p_UShort_put: MutableMap<String, UShort>? = mutableMapOf("a" to 60000.toUShort())
var q_UShort_put: MutableMap<String, UShort>? = mutableMapOf("a" to 60000.toUShort())
fun c_UShort_put(o: Boolean): MutableMap<String, UShort>? = if (o) mutableMapOf("a" to 60000.toUShort()) else null
fun rPar_UShort_put(m: MutableMap<String, UShort>?): UShort? = m?.put("a", 9.toUShort())
fun rVal_UShort_put(): UShort? { val m: MutableMap<String, UShort>? = c_UShort_put(true); return m?.put("a", 9.toUShort()) }
fun rVar_UShort_put(): UShort? { var m: MutableMap<String, UShort>? = null; m = c_UShort_put(true); return m?.put("a", 9.toUShort()) }
fun rProp_UShort_put(): UShort? = p_UShort_put?.put("a", 9.toUShort())
fun rCall_UShort_put(o: Boolean): UShort? = c_UShort_put(o)?.put("a", 9.toUShort())
fun iPar_UShort_put(m: MutableMap<String, UShort>?): UShort? = run { m?.put("a", 9.toUShort()) }
fun iProp_UShort_put(): UShort? = run { p_UShort_put?.put("a", 9.toUShort()) }
fun iCall_UShort_put(o: Boolean): UShort? = libRun { c_UShort_put(o)?.put("a", 9.toUShort()) }
fun <R> UShort_ext(x: R): R? = x
fun UShort.e_UShort(): UShort? = libId(this)
fun vr_UShort(a: UShort?): UShort? = a?.e_UShort()
fun vl_UShort(a: UShort?): UShort? = a?.let { libId(it) }
fun vh_UShort(a: UShort?): Int? = a?.let { 1 }
fun lg_UShort(m: Map<String, UShort>?): UShort? = libGet(m, "a")
fun lo_UShort(a: UShort?): UShort = a.libOr { 9.toUShort() }
fun el_UShort_same(a: UShort?): Any? = a ?: 9.toUShort()
fun el_UShort_txt(a: UShort?): Any? = a ?: "none"
fun el_UShort_lng(a: UShort?): Any? = a ?: 4294967296L
fun el_UShort_dbl(a: UShort?): Any? = a ?: 1.5
fun el_UShort_int(a: UShort?): Any? = a ?: 7
fun el_UShort_bool(a: UShort?): Any? = a ?: true
fun el_UShort_null(a: UShort?): Any? = a ?: null
fun el_UShort_list(a: UShort?): Any? = a ?: listOf(1)
fun el_UShort_en(a: UShort?): Any? = a ?: Level.A
fun en_UShort(a: UShort?, b: UShort?): UShort? = a ?: b
fun e3_UShort(a: UShort?, b: UShort?): UShort = a ?: b ?: 9.toUShort()
fun ega_UShort(a: UShort?, m: Map<String, UShort>): UShort? = a ?: m["a"]
fun esm_UShort(a: UShort?, b: UShort?): UShort { if (b != null) return a ?: b; return 9.toUShort() }
fun esa_UShort(a: Any?, b: UShort?): Any? = if (a is UShort?) a ?: b else 1
fun er_UShort(a: UShort?): Any? { val x = a ?: return "r"; return x }
fun et_UShort(a: UShort?): UShort = a ?: throw IllegalStateException()
fun ei_UShort(a: UShort?, b: UShort?): Any? = libId(run { a ?: b })
fun ev_UShort(a: UShort?): UShort? = a ?: run { null }
fun ek_UShort(a: UShort?): UShort? = a ?: 9.toUShort().takeIf { it == 60000.toUShort() }
fun eb_UShort(a: UShort?): UShort = a!!
fun ebg_UShort(m: Map<String, UShort>): UShort = m["a"]!!
fun ebi_UShort(m: Map<String, UShort>): Any? = run { m["a"]!! }
fun ec_UShort(a: Any?): UShort? = a as? UShort
fun ece_UShort(a: Any?): Any = a as? UShort ?: "none"
fun ji_UShort(c: Boolean, m: Map<String, UShort>): UShort? = if (c) m["a"] else null
fun jj_UShort(c: Boolean, a: UShort?): Any? = if (c) a else "none"
fun jw_UShort(c: Int, m: Map<String, UShort>, a: UShort?): Any? = run { when (c) { 0 -> m["a"]; 1 -> a; 2 -> 9.toUShort(); 3 -> null; else -> "t" } }
fun jt_UShort(m: Map<String, UShort>): UShort? = try { m["a"] } catch (e: Exception) { null }
class G_UShort(val b: Box<UShort>?, var n: UShort?) { fun a(): UShort? = b?.item; fun s(): UShort? = n ?: b?.item; fun d() = b?.orElse(9.toUShort()) }
val p_VLong_get: Map<String, VLong>? = mapOf("a" to VLong(4294967301L))
var q_VLong_get: Map<String, VLong>? = mapOf("a" to VLong(4294967301L))
fun c_VLong_get(o: Boolean): Map<String, VLong>? = if (o) mapOf("a" to VLong(4294967301L)) else null
fun rPar_VLong_get(m: Map<String, VLong>?): VLong? = m?.get("a")
fun rVal_VLong_get(): VLong? { val m: Map<String, VLong>? = c_VLong_get(true); return m?.get("a") }
fun rVar_VLong_get(): VLong? { var m: Map<String, VLong>? = null; m = c_VLong_get(true); return m?.get("a") }
fun rProp_VLong_get(): VLong? = p_VLong_get?.get("a")
fun rCall_VLong_get(o: Boolean): VLong? = c_VLong_get(o)?.get("a")
fun iPar_VLong_get(m: Map<String, VLong>?): VLong? = run { m?.get("a") }
fun iProp_VLong_get(): VLong? = run { p_VLong_get?.get("a") }
fun iCall_VLong_get(o: Boolean): VLong? = libRun { c_VLong_get(o)?.get("a") }
fun x_typedVal_VLong_get(m: Map<String, VLong>?): VLong? { val r: VLong? = m?.get("a"); return r }
fun x_val_VLong_get(m: Map<String, VLong>?): VLong? { val r = m?.get("a"); return r }
fun x_var_VLong_get(m: Map<String, VLong>?): VLong? { var r: VLong? = null; r = m?.get("a"); return r }
fun x_elvis_VLong_get(m: Map<String, VLong>?): VLong = m?.get("a") ?: VLong(9L)
fun x_elvisOther_VLong_get(m: Map<String, VLong>?): Any = m?.get("a") ?: "none"
fun x_elvisRet_VLong_get(m: Map<String, VLong>?): Any { val r = m?.get("a") ?: return "ret"; return r }
fun x_elvisThrow_VLong_get(m: Map<String, VLong>?): Any = m?.get("a") ?: throw IllegalStateException()
fun x_any_VLong_get(m: Map<String, VLong>?): Any? = m?.get("a")
fun x_anyVal_VLong_get(m: Map<String, VLong>?): Any? { val r: Any? = m?.get("a"); return r }
fun x_generic_VLong_get(m: Map<String, VLong>?): Any? = libId(m?.get("a"))
fun x_genericT_VLong_get(m: Map<String, VLong>?): VLong? = libId<VLong>(m?.get("a"))
fun x_list_VLong_get(m: Map<String, VLong>?): Any? = listOf(m?.get("a"))
fun x_template_VLong_get(m: Map<String, VLong>?): String = "<${m?.get("a") == null}>"
fun x_smart_VLong_get(m: Map<String, VLong>?): Any? { val r = m?.get("a"); if (r != null) { val s: VLong = r; return s }; return "none" }
fun x_chainLet_VLong_get(m: Map<String, VLong>?): Any? = m?.get("a")?.let { libId(it) }
fun x_chainLet2_VLong_get(m: Map<String, VLong>?): VLong? = m?.get("a")?.let { x -> m?.get("a")?.let { x } }
fun x_eq_VLong_get(m: Map<String, VLong>?): Boolean = m?.get("a") == VLong(4294967301L)
fun x_bang_VLong_get(m: Map<String, VLong>?): VLong = m?.get("a")!!
fun x_ifv_VLong_get(m: Map<String, VLong>?): VLong? = if (m === null) null else m?.get("a")
fun x_whenv_VLong_get(m: Map<String, VLong>?): Any? = when (val r = m?.get("a")) { null -> "none"; VLong(4294967301L) -> r; else -> "other" }
fun x_tryv_VLong_get(m: Map<String, VLong>?): VLong? = try { m?.get("a") } finally { }
fun x_lam_VLong_get(m: Map<String, VLong>?): Any? { val f = { m?.get("a") }; return f() }
fun x_vararg_VLong_get(m: Map<String, VLong>?): Any? = listOf<VLong?>(VLong(9L), m?.get("a"))
fun x_takeIf_VLong_get(m: Map<String, VLong>?): VLong? = m?.get("a")?.takeIf { it == VLong(4294967301L) }
fun x_box_VLong_get(m: Map<String, VLong>?): Any? = Box(m?.get("a")).item
fun x_asQ_VLong_get(m: Map<String, VLong>?): Any? = (m?.get("a") as Any?) as? VLong
val p_VLong_idx: List<VLong>? = listOf(VLong(4294967301L))
var q_VLong_idx: List<VLong>? = listOf(VLong(4294967301L))
fun c_VLong_idx(o: Boolean): List<VLong>? = if (o) listOf(VLong(4294967301L)) else null
fun rPar_VLong_idx(m: List<VLong>?): VLong? = m?.getOrNull(0)
fun rVal_VLong_idx(): VLong? { val m: List<VLong>? = c_VLong_idx(true); return m?.getOrNull(0) }
fun rVar_VLong_idx(): VLong? { var m: List<VLong>? = null; m = c_VLong_idx(true); return m?.getOrNull(0) }
fun rProp_VLong_idx(): VLong? = p_VLong_idx?.getOrNull(0)
fun rCall_VLong_idx(o: Boolean): VLong? = c_VLong_idx(o)?.getOrNull(0)
fun iPar_VLong_idx(m: List<VLong>?): VLong? = run { m?.getOrNull(0) }
fun iProp_VLong_idx(): VLong? = run { p_VLong_idx?.getOrNull(0) }
fun iCall_VLong_idx(o: Boolean): VLong? = libRun { c_VLong_idx(o)?.getOrNull(0) }
val p_VLong_first: List<VLong>? = listOf(VLong(4294967301L))
var q_VLong_first: List<VLong>? = listOf(VLong(4294967301L))
fun c_VLong_first(o: Boolean): List<VLong>? = if (o) listOf(VLong(4294967301L)) else null
fun rPar_VLong_first(m: List<VLong>?): VLong? = m?.firstOrNull()
fun rVal_VLong_first(): VLong? { val m: List<VLong>? = c_VLong_first(true); return m?.firstOrNull() }
fun rVar_VLong_first(): VLong? { var m: List<VLong>? = null; m = c_VLong_first(true); return m?.firstOrNull() }
fun rProp_VLong_first(): VLong? = p_VLong_first?.firstOrNull()
fun rCall_VLong_first(o: Boolean): VLong? = c_VLong_first(o)?.firstOrNull()
fun iPar_VLong_first(m: List<VLong>?): VLong? = run { m?.firstOrNull() }
fun iProp_VLong_first(): VLong? = run { p_VLong_first?.firstOrNull() }
fun iCall_VLong_first(o: Boolean): VLong? = libRun { c_VLong_first(o)?.firstOrNull() }
val p_VLong_item: Box<VLong>? = Box<VLong>(VLong(4294967301L))
var q_VLong_item: Box<VLong>? = Box<VLong>(VLong(4294967301L))
fun c_VLong_item(o: Boolean): Box<VLong>? = if (o) Box<VLong>(VLong(4294967301L)) else null
fun rPar_VLong_item(m: Box<VLong>?): VLong? = m?.item
fun rVal_VLong_item(): VLong? { val m: Box<VLong>? = c_VLong_item(true); return m?.item }
fun rVar_VLong_item(): VLong? { var m: Box<VLong>? = null; m = c_VLong_item(true); return m?.item }
fun rProp_VLong_item(): VLong? = p_VLong_item?.item
fun rCall_VLong_item(o: Boolean): VLong? = c_VLong_item(o)?.item
fun iPar_VLong_item(m: Box<VLong>?): VLong? = run { m?.item }
fun iProp_VLong_item(): VLong? = run { p_VLong_item?.item }
fun iCall_VLong_item(o: Boolean): VLong? = libRun { c_VLong_item(o)?.item }
fun x_typedVal_VLong_item(m: Box<VLong>?): VLong? { val r: VLong? = m?.item; return r }
fun x_val_VLong_item(m: Box<VLong>?): VLong? { val r = m?.item; return r }
fun x_var_VLong_item(m: Box<VLong>?): VLong? { var r: VLong? = null; r = m?.item; return r }
fun x_elvis_VLong_item(m: Box<VLong>?): VLong = m?.item ?: VLong(9L)
fun x_elvisOther_VLong_item(m: Box<VLong>?): Any = m?.item ?: "none"
fun x_elvisRet_VLong_item(m: Box<VLong>?): Any { val r = m?.item ?: return "ret"; return r }
fun x_elvisThrow_VLong_item(m: Box<VLong>?): Any = m?.item ?: throw IllegalStateException()
fun x_any_VLong_item(m: Box<VLong>?): Any? = m?.item
fun x_anyVal_VLong_item(m: Box<VLong>?): Any? { val r: Any? = m?.item; return r }
fun x_generic_VLong_item(m: Box<VLong>?): Any? = libId(m?.item)
fun x_genericT_VLong_item(m: Box<VLong>?): VLong? = libId<VLong>(m?.item)
fun x_list_VLong_item(m: Box<VLong>?): Any? = listOf(m?.item)
fun x_template_VLong_item(m: Box<VLong>?): String = "<${m?.item == null}>"
fun x_smart_VLong_item(m: Box<VLong>?): Any? { val r = m?.item; if (r != null) { val s: VLong = r; return s }; return "none" }
fun x_chainLet_VLong_item(m: Box<VLong>?): Any? = m?.item?.let { libId(it) }
fun x_chainLet2_VLong_item(m: Box<VLong>?): VLong? = m?.item?.let { x -> m?.item?.let { x } }
fun x_eq_VLong_item(m: Box<VLong>?): Boolean = m?.item == VLong(4294967301L)
fun x_bang_VLong_item(m: Box<VLong>?): VLong = m?.item!!
fun x_ifv_VLong_item(m: Box<VLong>?): VLong? = if (m === null) null else m?.item
fun x_whenv_VLong_item(m: Box<VLong>?): Any? = when (val r = m?.item) { null -> "none"; VLong(4294967301L) -> r; else -> "other" }
fun x_tryv_VLong_item(m: Box<VLong>?): VLong? = try { m?.item } finally { }
fun x_lam_VLong_item(m: Box<VLong>?): Any? { val f = { m?.item }; return f() }
fun x_vararg_VLong_item(m: Box<VLong>?): Any? = listOf<VLong?>(VLong(9L), m?.item)
fun x_takeIf_VLong_item(m: Box<VLong>?): VLong? = m?.item?.takeIf { it == VLong(4294967301L) }
fun x_box_VLong_item(m: Box<VLong>?): Any? = Box(m?.item).item
fun x_asQ_VLong_item(m: Box<VLong>?): Any? = (m?.item as Any?) as? VLong
val p_VLong_slot: Box<VLong>? = Box<VLong>(VLong(4294967301L))
var q_VLong_slot: Box<VLong>? = Box<VLong>(VLong(4294967301L))
fun c_VLong_slot(o: Boolean): Box<VLong>? = if (o) Box<VLong>(VLong(4294967301L)) else null
fun rPar_VLong_slot(m: Box<VLong>?): VLong? = m?.slot
fun rVal_VLong_slot(): VLong? { val m: Box<VLong>? = c_VLong_slot(true); return m?.slot }
fun rVar_VLong_slot(): VLong? { var m: Box<VLong>? = null; m = c_VLong_slot(true); return m?.slot }
fun rProp_VLong_slot(): VLong? = p_VLong_slot?.slot
fun rCall_VLong_slot(o: Boolean): VLong? = c_VLong_slot(o)?.slot
fun iPar_VLong_slot(m: Box<VLong>?): VLong? = run { m?.slot }
fun iProp_VLong_slot(): VLong? = run { p_VLong_slot?.slot }
fun iCall_VLong_slot(o: Boolean): VLong? = libRun { c_VLong_slot(o)?.slot }
val p_VLong_fn: Box<VLong>? = Box<VLong>(VLong(4294967301L))
var q_VLong_fn: Box<VLong>? = Box<VLong>(VLong(4294967301L))
fun c_VLong_fn(o: Boolean): Box<VLong>? = if (o) Box<VLong>(VLong(4294967301L)) else null
fun rPar_VLong_fn(m: Box<VLong>?): VLong? = m?.get()
fun rVal_VLong_fn(): VLong? { val m: Box<VLong>? = c_VLong_fn(true); return m?.get() }
fun rVar_VLong_fn(): VLong? { var m: Box<VLong>? = null; m = c_VLong_fn(true); return m?.get() }
fun rProp_VLong_fn(): VLong? = p_VLong_fn?.get()
fun rCall_VLong_fn(o: Boolean): VLong? = c_VLong_fn(o)?.get()
fun iPar_VLong_fn(m: Box<VLong>?): VLong? = run { m?.get() }
fun iProp_VLong_fn(): VLong? = run { p_VLong_fn?.get() }
fun iCall_VLong_fn(o: Boolean): VLong? = libRun { c_VLong_fn(o)?.get() }
val p_VLong_put: MutableMap<String, VLong>? = mutableMapOf("a" to VLong(4294967301L))
var q_VLong_put: MutableMap<String, VLong>? = mutableMapOf("a" to VLong(4294967301L))
fun c_VLong_put(o: Boolean): MutableMap<String, VLong>? = if (o) mutableMapOf("a" to VLong(4294967301L)) else null
fun rPar_VLong_put(m: MutableMap<String, VLong>?): VLong? = m?.put("a", VLong(9L))
fun rVal_VLong_put(): VLong? { val m: MutableMap<String, VLong>? = c_VLong_put(true); return m?.put("a", VLong(9L)) }
fun rVar_VLong_put(): VLong? { var m: MutableMap<String, VLong>? = null; m = c_VLong_put(true); return m?.put("a", VLong(9L)) }
fun rProp_VLong_put(): VLong? = p_VLong_put?.put("a", VLong(9L))
fun rCall_VLong_put(o: Boolean): VLong? = c_VLong_put(o)?.put("a", VLong(9L))
fun iPar_VLong_put(m: MutableMap<String, VLong>?): VLong? = run { m?.put("a", VLong(9L)) }
fun iProp_VLong_put(): VLong? = run { p_VLong_put?.put("a", VLong(9L)) }
fun iCall_VLong_put(o: Boolean): VLong? = libRun { c_VLong_put(o)?.put("a", VLong(9L)) }
fun <R> VLong_ext(x: R): R? = x
fun VLong.e_VLong(): VLong? = libId(this)
fun vr_VLong(a: VLong?): VLong? = a?.e_VLong()
fun vl_VLong(a: VLong?): VLong? = a?.let { libId(it) }
fun vh_VLong(a: VLong?): Int? = a?.let { 1 }
fun lg_VLong(m: Map<String, VLong>?): VLong? = libGet(m, "a")
fun lo_VLong(a: VLong?): VLong = a.libOr { VLong(9L) }
fun el_VLong_same(a: VLong?): Any? = a ?: VLong(9L)
fun el_VLong_txt(a: VLong?): Any? = a ?: "none"
fun el_VLong_lng(a: VLong?): Any? = a ?: 4294967296L
fun el_VLong_dbl(a: VLong?): Any? = a ?: 1.5
fun el_VLong_int(a: VLong?): Any? = a ?: 7
fun el_VLong_bool(a: VLong?): Any? = a ?: true
fun el_VLong_null(a: VLong?): Any? = a ?: null
fun el_VLong_list(a: VLong?): Any? = a ?: listOf(1)
fun el_VLong_en(a: VLong?): Any? = a ?: Level.A
fun en_VLong(a: VLong?, b: VLong?): VLong? = a ?: b
fun e3_VLong(a: VLong?, b: VLong?): VLong = a ?: b ?: VLong(9L)
fun ega_VLong(a: VLong?, m: Map<String, VLong>): VLong? = a ?: m["a"]
fun esm_VLong(a: VLong?, b: VLong?): VLong { if (b != null) return a ?: b; return VLong(9L) }
fun esa_VLong(a: Any?, b: VLong?): Any? = if (a is VLong?) a ?: b else 1
fun er_VLong(a: VLong?): Any? { val x = a ?: return "r"; return x }
fun et_VLong(a: VLong?): VLong = a ?: throw IllegalStateException()
fun ei_VLong(a: VLong?, b: VLong?): Any? = libId(run { a ?: b })
fun ev_VLong(a: VLong?): VLong? = a ?: run { null }
fun ek_VLong(a: VLong?): VLong? = a ?: VLong(9L).takeIf { it == VLong(4294967301L) }
fun eb_VLong(a: VLong?): VLong = a!!
fun ebg_VLong(m: Map<String, VLong>): VLong = m["a"]!!
fun ebi_VLong(m: Map<String, VLong>): Any? = run { m["a"]!! }
fun ec_VLong(a: Any?): VLong? = a as? VLong
fun ece_VLong(a: Any?): Any = a as? VLong ?: "none"
fun ji_VLong(c: Boolean, m: Map<String, VLong>): VLong? = if (c) m["a"] else null
fun jj_VLong(c: Boolean, a: VLong?): Any? = if (c) a else "none"
fun jw_VLong(c: Int, m: Map<String, VLong>, a: VLong?): Any? = run { when (c) { 0 -> m["a"]; 1 -> a; 2 -> VLong(9L); 3 -> null; else -> "t" } }
fun jt_VLong(m: Map<String, VLong>): VLong? = try { m["a"] } catch (e: Exception) { null }
class G_VLong(val b: Box<VLong>?, var n: VLong?) { fun a(): VLong? = b?.item; fun s(): VLong? = n ?: b?.item; fun d() = b?.orElse(VLong(9L)) }
fun <T> gs(x: Box<T>?): T? = x?.item
fun <T> ge(x: T?, y: T?): T? = x ?: y
fun <T> gd(x: Box<T>?, d: T): T = x?.item ?: d
var evals = 0
fun once(x: Long?): Long? { evals++; return x }
fun counted(): String { evals = 0; val r = once(null) ?: once(3L) ?: once(4L); return "$r $evals" }
fun part0() {
    check("Short_get param") { rPar_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get param null") { rPar_Short_get(null) }
    check("Short_get val") { rVal_Short_get() }
    check("Short_get var") { rVar_Short_get() }
    check("Short_get prop") { rProp_Short_get() }
    check("Short_get call") { rCall_Short_get(true) }
    check("Short_get call null") { rCall_Short_get(false) }
    check("Short_get inlined param") { iPar_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get inlined prop") { iProp_Short_get() }
    check("Short_get inlined lib call") { iCall_Short_get(true) }
    check("Short_get inlined lib call null") { iCall_Short_get(false) }
    check("Short_get typedVal") { x_typedVal_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get typedVal null") { x_typedVal_Short_get(null) }
    check("Short_get val") { x_val_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get val null") { x_val_Short_get(null) }
    check("Short_get var") { x_var_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get var null") { x_var_Short_get(null) }
    check("Short_get elvis") { x_elvis_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get elvis null") { x_elvis_Short_get(null) }
    check("Short_get elvisOther") { x_elvisOther_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get elvisOther null") { x_elvisOther_Short_get(null) }
    check("Short_get elvisRet") { x_elvisRet_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get elvisRet null") { x_elvisRet_Short_get(null) }
    check("Short_get elvisThrow") { x_elvisThrow_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get elvisThrow null") { x_elvisThrow_Short_get(null) }
    check("Short_get any") { x_any_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get any null") { x_any_Short_get(null) }
    check("Short_get anyVal") { x_anyVal_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get anyVal null") { x_anyVal_Short_get(null) }
    check("Short_get generic") { x_generic_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get generic null") { x_generic_Short_get(null) }
    check("Short_get genericT") { x_genericT_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get genericT null") { x_genericT_Short_get(null) }
    check("Short_get list") { x_list_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get list null") { x_list_Short_get(null) }
    check("Short_get template") { x_template_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get template null") { x_template_Short_get(null) }
    check("Short_get smart") { x_smart_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get smart null") { x_smart_Short_get(null) }
    check("Short_get chainLet") { x_chainLet_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get chainLet null") { x_chainLet_Short_get(null) }
    check("Short_get chainLet2") { x_chainLet2_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get chainLet2 null") { x_chainLet2_Short_get(null) }
    check("Short_get eq") { x_eq_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get eq null") { x_eq_Short_get(null) }
    check("Short_get bang") { x_bang_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get bang null") { x_bang_Short_get(null) }
    check("Short_get ifv") { x_ifv_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get ifv null") { x_ifv_Short_get(null) }
    check("Short_get whenv") { x_whenv_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get whenv null") { x_whenv_Short_get(null) }
    check("Short_get tryv") { x_tryv_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get tryv null") { x_tryv_Short_get(null) }
    check("Short_get lam") { x_lam_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get lam null") { x_lam_Short_get(null) }
    check("Short_get vararg") { x_vararg_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get vararg null") { x_vararg_Short_get(null) }
    check("Short_get takeIf") { x_takeIf_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get takeIf null") { x_takeIf_Short_get(null) }
    check("Short_get box") { x_box_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get box null") { x_box_Short_get(null) }
    check("Short_get asQ") { x_asQ_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get asQ null") { x_asQ_Short_get(null) }
    check("Short_get text") { x_text_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get text null") { x_text_Short_get(null) }
    check("Short_get arith") { x_arith_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get arith null") { x_arith_Short_get(null) }
    check("Short_get arithSmart") { x_arithSmart_Short_get(mapOf("a" to 500.toShort())) }
    check("Short_get arithSmart null") { x_arithSmart_Short_get(null) }
    check("Short_idx param") { rPar_Short_idx(listOf(500.toShort())) }
    check("Short_idx param null") { rPar_Short_idx(null) }
    check("Short_idx val") { rVal_Short_idx() }
    check("Short_idx var") { rVar_Short_idx() }
    check("Short_idx prop") { rProp_Short_idx() }
    check("Short_idx call") { rCall_Short_idx(true) }
    check("Short_idx call null") { rCall_Short_idx(false) }
    check("Short_idx inlined param") { iPar_Short_idx(listOf(500.toShort())) }
    check("Short_idx inlined prop") { iProp_Short_idx() }
    check("Short_idx inlined lib call") { iCall_Short_idx(true) }
    check("Short_idx inlined lib call null") { iCall_Short_idx(false) }
    check("Short_first param") { rPar_Short_first(listOf(500.toShort())) }
    check("Short_first param null") { rPar_Short_first(null) }
    check("Short_first val") { rVal_Short_first() }
    check("Short_first var") { rVar_Short_first() }
    check("Short_first prop") { rProp_Short_first() }
    check("Short_first call") { rCall_Short_first(true) }
    check("Short_first call null") { rCall_Short_first(false) }
    check("Short_first inlined param") { iPar_Short_first(listOf(500.toShort())) }
    check("Short_first inlined prop") { iProp_Short_first() }
    check("Short_first inlined lib call") { iCall_Short_first(true) }
    check("Short_first inlined lib call null") { iCall_Short_first(false) }
    check("Short_item param") { rPar_Short_item(Box<Short>(500.toShort())) }
    check("Short_item param null") { rPar_Short_item(null) }
    check("Short_item val") { rVal_Short_item() }
    check("Short_item var") { rVar_Short_item() }
    check("Short_item prop") { rProp_Short_item() }
    check("Short_item call") { rCall_Short_item(true) }
    check("Short_item call null") { rCall_Short_item(false) }
    check("Short_item inlined param") { iPar_Short_item(Box<Short>(500.toShort())) }
    check("Short_item inlined prop") { iProp_Short_item() }
    check("Short_item inlined lib call") { iCall_Short_item(true) }
    check("Short_item inlined lib call null") { iCall_Short_item(false) }
    check("Short_item typedVal") { x_typedVal_Short_item(Box<Short>(500.toShort())) }
    check("Short_item typedVal null") { x_typedVal_Short_item(null) }
    check("Short_item val") { x_val_Short_item(Box<Short>(500.toShort())) }
    check("Short_item val null") { x_val_Short_item(null) }
    check("Short_item var") { x_var_Short_item(Box<Short>(500.toShort())) }
    check("Short_item var null") { x_var_Short_item(null) }
    check("Short_item elvis") { x_elvis_Short_item(Box<Short>(500.toShort())) }
    check("Short_item elvis null") { x_elvis_Short_item(null) }
    check("Short_item elvisOther") { x_elvisOther_Short_item(Box<Short>(500.toShort())) }
    check("Short_item elvisOther null") { x_elvisOther_Short_item(null) }
    check("Short_item elvisRet") { x_elvisRet_Short_item(Box<Short>(500.toShort())) }
    check("Short_item elvisRet null") { x_elvisRet_Short_item(null) }
    check("Short_item elvisThrow") { x_elvisThrow_Short_item(Box<Short>(500.toShort())) }
    check("Short_item elvisThrow null") { x_elvisThrow_Short_item(null) }
    check("Short_item any") { x_any_Short_item(Box<Short>(500.toShort())) }
    check("Short_item any null") { x_any_Short_item(null) }
    check("Short_item anyVal") { x_anyVal_Short_item(Box<Short>(500.toShort())) }
    check("Short_item anyVal null") { x_anyVal_Short_item(null) }
    check("Short_item generic") { x_generic_Short_item(Box<Short>(500.toShort())) }
    check("Short_item generic null") { x_generic_Short_item(null) }
    check("Short_item genericT") { x_genericT_Short_item(Box<Short>(500.toShort())) }
    check("Short_item genericT null") { x_genericT_Short_item(null) }
    check("Short_item list") { x_list_Short_item(Box<Short>(500.toShort())) }
    check("Short_item list null") { x_list_Short_item(null) }
    check("Short_item template") { x_template_Short_item(Box<Short>(500.toShort())) }
    check("Short_item template null") { x_template_Short_item(null) }
    check("Short_item smart") { x_smart_Short_item(Box<Short>(500.toShort())) }
    check("Short_item smart null") { x_smart_Short_item(null) }
    check("Short_item chainLet") { x_chainLet_Short_item(Box<Short>(500.toShort())) }
    check("Short_item chainLet null") { x_chainLet_Short_item(null) }
    check("Short_item chainLet2") { x_chainLet2_Short_item(Box<Short>(500.toShort())) }
    check("Short_item chainLet2 null") { x_chainLet2_Short_item(null) }
    check("Short_item eq") { x_eq_Short_item(Box<Short>(500.toShort())) }
    check("Short_item eq null") { x_eq_Short_item(null) }
    check("Short_item bang") { x_bang_Short_item(Box<Short>(500.toShort())) }
    check("Short_item bang null") { x_bang_Short_item(null) }
    check("Short_item ifv") { x_ifv_Short_item(Box<Short>(500.toShort())) }
    check("Short_item ifv null") { x_ifv_Short_item(null) }
    check("Short_item whenv") { x_whenv_Short_item(Box<Short>(500.toShort())) }
    check("Short_item whenv null") { x_whenv_Short_item(null) }
    check("Short_item tryv") { x_tryv_Short_item(Box<Short>(500.toShort())) }
    check("Short_item tryv null") { x_tryv_Short_item(null) }
    check("Short_item lam") { x_lam_Short_item(Box<Short>(500.toShort())) }
    check("Short_item lam null") { x_lam_Short_item(null) }
    check("Short_item vararg") { x_vararg_Short_item(Box<Short>(500.toShort())) }
    check("Short_item vararg null") { x_vararg_Short_item(null) }
    check("Short_item takeIf") { x_takeIf_Short_item(Box<Short>(500.toShort())) }
    check("Short_item takeIf null") { x_takeIf_Short_item(null) }
}
fun part150() {
    check("Short_item box") { x_box_Short_item(Box<Short>(500.toShort())) }
    check("Short_item box null") { x_box_Short_item(null) }
    check("Short_item asQ") { x_asQ_Short_item(Box<Short>(500.toShort())) }
    check("Short_item asQ null") { x_asQ_Short_item(null) }
    check("Short_item text") { x_text_Short_item(Box<Short>(500.toShort())) }
    check("Short_item text null") { x_text_Short_item(null) }
    check("Short_item arith") { x_arith_Short_item(Box<Short>(500.toShort())) }
    check("Short_item arith null") { x_arith_Short_item(null) }
    check("Short_item arithSmart") { x_arithSmart_Short_item(Box<Short>(500.toShort())) }
    check("Short_item arithSmart null") { x_arithSmart_Short_item(null) }
    check("Short_slot param") { rPar_Short_slot(Box<Short>(500.toShort())) }
    check("Short_slot param null") { rPar_Short_slot(null) }
    check("Short_slot val") { rVal_Short_slot() }
    check("Short_slot var") { rVar_Short_slot() }
    check("Short_slot prop") { rProp_Short_slot() }
    check("Short_slot call") { rCall_Short_slot(true) }
    check("Short_slot call null") { rCall_Short_slot(false) }
    check("Short_slot inlined param") { iPar_Short_slot(Box<Short>(500.toShort())) }
    check("Short_slot inlined prop") { iProp_Short_slot() }
    check("Short_slot inlined lib call") { iCall_Short_slot(true) }
    check("Short_slot inlined lib call null") { iCall_Short_slot(false) }
    check("Short_fn param") { rPar_Short_fn(Box<Short>(500.toShort())) }
    check("Short_fn param null") { rPar_Short_fn(null) }
    check("Short_fn val") { rVal_Short_fn() }
    check("Short_fn var") { rVar_Short_fn() }
    check("Short_fn prop") { rProp_Short_fn() }
    check("Short_fn call") { rCall_Short_fn(true) }
    check("Short_fn call null") { rCall_Short_fn(false) }
    check("Short_fn inlined param") { iPar_Short_fn(Box<Short>(500.toShort())) }
    check("Short_fn inlined prop") { iProp_Short_fn() }
    check("Short_fn inlined lib call") { iCall_Short_fn(true) }
    check("Short_fn inlined lib call null") { iCall_Short_fn(false) }
    check("Short_put param") { rPar_Short_put(mutableMapOf("a" to 500.toShort())) }
    check("Short_put param null") { rPar_Short_put(null) }
    check("Short_put val") { rVal_Short_put() }
    check("Short_put var") { rVar_Short_put() }
    check("Short_put prop") { rProp_Short_put() }
    check("Short_put call") { rCall_Short_put(true) }
    check("Short_put call null") { rCall_Short_put(false) }
    check("Short_put inlined param") { iPar_Short_put(mutableMapOf("a" to 500.toShort())) }
    check("Short_put inlined prop") { iProp_Short_put() }
    check("Short_put inlined lib call") { iCall_Short_put(true) }
    check("Short_put inlined lib call null") { iCall_Short_put(false) }
    check("Short ext on nullable") { vr_Short(500.toShort()) }
    check("Short ext on nullable null") { vr_Short(null) }
    check("Short let libId") { vl_Short(500.toShort()) }
    check("Short let libId null") { vl_Short(null) }
    check("Short let 1") { vh_Short(500.toShort()) }
    check("Short libGet") { lg_Short(mapOf("a" to 500.toShort())) }
    check("Short libGet null") { lg_Short(null) }
    check("Short libOr") { lo_Short(500.toShort()) }
    check("Short libOr null") { lo_Short(null) }
    check("Short ?: same") { el_Short_same(500.toShort()) }
    check("Short ?: same null") { el_Short_same(null) }
    check("Short ?: txt") { el_Short_txt(500.toShort()) }
    check("Short ?: txt null") { el_Short_txt(null) }
    check("Short ?: lng") { el_Short_lng(500.toShort()) }
    check("Short ?: lng null") { el_Short_lng(null) }
    check("Short ?: dbl") { el_Short_dbl(500.toShort()) }
    check("Short ?: dbl null") { el_Short_dbl(null) }
    check("Short ?: int") { el_Short_int(500.toShort()) }
    check("Short ?: int null") { el_Short_int(null) }
    check("Short ?: bool") { el_Short_bool(500.toShort()) }
    check("Short ?: bool null") { el_Short_bool(null) }
    check("Short ?: null") { el_Short_null(500.toShort()) }
    check("Short ?: null null") { el_Short_null(null) }
    check("Short ?: list") { el_Short_list(500.toShort()) }
    check("Short ?: list null") { el_Short_list(null) }
    check("Short ?: en") { el_Short_en(500.toShort()) }
    check("Short ?: en null") { el_Short_en(null) }
    check("Short ?: nullable") { en_Short(500.toShort(), 9.toShort()) }
    check("Short ?: nullable 2") { en_Short(null, 9.toShort()) }
    check("Short ?: nullable 3") { en_Short(null, null) }
    check("Short chain") { e3_Short(null, 500.toShort()) }
    check("Short chain 2") { e3_Short(null, null) }
    check("Short ?: generic") { ega_Short(null, mapOf("a" to 500.toShort())) }
    check("Short ?: generic 2") { ega_Short(9.toShort(), mapOf("a" to 500.toShort())) }
    check("Short ?: smart") { esm_Short(null, 500.toShort()) }
    check("Short ?: smart 2") { esm_Short(9.toShort(), 500.toShort()) }
    check("Short is-smart ?:") { esa_Short(500.toShort(), null) }
    check("Short is-smart ?: 2") { esa_Short(null, 500.toShort()) }
    check("Short ?: return") { er_Short(500.toShort()) }
    check("Short ?: return null") { er_Short(null) }
    check("Short ?: throw") { et_Short(500.toShort()) }
    check("Short ?: throw null") { et_Short(null) }
    check("Short inlined ?:") { ei_Short(null, 500.toShort()) }
    check("Short ?: run null") { ev_Short(null) }
    check("Short ?: takeIf") { ek_Short(null) }
    check("Short ?: takeIf 2") { ek_Short(500.toShort()) }
    check("Short !!") { eb_Short(500.toShort()) }
    check("Short !! null") { eb_Short(null) }
    check("Short !! generic") { ebg_Short(mapOf("a" to 500.toShort())) }
    check("Short !! generic null") { ebg_Short(mapOf()) }
    check("Short !! inlined") { ebi_Short(mapOf("a" to 500.toShort())) }
    check("Short as?") { ec_Short(500.toShort()) }
    check("Short as? miss") { ec_Short(listOf(1)) }
    check("Short as? ?:") { ece_Short(500.toShort()) }
    check("Short as? ?: miss") { ece_Short(listOf(1)) }
    check("Short if generic") { ji_Short(true, mapOf("a" to 500.toShort())) }
    check("Short if generic null") { ji_Short(false, mapOf("a" to 500.toShort())) }
    check("Short if any") { jj_Short(true, 500.toShort()) }
    check("Short if any null") { jj_Short(true, null) }
    check("Short when 0") { jw_Short(0, mapOf("a" to 500.toShort()), 500.toShort()) }
    check("Short when 1") { jw_Short(1, mapOf("a" to 500.toShort()), 500.toShort()) }
    check("Short when 2") { jw_Short(2, mapOf("a" to 500.toShort()), 500.toShort()) }
    check("Short when 3") { jw_Short(3, mapOf("a" to 500.toShort()), 500.toShort()) }
    check("Short when 4") { jw_Short(4, mapOf("a" to 500.toShort()), 500.toShort()) }
    check("Short try") { jt_Short(mapOf("a" to 500.toShort())) }
    check("Short member a") { G_Short(Box(500.toShort()), null).a() }
    check("Short member a null") { G_Short(null, null).a() }
    check("Short member s") { G_Short(Box(500.toShort()), null).s() }
    check("Short member s null") { G_Short(null, null).s() }
    check("Short member d") { G_Short(Box(500.toShort()), null).d() }
    check("Short member d null") { G_Short(null, null).d() }
    check("Double_get param") { rPar_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get param null") { rPar_Double_get(null) }
    check("Double_get val") { rVal_Double_get() }
    check("Double_get var") { rVar_Double_get() }
    check("Double_get prop") { rProp_Double_get() }
    check("Double_get call") { rCall_Double_get(true) }
    check("Double_get call null") { rCall_Double_get(false) }
    check("Double_get inlined param") { iPar_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get inlined prop") { iProp_Double_get() }
    check("Double_get inlined lib call") { iCall_Double_get(true) }
    check("Double_get inlined lib call null") { iCall_Double_get(false) }
    check("Double_get typedVal") { x_typedVal_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get typedVal null") { x_typedVal_Double_get(null) }
    check("Double_get val") { x_val_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get val null") { x_val_Double_get(null) }
    check("Double_get var") { x_var_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get var null") { x_var_Double_get(null) }
    check("Double_get elvis") { x_elvis_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get elvis null") { x_elvis_Double_get(null) }
    check("Double_get elvisOther") { x_elvisOther_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get elvisOther null") { x_elvisOther_Double_get(null) }
    check("Double_get elvisRet") { x_elvisRet_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get elvisRet null") { x_elvisRet_Double_get(null) }
    check("Double_get elvisThrow") { x_elvisThrow_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get elvisThrow null") { x_elvisThrow_Double_get(null) }
    check("Double_get any") { x_any_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get any null") { x_any_Double_get(null) }
    check("Double_get anyVal") { x_anyVal_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get anyVal null") { x_anyVal_Double_get(null) }
    check("Double_get generic") { x_generic_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get generic null") { x_generic_Double_get(null) }
    check("Double_get genericT") { x_genericT_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get genericT null") { x_genericT_Double_get(null) }
    check("Double_get list") { x_list_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get list null") { x_list_Double_get(null) }
    check("Double_get template") { x_template_Double_get(mapOf("a" to 1.25e100)) }
}
fun part300() {
    check("Double_get template null") { x_template_Double_get(null) }
    check("Double_get smart") { x_smart_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get smart null") { x_smart_Double_get(null) }
    check("Double_get chainLet") { x_chainLet_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get chainLet null") { x_chainLet_Double_get(null) }
    check("Double_get chainLet2") { x_chainLet2_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get chainLet2 null") { x_chainLet2_Double_get(null) }
    check("Double_get eq") { x_eq_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get eq null") { x_eq_Double_get(null) }
    check("Double_get bang") { x_bang_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get bang null") { x_bang_Double_get(null) }
    check("Double_get ifv") { x_ifv_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get ifv null") { x_ifv_Double_get(null) }
    check("Double_get whenv") { x_whenv_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get whenv null") { x_whenv_Double_get(null) }
    check("Double_get tryv") { x_tryv_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get tryv null") { x_tryv_Double_get(null) }
    check("Double_get lam") { x_lam_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get lam null") { x_lam_Double_get(null) }
    check("Double_get vararg") { x_vararg_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get vararg null") { x_vararg_Double_get(null) }
    check("Double_get takeIf") { x_takeIf_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get takeIf null") { x_takeIf_Double_get(null) }
    check("Double_get box") { x_box_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get box null") { x_box_Double_get(null) }
    check("Double_get asQ") { x_asQ_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get asQ null") { x_asQ_Double_get(null) }
    check("Double_get arith") { x_arith_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get arith null") { x_arith_Double_get(null) }
    check("Double_get arithSmart") { x_arithSmart_Double_get(mapOf("a" to 1.25e100)) }
    check("Double_get arithSmart null") { x_arithSmart_Double_get(null) }
    check("Double_idx param") { rPar_Double_idx(listOf(1.25e100)) }
    check("Double_idx param null") { rPar_Double_idx(null) }
    check("Double_idx val") { rVal_Double_idx() }
    check("Double_idx var") { rVar_Double_idx() }
    check("Double_idx prop") { rProp_Double_idx() }
    check("Double_idx call") { rCall_Double_idx(true) }
    check("Double_idx call null") { rCall_Double_idx(false) }
    check("Double_idx inlined param") { iPar_Double_idx(listOf(1.25e100)) }
    check("Double_idx inlined prop") { iProp_Double_idx() }
    check("Double_idx inlined lib call") { iCall_Double_idx(true) }
    check("Double_idx inlined lib call null") { iCall_Double_idx(false) }
    check("Double_first param") { rPar_Double_first(listOf(1.25e100)) }
    check("Double_first param null") { rPar_Double_first(null) }
    check("Double_first val") { rVal_Double_first() }
    check("Double_first var") { rVar_Double_first() }
    check("Double_first prop") { rProp_Double_first() }
    check("Double_first call") { rCall_Double_first(true) }
    check("Double_first call null") { rCall_Double_first(false) }
    check("Double_first inlined param") { iPar_Double_first(listOf(1.25e100)) }
    check("Double_first inlined prop") { iProp_Double_first() }
    check("Double_first inlined lib call") { iCall_Double_first(true) }
    check("Double_first inlined lib call null") { iCall_Double_first(false) }
    check("Double_item param") { rPar_Double_item(Box<Double>(1.25e100)) }
    check("Double_item param null") { rPar_Double_item(null) }
    check("Double_item val") { rVal_Double_item() }
    check("Double_item var") { rVar_Double_item() }
    check("Double_item prop") { rProp_Double_item() }
    check("Double_item call") { rCall_Double_item(true) }
    check("Double_item call null") { rCall_Double_item(false) }
    check("Double_item inlined param") { iPar_Double_item(Box<Double>(1.25e100)) }
    check("Double_item inlined prop") { iProp_Double_item() }
    check("Double_item inlined lib call") { iCall_Double_item(true) }
    check("Double_item inlined lib call null") { iCall_Double_item(false) }
    check("Double_item typedVal") { x_typedVal_Double_item(Box<Double>(1.25e100)) }
    check("Double_item typedVal null") { x_typedVal_Double_item(null) }
    check("Double_item val") { x_val_Double_item(Box<Double>(1.25e100)) }
    check("Double_item val null") { x_val_Double_item(null) }
    check("Double_item var") { x_var_Double_item(Box<Double>(1.25e100)) }
    check("Double_item var null") { x_var_Double_item(null) }
    check("Double_item elvis") { x_elvis_Double_item(Box<Double>(1.25e100)) }
    check("Double_item elvis null") { x_elvis_Double_item(null) }
    check("Double_item elvisOther") { x_elvisOther_Double_item(Box<Double>(1.25e100)) }
    check("Double_item elvisOther null") { x_elvisOther_Double_item(null) }
    check("Double_item elvisRet") { x_elvisRet_Double_item(Box<Double>(1.25e100)) }
    check("Double_item elvisRet null") { x_elvisRet_Double_item(null) }
    check("Double_item elvisThrow") { x_elvisThrow_Double_item(Box<Double>(1.25e100)) }
    check("Double_item elvisThrow null") { x_elvisThrow_Double_item(null) }
    check("Double_item any") { x_any_Double_item(Box<Double>(1.25e100)) }
    check("Double_item any null") { x_any_Double_item(null) }
    check("Double_item anyVal") { x_anyVal_Double_item(Box<Double>(1.25e100)) }
    check("Double_item anyVal null") { x_anyVal_Double_item(null) }
    check("Double_item generic") { x_generic_Double_item(Box<Double>(1.25e100)) }
    check("Double_item generic null") { x_generic_Double_item(null) }
    check("Double_item genericT") { x_genericT_Double_item(Box<Double>(1.25e100)) }
    check("Double_item genericT null") { x_genericT_Double_item(null) }
    check("Double_item list") { x_list_Double_item(Box<Double>(1.25e100)) }
    check("Double_item list null") { x_list_Double_item(null) }
    check("Double_item template") { x_template_Double_item(Box<Double>(1.25e100)) }
    check("Double_item template null") { x_template_Double_item(null) }
    check("Double_item smart") { x_smart_Double_item(Box<Double>(1.25e100)) }
    check("Double_item smart null") { x_smart_Double_item(null) }
    check("Double_item chainLet") { x_chainLet_Double_item(Box<Double>(1.25e100)) }
    check("Double_item chainLet null") { x_chainLet_Double_item(null) }
    check("Double_item chainLet2") { x_chainLet2_Double_item(Box<Double>(1.25e100)) }
    check("Double_item chainLet2 null") { x_chainLet2_Double_item(null) }
    check("Double_item eq") { x_eq_Double_item(Box<Double>(1.25e100)) }
    check("Double_item eq null") { x_eq_Double_item(null) }
    check("Double_item bang") { x_bang_Double_item(Box<Double>(1.25e100)) }
    check("Double_item bang null") { x_bang_Double_item(null) }
    check("Double_item ifv") { x_ifv_Double_item(Box<Double>(1.25e100)) }
    check("Double_item ifv null") { x_ifv_Double_item(null) }
    check("Double_item whenv") { x_whenv_Double_item(Box<Double>(1.25e100)) }
    check("Double_item whenv null") { x_whenv_Double_item(null) }
    check("Double_item tryv") { x_tryv_Double_item(Box<Double>(1.25e100)) }
    check("Double_item tryv null") { x_tryv_Double_item(null) }
    check("Double_item lam") { x_lam_Double_item(Box<Double>(1.25e100)) }
    check("Double_item lam null") { x_lam_Double_item(null) }
    check("Double_item vararg") { x_vararg_Double_item(Box<Double>(1.25e100)) }
    check("Double_item vararg null") { x_vararg_Double_item(null) }
    check("Double_item takeIf") { x_takeIf_Double_item(Box<Double>(1.25e100)) }
    check("Double_item takeIf null") { x_takeIf_Double_item(null) }
    check("Double_item box") { x_box_Double_item(Box<Double>(1.25e100)) }
    check("Double_item box null") { x_box_Double_item(null) }
    check("Double_item asQ") { x_asQ_Double_item(Box<Double>(1.25e100)) }
    check("Double_item asQ null") { x_asQ_Double_item(null) }
    check("Double_item arith") { x_arith_Double_item(Box<Double>(1.25e100)) }
    check("Double_item arith null") { x_arith_Double_item(null) }
    check("Double_item arithSmart") { x_arithSmart_Double_item(Box<Double>(1.25e100)) }
    check("Double_item arithSmart null") { x_arithSmart_Double_item(null) }
    check("Double_slot param") { rPar_Double_slot(Box<Double>(1.25e100)) }
    check("Double_slot param null") { rPar_Double_slot(null) }
    check("Double_slot val") { rVal_Double_slot() }
    check("Double_slot var") { rVar_Double_slot() }
    check("Double_slot prop") { rProp_Double_slot() }
    check("Double_slot call") { rCall_Double_slot(true) }
    check("Double_slot call null") { rCall_Double_slot(false) }
    check("Double_slot inlined param") { iPar_Double_slot(Box<Double>(1.25e100)) }
    check("Double_slot inlined prop") { iProp_Double_slot() }
    check("Double_slot inlined lib call") { iCall_Double_slot(true) }
    check("Double_slot inlined lib call null") { iCall_Double_slot(false) }
    check("Double_fn param") { rPar_Double_fn(Box<Double>(1.25e100)) }
    check("Double_fn param null") { rPar_Double_fn(null) }
    check("Double_fn val") { rVal_Double_fn() }
    check("Double_fn var") { rVar_Double_fn() }
    check("Double_fn prop") { rProp_Double_fn() }
    check("Double_fn call") { rCall_Double_fn(true) }
    check("Double_fn call null") { rCall_Double_fn(false) }
    check("Double_fn inlined param") { iPar_Double_fn(Box<Double>(1.25e100)) }
    check("Double_fn inlined prop") { iProp_Double_fn() }
    check("Double_fn inlined lib call") { iCall_Double_fn(true) }
    check("Double_fn inlined lib call null") { iCall_Double_fn(false) }
    check("Double_put param") { rPar_Double_put(mutableMapOf("a" to 1.25e100)) }
    check("Double_put param null") { rPar_Double_put(null) }
    check("Double_put val") { rVal_Double_put() }
    check("Double_put var") { rVar_Double_put() }
    check("Double_put prop") { rProp_Double_put() }
    check("Double_put call") { rCall_Double_put(true) }
    check("Double_put call null") { rCall_Double_put(false) }
    check("Double_put inlined param") { iPar_Double_put(mutableMapOf("a" to 1.25e100)) }
}
fun part450() {
    check("Double_put inlined prop") { iProp_Double_put() }
    check("Double_put inlined lib call") { iCall_Double_put(true) }
    check("Double_put inlined lib call null") { iCall_Double_put(false) }
    check("Double ext on nullable") { vr_Double(1.25e100) }
    check("Double ext on nullable null") { vr_Double(null) }
    check("Double let libId") { vl_Double(1.25e100) }
    check("Double let libId null") { vl_Double(null) }
    check("Double let 1") { vh_Double(1.25e100) }
    check("Double libGet") { lg_Double(mapOf("a" to 1.25e100)) }
    check("Double libGet null") { lg_Double(null) }
    check("Double libOr") { lo_Double(1.25e100) }
    check("Double libOr null") { lo_Double(null) }
    check("Double ?: same") { el_Double_same(1.25e100) }
    check("Double ?: same null") { el_Double_same(null) }
    check("Double ?: txt") { el_Double_txt(1.25e100) }
    check("Double ?: txt null") { el_Double_txt(null) }
    check("Double ?: lng") { el_Double_lng(1.25e100) }
    check("Double ?: lng null") { el_Double_lng(null) }
    check("Double ?: dbl") { el_Double_dbl(1.25e100) }
    check("Double ?: dbl null") { el_Double_dbl(null) }
    check("Double ?: int") { el_Double_int(1.25e100) }
    check("Double ?: int null") { el_Double_int(null) }
    check("Double ?: bool") { el_Double_bool(1.25e100) }
    check("Double ?: bool null") { el_Double_bool(null) }
    check("Double ?: null") { el_Double_null(1.25e100) }
    check("Double ?: null null") { el_Double_null(null) }
    check("Double ?: list") { el_Double_list(1.25e100) }
    check("Double ?: list null") { el_Double_list(null) }
    check("Double ?: en") { el_Double_en(1.25e100) }
    check("Double ?: en null") { el_Double_en(null) }
    check("Double ?: nullable") { en_Double(1.25e100, 7.5) }
    check("Double ?: nullable 2") { en_Double(null, 7.5) }
    check("Double ?: nullable 3") { en_Double(null, null) }
    check("Double chain") { e3_Double(null, 1.25e100) }
    check("Double chain 2") { e3_Double(null, null) }
    check("Double ?: generic") { ega_Double(null, mapOf("a" to 1.25e100)) }
    check("Double ?: generic 2") { ega_Double(7.5, mapOf("a" to 1.25e100)) }
    check("Double ?: smart") { esm_Double(null, 1.25e100) }
    check("Double ?: smart 2") { esm_Double(7.5, 1.25e100) }
    check("Double is-smart ?:") { esa_Double(1.25e100, null) }
    check("Double is-smart ?: 2") { esa_Double(null, 1.25e100) }
    check("Double ?: return") { er_Double(1.25e100) }
    check("Double ?: return null") { er_Double(null) }
    check("Double ?: throw") { et_Double(1.25e100) }
    check("Double ?: throw null") { et_Double(null) }
    check("Double inlined ?:") { ei_Double(null, 1.25e100) }
    check("Double ?: run null") { ev_Double(null) }
    check("Double ?: takeIf") { ek_Double(null) }
    check("Double ?: takeIf 2") { ek_Double(1.25e100) }
    check("Double !!") { eb_Double(1.25e100) }
    check("Double !! null") { eb_Double(null) }
    check("Double !! generic") { ebg_Double(mapOf("a" to 1.25e100)) }
    check("Double !! generic null") { ebg_Double(mapOf()) }
    check("Double !! inlined") { ebi_Double(mapOf("a" to 1.25e100)) }
    check("Double as?") { ec_Double(1.25e100) }
    check("Double as? miss") { ec_Double(listOf(1)) }
    check("Double as? ?:") { ece_Double(1.25e100) }
    check("Double as? ?: miss") { ece_Double(listOf(1)) }
    check("Double if generic") { ji_Double(true, mapOf("a" to 1.25e100)) }
    check("Double if generic null") { ji_Double(false, mapOf("a" to 1.25e100)) }
    check("Double if any") { jj_Double(true, 1.25e100) }
    check("Double if any null") { jj_Double(true, null) }
    check("Double when 0") { jw_Double(0, mapOf("a" to 1.25e100), 1.25e100) }
    check("Double when 1") { jw_Double(1, mapOf("a" to 1.25e100), 1.25e100) }
    check("Double when 2") { jw_Double(2, mapOf("a" to 1.25e100), 1.25e100) }
    check("Double when 3") { jw_Double(3, mapOf("a" to 1.25e100), 1.25e100) }
    check("Double when 4") { jw_Double(4, mapOf("a" to 1.25e100), 1.25e100) }
    check("Double try") { jt_Double(mapOf("a" to 1.25e100)) }
    check("Double member a") { G_Double(Box(1.25e100), null).a() }
    check("Double member a null") { G_Double(null, null).a() }
    check("Double member s") { G_Double(Box(1.25e100), null).s() }
    check("Double member s null") { G_Double(null, null).s() }
    check("Double member d") { G_Double(Box(1.25e100), null).d() }
    check("Double member d null") { G_Double(null, null).d() }
    check("UShort_get param") { rPar_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get param null") { rPar_UShort_get(null) }
    check("UShort_get val") { rVal_UShort_get() }
    check("UShort_get var") { rVar_UShort_get() }
    check("UShort_get prop") { rProp_UShort_get() }
    check("UShort_get call") { rCall_UShort_get(true) }
    check("UShort_get call null") { rCall_UShort_get(false) }
    check("UShort_get inlined param") { iPar_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get inlined prop") { iProp_UShort_get() }
    check("UShort_get inlined lib call") { iCall_UShort_get(true) }
    check("UShort_get inlined lib call null") { iCall_UShort_get(false) }
    check("UShort_get typedVal") { x_typedVal_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get typedVal null") { x_typedVal_UShort_get(null) }
    check("UShort_get val") { x_val_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get val null") { x_val_UShort_get(null) }
    check("UShort_get var") { x_var_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get var null") { x_var_UShort_get(null) }
    check("UShort_get elvis") { x_elvis_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get elvis null") { x_elvis_UShort_get(null) }
    check("UShort_get elvisOther") { x_elvisOther_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get elvisOther null") { x_elvisOther_UShort_get(null) }
    check("UShort_get elvisRet") { x_elvisRet_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get elvisRet null") { x_elvisRet_UShort_get(null) }
    check("UShort_get elvisThrow") { x_elvisThrow_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get elvisThrow null") { x_elvisThrow_UShort_get(null) }
    check("UShort_get any") { x_any_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get any null") { x_any_UShort_get(null) }
    check("UShort_get anyVal") { x_anyVal_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get anyVal null") { x_anyVal_UShort_get(null) }
    check("UShort_get generic") { x_generic_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get generic null") { x_generic_UShort_get(null) }
    check("UShort_get genericT") { x_genericT_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get genericT null") { x_genericT_UShort_get(null) }
    check("UShort_get list") { x_list_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get list null") { x_list_UShort_get(null) }
    check("UShort_get template") { x_template_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get template null") { x_template_UShort_get(null) }
    check("UShort_get smart") { x_smart_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get smart null") { x_smart_UShort_get(null) }
    check("UShort_get chainLet") { x_chainLet_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get chainLet null") { x_chainLet_UShort_get(null) }
    check("UShort_get chainLet2") { x_chainLet2_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get chainLet2 null") { x_chainLet2_UShort_get(null) }
    check("UShort_get eq") { x_eq_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get eq null") { x_eq_UShort_get(null) }
    check("UShort_get bang") { x_bang_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get bang null") { x_bang_UShort_get(null) }
    check("UShort_get ifv") { x_ifv_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get ifv null") { x_ifv_UShort_get(null) }
    check("UShort_get whenv") { x_whenv_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get whenv null") { x_whenv_UShort_get(null) }
    check("UShort_get tryv") { x_tryv_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get tryv null") { x_tryv_UShort_get(null) }
    check("UShort_get lam") { x_lam_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get lam null") { x_lam_UShort_get(null) }
    check("UShort_get vararg") { x_vararg_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get vararg null") { x_vararg_UShort_get(null) }
    check("UShort_get takeIf") { x_takeIf_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get takeIf null") { x_takeIf_UShort_get(null) }
    check("UShort_get box") { x_box_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get box null") { x_box_UShort_get(null) }
    check("UShort_get asQ") { x_asQ_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get asQ null") { x_asQ_UShort_get(null) }
    check("UShort_get text") { x_text_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get text null") { x_text_UShort_get(null) }
    check("UShort_get arith") { x_arith_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get arith null") { x_arith_UShort_get(null) }
    check("UShort_get arithSmart") { x_arithSmart_UShort_get(mapOf("a" to 60000.toUShort())) }
    check("UShort_get arithSmart null") { x_arithSmart_UShort_get(null) }
    check("UShort_idx param") { rPar_UShort_idx(listOf(60000.toUShort())) }
    check("UShort_idx param null") { rPar_UShort_idx(null) }
    check("UShort_idx val") { rVal_UShort_idx() }
    check("UShort_idx var") { rVar_UShort_idx() }
    check("UShort_idx prop") { rProp_UShort_idx() }
    check("UShort_idx call") { rCall_UShort_idx(true) }
    check("UShort_idx call null") { rCall_UShort_idx(false) }
}
fun part600() {
    check("UShort_idx inlined param") { iPar_UShort_idx(listOf(60000.toUShort())) }
    check("UShort_idx inlined prop") { iProp_UShort_idx() }
    check("UShort_idx inlined lib call") { iCall_UShort_idx(true) }
    check("UShort_idx inlined lib call null") { iCall_UShort_idx(false) }
    check("UShort_first param") { rPar_UShort_first(listOf(60000.toUShort())) }
    check("UShort_first param null") { rPar_UShort_first(null) }
    check("UShort_first val") { rVal_UShort_first() }
    check("UShort_first var") { rVar_UShort_first() }
    check("UShort_first prop") { rProp_UShort_first() }
    check("UShort_first call") { rCall_UShort_first(true) }
    check("UShort_first call null") { rCall_UShort_first(false) }
    check("UShort_first inlined param") { iPar_UShort_first(listOf(60000.toUShort())) }
    check("UShort_first inlined prop") { iProp_UShort_first() }
    check("UShort_first inlined lib call") { iCall_UShort_first(true) }
    check("UShort_first inlined lib call null") { iCall_UShort_first(false) }
    check("UShort_item param") { rPar_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item param null") { rPar_UShort_item(null) }
    check("UShort_item val") { rVal_UShort_item() }
    check("UShort_item var") { rVar_UShort_item() }
    check("UShort_item prop") { rProp_UShort_item() }
    check("UShort_item call") { rCall_UShort_item(true) }
    check("UShort_item call null") { rCall_UShort_item(false) }
    check("UShort_item inlined param") { iPar_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item inlined prop") { iProp_UShort_item() }
    check("UShort_item inlined lib call") { iCall_UShort_item(true) }
    check("UShort_item inlined lib call null") { iCall_UShort_item(false) }
    check("UShort_item typedVal") { x_typedVal_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item typedVal null") { x_typedVal_UShort_item(null) }
    check("UShort_item val") { x_val_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item val null") { x_val_UShort_item(null) }
    check("UShort_item var") { x_var_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item var null") { x_var_UShort_item(null) }
    check("UShort_item elvis") { x_elvis_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item elvis null") { x_elvis_UShort_item(null) }
    check("UShort_item elvisOther") { x_elvisOther_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item elvisOther null") { x_elvisOther_UShort_item(null) }
    check("UShort_item elvisRet") { x_elvisRet_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item elvisRet null") { x_elvisRet_UShort_item(null) }
    check("UShort_item elvisThrow") { x_elvisThrow_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item elvisThrow null") { x_elvisThrow_UShort_item(null) }
    check("UShort_item any") { x_any_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item any null") { x_any_UShort_item(null) }
    check("UShort_item anyVal") { x_anyVal_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item anyVal null") { x_anyVal_UShort_item(null) }
    check("UShort_item generic") { x_generic_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item generic null") { x_generic_UShort_item(null) }
    check("UShort_item genericT") { x_genericT_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item genericT null") { x_genericT_UShort_item(null) }
    check("UShort_item list") { x_list_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item list null") { x_list_UShort_item(null) }
    check("UShort_item template") { x_template_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item template null") { x_template_UShort_item(null) }
    check("UShort_item smart") { x_smart_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item smart null") { x_smart_UShort_item(null) }
    check("UShort_item chainLet") { x_chainLet_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item chainLet null") { x_chainLet_UShort_item(null) }
    check("UShort_item chainLet2") { x_chainLet2_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item chainLet2 null") { x_chainLet2_UShort_item(null) }
    check("UShort_item eq") { x_eq_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item eq null") { x_eq_UShort_item(null) }
    check("UShort_item bang") { x_bang_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item bang null") { x_bang_UShort_item(null) }
    check("UShort_item ifv") { x_ifv_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item ifv null") { x_ifv_UShort_item(null) }
    check("UShort_item whenv") { x_whenv_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item whenv null") { x_whenv_UShort_item(null) }
    check("UShort_item tryv") { x_tryv_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item tryv null") { x_tryv_UShort_item(null) }
    check("UShort_item lam") { x_lam_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item lam null") { x_lam_UShort_item(null) }
    check("UShort_item vararg") { x_vararg_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item vararg null") { x_vararg_UShort_item(null) }
    check("UShort_item takeIf") { x_takeIf_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item takeIf null") { x_takeIf_UShort_item(null) }
    check("UShort_item box") { x_box_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item box null") { x_box_UShort_item(null) }
    check("UShort_item asQ") { x_asQ_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item asQ null") { x_asQ_UShort_item(null) }
    check("UShort_item text") { x_text_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item text null") { x_text_UShort_item(null) }
    check("UShort_item arith") { x_arith_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item arith null") { x_arith_UShort_item(null) }
    check("UShort_item arithSmart") { x_arithSmart_UShort_item(Box<UShort>(60000.toUShort())) }
    check("UShort_item arithSmart null") { x_arithSmart_UShort_item(null) }
    check("UShort_slot param") { rPar_UShort_slot(Box<UShort>(60000.toUShort())) }
    check("UShort_slot param null") { rPar_UShort_slot(null) }
    check("UShort_slot val") { rVal_UShort_slot() }
    check("UShort_slot var") { rVar_UShort_slot() }
    check("UShort_slot prop") { rProp_UShort_slot() }
    check("UShort_slot call") { rCall_UShort_slot(true) }
    check("UShort_slot call null") { rCall_UShort_slot(false) }
    check("UShort_slot inlined param") { iPar_UShort_slot(Box<UShort>(60000.toUShort())) }
    check("UShort_slot inlined prop") { iProp_UShort_slot() }
    check("UShort_slot inlined lib call") { iCall_UShort_slot(true) }
    check("UShort_slot inlined lib call null") { iCall_UShort_slot(false) }
    check("UShort_fn param") { rPar_UShort_fn(Box<UShort>(60000.toUShort())) }
    check("UShort_fn param null") { rPar_UShort_fn(null) }
    check("UShort_fn val") { rVal_UShort_fn() }
    check("UShort_fn var") { rVar_UShort_fn() }
    check("UShort_fn prop") { rProp_UShort_fn() }
    check("UShort_fn call") { rCall_UShort_fn(true) }
    check("UShort_fn call null") { rCall_UShort_fn(false) }
    check("UShort_fn inlined param") { iPar_UShort_fn(Box<UShort>(60000.toUShort())) }
    check("UShort_fn inlined prop") { iProp_UShort_fn() }
    check("UShort_fn inlined lib call") { iCall_UShort_fn(true) }
    check("UShort_fn inlined lib call null") { iCall_UShort_fn(false) }
    check("UShort_put param") { rPar_UShort_put(mutableMapOf("a" to 60000.toUShort())) }
    check("UShort_put param null") { rPar_UShort_put(null) }
    check("UShort_put val") { rVal_UShort_put() }
    check("UShort_put var") { rVar_UShort_put() }
    check("UShort_put prop") { rProp_UShort_put() }
    check("UShort_put call") { rCall_UShort_put(true) }
    check("UShort_put call null") { rCall_UShort_put(false) }
    check("UShort_put inlined param") { iPar_UShort_put(mutableMapOf("a" to 60000.toUShort())) }
    check("UShort_put inlined prop") { iProp_UShort_put() }
    check("UShort_put inlined lib call") { iCall_UShort_put(true) }
    check("UShort_put inlined lib call null") { iCall_UShort_put(false) }
    check("UShort ext on nullable") { vr_UShort(60000.toUShort()) }
    check("UShort ext on nullable null") { vr_UShort(null) }
    check("UShort let libId") { vl_UShort(60000.toUShort()) }
    check("UShort let libId null") { vl_UShort(null) }
    check("UShort let 1") { vh_UShort(60000.toUShort()) }
    check("UShort libGet") { lg_UShort(mapOf("a" to 60000.toUShort())) }
    check("UShort libGet null") { lg_UShort(null) }
    check("UShort libOr") { lo_UShort(60000.toUShort()) }
    check("UShort libOr null") { lo_UShort(null) }
    check("UShort ?: same") { el_UShort_same(60000.toUShort()) }
    check("UShort ?: same null") { el_UShort_same(null) }
    check("UShort ?: txt") { el_UShort_txt(60000.toUShort()) }
    check("UShort ?: txt null") { el_UShort_txt(null) }
    check("UShort ?: lng") { el_UShort_lng(60000.toUShort()) }
    check("UShort ?: lng null") { el_UShort_lng(null) }
    check("UShort ?: dbl") { el_UShort_dbl(60000.toUShort()) }
    check("UShort ?: dbl null") { el_UShort_dbl(null) }
    check("UShort ?: int") { el_UShort_int(60000.toUShort()) }
    check("UShort ?: int null") { el_UShort_int(null) }
    check("UShort ?: bool") { el_UShort_bool(60000.toUShort()) }
    check("UShort ?: bool null") { el_UShort_bool(null) }
    check("UShort ?: null") { el_UShort_null(60000.toUShort()) }
    check("UShort ?: null null") { el_UShort_null(null) }
    check("UShort ?: list") { el_UShort_list(60000.toUShort()) }
    check("UShort ?: list null") { el_UShort_list(null) }
    check("UShort ?: en") { el_UShort_en(60000.toUShort()) }
    check("UShort ?: en null") { el_UShort_en(null) }
    check("UShort ?: nullable") { en_UShort(60000.toUShort(), 9.toUShort()) }
    check("UShort ?: nullable 2") { en_UShort(null, 9.toUShort()) }
    check("UShort ?: nullable 3") { en_UShort(null, null) }
    check("UShort chain") { e3_UShort(null, 60000.toUShort()) }
    check("UShort chain 2") { e3_UShort(null, null) }
    check("UShort ?: generic") { ega_UShort(null, mapOf("a" to 60000.toUShort())) }
}
fun part750() {
    check("UShort ?: generic 2") { ega_UShort(9.toUShort(), mapOf("a" to 60000.toUShort())) }
    check("UShort ?: smart") { esm_UShort(null, 60000.toUShort()) }
    check("UShort ?: smart 2") { esm_UShort(9.toUShort(), 60000.toUShort()) }
    check("UShort is-smart ?:") { esa_UShort(60000.toUShort(), null) }
    check("UShort is-smart ?: 2") { esa_UShort(null, 60000.toUShort()) }
    check("UShort ?: return") { er_UShort(60000.toUShort()) }
    check("UShort ?: return null") { er_UShort(null) }
    check("UShort ?: throw") { et_UShort(60000.toUShort()) }
    check("UShort ?: throw null") { et_UShort(null) }
    check("UShort inlined ?:") { ei_UShort(null, 60000.toUShort()) }
    check("UShort ?: run null") { ev_UShort(null) }
    check("UShort ?: takeIf") { ek_UShort(null) }
    check("UShort ?: takeIf 2") { ek_UShort(60000.toUShort()) }
    check("UShort !!") { eb_UShort(60000.toUShort()) }
    check("UShort !! null") { eb_UShort(null) }
    check("UShort !! generic") { ebg_UShort(mapOf("a" to 60000.toUShort())) }
    check("UShort !! generic null") { ebg_UShort(mapOf()) }
    check("UShort !! inlined") { ebi_UShort(mapOf("a" to 60000.toUShort())) }
    check("UShort as?") { ec_UShort(60000.toUShort()) }
    check("UShort as? miss") { ec_UShort(listOf(1)) }
    check("UShort as? ?:") { ece_UShort(60000.toUShort()) }
    check("UShort as? ?: miss") { ece_UShort(listOf(1)) }
    check("UShort if generic") { ji_UShort(true, mapOf("a" to 60000.toUShort())) }
    check("UShort if generic null") { ji_UShort(false, mapOf("a" to 60000.toUShort())) }
    check("UShort if any") { jj_UShort(true, 60000.toUShort()) }
    check("UShort if any null") { jj_UShort(true, null) }
    check("UShort when 0") { jw_UShort(0, mapOf("a" to 60000.toUShort()), 60000.toUShort()) }
    check("UShort when 1") { jw_UShort(1, mapOf("a" to 60000.toUShort()), 60000.toUShort()) }
    check("UShort when 2") { jw_UShort(2, mapOf("a" to 60000.toUShort()), 60000.toUShort()) }
    check("UShort when 3") { jw_UShort(3, mapOf("a" to 60000.toUShort()), 60000.toUShort()) }
    check("UShort when 4") { jw_UShort(4, mapOf("a" to 60000.toUShort()), 60000.toUShort()) }
    check("UShort try") { jt_UShort(mapOf("a" to 60000.toUShort())) }
    check("UShort member a") { G_UShort(Box(60000.toUShort()), null).a() }
    check("UShort member a null") { G_UShort(null, null).a() }
    check("UShort member s") { G_UShort(Box(60000.toUShort()), null).s() }
    check("UShort member s null") { G_UShort(null, null).s() }
    check("UShort member d") { G_UShort(Box(60000.toUShort()), null).d() }
    check("UShort member d null") { G_UShort(null, null).d() }
    check("VLong_get param") { rPar_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get param null") { rPar_VLong_get(null) }
    check("VLong_get val") { rVal_VLong_get() }
    check("VLong_get var") { rVar_VLong_get() }
    check("VLong_get prop") { rProp_VLong_get() }
    check("VLong_get call") { rCall_VLong_get(true) }
    check("VLong_get call null") { rCall_VLong_get(false) }
    check("VLong_get inlined param") { iPar_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get inlined prop") { iProp_VLong_get() }
    check("VLong_get inlined lib call") { iCall_VLong_get(true) }
    check("VLong_get inlined lib call null") { iCall_VLong_get(false) }
    check("VLong_get typedVal") { x_typedVal_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get typedVal null") { x_typedVal_VLong_get(null) }
    check("VLong_get val") { x_val_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get val null") { x_val_VLong_get(null) }
    check("VLong_get var") { x_var_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get var null") { x_var_VLong_get(null) }
    check("VLong_get elvis") { x_elvis_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get elvis null") { x_elvis_VLong_get(null) }
    check("VLong_get elvisOther") { x_elvisOther_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get elvisOther null") { x_elvisOther_VLong_get(null) }
    check("VLong_get elvisRet") { x_elvisRet_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get elvisRet null") { x_elvisRet_VLong_get(null) }
    check("VLong_get elvisThrow") { x_elvisThrow_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get elvisThrow null") { x_elvisThrow_VLong_get(null) }
    check("VLong_get any") { x_any_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get any null") { x_any_VLong_get(null) }
    check("VLong_get anyVal") { x_anyVal_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get anyVal null") { x_anyVal_VLong_get(null) }
    check("VLong_get generic") { x_generic_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get generic null") { x_generic_VLong_get(null) }
    check("VLong_get genericT") { x_genericT_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get genericT null") { x_genericT_VLong_get(null) }
    check("VLong_get list") { x_list_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get list null") { x_list_VLong_get(null) }
    check("VLong_get template") { x_template_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get template null") { x_template_VLong_get(null) }
    check("VLong_get smart") { x_smart_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get smart null") { x_smart_VLong_get(null) }
    check("VLong_get chainLet") { x_chainLet_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get chainLet null") { x_chainLet_VLong_get(null) }
    check("VLong_get chainLet2") { x_chainLet2_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get chainLet2 null") { x_chainLet2_VLong_get(null) }
    check("VLong_get eq") { x_eq_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get eq null") { x_eq_VLong_get(null) }
    check("VLong_get bang") { x_bang_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get bang null") { x_bang_VLong_get(null) }
    check("VLong_get ifv") { x_ifv_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get ifv null") { x_ifv_VLong_get(null) }
    check("VLong_get whenv") { x_whenv_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get whenv null") { x_whenv_VLong_get(null) }
    check("VLong_get tryv") { x_tryv_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get tryv null") { x_tryv_VLong_get(null) }
    check("VLong_get lam") { x_lam_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get lam null") { x_lam_VLong_get(null) }
    check("VLong_get vararg") { x_vararg_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get vararg null") { x_vararg_VLong_get(null) }
    check("VLong_get takeIf") { x_takeIf_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get takeIf null") { x_takeIf_VLong_get(null) }
    check("VLong_get box") { x_box_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get box null") { x_box_VLong_get(null) }
    check("VLong_get asQ") { x_asQ_VLong_get(mapOf("a" to VLong(4294967301L))) }
    check("VLong_get asQ null") { x_asQ_VLong_get(null) }
    check("VLong_idx param") { rPar_VLong_idx(listOf(VLong(4294967301L))) }
    check("VLong_idx param null") { rPar_VLong_idx(null) }
    check("VLong_idx val") { rVal_VLong_idx() }
    check("VLong_idx var") { rVar_VLong_idx() }
    check("VLong_idx prop") { rProp_VLong_idx() }
    check("VLong_idx call") { rCall_VLong_idx(true) }
    check("VLong_idx call null") { rCall_VLong_idx(false) }
    check("VLong_idx inlined param") { iPar_VLong_idx(listOf(VLong(4294967301L))) }
    check("VLong_idx inlined prop") { iProp_VLong_idx() }
    check("VLong_idx inlined lib call") { iCall_VLong_idx(true) }
    check("VLong_idx inlined lib call null") { iCall_VLong_idx(false) }
    check("VLong_first param") { rPar_VLong_first(listOf(VLong(4294967301L))) }
    check("VLong_first param null") { rPar_VLong_first(null) }
    check("VLong_first val") { rVal_VLong_first() }
    check("VLong_first var") { rVar_VLong_first() }
    check("VLong_first prop") { rProp_VLong_first() }
    check("VLong_first call") { rCall_VLong_first(true) }
    check("VLong_first call null") { rCall_VLong_first(false) }
    check("VLong_first inlined param") { iPar_VLong_first(listOf(VLong(4294967301L))) }
    check("VLong_first inlined prop") { iProp_VLong_first() }
    check("VLong_first inlined lib call") { iCall_VLong_first(true) }
    check("VLong_first inlined lib call null") { iCall_VLong_first(false) }
    check("VLong_item param") { rPar_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item param null") { rPar_VLong_item(null) }
    check("VLong_item val") { rVal_VLong_item() }
    check("VLong_item var") { rVar_VLong_item() }
    check("VLong_item prop") { rProp_VLong_item() }
    check("VLong_item call") { rCall_VLong_item(true) }
    check("VLong_item call null") { rCall_VLong_item(false) }
    check("VLong_item inlined param") { iPar_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item inlined prop") { iProp_VLong_item() }
    check("VLong_item inlined lib call") { iCall_VLong_item(true) }
    check("VLong_item inlined lib call null") { iCall_VLong_item(false) }
    check("VLong_item typedVal") { x_typedVal_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item typedVal null") { x_typedVal_VLong_item(null) }
    check("VLong_item val") { x_val_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item val null") { x_val_VLong_item(null) }
    check("VLong_item var") { x_var_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item var null") { x_var_VLong_item(null) }
    check("VLong_item elvis") { x_elvis_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item elvis null") { x_elvis_VLong_item(null) }
    check("VLong_item elvisOther") { x_elvisOther_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item elvisOther null") { x_elvisOther_VLong_item(null) }
    check("VLong_item elvisRet") { x_elvisRet_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item elvisRet null") { x_elvisRet_VLong_item(null) }
    check("VLong_item elvisThrow") { x_elvisThrow_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item elvisThrow null") { x_elvisThrow_VLong_item(null) }
    check("VLong_item any") { x_any_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item any null") { x_any_VLong_item(null) }
}
fun part900() {
    check("VLong_item anyVal") { x_anyVal_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item anyVal null") { x_anyVal_VLong_item(null) }
    check("VLong_item generic") { x_generic_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item generic null") { x_generic_VLong_item(null) }
    check("VLong_item genericT") { x_genericT_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item genericT null") { x_genericT_VLong_item(null) }
    check("VLong_item list") { x_list_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item list null") { x_list_VLong_item(null) }
    check("VLong_item template") { x_template_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item template null") { x_template_VLong_item(null) }
    check("VLong_item smart") { x_smart_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item smart null") { x_smart_VLong_item(null) }
    check("VLong_item chainLet") { x_chainLet_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item chainLet null") { x_chainLet_VLong_item(null) }
    check("VLong_item chainLet2") { x_chainLet2_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item chainLet2 null") { x_chainLet2_VLong_item(null) }
    check("VLong_item eq") { x_eq_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item eq null") { x_eq_VLong_item(null) }
    check("VLong_item bang") { x_bang_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item bang null") { x_bang_VLong_item(null) }
    check("VLong_item ifv") { x_ifv_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item ifv null") { x_ifv_VLong_item(null) }
    check("VLong_item whenv") { x_whenv_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item whenv null") { x_whenv_VLong_item(null) }
    check("VLong_item tryv") { x_tryv_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item tryv null") { x_tryv_VLong_item(null) }
    check("VLong_item lam") { x_lam_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item lam null") { x_lam_VLong_item(null) }
    check("VLong_item vararg") { x_vararg_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item vararg null") { x_vararg_VLong_item(null) }
    check("VLong_item takeIf") { x_takeIf_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item takeIf null") { x_takeIf_VLong_item(null) }
    check("VLong_item box") { x_box_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item box null") { x_box_VLong_item(null) }
    check("VLong_item asQ") { x_asQ_VLong_item(Box<VLong>(VLong(4294967301L))) }
    check("VLong_item asQ null") { x_asQ_VLong_item(null) }
    check("VLong_slot param") { rPar_VLong_slot(Box<VLong>(VLong(4294967301L))) }
    check("VLong_slot param null") { rPar_VLong_slot(null) }
    check("VLong_slot val") { rVal_VLong_slot() }
    check("VLong_slot var") { rVar_VLong_slot() }
    check("VLong_slot prop") { rProp_VLong_slot() }
    check("VLong_slot call") { rCall_VLong_slot(true) }
    check("VLong_slot call null") { rCall_VLong_slot(false) }
    check("VLong_slot inlined param") { iPar_VLong_slot(Box<VLong>(VLong(4294967301L))) }
    check("VLong_slot inlined prop") { iProp_VLong_slot() }
    check("VLong_slot inlined lib call") { iCall_VLong_slot(true) }
    check("VLong_slot inlined lib call null") { iCall_VLong_slot(false) }
    check("VLong_fn param") { rPar_VLong_fn(Box<VLong>(VLong(4294967301L))) }
    check("VLong_fn param null") { rPar_VLong_fn(null) }
    check("VLong_fn val") { rVal_VLong_fn() }
    check("VLong_fn var") { rVar_VLong_fn() }
    check("VLong_fn prop") { rProp_VLong_fn() }
    check("VLong_fn call") { rCall_VLong_fn(true) }
    check("VLong_fn call null") { rCall_VLong_fn(false) }
    check("VLong_fn inlined param") { iPar_VLong_fn(Box<VLong>(VLong(4294967301L))) }
    check("VLong_fn inlined prop") { iProp_VLong_fn() }
    check("VLong_fn inlined lib call") { iCall_VLong_fn(true) }
    check("VLong_fn inlined lib call null") { iCall_VLong_fn(false) }
    check("VLong_put param") { rPar_VLong_put(mutableMapOf("a" to VLong(4294967301L))) }
    check("VLong_put param null") { rPar_VLong_put(null) }
    check("VLong_put val") { rVal_VLong_put() }
    check("VLong_put var") { rVar_VLong_put() }
    check("VLong_put prop") { rProp_VLong_put() }
    check("VLong_put call") { rCall_VLong_put(true) }
    check("VLong_put call null") { rCall_VLong_put(false) }
    check("VLong_put inlined param") { iPar_VLong_put(mutableMapOf("a" to VLong(4294967301L))) }
    check("VLong_put inlined prop") { iProp_VLong_put() }
    check("VLong_put inlined lib call") { iCall_VLong_put(true) }
    check("VLong_put inlined lib call null") { iCall_VLong_put(false) }
    check("VLong ext on nullable") { vr_VLong(VLong(4294967301L)) }
    check("VLong ext on nullable null") { vr_VLong(null) }
    check("VLong let libId") { vl_VLong(VLong(4294967301L)) }
    check("VLong let libId null") { vl_VLong(null) }
    check("VLong let 1") { vh_VLong(VLong(4294967301L)) }
    check("VLong libGet") { lg_VLong(mapOf("a" to VLong(4294967301L))) }
    check("VLong libGet null") { lg_VLong(null) }
    check("VLong libOr") { lo_VLong(VLong(4294967301L)) }
    check("VLong libOr null") { lo_VLong(null) }
    check("VLong ?: same") { el_VLong_same(VLong(4294967301L)) }
    check("VLong ?: same null") { el_VLong_same(null) }
    check("VLong ?: txt") { el_VLong_txt(VLong(4294967301L)) }
    check("VLong ?: txt null") { el_VLong_txt(null) }
    check("VLong ?: lng") { el_VLong_lng(VLong(4294967301L)) }
    check("VLong ?: lng null") { el_VLong_lng(null) }
    check("VLong ?: dbl") { el_VLong_dbl(VLong(4294967301L)) }
    check("VLong ?: dbl null") { el_VLong_dbl(null) }
    check("VLong ?: int") { el_VLong_int(VLong(4294967301L)) }
    check("VLong ?: int null") { el_VLong_int(null) }
    check("VLong ?: bool") { el_VLong_bool(VLong(4294967301L)) }
    check("VLong ?: bool null") { el_VLong_bool(null) }
    check("VLong ?: null") { el_VLong_null(VLong(4294967301L)) }
    check("VLong ?: null null") { el_VLong_null(null) }
    check("VLong ?: list") { el_VLong_list(VLong(4294967301L)) }
    check("VLong ?: list null") { el_VLong_list(null) }
    check("VLong ?: en") { el_VLong_en(VLong(4294967301L)) }
    check("VLong ?: en null") { el_VLong_en(null) }
    check("VLong ?: nullable") { en_VLong(VLong(4294967301L), VLong(9L)) }
    check("VLong ?: nullable 2") { en_VLong(null, VLong(9L)) }
    check("VLong ?: nullable 3") { en_VLong(null, null) }
    check("VLong chain") { e3_VLong(null, VLong(4294967301L)) }
    check("VLong chain 2") { e3_VLong(null, null) }
    check("VLong ?: generic") { ega_VLong(null, mapOf("a" to VLong(4294967301L))) }
    check("VLong ?: generic 2") { ega_VLong(VLong(9L), mapOf("a" to VLong(4294967301L))) }
    check("VLong ?: smart") { esm_VLong(null, VLong(4294967301L)) }
    check("VLong ?: smart 2") { esm_VLong(VLong(9L), VLong(4294967301L)) }
    check("VLong is-smart ?:") { esa_VLong(VLong(4294967301L), null) }
    check("VLong is-smart ?: 2") { esa_VLong(null, VLong(4294967301L)) }
    check("VLong ?: return") { er_VLong(VLong(4294967301L)) }
    check("VLong ?: return null") { er_VLong(null) }
    check("VLong ?: throw") { et_VLong(VLong(4294967301L)) }
    check("VLong ?: throw null") { et_VLong(null) }
    check("VLong inlined ?:") { ei_VLong(null, VLong(4294967301L)) }
    check("VLong ?: run null") { ev_VLong(null) }
    check("VLong ?: takeIf") { ek_VLong(null) }
    check("VLong ?: takeIf 2") { ek_VLong(VLong(4294967301L)) }
    check("VLong !!") { eb_VLong(VLong(4294967301L)) }
    check("VLong !! null") { eb_VLong(null) }
    check("VLong !! generic") { ebg_VLong(mapOf("a" to VLong(4294967301L))) }
    check("VLong !! generic null") { ebg_VLong(mapOf()) }
    check("VLong !! inlined") { ebi_VLong(mapOf("a" to VLong(4294967301L))) }
    check("VLong as?") { ec_VLong(VLong(4294967301L)) }
    check("VLong as? miss") { ec_VLong(listOf(1)) }
    check("VLong as? ?:") { ece_VLong(VLong(4294967301L)) }
    check("VLong as? ?: miss") { ece_VLong(listOf(1)) }
    check("VLong if generic") { ji_VLong(true, mapOf("a" to VLong(4294967301L))) }
    check("VLong if generic null") { ji_VLong(false, mapOf("a" to VLong(4294967301L))) }
    check("VLong if any") { jj_VLong(true, VLong(4294967301L)) }
    check("VLong if any null") { jj_VLong(true, null) }
    check("VLong when 0") { jw_VLong(0, mapOf("a" to VLong(4294967301L)), VLong(4294967301L)) }
    check("VLong when 1") { jw_VLong(1, mapOf("a" to VLong(4294967301L)), VLong(4294967301L)) }
    check("VLong when 2") { jw_VLong(2, mapOf("a" to VLong(4294967301L)), VLong(4294967301L)) }
    check("VLong when 3") { jw_VLong(3, mapOf("a" to VLong(4294967301L)), VLong(4294967301L)) }
    check("VLong when 4") { jw_VLong(4, mapOf("a" to VLong(4294967301L)), VLong(4294967301L)) }
    check("VLong try") { jt_VLong(mapOf("a" to VLong(4294967301L))) }
    check("VLong member a") { G_VLong(Box(VLong(4294967301L)), null).a() }
    check("VLong member a null") { G_VLong(null, null).a() }
    check("VLong member s") { G_VLong(Box(VLong(4294967301L)), null).s() }
    check("VLong member s null") { G_VLong(null, null).s() }
    check("VLong member d") { G_VLong(Box(VLong(4294967301L)), null).d() }
    check("VLong member d null") { G_VLong(null, null).d() }
    check("Short gen safe") { gs(Box<Short>(500.toShort())) }
    check("Short gen safe null") { gs<Short>(null) }
    check("Short gen elvis") { ge<Short>(null, 500.toShort()) }
    check("Short gen def") { gd(null, 500.toShort()) }
    check("Double gen safe") { gs(Box<Double>(1.25e100)) }
    check("Double gen safe null") { gs<Double>(null) }
    check("Double gen elvis") { ge<Double>(null, 1.25e100) }
    check("Double gen def") { gd(null, 1.25e100) }
    check("UShort gen safe") { gs(Box<UShort>(60000.toUShort())) }
    check("UShort gen safe null") { gs<UShort>(null) }
}
fun part1050() {
    check("UShort gen elvis") { ge<UShort>(null, 60000.toUShort()) }
    check("UShort gen def") { gd(null, 60000.toUShort()) }
    check("VLong gen safe") { gs(Box<VLong>(VLong(4294967301L))) }
    check("VLong gen safe null") { gs<VLong>(null) }
    check("VLong gen elvis") { ge<VLong>(null, VLong(4294967301L)) }
    check("VLong gen def") { gd(null, VLong(4294967301L)) }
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
