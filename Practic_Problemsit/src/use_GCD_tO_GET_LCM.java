import java.util.Scanner;
public class use_GCD_tO_GET_LCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int x = Math.abs(a);
        int y = Math.abs(b);
        while (a % b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        System.out.println("Lcm: " + (x * y) / b);
    }
}