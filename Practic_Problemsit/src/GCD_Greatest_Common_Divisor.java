import java.util.Scanner;
public class GCD_Greatest_Common_Divisor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 1st number:");
        int a=sc.nextInt();
        System.out.print("Enter 2nd number:");
        int b=sc.nextInt();
       while (a%b!=0){
           int temp=a%b;
          a=b;
          b=temp;
       }
        System.out.println("GCD: "+b);
    }
}
