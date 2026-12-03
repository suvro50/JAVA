import java.util.Scanner;
public class String_Task {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String input=sc.next().toLowerCase();
       String output=input.replaceAll("[aeiouy]","").replaceAll("(.)",".$1");
        System.out.println(output);
    }
}
