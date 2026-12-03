import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
class User{
    private String username;
   private String pass;
    public User(String username,String pass){
        this.username=username;
        this.pass=pass;
    }
    public String get_Username(){
        return this.username;
    }
    public String get_Pass(){
        return this.pass;
    }
}
 class GUI implements ActionListener{
     User Suvro;
     JFrame jf=new JFrame();
     JLabel username,password,messege;
     JTextField userinput,passinput;
     JButton login,forget_pass;
     public GUI() {
         Suvro = new User("suvro123", "123");
         JFrame jf=new JFrame("Hi suvro");
         jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         jf.setSize(400, 400);
         jf.setLocationRelativeTo(null);  //set Frame location to middle on the screen
         jf.setLayout(null);
         JLabel l=new JLabel();

         //Initialize components
         username=new JLabel("username: ");
         userinput=new JTextField();

         password=new JLabel("password: ");
         passinput=new JTextField();

         login=new JButton("login");
         forget_pass=new JButton("forget password ?");
         messege=new JLabel("");

            //Set position
         l.setText("Enter your info.");
         l.setBounds(150,10,100,20);
         username.setBounds(100, 50, 100, 30);
         userinput.setBounds(200, 50, 100, 30);

         password.setBounds(100, 100, 100, 30);
         passinput.setBounds(200, 100, 100, 30);

         login.setBounds(150, 200, 100, 35);
         forget_pass.setBounds(125,250,150,30);

         messege.setBounds(145,300,200,40);

         jf.add(l);
         jf.add(username);
         jf.add(userinput);
         jf.add(password);
         jf.add(passinput);
         jf.add(login);
         jf.add(forget_pass);
         jf.add(messege);
         login.addActionListener(this);
         forget_pass.addActionListener(this);
         //Make frame visiable
         jf.setVisible(true);
     }
     public void actionPerformed(ActionEvent e) {
         if (e.getSource()==login) {
             if (userinput.getText().equals(Suvro.get_Username()) && passinput.getText().equals(Suvro.get_Pass())) {
                 messege.setText("Login Successful!");
             }else {
                 messege.setText("try again");
             }
         }
         else if(e.getSource()==forget_pass) {
             messege.setText("Contect in your office..!");
         }
     }
 }
public class Create_full_userInterface{
    public static void main(String[] args) {
        new GUI();
    }
}