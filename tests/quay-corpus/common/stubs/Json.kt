package kotlinx.serialization.json

sealed class JsonElement

/** Only what ProgressSlotId needs: a JSON string or number literal that prints as JSON. */
class JsonPrimitive : JsonElement {
    private val json: String

    constructor(value: String) : super() { json = quote(value) }
    constructor(value: Number) : super() { json = value.toString() }

    override fun toString(): String = json

    private companion object {
        fun quote(value: String): String = buildString {
            append('"')
            for (c in value) when (c) {
                '"' -> append("\\\"")
                '\\' -> append("\\\\")
                '\n' -> append("\\n")
                else -> append(c)
            }
            append('"')
        }
    }
}
