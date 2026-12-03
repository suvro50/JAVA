package Practice_Problems;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Game_start_Counter {
    static int count=4;
    public static void main(String[] args){
        JFrame jf=new JFrame();
        jf.setSize(300,250);
        jf.setLayout(new FlowLayout());
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label=new JLabel();
        JButton button=new JButton("Click");

        ActionListener print = e -> {
            if (e.getSource() == button) {
                count--;  // Decrement count on each button press
            }

            label.setText(String.valueOf(count));

            if (count == 0) {
                label.setText("Run..!");
            }
        };
        button.addActionListener(print);




        jf.add(label);
        jf.add(button);
        jf.setVisible(true);
    }
}
