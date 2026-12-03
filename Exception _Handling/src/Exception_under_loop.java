import java.util.Scanner;

public class Exception_under_loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num=sc.nextInt();
        for(int i=0;i<num;i++){
           try{
               if(num>10){
                   System.out.println(i);
               }else{
                   break;
               }
           }catch(ArithmeticException e){
               System.out.println(e.getMessage());
           }finally {    //*The power of finally
               System.out.println("good");
           }
        }
    }
}
