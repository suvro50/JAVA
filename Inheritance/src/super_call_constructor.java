class Hi{
    int i;
    Hi(){   //constracter
        System.out.println("1st class..");
    }
    Hi(int i){
        System.out.println(i);
    }
}
class By extends Hi{
    int i;
    By(int i){
        System.out.println("2nd class..");
    }
}
public class super_call_constructor  {
    public static void main(String[] args) {
        By b=new By(2);
    }
}