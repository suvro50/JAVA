import java.util.*;
interface Computer {
    void code();
}
class Laptop implements Computer{
     public void code(){
        System.out.println("Using Laptop..");
    }
}
class Desktop implements Computer{
    public void code(){
        System.out.println("Using Dextope..");
    }
}
class Developer{
    void code(Computer use){
        use.code();
        System.out.println("Coding..");
    }
}
public class Developer_Want_desktop_And_Laptop {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Computer Lap=new Laptop();
        Computer Dsk=new Desktop();
        Developer Dev=new Developer();
        System.out.println("What you what to use Laptop or Desktop ?");
        System.out.println("1.Laptop");
        System.out.println("2.Desktop");
        int n=sc.nextInt();
        if(n==1){
            Dev.code(Lap);
        }else if(n==2){
            Dev.code(Dsk);
        }else System.out.println("Not exist...");
    }
}
