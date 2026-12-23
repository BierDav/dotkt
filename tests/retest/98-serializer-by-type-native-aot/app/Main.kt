import kotlinx.serialization.Serializable
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Serializable data class Song(val id: String, val seconds: Int)

// Right with the JIT. Under NativeAOT (aot.sh) the lookup of a serializer by its type fails.
fun main() {
    check("class", """{"id":"a","seconds":3}""") { Json.encodeToString(Song("a", 3)) }
    check("list of text", """["a","b"]""") { Json.encodeToString(listOf("a", "b")) }
    check("list of a class", """[{"id":"a","seconds":3}]""") { Json.encodeToString(listOf(Song("a", 3))) }
    check("map", """{"a":1}""") { Json.encodeToString(mapOf("a" to 1)) }
    check("list of text, read", listOf("a", "b")) { Json.decodeFromString<List<String>>("""["a","b"]""") }
    check("list of a class, read", listOf(Song("a", 3))) { Json.decodeFromString<List<Song>>("""[{"id":"a","seconds":3}]""") }
    check("list with a given serializer", """["a","b"]""") { Json.encodeToString(ListSerializer(String.serializer()), listOf("a", "b")) }
    check("class with a given serializer", """{"id":"a","seconds":3}""") { Json.encodeToString(Song.serializer(), Song("a", 3)) }
    finish()
}
