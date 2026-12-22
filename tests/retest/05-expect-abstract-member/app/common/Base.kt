package repro

expect sealed class Base() {
    open fun isSupported(): Boolean
}

// 0.9.37 kotc: "class 'Leaf' is not abstract and does not implement abstract base class member"
// (Compose ui-graphics RenderEffect / BlurEffect).
expect class Leaf(value: Int) : Base
