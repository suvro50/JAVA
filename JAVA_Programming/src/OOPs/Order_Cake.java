package OOPs;
import java.util.*;
class Cake{
    protected String name;
    protected double rate=200;
    int id;
    Cake(String name){
        this.name=name;
    }
    public double clacprice(){
        System.out.println("Print the calculated price.");
        return 0;
    }
    public void printDetails(){
        System.out.println("Print the detail..");
    }
}
class OrderCake extends Cake{
    double weight;
    OrderCake(String name,double weight){
        super(name);
        this.weight=weight;
    }
    @Override
    public double clacprice(){
        return rate*weight;
    }
    @Override
    public void printDetails() {
        System.out.println("Name: "+name);
        System.out.println("Rate: "+rate);
        System.out.println("Weight: "+weight);
        System.out.println("Total price: "+clacprice());
    }
}
class RadymadeCake extends Cake{
    int quantity;
    RadymadeCake(String name,int quantity){
        super(name);
        this.quantity=quantity;
    }

    @Override
    public double clacprice() {
      return rate*quantity;
    }

    @Override
    public void printDetails() {
        System.out.println("Name: "+name);
        System.out.println("Rate: "+rate);
        System.out.println("Quantity: "+quantity);
        System.out.println("Total price: "+clacprice());
    }
}
public class Order_Cake {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Cake rate per kg: 200");
        System.out.print("Enter how many Customers want to order cake: ");
        int n = sc.nextInt();
        sc.nextLine();  // declear newline
        Cake[] cake = new Cake[n];
        for (int i = 0; i < cake.length; i++) {
            System.out.println("Enter detels for customer no-" + (i + 1));
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter weigth in kg: ");
            double rate = sc.nextDouble();
            cake[i] = new OrderCake(name, rate);
            sc.nextLine();   //Consume newline
        }
        for (Cake c : cake) {
            c.printDetails();
            System.out.println();
        }
    }
}