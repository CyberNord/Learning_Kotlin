class Car(val make: String, val price: Int) {
    private val tires = 4

    class Shop(val make: String, val owner: String) {
        fun buy(car: Car) {
            if (car.make != make) {
                println("We do not sell ${car.make} here")
            } else {
                println("Thanks for ${car.price} to buy ${car.tires} tires and some metal")
            }
        }
    }
}

class Game(val name: String) {
    inner class Card(val name: String) {
        override fun toString(): String {
            // Access outer class with this@OuterClassName if necessary
            return "Card $name of game ${this@Game.name}"
        }
    }

    fun createCard(cardName: String) =
        //this.Card(cardName)
        Card(cardName)
}

fun main() {
    val c = Car("Toyota", 14_000)
    val shop = Car.Shop("Mazda", "Mrs. Baumgartner")

    shop.buy(c)

    val risk = Game("Risk")
    val card = risk.Card("Madagascar")
    val card2 = risk.createCard("Alaska")
    // instances of an inner class always belong to an object
    // of the corresponding outer class
    // val card3 = Game.Card("Standalone Card")

    println(card)
    println(card2)
}