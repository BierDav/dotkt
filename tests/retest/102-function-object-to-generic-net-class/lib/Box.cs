using System.Collections.Generic;
namespace Probe;

public static class Kind { public static string Of<T>(T value) => typeof(T).IsInstanceOfType(value) ? "T" : "not T"; }

public class Box<T>
{
    readonly string kind = "none";
    public Box() { }
    public Box(T value) => kind = Kind.Of(value);
    public string Constructed() => kind;
    public string Method(T value) => Kind.Of(value);
    public string Set;
    public T Property { set => Set = Kind.Of(value); }
    // Array elements are checked, so this throws when the key is not a T.
    public int Copied(T key) { var copy = new T[1]; new Dictionary<T, int> { [key] = 4 }.Keys.CopyTo(copy, 0); return copy.Length; }
}

public static class Plain { public static int Call(System.Func<int, int> value) => value(4); }
