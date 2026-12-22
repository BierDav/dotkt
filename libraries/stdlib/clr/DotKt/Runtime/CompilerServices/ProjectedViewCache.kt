package DotKt.Runtime.CompilerServices

@kotlin.clr.ClrTypeAlias("System.Runtime.InteropServices.IDynamicInterfaceCastable", "System.Runtime.InteropServices")
private interface DynamicInterfaces

// Both keys are ephemerons. A cached type/view decision retains neither collection instances
// nor collectible assemblies, and has no dependence on the object's originating Kotlin view.
private class RuntimeTypeViews public constructor() {
    val byStaticView = RuntimeTypeCache<StarProjectionType, ProjectedViewCell>()
    val existential = ProjectedViewCell()
    @kotlin.concurrent.Volatile
    var classified: Boolean = false
    var stableInterfaces: Boolean = false
}

/** What the operations of one static view select on one runtime type. */
internal class ProjectedViewCell public constructor() {
    // Families whose exact mutable view is decided, and those where it is allowed (canUseExactMutableView).
    @kotlin.concurrent.Volatile
    var known: Int = 0
    var allowed: Int = 0
    // Complete selections only. An ambiguous one throws before it can be published, on every read.
    @kotlin.concurrent.Volatile
    var selections: ProjectedViewSelection? = null

    fun selection(family: Int): ProjectedViewSelection? {
        var candidate = selections
        while (candidate != null) {
            if (candidate.family == family) return candidate
            candidate = candidate.next
        }
        return null
    }
}

/**
 * The closed CLR view that one operation family reads, or null when the receiver has no generic one.
 * [rawList] then states whether the raw IList is an independent list. Members are resolved on first use,
 * because an operation must not require the metadata of another one.
 */
internal class ProjectedViewSelection(val family: Int, val view: StarProjectionType?, val rawList: Boolean) {
    var next: ProjectedViewSelection? = null
    @kotlin.concurrent.Volatile
    private var countGetter: StarProjectionMethod? = null
    @kotlin.concurrent.Volatile
    private var itemGetter: StarProjectionMethod? = null
    @kotlin.concurrent.Volatile
    private var enumeratorMethod: StarProjectionMethod? = null

    fun count(): StarProjectionMethod =
        countGetter ?: projectedViewCountGetter(view!!).also { countGetter = it }

    fun item(): StarProjectionMethod =
        itemGetter ?: projectedListItemGetter(view!!).also { itemGetter = it }

    fun enumerator(): StarProjectionMethod =
        enumeratorMethod ?: (if (family == 2) erasedProjectedMethod(view!!, "GetEnumerator", 0)
            else projectedFamilyEnumeratorMethod(view!!)).also { enumeratorMethod = it }
}

private val runtimeTypeViews = RuntimeTypeCache<StarProjectionType, RuntimeTypeViews>()

@kotlin.clr.ClrIntrinsic("System.Threading.Monitor.Enter")
internal fun enterProjectedViewCell(cell: Any): Unit = error("CLR binding")
@kotlin.clr.ClrIntrinsic("System.Threading.Monitor.Exit")
internal fun exitProjectedViewCell(cell: Any): Unit = error("CLR binding")

/** The cell for [staticView] (null for a star view), or null when the type's interfaces are not fixed. */
internal fun projectedViewCell(receiver: Any, staticView: StarProjectionType?): ProjectedViewCell? {
    val runtimeType = receiver.starProjectionRuntimeType()
    val views = runtimeTypeViews.get(runtimeType)
    if (!views.classified) {
        // Custom/COM interface casts can execute user code or depend on the instance.
        // Keep those operations on the original path rather than cache an instance-varying decision.
        // Every thread computes the same answer; the release store to classified publishes it.
        views.stableInterfaces = !runtimeType.isComObject && receiver !is DynamicInterfaces
        views.classified = true
    }
    if (!views.stableInterfaces) return null
    return if (staticView == null) views.existential else views.byStaticView.get(staticView)
}

internal fun projectedViewSelection(receiver: Any, staticView: StarProjectionType?, family: Int): ProjectedViewSelection {
    val cell = projectedViewCell(receiver, staticView) ?: return selectProjectedView(receiver, staticView, family)
    val cached = cell.selection(family)
    if (cached != null) return cached
    // Select outside the monitor: reflection can load assemblies, and an ambiguous view throws.
    val created = selectProjectedView(receiver, staticView, family)
    enterProjectedViewCell(cell)
    try {
        val raced = cell.selection(family)
        if (raced != null) return raced
        created.next = cell.selections
        cell.selections = created
        return created
    } finally { exitProjectedViewCell(cell) }
}
