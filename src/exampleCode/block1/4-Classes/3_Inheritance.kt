open class Parent(val firstName: String) {
    // Calculated property to prevent backing field
    open val nameLength
        get() = firstName.length

    open fun doIt() {
        println("Do it!")
    }
}

class Child(
    firstName: String,
    val lastName: String
) : Parent(firstName) {
    override val nameLength: Int
        get() = super.nameLength + lastName.length

    override fun doIt() {
        super.doIt()
        println("But childish!")
    }
}

class ChildWithPrimaryConstructor(
    firstName: String = "Markus" // no val, just a parameter
) : Parent(firstName) // forward the parameter to the parent class

class ChildWithSecondaryConstructor : Parent {
    constructor(firstName: String) : super(firstName) {}
}

