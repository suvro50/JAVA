public class New_Exception {
    public static void main(String[] args) {
        int a=0,b=20;
        int[] arr=new int[4];
        try{
            arr[5]=b/a; //This operation 1st catch ArithmeticException
            System.out.println(arr[3]);
        }catch(ArithmeticException |ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
    }
}
