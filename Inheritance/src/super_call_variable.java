class a{
    int x=10;
}
class b extends a{
    int x=5;
    void py(){
        System.out.println(super.x);
        System.out.println(x);
    }
}
class c extends b{
    int x=15;
    void pi(){
        System.out.println(super.x);
    }
}
public class super_call_variable {
    public static void main(String[] args) {
        b b1=new b();
        b1.py();
        c c1=new c();
        c1.pi();
    }
}