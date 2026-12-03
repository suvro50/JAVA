package Array;
import java.util.*;

public class Array_AscendingOrNot {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter array size:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.print("Enter array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        boolean Ascending=true;
        for(int i=0;i<n-1;i++){
            if(arr[i]>arr[i+1]){
                Ascending=false;
                break;
            }
        }
        if(Ascending){
            System.out.println("The array is sorted in ascending order.");
        }else{
            System.out.println("The array is not sorted in ascending order.");
        }
    }
}
