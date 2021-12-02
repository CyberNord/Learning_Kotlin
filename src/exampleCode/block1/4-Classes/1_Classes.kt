// class keyword + class name + (optional) primary constructor.
// constructor keyword can (and should) be left out for primary constructor
// if no annotations or visibility modifiers are used
class Person constructor(firstName: String = "Defaulty") {
    // Property initializers and init blocks effectively become part of the primary constructor
    // and are executed top to bottom
    // (1)
    val firstName = firstName // Property type inferred
    val lastName = "Allthesame Lastname"

    // (2)
    init {
        println(firstName)
        // println(createdAt) // Error: Variable createdAt must be initialized
    }

    // (3)
    var lastChange = 0L

    // (4)
    init {
        // this.firstName = firstName.uppercase() // Error: val cannot be reassigned
        lastChange = System.currentTimeMillis()
    }
}

// Primary constructor parameters can be marked with "val" and "var"
// The automatically become properties (we will talk about properties in a moment)
class PersonWithKids(
    val firstName: String = "Defaulty",
    val lastName: String = "Allthesame Lastname"
) {
    val children = mutableListOf<String>()

    // Secondary constructor
    constructor(
        firstName: String,
        lastName: String,
        kids: Collection<String>
    ) : this(firstName, lastName) { // Every secondary constructor must call the primary constructor
        children.addAll(kids)
    }
}

fun main() {
    val person = Person("Kyle")
    val compactPerson = PersonWithKids("Bernhard", "Bärlauch", listOf("Susi", "Sandra"))
}