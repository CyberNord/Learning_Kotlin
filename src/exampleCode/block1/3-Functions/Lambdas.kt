fun main() {
    // All of the following are equivalent

    // Lambda is placed as a normal parameter, the lambda's parameter has a name and a type specified (as in Java)
    // val data = generateSequence(0, { previous : Int -> previous + 1 })

    // Type of the lambda's parameter can be omitted (as in Java)
    // val data = generateSequence(0, { previous -> previous + 1 })

    // If the function parameter is the last one, it can (and should) be places outside the parameter parenthesis
    // val data = generateSequence(0) { previous -> previous + 1 }

    // If the lambda only has a single parameter, we do not have to name it and can call it 'it'
    val data = generateSequence(0) { it + 1 }

    // The lambda is of type (Int) -> Int, i.e., it receives a single int parameter and returns an int
    // Gone are the times you have to remember the whole java.util.function package
    val f : (Int) -> Int = { it + 1 }

    println(f.invoke(1))
    println(f(1))

    // Check out repeats signature:
    // fun repeat(times: Int, action: (Int) -> Unit)
    repeat(10) {
        // 'it' would be the current index
        print("K-")
    }
    println("Kotlin")
}

fun <A, B> mapIf(data: Collection<A>, predicate : (A) -> Boolean, mapper : (A) -> B) {
    val list = mutableListOf<B>()
    for(a in data) {
        if(predicate(a)) {
            list.add(mapper(a))
        }
    }
}