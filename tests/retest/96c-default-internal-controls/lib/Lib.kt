package lib

object PublicDefaults { val greeting = "hello" }
internal object Defaults { val greeting = "hello" }

internal val topLevel = "top"
internal fun shout(text: String) = text.uppercase()
internal fun fromObject() = Defaults.greeting

fun publicObject(text: String = PublicDefaults.greeting) = text
fun topLevelValue(text: String = topLevel) = text
fun internalFunction(text: String = shout("a")) = text
fun lambdaWithInternalFunction(make: (String) -> String = { shout(it) }) = make("b")
fun throughAFunction(text: String = fromObject()) = text
fun givenInside(text: String? = null) = text ?: Defaults.greeting
fun calledInside() = publicObject() + givenInside()
