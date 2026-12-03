public class ThePower_OF_finally {
    public static void main(String[] args) {
        int a=7;
        int b=9;
        while(true){
            try {
                System.out.println(a / b);
            }catch (ArithmeticException e){
                System.out.println(e.getMessage());
                break;
            }finally {
                System.out.println("b: " + b);
            }
            b--;
        }
    }
}
