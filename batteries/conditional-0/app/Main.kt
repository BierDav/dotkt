val p_Byte_get: Map<String, Byte>? = mapOf("a" to 5.toByte())
var q_Byte_get: Map<String, Byte>? = mapOf("a" to 5.toByte())
fun c_Byte_get(o: Boolean): Map<String, Byte>? = if (o) mapOf("a" to 5.toByte()) else null
fun rPar_Byte_get(m: Map<String, Byte>?): Byte? = m?.get("a")
fun rVal_Byte_get(): Byte? { val m: Map<String, Byte>? = c_Byte_get(true); return m?.get("a") }
fun rVar_Byte_get(): Byte? { var m: Map<String, Byte>? = null; m = c_Byte_get(true); return m?.get("a") }
fun rProp_Byte_get(): Byte? = p_Byte_get?.get("a")
fun rCall_Byte_get(o: Boolean): Byte? = c_Byte_get(o)?.get("a")
fun iPar_Byte_get(m: Map<String, Byte>?): Byte? = run { m?.get("a") }
fun iProp_Byte_get(): Byte? = run { p_Byte_get?.get("a") }
fun iCall_Byte_get(o: Boolean): Byte? = libRun { c_Byte_get(o)?.get("a") }
fun x_typedVal_Byte_get(m: Map<String, Byte>?): Byte? { val r: Byte? = m?.get("a"); return r }
fun x_val_Byte_get(m: Map<String, Byte>?): Byte? { val r = m?.get("a"); return r }
fun x_var_Byte_get(m: Map<String, Byte>?): Byte? { var r: Byte? = null; r = m?.get("a"); return r }
fun x_elvis_Byte_get(m: Map<String, Byte>?): Byte = m?.get("a") ?: 9.toByte()
fun x_elvisOther_Byte_get(m: Map<String, Byte>?): Any = m?.get("a") ?: "none"
fun x_elvisRet_Byte_get(m: Map<String, Byte>?): Any { val r = m?.get("a") ?: return "ret"; return r }
fun x_elvisThrow_Byte_get(m: Map<String, Byte>?): Any = m?.get("a") ?: throw IllegalStateException()
fun x_any_Byte_get(m: Map<String, Byte>?): Any? = m?.get("a")
fun x_anyVal_Byte_get(m: Map<String, Byte>?): Any? { val r: Any? = m?.get("a"); return r }
fun x_generic_Byte_get(m: Map<String, Byte>?): Any? = libId(m?.get("a"))
fun x_genericT_Byte_get(m: Map<String, Byte>?): Byte? = libId<Byte>(m?.get("a"))
fun x_list_Byte_get(m: Map<String, Byte>?): Any? = listOf(m?.get("a"))
fun x_template_Byte_get(m: Map<String, Byte>?): String = "<${m?.get("a") == null}>"
fun x_smart_Byte_get(m: Map<String, Byte>?): Any? { val r = m?.get("a"); if (r != null) { val s: Byte = r; return s }; return "none" }
fun x_chainLet_Byte_get(m: Map<String, Byte>?): Any? = m?.get("a")?.let { libId(it) }
fun x_chainLet2_Byte_get(m: Map<String, Byte>?): Byte? = m?.get("a")?.let { x -> m?.get("a")?.let { x } }
fun x_eq_Byte_get(m: Map<String, Byte>?): Boolean = m?.get("a") == 5.toByte()
fun x_bang_Byte_get(m: Map<String, Byte>?): Byte = m?.get("a")!!
fun x_ifv_Byte_get(m: Map<String, Byte>?): Byte? = if (m === null) null else m?.get("a")
fun x_whenv_Byte_get(m: Map<String, Byte>?): Any? = when (val r = m?.get("a")) { null -> "none"; 5.toByte() -> r; else -> "other" }
fun x_tryv_Byte_get(m: Map<String, Byte>?): Byte? = try { m?.get("a") } finally { }
fun x_lam_Byte_get(m: Map<String, Byte>?): Any? { val f = { m?.get("a") }; return f() }
fun x_vararg_Byte_get(m: Map<String, Byte>?): Any? = listOf<Byte?>(9.toByte(), m?.get("a"))
fun x_takeIf_Byte_get(m: Map<String, Byte>?): Byte? = m?.get("a")?.takeIf { it == 5.toByte() }
fun x_box_Byte_get(m: Map<String, Byte>?): Any? = Box(m?.get("a")).item
fun x_asQ_Byte_get(m: Map<String, Byte>?): Any? = (m?.get("a") as Any?) as? Byte
fun x_text_Byte_get(m: Map<String, Byte>?): String = "<${m?.get("a") ?: "none"}>"
fun x_arith_Byte_get(m: Map<String, Byte>?): Any? { val r = m?.get("a") ?: 9.toByte(); return r+1 }
fun x_arithSmart_Byte_get(m: Map<String, Byte>?): Any? { val r = m?.get("a"); return if (r != null) r+1 else null }
val p_Byte_idx: List<Byte>? = listOf(5.toByte())
var q_Byte_idx: List<Byte>? = listOf(5.toByte())
fun c_Byte_idx(o: Boolean): List<Byte>? = if (o) listOf(5.toByte()) else null
fun rPar_Byte_idx(m: List<Byte>?): Byte? = m?.getOrNull(0)
fun rVal_Byte_idx(): Byte? { val m: List<Byte>? = c_Byte_idx(true); return m?.getOrNull(0) }
fun rVar_Byte_idx(): Byte? { var m: List<Byte>? = null; m = c_Byte_idx(true); return m?.getOrNull(0) }
fun rProp_Byte_idx(): Byte? = p_Byte_idx?.getOrNull(0)
fun rCall_Byte_idx(o: Boolean): Byte? = c_Byte_idx(o)?.getOrNull(0)
fun iPar_Byte_idx(m: List<Byte>?): Byte? = run { m?.getOrNull(0) }
fun iProp_Byte_idx(): Byte? = run { p_Byte_idx?.getOrNull(0) }
fun iCall_Byte_idx(o: Boolean): Byte? = libRun { c_Byte_idx(o)?.getOrNull(0) }
val p_Byte_first: List<Byte>? = listOf(5.toByte())
var q_Byte_first: List<Byte>? = listOf(5.toByte())
fun c_Byte_first(o: Boolean): List<Byte>? = if (o) listOf(5.toByte()) else null
fun rPar_Byte_first(m: List<Byte>?): Byte? = m?.firstOrNull()
fun rVal_Byte_first(): Byte? { val m: List<Byte>? = c_Byte_first(true); return m?.firstOrNull() }
fun rVar_Byte_first(): Byte? { var m: List<Byte>? = null; m = c_Byte_first(true); return m?.firstOrNull() }
fun rProp_Byte_first(): Byte? = p_Byte_first?.firstOrNull()
fun rCall_Byte_first(o: Boolean): Byte? = c_Byte_first(o)?.firstOrNull()
fun iPar_Byte_first(m: List<Byte>?): Byte? = run { m?.firstOrNull() }
fun iProp_Byte_first(): Byte? = run { p_Byte_first?.firstOrNull() }
fun iCall_Byte_first(o: Boolean): Byte? = libRun { c_Byte_first(o)?.firstOrNull() }
val p_Byte_item: Box<Byte>? = Box<Byte>(5.toByte())
var q_Byte_item: Box<Byte>? = Box<Byte>(5.toByte())
fun c_Byte_item(o: Boolean): Box<Byte>? = if (o) Box<Byte>(5.toByte()) else null
fun rPar_Byte_item(m: Box<Byte>?): Byte? = m?.item
fun rVal_Byte_item(): Byte? { val m: Box<Byte>? = c_Byte_item(true); return m?.item }
fun rVar_Byte_item(): Byte? { var m: Box<Byte>? = null; m = c_Byte_item(true); return m?.item }
fun rProp_Byte_item(): Byte? = p_Byte_item?.item
fun rCall_Byte_item(o: Boolean): Byte? = c_Byte_item(o)?.item
fun iPar_Byte_item(m: Box<Byte>?): Byte? = run { m?.item }
fun iProp_Byte_item(): Byte? = run { p_Byte_item?.item }
fun iCall_Byte_item(o: Boolean): Byte? = libRun { c_Byte_item(o)?.item }
fun x_typedVal_Byte_item(m: Box<Byte>?): Byte? { val r: Byte? = m?.item; return r }
fun x_val_Byte_item(m: Box<Byte>?): Byte? { val r = m?.item; return r }
fun x_var_Byte_item(m: Box<Byte>?): Byte? { var r: Byte? = null; r = m?.item; return r }
fun x_elvis_Byte_item(m: Box<Byte>?): Byte = m?.item ?: 9.toByte()
fun x_elvisOther_Byte_item(m: Box<Byte>?): Any = m?.item ?: "none"
fun x_elvisRet_Byte_item(m: Box<Byte>?): Any { val r = m?.item ?: return "ret"; return r }
fun x_elvisThrow_Byte_item(m: Box<Byte>?): Any = m?.item ?: throw IllegalStateException()
fun x_any_Byte_item(m: Box<Byte>?): Any? = m?.item
fun x_anyVal_Byte_item(m: Box<Byte>?): Any? { val r: Any? = m?.item; return r }
fun x_generic_Byte_item(m: Box<Byte>?): Any? = libId(m?.item)
fun x_genericT_Byte_item(m: Box<Byte>?): Byte? = libId<Byte>(m?.item)
fun x_list_Byte_item(m: Box<Byte>?): Any? = listOf(m?.item)
fun x_template_Byte_item(m: Box<Byte>?): String = "<${m?.item == null}>"
fun x_smart_Byte_item(m: Box<Byte>?): Any? { val r = m?.item; if (r != null) { val s: Byte = r; return s }; return "none" }
fun x_chainLet_Byte_item(m: Box<Byte>?): Any? = m?.item?.let { libId(it) }
fun x_chainLet2_Byte_item(m: Box<Byte>?): Byte? = m?.item?.let { x -> m?.item?.let { x } }
fun x_eq_Byte_item(m: Box<Byte>?): Boolean = m?.item == 5.toByte()
fun x_bang_Byte_item(m: Box<Byte>?): Byte = m?.item!!
fun x_ifv_Byte_item(m: Box<Byte>?): Byte? = if (m === null) null else m?.item
fun x_whenv_Byte_item(m: Box<Byte>?): Any? = when (val r = m?.item) { null -> "none"; 5.toByte() -> r; else -> "other" }
fun x_tryv_Byte_item(m: Box<Byte>?): Byte? = try { m?.item } finally { }
fun x_lam_Byte_item(m: Box<Byte>?): Any? { val f = { m?.item }; return f() }
fun x_vararg_Byte_item(m: Box<Byte>?): Any? = listOf<Byte?>(9.toByte(), m?.item)
fun x_takeIf_Byte_item(m: Box<Byte>?): Byte? = m?.item?.takeIf { it == 5.toByte() }
fun x_box_Byte_item(m: Box<Byte>?): Any? = Box(m?.item).item
fun x_asQ_Byte_item(m: Box<Byte>?): Any? = (m?.item as Any?) as? Byte
fun x_text_Byte_item(m: Box<Byte>?): String = "<${m?.item ?: "none"}>"
fun x_arith_Byte_item(m: Box<Byte>?): Any? { val r = m?.item ?: 9.toByte(); return r+1 }
fun x_arithSmart_Byte_item(m: Box<Byte>?): Any? { val r = m?.item; return if (r != null) r+1 else null }
val p_Byte_slot: Box<Byte>? = Box<Byte>(5.toByte())
var q_Byte_slot: Box<Byte>? = Box<Byte>(5.toByte())
fun c_Byte_slot(o: Boolean): Box<Byte>? = if (o) Box<Byte>(5.toByte()) else null
fun rPar_Byte_slot(m: Box<Byte>?): Byte? = m?.slot
fun rVal_Byte_slot(): Byte? { val m: Box<Byte>? = c_Byte_slot(true); return m?.slot }
fun rVar_Byte_slot(): Byte? { var m: Box<Byte>? = null; m = c_Byte_slot(true); return m?.slot }
fun rProp_Byte_slot(): Byte? = p_Byte_slot?.slot
fun rCall_Byte_slot(o: Boolean): Byte? = c_Byte_slot(o)?.slot
fun iPar_Byte_slot(m: Box<Byte>?): Byte? = run { m?.slot }
fun iProp_Byte_slot(): Byte? = run { p_Byte_slot?.slot }
fun iCall_Byte_slot(o: Boolean): Byte? = libRun { c_Byte_slot(o)?.slot }
val p_Byte_fn: Box<Byte>? = Box<Byte>(5.toByte())
var q_Byte_fn: Box<Byte>? = Box<Byte>(5.toByte())
fun c_Byte_fn(o: Boolean): Box<Byte>? = if (o) Box<Byte>(5.toByte()) else null
fun rPar_Byte_fn(m: Box<Byte>?): Byte? = m?.get()
fun rVal_Byte_fn(): Byte? { val m: Box<Byte>? = c_Byte_fn(true); return m?.get() }
fun rVar_Byte_fn(): Byte? { var m: Box<Byte>? = null; m = c_Byte_fn(true); return m?.get() }
fun rProp_Byte_fn(): Byte? = p_Byte_fn?.get()
fun rCall_Byte_fn(o: Boolean): Byte? = c_Byte_fn(o)?.get()
fun iPar_Byte_fn(m: Box<Byte>?): Byte? = run { m?.get() }
fun iProp_Byte_fn(): Byte? = run { p_Byte_fn?.get() }
fun iCall_Byte_fn(o: Boolean): Byte? = libRun { c_Byte_fn(o)?.get() }
val p_Byte_put: MutableMap<String, Byte>? = mutableMapOf("a" to 5.toByte())
var q_Byte_put: MutableMap<String, Byte>? = mutableMapOf("a" to 5.toByte())
fun c_Byte_put(o: Boolean): MutableMap<String, Byte>? = if (o) mutableMapOf("a" to 5.toByte()) else null
fun rPar_Byte_put(m: MutableMap<String, Byte>?): Byte? = m?.put("a", 9.toByte())
fun rVal_Byte_put(): Byte? { val m: MutableMap<String, Byte>? = c_Byte_put(true); return m?.put("a", 9.toByte()) }
fun rVar_Byte_put(): Byte? { var m: MutableMap<String, Byte>? = null; m = c_Byte_put(true); return m?.put("a", 9.toByte()) }
fun rProp_Byte_put(): Byte? = p_Byte_put?.put("a", 9.toByte())
fun rCall_Byte_put(o: Boolean): Byte? = c_Byte_put(o)?.put("a", 9.toByte())
fun iPar_Byte_put(m: MutableMap<String, Byte>?): Byte? = run { m?.put("a", 9.toByte()) }
fun iProp_Byte_put(): Byte? = run { p_Byte_put?.put("a", 9.toByte()) }
fun iCall_Byte_put(o: Boolean): Byte? = libRun { c_Byte_put(o)?.put("a", 9.toByte()) }
fun <R> Byte_ext(x: R): R? = x
fun Byte.e_Byte(): Byte? = libId(this)
fun vr_Byte(a: Byte?): Byte? = a?.e_Byte()
fun vl_Byte(a: Byte?): Byte? = a?.let { libId(it) }
fun vh_Byte(a: Byte?): Int? = a?.let { 1 }
fun lg_Byte(m: Map<String, Byte>?): Byte? = libGet(m, "a")
fun lo_Byte(a: Byte?): Byte = a.libOr { 9.toByte() }
fun el_Byte_same(a: Byte?): Any? = a ?: 9.toByte()
fun el_Byte_txt(a: Byte?): Any? = a ?: "none"
fun el_Byte_lng(a: Byte?): Any? = a ?: 4294967296L
fun el_Byte_dbl(a: Byte?): Any? = a ?: 1.5
fun el_Byte_int(a: Byte?): Any? = a ?: 7
fun el_Byte_bool(a: Byte?): Any? = a ?: true
fun el_Byte_null(a: Byte?): Any? = a ?: null
fun el_Byte_list(a: Byte?): Any? = a ?: listOf(1)
fun el_Byte_en(a: Byte?): Any? = a ?: Level.A
fun en_Byte(a: Byte?, b: Byte?): Byte? = a ?: b
fun e3_Byte(a: Byte?, b: Byte?): Byte = a ?: b ?: 9.toByte()
fun ega_Byte(a: Byte?, m: Map<String, Byte>): Byte? = a ?: m["a"]
fun esm_Byte(a: Byte?, b: Byte?): Byte { if (b != null) return a ?: b; return 9.toByte() }
fun esa_Byte(a: Any?, b: Byte?): Any? = if (a is Byte?) a ?: b else 1
fun er_Byte(a: Byte?): Any? { val x = a ?: return "r"; return x }
fun et_Byte(a: Byte?): Byte = a ?: throw IllegalStateException()
fun ei_Byte(a: Byte?, b: Byte?): Any? = libId(run { a ?: b })
fun ev_Byte(a: Byte?): Byte? = a ?: run { null }
fun ek_Byte(a: Byte?): Byte? = a ?: 9.toByte().takeIf { it == 5.toByte() }
fun eb_Byte(a: Byte?): Byte = a!!
fun ebg_Byte(m: Map<String, Byte>): Byte = m["a"]!!
fun ebi_Byte(m: Map<String, Byte>): Any? = run { m["a"]!! }
fun ec_Byte(a: Any?): Byte? = a as? Byte
fun ece_Byte(a: Any?): Any = a as? Byte ?: "none"
fun ji_Byte(c: Boolean, m: Map<String, Byte>): Byte? = if (c) m["a"] else null
fun jj_Byte(c: Boolean, a: Byte?): Any? = if (c) a else "none"
fun jw_Byte(c: Int, m: Map<String, Byte>, a: Byte?): Any? = run { when (c) { 0 -> m["a"]; 1 -> a; 2 -> 9.toByte(); 3 -> null; else -> "t" } }
fun jt_Byte(m: Map<String, Byte>): Byte? = try { m["a"] } catch (e: Exception) { null }
class G_Byte(val b: Box<Byte>?, var n: Byte?) { fun a(): Byte? = b?.item; fun s(): Byte? = n ?: b?.item; fun d() = b?.orElse(9.toByte()) }
val p_Float_get: Map<String, Float>? = mapOf("a" to 2.5f)
var q_Float_get: Map<String, Float>? = mapOf("a" to 2.5f)
fun c_Float_get(o: Boolean): Map<String, Float>? = if (o) mapOf("a" to 2.5f) else null
fun rPar_Float_get(m: Map<String, Float>?): Float? = m?.get("a")
fun rVal_Float_get(): Float? { val m: Map<String, Float>? = c_Float_get(true); return m?.get("a") }
fun rVar_Float_get(): Float? { var m: Map<String, Float>? = null; m = c_Float_get(true); return m?.get("a") }
fun rProp_Float_get(): Float? = p_Float_get?.get("a")
fun rCall_Float_get(o: Boolean): Float? = c_Float_get(o)?.get("a")
fun iPar_Float_get(m: Map<String, Float>?): Float? = run { m?.get("a") }
fun iProp_Float_get(): Float? = run { p_Float_get?.get("a") }
fun iCall_Float_get(o: Boolean): Float? = libRun { c_Float_get(o)?.get("a") }
fun x_typedVal_Float_get(m: Map<String, Float>?): Float? { val r: Float? = m?.get("a"); return r }
fun x_val_Float_get(m: Map<String, Float>?): Float? { val r = m?.get("a"); return r }
fun x_var_Float_get(m: Map<String, Float>?): Float? { var r: Float? = null; r = m?.get("a"); return r }
fun x_elvis_Float_get(m: Map<String, Float>?): Float = m?.get("a") ?: 7.5f
fun x_elvisOther_Float_get(m: Map<String, Float>?): Any = m?.get("a") ?: "none"
fun x_elvisRet_Float_get(m: Map<String, Float>?): Any { val r = m?.get("a") ?: return "ret"; return r }
fun x_elvisThrow_Float_get(m: Map<String, Float>?): Any = m?.get("a") ?: throw IllegalStateException()
fun x_any_Float_get(m: Map<String, Float>?): Any? = m?.get("a")
fun x_anyVal_Float_get(m: Map<String, Float>?): Any? { val r: Any? = m?.get("a"); return r }
fun x_generic_Float_get(m: Map<String, Float>?): Any? = libId(m?.get("a"))
fun x_genericT_Float_get(m: Map<String, Float>?): Float? = libId<Float>(m?.get("a"))
fun x_list_Float_get(m: Map<String, Float>?): Any? = listOf(m?.get("a"))
fun x_template_Float_get(m: Map<String, Float>?): String = "<${m?.get("a") == null}>"
fun x_smart_Float_get(m: Map<String, Float>?): Any? { val r = m?.get("a"); if (r != null) { val s: Float = r; return s }; return "none" }
fun x_chainLet_Float_get(m: Map<String, Float>?): Any? = m?.get("a")?.let { libId(it) }
fun x_chainLet2_Float_get(m: Map<String, Float>?): Float? = m?.get("a")?.let { x -> m?.get("a")?.let { x } }
fun x_eq_Float_get(m: Map<String, Float>?): Boolean = m?.get("a") == 2.5f
fun x_bang_Float_get(m: Map<String, Float>?): Float = m?.get("a")!!
fun x_ifv_Float_get(m: Map<String, Float>?): Float? = if (m === null) null else m?.get("a")
fun x_whenv_Float_get(m: Map<String, Float>?): Any? = when (val r = m?.get("a")) { null -> "none"; 2.5f -> r; else -> "other" }
fun x_tryv_Float_get(m: Map<String, Float>?): Float? = try { m?.get("a") } finally { }
fun x_lam_Float_get(m: Map<String, Float>?): Any? { val f = { m?.get("a") }; return f() }
fun x_vararg_Float_get(m: Map<String, Float>?): Any? = listOf<Float?>(7.5f, m?.get("a"))
fun x_takeIf_Float_get(m: Map<String, Float>?): Float? = m?.get("a")?.takeIf { it == 2.5f }
fun x_box_Float_get(m: Map<String, Float>?): Any? = Box(m?.get("a")).item
fun x_asQ_Float_get(m: Map<String, Float>?): Any? = (m?.get("a") as Any?) as? Float
fun x_arith_Float_get(m: Map<String, Float>?): Any? { val r = m?.get("a") ?: 7.5f; return r*2 }
fun x_arithSmart_Float_get(m: Map<String, Float>?): Any? { val r = m?.get("a"); return if (r != null) r*2 else null }
val p_Float_idx: List<Float>? = listOf(2.5f)
var q_Float_idx: List<Float>? = listOf(2.5f)
fun c_Float_idx(o: Boolean): List<Float>? = if (o) listOf(2.5f) else null
fun rPar_Float_idx(m: List<Float>?): Float? = m?.getOrNull(0)
fun rVal_Float_idx(): Float? { val m: List<Float>? = c_Float_idx(true); return m?.getOrNull(0) }
fun rVar_Float_idx(): Float? { var m: List<Float>? = null; m = c_Float_idx(true); return m?.getOrNull(0) }
fun rProp_Float_idx(): Float? = p_Float_idx?.getOrNull(0)
fun rCall_Float_idx(o: Boolean): Float? = c_Float_idx(o)?.getOrNull(0)
fun iPar_Float_idx(m: List<Float>?): Float? = run { m?.getOrNull(0) }
fun iProp_Float_idx(): Float? = run { p_Float_idx?.getOrNull(0) }
fun iCall_Float_idx(o: Boolean): Float? = libRun { c_Float_idx(o)?.getOrNull(0) }
val p_Float_first: List<Float>? = listOf(2.5f)
var q_Float_first: List<Float>? = listOf(2.5f)
fun c_Float_first(o: Boolean): List<Float>? = if (o) listOf(2.5f) else null
fun rPar_Float_first(m: List<Float>?): Float? = m?.firstOrNull()
fun rVal_Float_first(): Float? { val m: List<Float>? = c_Float_first(true); return m?.firstOrNull() }
fun rVar_Float_first(): Float? { var m: List<Float>? = null; m = c_Float_first(true); return m?.firstOrNull() }
fun rProp_Float_first(): Float? = p_Float_first?.firstOrNull()
fun rCall_Float_first(o: Boolean): Float? = c_Float_first(o)?.firstOrNull()
fun iPar_Float_first(m: List<Float>?): Float? = run { m?.firstOrNull() }
fun iProp_Float_first(): Float? = run { p_Float_first?.firstOrNull() }
fun iCall_Float_first(o: Boolean): Float? = libRun { c_Float_first(o)?.firstOrNull() }
val p_Float_item: Box<Float>? = Box<Float>(2.5f)
var q_Float_item: Box<Float>? = Box<Float>(2.5f)
fun c_Float_item(o: Boolean): Box<Float>? = if (o) Box<Float>(2.5f) else null
fun rPar_Float_item(m: Box<Float>?): Float? = m?.item
fun rVal_Float_item(): Float? { val m: Box<Float>? = c_Float_item(true); return m?.item }
fun rVar_Float_item(): Float? { var m: Box<Float>? = null; m = c_Float_item(true); return m?.item }
fun rProp_Float_item(): Float? = p_Float_item?.item
fun rCall_Float_item(o: Boolean): Float? = c_Float_item(o)?.item
fun iPar_Float_item(m: Box<Float>?): Float? = run { m?.item }
fun iProp_Float_item(): Float? = run { p_Float_item?.item }
fun iCall_Float_item(o: Boolean): Float? = libRun { c_Float_item(o)?.item }
fun x_typedVal_Float_item(m: Box<Float>?): Float? { val r: Float? = m?.item; return r }
fun x_val_Float_item(m: Box<Float>?): Float? { val r = m?.item; return r }
fun x_var_Float_item(m: Box<Float>?): Float? { var r: Float? = null; r = m?.item; return r }
fun x_elvis_Float_item(m: Box<Float>?): Float = m?.item ?: 7.5f
fun x_elvisOther_Float_item(m: Box<Float>?): Any = m?.item ?: "none"
fun x_elvisRet_Float_item(m: Box<Float>?): Any { val r = m?.item ?: return "ret"; return r }
fun x_elvisThrow_Float_item(m: Box<Float>?): Any = m?.item ?: throw IllegalStateException()
fun x_any_Float_item(m: Box<Float>?): Any? = m?.item
fun x_anyVal_Float_item(m: Box<Float>?): Any? { val r: Any? = m?.item; return r }
fun x_generic_Float_item(m: Box<Float>?): Any? = libId(m?.item)
fun x_genericT_Float_item(m: Box<Float>?): Float? = libId<Float>(m?.item)
fun x_list_Float_item(m: Box<Float>?): Any? = listOf(m?.item)
fun x_template_Float_item(m: Box<Float>?): String = "<${m?.item == null}>"
fun x_smart_Float_item(m: Box<Float>?): Any? { val r = m?.item; if (r != null) { val s: Float = r; return s }; return "none" }
fun x_chainLet_Float_item(m: Box<Float>?): Any? = m?.item?.let { libId(it) }
fun x_chainLet2_Float_item(m: Box<Float>?): Float? = m?.item?.let { x -> m?.item?.let { x } }
fun x_eq_Float_item(m: Box<Float>?): Boolean = m?.item == 2.5f
fun x_bang_Float_item(m: Box<Float>?): Float = m?.item!!
fun x_ifv_Float_item(m: Box<Float>?): Float? = if (m === null) null else m?.item
fun x_whenv_Float_item(m: Box<Float>?): Any? = when (val r = m?.item) { null -> "none"; 2.5f -> r; else -> "other" }
fun x_tryv_Float_item(m: Box<Float>?): Float? = try { m?.item } finally { }
fun x_lam_Float_item(m: Box<Float>?): Any? { val f = { m?.item }; return f() }
fun x_vararg_Float_item(m: Box<Float>?): Any? = listOf<Float?>(7.5f, m?.item)
fun x_takeIf_Float_item(m: Box<Float>?): Float? = m?.item?.takeIf { it == 2.5f }
fun x_box_Float_item(m: Box<Float>?): Any? = Box(m?.item).item
fun x_asQ_Float_item(m: Box<Float>?): Any? = (m?.item as Any?) as? Float
fun x_arith_Float_item(m: Box<Float>?): Any? { val r = m?.item ?: 7.5f; return r*2 }
fun x_arithSmart_Float_item(m: Box<Float>?): Any? { val r = m?.item; return if (r != null) r*2 else null }
val p_Float_slot: Box<Float>? = Box<Float>(2.5f)
var q_Float_slot: Box<Float>? = Box<Float>(2.5f)
fun c_Float_slot(o: Boolean): Box<Float>? = if (o) Box<Float>(2.5f) else null
fun rPar_Float_slot(m: Box<Float>?): Float? = m?.slot
fun rVal_Float_slot(): Float? { val m: Box<Float>? = c_Float_slot(true); return m?.slot }
fun rVar_Float_slot(): Float? { var m: Box<Float>? = null; m = c_Float_slot(true); return m?.slot }
fun rProp_Float_slot(): Float? = p_Float_slot?.slot
fun rCall_Float_slot(o: Boolean): Float? = c_Float_slot(o)?.slot
fun iPar_Float_slot(m: Box<Float>?): Float? = run { m?.slot }
fun iProp_Float_slot(): Float? = run { p_Float_slot?.slot }
fun iCall_Float_slot(o: Boolean): Float? = libRun { c_Float_slot(o)?.slot }
val p_Float_fn: Box<Float>? = Box<Float>(2.5f)
var q_Float_fn: Box<Float>? = Box<Float>(2.5f)
fun c_Float_fn(o: Boolean): Box<Float>? = if (o) Box<Float>(2.5f) else null
fun rPar_Float_fn(m: Box<Float>?): Float? = m?.get()
fun rVal_Float_fn(): Float? { val m: Box<Float>? = c_Float_fn(true); return m?.get() }
fun rVar_Float_fn(): Float? { var m: Box<Float>? = null; m = c_Float_fn(true); return m?.get() }
fun rProp_Float_fn(): Float? = p_Float_fn?.get()
fun rCall_Float_fn(o: Boolean): Float? = c_Float_fn(o)?.get()
fun iPar_Float_fn(m: Box<Float>?): Float? = run { m?.get() }
fun iProp_Float_fn(): Float? = run { p_Float_fn?.get() }
fun iCall_Float_fn(o: Boolean): Float? = libRun { c_Float_fn(o)?.get() }
val p_Float_put: MutableMap<String, Float>? = mutableMapOf("a" to 2.5f)
var q_Float_put: MutableMap<String, Float>? = mutableMapOf("a" to 2.5f)
fun c_Float_put(o: Boolean): MutableMap<String, Float>? = if (o) mutableMapOf("a" to 2.5f) else null
fun rPar_Float_put(m: MutableMap<String, Float>?): Float? = m?.put("a", 7.5f)
fun rVal_Float_put(): Float? { val m: MutableMap<String, Float>? = c_Float_put(true); return m?.put("a", 7.5f) }
fun rVar_Float_put(): Float? { var m: MutableMap<String, Float>? = null; m = c_Float_put(true); return m?.put("a", 7.5f) }
fun rProp_Float_put(): Float? = p_Float_put?.put("a", 7.5f)
fun rCall_Float_put(o: Boolean): Float? = c_Float_put(o)?.put("a", 7.5f)
fun iPar_Float_put(m: MutableMap<String, Float>?): Float? = run { m?.put("a", 7.5f) }
fun iProp_Float_put(): Float? = run { p_Float_put?.put("a", 7.5f) }
fun iCall_Float_put(o: Boolean): Float? = libRun { c_Float_put(o)?.put("a", 7.5f) }
fun <R> Float_ext(x: R): R? = x
fun Float.e_Float(): Float? = libId(this)
fun vr_Float(a: Float?): Float? = a?.e_Float()
fun vl_Float(a: Float?): Float? = a?.let { libId(it) }
fun vh_Float(a: Float?): Int? = a?.let { 1 }
fun lg_Float(m: Map<String, Float>?): Float? = libGet(m, "a")
fun lo_Float(a: Float?): Float = a.libOr { 7.5f }
fun el_Float_same(a: Float?): Any? = a ?: 7.5f
fun el_Float_txt(a: Float?): Any? = a ?: "none"
fun el_Float_lng(a: Float?): Any? = a ?: 4294967296L
fun el_Float_dbl(a: Float?): Any? = a ?: 1.5
fun el_Float_int(a: Float?): Any? = a ?: 7
fun el_Float_bool(a: Float?): Any? = a ?: true
fun el_Float_null(a: Float?): Any? = a ?: null
fun el_Float_list(a: Float?): Any? = a ?: listOf(1)
fun el_Float_en(a: Float?): Any? = a ?: Level.A
fun en_Float(a: Float?, b: Float?): Float? = a ?: b
fun e3_Float(a: Float?, b: Float?): Float = a ?: b ?: 7.5f
fun ega_Float(a: Float?, m: Map<String, Float>): Float? = a ?: m["a"]
fun esm_Float(a: Float?, b: Float?): Float { if (b != null) return a ?: b; return 7.5f }
fun esa_Float(a: Any?, b: Float?): Any? = if (a is Float?) a ?: b else 1
fun er_Float(a: Float?): Any? { val x = a ?: return "r"; return x }
fun et_Float(a: Float?): Float = a ?: throw IllegalStateException()
fun ei_Float(a: Float?, b: Float?): Any? = libId(run { a ?: b })
fun ev_Float(a: Float?): Float? = a ?: run { null }
fun ek_Float(a: Float?): Float? = a ?: 7.5f.takeIf { it == 2.5f }
fun eb_Float(a: Float?): Float = a!!
fun ebg_Float(m: Map<String, Float>): Float = m["a"]!!
fun ebi_Float(m: Map<String, Float>): Any? = run { m["a"]!! }
fun ec_Float(a: Any?): Float? = a as? Float
fun ece_Float(a: Any?): Any = a as? Float ?: "none"
fun ji_Float(c: Boolean, m: Map<String, Float>): Float? = if (c) m["a"] else null
fun jj_Float(c: Boolean, a: Float?): Any? = if (c) a else "none"
fun jw_Float(c: Int, m: Map<String, Float>, a: Float?): Any? = run { when (c) { 0 -> m["a"]; 1 -> a; 2 -> 7.5f; 3 -> null; else -> "t" } }
fun jt_Float(m: Map<String, Float>): Float? = try { m["a"] } catch (e: Exception) { null }
class G_Float(val b: Box<Float>?, var n: Float?) { fun a(): Float? = b?.item; fun s(): Float? = n ?: b?.item; fun d() = b?.orElse(7.5f) }
val p_UByte_get: Map<String, UByte>? = mapOf("a" to 200.toUByte())
var q_UByte_get: Map<String, UByte>? = mapOf("a" to 200.toUByte())
fun c_UByte_get(o: Boolean): Map<String, UByte>? = if (o) mapOf("a" to 200.toUByte()) else null
fun rPar_UByte_get(m: Map<String, UByte>?): UByte? = m?.get("a")
fun rVal_UByte_get(): UByte? { val m: Map<String, UByte>? = c_UByte_get(true); return m?.get("a") }
fun rVar_UByte_get(): UByte? { var m: Map<String, UByte>? = null; m = c_UByte_get(true); return m?.get("a") }
fun rProp_UByte_get(): UByte? = p_UByte_get?.get("a")
fun rCall_UByte_get(o: Boolean): UByte? = c_UByte_get(o)?.get("a")
fun iPar_UByte_get(m: Map<String, UByte>?): UByte? = run { m?.get("a") }
fun iProp_UByte_get(): UByte? = run { p_UByte_get?.get("a") }
fun iCall_UByte_get(o: Boolean): UByte? = libRun { c_UByte_get(o)?.get("a") }
fun x_typedVal_UByte_get(m: Map<String, UByte>?): UByte? { val r: UByte? = m?.get("a"); return r }
fun x_val_UByte_get(m: Map<String, UByte>?): UByte? { val r = m?.get("a"); return r }
fun x_var_UByte_get(m: Map<String, UByte>?): UByte? { var r: UByte? = null; r = m?.get("a"); return r }
fun x_elvis_UByte_get(m: Map<String, UByte>?): UByte = m?.get("a") ?: 9.toUByte()
fun x_elvisOther_UByte_get(m: Map<String, UByte>?): Any = m?.get("a") ?: "none"
fun x_elvisRet_UByte_get(m: Map<String, UByte>?): Any { val r = m?.get("a") ?: return "ret"; return r }
fun x_elvisThrow_UByte_get(m: Map<String, UByte>?): Any = m?.get("a") ?: throw IllegalStateException()
fun x_any_UByte_get(m: Map<String, UByte>?): Any? = m?.get("a")
fun x_anyVal_UByte_get(m: Map<String, UByte>?): Any? { val r: Any? = m?.get("a"); return r }
fun x_generic_UByte_get(m: Map<String, UByte>?): Any? = libId(m?.get("a"))
fun x_genericT_UByte_get(m: Map<String, UByte>?): UByte? = libId<UByte>(m?.get("a"))
fun x_list_UByte_get(m: Map<String, UByte>?): Any? = listOf(m?.get("a"))
fun x_template_UByte_get(m: Map<String, UByte>?): String = "<${m?.get("a") == null}>"
fun x_smart_UByte_get(m: Map<String, UByte>?): Any? { val r = m?.get("a"); if (r != null) { val s: UByte = r; return s }; return "none" }
fun x_chainLet_UByte_get(m: Map<String, UByte>?): Any? = m?.get("a")?.let { libId(it) }
fun x_chainLet2_UByte_get(m: Map<String, UByte>?): UByte? = m?.get("a")?.let { x -> m?.get("a")?.let { x } }
fun x_eq_UByte_get(m: Map<String, UByte>?): Boolean = m?.get("a") == 200.toUByte()
fun x_bang_UByte_get(m: Map<String, UByte>?): UByte = m?.get("a")!!
fun x_ifv_UByte_get(m: Map<String, UByte>?): UByte? = if (m === null) null else m?.get("a")
fun x_whenv_UByte_get(m: Map<String, UByte>?): Any? = when (val r = m?.get("a")) { null -> "none"; 200.toUByte() -> r; else -> "other" }
fun x_tryv_UByte_get(m: Map<String, UByte>?): UByte? = try { m?.get("a") } finally { }
fun x_lam_UByte_get(m: Map<String, UByte>?): Any? { val f = { m?.get("a") }; return f() }
fun x_vararg_UByte_get(m: Map<String, UByte>?): Any? = listOf<UByte?>(9.toUByte(), m?.get("a"))
fun x_takeIf_UByte_get(m: Map<String, UByte>?): UByte? = m?.get("a")?.takeIf { it == 200.toUByte() }
fun x_box_UByte_get(m: Map<String, UByte>?): Any? = Box(m?.get("a")).item
fun x_asQ_UByte_get(m: Map<String, UByte>?): Any? = (m?.get("a") as Any?) as? UByte
fun x_text_UByte_get(m: Map<String, UByte>?): String = "<${m?.get("a") ?: "none"}>"
fun x_arith_UByte_get(m: Map<String, UByte>?): Any? { val r = m?.get("a") ?: 9.toUByte(); return r+1u }
fun x_arithSmart_UByte_get(m: Map<String, UByte>?): Any? { val r = m?.get("a"); return if (r != null) r+1u else null }
val p_UByte_idx: List<UByte>? = listOf(200.toUByte())
var q_UByte_idx: List<UByte>? = listOf(200.toUByte())
fun c_UByte_idx(o: Boolean): List<UByte>? = if (o) listOf(200.toUByte()) else null
fun rPar_UByte_idx(m: List<UByte>?): UByte? = m?.getOrNull(0)
fun rVal_UByte_idx(): UByte? { val m: List<UByte>? = c_UByte_idx(true); return m?.getOrNull(0) }
fun rVar_UByte_idx(): UByte? { var m: List<UByte>? = null; m = c_UByte_idx(true); return m?.getOrNull(0) }
fun rProp_UByte_idx(): UByte? = p_UByte_idx?.getOrNull(0)
fun rCall_UByte_idx(o: Boolean): UByte? = c_UByte_idx(o)?.getOrNull(0)
fun iPar_UByte_idx(m: List<UByte>?): UByte? = run { m?.getOrNull(0) }
fun iProp_UByte_idx(): UByte? = run { p_UByte_idx?.getOrNull(0) }
fun iCall_UByte_idx(o: Boolean): UByte? = libRun { c_UByte_idx(o)?.getOrNull(0) }
val p_UByte_first: List<UByte>? = listOf(200.toUByte())
var q_UByte_first: List<UByte>? = listOf(200.toUByte())
fun c_UByte_first(o: Boolean): List<UByte>? = if (o) listOf(200.toUByte()) else null
fun rPar_UByte_first(m: List<UByte>?): UByte? = m?.firstOrNull()
fun rVal_UByte_first(): UByte? { val m: List<UByte>? = c_UByte_first(true); return m?.firstOrNull() }
fun rVar_UByte_first(): UByte? { var m: List<UByte>? = null; m = c_UByte_first(true); return m?.firstOrNull() }
fun rProp_UByte_first(): UByte? = p_UByte_first?.firstOrNull()
fun rCall_UByte_first(o: Boolean): UByte? = c_UByte_first(o)?.firstOrNull()
fun iPar_UByte_first(m: List<UByte>?): UByte? = run { m?.firstOrNull() }
fun iProp_UByte_first(): UByte? = run { p_UByte_first?.firstOrNull() }
fun iCall_UByte_first(o: Boolean): UByte? = libRun { c_UByte_first(o)?.firstOrNull() }
val p_UByte_item: Box<UByte>? = Box<UByte>(200.toUByte())
var q_UByte_item: Box<UByte>? = Box<UByte>(200.toUByte())
fun c_UByte_item(o: Boolean): Box<UByte>? = if (o) Box<UByte>(200.toUByte()) else null
fun rPar_UByte_item(m: Box<UByte>?): UByte? = m?.item
fun rVal_UByte_item(): UByte? { val m: Box<UByte>? = c_UByte_item(true); return m?.item }
fun rVar_UByte_item(): UByte? { var m: Box<UByte>? = null; m = c_UByte_item(true); return m?.item }
fun rProp_UByte_item(): UByte? = p_UByte_item?.item
fun rCall_UByte_item(o: Boolean): UByte? = c_UByte_item(o)?.item
fun iPar_UByte_item(m: Box<UByte>?): UByte? = run { m?.item }
fun iProp_UByte_item(): UByte? = run { p_UByte_item?.item }
fun iCall_UByte_item(o: Boolean): UByte? = libRun { c_UByte_item(o)?.item }
fun x_typedVal_UByte_item(m: Box<UByte>?): UByte? { val r: UByte? = m?.item; return r }
fun x_val_UByte_item(m: Box<UByte>?): UByte? { val r = m?.item; return r }
fun x_var_UByte_item(m: Box<UByte>?): UByte? { var r: UByte? = null; r = m?.item; return r }
fun x_elvis_UByte_item(m: Box<UByte>?): UByte = m?.item ?: 9.toUByte()
fun x_elvisOther_UByte_item(m: Box<UByte>?): Any = m?.item ?: "none"
fun x_elvisRet_UByte_item(m: Box<UByte>?): Any { val r = m?.item ?: return "ret"; return r }
fun x_elvisThrow_UByte_item(m: Box<UByte>?): Any = m?.item ?: throw IllegalStateException()
fun x_any_UByte_item(m: Box<UByte>?): Any? = m?.item
fun x_anyVal_UByte_item(m: Box<UByte>?): Any? { val r: Any? = m?.item; return r }
fun x_generic_UByte_item(m: Box<UByte>?): Any? = libId(m?.item)
fun x_genericT_UByte_item(m: Box<UByte>?): UByte? = libId<UByte>(m?.item)
fun x_list_UByte_item(m: Box<UByte>?): Any? = listOf(m?.item)
fun x_template_UByte_item(m: Box<UByte>?): String = "<${m?.item == null}>"
fun x_smart_UByte_item(m: Box<UByte>?): Any? { val r = m?.item; if (r != null) { val s: UByte = r; return s }; return "none" }
fun x_chainLet_UByte_item(m: Box<UByte>?): Any? = m?.item?.let { libId(it) }
fun x_chainLet2_UByte_item(m: Box<UByte>?): UByte? = m?.item?.let { x -> m?.item?.let { x } }
fun x_eq_UByte_item(m: Box<UByte>?): Boolean = m?.item == 200.toUByte()
fun x_bang_UByte_item(m: Box<UByte>?): UByte = m?.item!!
fun x_ifv_UByte_item(m: Box<UByte>?): UByte? = if (m === null) null else m?.item
fun x_whenv_UByte_item(m: Box<UByte>?): Any? = when (val r = m?.item) { null -> "none"; 200.toUByte() -> r; else -> "other" }
fun x_tryv_UByte_item(m: Box<UByte>?): UByte? = try { m?.item } finally { }
fun x_lam_UByte_item(m: Box<UByte>?): Any? { val f = { m?.item }; return f() }
fun x_vararg_UByte_item(m: Box<UByte>?): Any? = listOf<UByte?>(9.toUByte(), m?.item)
fun x_takeIf_UByte_item(m: Box<UByte>?): UByte? = m?.item?.takeIf { it == 200.toUByte() }
fun x_box_UByte_item(m: Box<UByte>?): Any? = Box(m?.item).item
fun x_asQ_UByte_item(m: Box<UByte>?): Any? = (m?.item as Any?) as? UByte
fun x_text_UByte_item(m: Box<UByte>?): String = "<${m?.item ?: "none"}>"
fun x_arith_UByte_item(m: Box<UByte>?): Any? { val r = m?.item ?: 9.toUByte(); return r+1u }
fun x_arithSmart_UByte_item(m: Box<UByte>?): Any? { val r = m?.item; return if (r != null) r+1u else null }
val p_UByte_slot: Box<UByte>? = Box<UByte>(200.toUByte())
var q_UByte_slot: Box<UByte>? = Box<UByte>(200.toUByte())
fun c_UByte_slot(o: Boolean): Box<UByte>? = if (o) Box<UByte>(200.toUByte()) else null
fun rPar_UByte_slot(m: Box<UByte>?): UByte? = m?.slot
fun rVal_UByte_slot(): UByte? { val m: Box<UByte>? = c_UByte_slot(true); return m?.slot }
fun rVar_UByte_slot(): UByte? { var m: Box<UByte>? = null; m = c_UByte_slot(true); return m?.slot }
fun rProp_UByte_slot(): UByte? = p_UByte_slot?.slot
fun rCall_UByte_slot(o: Boolean): UByte? = c_UByte_slot(o)?.slot
fun iPar_UByte_slot(m: Box<UByte>?): UByte? = run { m?.slot }
fun iProp_UByte_slot(): UByte? = run { p_UByte_slot?.slot }
fun iCall_UByte_slot(o: Boolean): UByte? = libRun { c_UByte_slot(o)?.slot }
val p_UByte_fn: Box<UByte>? = Box<UByte>(200.toUByte())
var q_UByte_fn: Box<UByte>? = Box<UByte>(200.toUByte())
fun c_UByte_fn(o: Boolean): Box<UByte>? = if (o) Box<UByte>(200.toUByte()) else null
fun rPar_UByte_fn(m: Box<UByte>?): UByte? = m?.get()
fun rVal_UByte_fn(): UByte? { val m: Box<UByte>? = c_UByte_fn(true); return m?.get() }
fun rVar_UByte_fn(): UByte? { var m: Box<UByte>? = null; m = c_UByte_fn(true); return m?.get() }
fun rProp_UByte_fn(): UByte? = p_UByte_fn?.get()
fun rCall_UByte_fn(o: Boolean): UByte? = c_UByte_fn(o)?.get()
fun iPar_UByte_fn(m: Box<UByte>?): UByte? = run { m?.get() }
fun iProp_UByte_fn(): UByte? = run { p_UByte_fn?.get() }
fun iCall_UByte_fn(o: Boolean): UByte? = libRun { c_UByte_fn(o)?.get() }
val p_UByte_put: MutableMap<String, UByte>? = mutableMapOf("a" to 200.toUByte())
var q_UByte_put: MutableMap<String, UByte>? = mutableMapOf("a" to 200.toUByte())
fun c_UByte_put(o: Boolean): MutableMap<String, UByte>? = if (o) mutableMapOf("a" to 200.toUByte()) else null
fun rPar_UByte_put(m: MutableMap<String, UByte>?): UByte? = m?.put("a", 9.toUByte())
fun rVal_UByte_put(): UByte? { val m: MutableMap<String, UByte>? = c_UByte_put(true); return m?.put("a", 9.toUByte()) }
fun rVar_UByte_put(): UByte? { var m: MutableMap<String, UByte>? = null; m = c_UByte_put(true); return m?.put("a", 9.toUByte()) }
fun rProp_UByte_put(): UByte? = p_UByte_put?.put("a", 9.toUByte())
fun rCall_UByte_put(o: Boolean): UByte? = c_UByte_put(o)?.put("a", 9.toUByte())
fun iPar_UByte_put(m: MutableMap<String, UByte>?): UByte? = run { m?.put("a", 9.toUByte()) }
fun iProp_UByte_put(): UByte? = run { p_UByte_put?.put("a", 9.toUByte()) }
fun iCall_UByte_put(o: Boolean): UByte? = libRun { c_UByte_put(o)?.put("a", 9.toUByte()) }
fun <R> UByte_ext(x: R): R? = x
fun UByte.e_UByte(): UByte? = libId(this)
fun vr_UByte(a: UByte?): UByte? = a?.e_UByte()
fun vl_UByte(a: UByte?): UByte? = a?.let { libId(it) }
fun vh_UByte(a: UByte?): Int? = a?.let { 1 }
fun lg_UByte(m: Map<String, UByte>?): UByte? = libGet(m, "a")
fun lo_UByte(a: UByte?): UByte = a.libOr { 9.toUByte() }
fun el_UByte_same(a: UByte?): Any? = a ?: 9.toUByte()
fun el_UByte_txt(a: UByte?): Any? = a ?: "none"
fun el_UByte_lng(a: UByte?): Any? = a ?: 4294967296L
fun el_UByte_dbl(a: UByte?): Any? = a ?: 1.5
fun el_UByte_int(a: UByte?): Any? = a ?: 7
fun el_UByte_bool(a: UByte?): Any? = a ?: true
fun el_UByte_null(a: UByte?): Any? = a ?: null
fun el_UByte_list(a: UByte?): Any? = a ?: listOf(1)
fun el_UByte_en(a: UByte?): Any? = a ?: Level.A
fun en_UByte(a: UByte?, b: UByte?): UByte? = a ?: b
fun e3_UByte(a: UByte?, b: UByte?): UByte = a ?: b ?: 9.toUByte()
fun ega_UByte(a: UByte?, m: Map<String, UByte>): UByte? = a ?: m["a"]
fun esm_UByte(a: UByte?, b: UByte?): UByte { if (b != null) return a ?: b; return 9.toUByte() }
fun esa_UByte(a: Any?, b: UByte?): Any? = if (a is UByte?) a ?: b else 1
fun er_UByte(a: UByte?): Any? { val x = a ?: return "r"; return x }
fun et_UByte(a: UByte?): UByte = a ?: throw IllegalStateException()
fun ei_UByte(a: UByte?, b: UByte?): Any? = libId(run { a ?: b })
fun ev_UByte(a: UByte?): UByte? = a ?: run { null }
fun ek_UByte(a: UByte?): UByte? = a ?: 9.toUByte().takeIf { it == 200.toUByte() }
fun eb_UByte(a: UByte?): UByte = a!!
fun ebg_UByte(m: Map<String, UByte>): UByte = m["a"]!!
fun ebi_UByte(m: Map<String, UByte>): Any? = run { m["a"]!! }
fun ec_UByte(a: Any?): UByte? = a as? UByte
fun ece_UByte(a: Any?): Any = a as? UByte ?: "none"
fun ji_UByte(c: Boolean, m: Map<String, UByte>): UByte? = if (c) m["a"] else null
fun jj_UByte(c: Boolean, a: UByte?): Any? = if (c) a else "none"
fun jw_UByte(c: Int, m: Map<String, UByte>, a: UByte?): Any? = run { when (c) { 0 -> m["a"]; 1 -> a; 2 -> 9.toUByte(); 3 -> null; else -> "t" } }
fun jt_UByte(m: Map<String, UByte>): UByte? = try { m["a"] } catch (e: Exception) { null }
class G_UByte(val b: Box<UByte>?, var n: UByte?) { fun a(): UByte? = b?.item; fun s(): UByte? = n ?: b?.item; fun d() = b?.orElse(9.toUByte()) }
val p_Enum_get: Map<String, Level>? = mapOf("a" to Level.B)
var q_Enum_get: Map<String, Level>? = mapOf("a" to Level.B)
fun c_Enum_get(o: Boolean): Map<String, Level>? = if (o) mapOf("a" to Level.B) else null
fun rPar_Enum_get(m: Map<String, Level>?): Level? = m?.get("a")
fun rVal_Enum_get(): Level? { val m: Map<String, Level>? = c_Enum_get(true); return m?.get("a") }
fun rVar_Enum_get(): Level? { var m: Map<String, Level>? = null; m = c_Enum_get(true); return m?.get("a") }
fun rProp_Enum_get(): Level? = p_Enum_get?.get("a")
fun rCall_Enum_get(o: Boolean): Level? = c_Enum_get(o)?.get("a")
fun iPar_Enum_get(m: Map<String, Level>?): Level? = run { m?.get("a") }
fun iProp_Enum_get(): Level? = run { p_Enum_get?.get("a") }
fun iCall_Enum_get(o: Boolean): Level? = libRun { c_Enum_get(o)?.get("a") }
fun x_typedVal_Enum_get(m: Map<String, Level>?): Level? { val r: Level? = m?.get("a"); return r }
fun x_val_Enum_get(m: Map<String, Level>?): Level? { val r = m?.get("a"); return r }
fun x_var_Enum_get(m: Map<String, Level>?): Level? { var r: Level? = null; r = m?.get("a"); return r }
fun x_elvis_Enum_get(m: Map<String, Level>?): Level = m?.get("a") ?: Level.C
fun x_elvisOther_Enum_get(m: Map<String, Level>?): Any = m?.get("a") ?: "none"
fun x_elvisRet_Enum_get(m: Map<String, Level>?): Any { val r = m?.get("a") ?: return "ret"; return r }
fun x_elvisThrow_Enum_get(m: Map<String, Level>?): Any = m?.get("a") ?: throw IllegalStateException()
fun x_any_Enum_get(m: Map<String, Level>?): Any? = m?.get("a")
fun x_anyVal_Enum_get(m: Map<String, Level>?): Any? { val r: Any? = m?.get("a"); return r }
fun x_generic_Enum_get(m: Map<String, Level>?): Any? = libId(m?.get("a"))
fun x_genericT_Enum_get(m: Map<String, Level>?): Level? = libId<Level>(m?.get("a"))
fun x_list_Enum_get(m: Map<String, Level>?): Any? = listOf(m?.get("a"))
fun x_template_Enum_get(m: Map<String, Level>?): String = "<${m?.get("a") == null}>"
fun x_smart_Enum_get(m: Map<String, Level>?): Any? { val r = m?.get("a"); if (r != null) { val s: Level = r; return s }; return "none" }
fun x_chainLet_Enum_get(m: Map<String, Level>?): Any? = m?.get("a")?.let { libId(it) }
fun x_chainLet2_Enum_get(m: Map<String, Level>?): Level? = m?.get("a")?.let { x -> m?.get("a")?.let { x } }
fun x_eq_Enum_get(m: Map<String, Level>?): Boolean = m?.get("a") == Level.B
fun x_bang_Enum_get(m: Map<String, Level>?): Level = m?.get("a")!!
fun x_ifv_Enum_get(m: Map<String, Level>?): Level? = if (m === null) null else m?.get("a")
fun x_whenv_Enum_get(m: Map<String, Level>?): Any? = when (val r = m?.get("a")) { null -> "none"; Level.B -> r; else -> "other" }
fun x_tryv_Enum_get(m: Map<String, Level>?): Level? = try { m?.get("a") } finally { }
fun x_lam_Enum_get(m: Map<String, Level>?): Any? { val f = { m?.get("a") }; return f() }
fun x_vararg_Enum_get(m: Map<String, Level>?): Any? = listOf<Level?>(Level.C, m?.get("a"))
fun x_takeIf_Enum_get(m: Map<String, Level>?): Level? = m?.get("a")?.takeIf { it == Level.B }
fun x_box_Enum_get(m: Map<String, Level>?): Any? = Box(m?.get("a")).item
fun x_asQ_Enum_get(m: Map<String, Level>?): Any? = (m?.get("a") as Any?) as? Level
val p_Enum_idx: List<Level>? = listOf(Level.B)
var q_Enum_idx: List<Level>? = listOf(Level.B)
fun c_Enum_idx(o: Boolean): List<Level>? = if (o) listOf(Level.B) else null
fun rPar_Enum_idx(m: List<Level>?): Level? = m?.getOrNull(0)
fun rVal_Enum_idx(): Level? { val m: List<Level>? = c_Enum_idx(true); return m?.getOrNull(0) }
fun rVar_Enum_idx(): Level? { var m: List<Level>? = null; m = c_Enum_idx(true); return m?.getOrNull(0) }
fun rProp_Enum_idx(): Level? = p_Enum_idx?.getOrNull(0)
fun rCall_Enum_idx(o: Boolean): Level? = c_Enum_idx(o)?.getOrNull(0)
fun iPar_Enum_idx(m: List<Level>?): Level? = run { m?.getOrNull(0) }
fun iProp_Enum_idx(): Level? = run { p_Enum_idx?.getOrNull(0) }
fun iCall_Enum_idx(o: Boolean): Level? = libRun { c_Enum_idx(o)?.getOrNull(0) }
val p_Enum_first: List<Level>? = listOf(Level.B)
var q_Enum_first: List<Level>? = listOf(Level.B)
fun c_Enum_first(o: Boolean): List<Level>? = if (o) listOf(Level.B) else null
fun rPar_Enum_first(m: List<Level>?): Level? = m?.firstOrNull()
fun rVal_Enum_first(): Level? { val m: List<Level>? = c_Enum_first(true); return m?.firstOrNull() }
fun rVar_Enum_first(): Level? { var m: List<Level>? = null; m = c_Enum_first(true); return m?.firstOrNull() }
fun rProp_Enum_first(): Level? = p_Enum_first?.firstOrNull()
fun rCall_Enum_first(o: Boolean): Level? = c_Enum_first(o)?.firstOrNull()
fun iPar_Enum_first(m: List<Level>?): Level? = run { m?.firstOrNull() }
fun iProp_Enum_first(): Level? = run { p_Enum_first?.firstOrNull() }
fun iCall_Enum_first(o: Boolean): Level? = libRun { c_Enum_first(o)?.firstOrNull() }
val p_Enum_item: Box<Level>? = Box<Level>(Level.B)
var q_Enum_item: Box<Level>? = Box<Level>(Level.B)
fun c_Enum_item(o: Boolean): Box<Level>? = if (o) Box<Level>(Level.B) else null
fun rPar_Enum_item(m: Box<Level>?): Level? = m?.item
fun rVal_Enum_item(): Level? { val m: Box<Level>? = c_Enum_item(true); return m?.item }
fun rVar_Enum_item(): Level? { var m: Box<Level>? = null; m = c_Enum_item(true); return m?.item }
fun rProp_Enum_item(): Level? = p_Enum_item?.item
fun rCall_Enum_item(o: Boolean): Level? = c_Enum_item(o)?.item
fun iPar_Enum_item(m: Box<Level>?): Level? = run { m?.item }
fun iProp_Enum_item(): Level? = run { p_Enum_item?.item }
fun iCall_Enum_item(o: Boolean): Level? = libRun { c_Enum_item(o)?.item }
fun x_typedVal_Enum_item(m: Box<Level>?): Level? { val r: Level? = m?.item; return r }
fun x_val_Enum_item(m: Box<Level>?): Level? { val r = m?.item; return r }
fun x_var_Enum_item(m: Box<Level>?): Level? { var r: Level? = null; r = m?.item; return r }
fun x_elvis_Enum_item(m: Box<Level>?): Level = m?.item ?: Level.C
fun x_elvisOther_Enum_item(m: Box<Level>?): Any = m?.item ?: "none"
fun x_elvisRet_Enum_item(m: Box<Level>?): Any { val r = m?.item ?: return "ret"; return r }
fun x_elvisThrow_Enum_item(m: Box<Level>?): Any = m?.item ?: throw IllegalStateException()
fun x_any_Enum_item(m: Box<Level>?): Any? = m?.item
fun x_anyVal_Enum_item(m: Box<Level>?): Any? { val r: Any? = m?.item; return r }
fun x_generic_Enum_item(m: Box<Level>?): Any? = libId(m?.item)
fun x_genericT_Enum_item(m: Box<Level>?): Level? = libId<Level>(m?.item)
fun x_list_Enum_item(m: Box<Level>?): Any? = listOf(m?.item)
fun x_template_Enum_item(m: Box<Level>?): String = "<${m?.item == null}>"
fun x_smart_Enum_item(m: Box<Level>?): Any? { val r = m?.item; if (r != null) { val s: Level = r; return s }; return "none" }
fun x_chainLet_Enum_item(m: Box<Level>?): Any? = m?.item?.let { libId(it) }
fun x_chainLet2_Enum_item(m: Box<Level>?): Level? = m?.item?.let { x -> m?.item?.let { x } }
fun x_eq_Enum_item(m: Box<Level>?): Boolean = m?.item == Level.B
fun x_bang_Enum_item(m: Box<Level>?): Level = m?.item!!
fun x_ifv_Enum_item(m: Box<Level>?): Level? = if (m === null) null else m?.item
fun x_whenv_Enum_item(m: Box<Level>?): Any? = when (val r = m?.item) { null -> "none"; Level.B -> r; else -> "other" }
fun x_tryv_Enum_item(m: Box<Level>?): Level? = try { m?.item } finally { }
fun x_lam_Enum_item(m: Box<Level>?): Any? { val f = { m?.item }; return f() }
fun x_vararg_Enum_item(m: Box<Level>?): Any? = listOf<Level?>(Level.C, m?.item)
fun x_takeIf_Enum_item(m: Box<Level>?): Level? = m?.item?.takeIf { it == Level.B }
fun x_box_Enum_item(m: Box<Level>?): Any? = Box(m?.item).item
fun x_asQ_Enum_item(m: Box<Level>?): Any? = (m?.item as Any?) as? Level
val p_Enum_slot: Box<Level>? = Box<Level>(Level.B)
var q_Enum_slot: Box<Level>? = Box<Level>(Level.B)
fun c_Enum_slot(o: Boolean): Box<Level>? = if (o) Box<Level>(Level.B) else null
fun rPar_Enum_slot(m: Box<Level>?): Level? = m?.slot
fun rVal_Enum_slot(): Level? { val m: Box<Level>? = c_Enum_slot(true); return m?.slot }
fun rVar_Enum_slot(): Level? { var m: Box<Level>? = null; m = c_Enum_slot(true); return m?.slot }
fun rProp_Enum_slot(): Level? = p_Enum_slot?.slot
fun rCall_Enum_slot(o: Boolean): Level? = c_Enum_slot(o)?.slot
fun iPar_Enum_slot(m: Box<Level>?): Level? = run { m?.slot }
fun iProp_Enum_slot(): Level? = run { p_Enum_slot?.slot }
fun iCall_Enum_slot(o: Boolean): Level? = libRun { c_Enum_slot(o)?.slot }
val p_Enum_fn: Box<Level>? = Box<Level>(Level.B)
var q_Enum_fn: Box<Level>? = Box<Level>(Level.B)
fun c_Enum_fn(o: Boolean): Box<Level>? = if (o) Box<Level>(Level.B) else null
fun rPar_Enum_fn(m: Box<Level>?): Level? = m?.get()
fun rVal_Enum_fn(): Level? { val m: Box<Level>? = c_Enum_fn(true); return m?.get() }
fun rVar_Enum_fn(): Level? { var m: Box<Level>? = null; m = c_Enum_fn(true); return m?.get() }
fun rProp_Enum_fn(): Level? = p_Enum_fn?.get()
fun rCall_Enum_fn(o: Boolean): Level? = c_Enum_fn(o)?.get()
fun iPar_Enum_fn(m: Box<Level>?): Level? = run { m?.get() }
fun iProp_Enum_fn(): Level? = run { p_Enum_fn?.get() }
fun iCall_Enum_fn(o: Boolean): Level? = libRun { c_Enum_fn(o)?.get() }
val p_Enum_put: MutableMap<String, Level>? = mutableMapOf("a" to Level.B)
var q_Enum_put: MutableMap<String, Level>? = mutableMapOf("a" to Level.B)
fun c_Enum_put(o: Boolean): MutableMap<String, Level>? = if (o) mutableMapOf("a" to Level.B) else null
fun rPar_Enum_put(m: MutableMap<String, Level>?): Level? = m?.put("a", Level.C)
fun rVal_Enum_put(): Level? { val m: MutableMap<String, Level>? = c_Enum_put(true); return m?.put("a", Level.C) }
fun rVar_Enum_put(): Level? { var m: MutableMap<String, Level>? = null; m = c_Enum_put(true); return m?.put("a", Level.C) }
fun rProp_Enum_put(): Level? = p_Enum_put?.put("a", Level.C)
fun rCall_Enum_put(o: Boolean): Level? = c_Enum_put(o)?.put("a", Level.C)
fun iPar_Enum_put(m: MutableMap<String, Level>?): Level? = run { m?.put("a", Level.C) }
fun iProp_Enum_put(): Level? = run { p_Enum_put?.put("a", Level.C) }
fun iCall_Enum_put(o: Boolean): Level? = libRun { c_Enum_put(o)?.put("a", Level.C) }
fun <R> Enum_ext(x: R): R? = x
fun Level.e_Enum(): Level? = libId(this)
fun vr_Enum(a: Level?): Level? = a?.e_Enum()
fun vl_Enum(a: Level?): Level? = a?.let { libId(it) }
fun vh_Enum(a: Level?): Int? = a?.let { 1 }
fun lg_Enum(m: Map<String, Level>?): Level? = libGet(m, "a")
fun lo_Enum(a: Level?): Level = a.libOr { Level.C }
fun el_Enum_same(a: Level?): Any? = a ?: Level.C
fun el_Enum_txt(a: Level?): Any? = a ?: "none"
fun el_Enum_lng(a: Level?): Any? = a ?: 4294967296L
fun el_Enum_dbl(a: Level?): Any? = a ?: 1.5
fun el_Enum_int(a: Level?): Any? = a ?: 7
fun el_Enum_bool(a: Level?): Any? = a ?: true
fun el_Enum_null(a: Level?): Any? = a ?: null
fun el_Enum_list(a: Level?): Any? = a ?: listOf(1)
fun el_Enum_en(a: Level?): Any? = a ?: Level.A
fun en_Enum(a: Level?, b: Level?): Level? = a ?: b
fun e3_Enum(a: Level?, b: Level?): Level = a ?: b ?: Level.C
fun ega_Enum(a: Level?, m: Map<String, Level>): Level? = a ?: m["a"]
fun esm_Enum(a: Level?, b: Level?): Level { if (b != null) return a ?: b; return Level.C }
fun esa_Enum(a: Any?, b: Level?): Any? = if (a is Level?) a ?: b else 1
fun er_Enum(a: Level?): Any? { val x = a ?: return "r"; return x }
fun et_Enum(a: Level?): Level = a ?: throw IllegalStateException()
fun ei_Enum(a: Level?, b: Level?): Any? = libId(run { a ?: b })
fun ev_Enum(a: Level?): Level? = a ?: run { null }
fun ek_Enum(a: Level?): Level? = a ?: Level.C.takeIf { it == Level.B }
fun eb_Enum(a: Level?): Level = a!!
fun ebg_Enum(m: Map<String, Level>): Level = m["a"]!!
fun ebi_Enum(m: Map<String, Level>): Any? = run { m["a"]!! }
fun ec_Enum(a: Any?): Level? = a as? Level
fun ece_Enum(a: Any?): Any = a as? Level ?: "none"
fun ji_Enum(c: Boolean, m: Map<String, Level>): Level? = if (c) m["a"] else null
fun jj_Enum(c: Boolean, a: Level?): Any? = if (c) a else "none"
fun jw_Enum(c: Int, m: Map<String, Level>, a: Level?): Any? = run { when (c) { 0 -> m["a"]; 1 -> a; 2 -> Level.C; 3 -> null; else -> "t" } }
fun jt_Enum(m: Map<String, Level>): Level? = try { m["a"] } catch (e: Exception) { null }
class G_Enum(val b: Box<Level>?, var n: Level?) { fun a(): Level? = b?.item; fun s(): Level? = n ?: b?.item; fun d() = b?.orElse(Level.C) }
fun <T> gs(x: Box<T>?): T? = x?.item
fun <T> ge(x: T?, y: T?): T? = x ?: y
fun <T> gd(x: Box<T>?, d: T): T = x?.item ?: d
var evals = 0
fun once(x: Long?): Long? { evals++; return x }
fun counted(): String { evals = 0; val r = once(null) ?: once(3L) ?: once(4L); return "$r $evals" }
fun part0() {
    check("Byte_get param") { rPar_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get param null") { rPar_Byte_get(null) }
    check("Byte_get val") { rVal_Byte_get() }
    check("Byte_get var") { rVar_Byte_get() }
    check("Byte_get prop") { rProp_Byte_get() }
    check("Byte_get call") { rCall_Byte_get(true) }
    check("Byte_get call null") { rCall_Byte_get(false) }
    check("Byte_get inlined param") { iPar_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get inlined prop") { iProp_Byte_get() }
    check("Byte_get inlined lib call") { iCall_Byte_get(true) }
    check("Byte_get inlined lib call null") { iCall_Byte_get(false) }
    check("Byte_get typedVal") { x_typedVal_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get typedVal null") { x_typedVal_Byte_get(null) }
    check("Byte_get val") { x_val_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get val null") { x_val_Byte_get(null) }
    check("Byte_get var") { x_var_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get var null") { x_var_Byte_get(null) }
    check("Byte_get elvis") { x_elvis_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get elvis null") { x_elvis_Byte_get(null) }
    check("Byte_get elvisOther") { x_elvisOther_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get elvisOther null") { x_elvisOther_Byte_get(null) }
    check("Byte_get elvisRet") { x_elvisRet_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get elvisRet null") { x_elvisRet_Byte_get(null) }
    check("Byte_get elvisThrow") { x_elvisThrow_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get elvisThrow null") { x_elvisThrow_Byte_get(null) }
    check("Byte_get any") { x_any_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get any null") { x_any_Byte_get(null) }
    check("Byte_get anyVal") { x_anyVal_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get anyVal null") { x_anyVal_Byte_get(null) }
    check("Byte_get generic") { x_generic_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get generic null") { x_generic_Byte_get(null) }
    check("Byte_get genericT") { x_genericT_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get genericT null") { x_genericT_Byte_get(null) }
    check("Byte_get list") { x_list_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get list null") { x_list_Byte_get(null) }
    check("Byte_get template") { x_template_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get template null") { x_template_Byte_get(null) }
    check("Byte_get smart") { x_smart_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get smart null") { x_smart_Byte_get(null) }
    check("Byte_get chainLet") { x_chainLet_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get chainLet null") { x_chainLet_Byte_get(null) }
    check("Byte_get chainLet2") { x_chainLet2_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get chainLet2 null") { x_chainLet2_Byte_get(null) }
    check("Byte_get eq") { x_eq_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get eq null") { x_eq_Byte_get(null) }
    check("Byte_get bang") { x_bang_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get bang null") { x_bang_Byte_get(null) }
    check("Byte_get ifv") { x_ifv_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get ifv null") { x_ifv_Byte_get(null) }
    check("Byte_get whenv") { x_whenv_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get whenv null") { x_whenv_Byte_get(null) }
    check("Byte_get tryv") { x_tryv_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get tryv null") { x_tryv_Byte_get(null) }
    check("Byte_get lam") { x_lam_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get lam null") { x_lam_Byte_get(null) }
    check("Byte_get vararg") { x_vararg_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get vararg null") { x_vararg_Byte_get(null) }
    check("Byte_get takeIf") { x_takeIf_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get takeIf null") { x_takeIf_Byte_get(null) }
    check("Byte_get box") { x_box_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get box null") { x_box_Byte_get(null) }
    check("Byte_get asQ") { x_asQ_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get asQ null") { x_asQ_Byte_get(null) }
    check("Byte_get text") { x_text_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get text null") { x_text_Byte_get(null) }
    check("Byte_get arith") { x_arith_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get arith null") { x_arith_Byte_get(null) }
    check("Byte_get arithSmart") { x_arithSmart_Byte_get(mapOf("a" to 5.toByte())) }
    check("Byte_get arithSmart null") { x_arithSmart_Byte_get(null) }
    check("Byte_idx param") { rPar_Byte_idx(listOf(5.toByte())) }
    check("Byte_idx param null") { rPar_Byte_idx(null) }
    check("Byte_idx val") { rVal_Byte_idx() }
    check("Byte_idx var") { rVar_Byte_idx() }
    check("Byte_idx prop") { rProp_Byte_idx() }
    check("Byte_idx call") { rCall_Byte_idx(true) }
    check("Byte_idx call null") { rCall_Byte_idx(false) }
    check("Byte_idx inlined param") { iPar_Byte_idx(listOf(5.toByte())) }
    check("Byte_idx inlined prop") { iProp_Byte_idx() }
    check("Byte_idx inlined lib call") { iCall_Byte_idx(true) }
    check("Byte_idx inlined lib call null") { iCall_Byte_idx(false) }
    check("Byte_first param") { rPar_Byte_first(listOf(5.toByte())) }
    check("Byte_first param null") { rPar_Byte_first(null) }
    check("Byte_first val") { rVal_Byte_first() }
    check("Byte_first var") { rVar_Byte_first() }
    check("Byte_first prop") { rProp_Byte_first() }
    check("Byte_first call") { rCall_Byte_first(true) }
    check("Byte_first call null") { rCall_Byte_first(false) }
    check("Byte_first inlined param") { iPar_Byte_first(listOf(5.toByte())) }
    check("Byte_first inlined prop") { iProp_Byte_first() }
    check("Byte_first inlined lib call") { iCall_Byte_first(true) }
    check("Byte_first inlined lib call null") { iCall_Byte_first(false) }
    check("Byte_item param") { rPar_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item param null") { rPar_Byte_item(null) }
    check("Byte_item val") { rVal_Byte_item() }
    check("Byte_item var") { rVar_Byte_item() }
    check("Byte_item prop") { rProp_Byte_item() }
    check("Byte_item call") { rCall_Byte_item(true) }
    check("Byte_item call null") { rCall_Byte_item(false) }
    check("Byte_item inlined param") { iPar_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item inlined prop") { iProp_Byte_item() }
    check("Byte_item inlined lib call") { iCall_Byte_item(true) }
    check("Byte_item inlined lib call null") { iCall_Byte_item(false) }
    check("Byte_item typedVal") { x_typedVal_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item typedVal null") { x_typedVal_Byte_item(null) }
    check("Byte_item val") { x_val_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item val null") { x_val_Byte_item(null) }
    check("Byte_item var") { x_var_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item var null") { x_var_Byte_item(null) }
    check("Byte_item elvis") { x_elvis_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item elvis null") { x_elvis_Byte_item(null) }
    check("Byte_item elvisOther") { x_elvisOther_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item elvisOther null") { x_elvisOther_Byte_item(null) }
    check("Byte_item elvisRet") { x_elvisRet_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item elvisRet null") { x_elvisRet_Byte_item(null) }
    check("Byte_item elvisThrow") { x_elvisThrow_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item elvisThrow null") { x_elvisThrow_Byte_item(null) }
    check("Byte_item any") { x_any_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item any null") { x_any_Byte_item(null) }
    check("Byte_item anyVal") { x_anyVal_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item anyVal null") { x_anyVal_Byte_item(null) }
    check("Byte_item generic") { x_generic_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item generic null") { x_generic_Byte_item(null) }
    check("Byte_item genericT") { x_genericT_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item genericT null") { x_genericT_Byte_item(null) }
    check("Byte_item list") { x_list_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item list null") { x_list_Byte_item(null) }
    check("Byte_item template") { x_template_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item template null") { x_template_Byte_item(null) }
    check("Byte_item smart") { x_smart_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item smart null") { x_smart_Byte_item(null) }
    check("Byte_item chainLet") { x_chainLet_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item chainLet null") { x_chainLet_Byte_item(null) }
    check("Byte_item chainLet2") { x_chainLet2_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item chainLet2 null") { x_chainLet2_Byte_item(null) }
    check("Byte_item eq") { x_eq_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item eq null") { x_eq_Byte_item(null) }
    check("Byte_item bang") { x_bang_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item bang null") { x_bang_Byte_item(null) }
    check("Byte_item ifv") { x_ifv_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item ifv null") { x_ifv_Byte_item(null) }
    check("Byte_item whenv") { x_whenv_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item whenv null") { x_whenv_Byte_item(null) }
    check("Byte_item tryv") { x_tryv_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item tryv null") { x_tryv_Byte_item(null) }
    check("Byte_item lam") { x_lam_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item lam null") { x_lam_Byte_item(null) }
    check("Byte_item vararg") { x_vararg_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item vararg null") { x_vararg_Byte_item(null) }
    check("Byte_item takeIf") { x_takeIf_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item takeIf null") { x_takeIf_Byte_item(null) }
}
fun part150() {
    check("Byte_item box") { x_box_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item box null") { x_box_Byte_item(null) }
    check("Byte_item asQ") { x_asQ_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item asQ null") { x_asQ_Byte_item(null) }
    check("Byte_item text") { x_text_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item text null") { x_text_Byte_item(null) }
    check("Byte_item arith") { x_arith_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item arith null") { x_arith_Byte_item(null) }
    check("Byte_item arithSmart") { x_arithSmart_Byte_item(Box<Byte>(5.toByte())) }
    check("Byte_item arithSmart null") { x_arithSmart_Byte_item(null) }
    check("Byte_slot param") { rPar_Byte_slot(Box<Byte>(5.toByte())) }
    check("Byte_slot param null") { rPar_Byte_slot(null) }
    check("Byte_slot val") { rVal_Byte_slot() }
    check("Byte_slot var") { rVar_Byte_slot() }
    check("Byte_slot prop") { rProp_Byte_slot() }
    check("Byte_slot call") { rCall_Byte_slot(true) }
    check("Byte_slot call null") { rCall_Byte_slot(false) }
    check("Byte_slot inlined param") { iPar_Byte_slot(Box<Byte>(5.toByte())) }
    check("Byte_slot inlined prop") { iProp_Byte_slot() }
    check("Byte_slot inlined lib call") { iCall_Byte_slot(true) }
    check("Byte_slot inlined lib call null") { iCall_Byte_slot(false) }
    check("Byte_fn param") { rPar_Byte_fn(Box<Byte>(5.toByte())) }
    check("Byte_fn param null") { rPar_Byte_fn(null) }
    check("Byte_fn val") { rVal_Byte_fn() }
    check("Byte_fn var") { rVar_Byte_fn() }
    check("Byte_fn prop") { rProp_Byte_fn() }
    check("Byte_fn call") { rCall_Byte_fn(true) }
    check("Byte_fn call null") { rCall_Byte_fn(false) }
    check("Byte_fn inlined param") { iPar_Byte_fn(Box<Byte>(5.toByte())) }
    check("Byte_fn inlined prop") { iProp_Byte_fn() }
    check("Byte_fn inlined lib call") { iCall_Byte_fn(true) }
    check("Byte_fn inlined lib call null") { iCall_Byte_fn(false) }
    check("Byte_put param") { rPar_Byte_put(mutableMapOf("a" to 5.toByte())) }
    check("Byte_put param null") { rPar_Byte_put(null) }
    check("Byte_put val") { rVal_Byte_put() }
    check("Byte_put var") { rVar_Byte_put() }
    check("Byte_put prop") { rProp_Byte_put() }
    check("Byte_put call") { rCall_Byte_put(true) }
    check("Byte_put call null") { rCall_Byte_put(false) }
    check("Byte_put inlined param") { iPar_Byte_put(mutableMapOf("a" to 5.toByte())) }
    check("Byte_put inlined prop") { iProp_Byte_put() }
    check("Byte_put inlined lib call") { iCall_Byte_put(true) }
    check("Byte_put inlined lib call null") { iCall_Byte_put(false) }
    check("Byte ext on nullable") { vr_Byte(5.toByte()) }
    check("Byte ext on nullable null") { vr_Byte(null) }
    check("Byte let libId") { vl_Byte(5.toByte()) }
    check("Byte let libId null") { vl_Byte(null) }
    check("Byte let 1") { vh_Byte(5.toByte()) }
    check("Byte libGet") { lg_Byte(mapOf("a" to 5.toByte())) }
    check("Byte libGet null") { lg_Byte(null) }
    check("Byte libOr") { lo_Byte(5.toByte()) }
    check("Byte libOr null") { lo_Byte(null) }
    check("Byte ?: same") { el_Byte_same(5.toByte()) }
    check("Byte ?: same null") { el_Byte_same(null) }
    check("Byte ?: txt") { el_Byte_txt(5.toByte()) }
    check("Byte ?: txt null") { el_Byte_txt(null) }
    check("Byte ?: lng") { el_Byte_lng(5.toByte()) }
    check("Byte ?: lng null") { el_Byte_lng(null) }
    check("Byte ?: dbl") { el_Byte_dbl(5.toByte()) }
    check("Byte ?: dbl null") { el_Byte_dbl(null) }
    check("Byte ?: int") { el_Byte_int(5.toByte()) }
    check("Byte ?: int null") { el_Byte_int(null) }
    check("Byte ?: bool") { el_Byte_bool(5.toByte()) }
    check("Byte ?: bool null") { el_Byte_bool(null) }
    check("Byte ?: null") { el_Byte_null(5.toByte()) }
    check("Byte ?: null null") { el_Byte_null(null) }
    check("Byte ?: list") { el_Byte_list(5.toByte()) }
    check("Byte ?: list null") { el_Byte_list(null) }
    check("Byte ?: en") { el_Byte_en(5.toByte()) }
    check("Byte ?: en null") { el_Byte_en(null) }
    check("Byte ?: nullable") { en_Byte(5.toByte(), 9.toByte()) }
    check("Byte ?: nullable 2") { en_Byte(null, 9.toByte()) }
    check("Byte ?: nullable 3") { en_Byte(null, null) }
    check("Byte chain") { e3_Byte(null, 5.toByte()) }
    check("Byte chain 2") { e3_Byte(null, null) }
    check("Byte ?: generic") { ega_Byte(null, mapOf("a" to 5.toByte())) }
    check("Byte ?: generic 2") { ega_Byte(9.toByte(), mapOf("a" to 5.toByte())) }
    check("Byte ?: smart") { esm_Byte(null, 5.toByte()) }
    check("Byte ?: smart 2") { esm_Byte(9.toByte(), 5.toByte()) }
    check("Byte is-smart ?:") { esa_Byte(5.toByte(), null) }
    check("Byte is-smart ?: 2") { esa_Byte(null, 5.toByte()) }
    check("Byte ?: return") { er_Byte(5.toByte()) }
    check("Byte ?: return null") { er_Byte(null) }
    check("Byte ?: throw") { et_Byte(5.toByte()) }
    check("Byte ?: throw null") { et_Byte(null) }
    check("Byte inlined ?:") { ei_Byte(null, 5.toByte()) }
    check("Byte ?: run null") { ev_Byte(null) }
    check("Byte ?: takeIf") { ek_Byte(null) }
    check("Byte ?: takeIf 2") { ek_Byte(5.toByte()) }
    check("Byte !!") { eb_Byte(5.toByte()) }
    check("Byte !! null") { eb_Byte(null) }
    check("Byte !! generic") { ebg_Byte(mapOf("a" to 5.toByte())) }
    check("Byte !! generic null") { ebg_Byte(mapOf()) }
    check("Byte !! inlined") { ebi_Byte(mapOf("a" to 5.toByte())) }
    check("Byte as?") { ec_Byte(5.toByte()) }
    check("Byte as? miss") { ec_Byte(listOf(1)) }
    check("Byte as? ?:") { ece_Byte(5.toByte()) }
    check("Byte as? ?: miss") { ece_Byte(listOf(1)) }
    check("Byte if generic") { ji_Byte(true, mapOf("a" to 5.toByte())) }
    check("Byte if generic null") { ji_Byte(false, mapOf("a" to 5.toByte())) }
    check("Byte if any") { jj_Byte(true, 5.toByte()) }
    check("Byte if any null") { jj_Byte(true, null) }
    check("Byte when 0") { jw_Byte(0, mapOf("a" to 5.toByte()), 5.toByte()) }
    check("Byte when 1") { jw_Byte(1, mapOf("a" to 5.toByte()), 5.toByte()) }
    check("Byte when 2") { jw_Byte(2, mapOf("a" to 5.toByte()), 5.toByte()) }
    check("Byte when 3") { jw_Byte(3, mapOf("a" to 5.toByte()), 5.toByte()) }
    check("Byte when 4") { jw_Byte(4, mapOf("a" to 5.toByte()), 5.toByte()) }
    check("Byte try") { jt_Byte(mapOf("a" to 5.toByte())) }
    check("Byte member a") { G_Byte(Box(5.toByte()), null).a() }
    check("Byte member a null") { G_Byte(null, null).a() }
    check("Byte member s") { G_Byte(Box(5.toByte()), null).s() }
    check("Byte member s null") { G_Byte(null, null).s() }
    check("Byte member d") { G_Byte(Box(5.toByte()), null).d() }
    check("Byte member d null") { G_Byte(null, null).d() }
    check("Float_get param") { rPar_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get param null") { rPar_Float_get(null) }
    check("Float_get val") { rVal_Float_get() }
    check("Float_get var") { rVar_Float_get() }
    check("Float_get prop") { rProp_Float_get() }
    check("Float_get call") { rCall_Float_get(true) }
    check("Float_get call null") { rCall_Float_get(false) }
    check("Float_get inlined param") { iPar_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get inlined prop") { iProp_Float_get() }
    check("Float_get inlined lib call") { iCall_Float_get(true) }
    check("Float_get inlined lib call null") { iCall_Float_get(false) }
    check("Float_get typedVal") { x_typedVal_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get typedVal null") { x_typedVal_Float_get(null) }
    check("Float_get val") { x_val_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get val null") { x_val_Float_get(null) }
    check("Float_get var") { x_var_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get var null") { x_var_Float_get(null) }
    check("Float_get elvis") { x_elvis_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get elvis null") { x_elvis_Float_get(null) }
    check("Float_get elvisOther") { x_elvisOther_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get elvisOther null") { x_elvisOther_Float_get(null) }
    check("Float_get elvisRet") { x_elvisRet_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get elvisRet null") { x_elvisRet_Float_get(null) }
    check("Float_get elvisThrow") { x_elvisThrow_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get elvisThrow null") { x_elvisThrow_Float_get(null) }
    check("Float_get any") { x_any_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get any null") { x_any_Float_get(null) }
    check("Float_get anyVal") { x_anyVal_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get anyVal null") { x_anyVal_Float_get(null) }
    check("Float_get generic") { x_generic_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get generic null") { x_generic_Float_get(null) }
    check("Float_get genericT") { x_genericT_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get genericT null") { x_genericT_Float_get(null) }
    check("Float_get list") { x_list_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get list null") { x_list_Float_get(null) }
    check("Float_get template") { x_template_Float_get(mapOf("a" to 2.5f)) }
}
fun part300() {
    check("Float_get template null") { x_template_Float_get(null) }
    check("Float_get smart") { x_smart_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get smart null") { x_smart_Float_get(null) }
    check("Float_get chainLet") { x_chainLet_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get chainLet null") { x_chainLet_Float_get(null) }
    check("Float_get chainLet2") { x_chainLet2_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get chainLet2 null") { x_chainLet2_Float_get(null) }
    check("Float_get eq") { x_eq_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get eq null") { x_eq_Float_get(null) }
    check("Float_get bang") { x_bang_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get bang null") { x_bang_Float_get(null) }
    check("Float_get ifv") { x_ifv_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get ifv null") { x_ifv_Float_get(null) }
    check("Float_get whenv") { x_whenv_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get whenv null") { x_whenv_Float_get(null) }
    check("Float_get tryv") { x_tryv_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get tryv null") { x_tryv_Float_get(null) }
    check("Float_get lam") { x_lam_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get lam null") { x_lam_Float_get(null) }
    check("Float_get vararg") { x_vararg_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get vararg null") { x_vararg_Float_get(null) }
    check("Float_get takeIf") { x_takeIf_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get takeIf null") { x_takeIf_Float_get(null) }
    check("Float_get box") { x_box_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get box null") { x_box_Float_get(null) }
    check("Float_get asQ") { x_asQ_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get asQ null") { x_asQ_Float_get(null) }
    check("Float_get arith") { x_arith_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get arith null") { x_arith_Float_get(null) }
    check("Float_get arithSmart") { x_arithSmart_Float_get(mapOf("a" to 2.5f)) }
    check("Float_get arithSmart null") { x_arithSmart_Float_get(null) }
    check("Float_idx param") { rPar_Float_idx(listOf(2.5f)) }
    check("Float_idx param null") { rPar_Float_idx(null) }
    check("Float_idx val") { rVal_Float_idx() }
    check("Float_idx var") { rVar_Float_idx() }
    check("Float_idx prop") { rProp_Float_idx() }
    check("Float_idx call") { rCall_Float_idx(true) }
    check("Float_idx call null") { rCall_Float_idx(false) }
    check("Float_idx inlined param") { iPar_Float_idx(listOf(2.5f)) }
    check("Float_idx inlined prop") { iProp_Float_idx() }
    check("Float_idx inlined lib call") { iCall_Float_idx(true) }
    check("Float_idx inlined lib call null") { iCall_Float_idx(false) }
    check("Float_first param") { rPar_Float_first(listOf(2.5f)) }
    check("Float_first param null") { rPar_Float_first(null) }
    check("Float_first val") { rVal_Float_first() }
    check("Float_first var") { rVar_Float_first() }
    check("Float_first prop") { rProp_Float_first() }
    check("Float_first call") { rCall_Float_first(true) }
    check("Float_first call null") { rCall_Float_first(false) }
    check("Float_first inlined param") { iPar_Float_first(listOf(2.5f)) }
    check("Float_first inlined prop") { iProp_Float_first() }
    check("Float_first inlined lib call") { iCall_Float_first(true) }
    check("Float_first inlined lib call null") { iCall_Float_first(false) }
    check("Float_item param") { rPar_Float_item(Box<Float>(2.5f)) }
    check("Float_item param null") { rPar_Float_item(null) }
    check("Float_item val") { rVal_Float_item() }
    check("Float_item var") { rVar_Float_item() }
    check("Float_item prop") { rProp_Float_item() }
    check("Float_item call") { rCall_Float_item(true) }
    check("Float_item call null") { rCall_Float_item(false) }
    check("Float_item inlined param") { iPar_Float_item(Box<Float>(2.5f)) }
    check("Float_item inlined prop") { iProp_Float_item() }
    check("Float_item inlined lib call") { iCall_Float_item(true) }
    check("Float_item inlined lib call null") { iCall_Float_item(false) }
    check("Float_item typedVal") { x_typedVal_Float_item(Box<Float>(2.5f)) }
    check("Float_item typedVal null") { x_typedVal_Float_item(null) }
    check("Float_item val") { x_val_Float_item(Box<Float>(2.5f)) }
    check("Float_item val null") { x_val_Float_item(null) }
    check("Float_item var") { x_var_Float_item(Box<Float>(2.5f)) }
    check("Float_item var null") { x_var_Float_item(null) }
    check("Float_item elvis") { x_elvis_Float_item(Box<Float>(2.5f)) }
    check("Float_item elvis null") { x_elvis_Float_item(null) }
    check("Float_item elvisOther") { x_elvisOther_Float_item(Box<Float>(2.5f)) }
    check("Float_item elvisOther null") { x_elvisOther_Float_item(null) }
    check("Float_item elvisRet") { x_elvisRet_Float_item(Box<Float>(2.5f)) }
    check("Float_item elvisRet null") { x_elvisRet_Float_item(null) }
    check("Float_item elvisThrow") { x_elvisThrow_Float_item(Box<Float>(2.5f)) }
    check("Float_item elvisThrow null") { x_elvisThrow_Float_item(null) }
    check("Float_item any") { x_any_Float_item(Box<Float>(2.5f)) }
    check("Float_item any null") { x_any_Float_item(null) }
    check("Float_item anyVal") { x_anyVal_Float_item(Box<Float>(2.5f)) }
    check("Float_item anyVal null") { x_anyVal_Float_item(null) }
    check("Float_item generic") { x_generic_Float_item(Box<Float>(2.5f)) }
    check("Float_item generic null") { x_generic_Float_item(null) }
    check("Float_item genericT") { x_genericT_Float_item(Box<Float>(2.5f)) }
    check("Float_item genericT null") { x_genericT_Float_item(null) }
    check("Float_item list") { x_list_Float_item(Box<Float>(2.5f)) }
    check("Float_item list null") { x_list_Float_item(null) }
    check("Float_item template") { x_template_Float_item(Box<Float>(2.5f)) }
    check("Float_item template null") { x_template_Float_item(null) }
    check("Float_item smart") { x_smart_Float_item(Box<Float>(2.5f)) }
    check("Float_item smart null") { x_smart_Float_item(null) }
    check("Float_item chainLet") { x_chainLet_Float_item(Box<Float>(2.5f)) }
    check("Float_item chainLet null") { x_chainLet_Float_item(null) }
    check("Float_item chainLet2") { x_chainLet2_Float_item(Box<Float>(2.5f)) }
    check("Float_item chainLet2 null") { x_chainLet2_Float_item(null) }
    check("Float_item eq") { x_eq_Float_item(Box<Float>(2.5f)) }
    check("Float_item eq null") { x_eq_Float_item(null) }
    check("Float_item bang") { x_bang_Float_item(Box<Float>(2.5f)) }
    check("Float_item bang null") { x_bang_Float_item(null) }
    check("Float_item ifv") { x_ifv_Float_item(Box<Float>(2.5f)) }
    check("Float_item ifv null") { x_ifv_Float_item(null) }
    check("Float_item whenv") { x_whenv_Float_item(Box<Float>(2.5f)) }
    check("Float_item whenv null") { x_whenv_Float_item(null) }
    check("Float_item tryv") { x_tryv_Float_item(Box<Float>(2.5f)) }
    check("Float_item tryv null") { x_tryv_Float_item(null) }
    check("Float_item lam") { x_lam_Float_item(Box<Float>(2.5f)) }
    check("Float_item lam null") { x_lam_Float_item(null) }
    check("Float_item vararg") { x_vararg_Float_item(Box<Float>(2.5f)) }
    check("Float_item vararg null") { x_vararg_Float_item(null) }
    check("Float_item takeIf") { x_takeIf_Float_item(Box<Float>(2.5f)) }
    check("Float_item takeIf null") { x_takeIf_Float_item(null) }
    check("Float_item box") { x_box_Float_item(Box<Float>(2.5f)) }
    check("Float_item box null") { x_box_Float_item(null) }
    check("Float_item asQ") { x_asQ_Float_item(Box<Float>(2.5f)) }
    check("Float_item asQ null") { x_asQ_Float_item(null) }
    check("Float_item arith") { x_arith_Float_item(Box<Float>(2.5f)) }
    check("Float_item arith null") { x_arith_Float_item(null) }
    check("Float_item arithSmart") { x_arithSmart_Float_item(Box<Float>(2.5f)) }
    check("Float_item arithSmart null") { x_arithSmart_Float_item(null) }
    check("Float_slot param") { rPar_Float_slot(Box<Float>(2.5f)) }
    check("Float_slot param null") { rPar_Float_slot(null) }
    check("Float_slot val") { rVal_Float_slot() }
    check("Float_slot var") { rVar_Float_slot() }
    check("Float_slot prop") { rProp_Float_slot() }
    check("Float_slot call") { rCall_Float_slot(true) }
    check("Float_slot call null") { rCall_Float_slot(false) }
    check("Float_slot inlined param") { iPar_Float_slot(Box<Float>(2.5f)) }
    check("Float_slot inlined prop") { iProp_Float_slot() }
    check("Float_slot inlined lib call") { iCall_Float_slot(true) }
    check("Float_slot inlined lib call null") { iCall_Float_slot(false) }
    check("Float_fn param") { rPar_Float_fn(Box<Float>(2.5f)) }
    check("Float_fn param null") { rPar_Float_fn(null) }
    check("Float_fn val") { rVal_Float_fn() }
    check("Float_fn var") { rVar_Float_fn() }
    check("Float_fn prop") { rProp_Float_fn() }
    check("Float_fn call") { rCall_Float_fn(true) }
    check("Float_fn call null") { rCall_Float_fn(false) }
    check("Float_fn inlined param") { iPar_Float_fn(Box<Float>(2.5f)) }
    check("Float_fn inlined prop") { iProp_Float_fn() }
    check("Float_fn inlined lib call") { iCall_Float_fn(true) }
    check("Float_fn inlined lib call null") { iCall_Float_fn(false) }
    check("Float_put param") { rPar_Float_put(mutableMapOf("a" to 2.5f)) }
    check("Float_put param null") { rPar_Float_put(null) }
    check("Float_put val") { rVal_Float_put() }
    check("Float_put var") { rVar_Float_put() }
    check("Float_put prop") { rProp_Float_put() }
    check("Float_put call") { rCall_Float_put(true) }
    check("Float_put call null") { rCall_Float_put(false) }
    check("Float_put inlined param") { iPar_Float_put(mutableMapOf("a" to 2.5f)) }
}
fun part450() {
    check("Float_put inlined prop") { iProp_Float_put() }
    check("Float_put inlined lib call") { iCall_Float_put(true) }
    check("Float_put inlined lib call null") { iCall_Float_put(false) }
    check("Float ext on nullable") { vr_Float(2.5f) }
    check("Float ext on nullable null") { vr_Float(null) }
    check("Float let libId") { vl_Float(2.5f) }
    check("Float let libId null") { vl_Float(null) }
    check("Float let 1") { vh_Float(2.5f) }
    check("Float libGet") { lg_Float(mapOf("a" to 2.5f)) }
    check("Float libGet null") { lg_Float(null) }
    check("Float libOr") { lo_Float(2.5f) }
    check("Float libOr null") { lo_Float(null) }
    check("Float ?: same") { el_Float_same(2.5f) }
    check("Float ?: same null") { el_Float_same(null) }
    check("Float ?: txt") { el_Float_txt(2.5f) }
    check("Float ?: txt null") { el_Float_txt(null) }
    check("Float ?: lng") { el_Float_lng(2.5f) }
    check("Float ?: lng null") { el_Float_lng(null) }
    check("Float ?: dbl") { el_Float_dbl(2.5f) }
    check("Float ?: dbl null") { el_Float_dbl(null) }
    check("Float ?: int") { el_Float_int(2.5f) }
    check("Float ?: int null") { el_Float_int(null) }
    check("Float ?: bool") { el_Float_bool(2.5f) }
    check("Float ?: bool null") { el_Float_bool(null) }
    check("Float ?: null") { el_Float_null(2.5f) }
    check("Float ?: null null") { el_Float_null(null) }
    check("Float ?: list") { el_Float_list(2.5f) }
    check("Float ?: list null") { el_Float_list(null) }
    check("Float ?: en") { el_Float_en(2.5f) }
    check("Float ?: en null") { el_Float_en(null) }
    check("Float ?: nullable") { en_Float(2.5f, 7.5f) }
    check("Float ?: nullable 2") { en_Float(null, 7.5f) }
    check("Float ?: nullable 3") { en_Float(null, null) }
    check("Float chain") { e3_Float(null, 2.5f) }
    check("Float chain 2") { e3_Float(null, null) }
    check("Float ?: generic") { ega_Float(null, mapOf("a" to 2.5f)) }
    check("Float ?: generic 2") { ega_Float(7.5f, mapOf("a" to 2.5f)) }
    check("Float ?: smart") { esm_Float(null, 2.5f) }
    check("Float ?: smart 2") { esm_Float(7.5f, 2.5f) }
    check("Float is-smart ?:") { esa_Float(2.5f, null) }
    check("Float is-smart ?: 2") { esa_Float(null, 2.5f) }
    check("Float ?: return") { er_Float(2.5f) }
    check("Float ?: return null") { er_Float(null) }
    check("Float ?: throw") { et_Float(2.5f) }
    check("Float ?: throw null") { et_Float(null) }
    check("Float inlined ?:") { ei_Float(null, 2.5f) }
    check("Float ?: run null") { ev_Float(null) }
    check("Float ?: takeIf") { ek_Float(null) }
    check("Float ?: takeIf 2") { ek_Float(2.5f) }
    check("Float !!") { eb_Float(2.5f) }
    check("Float !! null") { eb_Float(null) }
    check("Float !! generic") { ebg_Float(mapOf("a" to 2.5f)) }
    check("Float !! generic null") { ebg_Float(mapOf()) }
    check("Float !! inlined") { ebi_Float(mapOf("a" to 2.5f)) }
    check("Float as?") { ec_Float(2.5f) }
    check("Float as? miss") { ec_Float(listOf(1)) }
    check("Float as? ?:") { ece_Float(2.5f) }
    check("Float as? ?: miss") { ece_Float(listOf(1)) }
    check("Float if generic") { ji_Float(true, mapOf("a" to 2.5f)) }
    check("Float if generic null") { ji_Float(false, mapOf("a" to 2.5f)) }
    check("Float if any") { jj_Float(true, 2.5f) }
    check("Float if any null") { jj_Float(true, null) }
    check("Float when 0") { jw_Float(0, mapOf("a" to 2.5f), 2.5f) }
    check("Float when 1") { jw_Float(1, mapOf("a" to 2.5f), 2.5f) }
    check("Float when 2") { jw_Float(2, mapOf("a" to 2.5f), 2.5f) }
    check("Float when 3") { jw_Float(3, mapOf("a" to 2.5f), 2.5f) }
    check("Float when 4") { jw_Float(4, mapOf("a" to 2.5f), 2.5f) }
    check("Float try") { jt_Float(mapOf("a" to 2.5f)) }
    check("Float member a") { G_Float(Box(2.5f), null).a() }
    check("Float member a null") { G_Float(null, null).a() }
    check("Float member s") { G_Float(Box(2.5f), null).s() }
    check("Float member s null") { G_Float(null, null).s() }
    check("Float member d") { G_Float(Box(2.5f), null).d() }
    check("Float member d null") { G_Float(null, null).d() }
    check("UByte_get param") { rPar_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get param null") { rPar_UByte_get(null) }
    check("UByte_get val") { rVal_UByte_get() }
    check("UByte_get var") { rVar_UByte_get() }
    check("UByte_get prop") { rProp_UByte_get() }
    check("UByte_get call") { rCall_UByte_get(true) }
    check("UByte_get call null") { rCall_UByte_get(false) }
    check("UByte_get inlined param") { iPar_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get inlined prop") { iProp_UByte_get() }
    check("UByte_get inlined lib call") { iCall_UByte_get(true) }
    check("UByte_get inlined lib call null") { iCall_UByte_get(false) }
    check("UByte_get typedVal") { x_typedVal_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get typedVal null") { x_typedVal_UByte_get(null) }
    check("UByte_get val") { x_val_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get val null") { x_val_UByte_get(null) }
    check("UByte_get var") { x_var_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get var null") { x_var_UByte_get(null) }
    check("UByte_get elvis") { x_elvis_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get elvis null") { x_elvis_UByte_get(null) }
    check("UByte_get elvisOther") { x_elvisOther_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get elvisOther null") { x_elvisOther_UByte_get(null) }
    check("UByte_get elvisRet") { x_elvisRet_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get elvisRet null") { x_elvisRet_UByte_get(null) }
    check("UByte_get elvisThrow") { x_elvisThrow_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get elvisThrow null") { x_elvisThrow_UByte_get(null) }
    check("UByte_get any") { x_any_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get any null") { x_any_UByte_get(null) }
    check("UByte_get anyVal") { x_anyVal_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get anyVal null") { x_anyVal_UByte_get(null) }
    check("UByte_get generic") { x_generic_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get generic null") { x_generic_UByte_get(null) }
    check("UByte_get genericT") { x_genericT_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get genericT null") { x_genericT_UByte_get(null) }
    check("UByte_get list") { x_list_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get list null") { x_list_UByte_get(null) }
    check("UByte_get template") { x_template_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get template null") { x_template_UByte_get(null) }
    check("UByte_get smart") { x_smart_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get smart null") { x_smart_UByte_get(null) }
    check("UByte_get chainLet") { x_chainLet_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get chainLet null") { x_chainLet_UByte_get(null) }
    check("UByte_get chainLet2") { x_chainLet2_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get chainLet2 null") { x_chainLet2_UByte_get(null) }
    check("UByte_get eq") { x_eq_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get eq null") { x_eq_UByte_get(null) }
    check("UByte_get bang") { x_bang_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get bang null") { x_bang_UByte_get(null) }
    check("UByte_get ifv") { x_ifv_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get ifv null") { x_ifv_UByte_get(null) }
    check("UByte_get whenv") { x_whenv_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get whenv null") { x_whenv_UByte_get(null) }
    check("UByte_get tryv") { x_tryv_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get tryv null") { x_tryv_UByte_get(null) }
    check("UByte_get lam") { x_lam_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get lam null") { x_lam_UByte_get(null) }
    check("UByte_get vararg") { x_vararg_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get vararg null") { x_vararg_UByte_get(null) }
    check("UByte_get takeIf") { x_takeIf_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get takeIf null") { x_takeIf_UByte_get(null) }
    check("UByte_get box") { x_box_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get box null") { x_box_UByte_get(null) }
    check("UByte_get asQ") { x_asQ_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get asQ null") { x_asQ_UByte_get(null) }
    check("UByte_get text") { x_text_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get text null") { x_text_UByte_get(null) }
    check("UByte_get arith") { x_arith_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get arith null") { x_arith_UByte_get(null) }
    check("UByte_get arithSmart") { x_arithSmart_UByte_get(mapOf("a" to 200.toUByte())) }
    check("UByte_get arithSmart null") { x_arithSmart_UByte_get(null) }
    check("UByte_idx param") { rPar_UByte_idx(listOf(200.toUByte())) }
    check("UByte_idx param null") { rPar_UByte_idx(null) }
    check("UByte_idx val") { rVal_UByte_idx() }
    check("UByte_idx var") { rVar_UByte_idx() }
    check("UByte_idx prop") { rProp_UByte_idx() }
    check("UByte_idx call") { rCall_UByte_idx(true) }
    check("UByte_idx call null") { rCall_UByte_idx(false) }
}
fun part600() {
    check("UByte_idx inlined param") { iPar_UByte_idx(listOf(200.toUByte())) }
    check("UByte_idx inlined prop") { iProp_UByte_idx() }
    check("UByte_idx inlined lib call") { iCall_UByte_idx(true) }
    check("UByte_idx inlined lib call null") { iCall_UByte_idx(false) }
    check("UByte_first param") { rPar_UByte_first(listOf(200.toUByte())) }
    check("UByte_first param null") { rPar_UByte_first(null) }
    check("UByte_first val") { rVal_UByte_first() }
    check("UByte_first var") { rVar_UByte_first() }
    check("UByte_first prop") { rProp_UByte_first() }
    check("UByte_first call") { rCall_UByte_first(true) }
    check("UByte_first call null") { rCall_UByte_first(false) }
    check("UByte_first inlined param") { iPar_UByte_first(listOf(200.toUByte())) }
    check("UByte_first inlined prop") { iProp_UByte_first() }
    check("UByte_first inlined lib call") { iCall_UByte_first(true) }
    check("UByte_first inlined lib call null") { iCall_UByte_first(false) }
    check("UByte_item param") { rPar_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item param null") { rPar_UByte_item(null) }
    check("UByte_item val") { rVal_UByte_item() }
    check("UByte_item var") { rVar_UByte_item() }
    check("UByte_item prop") { rProp_UByte_item() }
    check("UByte_item call") { rCall_UByte_item(true) }
    check("UByte_item call null") { rCall_UByte_item(false) }
    check("UByte_item inlined param") { iPar_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item inlined prop") { iProp_UByte_item() }
    check("UByte_item inlined lib call") { iCall_UByte_item(true) }
    check("UByte_item inlined lib call null") { iCall_UByte_item(false) }
    check("UByte_item typedVal") { x_typedVal_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item typedVal null") { x_typedVal_UByte_item(null) }
    check("UByte_item val") { x_val_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item val null") { x_val_UByte_item(null) }
    check("UByte_item var") { x_var_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item var null") { x_var_UByte_item(null) }
    check("UByte_item elvis") { x_elvis_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item elvis null") { x_elvis_UByte_item(null) }
    check("UByte_item elvisOther") { x_elvisOther_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item elvisOther null") { x_elvisOther_UByte_item(null) }
    check("UByte_item elvisRet") { x_elvisRet_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item elvisRet null") { x_elvisRet_UByte_item(null) }
    check("UByte_item elvisThrow") { x_elvisThrow_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item elvisThrow null") { x_elvisThrow_UByte_item(null) }
    check("UByte_item any") { x_any_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item any null") { x_any_UByte_item(null) }
    check("UByte_item anyVal") { x_anyVal_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item anyVal null") { x_anyVal_UByte_item(null) }
    check("UByte_item generic") { x_generic_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item generic null") { x_generic_UByte_item(null) }
    check("UByte_item genericT") { x_genericT_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item genericT null") { x_genericT_UByte_item(null) }
    check("UByte_item list") { x_list_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item list null") { x_list_UByte_item(null) }
    check("UByte_item template") { x_template_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item template null") { x_template_UByte_item(null) }
    check("UByte_item smart") { x_smart_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item smart null") { x_smart_UByte_item(null) }
    check("UByte_item chainLet") { x_chainLet_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item chainLet null") { x_chainLet_UByte_item(null) }
    check("UByte_item chainLet2") { x_chainLet2_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item chainLet2 null") { x_chainLet2_UByte_item(null) }
    check("UByte_item eq") { x_eq_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item eq null") { x_eq_UByte_item(null) }
    check("UByte_item bang") { x_bang_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item bang null") { x_bang_UByte_item(null) }
    check("UByte_item ifv") { x_ifv_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item ifv null") { x_ifv_UByte_item(null) }
    check("UByte_item whenv") { x_whenv_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item whenv null") { x_whenv_UByte_item(null) }
    check("UByte_item tryv") { x_tryv_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item tryv null") { x_tryv_UByte_item(null) }
    check("UByte_item lam") { x_lam_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item lam null") { x_lam_UByte_item(null) }
    check("UByte_item vararg") { x_vararg_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item vararg null") { x_vararg_UByte_item(null) }
    check("UByte_item takeIf") { x_takeIf_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item takeIf null") { x_takeIf_UByte_item(null) }
    check("UByte_item box") { x_box_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item box null") { x_box_UByte_item(null) }
    check("UByte_item asQ") { x_asQ_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item asQ null") { x_asQ_UByte_item(null) }
    check("UByte_item text") { x_text_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item text null") { x_text_UByte_item(null) }
    check("UByte_item arith") { x_arith_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item arith null") { x_arith_UByte_item(null) }
    check("UByte_item arithSmart") { x_arithSmart_UByte_item(Box<UByte>(200.toUByte())) }
    check("UByte_item arithSmart null") { x_arithSmart_UByte_item(null) }
    check("UByte_slot param") { rPar_UByte_slot(Box<UByte>(200.toUByte())) }
    check("UByte_slot param null") { rPar_UByte_slot(null) }
    check("UByte_slot val") { rVal_UByte_slot() }
    check("UByte_slot var") { rVar_UByte_slot() }
    check("UByte_slot prop") { rProp_UByte_slot() }
    check("UByte_slot call") { rCall_UByte_slot(true) }
    check("UByte_slot call null") { rCall_UByte_slot(false) }
    check("UByte_slot inlined param") { iPar_UByte_slot(Box<UByte>(200.toUByte())) }
    check("UByte_slot inlined prop") { iProp_UByte_slot() }
    check("UByte_slot inlined lib call") { iCall_UByte_slot(true) }
    check("UByte_slot inlined lib call null") { iCall_UByte_slot(false) }
    check("UByte_fn param") { rPar_UByte_fn(Box<UByte>(200.toUByte())) }
    check("UByte_fn param null") { rPar_UByte_fn(null) }
    check("UByte_fn val") { rVal_UByte_fn() }
    check("UByte_fn var") { rVar_UByte_fn() }
    check("UByte_fn prop") { rProp_UByte_fn() }
    check("UByte_fn call") { rCall_UByte_fn(true) }
    check("UByte_fn call null") { rCall_UByte_fn(false) }
    check("UByte_fn inlined param") { iPar_UByte_fn(Box<UByte>(200.toUByte())) }
    check("UByte_fn inlined prop") { iProp_UByte_fn() }
    check("UByte_fn inlined lib call") { iCall_UByte_fn(true) }
    check("UByte_fn inlined lib call null") { iCall_UByte_fn(false) }
    check("UByte_put param") { rPar_UByte_put(mutableMapOf("a" to 200.toUByte())) }
    check("UByte_put param null") { rPar_UByte_put(null) }
    check("UByte_put val") { rVal_UByte_put() }
    check("UByte_put var") { rVar_UByte_put() }
    check("UByte_put prop") { rProp_UByte_put() }
    check("UByte_put call") { rCall_UByte_put(true) }
    check("UByte_put call null") { rCall_UByte_put(false) }
    check("UByte_put inlined param") { iPar_UByte_put(mutableMapOf("a" to 200.toUByte())) }
    check("UByte_put inlined prop") { iProp_UByte_put() }
    check("UByte_put inlined lib call") { iCall_UByte_put(true) }
    check("UByte_put inlined lib call null") { iCall_UByte_put(false) }
    check("UByte ext on nullable") { vr_UByte(200.toUByte()) }
    check("UByte ext on nullable null") { vr_UByte(null) }
    check("UByte let libId") { vl_UByte(200.toUByte()) }
    check("UByte let libId null") { vl_UByte(null) }
    check("UByte let 1") { vh_UByte(200.toUByte()) }
    check("UByte libGet") { lg_UByte(mapOf("a" to 200.toUByte())) }
    check("UByte libGet null") { lg_UByte(null) }
    check("UByte libOr") { lo_UByte(200.toUByte()) }
    check("UByte libOr null") { lo_UByte(null) }
    check("UByte ?: same") { el_UByte_same(200.toUByte()) }
    check("UByte ?: same null") { el_UByte_same(null) }
    check("UByte ?: txt") { el_UByte_txt(200.toUByte()) }
    check("UByte ?: txt null") { el_UByte_txt(null) }
    check("UByte ?: lng") { el_UByte_lng(200.toUByte()) }
    check("UByte ?: lng null") { el_UByte_lng(null) }
    check("UByte ?: dbl") { el_UByte_dbl(200.toUByte()) }
    check("UByte ?: dbl null") { el_UByte_dbl(null) }
    check("UByte ?: int") { el_UByte_int(200.toUByte()) }
    check("UByte ?: int null") { el_UByte_int(null) }
    check("UByte ?: bool") { el_UByte_bool(200.toUByte()) }
    check("UByte ?: bool null") { el_UByte_bool(null) }
    check("UByte ?: null") { el_UByte_null(200.toUByte()) }
    check("UByte ?: null null") { el_UByte_null(null) }
    check("UByte ?: list") { el_UByte_list(200.toUByte()) }
    check("UByte ?: list null") { el_UByte_list(null) }
    check("UByte ?: en") { el_UByte_en(200.toUByte()) }
    check("UByte ?: en null") { el_UByte_en(null) }
    check("UByte ?: nullable") { en_UByte(200.toUByte(), 9.toUByte()) }
    check("UByte ?: nullable 2") { en_UByte(null, 9.toUByte()) }
    check("UByte ?: nullable 3") { en_UByte(null, null) }
    check("UByte chain") { e3_UByte(null, 200.toUByte()) }
    check("UByte chain 2") { e3_UByte(null, null) }
    check("UByte ?: generic") { ega_UByte(null, mapOf("a" to 200.toUByte())) }
}
fun part750() {
    check("UByte ?: generic 2") { ega_UByte(9.toUByte(), mapOf("a" to 200.toUByte())) }
    check("UByte ?: smart") { esm_UByte(null, 200.toUByte()) }
    check("UByte ?: smart 2") { esm_UByte(9.toUByte(), 200.toUByte()) }
    check("UByte is-smart ?:") { esa_UByte(200.toUByte(), null) }
    check("UByte is-smart ?: 2") { esa_UByte(null, 200.toUByte()) }
    check("UByte ?: return") { er_UByte(200.toUByte()) }
    check("UByte ?: return null") { er_UByte(null) }
    check("UByte ?: throw") { et_UByte(200.toUByte()) }
    check("UByte ?: throw null") { et_UByte(null) }
    check("UByte inlined ?:") { ei_UByte(null, 200.toUByte()) }
    check("UByte ?: run null") { ev_UByte(null) }
    check("UByte ?: takeIf") { ek_UByte(null) }
    check("UByte ?: takeIf 2") { ek_UByte(200.toUByte()) }
    check("UByte !!") { eb_UByte(200.toUByte()) }
    check("UByte !! null") { eb_UByte(null) }
    check("UByte !! generic") { ebg_UByte(mapOf("a" to 200.toUByte())) }
    check("UByte !! generic null") { ebg_UByte(mapOf()) }
    check("UByte !! inlined") { ebi_UByte(mapOf("a" to 200.toUByte())) }
    check("UByte as?") { ec_UByte(200.toUByte()) }
    check("UByte as? miss") { ec_UByte(listOf(1)) }
    check("UByte as? ?:") { ece_UByte(200.toUByte()) }
    check("UByte as? ?: miss") { ece_UByte(listOf(1)) }
    check("UByte if generic") { ji_UByte(true, mapOf("a" to 200.toUByte())) }
    check("UByte if generic null") { ji_UByte(false, mapOf("a" to 200.toUByte())) }
    check("UByte if any") { jj_UByte(true, 200.toUByte()) }
    check("UByte if any null") { jj_UByte(true, null) }
    check("UByte when 0") { jw_UByte(0, mapOf("a" to 200.toUByte()), 200.toUByte()) }
    check("UByte when 1") { jw_UByte(1, mapOf("a" to 200.toUByte()), 200.toUByte()) }
    check("UByte when 2") { jw_UByte(2, mapOf("a" to 200.toUByte()), 200.toUByte()) }
    check("UByte when 3") { jw_UByte(3, mapOf("a" to 200.toUByte()), 200.toUByte()) }
    check("UByte when 4") { jw_UByte(4, mapOf("a" to 200.toUByte()), 200.toUByte()) }
    check("UByte try") { jt_UByte(mapOf("a" to 200.toUByte())) }
    check("UByte member a") { G_UByte(Box(200.toUByte()), null).a() }
    check("UByte member a null") { G_UByte(null, null).a() }
    check("UByte member s") { G_UByte(Box(200.toUByte()), null).s() }
    check("UByte member s null") { G_UByte(null, null).s() }
    check("UByte member d") { G_UByte(Box(200.toUByte()), null).d() }
    check("UByte member d null") { G_UByte(null, null).d() }
    check("Enum_get param") { rPar_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get param null") { rPar_Enum_get(null) }
    check("Enum_get val") { rVal_Enum_get() }
    check("Enum_get var") { rVar_Enum_get() }
    check("Enum_get prop") { rProp_Enum_get() }
    check("Enum_get call") { rCall_Enum_get(true) }
    check("Enum_get call null") { rCall_Enum_get(false) }
    check("Enum_get inlined param") { iPar_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get inlined prop") { iProp_Enum_get() }
    check("Enum_get inlined lib call") { iCall_Enum_get(true) }
    check("Enum_get inlined lib call null") { iCall_Enum_get(false) }
    check("Enum_get typedVal") { x_typedVal_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get typedVal null") { x_typedVal_Enum_get(null) }
    check("Enum_get val") { x_val_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get val null") { x_val_Enum_get(null) }
    check("Enum_get var") { x_var_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get var null") { x_var_Enum_get(null) }
    check("Enum_get elvis") { x_elvis_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get elvis null") { x_elvis_Enum_get(null) }
    check("Enum_get elvisOther") { x_elvisOther_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get elvisOther null") { x_elvisOther_Enum_get(null) }
    check("Enum_get elvisRet") { x_elvisRet_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get elvisRet null") { x_elvisRet_Enum_get(null) }
    check("Enum_get elvisThrow") { x_elvisThrow_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get elvisThrow null") { x_elvisThrow_Enum_get(null) }
    check("Enum_get any") { x_any_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get any null") { x_any_Enum_get(null) }
    check("Enum_get anyVal") { x_anyVal_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get anyVal null") { x_anyVal_Enum_get(null) }
    check("Enum_get generic") { x_generic_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get generic null") { x_generic_Enum_get(null) }
    check("Enum_get genericT") { x_genericT_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get genericT null") { x_genericT_Enum_get(null) }
    check("Enum_get list") { x_list_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get list null") { x_list_Enum_get(null) }
    check("Enum_get template") { x_template_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get template null") { x_template_Enum_get(null) }
    check("Enum_get smart") { x_smart_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get smart null") { x_smart_Enum_get(null) }
    check("Enum_get chainLet") { x_chainLet_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get chainLet null") { x_chainLet_Enum_get(null) }
    check("Enum_get chainLet2") { x_chainLet2_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get chainLet2 null") { x_chainLet2_Enum_get(null) }
    check("Enum_get eq") { x_eq_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get eq null") { x_eq_Enum_get(null) }
    check("Enum_get bang") { x_bang_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get bang null") { x_bang_Enum_get(null) }
    check("Enum_get ifv") { x_ifv_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get ifv null") { x_ifv_Enum_get(null) }
    check("Enum_get whenv") { x_whenv_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get whenv null") { x_whenv_Enum_get(null) }
    check("Enum_get tryv") { x_tryv_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get tryv null") { x_tryv_Enum_get(null) }
    check("Enum_get lam") { x_lam_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get lam null") { x_lam_Enum_get(null) }
    check("Enum_get vararg") { x_vararg_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get vararg null") { x_vararg_Enum_get(null) }
    check("Enum_get takeIf") { x_takeIf_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get takeIf null") { x_takeIf_Enum_get(null) }
    check("Enum_get box") { x_box_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get box null") { x_box_Enum_get(null) }
    check("Enum_get asQ") { x_asQ_Enum_get(mapOf("a" to Level.B)) }
    check("Enum_get asQ null") { x_asQ_Enum_get(null) }
    check("Enum_idx param") { rPar_Enum_idx(listOf(Level.B)) }
    check("Enum_idx param null") { rPar_Enum_idx(null) }
    check("Enum_idx val") { rVal_Enum_idx() }
    check("Enum_idx var") { rVar_Enum_idx() }
    check("Enum_idx prop") { rProp_Enum_idx() }
    check("Enum_idx call") { rCall_Enum_idx(true) }
    check("Enum_idx call null") { rCall_Enum_idx(false) }
    check("Enum_idx inlined param") { iPar_Enum_idx(listOf(Level.B)) }
    check("Enum_idx inlined prop") { iProp_Enum_idx() }
    check("Enum_idx inlined lib call") { iCall_Enum_idx(true) }
    check("Enum_idx inlined lib call null") { iCall_Enum_idx(false) }
    check("Enum_first param") { rPar_Enum_first(listOf(Level.B)) }
    check("Enum_first param null") { rPar_Enum_first(null) }
    check("Enum_first val") { rVal_Enum_first() }
    check("Enum_first var") { rVar_Enum_first() }
    check("Enum_first prop") { rProp_Enum_first() }
    check("Enum_first call") { rCall_Enum_first(true) }
    check("Enum_first call null") { rCall_Enum_first(false) }
    check("Enum_first inlined param") { iPar_Enum_first(listOf(Level.B)) }
    check("Enum_first inlined prop") { iProp_Enum_first() }
    check("Enum_first inlined lib call") { iCall_Enum_first(true) }
    check("Enum_first inlined lib call null") { iCall_Enum_first(false) }
    check("Enum_item param") { rPar_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item param null") { rPar_Enum_item(null) }
    check("Enum_item val") { rVal_Enum_item() }
    check("Enum_item var") { rVar_Enum_item() }
    check("Enum_item prop") { rProp_Enum_item() }
    check("Enum_item call") { rCall_Enum_item(true) }
    check("Enum_item call null") { rCall_Enum_item(false) }
    check("Enum_item inlined param") { iPar_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item inlined prop") { iProp_Enum_item() }
    check("Enum_item inlined lib call") { iCall_Enum_item(true) }
    check("Enum_item inlined lib call null") { iCall_Enum_item(false) }
    check("Enum_item typedVal") { x_typedVal_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item typedVal null") { x_typedVal_Enum_item(null) }
    check("Enum_item val") { x_val_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item val null") { x_val_Enum_item(null) }
    check("Enum_item var") { x_var_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item var null") { x_var_Enum_item(null) }
    check("Enum_item elvis") { x_elvis_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item elvis null") { x_elvis_Enum_item(null) }
    check("Enum_item elvisOther") { x_elvisOther_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item elvisOther null") { x_elvisOther_Enum_item(null) }
    check("Enum_item elvisRet") { x_elvisRet_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item elvisRet null") { x_elvisRet_Enum_item(null) }
    check("Enum_item elvisThrow") { x_elvisThrow_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item elvisThrow null") { x_elvisThrow_Enum_item(null) }
    check("Enum_item any") { x_any_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item any null") { x_any_Enum_item(null) }
}
fun part900() {
    check("Enum_item anyVal") { x_anyVal_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item anyVal null") { x_anyVal_Enum_item(null) }
    check("Enum_item generic") { x_generic_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item generic null") { x_generic_Enum_item(null) }
    check("Enum_item genericT") { x_genericT_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item genericT null") { x_genericT_Enum_item(null) }
    check("Enum_item list") { x_list_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item list null") { x_list_Enum_item(null) }
    check("Enum_item template") { x_template_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item template null") { x_template_Enum_item(null) }
    check("Enum_item smart") { x_smart_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item smart null") { x_smart_Enum_item(null) }
    check("Enum_item chainLet") { x_chainLet_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item chainLet null") { x_chainLet_Enum_item(null) }
    check("Enum_item chainLet2") { x_chainLet2_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item chainLet2 null") { x_chainLet2_Enum_item(null) }
    check("Enum_item eq") { x_eq_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item eq null") { x_eq_Enum_item(null) }
    check("Enum_item bang") { x_bang_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item bang null") { x_bang_Enum_item(null) }
    check("Enum_item ifv") { x_ifv_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item ifv null") { x_ifv_Enum_item(null) }
    check("Enum_item whenv") { x_whenv_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item whenv null") { x_whenv_Enum_item(null) }
    check("Enum_item tryv") { x_tryv_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item tryv null") { x_tryv_Enum_item(null) }
    check("Enum_item lam") { x_lam_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item lam null") { x_lam_Enum_item(null) }
    check("Enum_item vararg") { x_vararg_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item vararg null") { x_vararg_Enum_item(null) }
    check("Enum_item takeIf") { x_takeIf_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item takeIf null") { x_takeIf_Enum_item(null) }
    check("Enum_item box") { x_box_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item box null") { x_box_Enum_item(null) }
    check("Enum_item asQ") { x_asQ_Enum_item(Box<Level>(Level.B)) }
    check("Enum_item asQ null") { x_asQ_Enum_item(null) }
    check("Enum_slot param") { rPar_Enum_slot(Box<Level>(Level.B)) }
    check("Enum_slot param null") { rPar_Enum_slot(null) }
    check("Enum_slot val") { rVal_Enum_slot() }
    check("Enum_slot var") { rVar_Enum_slot() }
    check("Enum_slot prop") { rProp_Enum_slot() }
    check("Enum_slot call") { rCall_Enum_slot(true) }
    check("Enum_slot call null") { rCall_Enum_slot(false) }
    check("Enum_slot inlined param") { iPar_Enum_slot(Box<Level>(Level.B)) }
    check("Enum_slot inlined prop") { iProp_Enum_slot() }
    check("Enum_slot inlined lib call") { iCall_Enum_slot(true) }
    check("Enum_slot inlined lib call null") { iCall_Enum_slot(false) }
    check("Enum_fn param") { rPar_Enum_fn(Box<Level>(Level.B)) }
    check("Enum_fn param null") { rPar_Enum_fn(null) }
    check("Enum_fn val") { rVal_Enum_fn() }
    check("Enum_fn var") { rVar_Enum_fn() }
    check("Enum_fn prop") { rProp_Enum_fn() }
    check("Enum_fn call") { rCall_Enum_fn(true) }
    check("Enum_fn call null") { rCall_Enum_fn(false) }
    check("Enum_fn inlined param") { iPar_Enum_fn(Box<Level>(Level.B)) }
    check("Enum_fn inlined prop") { iProp_Enum_fn() }
    check("Enum_fn inlined lib call") { iCall_Enum_fn(true) }
    check("Enum_fn inlined lib call null") { iCall_Enum_fn(false) }
    check("Enum_put param") { rPar_Enum_put(mutableMapOf("a" to Level.B)) }
    check("Enum_put param null") { rPar_Enum_put(null) }
    check("Enum_put val") { rVal_Enum_put() }
    check("Enum_put var") { rVar_Enum_put() }
    check("Enum_put prop") { rProp_Enum_put() }
    check("Enum_put call") { rCall_Enum_put(true) }
    check("Enum_put call null") { rCall_Enum_put(false) }
    check("Enum_put inlined param") { iPar_Enum_put(mutableMapOf("a" to Level.B)) }
    check("Enum_put inlined prop") { iProp_Enum_put() }
    check("Enum_put inlined lib call") { iCall_Enum_put(true) }
    check("Enum_put inlined lib call null") { iCall_Enum_put(false) }
    check("Enum ext on nullable") { vr_Enum(Level.B) }
    check("Enum ext on nullable null") { vr_Enum(null) }
    check("Enum let libId") { vl_Enum(Level.B) }
    check("Enum let libId null") { vl_Enum(null) }
    check("Enum let 1") { vh_Enum(Level.B) }
    check("Enum libGet") { lg_Enum(mapOf("a" to Level.B)) }
    check("Enum libGet null") { lg_Enum(null) }
    check("Enum libOr") { lo_Enum(Level.B) }
    check("Enum libOr null") { lo_Enum(null) }
    check("Enum ?: same") { el_Enum_same(Level.B) }
    check("Enum ?: same null") { el_Enum_same(null) }
    check("Enum ?: txt") { el_Enum_txt(Level.B) }
    check("Enum ?: txt null") { el_Enum_txt(null) }
    check("Enum ?: lng") { el_Enum_lng(Level.B) }
    check("Enum ?: lng null") { el_Enum_lng(null) }
    check("Enum ?: dbl") { el_Enum_dbl(Level.B) }
    check("Enum ?: dbl null") { el_Enum_dbl(null) }
    check("Enum ?: int") { el_Enum_int(Level.B) }
    check("Enum ?: int null") { el_Enum_int(null) }
    check("Enum ?: bool") { el_Enum_bool(Level.B) }
    check("Enum ?: bool null") { el_Enum_bool(null) }
    check("Enum ?: null") { el_Enum_null(Level.B) }
    check("Enum ?: null null") { el_Enum_null(null) }
    check("Enum ?: list") { el_Enum_list(Level.B) }
    check("Enum ?: list null") { el_Enum_list(null) }
    check("Enum ?: en") { el_Enum_en(Level.B) }
    check("Enum ?: en null") { el_Enum_en(null) }
    check("Enum ?: nullable") { en_Enum(Level.B, Level.C) }
    check("Enum ?: nullable 2") { en_Enum(null, Level.C) }
    check("Enum ?: nullable 3") { en_Enum(null, null) }
    check("Enum chain") { e3_Enum(null, Level.B) }
    check("Enum chain 2") { e3_Enum(null, null) }
    check("Enum ?: generic") { ega_Enum(null, mapOf("a" to Level.B)) }
    check("Enum ?: generic 2") { ega_Enum(Level.C, mapOf("a" to Level.B)) }
    check("Enum ?: smart") { esm_Enum(null, Level.B) }
    check("Enum ?: smart 2") { esm_Enum(Level.C, Level.B) }
    check("Enum is-smart ?:") { esa_Enum(Level.B, null) }
    check("Enum is-smart ?: 2") { esa_Enum(null, Level.B) }
    check("Enum ?: return") { er_Enum(Level.B) }
    check("Enum ?: return null") { er_Enum(null) }
    check("Enum ?: throw") { et_Enum(Level.B) }
    check("Enum ?: throw null") { et_Enum(null) }
    check("Enum inlined ?:") { ei_Enum(null, Level.B) }
    check("Enum ?: run null") { ev_Enum(null) }
    check("Enum ?: takeIf") { ek_Enum(null) }
    check("Enum ?: takeIf 2") { ek_Enum(Level.B) }
    check("Enum !!") { eb_Enum(Level.B) }
    check("Enum !! null") { eb_Enum(null) }
    check("Enum !! generic") { ebg_Enum(mapOf("a" to Level.B)) }
    check("Enum !! generic null") { ebg_Enum(mapOf()) }
    check("Enum !! inlined") { ebi_Enum(mapOf("a" to Level.B)) }
    check("Enum as?") { ec_Enum(Level.B) }
    check("Enum as? miss") { ec_Enum(listOf(1)) }
    check("Enum as? ?:") { ece_Enum(Level.B) }
    check("Enum as? ?: miss") { ece_Enum(listOf(1)) }
    check("Enum if generic") { ji_Enum(true, mapOf("a" to Level.B)) }
    check("Enum if generic null") { ji_Enum(false, mapOf("a" to Level.B)) }
    check("Enum if any") { jj_Enum(true, Level.B) }
    check("Enum if any null") { jj_Enum(true, null) }
    check("Enum when 0") { jw_Enum(0, mapOf("a" to Level.B), Level.B) }
    check("Enum when 1") { jw_Enum(1, mapOf("a" to Level.B), Level.B) }
    check("Enum when 2") { jw_Enum(2, mapOf("a" to Level.B), Level.B) }
    check("Enum when 3") { jw_Enum(3, mapOf("a" to Level.B), Level.B) }
    check("Enum when 4") { jw_Enum(4, mapOf("a" to Level.B), Level.B) }
    check("Enum try") { jt_Enum(mapOf("a" to Level.B)) }
    check("Enum member a") { G_Enum(Box(Level.B), null).a() }
    check("Enum member a null") { G_Enum(null, null).a() }
    check("Enum member s") { G_Enum(Box(Level.B), null).s() }
    check("Enum member s null") { G_Enum(null, null).s() }
    check("Enum member d") { G_Enum(Box(Level.B), null).d() }
    check("Enum member d null") { G_Enum(null, null).d() }
    check("Byte gen safe") { gs(Box<Byte>(5.toByte())) }
    check("Byte gen safe null") { gs<Byte>(null) }
    check("Byte gen elvis") { ge<Byte>(null, 5.toByte()) }
    check("Byte gen def") { gd(null, 5.toByte()) }
    check("Float gen safe") { gs(Box<Float>(2.5f)) }
    check("Float gen safe null") { gs<Float>(null) }
    check("Float gen elvis") { ge<Float>(null, 2.5f) }
    check("Float gen def") { gd(null, 2.5f) }
    check("UByte gen safe") { gs(Box<UByte>(200.toUByte())) }
    check("UByte gen safe null") { gs<UByte>(null) }
}
fun part1050() {
    check("UByte gen elvis") { ge<UByte>(null, 200.toUByte()) }
    check("UByte gen def") { gd(null, 200.toUByte()) }
    check("Enum gen safe") { gs(Box<Level>(Level.B)) }
    check("Enum gen safe null") { gs<Level>(null) }
    check("Enum gen elvis") { ge<Level>(null, Level.B) }
    check("Enum gen def") { gd(null, Level.B) }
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
