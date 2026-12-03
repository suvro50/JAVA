import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class CounterApp {
    private int first = 0, second = 0, third = 0;
    private final JLabel firstLabel;
    private final JLabel secondLabel;
    private final JLabel thirdLabel;

    public CounterApp() {
        JFrame fr = new JFrame("CountCycle");
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fr.setSize(400, 250);
        fr.setLocationRelativeTo(null);
        fr.setLayout(new BorderLayout());

        JPanel displayPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        displayPanel.setBackground(Color.LIGHT_GRAY);

        firstLabel = createDisplayLabel("0");
        secondLabel = createDisplayLabel("0");
        thirdLabel = createDisplayLabel("0");

        displayPanel.add(firstLabel);
        displayPanel.add(secondLabel);
        displayPanel.add(thirdLabel);
        fr.add(displayPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.setBackground(Color.LIGHT_GRAY);

        JButton upButton = createButton("UP", Color.GREEN);
        JButton downButton = createButton("DOWN", Color.PINK);
        JButton resetButton = createButton("RESET", Color.CYAN);

        buttonPanel.add(upButton);
        buttonPanel.add(downButton);
        buttonPanel.add(resetButton);
        fr.add(buttonPanel, BorderLayout.SOUTH);

        upButton.addActionListener(e -> increment());
        downButton.addActionListener(e -> decrement());
        resetButton.addActionListener(e -> reset());

        fr.setVisible(true);
    }

    private JLabel createDisplayLabel(String text) {
        JLabel lb = new JLabel(text, SwingConstants.CENTER);
        lb.setFont(new Font("Arial", Font.BOLD, 40));
        lb.setOpaque(true);
        lb.setBackground(Color.WHITE);
        lb.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        return lb;
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(color);
        button.setPreferredSize(new Dimension(100, 30));
        return button;
    }

    private void increment() {
        third++;
        if (third > 9) {
            third = 0;
            second++;
        }
        if (second > 9) {
            second = 0;
            first++;
        }
        if (first > 9) {
            first = 0;
        }
        updateLabels();
    }

    private void decrement() {
        if (first == 0 && second == 0 && third == 0) {
            first = 9;
            second = 9;
            third = 9;
        } else {
            if (third == 0) {
                if (second > 0) {
                    third = 9;
                    second--;
                } else {
                    third = 9;
                    second = 9;
                    first--;
                }
            } else {
                third--;
            }
        }
        updateLabels();
    }

    private void reset() {
        first = second = third = 0;
        updateLabels();
    }

    private void updateLabels() {
        firstLabel.setText(String.valueOf(first));
        secondLabel.setText(String.valueOf(second));
        thirdLabel.setText(String.valueOf(third));
    }

    public static void main(String[] args) {
        new CounterApp();
    }
}