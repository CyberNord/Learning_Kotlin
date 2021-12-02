fun Int.toFraction() = Fraction(this)
fun Fraction?.toFloat() =
    if (this == null)
        0f
    else
        this.numerator.toFloat() / this.denominator

fun MutableList<*>.clearAndPrint() {
    while (this.size > 0) {
        val removedElement = this.removeAt(0)
        println(removedElement)
    }
}

fun main() {
    val names: MutableList<String> = mutableListOf("Herbert", "Markus", "Alex")
    val names2: List<String> = names
    names.clearAndPrint() // Extension method calls are resolved statically

    // Error: Unresolved reference. None of the following candidates is applicable because of receiver type mismatch:
    // public fun MutableList<*>.clearAndPrint()
    // names2.clearAndPrint()

    val frac = 3.toFraction()
    val frac2 : Fraction? = null
    println(frac.toFloat()) // 3
    println(frac2.toFloat()) // 0
}