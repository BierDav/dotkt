// `.name` read directly off a callable-reference expression is the referenced declaration's Kotlin name. A function
// reference is a CLR function-carrier delegate with no runtime name, so the name must not be read through a
// `KCallable`/`KFunction` member of that delegate. Bound receivers are still evaluated, once and in order.
import NUnit.Framework.TestAttribute
import NUnit.Framework.Legacy.ClassicAssert.AreEqual as assertEquals

enum class CrNamePadding { NONE, ZERO }

interface CrNameFormatBuilder {
    interface WithTime : CrNameFormatBuilder {
        fun hour(padding: CrNamePadding = CrNamePadding.ZERO)
    }
}

interface CrNameMembers {
    fun hour()
    val minute: Int
}

class CrNameBox(val value: Int) {
    fun twice(): Int = value * 2
}

class CrNameGeneric<T>(val item: T) {
    fun read(): T = item
}

object CrNameSingleton {
    fun ping(): String = "pong"
}

fun crNameTopLevel(value: Int): Int = value

fun String.crNameShout(): String = uppercase()

val crNameLog = mutableListOf<String>()

fun crNameMakeBox(tag: String): CrNameBox {
    crNameLog.add(tag)
    return CrNameBox(1)
}

// The getter shape from kotlinx-datetime's format directives: the name read happens inside a property accessor.
val crNameInterfaceDirective: String get() = "${CrNameMembers::hour.name}()"

class CrNameHourDirective {
    val builderRepresentation: String get() = "${CrNameFormatBuilder.WithTime::hour.name}()"
}

class CallableReferenceNameTests {
    @TestAttribute
    fun unboundMemberFunctionReferenceNamesInAccessors() {
        assertEquals("hour()", crNameInterfaceDirective)
        assertEquals("hour()", CrNameHourDirective().builderRepresentation)
        assertEquals("twice", CrNameBox::twice.name)
        assertEquals("read", CrNameGeneric<String>::read.name)
    }

    @TestAttribute
    fun topLevelExtensionLocalAndConstructorReferenceNames() {
        fun localHelper(): Int = 1
        assertEquals("crNameTopLevel", ::crNameTopLevel.name)
        assertEquals("crNameShout", String::crNameShout.name)
        assertEquals("localHelper", ::localHelper.name)
        assertEquals("uppercase", String::uppercase.name)
        assertEquals("<init>", ::CrNameBox.name)
    }

    @TestAttribute
    fun boundReferenceNamesEvaluateReceiverOnce() {
        val box = CrNameBox(3)
        assertEquals("twice", box::twice.name)
        assertEquals("crNameShout", "text"::crNameShout.name)
        assertEquals("ping", CrNameSingleton::ping.name)
        crNameLog.clear()
        assertEquals("twice", crNameMakeBox("first")::twice.name)
        assertEquals("crNameShout", crNameMakeBox("second").toString()::crNameShout.name)
        assertEquals(listOf("first", "second"), crNameLog)
    }

    @TestAttribute
    fun propertyReferenceNames() {
        assertEquals("minute", CrNameMembers::minute.name)
        assertEquals("value", CrNameBox(4)::value.name)
        assertEquals("item", CrNameGeneric<String>::item.name)
    }
}
