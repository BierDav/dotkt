import lib.keep

// Two generic functions of another assembly with the same name and a vararg: a call with an array of objects is a build error.
fun main() {
    check("the overload with String keys", "made") { keep("a", "b", value = "made") }
    finish()
}
