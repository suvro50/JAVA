import java.util.Scanner;
public class prime_number_Pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        int[][] pattern = new int[n][];
        for (int i = 0; i < n; i++) {
            pattern[i] = new int[i + 1];
        }
        int num = 2;

        for (int col = 0; col < n; col++) {
            for (int row = col; row < n; row++) {

                while (true) {
                    boolean prime = num >= 2;
                    for (int i = 2; i * i <= num; i++) {
                        if (num % i == 0) {
                            prime = false;
                            break;
                        }
                    }
                    if (prime) break;
                    num++;
                }
                pattern[row][col] = num;
                num++;
            }
        }
        for (int i = 0; i < n; i++) {
            for (int val : pattern[i]) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}