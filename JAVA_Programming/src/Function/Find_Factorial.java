package Function;
import java.util.*;
public class Find_Factorial {
    public static void factorial(int a){
        if(a<0){
            System.out.println("Invalid input..!");
            return;
        }
        int fac=1;
        for(int i=1;i<=a;i++){
            fac*=i;
        }
        System.out.println("Factorial of "+a+" is: "+fac);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int a=sc.nextInt();
        factorial(a);
    }
}
