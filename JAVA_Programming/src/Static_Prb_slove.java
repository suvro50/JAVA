class New{
//     String name;
//     int id;
//     static String versity="UIU";
//    New(String name,int id){
//        this.name=name;
//        this.id=id;
//    }
{
    System.out.println(3);
}
     static int x=10;
    void display1(){
        System.out.println("Non static mathod..");
        x++;
    }
    static void display2(){
        System.out.println(x);   // static mathod only denote static variable
        System.out.println("Static mathod");
        x++;
    }
}
public class Static_Prb_slove {
    public static void main(String[] args) {
//        New n1=new New("Suvrojit",152);
//        New n2=new New("Sudipto",122);
        //Static mathod can't denote a non static mathod
        New N=new New();

        N.display1();
        System.out.println(New.x);
        //New.display2();
//        System.out.println(n1.name+ " "+n1.id+" "+New.versity);
//        System.out.println(n2.name+ " "+n2.id+" "+ New.versity);

    }
}
