package Basic;
import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        System.out.print("Enter the temperature in Celsius: ");
        float celsius = myScanner.nextFloat();

        float fahrenheit = ((9*celsius)/5) + 32;
        System.out.println(celsius + " C -> " + fahrenheit + " F");
    }
}