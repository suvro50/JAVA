import java.util.Scanner;
public class Array_Exception {
    public static void main(String[] args){
        int[] n=new int[3];
        n[0]=4;
        n[1]=10;
        n[2]=20;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the  array index: ");
        int ind= sc.nextInt();
        System.out.println("Enter the number you wnat to divide value with: ");
        int number=sc.nextInt();
        try{
            System.out.println("Your index is: "+ind+" and"+" your number is "+number);
            System.out.println("Your divition result:  "+n[ind]/number);
        }catch (ArithmeticException e){
            System.out.println("ArithmeticException: "+e.getMessage());
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("ArrayIndexOutOfBoundsException: "+e.getMessage());
        }
        catch (Exception e){
            System.out.println("Exception: "+e.getMessage());
        }
    }
}