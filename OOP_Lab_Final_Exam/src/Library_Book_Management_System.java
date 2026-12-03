import java.time.format.SignStyle;
import java.util.*;
import java.io.*;

class NegativePriceException extends Exception{
    public NegativePriceException(){
        super("[NegativePriceException..!]");
    }
}
abstract class Book{
    String author;
    String title;
    int bookId;
    double price;
    public Book(String author,String title, int bookId,double price) throws NegativePriceException{
        if(price<0){
            throw new NegativePriceException();
        }
        this.author=author;
        this.title=title;
        this.bookId=bookId;
        this.price=price;
    }
    int get_id(){
        return bookId;
    }
    abstract void applyDiscount();
}
class FictionBook extends Book{
    String type="FictionBook";
    public FictionBook(String author,String title, int bookId,double price) throws NegativePriceException{
        super(author, title, bookId, price);
    }
    public void applyDiscount(){
        System.out.println(price*=0.15);
    }
    public String toString(){
        return "Author: "+author+" Title: "+title+" Book_id: "+bookId+" Price: "+price+" "+type;
    }
}

class NonFictionBook extends Book {
    String type="NonFictionBook";
    public NonFictionBook(String author,String title, int bookId,double price) throws NegativePriceException {
        super(author, title, bookId, price);
    }
    public void applyDiscount(){
        System.out.println(price*=0.05);
    }
    public String toString(){
        return "Author: "+author+" Title: "+title+" Book_id: "+bookId+" Price: "+price+" "+type;
    }
}

public class Library_Book_Management_System {
    static ArrayList<Book> book=new ArrayList<>();
   static File file=new File("src/input.txt");

    static Comparator<Book> sorting=new Comparator<>() {
        public int compare(Book i, Book j) {
            if(i.price>j.price){
                return 1;
            }else return -1;
        }
    };
    public static void Add_book(Scanner sc) throws NegativePriceException{
        sc.nextLine();
        System.out.print("Enter author:");
        String author = sc.nextLine();

        System.out.print("Enter title:");
        String title = sc.nextLine();

        System.out.print("Enter BookID:");
        int id = sc.nextInt();
        System.out.print("Enter Price:");
        double price = sc.nextDouble();

        if (price < 0) {
            throw new NegativePriceException();
        }
        System.out.println("Enter Book Type, 1.FictionBook,2.NonFictionBook");
        int type = sc.nextInt();

        try {
            Book bk = switch (type) {
                case 1 -> {
                    yield new FictionBook(author, title, id, price);
                }
                case 2 -> {
                    yield new NonFictionBook(author, title, id, price);
                }
                default -> throw new IllegalArgumentException("Please enter a valid number for book type..!");
            };
            book.add(bk);
            System.out.println("New Book add successful..");
        }catch (NegativePriceException e){
            System.out.println(e.getMessage());
        }
        }

    public static void Display_Book(){
        if(book.isEmpty()){
            System.out.println("No book Avalable");
        }else {
            for (Book b : book) {
                System.out.println(b);
            }
        }
    }
    public static void search_Book(Scanner sc){
        System.out.print("Enter you ID: ");
        int id=sc.nextInt();
        if(book.isEmpty()){
            System.out.println("No book Avalable");
        }else{
            for(Book e:book){
                if(e.get_id()==id){
                    System.out.println(e);
                }
            }
        }
    }

    public static void sort_book_price(){
        book.sort(sorting);
        for(Book b:book){
            System.out.println(b);
        }
    }

    public static void save_file(){
        try{
            FileWriter writer=new FileWriter(file);
            BufferedWriter bfr=new BufferedWriter(writer);
            for(Book b:book){
                bfr.write(String.valueOf(b));
                bfr.newLine();
            }
            bfr.close();

        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
    public static void lode_data(){
        try{
            BufferedReader bfr=new BufferedReader(new FileReader(file));
            String line;
            while((line=bfr.readLine())!=null){
                String[] data=line.split(",");
                String author=data[0];
                String title=data[1];
                int book_id=Integer.parseInt(data[2]);
                double price=Double.parseDouble(data[3]);
                int type=Integer.parseInt(data[4]);
                try {
                    if(type==1) {
                        book.add(new FictionBook(author, title, book_id, price));
                    }else if(type==2){
                        book.add(new NonFictionBook(author,title,book_id,price));
                    }
                }catch (NegativePriceException e){
                    System.out.println(e.getMessage());
                }
            }
            System.out.println("Data load successful");
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int choice;
        do{
            System.out.println("1.Add Book");
            System.out.println("2.Display Books");
            System.out.println("3.Search Book by ID");
            System.out.println("4.Sort Books by Price");
            System.out.println("5.Save Books in file");
            System.out.println("6.Lode data from file");
            System.out.println("7.Exit");
            choice=sc.nextInt();
            try {
                switch (choice) {
                    case 1->Add_book(sc);
                    case 2->Display_Book();
                    case 3->search_Book(sc);
                    case 4->sort_book_price();
                    case 5->save_file();
                    case 6->lode_data();
                    case 7->System.out.println("Exiting...");
                    default->System.out.println("Wrong number input..");
                }
            }catch (NegativePriceException |IllegalArgumentException e){
                System.out.println(e.getMessage());
            }

        }while(choice!=7);
    }
}
