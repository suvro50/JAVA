import java.util.Scanner;
public class Bear_and_Big_Brother{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(); // Limak's weight
        int b = sc.nextInt(); // Bob's weight
        int years = 0;
        while (a <= b) { // Limak must become strictly larger than Bob
            a *= 3; // Limak's weight triples each year
            b *= 2; // Bob's weight doubles each year
            years++; // Count the years
        }

        System.out.println(years);
    }
}