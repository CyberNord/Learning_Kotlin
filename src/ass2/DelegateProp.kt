package ass2

import java.io.File
import kotlin.reflect.KProperty


data class Animal(
    val dna : String
){
    var hairColor : String?  by StringFileStorage()
    var name: String?  by StringFileStorage()
    var hairAmount : Int?  = null

    override fun toString(): String{
        return "$dna -$name - $hairColor - $hairAmount"
    }
}

private fun propertyFileName(thisRef: Animal, property: KProperty<*>)=
    "${thisRef.dna}_${property.name}.prop"


class  StringFileStorage{
    operator fun setValue(thisRef: Animal, property: KProperty<*>, newValue : String?) {
        val f = File(propertyFileName(thisRef, property))
        if(f.exists()) {
            f.delete()
        }
        if(newValue != null){
            f.createNewFile()
            f.writeText(newValue)
        }

    }

    operator fun getValue(thisRef: Animal, property: KProperty<*>) : String? {
        val f = File(propertyFileName(thisRef, property))
        if(f.exists()){
            val content = f.readText()
            return content.ifEmpty {
                null
            }
        }
        return null
    }
}

fun main(){
    val animal = Animal("TACTACGG")
    println(animal)

    animal.name = "Harry"
    animal.hairAmount = 9001
    animal. hairColor = "Green"

    println(animal)

}
