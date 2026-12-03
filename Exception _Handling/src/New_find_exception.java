import javax.naming.Name;

class NameNotFoundExceptinon extends Exception{
    public NameNotFoundExceptinon(String messege){
        super(messege);
    }
}


public class New_find_exception  {
    public static void main(String[] args) {
        int[] arr=new int[4];
        arr[0]=1;
        arr[1]=2;
        arr[2]=3;
        arr[3]=4;
        int sum=0;
        try{
            for(int i=0;i< arr.length;i++){
                sum+=arr[i];
            }
            System.out.println(sum);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
    }
}
