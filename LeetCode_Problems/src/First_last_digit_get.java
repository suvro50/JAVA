class solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }

        int original=x;
        int reverse=0;
        while(x!=0){
            int digit=x%10;
            reverse=reverse*10+digit;
            x/=10;
        }
        if(reverse==original){
            return true;
        }else
            return false;

    }
}


public class First_last_digit_get {
    public static void main(String[] args) {
       solution s=new solution();
        System.out.println( s.isPalindrome(-121));

    }
}
