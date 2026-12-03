class Person{
    int id;
    String name;
    static int s=10;
    {
        System.out.println("3");
    }
    Person(){
        this.id=1;
        this.name="M";
        System.out.println("1");
        s++;
    }
    Person(int id,String name){
        this();
        this.id=id;
        this.name=name;
        System.out.println("2");
        s++;
    }
}
public class Prb_solve {
    public static void main(String[] args) {
        Person p = new Person(1, "N");
        Person p1 = new Person();
//        System.out.println(p1.s);
//        //p.s = 11;
        System.out.println(Person.s);

    }
}
