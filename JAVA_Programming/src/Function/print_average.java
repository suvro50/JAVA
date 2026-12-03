package Function;
import java.util.*;

public class print_average {
    public static float ave(float a,float b,float c){
        return (a+b+c)/3;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 1st number:");
        float a=sc.nextFloat();
        System.out.print("Enter 2nd number:");
        float b=sc.nextFloat();
        System.out.print("Enter 3rd number:");
        float c=sc.nextFloat();
        System.out.println("Average of "+a+" "+b+" "+c+" is: "+ave(a,b,c));
       }
    }