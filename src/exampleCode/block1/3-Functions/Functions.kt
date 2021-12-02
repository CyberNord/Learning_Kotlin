import Fraction.Companion.over

fun main() {
    println(half(9))
    println(powerOf(2, 10))

    val billy = SleepyDog()

    // 'where' uses default value
    billy.run(20)
    println(billy.hunger)

    // 'amount' uses default value
    billy.run(where = "Dog Park")
    println(billy.hunger)

    // no default values, but different order
    billy.run(where = "Dog Park", amount = 15)
    println(billy.hunger)

    billy.eat()
    println(billy.hunger)
    billy.eat(100)
    println(billy.hunger)

    println(halfAsExplicitExpression(9))
    println(halfAsExpression(9))

    val numbers = arrayOf(68, 419)
    val numberList = asList(1, 17, 42, *numbers, 1717)

    val f1 = Fraction(1, 7)
    val f2 = 3 over 7
    println(f1 hasSameN f2)
    println(f1 hasSameD f2)
}

// Parameter types must be explicitly typed
fun half(x: Int): Double {
    return x / 2.0
}

fun powerOf(
    base: Int,
    exponent: Int, // trailing comma possible
): Double {
    return Math.pow(base.toDouble(), exponent.toDouble())
}

open class Animal {
    var hunger = 0
    var isSleepy = false

    // Default value is written after the parameter name
    open fun run(amount: Int = 20, where: String = "Forest") {
        hunger = Math.min(100, hunger + amount)
    }

    // Default value is written after the parameter name
    open fun eat(amount: Int = 10) {
        hunger = Math.max(0, hunger - amount)
    }
}

class SleepyDog : Animal() {
    // No default value is allowed.
    // Same default value as in parent class is used
    override fun eat(amount: Int) {
        super.eat(amount)
        // SleepyDog gets tired during eating
        isSleepy = true
    }
}

fun doIt(what: String): Unit {
    println("I do $what!")
}

// Unit is optional and is
// typically not written
fun doItAgain(what: String) {
    println("I do $what again!")
}

fun neverWillIEverReturnNormally(i: Int): Nothing {
    if (i < 0) {
        // Throws IllegalStateException
        error("Too small i")
    }
    while (true) {
        print("I am stuck here forever")
        Thread.sleep(1000)
    }

    // return Nothing // Not possible because Nothing is not an object
    // return Nothing() // Not possible because the constructor of Nothing is private
}

fun halfAsExplicitExpression(x: Int): Double = x / 2.0

// Return type can be inferred for single-expression functions
fun halfAsExpression(x: Int) = x / 2.0

fun <T> asList(vararg ts: T): List<T> {
    val result = ArrayList<T>()
    for (t in ts) // ts is an Array
        result.add(t)
    return result
}

class Fraction(
    val numerator: Int = 1,
    val denominator: Int = 1
) {
    // infix method must have a single parameter
    infix fun hasSameN(other: Fraction) = this.numerator == other.numerator

    // infix method must have a single parameter
    infix fun hasSameD(other: Fraction) = this.denominator == other.denominator

    // "Equivalent" to Java statics
    companion object {
        // Extension function for Int
        // Int now has a infix-function called 'over'
        infix fun Int.over(other: Int) = Fraction(this, other)
    }
}