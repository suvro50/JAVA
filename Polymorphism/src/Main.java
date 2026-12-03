class Person{
    void display(){
        System.out.println("Person class..");
    }
}
class Teacher extends Person{
    void display(){
        System.out.println("Teacher class..");
    }
}
class Student extends Person{
    void display(){
        System.out.println("Student class..");
    }
}
public class Main {
    public static void main(String[] args) {
        Person p=new Person();
        p.display();

        p=new Teacher();
        p.display();

        p=new Student();
        p.display();
    }
}