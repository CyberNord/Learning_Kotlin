import kotlin.reflect.*
import kotlin.reflect.full.declaredMemberProperties
import kotlin.reflect.full.declaredMembers
import kotlin.reflect.full.primaryConstructor
import kotlin.reflect.full.staticProperties
import kotlin.reflect.jvm.reflect

data class Person(
    val firstName: String = "Betty",
    val lastName: String = "Broccolini",
    val children: List<String> = listOf(),
    var age: Int = 18
) {
    fun print() {
        println(this)
    }

    fun hasLongName() = firstName.length + lastName.length >= 20
}

fun main() {
    val bettyBroccolini = Person()
    val bettyBroccoliniAsAny: Any = bettyBroccolini

    val sepp = Person("Sepp-Seraphin", "van de Kotlin")

    // ################
    // Class References
    // ################
    val personKClass = Person::class
    val personJavaClass = personKClass.java
    val personKClass2 = personJavaClass.kotlin
    val personKClass3 = bettyBroccolini::class
    val personKClass4 = bettyBroccoliniAsAny::class // dynamically bound to Person, not Any

    println("Class<Person> as we know it from Java: $personJavaClass")
    println("KClass<Person>: $personKClass")
    println(personKClass.isData)
    println(personKClass.isFinal)
    println(personKClass.declaredMemberProperties)

    val reflectionPerson = personKClass.primaryConstructor?.call("Bruno", "Broccolini", listOf<String>(), 40)
        ?: error("Reflection constructor call failed")
    println(reflectionPerson)

    // ###################
    // Callable References
    // ###################

    // Function reference
    val printPerson1 = Person::print // "this" is the first parameter
    val printPerson2: KFunction1<Person, Unit> = Person::print
    val printPerson3: (Person) -> Unit = Person::print
    printPerson1(bettyBroccolini)
    printPerson2(bettyBroccolini)
    printPerson3(bettyBroccolini)

    execute(bettyBroccolini, printPerson1)
    execute(bettyBroccolini, printPerson2)
    execute(bettyBroccolini, printPerson3)
    execute(bettyBroccolini, Person::print)

    println(printPerson1.parameters) // KFunction has reflection capabilities
    // println(printPerson3.parameters) // Function type does not have reflection capabilities

    val criteria = Person::hasLongName
    println(listOf(bettyBroccolini, reflectionPerson, sepp).filter(criteria))

    // Bound function reference (function call bound to a specific object)
    val printBetty1: KFunction0<Unit> = bettyBroccolini::print
    val printBetty2: () -> Unit = bettyBroccolini::print

    printBetty1()
    printBetty2()

    // Property reference
    val firstNameProp1: KProperty1<Person, String> = Person::firstName
    val firstNameProp2: (Person) -> String = Person::firstName
    println(firstNameProp1.name)
    println(firstNameProp1.isOpen)
    println(firstNameProp1(bettyBroccolini)) // Betty
    println(firstNameProp1.get(bettyBroccolini)) // Betty
    println(firstNameProp1.call(bettyBroccolini)) // Betty
    
    val ageProp = Person::age
    ageProp.set(bettyBroccolini, 21)

    // Bound property reference
    val kotlinLengthProp: KProperty0<Int> = "Kotlin"::length
    println(kotlinLengthProp.name)
    println(kotlinLengthProp())

    val bettyAgeProp = bettyBroccolini::age
    bettyAgeProp.set(23)

    // Constructor references
    val personConstructor1: KFunction4<String, String, List<String>, Int, Person> = ::Person
    val personConstructor2: (String, String, List<String>, Int) -> Person = ::Person
    val p = personConstructor1("Max", "Mini", listOf(), 7)
}


fun <A, B> execute(p: B, pFn: (B) -> A) {
    pFn(p)
}