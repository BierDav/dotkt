package lib

internal fun shout(text: String) = text.uppercase()

class Speaker(val say: (String) -> String = ::shout)
