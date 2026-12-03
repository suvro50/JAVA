class Member{
    private int memberId;
    private String name;
    private String borrowedBooks;
    static{
        System.out.println("keep track of the total number of members created.");
    }
    static void getTotalMembers(){
        System.out.println("keep track of the total number of members created.");
    }
    Member(int memberId,String name,String borrowedBooks){
        this.memberId=memberId;
        this.name=name;
        this.borrowedBooks=borrowedBooks;
    }
    boolean c;
    String hi(boolean c){
        return "suvro";
    }
    String borrowedbook(String borrowedBooks){
        this.borrowedBooks=borrowedBooks;
        return borrowedBooks;
    }
    int get_id(){
        return this.memberId;
    }
    int set_id(int memberId){
        if(memberId%2==0) {
            this.memberId = memberId;
        }else{
            System.out.println("Input must be positive..");
        }
        return memberId;
    }
}
class Student extends Member{
    Student(int memberId, String name, String borrowedBooks) {
        super(memberId, name, borrowedBooks);

    }
}
class Teacher extends Member{
    Teacher(int memberId, String name, String borrowedBooks) {
        super(memberId, name, borrowedBooks);
    }
}
public class LibraryRules{
    public static void main(String[] args) {
        Member m=new Member(5,"adi","real");
        System.out.println( m.hi(true));
    }
}