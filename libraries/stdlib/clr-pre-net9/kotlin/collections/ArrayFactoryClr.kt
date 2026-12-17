package kotlin.collections

// Array.CreateInstanceFromArrayType is .NET 9+. Below net9 (Tizen TVs run .NET 6/8) build the same SZ array type
// from its element type. Not AOT-annotated like the net9 binding, which libraries/stdlib/clr-net9 keeps.
internal fun Any.dotktCreateArrayLike(length: Int): Any =
    System.Array.CreateInstance((this as System.Type).GetElementType()!!, length) as Any
