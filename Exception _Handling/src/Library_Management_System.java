class BookNotAvailableException extends Exception{
    public BookNotAvailableException(String messege){
        super(messege);
    }
}
class InvalidMemberException extends Exception{
    public InvalidMemberException(){
        super("[This member id is not register in library]!");
    }
}


class Book{
    private String title;
    private String author;
    private String isbn;
    private boolean isAvailable;
    public Book(String title,String author,String isbn){
        this.title=title;
        this.author=author;
        this.isbn=isbn;
        this.isAvailable=true;   //Default Book is Available
    }

    public String getTitle(){
        return title;
    }
    public boolean isAvailable(){
        return isAvailable;
    }

    public void Borrow_Book() throws BookNotAvailableException{
        if(!isAvailable){
            throw new BookNotAvailableException("[This book is currently not available]!");
        }else isAvailable=false;
    }
    public void return_book(){
        isAvailable=true;
    }
}

class Member{
    private String name;
    private int member_id;
    public Member(String name,int member_id){
        this.name=name;
        this.member_id=member_id;
    }
    public String get_Name(){
        return name;
    }
    public int get_Member_id(){
        return member_id;
    }
}

class Library {
    private Book[] books;
    private Member[] members;
    private int bookcount;
    private int membercount;

    public Library(int bookCapacity, int memberCapacity) {
        books = new Book[bookCapacity];
        members = new Member[memberCapacity];
        bookcount = 0;
        membercount = 0;
    }

    public void addBook(Book book) {
        if (bookcount < books.length) {
            books[bookcount++] = book;
        } else {
            System.out.println("Library is at full capacity. Cannot add more books.");
        }
    }

    public void registerMember(Member member) {
        if (membercount < members.length) {
            members[membercount++] = member;
        } else {
            System.out.println("Member limit reached. Cannot register more members.");
        }
    }

    private Member findMemberById(int memberId) {
        for (int i = 0; i < membercount; i++) {
            if (members[i].get_Member_id() == memberId) {
                return members[i];
            }
        }
        return null;
    }
    public void returnBook(String bookTitle) {
        for (int i = 0; i < bookcount; i++) {
            if (books[i].getTitle().equalsIgnoreCase(bookTitle)) {
                books[i].return_book();
                System.out.println("Book '" + bookTitle + "' returned successfully.");
                return;
            }
        }
        System.out.println("Book '" + bookTitle + "' not found in the library.");
    }

    public void Borrowbook(int memberid, String booktitle) throws BookNotAvailableException, InvalidMemberException {
        Member member = findMemberById(memberid);
        if (member == null) {
            throw new InvalidMemberException();
        }
        for (int i = 0; i < bookcount; i++) {
            if (books[i].getTitle().equalsIgnoreCase(booktitle)) {
                books[i].Borrow_Book();
                System.out.println("Book '" + booktitle + "' borrowed successfully by " + member.get_Name());
                return;
            }
        }
    }

}

public class Library_Management_System {
    public static void main(String[] args) {
        Library library = new Library(10, 5); // Library capacity set to 10 books and 5 members

        // Adding books to the library
        library.addBook(new Book("The Alchemist", "Paulo Coelho", "123456"));
        library.addBook(new Book("1984", "George Orwell", "654321"));

        // Registering members
        library.registerMember(new Member("Alice", 1));
        library.registerMember(new Member("Bob", 2));

        try {
            // Borrowing books
            library.Borrowbook(1, "The Alchemist");
            library.Borrowbook(2, "1984");

            // Trying to borrow an unavailable book
            library.Borrowbook(1, "1984");

        } catch (InvalidMemberException | BookNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Returning books
        library.returnBook("The Alchemist");
        library.returnBook("1984");
    }
}