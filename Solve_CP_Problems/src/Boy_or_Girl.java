import java.util.Scanner;

public class Boy_or_Girl {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String input=s.toLowerCase();
        int distance = 0;
       for(int i=0;i<input.length();i++){
           int flg=0;
           for(int j=0;j<i;j++){
              if(input.charAt(i)==input.charAt(j)){
                  flg=1;
                  break;
              }
           }
           if(flg==0){
               distance++;
           }
       }
        if(distance%2==0){
            System.out.println("CHAT WITH HER!");
        }else System.out.println("IGNORE HIM!");
    }
}