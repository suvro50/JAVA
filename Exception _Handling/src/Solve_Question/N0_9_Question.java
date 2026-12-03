package Solve_Question;
class BookNotAvailableException extends Exception{
    public BookNotAvailableException(){
        super("[ This book is not available !]");
    }
}


abstract class Book{
    String title;
    String author;
    Book(String title, String author){
        this.title = title;
        this.author=author;
    }
    abstract double calculateFine(int daysLate);
}
interface Lendable{
    void lendBook() throws BookNotAvailableException;
}
class FictionBook extends Book implements Lendable{
    boolean inStock;
    private static final double Fine_per_day=5;
    public FictionBook(String title,String author,boolean inStock){
        super(title,author);
        this.inStock = inStock;
    }
    double calculateFine(int daysLate){
        return Fine_per_day*daysLate;
    }
    public void lendBook() throws  BookNotAvailableException{
        if(!inStock){
            throw new BookNotAvailableException();
        }else{
            System.out.println("Lending Book");
        }
    }
}
public class N0_9_Question {
    public static void main(String[] args) {
        FictionBook fb=new FictionBook("FictionBook","Suvro",true);
        FictionBook fc=new FictionBook("Opakha","Adi",false);
        try{
            System.out.println(fb.calculateFine(3));
            System.out.println(fc.calculateFine(2));
            fb.lendBook();
            fc.lendBook();
        }catch (BookNotAvailableException e){
            System.out.println(e.getMessage());
        }
    }
}
