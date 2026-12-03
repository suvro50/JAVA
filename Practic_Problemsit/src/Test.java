class Book {
    private String title;
    private String author;
    private double price;

    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String get_title() {
        return this.title;
    }
    public void set_title(String title) {
        this.title = title;
    }
    public String get_author(){
        return this.author;
    }
    public void set_author(String author){
        this.author=author;
    }
    public double get_price(){
        return this.price;
    }
    public void set_price(double price){
        this.price=price;
    }
    public void applyDiscount(double discount){
        price-=discount;
        System.out.println("After discount: "+discount);
    }
    public void Bookdetiels(){
        System.out.println("Book name: "+title);
        System.out.println("Writer name: "+author);
        System.out.println("Book price: "+price);
    }
}

public class Test {
    public static void main(String[] args) {
        Book b=new Book("OPAKKA","Suvro",500);
        b.Bookdetiels();
        b.applyDiscount(200);
        b.Bookdetiels();
    }
}
