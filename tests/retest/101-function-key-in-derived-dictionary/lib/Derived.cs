using System.Collections.Concurrent; using System.Collections.Generic; using System.Collections.ObjectModel;
namespace Probe;

public class OfDictionary<K, V> : Dictionary<K, V> { }
public class OfOrdered<K, V> : OrderedDictionary<K, V> { }
public class OfConcurrent<K, V> : ConcurrentDictionary<K, V> { }
public class OfSorted<K, V> : SortedDictionary<K, V> { public OfSorted() : base(new Unordered<K>()) { } }
public class OfSortedList<K, V> : SortedList<K, V> { public OfSortedList() : base(new Unordered<K>()) { } }
public class OfReadOnly<K, V> : ReadOnlyDictionary<K, V> { public OfReadOnly(IDictionary<K, V> inner) : base(inner) { } }
public class Unordered<K> : IComparer<K> { public int Compare(K left, K right) => Equals(left, right) ? 0 : 1; }
