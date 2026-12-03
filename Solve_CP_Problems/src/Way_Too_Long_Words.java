import java.util.Scanner;
import java.util.ArrayList;

public class Way_Too_Long_Words {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        sc.nextLine();
        ArrayList<String> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();

            if (line.length() > 10) {
                result.add(line.charAt(0) + "" + (line.length() - 2) + line.charAt(line.length() - 1));
            } else {
               result.add(line);
            }
        }
        for(int i = 0; i < result.size(); i++){
            System.out.println(result.get(i));
        }
    }
}