 class ElectronicDevice {
    String brand;
    double price;
    public ElectronicDevice(String brand, double price) {
    this.brand = brand;
    this.price = price;
    }
    public void displayInfo() {
    System.out.println("Brand: " + brand);
    System.out.println("Price: $" + price); }
}
class Smartphone extends ElectronicDevice{
    String model;
    String Opratingsystem;
    private String IMET;
    Smartphone(String brand,double price,String model,String opratingsystem,String IMET){
        super(brand,price);
        this.model=model;
        this.Opratingsystem=opratingsystem;
        this.IMET=IMET;
    }
    double r(){
        return -0.1;
    }
}


public class Problem3{
    public static void main(String[] args) {
        Smartphone s=new Smartphone("iphone",2000,"iphone-12","ios","78675");


    }
}