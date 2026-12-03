import java.util.Scanner;

public class Normal_Exception {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 1st number:");
        int x= sc.nextInt();
        System.out.print("Enter 2nd number: ");
        int y=sc.nextInt();

       try {
           int c=x/y;
           System.out.println("Ans: "+c);
       }catch(ArithmeticException e){
           System.out.println("ArithmeticException "+e.getMessage());
       }finally{      //this block always run.
           System.out.println("yeo");
       }
    }
}