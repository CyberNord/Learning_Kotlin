data class User(val nickname: String)

data class Message(val receiver: User, val sender: User, val content: String = "Empty") {
    // Properties not part of the primary constructor will not be included in toString(), equals(), etc.
    // To be able to set this one in the secondary constructor, we mark it as var (mutable)
    // but we set its setter to private
    var header: String = ""
        private set

    constructor(receiver: User, sender: User, message: String, header: String)
            : this(receiver, sender, message) {
        this.header = header
    }
}

fun main() {
    val susiUser = User("happy_susi")
    val ferrariUser = User("ferrari420")

    val message1 = Message(susiUser, ferrariUser, "Hello Susi!")
    val message2 = Message(susiUser, ferrariUser, "Hello Susi!", "Love Letter")

    // toString
    println(message1)
    println(message2)

    // equals
    println(message1 == message2)

    // hashCode
    println("${message1.hashCode()} ${message2.hashCode()}")

    // destruction
    val comp1 = message1.component1()
    val comp2 = message1.component2()
    val comp3 = message1.component3()
    println("$comp1 $comp2 $comp3")
    val (r, s, c) = message1 // r = m1.component1(), s = ...
    println("$r $s $c")

    // copy method
    // create new object that has same properties as base object except those provided as parameter
    val answer = Message(ferrariUser, susiUser, "I like Fiat more, sorry")
    val answer2 = answer.copy(content = "Please do not write again") // same sender, same receiver

    // destruction works also in loops
    val messages = listOf(message1, message2, answer, answer2)
    // use underscore for unused destruction variable to not bind them
    for ((_, sender, content) in messages) {
        println("${sender.nickname} wrote: $content")
    }
}