import java.util.*;
class Bmi {
    String name;
    private double height, weight;

    Bmi(String name, double height, double weight) {
        this.name = name;
        this.height = height;
        this.weight = weight;
    }
    public double get_height() {
        return this.height;
    }

    public void set_height(double height) {
        this.height = height;
    }

    public double get_weight() {
        return this.weight;
    }

    public void set_weight(double weight) {
        this.weight = weight;
    }

    public double new_height() {
        return height * 0.3048;
    }

    public double count_bmi() {
        double height = new_height();
        double bmi = weight / (height * height);
        if (bmi < 18.5) {
            System.out.println("Underweight");
        } else if (bmi >= 18.5 && bmi < 24.9) {
            System.out.println("Normal weight");
        } else if (bmi >= 25 && bmi < 29.9) {
            System.out.println("Overweight");
        } else {
            System.out.println("Obesity");
        }
        return bmi;
    }
}
public class Count_BMI {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name=sc.nextLine();

        System.out.print("Enter your height:");
        double height=sc.nextDouble();

        System.out.print("Enter your weight:");
        double weight=sc.nextDouble();

        Bmi b=new Bmi(name,height,weight);
        System.out.println("Name: "+b.name);
        System.out.println(b.name+" Your BMI is: "+b.count_bmi());
    }
}