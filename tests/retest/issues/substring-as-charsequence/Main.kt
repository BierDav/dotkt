fun main() {
    val s = "ab cd"
    println(s.substring(3, s.length).isBlank())
    println(s.substring(3).isBlank())
}
