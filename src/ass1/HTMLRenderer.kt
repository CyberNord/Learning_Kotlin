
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
    val closetag: String
        get() = "<$tag>"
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

    fun Div(elem: List<Element>){}
    fun Div(lit: Array<ListItem>){}
}

// Row 4 Element 2
data class ListItem(override val elements: List<Element>) : ContaierElement{
    override val tag: String
        get() = "li"

    constructor(vararg elements: Element) : this(elements.toList())

    fun Listitem(elem: Array<Element>){}
    fun Listitem(elem: List<Element>){}

}

// Row 4 Element 3
data class HTMLList(override val elements: List<ListItem>, val ordered: Boolean) : ContaierElement {
    override var tag: String
        get() = if(ordered)  "ol" else "ul"
        set(value) {}


    constructor(vararg elements: ListItem, ordered: Boolean) :this (elements.toList(), ordered)

    //TODO
    fun render(element: Element) : String{
        return  element.javaClass.name.toString()
    }

    fun render(vararg elements: Element) : String {
        return elements.forEach { render(it) }.toString()
    }

    fun HTMLList(bool: Boolean, lit: Array<ListItem>){}
    fun HTMLList(lit: List<ListItem>, bool: Boolean ){}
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

    fun Heading(i: Int, str: String){}

}


// Row 4 Element 5
data class Paragraph(override val text: String) : TaggedTextElement {
    override val tag: String
        get() = "p"

    fun Paragraph(str: String){}

}

// Row 4 Element 6
data class Text(override val text: String) : TextElement{

    fun Text(str: String){}
}


//------------------------------------------------------------

// Row 5 Element 1
object ElementKt{

    fun h(content: String, num: Int) {}
    fun h1(content: String) {}
    fun h2(content: String) {}
    fun h3(content: String) {}
    fun h4(content: String) {}
    fun h5(content: String) {}
    fun h6(content: String) {}
    fun indentEachLine(str: String, i: Int, ch: Char) {}
    fun main() {}
    fun p(str: String){}
    fun text(str: String){}
}

// Row 5 Element 2
data class Page(val elements: List<Element>, val title: String){

    constructor(vararg elements: Element, title: String) : this(elements.asList(),title)

    fun Page(str: String, ele: Array<Element>){}
    fun Page(str: String, ele: List<Element>){}
}


// Row 5 Element 3
object HTMLRenderer {
    fun render(ele: Element){}
    fun render(p: Page){}
}

fun main(){
    //do stuff
}

fun String.indentEachLine(depth: Int = 2, symbol: String = " ") = this.split("\n").joinToString("\n") { symbol.repeat(depth) + it }
//  fun <T> Array<out T>.toList(): List<T>
//  fun File.writeText(text: String, charset: Charset = Charsets.UTF_8): Unit
