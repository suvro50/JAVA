package Array;
import java.util.*;
public class index_found {
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter n:");
        int n=sc.nextInt();

        int[] arr=new int[n];
        System.out.print("Enter the number of elements:");
        for(int i=0;i<n;i++){
           arr[i]=sc.nextInt();
        }
        System.out.print("Enter x:");
        int x=sc.nextInt();

        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                System.out.println(x+" Index is:"+i);
            }
        }
    }
}
