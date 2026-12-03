package Practice_Problems;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;


public class Spring_2022 {
    public static void main(String[] args) {
      JFrame jf=new JFrame("My App");
      jf.setSize(300,300);
      jf.setLocation(450,200);
      jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      jf.setLayout(new GridLayout(2, 2));  //set row and column 2*2

        JButton one=new JButton("1");
        JButton two=new JButton("2");
        JButton three=new JButton("3");
        JButton four=new JButton("4");

        jf.add(one);
        jf.add(two);
        jf.add(three);
        jf.add(four);
        ActionListener print =e->{
            if(e.getSource()==one){
                System.out.println("Image 1");
            }else if(e.getSource()==four){
                System.out.println("Image 2");
            }
        };
        one.addActionListener(print);
        four.addActionListener(print);

      jf.setVisible(true);
    }

}