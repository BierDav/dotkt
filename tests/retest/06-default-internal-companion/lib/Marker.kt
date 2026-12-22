package lib

class Marker private constructor(val id: Int) {
    internal companion object { internal val INSTANCE = Marker(42) }
}

fun useMarker(x: Int, marker: Marker = Marker.INSTANCE): Int = x + marker.id
