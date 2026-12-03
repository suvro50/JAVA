import javax.swing.*;
import java.awt.*;

public class Create_JLabel_Image {
        public static void main(String[] args) {
                JFrame frame = new JFrame();
                frame.setTitle("Hi Suvro..");
                frame.setSize(500, 520);
                frame.setLocation(400, 200);
                frame.setResizable(false);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.getContentPane().setBackground(new Color(169, 183, 198));
                frame.setVisible(true);

                JLabel label = new JLabel();

                // Load the image
                ImageIcon image = new ImageIcon("pic.png");

                // Set label properties
                label.setIcon(image);
                label.setText("Hello Programmer");
                label.setHorizontalTextPosition(JLabel.CENTER);
                label.setVerticalTextPosition(JLabel.TOP);
                label.setForeground(Color.BLUE);

                // Add label to frame
                frame.add(label);
                frame.setVisible(true);
        }
}
