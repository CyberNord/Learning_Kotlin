import java.awt.BorderLayout
import java.awt.Container
import javax.swing.*

fun frame(title: String, x: Int, y: Int, init: JFrameExt.() -> Unit) : JFrameExt {
    val frame = JFrameExt(title)
    frame.setLocation(x, y)
    frame.init()
    return frame
}
class JFrameExt(title: String) : JFrame(title) {

    fun open() {
        pack()
        isVisible = true
    }

    fun close() {
        isVisible = false
    }

    fun menuBar(init: JMenuBar.() -> Unit) {
        jMenuBar = JMenuBar()
        jMenuBar.init()
    }

    fun JMenuBar.menu(name: String, init: JMenu.() -> Unit) {
        val menu = JMenu(name)
        this.add(menu)
        menu.init()
    }
    fun JMenu.menu(name: String, init: JMenu.() -> Unit) {
        val menu = JMenu(name)
        this.add(menu)
        menu.init()
    }
    fun JMenu.item(name: String) : JMenuItem {
        val item = JMenuItem(name)
        this.add(item)
        return item
    }

    infix fun JMenuItem.onEvent(handler: () -> Unit) : JMenuItem{
        this.addActionListener { handler() }
        return this
    }

    operator fun JMenuItem.plus(handler: () -> Unit) : JMenuItem {
        addActionListener{ handler() }
        return this
    }

    fun content(init: Container.() -> Unit) : Container {
        contentPane.init()
        return  contentPane
    }



    fun panel () : JPanel {
        val panel = JPanel()
        return panel
    }

    fun button (label: String) : JButton {
        val  button = JButton(label)
        return button
    }

    fun Container.borderLayout(init: BorderLayoutBuilder.() -> Unit) : JPanel {
        val panel = BorderLayoutBuilder()
        panel.layout = BorderLayout()
        add(panel)
        panel.init()
        return panel
    }

    class BorderLayoutBuilder : JPanel() {
        private fun <C : JComponent> comp (pos: String, jComp: C, init: C.() -> Unit) : C {
            add(jComp, pos)
            jComp.init()
            return jComp
        }

        fun <C: JComponent> north(jComp : C, init : C.() -> Unit) : JComponent {
            return comp(BorderLayout.NORTH, jComp, init)
        }

        fun <C: JComponent> center(jComp : C, init : C.() -> Unit) : JComponent {
            return comp(BorderLayout.CENTER, jComp, init)
        }
    }


}


fun main() {
    val frame = frame(  "Conversion",  200, 200)  {
        defaultCloseOperation = WindowConstants.EXIT_ON_CLOSE
        menuBar {
            menu("File") {
                item("Exit") onEvent {
                    println("Exit with 0")
                } onEvent  {
                    System.exit(0)

                }
                menu("Settings"){
                    item("Dark mode")onEvent {
                        println("Now dark mode")
                    } onEvent  {
                        println("Yes, dark mode")
                    }
                }

            }
        }
        content {
            borderLayout {
                north(panel()) {

                }
                center(button("RESET")) {
                    this.addActionListener({ e -> println("RESET") })
                }
            }
        }
    }
    frame.open()
}