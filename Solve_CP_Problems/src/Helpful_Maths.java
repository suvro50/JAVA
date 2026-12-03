import java.util.Scanner;
public class Helpful_Maths {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int count1=0,count2=0,count3=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1'){
                count1++;
            }else if(s.charAt(i)=='2'){
                count2++;
            } else if (s.charAt(i) == '3') {
                count3++;
            }
        }
        boolean first=true;
        for(int i=0;i<count1;i++){
            if (!first) {
                System.out.print("+");
            }
            System.out.print("1");
            first = false;
        }

        for(int i=0;i<count2;i++){
            if (!first) {
                System.out.print("+");
            }
            System.out.print("2");
            first = false;

        }

        for(int i=0;i<count3;i++){
            if (!first) {
                System.out.print("+");
            }
            System.out.print("3");
            first = false;
        }
    }
}
