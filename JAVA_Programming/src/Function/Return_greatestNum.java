package Function;
import java.util.*;

public class Return_greatestNum {
    public static void great(int a,int b){
        if(a>b){
            System.out.println(a+" is greatest...");
        }else System.out.println(b+" is greatest");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 1st number:");
        int a=sc.nextInt();
        System.out.print("Enter 2nd number:");
        int b=sc.nextInt();
        great(a,b);

    }
}