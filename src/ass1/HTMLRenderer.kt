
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
}

// Row 4 Element 2
data class ListItem(override val elements: List<Element>) : ContaierElement{
    override val tag: String
        get() = "li"

    constructor(vararg elements: Element) : this(elements.toList())

}

// Row 4 Element 3
data class HTMLList(override val elements: List<Element>) : ContaierElement {
    override var tag: String
        get() = "html-list"
        set(value) {}

    constructor(vararg elements: ListItem, tag: String) : this(elements.toList()) {
        val ordered: Boolean
        this@HTMLList.tag = tag
        when (tag) {
            "ol" -> {
                ordered = true
            }
            "ul" -> {
                ordered = false
            }
            else -> { /* TODO Error case */ }
        }
    }
}

// Row 4 Element 4
data class Heading(override val text: String) : TaggedTextElement {
    override var tag: String
        get() = "h"     // Todo h1-h6
        set(value) {}
}


// Row 4 Element 5
data class Paragraph(override val text: String) : TaggedTextElement {
    override val tag: String
        get() = "p"
}

// Row 4 Element 6
data class Text(override val text: String) : TextElement


//------------------------------------------------------------


// Row 5 Element 3
object HTMLRenderer {
    //fun render(Element) : String = when ...
    //fun render(Page) : String = when ...
}