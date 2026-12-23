package lib

internal object Defaults {
    val greeting = "hello"
    val greet: (String) -> String = { "hello $it" }
}

private object Hidden { val number = 7 }

internal class Box(val number: Int)

class Greeter(val greet: (String) -> String = Defaults.greet)

fun greeting(text: String = Defaults.greeting) = text

fun fromPrivateObject(number: Int = Hidden.number) = number

fun fromInternalClass(number: Int = Box(3).number) = number
