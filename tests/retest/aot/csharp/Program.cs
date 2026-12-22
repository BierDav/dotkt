using System.Collections.Generic;
using System.Runtime.CompilerServices;

ICounted<string> bag = Create<string>();
System.Console.WriteLine(bag.Count);

[MethodImpl(MethodImplOptions.NoInlining)]
static ICounted<T> Create<T>() => new Bag<T>();

interface ISized { int Size { get; } }
interface ICounted<T> { int Count { get; } }
interface IStorage<T> : ICounted<T> { int ICounted<T>.Count => ((ISized)this).Size; }
class Bag<T> : IStorage<T>, ISized { public int Size => 7; }
