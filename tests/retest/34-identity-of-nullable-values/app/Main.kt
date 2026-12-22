// `===` with a nullable enum. Two different entries are "identical", and an entry is not identical to itself when only one side is
// nullable. An enum entry is one object in Kotlin, so neither depends on boxing. Kotlin does not promise anything for boxed
// numbers, but two different numbers can never be identical.
import kotlin.coroutines.*

enum class Level { A, B }

fun both(a: Level?, b: Level?) = a === b
fun notBoth(a: Level?, b: Level?) = a !== b
fun one(a: Level?, b: Level) = a === b
fun none(a: Level, b: Level) = a === b
fun numbers(a: Int?, b: Int?) = a === b
fun alias(a: Int?): Boolean { val b = a; return a === b }

// Not nullable, as in the lifecycle library of Compose
class Owner(var level: Level)
fun stop(owner: Owner): String { if (owner.level === Level.A) return "stopped"; return "running" }
fun required(level: Level): String { require(level !== Level.A) { "A" }; return "ok" }
suspend fun inSuspendLambda(owner: Owner): String {
    var last = Level.A
    val work: suspend (Level) -> String = { event ->
        suspendCoroutine<Unit> { it.resume(Unit) }
        val seen = if (event === last) "same" else "changed"
        last = event
        if (owner.level === Level.B) seen else "stopped"
    }
    return work(Level.A) + " " + work(Level.B) + " " + work(Level.B)
}
fun <T> finished(block: suspend () -> T): Any? {
    var result: Any? = "not finished"
    block.startCoroutine(Continuation(EmptyCoroutineContext) { result = it.getOrThrow() })
    return result
}

fun main() {
    check("Level? === Level?, different", false) { both(Level.A, Level.B) }
    check("Level? !== Level?, different", true) { notBoth(Level.A, Level.B) }
    check("Level? === Level, same", true) { one(Level.B, Level.B) }
    check("Int? === Int?, different", false) { numbers(5, 6) }
    check("Int? === its own copy", true) { alias(5) }
    check("control: Level? === Level?, same", true) { both(Level.B, Level.B) }
    check("control: Level? === Level?, null", false) { both(null, Level.B) }
    check("control: Level === Level", true) { none(Level.B, Level.B) }
    check("control: Level === Level, different", false) { none(Level.A, Level.B) }
    check("control: property === constant", "stopped running") { stop(Owner(Level.A)) + " " + stop(Owner(Level.B)) }
    check("control: require(level !== constant)", "ok") { required(Level.B) }
    check("control: suspend lambda with a captured var", "same changed same") { finished { inSuspendLambda(Owner(Level.B)) } }
    finish()
}
