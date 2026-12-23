import lib.*

fun main() {
    check("public object", "hello") { publicObject() }
    check("internal top-level value", "top") { topLevelValue() }
    check("internal function", "A") { internalFunction() }
    check("lambda that calls an internal function", "B") { lambdaWithInternalFunction() }
    check("object read by an internal function", "hello") { throughAFunction() }
    check("null as the default", "hello") { givenInside() }
    check("called inside the library", "hellohello") { calledInside() }
    finish()
}
