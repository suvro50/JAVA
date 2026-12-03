import java.util.Scanner;

public class A_Bit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine(); // Consume the remaining newline

        int x = 0;

        for (int i = 0; i < n; i++) {
            String statement = sc.nextLine();

            // Check if the statement contains "++"
            if (statement.contains("++")) {
                x++;
            }
            // Check if the statement contains "--"
            else if (statement.contains("--")) {
                x--;
            }
        }

        System.out.println(x);

    }
}
