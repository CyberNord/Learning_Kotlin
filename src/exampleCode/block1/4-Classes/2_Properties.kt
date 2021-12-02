import java.awt.Color

val List<*>.lastIndex
    get() = this.size - 1

class DemoClass {
    // has type Int, default getter and setter
    var initialized = 1

    // has type Int, default getter
    // must be initialized during constructor (e.g., in an init block)
    val simple: Int?

    init {
        simple = 10
    }
}

class Rectangle(
    val width: Int, // has backing field
    val height: Int // has backing field
) {
    // public get, private set
    var color: Color? = null
        private set


    // A backing field is only used if a property holds a value in memory.
    // Thus, a backing field will be generated for a property if it uses the
    // default implementation of at least one of the accessors,
    // or if a custom accessor references it through the 'field' identifier.
    // Fields cannot be declared directly.
    // Thus, no backing field is created for 'area':
    // It has no setter, and the getter does not use a backing field
    val area: Int
        get() = this.width * this.height

    var loudProperty = 1
        get() {
            println("Read-Shout!")
            return field
        }
        set(x) {
            println("Set-Shout!")
            field = x
        }
}