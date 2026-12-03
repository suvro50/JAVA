package Practice_Problems;

import javax.swing.*;

import java.awt.event.ActionListener;

public class Swap_value {
    public static void main(String[] args) {
        JFrame jf=new JFrame("Swapping App");
        jf.setSize(400,400);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLayout(null);

        JTextField one=new JTextField();
        one.setBounds(50,30,100,50);

        JTextField two=new JTextField();
        two.setBounds(200,30,100,50);

        JButton swap=new JButton("Swap");
        swap.setBounds(110,150,100,40);

        ActionListener print=e->{
            if(e.getSource()==swap){
                String temp=one.getText();
                one.setText(two.getText());
                two.setText(temp);
            }
        };
        swap.addActionListener(print);

        jf.add(one);
        jf.add(two);
        jf.add(swap);
        jf.setVisible(true);
    }
}
