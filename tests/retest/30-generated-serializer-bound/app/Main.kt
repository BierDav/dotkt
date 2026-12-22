// The `serializer()` that the serialization compiler plugin generates for a class with `T : Bound` has no bound itself.
// The JVM ignores that. .NET checks it: TypeLoadException "violates the constraint of type parameter".
import kotlinx.serialization.*
import kotlinx.serialization.descriptors.*
import kotlinx.serialization.encoding.*

interface Shape

@Serializable class Circle(val radius: Int) : Shape
@Serializable class Free<T>(val content: T)
@Serializable class Bounded<T : Shape>(val content: T)
@Serializable(with = CustomSerializer::class) class Custom<T : Shape>(val content: T)

class CustomSerializer<T : Shape>(private val inner: KSerializer<T>) : KSerializer<Custom<T>> {
    override val descriptor: SerialDescriptor = PrimitiveSerialDescriptor("custom", PrimitiveKind.STRING)
    override fun serialize(encoder: Encoder, value: Custom<T>) = inner.serialize(encoder, value.content)
    override fun deserialize(decoder: Decoder): Custom<T> = Custom(inner.deserialize(decoder))
}

fun main() {
    val circle = Circle.serializer()
    check("generated serializer", "Bounded") { Bounded.serializer(circle).descriptor.serialName }
    check("custom serializer", "custom") { Custom.serializer(circle).descriptor.serialName }
    check("control: no bound", "Free") { Free.serializer(circle).descriptor.serialName }
    check("control: custom serializer directly", "custom") { CustomSerializer(circle).descriptor.serialName }
    finish()
}
