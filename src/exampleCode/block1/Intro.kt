package exampleCode.block1

import java.awt.Color
import java.io.File

fun main() {
    println("Hello World")

    for (i in 0..10) {
        println("Count is $i")
    }

    var x = 10
    while (x != 0) {
        x--
        println(x)
    }

    println(whichColor("Red"))
    println(whichColor("Blue"))

//    val lines = File("input.txt").readLines()
//    println("File content:")
//    for (line in lines) {
//        println("> $line")
//    }

    println("Please enter name:")
    val name: String? = readLine()
    val city: String = "Linz"
    val nameLength = name?.length ?: -1

    val toyota = Car("Toyota", 4, 5)
    val smallToyota = toyota.copy(seats = 2)
    println("Data classes automatically provide toString(): $toyota")

    for ((n, t, s) in arrayOf(toyota, smallToyota)) {
        println("$n, $t, $s")
    }

    write("Programming in Kotlin")
    write(prefix = "ATTENTION", message = "Kotlin is nice ", postfix = "Really!")

    val myPerson = Person("Max", 21)
    myPerson.greet()

    val increment : (Int) -> Int = { a ->
        a + 1
    }
    println(increment.invoke(1))
    println(increment(1))

    doTwice {
        println("Hello")
    }
}

fun whichColor(s: String) =
    if (s == "Blue") Color.BLUE
    else Color.BLACK

data class Car(
    val make: String,
    val tires: Int,
    val seats: Int
)

fun write(message: String, prefix: String = "Info", postfix: String = "") {
    println("[$prefix] $message | $postfix")
}

class Person(
    val name : String,
    val age : Int
) {
    fun greet() {
        println("$name says helo!")
    }
}

inline fun doTwice(f : () -> Unit) {
    f()
    f()
}