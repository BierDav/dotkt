package lib

class Cell<T>(var value: T) { fun read(): T = value; fun size(): Int = value.toString().length }
class Text(val value: String)
fun <T> valueOf(cell: Cell<T>): T = cell.value
