import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class Main {
    private static int counter = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Java Counter App");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 100);
            frame.setLocationRelativeTo(null);

            JPanel panel = new JPanel(new FlowLayout());
            JLabel label = new JLabel("Counter: " + counter);

            JButton additionButton = new JButton("+");
            additionButton.addActionListener(e -> {
                counter++;
                label.setText("Counter: " + counter);
            });

            JButton subtractionButton = new JButton("-");
            subtractionButton.addActionListener(e -> {
                counter--;
                label.setText("Counter: " + counter);
            });

            JButton multiplicationButton = new JButton("*");
            multiplicationButton.addActionListener(e -> {
                counter = counter * 2;
                label.setText("Counter: " + counter);
            });

            JButton divisionButton = new JButton("/");
            divisionButton.addActionListener(e -> {
                counter = counter / 2;
                label.setText("Counter: " + counter);
            });

            JButton resetButton = new JButton("reset");
            resetButton.addActionListener(e -> {
                counter = 0;
                label.setText("Counter: " + counter);
            });

            panel.add(additionButton);
            panel.add(subtractionButton);
            panel.add(multiplicationButton);
            panel.add(divisionButton);
            panel.add(resetButton);
            panel.add(label);

            frame.add(panel);
            frame.setVisible(true);
        });
    }
}
