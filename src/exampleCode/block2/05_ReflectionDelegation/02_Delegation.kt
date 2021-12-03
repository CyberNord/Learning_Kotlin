interface SoundGenerator {
    fun startSoundGenerator()
    fun makeSound()
}

class Siren : SoundGenerator {
    override fun startSoundGenerator() {
        println("... siren started ...")
    }

    override fun makeSound() {
        startSoundGenerator()
        println("Wiiiiuuuhhh Wiiiiuuuuhhhh")
    }
}

class Parrot : SoundGenerator {
    override fun startSoundGenerator() {
        println("... parrot drinks water...")
    }

    override fun makeSound() {
        startSoundGenerator()
        println("Graaaah!")
    }
}

open class House(val size: Int)

class FireDepartment // : House(), Siren() // Cannot inherit from two classes
    (private val soundGen: SoundGenerator = Siren()) : House(400), SoundGenerator by soundGen {
    // methods inherited from SoundGenerator are automatically overridden
    // to forward to soundGen

    // Just for explaining: This is how the default implementation looks like
    // Thus, in real code, you would not write the overridden method
    override fun makeSound() {
        soundGen.makeSound()
    }
}

class PoliceDepartment // : House(), Siren() // Cannot inherit from two classes
    (private val soundGen: SoundGenerator = Siren()) : House(500), SoundGenerator by soundGen {
    // methods inherited from SoundGenerator are automatically overridden
    // to forward to soundGen

    // Note that overridden members do not get called from the members of the delegate object,
    // which can only access its own implementations of the interface members.
    override fun startSoundGenerator() {
        // This is only executed if called directly on the police department,
        // not from within a sound generator ("no dynamic binding" from delegate object)
        println("ATTENTION! May the police may have your attention please?")
    }
}

class Hospital() :
    House(4000),
    SoundGenerator by Siren() // We can also directly provide an object here, but then we cannot access it from code

fun main() {
    val fireDep = FireDepartment()
    fireDep.startSoundGenerator()
    fireDep.makeSound()

    val policeDep = PoliceDepartment(Parrot())
    policeDep.startSoundGenerator()
    policeDep.makeSound()
}