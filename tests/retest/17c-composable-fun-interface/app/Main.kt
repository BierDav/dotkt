// A lambda literal converted to a fun interface with a @Composable method. The Compose compiler plugin replaces the literal
// with a stored function object, so this is bug 17: InvalidCastException, ComposableLambdaImpl to Decorator.
import androidx.compose.runtime.*

fun interface Decorator { @Composable fun Decorate(content: @Composable () -> Unit) }

fun decorator(): Decorator = Decorator { content -> content() }
fun workaround(): Decorator = object : Decorator { @Composable override fun Decorate(content: @Composable () -> Unit) = content() }

fun main() {
    check("lambda", true) { decorator() is Decorator }
    check("control: object", true) { workaround() is Decorator }
    finish()
}
