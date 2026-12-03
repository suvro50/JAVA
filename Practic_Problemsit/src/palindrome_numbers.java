import java.util.Scanner;
public class palindrome_numbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number:");
        int a=sc.nextInt();
        int num=a;


            int digit=a%10;
            int first=digit/num;

        System.out.println(digit);
        System.out.println(first);
    }
}
