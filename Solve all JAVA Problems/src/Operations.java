public class Operations {
    static int total=20;

    static{
        System.out.println("Global Tech Academy");
    }

    static int square(int y){
        return y*y;
    }
   public static void Increment(){
        total++;
        System.out.println(total);
    }
    public static void main( String[] args){
        Operations.Increment();
        Operations ob1=new Operations();
        ob1.Increment();
        Operations ob2=new Operations();
       ob2.Increment();
        System.out.println(ob1.total);
        int result=Operations.square(Operations.total);
        System.out.println(result);
    }
}
