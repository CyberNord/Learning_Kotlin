package my.demo

import my.other.Class
import all.of.thiz.*
import my.things.*
import java.awt.Color
import some.common.ClassName as CM

fun main() {
    // my.other.Class
    val c = Class()
    c.print()

    // all.of.thiz.double
    println(double(2))

    // all.of.thiz.triple
    println(triple(2))

    // some.common.ClassName
    val cm = CM()
    cm.output()

    val b: Byte = 1
    val s: Short = 2
    val i: Int = 3
    val l: Long = 4

    val f: Float = 0.1f
    val d: Double = 0.1
    // val d2 : Double = i // Error: Type mismatch

    printDouble(d)
    // printDouble(i) // Error: Type mismatch
    printDouble(i.toDouble())
    printDouble(d + i)

    println(i == s.toInt())
    println(i > s)
    println(7 / 2)
    println(7.0 / 2)
    println("i: $i")
    println("i shl 1: ${i shl 1}")
    println("i shr 1: ${i shr 1}")
    println("i and 5: ${i and 5}")
    println("i or 5: ${i or 5}")
    println("i xor 1: ${i xor 1}")

    val fourAndSomething = (1 shl 2) and 0x000FF000

    for (c in "Kotlin is nice") {
        println(c)
    }

    println("""
        This is
        a multiline string
        """.trimIndent())

    println("""|This is
               |a multiline string""".trimMargin())

    // Array of int of size 5 with default values [0, 0, 0, 0, 0] (as in Java)
    val arr1 = IntArray(5)

    // Array of int of size 5 initialized via lambda with fixed values [42, 42, 42, 42, 42]
    val arr2 = IntArray(5) { 42 }

    // Array of int of size 5 initialized via lambda with values [0, 2, 4, 6, 8]
    val arr3 = IntArray(5) { i -> i * 2 }

    // Array of int of size 2 with fixed values
    val arr4 = intArrayOf(17, 42)

    // Array<String> of size 5 initialized via lambda with values ["0", "1", "4", "9", "16"]
    val xTimesX = Array(5) { i -> (i * i).toString() }
    // val xTimesX = Array(5) { (it * i).toString() }

    // Array<String> with fixed values ["0", "3", "6", "9"]
    val threeTimes = arrayOf("0", "3", "6", "9")

    // Array<String> of size 5, all fields filled with null (as in Java)
    val nullArr = arrayOfNulls<String>(5)

    // Creates an immutable list
    val names = listOf("Adelheid", "Franz", "Fritz")
    // names.add("Sepp-Seraphin") // Error: Unresolved reference add
    val newNames = names + "Sepp-Seraphin" // Very inefficient, creates new list and copies all elements!

    // Creates a mutable list
    val robots = mutableListOf<Robot>()
    robots.add(Robot("Pew Pew Guy", 3))
    robots += Robot("Tanky", 5) // operator "plusAssign" forwards to method "add"
    println(robots[0] == robots.get(0)) // writes "true" - get() and set() can be replaced by bracket access

    // also has equivalent mutable version
    val numbers = setOf(1, 2, 4, 8, 16)

    // also has equivalent mutable version
    val colors = mapOf(
        "Blue" to Color.BLUE,
        "Red".to(Color.RED),
        Pair("Green", Color.GREEN)
    )
    println(colors["Blue"] == colors.get("Blue")) // writes "true" - get() and set() can be replaced by bracket access

    val x = 10 + my.things.immutableInteger
    // val y = 10 + my.things.LotsOfThings // Error: Unresolved reference: LotsOfThings
    val z = 10 + immutableInteger

    val str = "The following semicolon is optional and no good practice";
    // No new keyword to create instances
    val robo = Robot("Megatron", 10)

    valVarExample()

    smartNullableCastDemo(null)
    smartNullableCastDemo("Krazy Kotlin")

    val name: String? = readLine()
    val nameLen = name?.length ?: -1
    // With !! we tell the compiler "I swear this is not null"
    // If it is null -> NullPointerException
    // Thus: Use VERY sparingly
    val nameLen2 = name!!.length

    smartCastDemo(5)
    smartCastDemo("Kotlin")

    explicitCastDemo(5)
    explicitCastDemo("Kotlin")

    val x1 = 5
    val x2 = 10

    var max = x1
    if (x1 < x2) max = x2

    // With else
    if (x1 > x2) {
        max = x1
    } else {
        max = x2
    }

    // In Kotlin, every control flow structure is an expression, i.e., has a return value
    max = if (x1 > x2) x1 else x2

    when (x) {
        1 -> println("x == 1")
        2 -> println("x == 2")
        else -> {
            println("x is neither 1 nor 2")
        }
    }
    when (x) {
        0, 1 -> println("x == 0 or x == 1")
        else -> println("otherwise")
    }
    val validNumbers = listOf(10, 100, 1000)
    when (x) {
        in 1..10 -> println("x is in the range")
        in validNumbers -> println("x is valid")
        !in 10..20 -> println("x is outside the range")
        else -> println("none of the above")
    }

    val numericValue = when (getRandomBit()) {
        Bit.ZERO -> 0
        Bit.ONE -> 1
        // 'else' is not required because all cases are covered
    }

    hasPrefix(5)
    hasPrefix("Kotlin")
    hasPrefix("prefix Kotlin")

    val temperature = 10
    val humidity = 20

    when {
        temperature > 30 -> print("High Temperature")
        humidity > 80 -> print("High Humidity")
        else -> print("Neither Temp nor Hum is high")
    }

    for (i in 1..3) { // same as 1.rangeTo(3)
        println(i)
    }
    for (i in 1 until 3) { // same as 1.until(3)
        println(i)
    }
    for (i in 6 downTo 0 step 2) { // same as 6.downTo(0).step(2)
        println(i)
    }

    for (i in arr4.indices) {
        println(arr4[i])
    }

    var counter = 5
    while (counter > 0) {
        counter--
    }

    do {
        println("Enter number > 5:")
        val y = readLine()?.toInt() ?: 0
    } while (y <= 5) // y is visible here!

    val str2 : String = readLine() ?: return
    println(str2.length)
}

fun printDouble(d: Double) {
    println(d)
}

fun valVarExample() {
    val a: Int = 1  // immediate assignment

    val b = 2       // `Int` type is inferred

    val c: Int      // Type required when no initializer is provided
    if (b > 0) {
        c = 0       // deferred assignment
    } else {
        c = 1       // deferred assignment
    }

    val d = if (b > 0) 0 else 1 // control flow expressions (more details later on)

    val immutableCounter = 1
    var counter = 1

    // immutableCounter++ // Error: val cannot be reassigned
    counter++

    // Prefer val over var as often as possible!
}

fun smartNullableCastDemo(str: String?) {
    if (str != null) {
        // No safe call operator ?. needed because str is guaranteed to not be null
        println(str.first())
    }
}

fun funnyString(s: String) =
    s.trim().reversed().mapIndexed { i, ch -> if (i % 2 == 0) ch.uppercaseChar() else ch.lowercaseChar() }

fun smartCastDemo(x: Any) {
    if (x is String) {
        // x is automatically cast to String
        println(x.length)
    }
}

fun explicitCastDemo(x: Any) {
    // val str = x as String // Exception raised if x is not a string
    val str: String? = x as? String // Cast to String?, i.e., cast executed if type matches, otherwise null
    println("${str?.length}")
}

fun getRandomBit() = if (Math.random() > 0.5) Bit.ONE else Bit.ZERO

enum class Bit {
    ZERO,
    ONE
}

fun hasPrefix(x: Any) = when (x) {
    is String -> x.startsWith("prefix")
    else -> false
}
