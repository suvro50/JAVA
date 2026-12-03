package Basic;
import java.util.*;
public class input_output{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a string:");
        char Input=sc.next().charAt(0);

        System.out.println("String is:"+Input);
    }
}