#!/usr/bin/env python3
"""Write a Kotlin program that tries the collection operations of the standard library.

    gen.py <output directory>

Ops*.kt    every operation x every static view of the receiver x every collection; `main` runs all of them.
Alone.kt   one function per basic operation and view, `alone_<n>`. A host that calls only one of them shows what a small
           program does: ilc trims the whole program, so in the big one an operation can keep a member that another one needs.
alone.txt  <n> <view> <operation>, one line per function

Receivers declared as HashSet or LinkedHashSet, and sets of function values, are in DIRECT.

Views: S/I/L = List<String>/<Int>/<enum>, X = List<*>, N = List<Any?>, G = List<T> in a generic function.
"""
import os, sys

out = sys.argv[1]
os.makedirs(out, exist_ok=True)

# <flags>|<name>|<expression>. v = receiver, A B C = its elements, D = an element that it does not contain, E = the element type.
# Flags: c = needs Comparable elements, n = needs Int elements, r = needs a reified element type,
#        s = not for a star projection
ITERABLE = r'''
|for|var s = ""; for (x in v) s += "$x,"; s
|iterator|val i = v.iterator(); var s = ""; while (i.hasNext()) s += "${i.next()},"; s
|toString|v.toString()
s|in|"${A in v} ${D in v}"
s|indexOf|"${v.indexOf(B)} ${v.indexOf(D)}"
s|lastIndexOf|v.lastIndexOf(B)
|first|v.first()
|first {}|v.first { it == B }
|firstOrNull|v.firstOrNull()
|firstOrNull {}|v.firstOrNull { it == D }
|last|v.last()
|last {}|v.last { it != C }
|lastOrNull|v.lastOrNull()
|lastOrNull {}|v.lastOrNull { it != C }
|find|v.find { it == B }
|findLast|v.findLast { it != C }
|single {}|v.single { it == B }
|singleOrNull|v.singleOrNull()
|elementAt|v.elementAt(1)
|elementAtOrNull|v.elementAtOrNull(9)
|elementAtOrElse|"${v.elementAtOrElse(9) { "none" }}"
|indexOfFirst|v.indexOfFirst { it == B }
|indexOfLast|v.indexOfLast { it == B }
|drop|v.drop(1)
|dropWhile|v.dropWhile { it == A }
|take|v.take(2)
|takeWhile|v.takeWhile { it != C }
|filter|v.filter { it != B }
|filterNot|v.filterNot { it == B }
|filterIndexed|v.filterIndexed { i, _ -> i > 0 }
|filterNotNull|v.filterNotNull()
|filterIsInstance|v.filterIsInstance<String>()
|filterTo|v.filterTo(ArrayList<Any?>()) { it != A }
|map|v.map { "<$it>" }
|mapIndexed|v.mapIndexed { i, x -> "$i$x" }
|mapNotNull|v.mapNotNull { if (it == A) null else "$it" }
|mapTo set|v.mapTo(HashSet<String>()) { "$it" }.size
|flatMap|v.flatMap { listOf(it, it) }
|flatMap sequence|v.flatMap { sequenceOf(it, it) }
|associate|v.associate { "$it" to it }
|associateBy|v.associateBy { "$it" }
|associateWith|v.associateWith { "$it" }
|groupBy|v.groupBy { it == A }
|groupBy value|v.groupBy({ it == A }, { "$it" })
|groupingBy eachCount|v.groupingBy { it == A }.eachCount()
|partition|v.partition { it == A }
|fold|v.fold("") { s, x -> "$s$x" }
|foldIndexed|v.foldIndexed("") { i, s, x -> "$s$i$x" }
|reduce|v.reduce { _, x -> x }
|reduceOrNull|v.reduceOrNull { a, _ -> a }
|reduceIndexed|v.reduceIndexed { i, a, x -> if (i > 1) a else x }
|runningFold|v.runningFold("") { s, x -> "$s$x" }
|runningReduce|v.runningReduce { _, x -> x }
|scan|v.scan(0) { n, _ -> n + 1 }
|forEach|var s = ""; v.forEach { s += "$it" }; s
|forEachIndexed|var s = ""; v.forEachIndexed { i, x -> s += "$i$x" }; s
|onEach|var s = ""; v.onEach { s += "$it" }; s
|all|v.all { it != D }
|any|v.any()
|any {}|v.any { it == C }
|none|v.none { it == D }
|count|v.count()
|count {}|v.count { it != A }
|sumOf|v.sumOf { if (it == A) 1 else 10 }
|maxOf|v.maxOf { "$it" }
|minOfOrNull|v.minOfOrNull { "$it" }
|maxByOrNull|v.maxByOrNull { "$it" }
|minBy|v.minBy { "$it" }
|maxWithOrNull|v.maxWithOrNull(compareBy { "$it" })
c|maxOrNull|v.maxOrNull()
c|min|v.min()
c|sorted|v.sorted()
c|sortedDescending|v.sortedDescending()
|sortedBy|v.sortedBy { "$it" }
|sortedByDescending|v.sortedByDescending { "$it" }
|sortedWith|v.sortedWith(compareByDescending { "$it" })
|reversed|v.reversed()
|shuffled|v.shuffled().size
n|sum|v.sum()
n|average|v.average()
|distinct|v.distinct()
|distinctBy|v.distinctBy { it == A }
|toList|v.toList()
|toMutableList|v.toMutableList()
|toSet|v.toSet()
|toHashSet|v.toHashSet().size
|toMutableSet|v.toMutableSet()
|toCollection|v.toCollection(ArrayList<Any?>())
c|toSortedSet-like|v.toMutableSet().sorted()
s|union|v union listOf(D)
s|intersect|v intersect listOf(A, D)
s|subtract|v subtract listOf(A)
|union self|v union v
|zip|v.zip(listOf(1, 2, 3))
|zip {}|v.zip(v) { a, b -> "$a$b" }
|zipWithNext|v.zipWithNext()
|zipWithNext {}|v.zipWithNext { a, b -> "$a$b" }
|unzip|v.map { it to "$it" }.unzip()
|chunked|v.chunked(2)
|chunked {}|v.chunked(2) { it.size }
|windowed|v.windowed(2)
|windowed partial|v.windowed(2, 1, true)
|withIndex|v.withIndex().toList()
|joinToString|v.joinToString("-")
|joinToString {}|v.joinToString("-", "[", "]", 2) { "<$it>" }
|asSequence|v.asSequence().map { "$it" }.toList()
|asSequence drop|v.asSequence().drop(1).filter { it != C }.toList()
|asSequence sorted|v.asSequence().sortedBy { "$it" }.toList()
|asIterable|v.asIterable().count()
s|plus element|v.plus(element = D)
s|plus list|v.plus(elements = listOf(D, D))
s|minus element|v.minus(element = A)
s|minus list|v.minus(elements = listOf(A, B))
s|minus set|v.minus(elements = setOf(A, B))
|flatten|listOf(v, v).flatten()
|requireNoNulls|v.requireNoNulls().count()
'''
COLLECTION = r'''
|size|v.size
|isEmpty|v.isEmpty()
|isNotEmpty|v.isNotEmpty()
|isNullOrEmpty|v.isNullOrEmpty()
s|contains|"${v.contains(A)} ${v.contains(D)}"
s|containsAll|"${v.containsAll(listOf(A, B))} ${v.containsAll(listOf(D))}"
s|containsAll set|v.containsAll(setOf(A, B))
|containsAll self|v.containsAll(v)
|equals self|v == v
|equals null|v.equals(null)
|hashCode|v.hashCode() == v.hashCode()
|random|v.random() != D
|indices|v.indices
|toTypedArray|v.toTypedArray<Any?>().size
sr|toTypedArray E|v.toTypedArray().size
|ArrayList(v)|ArrayList<Any?>(v)
|HashSet(v)|HashSet<Any?>(v).size
|LinkedHashSet(v)|LinkedHashSet<Any?>(v)
|ArrayDeque(v)|ArrayDeque<Any?>(v).toList()
|addAll(v)|arrayListOf<Any?>().also { it.addAll(v) }
|removeAll(v)|arrayListOf<Any?>(A, D).also { it.removeAll(v) }
|retainAll(v)|arrayListOf<Any?>(A, D).also { it.retainAll(v) }
|set addAll(v)|hashSetOf<Any?>().also { it.addAll(v) }.size
|set removeAll(v)|hashSetOf<Any?>(A, D).also { it.removeAll(v) }
|set retainAll(v)|hashSetOf<Any?>(A, D).also { it.retainAll(v) }
|buildList addAll|buildList<Any?> { addAll(v) }
|listOf == v|listOf<Any?>(A, B, C) == v
|setOf == v|setOf<Any?>(A, B, C) == v
|as map key|mapOf<Any?, Int>(v to 1)[v]
'''
LIST = r'''
|get|v[1]
|get out of range|v[9]
|getOrNull|"${v.getOrNull(1)} ${v.getOrNull(9)}"
|getOrElse|"${v.getOrElse(9) { "none" }}"
|component|val (a, b) = v; "$a$b"
|lastIndex|v.lastIndex
|for indices|var s = ""; for (i in v.indices) s += "${v[i]}"; s
s|member indexOf|"${v.indexOf(B)} ${v.indexOf(D)}"
s|member lastIndexOf|v.lastIndexOf(B)
|listIterator|val i = v.listIterator(); var s = ""; while (i.hasNext()) s += "${i.nextIndex()}${i.next()},"; s
|listIterator(n)|val i = v.listIterator(v.size); var s = ""; while (i.hasPrevious()) s += "${i.previousIndex()}${i.previous()},"; s
|listIterator(1).previous|v.listIterator(1).previous()
|subList|v.subList(1, 3)
|subList get|v.subList(1, 3)[0]
|subList for|var s = ""; for (x in v.subList(0, 2)) s += "$x"; s
|subList listIterator|v.subList(0, 2).listIterator().next()
|subList foldRight|v.subList(0, 2).foldRight("") { x, s -> "$s$x" }
|asReversed|v.asReversed()
|asReversed get|v.asReversed()[0]
|asReversed for|var s = ""; for (x in v.asReversed()) s += "$x"; s
|asReversed listIterator|v.asReversed().listIterator().next()
|foldRight|v.foldRight("") { x, s -> "$s$x" }
|foldRightIndexed|v.foldRightIndexed("") { i, x, s -> "$s$i$x" }
|reduceRight|v.reduceRight { x, _ -> x }
|reduceRightOrNull|v.reduceRightOrNull { _, a -> a }
|reduceRightIndexed|v.reduceRightIndexed { i, x, a -> if (i > 0) x else a }
|dropLast|v.dropLast(1)
|dropLastWhile|v.dropLastWhile { it == C }
|takeLast|v.takeLast(2)
|takeLastWhile|v.takeLastWhile { it != A }
|slice range|v.slice(0..1)
|slice list|v.slice(listOf(2, 0))
c|binarySearch|v.binarySearch(B)
|binarySearchBy|v.binarySearchBy("$B") { "$it" }
|binarySearch {}|v.binarySearch { "$it".compareTo("$B") }
|equals list|"${v == listOf<Any?>(A, B, C)} ${v == listOf<Any?>(A)}"
|hashCode list|v.hashCode() == listOf<Any?>(A, B, C).hashCode()
'''
SET = r'''
|in Set<*>|"${(A as Any?) in (v as Set<*>)} ${(D as Any?) in (v as Set<*>)}"
|equals set|"${v == setOf<Any?>(A, B, C)} ${v == setOf<Any?>(A)}"
|hashCode set|v.hashCode() == setOf<Any?>(A, B, C).hashCode()
s|set plus|(v + D).size
s|set minus|(v - A).size
s|set plusElement|v.plusElement(D).size
'''
MUTABLE_COLLECTION = r'''
s|add|"${v.add(D)} $v"
s|addAll|"${v.addAll(listOf(D))} $v"
s|addAll sequence|"${v.addAll(sequenceOf(D))} $v"
s|+=|v += D; v
s|+= list|v += listOf(D); v
s|-=|v -= A; v
s|-= list|v -= listOf(A, B); v
s|remove|"${v.remove(A)} ${v.remove(D)} $v"
s|removeAll|"${v.removeAll(listOf(A, B))} $v"
s|removeAll set|"${v.removeAll(setOf(A, B))} $v"
s|retainAll|"${v.retainAll(listOf(A, B))} $v"
|clear|v.clear(); v
|iterator remove|val i = v.iterator(); while (i.hasNext()) if (i.next() == B) i.remove(); v
s|plus after|v.add(D); v.size
'''
MUTABLE_ITERABLE = r'''
|removeAll {}|"${v.removeAll { it == B }} $v"
|retainAll {}|"${v.retainAll { it == B }} $v"
'''
MUTABLE_LIST = r'''
s|set|"${v.set(1, D)} $v"
s|[i] =|v[0] = D; v
s|add at|v.add(1, D); v
s|addAll at|v.addAll(1, listOf(D, D)); v
|removeAt|"${v.removeAt(1)} $v"
|removeFirst|"${v.removeFirst()} $v"
|removeLast|"${v.removeLast()} $v"
|removeFirstOrNull|"${v.removeFirstOrNull()} $v"
|removeLastOrNull|"${v.removeLastOrNull()} $v"
s|fill|v.fill(D); v
|reverse|v.reverse(); v
|shuffle|v.shuffle(); v.size
c|sort|v.sort(); v
c|sortDescending|v.sortDescending(); v
|sortBy|v.sortBy { "$it" }; v
|sortWith|v.sortWith(compareByDescending { "$it" }); v
s|replaceAll-like|for (i in v.indices) v[i] = D; v
|mutable listIterator|val i = v.listIterator(); var s = ""; while (i.hasNext()) s += "${i.nextIndex()}${i.next()},"; s
s|listIterator set|val i = v.listIterator(); i.next(); i.set(D); v
s|listIterator add|val i = v.listIterator(); i.next(); i.add(D); v
|listIterator remove|val i = v.listIterator(); i.next(); i.remove(); v
|mutable subList|v.subList(0, 2)
|mutable subList listIterator|v.subList(0, 2).listIterator().next()
|mutable subList iterator|v.subList(0, 2).iterator().next()
|mutable subList clear|v.subList(0, 2).clear(); v
s|mutable subList set|v.subList(0, 2)[0] = D; v
s|mutable subList add|v.subList(0, 2).add(D); v
|mutable asReversed|v.asReversed()
s|mutable asReversed add|v.asReversed().add(D); v
'''
MAP = r'''
|size|v.size
|isEmpty|v.isEmpty()
|isNotEmpty|v.isNotEmpty()
|toString|v.toString()
s|get|"${v[A]} ${v[D]}"
s|getValue|v.getValue(A)
s|getOrElse|v.getOrElse(D) { W }
s|containsKey|"${v.containsKey(A)} ${v.containsKey(D)}"
s|in|"${A in v} ${D in v}"
s|containsValue|"${v.containsValue(V)} ${v.containsValue(W)}"
|keys|v.keys
|keys size|v.keys.size
s|keys contains|"${v.keys.contains(A)} ${v.keys.contains(D)}"
|values|v.values
|values size|v.values.size
s|values contains|"${v.values.contains(V)} ${v.values.contains(W)}"
|values toList|v.values.toList()
|entries|v.entries.map { "${it.key}${it.value}" }
|entries first|v.entries.first().value
|for|var s = ""; for (e in v) s += "${e.key}${e.value}"; s
|for (k, x)|var s = ""; for ((k, x) in v) s += "$k$x"; s
|iterator|v.iterator().next().key
|forEach|var s = ""; v.forEach { s += "${it.key}${it.value}" }; s
|forEach (k, x)|var s = ""; v.forEach { (k, x) -> s += "$k$x" }; s
|map|v.map { (k, x) -> "$k$x" }
|mapNotNull|v.mapNotNull { "${it.value}" }
|flatMap|v.flatMap { listOf(it.key, it.value) }
|mapValues|v.mapValues { "${it.value}" }
|mapKeys|v.mapKeys { "${it.key}" }
|filter|v.filter { it.key != A }
|filterNot|v.filterNot { it.key == A }
|filterKeys|v.filterKeys { it != A }
|filterValues|v.filterValues { it != V }
|toList|v.toList()
|toMap|v.toMap()
|toMutableMap|v.toMutableMap()
|any|v.any { it.key == B }
|all|v.all { it.key != D }
|none|v.none { it.key == D }
|count|v.count { it.key != A }
|maxByOrNull|v.maxByOrNull { "${it.key}" }?.key
|minOf|v.minOf { "${it.key}" }
|sumOf|v.entries.sumOf { if (it.key == A) 1 else 10 }
|asSequence|v.asSequence().map { "${it.key}" }.toList()
|entries sortedBy|v.entries.sortedBy { "${it.key}" }.map { it.value }
|LinkedHashMap(v)|LinkedHashMap<Any?, Any?>(v)
|HashMap(v)|HashMap<Any?, Any?>(v).size
|putAll(v)|hashMapOf<Any?, Any?>().also { it.putAll(v) }.size
s|plus pair|v + (D to W)
s|plus map|v + mapOf(D to W)
s|minus|v - A
s|minus list|v - listOf(A, B)
|equals|"${v == mapOf<Any?, Any?>(A to V)} ${v == v}"
|equals toMap|v == v.toMap()
|hashCode|v.hashCode() == v.toMap().hashCode()
|orEmpty|v.orEmpty().size
'''
MUTABLE_MAP = r'''
s|put|"${v.put(D, W)} ${v.put(A, W)} $v"
s|[k] =|v[A] = W; v
s|remove|"${v.remove(A)} ${v.remove(D)} $v"
s|getOrPut|"${v.getOrPut(D) { W }} ${v.getOrPut(A) { W }} $v"
s|putAll|v.putAll(mapOf(D to W)); v
s|putAll pairs|v.putAll(listOf(D to W)); v
s|+=|v += D to W; v
s|-=|v -= A; v
|clear|v.clear(); v
s|entry setValue|v.entries.first().setValue(W); v
s|for setValue|for (e in v) e.setValue(W); v
|keys remove|v.keys.remove(A); v
|keys clear|v.keys.clear(); v
|keys iterator remove|val i = v.keys.iterator(); i.next(); i.remove(); v
|keys retainAll {}|v.keys.retainAll { it == A }; v
|values removeAll {}|v.values.removeAll { it == V }; v
|entries removeAll {}|v.entries.removeAll { it.key == A }; v
|entries iterator remove|val i = v.entries.iterator(); i.next(); i.remove(); v
'''
# Operations that DotKt cannot compile, or that Kotlin does not allow, for some views: (kind, view or *, name)
SKIP = {(k, 'N', o) for k in ('MutableList', 'MutableSet') for o in ('+= list', '-= list')}   # ambiguous for Any?

ELEMENTS = {  # letter: (type, A, B, C, D, Z)
    'S': ('String', '"a"', '"b"', '"c"', '"d"', '"z"'),
    'I': ('Int', '7', '8', '9', '10', '0'),
    'L': ('Level', 'Level.A', 'Level.B', 'Level.C', 'Level.D', 'Level.Z'),
}
NET = 'System.Collections.Generic.'
LISTS = {
    'listOf': 'listOf(A, B, C)',
    'single': 'listOf(A)',
    'asList': 'arrayOf(A, B, C).asList()',
    'listOf.subList': 'listOf(Z, A, B, C).subList(1, 4)',
    'AbstractList': 'MyList(arrayOf<Any?>(A, B, C)) as List<E>',
    'by listOf': 'ByList(listOf(A, B, C))',
}
MUTABLE_LISTS = {
    'arrayListOf': 'arrayListOf(A, B, C)',
    'arrayList.subList': 'arrayListOf(Z, A, B, C).subList(1, 4)',
    'asReversed': 'arrayListOf(C, B, A).asReversed()',
    'ArrayDeque': 'ArrayDeque(listOf(A, B, C))',
    '.NET List': NET + 'List<E>().also { it.Add(A); it.Add(B); it.Add(C) } as MutableList<E>',
}
SETS = {
    'setOf': 'setOf(A, B, C)',
    'single': 'setOf(A)',
    'map.keys': 'linkedMapOf(A to 1, B to 2, C to 3).keys as Set<E>',
    'AbstractSet': 'MySet(listOf(A, B, C))',
    'by setOf': 'BySet(setOf(A, B, C))',
}
MUTABLE_SETS = {
    'hashSetOf': 'hashSetOf(A, B, C)',
    'mutableSetOf': 'mutableSetOf(A, B, C)',
    '.NET HashSet': NET + 'HashSet<E>().also { it.Add(A); it.Add(B); it.Add(C) } as MutableSet<E>',
    'HashSet subclass in C#': 'Sets.CsSet<E>().also { it.Add(A); it.Add(B); it.Add(C) } as MutableSet<E>',
    'HashSet subclass': 'NetSet<E>().also { it.Add(A); it.Add(B); it.Add(C) } as MutableSet<E>',
    '.NET SortedSet': NET + 'SortedSet<E>().also { it.Add(A); it.Add(B); it.Add(C) } as MutableSet<E>',
}
MAPS = {
    'mapOf': 'mapOf(A to V, B to W2, C to V)',
    'single': 'mapOf(A to V)',
    'by mapOf': 'ByMap(mapOf(A to V, B to W2, C to V))',
}
MUTABLE_MAPS = {
    'hashMapOf': 'hashMapOf(A to V, B to W2, C to V)',
    'mutableMapOf': 'mutableMapOf(A to V, B to W2, C to V)',
    '.NET Dictionary': NET + 'Dictionary<E, F>().also { it.Add(A, V); it.Add(B, W2); it.Add(C, V) } as MutableMap<E, F>',
    '.NET SortedDictionary': NET + 'SortedDictionary<E, F>().also { it.Add(A, V); it.Add(B, W2); it.Add(C, V) } as MutableMap<E, F>',
}
VALUES = {'S': ('String', '"v"', '"w"', '"u"'), 'I': ('Int', '1', '5', '2'), 'L': ('Level', 'Level.A', 'Level.D', 'Level.B')}
# Maps with two different value types, seen as Map<*, *> and Map<Any?, Any?>
ELEMENTS['M'], VALUES['M'] = ELEMENTS['I'], ('Long', '1L', '5L', '2L')
ELEMENTS['K'], VALUES['K'] = ELEMENTS['L'], ('Int', '1', '5', '2')


def parse(text):
    return [line.split('|', 2) for line in text.strip().splitlines()]


def close(text, args):
    """Replace the element names in a receiver template."""
    import re
    return re.sub(r'\b(A|B|C|D|Z|E|F|V|W2|W)\b(?!\()', lambda m: args.get(m[0], m[0]), text)


HEAD = '@file:Suppress("UNCHECKED_CAST", "USELESS_IS_CHECK", "NOTHING_TO_INLINE", "UNUSED_VARIABLE", "DEPRECATION", "SENSELESS_COMPARISON")\n\n'
files = {}


def emit(name, text):
    files.setdefault(name, []).append(text)


calls = []
ALLOWED = {'S': '', 'I': '', 'L': '', 'X': 's', 'N': '', 'G': ''}


def usable(flags, view, kind, name):
    if (kind, view, name) in SKIP or (kind, '*', name) in SKIP: return False
    if 'c' in flags and view not in 'SI': return False
    if 'n' in flags and view != 'I': return False
    if 'r' in flags and view == 'G': return False
    return not ('s' in flags and view == 'X')


def static_type(kind, view):
    e = {'S': 'String', 'I': 'Int', 'L': 'Level', 'X': '*', 'N': 'Any?', 'G': 'T'}[view]
    return f'{kind}<{e}, {e}>' if kind.endswith('Map') else f'{kind}<{e}>'


def functions(kind, view, ops, receivers, elements):
    """Functions of 25 operations each, and the calls that run them on every receiver."""
    is_map = kind.endswith('Map')
    e = {'S': 'String', 'I': 'Int', 'L': 'Level', 'X': 'Any?', 'N': 'Any?', 'G': 'T'}[view]
    generic = '<T> ' if view == 'G' else ''
    usable_ops = [o for o in ops if usable(o[0], view, kind, o[1])]
    names = []
    for start in range(0, len(usable_ops), 25):
        name = f'{kind}_{view}_{start // 25}'
        params = f'r: R<{static_type(kind, view)}>, A: {e}, B: {e}, C: {e}, D: {e}' + (f', V: {e}, W: {e}' if is_map else '')
        lines = [f'fun {generic}{name}({params}) {{']
        for _, op, body in usable_ops[start:start + 25]:
            label = f'{static_type(kind, view)} | {op}'.replace('$', '\\$').replace('"', '\\"')
            lines.append(f'    op("{label}", r.name) {{ val v = r.make(); {body} }}')
        emit(f'Ops{kind}{view}.kt', '\n'.join(lines + ['}', '']))
        names.append(name)
    for letter in elements:
        t, a, b, c, d, z = ELEMENTS[letter]
        f, v, w, w2 = VALUES[letter]
        args = dict(A=a, B=b, C=c, D=d, Z=z, E=t, F=f, V=v, W=w, W2=w2)
        static = static_type(kind, letter if view == 'G' else view)
        for label, template in receivers.items():
            make = close(template, args) + (f' as {static}' if view == 'N' else '')
            for name in names:
                extra = f', {v}, {w}' if is_map else ''
                calls.append(f'{name}(R<{static}>("{label} {t if t == f or not is_map else t + "-" + f}") {{ {make} }}, {a}, {b}, {c}, {d}{extra})')


it, co, li, se = parse(ITERABLE), parse(COLLECTION), parse(LIST), parse(SET)
mc, mi, ml, ma, mm = parse(MUTABLE_COLLECTION), parse(MUTABLE_ITERABLE), parse(MUTABLE_LIST), parse(MAP), parse(MUTABLE_MAP)
all_lists, all_sets, all_maps = LISTS | MUTABLE_LISTS, SETS | MUTABLE_SETS, MAPS | MUTABLE_MAPS
for view, elements in (('S', 'S'), ('I', 'I'), ('L', 'L'), ('X', 'SI'), ('N', 'SI'), ('G', 'SIL')):
    functions('List', view, it + co + li, all_lists, elements)
    functions('Set', view, [o for o in it if 'ndexOf' not in o[1]] + co + se, all_sets, elements)
    functions('MutableList', view, mc + mi + ml, MUTABLE_LISTS, elements)
    functions('MutableSet', view, mc + mi, MUTABLE_SETS, elements)
    mixed = 'MK' if view in 'XN' else ''
    functions('Map', view, ma, all_maps, elements + mixed)
    functions('MutableMap', view, mm, MUTABLE_MAPS, elements + mixed)
few = {k: all_lists[k] for k in ('listOf', 'arrayListOf', 'arrayList.subList', '.NET List')} | {'setOf': SETS['setOf'], 'hashSetOf': MUTABLE_SETS['hashSetOf']}
for view, elements in (('S', 'S'), ('X', 'SI'), ('G', 'SI')):
    functions('Iterable', view, it, few, elements)
    functions('Collection', view, co, few, elements)

# Receivers that are declared as a class, and sets of function values: <static type>, <receiver>, <operation>, <expression>
DIRECT = []
for t, a, d in (('String', '"a"', '"d"'), ('Int', '7', '10'), ('Level', 'Level.A', 'Level.D'), ('(Int) -> Int', 'plusOne', 'plusTwo'), ('(Int) -> Int', 'adder', 'plusTwo')):
    of = f'{t} from a class' if a == 'adder' else t
    for cls in ('HashSet', 'LinkedHashSet'):
        for op, body in (('contains', f'"${{v.contains({a})}} ${{v.contains({d})}}"'), ('in', f'"${{{a} in v}} ${{{d} in v}}"'), ('containsAll', f'v.containsAll(listOf<{t}>({a}))'),
                         ('remove', f'"${{v.remove({a})}} ${{v.size}}"'), ('add', f'"${{v.add({a})}} ${{v.add({d})}}"')):
            DIRECT.append((f'{cls}<{t}>', f'{cls}(listOf) {of}', op, f'val v = {cls}<{t}>(listOf<{t}>({a})); {body}'))
    DIRECT.append((f'Set<{t}>', f'HashSet(listOf) {of}', 'contains', f'val v: Set<{t}> = HashSet<{t}>(listOf<{t}>({a})); "${{v.contains({a})}} ${{v.contains({d})}}"'))
    DIRECT.append((f'HashSet<{t}>', f'HashSet(Queue) {of}', 'contains', f'val q = {NET}Queue<{t}>(); val e: {t} = {a}; q.Enqueue(e); "${{HashSet<{t}>(q as Collection<{t}>).contains(e)}}"'))
    DIRECT.append((f'.NET HashSet<{t}>', of, 'Contains', f'val v = {NET}HashSet<{t}>(); val e: {t} = {a}; v.Add(e); "${{v.Contains(e)}}"'))

for name, parts in files.items():
    open(f'{out}/{name}', 'w').write(HEAD + '\n'.join(parts))

main = HEAD + '''import System.Console

enum class Level { Z, A, B, C, D }

val plusOne: (Int) -> Int = { it + 1 }
val plusTwo: (Int) -> Int = { it + 2 }
class Adder(private val n: Int) : (Int) -> Int { override fun invoke(p1: Int) = p1 + n }
val adder = Adder(3)

class R<V>(val name: String, val make: () -> V)
class MyList<T>(private val items: Array<T>) : AbstractList<T>() {
    override val size get() = items.size
    override fun get(index: Int): T = items[index]
}
class MySet<T>(private val items: List<T>) : AbstractSet<T>() {
    override val size get() = items.size
    override fun iterator() = items.iterator()
}
class ByList<T>(inner: List<T>) : List<T> by inner
class NetSet<T> : System.Collections.Generic.HashSet<T>()
class BySet<T>(inner: Set<T>) : Set<T> by inner
class ByMap<K, V>(inner: Map<K, V>) : Map<K, V> by inner

private var count = 0
private var start = 0

/** One line per operation and receiver. The number goes first, so that a run can continue behind a crash. */
fun op(name: String, receiver: String, f: () -> Any?) {
    if (count++ < start) return
    Console.Write("" + (count - 1) + " | " + name + " | " + receiver + " | ")
    Console.WriteLine(text(f))
}

fun text(f: () -> Any?): String = try {
    "" + f()
} catch (e: Throwable) {
    val cause = (e as? System.Exception)?.InnerException
    ("THROWS " + e::class.simpleName + ": " + e.message + (if (cause == null) "" else " <- " + cause)).replace("\\n", " ").take(260)
}

fun main(args: Array<String>) {
    if (args.size > 0) start = args[0].toInt()
''' + ''.join(f'    part{i // 40}()\n' for i in range(0, len(calls), 40)) + '    direct()\n    println("END")\n}\n\n'
for i in range(0, len(calls), 40):
    main += f'fun part{i // 40}() {{\n' + ''.join(f'    {c}\n' for c in calls[i:i + 40]) + '}\n\n'
main += 'fun direct() {\n' + ''.join(f'    op("{t} | {op}", "{receiver}") {{ {body} }}\n' for t, receiver, op, body in DIRECT) + '}\n'
open(f'{out}/Main.kt', 'w').write(main)

# ---- one operation per program
BASIC = {
    ('List', 'arrayListOf(A, B, C)'): ['for', 'size', 'isEmpty', 'toString', 'contains', 'in', 'containsAll', 'get', 'first', 'last', 'member indexOf',
        'member lastIndexOf', 'listIterator', 'listIterator(1).previous', 'subList', 'subList for', 'subList listIterator', 'asReversed', 'foldRight', 'lastOrNull {}',
        'dropLastWhile', 'takeLastWhile', 'indexOfLast', 'reduceRight', 'equals list', 'hashCode list', 'toList', 'map', 'sortedBy', 'plus element', 'toSet', 'joinToString',
        'filter', 'distinct', 'reversed', 'takeLast', 'zip', 'withIndex', 'chunked', 'windowed', 'ArrayList(v)', 'toTypedArray'],
    ('Set', 'hashSetOf(A, B, C)'): ['for', 'size', 'isEmpty', 'toString', 'contains', 'in', 'containsAll', 'in Set<*>', 'equals set', 'hashCode set', 'first', 'set plus', 'set minus',
        'intersect', 'union', 'map', 'toList', 'toSet'],
    ('MutableList', 'arrayListOf(A, B, C)'): ['add', 'addAll', '+=', '-=', 'remove', 'removeAll', 'retainAll', 'clear', 'iterator remove', 'set', 'add at', 'addAll at', 'removeAt',
        'removeLast', 'removeAll {}', 'reverse', 'sortBy', 'mutable listIterator', 'listIterator set', 'listIterator add', 'listIterator remove', 'mutable subList',
        'mutable subList listIterator', 'mutable subList clear', 'mutable asReversed'],
    ('MutableSet', 'hashSetOf(A, B, C)'): ['add', 'addAll', 'remove', 'removeAll', 'retainAll', 'clear', 'iterator remove', 'removeAll {}'],
    ('Map', 'hashMapOf(A to V, B to W2, C to V)'): ['size', 'isEmpty', 'toString', 'get', 'getValue', 'getOrElse', 'containsKey', 'in', 'containsValue', 'keys', 'keys contains', 'values',
        'values contains', 'entries', 'for', 'for (k, x)', 'forEach (k, x)', 'map', 'mapValues', 'filter', 'toList', 'toMap', 'toMutableMap', 'plus pair', 'minus', 'equals',
        'hashCode', 'LinkedHashMap(v)'],
    ('MutableMap', 'hashMapOf(A to V, B to W2, C to V)'): ['put', '[k] =', 'remove', 'getOrPut', 'putAll', 'clear', 'entry setValue', 'keys remove', 'keys iterator remove',
        'values removeAll {}', 'entries removeAll {}'],
}
RECEIVERS2 = {'List': 'listOf(A, B, C)', 'Set': 'setOf(A, B, C)', 'Map': 'mapOf(A to V, B to W2, C to V)'}
BY_KIND = {'List': it + co + li, 'Set': it + co + se, 'MutableList': mc + mi + ml, 'MutableSet': mc + mi, 'Map': ma, 'MutableMap': mm}
alone, index = HEAD, []
for (kind, receiver), names in BASIC.items():
    for op in names:
        flags, _, body = next(o for o in BY_KIND[kind] if o[1] == op)
        for view in 'SIXNG':
            if not usable(flags, view, kind, op) or (view == 'N' and 's' not in flags): continue   # N only where a star is impossible
            n = len(index)
            letter = 'I' if view == 'I' else 'S'
            t, a, b, c, d, z = ELEMENTS[letter]
            f, vv, w, w2 = VALUES[letter]
            args = dict(A=a, B=b, C=c, D=d, Z=z, E=t, F=f, V=vv, W=w, W2=w2)
            e = {'S': 'String', 'I': 'Int', 'X': 'Any?', 'N': 'Any?', 'G': 'T'}[view]
            is_map = kind.endswith('Map')
            generic = '<T> ' if view == 'G' else ''
            static = static_type(kind, view)
            alone += f'fun {generic}work_{n}(v: {static}, A: {e}, B: {e}, C: {e}, D: {e}{f", V: {e}, W: {e}" if is_map else ""}): Any? {{\n'
            parts = body.rsplit('; ', 1)
            alone += ''.join(f'    {p}\n' for p in parts[:-1]) + f'    return {parts[-1]}\n}}\n'
            alone += f'fun alone_{n}() {{\n'
            for source in filter(None, (receiver, RECEIVERS2.get(kind))):
                cast = f' as {static}' if view == 'X' or view == 'N' else ''
                alone += f'    println(text {{ work_{n}({close(source, args)}{cast}, {a}, {b}, {c}, {d}{f", {vv}, {w}" if is_map else ""}) }})\n'
            alone += '}\n\n'
            index.append(f'{n}\t{static}\t{op}')
for static, receiver, op, body in DIRECT:
    if op != 'contains' and op != 'Contains': continue
    n = len(index)
    alone += f'fun alone_{n}() {{\n    println(text {{ {body} }})\n}}\n\n'
    index.append(f'{n}\t{static}\t{op} on {receiver}')
open(f'{out}/Alone.kt', 'w').write(alone)
open(f'{out}/alone.txt', 'w').write('\n'.join(index) + '\n')
print(f'{len(calls)} calls, {sum(len(p) for p in files.values())} functions, {len(index)} single programs')
