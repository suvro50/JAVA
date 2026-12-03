package OOPs;
class Book{
    String title;
    String writer;
    String genre;
    double price;
    Book(String title,String writer,String genre,double price){
        this.title=title;
        this.writer=writer;
        this.genre=genre;
        this.price=price;
    }
    void info(){
        System.out.println("Book Title: "+title);
        System.out.println("Book Writer: "+writer);
        System.out.println("Book Genre: "+genre);
        System.out.println("Book Price: "+price);
    }
}
public class Book_info {
    public static void main(String[] args) {
        Book b1=new Book("Opekkha", "Humayun Ahmed", "3rd",320);
        Book b2=new Book("Ajgubi", "SaKa Chowdhury","4rt",460);
                b1.info();
                b2.info();
    }
}
