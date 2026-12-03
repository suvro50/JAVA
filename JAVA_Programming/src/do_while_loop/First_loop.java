package do_while_loop;
import java.util.*;
public class First_loop {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter you number: ");
        int n=sc.nextInt();
        int i=1;
        do{
            System.out.println("hi "+i);
            i++;
        }while(i<n);
    }
}
// do_while loop print only one time false condition.
