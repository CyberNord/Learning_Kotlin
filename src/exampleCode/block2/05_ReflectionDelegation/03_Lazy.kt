object DBSimulation {
    fun getDogName() = "Billy" // In reality, this could be a database access
    fun getDogOwner() = "Markus" // Same
}

class Dog {
    val name: String by lazy {
        println("Load dog name from DB")
        DBSimulation.getDogName()
    }
    val owner: String by lazy {
        println("Load dog owner from DB")
        DBSimulation.getDogOwner()
    }

    override fun toString(): String {
        return "$name owner by $owner"
    }
}

fun main() {
    val listOfDogs = mutableListOf<Dog>()
    repeat(100_000) {
        // No data base access executed here
        listOfDogs += Dog()
    }
    do {
        print("Please enter dog ID to print: ")
        val input = readLine() ?: ""
        val id = input.toIntOrNull() ?: -1

        if (id >= 0 && id <= listOfDogs.lastIndex) {
            println(listOfDogs[id])
        }
    } while (input != "x")
}

