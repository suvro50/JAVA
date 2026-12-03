import java.util.Scanner;
public class LeapYEAR_OR_NOT {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if((n%4==0 && n%100!=0) || n%400==0){
            System.out.println("Leap year");
        }else System.out.println("Not Leap year..");
    }
}
