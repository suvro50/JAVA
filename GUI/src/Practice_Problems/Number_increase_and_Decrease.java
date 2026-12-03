package Practice_Problems;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Number_increase_and_Decrease {
    public static void main(String[] args) {
        JFrame jf=new JFrame("HI DUD");
        jf.setSize(500,500);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLayout(null);

        JLabel number_input=new JLabel("Enter number: ");
        number_input.setBounds(20,20,100,50);

        JTextField input=new JTextField();
        input.setBounds(150,20,100,40);

        JTextField output=new JTextField();
        output.setBounds(150,100,100,40);

        JButton plus=new JButton("+");
        plus.setBounds(100,200,50,50);

        JButton Minus=new JButton("-");
        Minus.setBounds(200,200,50,50);

        ActionListener print=e ->{
            //importent line
            String baseValue = output.getText().isEmpty() ? input.getText() : output.getText();
            double value=Double.parseDouble(baseValue);
            if(e.getSource()==plus){
                value += 1;
            }else if(e.getSource()==Minus){
                value-=1;
            }
            output.setText(String.valueOf(value));
        };
        plus.addActionListener(print);
        Minus.addActionListener(print);

        jf.add(number_input);
        jf.add(input);
        jf.add(output);
        jf.add(plus);
        jf.add(Minus);

        jf.setVisible(true);
    }
}
