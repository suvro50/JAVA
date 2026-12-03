class Person {
    int x, y;
    final int f = 10;
     //Person p = new Person(1, 2);

    public Person(int x, int y) {
        this.x = x;
        this.y = y;
        System.out.println(x+" "+y);
    }
}

public class Main {
    public static void main(String[] args) {
        Person point = new Person(5, 5);

        // Modifying fields of the final object is allowed
       // point.p.x = 10;

        // Reassignment of a final reference is not allowed
        // point.p = new Person(1, 5); // This would cause a compilation error
    }
}
