using System.Collections; using System.Collections.Generic;
namespace Raw;
public sealed class RawList : ArrayList { public RawList() { Add(7); Add(9); } }
// Two list types with different contents.
public sealed class DualList : List<int>, IList<object>
{
    private readonly List<object> objects = new() { "a", "b", "c" };
    public DualList() { Add(7); Add(9); }
    int ICollection<object>.Count => objects.Count;
    bool ICollection<object>.IsReadOnly => false;
    object IList<object>.this[int index] { get => objects[index]; set => objects[index] = value; }
    void ICollection<object>.Add(object value) => objects.Add(value);
    void ICollection<object>.Clear() => objects.Clear();
    bool ICollection<object>.Contains(object value) => objects.Contains(value);
    void ICollection<object>.CopyTo(object[] array, int index) => objects.CopyTo(array, index);
    bool ICollection<object>.Remove(object value) => objects.Remove(value);
    int IList<object>.IndexOf(object value) => objects.IndexOf(value);
    void IList<object>.Insert(int index, object value) => objects.Insert(index, value);
    void IList<object>.RemoveAt(int index) => objects.RemoveAt(index);
    IEnumerator<object> IEnumerable<object>.GetEnumerator() => objects.GetEnumerator();
}
