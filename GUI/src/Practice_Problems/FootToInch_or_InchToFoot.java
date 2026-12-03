package Practice_Problems;
import javax.swing.*;
import java.awt.event.ActionListener;

public class FootToInch_or_InchToFoot {
    public static void main(String[] args) {
        JFrame jf=new JFrame();
        jf.setSize(400,400);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLayout(null);
        jf.setLocationRelativeTo(null);

        JLabel Foot=new JLabel("Foot");
        Foot.setBounds(150,30,50,50);

        JTextField For_Foot=new JTextField();
        For_Foot.setBounds(200,30,100,40);

        JButton convert1 =new JButton("Convert to Inch");
        convert1.setBounds(20,100,150,40);

        JButton convert2=new JButton("Convert to Foot");
        convert2.setBounds(200,100,150,40);

        JLabel inch=new JLabel("Inch");
        inch.setBounds(150,150,50,50);

        JTextField For_Inch=new JTextField();
        For_Inch.setBounds(200,150,100,40);

        ActionListener print=e->{
            try {
                if (e.getSource() == convert1) {
                    double foot = Double.parseDouble(For_Foot.getText());
                    For_Inch.setText(String.valueOf(foot * 12));
                }else if(e.getSource()==convert2){
                    double Inch=Double.parseDouble(For_Inch.getText());
                    For_Foot.setText(String.valueOf(Inch/12));
                }
            }catch (NumberFormatException ex){
                System.out.println(ex.getMessage());
            }
        };
        convert1.addActionListener(print);
        convert2.addActionListener(print);

        jf.add(Foot);
        jf.add(For_Foot);
        jf.add(convert1);
        jf.add(convert2);
        jf.add(inch);
        jf.add(For_Inch);

        jf.setVisible(true);
    }
}