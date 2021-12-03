import kotlin.properties.Delegates

class Food(val name: String, price: Double) {
    // Initial value + change listener
    var price: Double by Delegates.observable(price) { prop, oldValue, newValue ->
        println("${prop.name} has been changed to $newValue")
    }
}

fun main() {
    val schnitzel = Food("Schnitzel", 12.90)
    val pizza = Food("Schnitzel", 9.90)

    schnitzel.price = 13.40
    pizza.price = 10.40
}