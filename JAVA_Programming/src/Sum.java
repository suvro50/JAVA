public class Sum {
    int x, y, z;

    {
        System.out.println(x + y + z); // Prints the initial sum (default values).
    }

    {
        x = 11;
        y = 22;
        z = 33;
        System.out.println(x + y + z); // Prints 11 + 22 + 33.
    }

    public Sum(int x) {
        this.x = x;
        System.out.println(x + y + z); // Prints x + y + z with y and z = 0.
    }

    public Sum(int x, int y) {
        this(500); // Calls the single-parameter constructor first.
        this.x = x;
        this.y = y;
        System.out.println(x + y + z); // Prints new values of x + y + z.
    }

    public Sum(int x, int y, int z) {
        this(50, 20); // Calls the two-parameter constructor first.
        this.x = x;
        this.y = y;
        this.z = z;
        System.out.println(x + y + z); // Prints the final values of x + y + z.
    }

    public void display() {
        this.display("The pen is stronger than the sword");
    }

    public void display(String str) {
        System.out.println(str);
    }

    public static void main(String args[]) {
        Sum s = new Sum(100, 150, 300);
        s.display();
    }
}
