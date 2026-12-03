class Man{
    String name;
    int age;
    public Man(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String toString() {
      return "Man{" + "name=" + name + ", age=" + age + '}';
    }
}
public class NullPointer_Exception {
    public static void main(String[] args) {
         Man m;
        System.out.println();
    }
}
