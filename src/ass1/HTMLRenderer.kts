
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