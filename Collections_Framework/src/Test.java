public class Test {
    public static void main(String[] args) {
        int[] a = new int[3];  // Array size = 3 (valid indexes: 0,1,2)
        int c = 10, d = 5;
        for(int i=0;i<3;i++) {
            try {
                a[i] = c / d;
                System.out.println(a[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("ArrayIndexOutOfBoundsException caught!");
            } catch (ArithmeticException e) {
                System.out.println("ArithmeticException caught!");
            }
        }
    }
}
