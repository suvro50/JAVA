class Animal {
    void sleep(){
        System.out.println("Animal is sleeping..");
    }
}
class Cat extends Animal{
    void work(){
        System.out.println("Cat is walking");
    }
}
class Cow extends Cat{
    void eat(){
        System.out.println("Cow is eating");
    }
}
public class Main {
    public static void main(String[] args) {
        Cow c=new Cow();
        c.sleep();
        c.work();
    }
}
