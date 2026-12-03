package OOPs;

class Product{
    private final String product_name;
   private double price;
   private final String category;
    Product(String product_name,double price,String category){
        this.product_name=product_name;
        this.price=price;
        this.category=category;
    }
    void applyDiscount(double discount){
        price-=price*(discount /100);
    }
    void displayProductDetails(){
        System.out.println("Product_name: "+product_name);
        System.out.println("Price: "+price);
        System.out.println("Category: "+category);
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
}
class Electronics extends Product{
    private final String warrantyPeriod;
    Electronics(String product_name,double price,String warrantyPeriod){
        super(product_name,price,"Electronics");
        this.warrantyPeriod=warrantyPeriod;
    }
    @Override
    void displayProductDetails() {
        super.displayProductDetails();
        System.out.println("Warrantyperiod :"+warrantyPeriod);
    }
}
class Cloting extends Product{
    private final String size;
    Cloting(String product_name,double price,String  size){
        super(product_name,price,"Clots");
        this.size=size;
    }

    @Override
    void displayProductDetails() {
        super.displayProductDetails();
        System.out.println("Size: "+size);
    }
}
class Cart{
    Product[] P;
    private int count;
    Cart(int count) {
        P = new Product[count];
        count = 0;
    }
    public void Add_Product(Product ps){
        if (count < P.length) {
            P[count++]=ps;
        }
    }
    public double calculator(){
        double total=0;
        for(int i=0;i<count;i++){
            total+=P[i].getPrice();
        }
        return total;
    }
    public void applyCartDiscount(double discount){
        for(int i=0;i<count;i++){
            P[i].applyDiscount(discount);
        }
    }
    public void Display_Cart(){
        for(int i=0;i<count;i++){
            P[i].displayProductDetails();
            System.out.println("-----------------------");
        }
    }
}
public class Online_Shopping_System {
    public static void main(String[] args) {
        Product p1=new Electronics("Smartphone",5000,"2 years");
        Product p2=new Cloting("T-shirt",500,"XL");
        Cart c=new Cart(100);
        c.Add_Product(p1);
        c.Add_Product(p2);
        System.out.println("Cart before discount: ");
        c.Display_Cart();
        System.out.println("Total price: "+c.calculator());
        System.out.println(); //for new line
        c.applyCartDiscount(10);
        System.out.println("After 10 discount: ");
        c.Display_Cart();
        System.out.println("Total discount price: "+c.calculator());
    }
}
