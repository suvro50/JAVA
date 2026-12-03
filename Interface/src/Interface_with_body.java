interface hello{
    void real();
    static void by(){
        System.out.println("hello buddy");
    }
    default void py(){
        System.out.println("hello py");
    }
}

class Shoot implements hello{
    public void real(){
        System.out.println("Go");
    }
}

public class Interface_with_body {
    public static void main(String[] args) {
        hello h=new Shoot();
       h.real();
       h.py();
       hello.by();
    }
}
