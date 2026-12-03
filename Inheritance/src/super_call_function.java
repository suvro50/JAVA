class First{
    void display(){
        System.out.println("1st class...");
    }
}
class Secend extends First{
    void display(){
        super.display();
        System.out.println("2nd class...");
    }
}
public class super_call_function {
    public static void main(String[] args) {
        Secend s=new Secend();
        s.display();
    }
}