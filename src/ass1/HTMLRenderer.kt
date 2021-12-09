package ass1

import java.io.File

// Row 1 Element interface
sealed interface Element

//------------------------------------------------------------

// Row 2 Element 1
sealed interface TextElement {
    val text: String
}

// Row 2 Element 2
sealed interface TaggedElement : Element {
    val tag: String
    val openTag: String
        get() = "<$tag>"
    val closeTag: String
        get() = "</$tag>"
}

//------------------------------------------------------------

// Row 3 Element 1
sealed interface ContainerElement : TaggedElement {
    val elements: List<Element>
}

// Row 3 Element 2
sealed interface TaggedTextElement : TaggedElement, TextElement

//------------------------------------------------------------

// Row 4 Element 1
data class Div(override val elements: List<Element>) : ContainerElement {
    override val tag: String
        get() = "div"

    constructor(vararg elements: Element) : this(elements.toList())

    fun Div(elem: List<Element>) {
        elem.forEach { print("$openTag\n  $it\n$closeTag\n") }
    }

    fun Div(arrLit: Array<ListItem>) {
        arrLit.forEach { print("$openTag\n  $it\n$closeTag\n") }
    }
}

// Row 4 Element 2
data class ListItem(override val elements: List<Element>) : ContainerElement {
    override val tag: String
        get() = "li"

    constructor(vararg elements: Element) : this(elements.toList())
}

// Row 4 Element 3
data class HTMLList(override val elements: List<ListItem>, val ordered: Boolean) : ContainerElement {
    override val tag: String
        get() = if (ordered) "ol" else "ul"

    constructor(vararg elements: ListItem, ordered: Boolean) : this(elements.toList(), ordered)
}

// Row 4 Element 4
data class Heading(override val text: String, val level: Int = 1) : TaggedTextElement {
    override var tag: String
        get() = "h$level"
        set(value) {}

    init {
        if (level !in 1..6) {
            error("level is not in range 1-6: level=$level")
        }
    }
}

// Row 4 Element 5
data class Paragraph(override val text: String) : TaggedTextElement {
    override val tag: String
        get() = "p"
}

// Row 4 Element 6
data class Text(override val text: String) : TextElement {
}

//------------------------------------------------------------

// Row 5 Element 1

fun String.h(level: Int): Heading = Heading(this, level)

fun String.h1(): Heading = Heading(this, 1)
fun String.h2(): Heading = Heading(this, 2)
fun String.h3(): Heading = Heading(this, 3)
fun String.h4(): Heading = Heading(this, 4)
fun String.h5(): Heading = Heading(this, 5)
fun String.h6(): Heading = Heading(this, 6)

fun String.p(): Paragraph = Paragraph(this)
fun String.text(): Text = Text(this)

fun String.indentEachLine(depth: Int = 2, symbol: String = " ") =
    this.split("\n").joinToString("\n") { symbol.repeat(depth) + it }

fun main() {                    // read in and print HTML-Page
    val htmlRaw = "D:\\OneDrive\\Informatik\\Semester 5\\KV Kotlin\\homework\\src\\ass1\\input.txt".readContent()

}

// Row 5 Element 2
data class Page(val elements: List<Element>, val title: String) {

    constructor(vararg elements: Element, title: String) : this(elements.asList(), title)
}


// Row 5 Element 3
object HTMLRenderer {

    fun render(ele: Element): String =
        when (ele) {
            is ContainerElement -> {                            // Div, ListItem, HTMLList
                val builder = StringBuilder()
                builder.append(ele.openTag)
                for(i in ele.elements){
                    builder.append(render(i))
                }
                builder.append(ele.closeTag).append("\n")
                builder.toString()
            }
            is TaggedTextElement -> {                           //  Heading, Paragraph
                "${ele.openTag}${ele.text}${ele.closeTag}"
            }
            is TextElement -> {                                 // Text
                ele.text +"\n"
            }
        }



    fun render(p: Page): String {
        val builder = StringBuilder()
        builder.append("<html>\n").append("  <head>\n")
        builder.append("  <title>\n").append(p.title).append("</title>\n")
        builder.append("  <head>\n")
        for(i in p.elements){
            builder.append(render(i)).append("  ")
        }

        builder.append("</head>\n")
        builder.append("<head>\n").append("<html>")
        return builder.toString()
    }
}

// to read in input
fun String.readContent(): String = File(this).readText()