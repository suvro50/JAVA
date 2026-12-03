import javax.swing.*;
import java.awt.*;

public class MoveProject extends JFrame {
    private int posY = 150;
    private final JPanel movePanel;

    public MoveProject() {
        setTitle("Movement Project");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        
        movePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(70, 130, 180));


                int centerX = (getWidth() - 40) / 2;
                g2d.fillOval(centerX, posY, 40, 40);
            }
        };
        movePanel.setBackground(new Color(240, 248, 255));
        add(movePanel, BorderLayout.CENTER);

        JPanel buttonPanel = getJPanel();

        JButton upButton = createStyledButton("Up", new Color(46, 139, 87));
        upButton.addActionListener(e -> {
            posY = Math.max(0, posY - 10);
            movePanel.repaint();
        });

        JButton downButton = createStyledButton("Down", new Color(220, 20, 60));
        downButton.addActionListener(e -> {
            posY = Math.min(movePanel.getHeight() - 50, posY + 10);
            movePanel.repaint();
        });


        JButton resetButton = createStyledButton("Reset", new Color(255, 140, 0));
        resetButton.addActionListener(e -> {
            posY = 150;
            movePanel.repaint();
        });

        buttonPanel.add(upButton);
        buttonPanel.add(downButton);
        buttonPanel.add(resetButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private static JPanel getJPanel() {
        JPanel buttonPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gradient = new GradientPaint(0, 0, new Color(135, 206, 250), getWidth(), 0, new Color(173, 216, 230));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 15));
        return buttonPanel;
    }

    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MoveProject frame = new MoveProject();
            frame.setVisible(true);
        });
    }
}