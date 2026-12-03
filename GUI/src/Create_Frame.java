import javax.swing.JFrame;
import javax.swing.ImageIcon;
import java.awt.Color;
public class Create_Frame {
    public static void main(String[] args) {
        JFrame frame = new JFrame();  // Create a Frame
        frame.setTitle("Hello Suvrojit..");  //set Title of a frame
        //frame.setUndecorated(true);   // Remove title ber
        frame.setSize(400, 450); //set the x-dimension , y-dimension
        frame.setLocation(400, 200);  //set frame Location
        frame.setResizable(true);  // we can't change frame size
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //Exit out of Applicaton
        ImageIcon image = new ImageIcon("su.png");  // create image icon
        frame.setIconImage(image.getImage());   // Change icon of a frame
        frame.getContentPane().setBackground(new Color(169, 183, 198)); //Set RGD on Background
        frame.setVisible(true);  // Make frame visible
    }  // frame.getContentPane().setBackground(Color.DARK_GRAY);   // set Background color
}