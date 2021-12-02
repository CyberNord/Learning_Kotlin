import java.awt.Color
import java.awt.event.MouseAdapter
import java.awt.event.MouseEvent
import java.awt.event.MouseWheelEvent
import javax.swing.JButton

fun main() {
    val helloWorld = object {
        val hello = "Hello"
        val world = "World"

        // object expressions extend Any,
        // so `override` is required on `toString()`
        override fun toString() = "$hello $world"
    }

    println(helloWorld)

    val button = JButton()
    // We create an anonymous object using an object expression
    // This anonymous object inherits from MouseAdapter
    button.addMouseListener(object : MouseAdapter() {
        override fun mouseClicked(e: MouseEvent?) {
            println("Mouse has been clicked")
        }
    })
    button.addMouseListener(DefaultListener)

    val someAddition = calculation(5, 8, '+')
    println(someAddition.left)
    println(someAddition.right)
    println(someAddition.evaluate())

    println(StringUtilities.firstFour("Beerenpunsch"))

    val house = House.create()
    // println(house.agencyProvision) // Agency provision is not part of an instance ...
    println(House.agencyProvision) // ... but part of the Companion (similar to a static in Java)
	println(House.Companion.agencyProvision) // Companion name can but has not to be provided
}

private fun calculation(a: Int, b: Int, op: Char) = object {
    val left = a
    val right = b

    fun evaluate() = when (op) {
        '+' -> a + b
        '-' -> a - b
        else -> null
    }
}

object StringUtilities {
    fun first(str: String) = str.first()
    fun firstTwo(str: String) = str.take(2)
    fun firstThree(str: String) = str.take(3)
    fun firstFour(str: String) = str.take(4)
}

object DefaultListener : MouseAdapter() {
    override fun mouseClicked(e: MouseEvent?) {
        println("Mouse clicked")
    }

    override fun mouseWheelMoved(e: MouseWheelEvent?) {
        println("Wheeee!")
    }
}

interface Factory<T> {
    fun create(): T
}

class House() {
    companion object : Factory<House> {
        const val agencyProvision = 3.6

        override fun create() = House()
    }
}