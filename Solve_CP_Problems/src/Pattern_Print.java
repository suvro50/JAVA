import java.util.Scanner;
public class Pattern_Print {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter you number: ");
        int n=sc.nextInt();
        int num=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                char letter=(char) (num+64);
                if((i+j)%2!=0){
                    letter=Character.toLowerCase(letter);
                }
                System.out.print(letter+" ");
                num++;
            }

            System.out.println();
        }
    }
}