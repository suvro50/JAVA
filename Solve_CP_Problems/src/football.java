import java.util.Scanner;

public class football {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        int count = 1;

        for (int i = 1; i < input.length(); i++) {
            if (input.charAt(i) == input.charAt(i -1)) {
                count++;
                if (count >= 7) {
                    System.out.println("YES");
                   return;
                }
            } else {
                count = 1;
            }
        }
        System.out.println("NO");
    }
}
