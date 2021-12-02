// Similar to sealed interfaces there exist sealed classes
// Sealed classes are abstract and cannot be instanciated
sealed interface Printable {
    fun print()

    // default implementations are possible
    fun printToString() {
        println(toString())
    }

    val prefix: String // abstract, has to be overriden;
    // could also have a default implementation
    // get() = "> "
    // Properties defined in interfaces have no backing field
    // Thus, getters and setter cannot reference 'field'

    fun printToStringWithPrefix() {
        println("$prefix ${toString()}")
    }
}

sealed interface Named {
    val name: String
}

open class Animal(
    override val name: String, // we can also override properties in the primary constructor
    val kind: String
) : Printable, Named {
    // Was abstract, had to be overriden
    override val prefix: String = "Animal:"

    // Even more elegant: Override with a getter, so no backing field is created:
    // override val prefix: String
    //    get() = "Animal:"

    override fun print() {
        println("I am the animal $name")
    }

    override fun toString(): String {
        return name
    }
}

class Shop(override val name: String, val location: String) : Named

// Since we use a sealed interface, the compiler can perform an
// exhaustiveness check here.
// Otherwise we would need an else branch (because the compiler might
// not know if there are other inheriting classes of Named)
fun getDescriptionText(x: Named) = when (x) {
    is Animal -> "${x.kind} ${x.name}"
    is Shop -> "${x.name} located at ${x.location}"
}

fun main() {
    val a = Animal("Billy", "Dog")
    val s = Shop("Spar", "St. Martin")

    a.print()
    a.printToString()
    a.printToStringWithPrefix()

    println(getDescriptionText(a))
    println(getDescriptionText(s))
}