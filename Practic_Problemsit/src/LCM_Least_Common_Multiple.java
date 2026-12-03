import java.util.Scanner;
public class LCM_Least_Common_Multiple {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();

        int Lcm=(a>b)?a:b;
        while (true){
            if(Lcm%a==0 &&Lcm%b==0){
                break;
            }else Lcm++;
        }
        System.out.println("Lcm: "+Lcm);
    }
}