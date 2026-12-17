package kotlinx.serialization.json

sealed class JsonElement

/** Only what ProgressSlotId needs: a JSON string or number literal that prints as JSON. */
class JsonPrimitive private constructor(private val json: String) : JsonElement() {
    constructor(value: String) : this(quote(value))
    constructor(value: Number) : this(value.toString())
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
