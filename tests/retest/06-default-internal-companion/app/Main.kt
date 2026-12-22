import lib.*

// 0.9.37 bir2cir: "companionValue survived CLR companion use binding" (kotlinx-datetime OverloadMarker).
fun main() {
    check("default reads an internal companion", 43) { useMarker(1) }
    finish()
}
