import java.util.*;
public class Prime_number {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int input=sc.nextInt();
        int count=0;
        for(int i=1;i<=input;i++){
            if(input%i==0){
                count++;
            }
        }
        if (count == 2) {
            System.out.println("Prime number..");
        }else System.out.println("Not prime nummber..");
    }
}
