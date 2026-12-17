package kotlin.collections

// A new array of the same CLR array type as the receiver (a System.Type for an SZ array). .NET 9+ binds the
// AOT-safe Array.CreateInstanceFromArrayType; libraries/stdlib/clr-pre-net9 has the fallback for net6/net8.
@kotlin.clr.ClrIntrinsic("System.Array.CreateInstanceFromArrayType")    // (Type arrayType, int length) -> Array; receiver(arrayType) -> arg0
internal fun Any.dotktCreateArrayLike(length: Int): Any = TODO("clr binding should be implemented")
