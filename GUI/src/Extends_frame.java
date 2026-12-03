import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class My_frame extends JFrame {
    My_frame(){
        super("Hi Buddy..");
        JLabel lb=new JLabel("HELLO PROGRAMMER..");
        lb.setSize(400,400);
        lb.setLocation(400,200);
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100,30,100,50);
        add(lb);
        setVisible(true);
    }
}
public class Extends_frame {
    public static void main(String[] args) {
        new My_frame();
    }
}