import kotlin.reflect.KProperty

class loggingLazy<THIS, PROP : Any>(val initFn: () -> PROP) {
    // lateinit var should be used sparingly
    // It says "This property is not nullable, but not initialized immediatly.
    // I guarantee that I will handle this non-nullable, not yet initialized property correctly."
    lateinit var store: PROP

    operator fun getValue(thisRef: THIS, property: KProperty<*>): PROP {
        // Check if we already initialized the data
        // If not, let's do it now
        if (!::store.isInitialized) {
            store = initFn()
            println("Lazy initialized property ${property.name} of $thisRef has now been initialized to $store")
        }
        return store
    }
}

private val charPool: List<Char> = ('a'..'z') + ('A'..'Z') + ('0'..'9')

// "Very expensive method"
fun generateGenes(length: Int) = CharArray(length) { charPool.random() }.joinToString("")

data class Cat(val name: String = "Mitzi") {
    // The lambda will be called on the very first access to this property
    val genes: String by loggingLazy { generateGenes(100) }
}

fun main() {
    // No genes generated here
    val cat1 = Cat()
    val cat2 = Cat("Claudia")
    val cat3 = Cat("King")

    // Neither are here
    println(cat1)
    println(cat2)
    println(cat3)

    // ... but here
    println(cat1.genes)
    println(cat1.genes)
}