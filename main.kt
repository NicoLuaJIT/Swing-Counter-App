import javax.swing.*
import java.awt.*

fun main() {
    var counter = 0
    SwingUtilities.invokeLater {
        val label = JLabel("Counter: $counter")
        val additionButton = JButton("+").apply {
            addActionListener {
                counter++
                label.text = "Counter: $counter"
            }
        }
        val subtractionButton = JButton("-").apply {
            addActionListener {
                counter--
                label.text = "Counter: $counter"
            }
        }

        val multiplicationButton = JButton("*").apply {
            addActionListener {
                counter = counter * 2
                label.text = "Counter: $counter"
            }
        }

        val divisionButton = JButton("/").apply {
            addActionListener {
                counter = counter / 2
                label.text = "Counter: $counter"
            }
        }

        val resetButton = JButton("reset").apply {
            addActionListener {
                counter = 0
                label.text = "Counter: $counter"
            }
        }

        val panel = JPanel().apply {
            layout = FlowLayout()
            add(additionButton)
            add(subtractionButton)
            add(multiplicationButton)
            add(divisionButton)
            add(resetButton)
            add(label)
        }

        val frame = JFrame("Kotlin Counter App").apply {
            defaultCloseOperation = JFrame.EXIT_ON_CLOSE
            contentPane.add(panel)
            size = Dimension(400, 100)
            setLocationRelativeTo(null)
            isVisible = true
        }
    }
}