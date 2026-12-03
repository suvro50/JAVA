import java.util.*;
public class Long_to_integer {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter how many line you want: ");
        int n=sc.nextInt();
        sc.nextLine();
        String[] x=new String[n];
        for(int i=0;i<x.length;i++) {
            System.out.print("Enter Word " + (i+1) + ": ");
            x[i]=sc.nextLine();
        }
        System.out.println("\nThe words you entered are:");
        for(int i=0;i<x.length;i++) {
            String word=x[i];
            if(word.length()>10) {
                int middlecount=x.length-2;
                System.out.println(word.charAt(0)+middlecount+word.length()-1);
            }else {
                System.out.println(x[i]);
            }
        }
    }
}
