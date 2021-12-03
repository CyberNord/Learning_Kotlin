import kotlin.reflect.KProperty

class ChangeWriter<THIS, PROP>(initVal: PROP) {
    var store: PROP = initVal

    operator fun setValue(thisRef: THIS, property: KProperty<*>, newValue: PROP) {
        println("${property.name} of $thisRef changed from $store to $newValue")
        store = newValue
    }

    operator fun getValue(thisRef: THIS, property: KProperty<*>) = store
}

data class Goat(val name: String = "Berta") {
    var milkProduced: Int by ChangeWriter(0)
    var babies: Int by ChangeWriter(0)
}

fun main() {
    val goaty = Goat("Goaty")
    goaty.milkProduced += 2
    goaty.babies += 4
}