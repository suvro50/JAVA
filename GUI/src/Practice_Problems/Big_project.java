package Practice_Problems;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class Big_project {
    public static void main(String[] args) {
        JFrame jf=new JFrame();
        jf.setSize(800,300);
        jf.setLayout(new FlowLayout(FlowLayout.CENTER,10,10));
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JLabel num1=new JLabel("Num-1");
        JTextField num_1=new JTextField(10);
        JLabel num2=new JLabel("Num-2");
        JTextField num_2=new JTextField(10);
        JLabel num3=new JLabel("Num-3");
        JTextField num_3=new JTextField(10);
        JLabel num4=new JLabel("Found");
        JTextField num_4=new JTextField(10);

        jf.add(num1);
        jf.add(num_1);
        jf.add(num2);
        jf.add(num_2);
        jf.add(num3);
        jf.add(num_3);
        jf.add(num4);
        jf.add(num_4);


        JButton max=new JButton("Maximum");
        JButton min=new JButton("Minimum");
        JButton ave=new JButton("Avarage");
        JButton clear=new JButton("Clear");


        jf.add(max);
        jf.add(min);
        jf.add(ave);
        jf.add(clear);

        ActionListener print =e->{
            if (e.getSource() == max) {
                try {
                    double n1 = Double.parseDouble(num_1.getText());
                    double n2 = Double.parseDouble(num_2.getText());
                    double n3 = Double.parseDouble(num_3.getText());
                    num_4.setText(String.valueOf(Math.max(n1, Math.max(n2, n3))));
                } catch (NumberFormatException ex) {
                    num_4.setText("Invalid");
                    }
            }
            if(e.getSource()==min) {
                try {
                    double n1 = Double.parseDouble(num_1.getText());
                    double n2 = Double.parseDouble(num_2.getText());
                    double n3 = Double.parseDouble(num_3.getText());
                    num_4.setText(String.valueOf(Math.min(n1, Math.min(n2, n3))));
                } catch (NumberFormatException ex) {
                    num_4.setText("Invald number");
                }
            }
            if(e.getSource()==clear){
                num_1.setText("");
                num_2.setText("");
                num_3.setText("");
                num_4.setText("");

            }
        };
        max.addActionListener(print);
        min.addActionListener(print);
        clear.addActionListener(print);

        jf.setVisible(true);
    }
}
