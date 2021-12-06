
package ass1

// Row 1 Element interface
sealed interface Element

//------------------------------------------------------------

// Row 2 Element 1
sealed interface TextElement {
    val text : String
}

// Row 2 Element 2
sealed interface TaggedElement: Element {
    val tag: String
    val openTag: String
        get() = "<$tag>"
    val closeTag: String
        get() = "</$tag>"
}

//------------------------------------------------------------

// Row 3 Element 1
sealed interface ContaierElement: TaggedElement {
    val elements : List<Element>
}

// Row 3 Element 2
sealed interface  TaggedTextElement : TaggedElement, TextElement


//------------------------------------------------------------

// Row 4 Element 1
data class Div(override val elements: List<Element>) : ContaierElement {
    override val tag: String
        get() = "div"

    constructor(vararg elements: Element) : this(elements.toList())

    fun Div(elem: List<Element>){
        elem.forEach { _ ->  print("$openTag\n  $elem\n$closeTag\n")}
    }

    fun Div(lit: Array<ListItem>){
        lit.iterator().forEach { _ -> print("$openTag\n  $lit\n$closeTag\n")}
    }
}

// Row 4 Element 2
data class ListItem(override val elements: List<Element>) : ContaierElement{
    override val tag: String
        get() = "li"

    constructor(vararg elements: Element) : this(elements.toList())

    fun Listitem(elem: List<Element>){
        elem.forEach { _ -> println("$openTag\n  $elem\n$closeTag\n")}
    }

    fun Listitem(lit: Array<Element>){
        lit.iterator().forEach { _ -> println("$openTag\n  $lit\n$closeTag\n")}
    }


}

// Row 4 Element 3
data class HTMLList(override val elements: List<ListItem>, val ordered: Boolean) : ContaierElement {
    override val tag: String
        get() = if(ordered)  "ol" else "ul"

    constructor(vararg elements: ListItem, ordered: Boolean) :this (elements.toList(), ordered)

    fun HTMLList(bool: Boolean, lit: Array<ListItem>){
        HTMLList(bool,lit)
        print("$openTag\n  $elements\n$closeTag\n")
    }

    fun HTMLList(lit: List<ListItem>, bool: Boolean ){
        HTMLList(lit,bool)
        print("$openTag\n  $elements\n$closeTag\n")
    }
}

// Row 4 Element 4
data class Heading(override val text: String, val level : Int = 1) : TaggedTextElement {
    override var tag: String
        get() = "h$level"
        set(value) {}
    init {
        if(level > 6 || level < 1){
            throw error("level is not in range 1-6: level=$level")
        }
    }

    fun Heading(i: Int, str: String){
        Heading(i,str)
        print("$openTag\n  $text\n$closeTag\n")
    }

}


// Row 4 Element 5
data class Paragraph(override val text: String) : TaggedTextElement {
    override val tag: String
        get() = "p"

    fun Paragraph(str: String){
        println("$openTag\n  $str\n$closeTag")
    }

}

// Row 4 Element 6
data class Text(override val text: String) : TextElement{

    fun Text(str: String){
        println(str)
    }
}


//------------------------------------------------------------

// Row 5 Element 1
object ElementKt{

    fun String.h(level: Int): Heading =
        when(level){
            1 -> this.h1()
            2 -> this.h2()
            3 -> this.h3()
            4 -> this.h4()
            5 -> this.h5()
            6 -> this.h6()
            else -> {Heading(this, level)}
        }

    fun String.h1(): Heading = Heading(this, 1)
    fun String.h2(): Heading = Heading(this, 2)
    fun String.h3(): Heading = Heading(this, 3)
    fun String.h4(): Heading = Heading(this, 4)
    fun String.h5(): Heading = Heading(this, 5)
    fun String.h6(): Heading = Heading(this, 6)

    fun String.p(): Paragraph = Paragraph(this)
    fun String.text(): Text = Text(this)

    fun String.indentEachLine(depth: Int = 2, symbol: String = " ") = this.split("\n").joinToString("\n") { symbol.repeat(depth) + it }

    fun main() {
    /*TODO do stuff*/
    }


}

// Row 5 Element 2
data class Page(val elements: List<Element>, val title: String){

    constructor(vararg elements: Element, title: String) : this(elements.asList(),title)

    fun Page(str: String, ele: Array<Element>){}
    fun Page(str: String, ele: List<Element>){}
}


// Row 5 Element 3
object HTMLRenderer {

    /*
Ein exhaustive when ist z.B.:
when(x.val){...}

Also ein when mit einem Element, auf das es sich bezieht.
Du musst hier in der Methode render() ein when benutzen,
dass auf den type des elements losgeht (sowas wie instance of). Also das wird dann irgendwie:

fun render(x: Element) = when(x.type){
instanceof TaggedElement -> ...
instanceof TextElement->...
}

aussehen, schätze ich
*/
    fun render(ele: Element): String{
        when (ele) {
            is TextElement -> {
                return ele.text //"TextElement"
            }
            is TaggedElement -> {
                return ele.toString()//"TaggedElement"
            }
            is TaggedTextElement -> {
                return ele.text
            }
            else -> {
                return ""
            }
        }

    }
    fun render(p: Page){
        /*TODO do stuff*/
    }
}





//  fun <T> Array<out T>.toList(): List<T>
//  fun File.writeText(text: String, charset: Charset = Charsets.UTF_8): Unit
