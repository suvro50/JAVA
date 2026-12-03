class Myth extends Thread{
    int[] arr;
    int max;
    public Myth(int[] arr){
        this.arr=arr;
    }
    public void run(){
         max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
    }
    public int getMax(){
        return max;
    }
}

public class Found_arrayMAX_Using_Thread  {
    public static void main(String[] args)  {
        int[][] arry={{3,1,-5,10},{-2,6,21,8,0},{22,-6,4,2,1},{10,5,-9,18,7}};
        Myth[] m1= new Myth[4];
        int[] maxvalue=new int[4];

        for(int i=0;i< arry.length;i++){
            m1[i]=new Myth(arry[i]);
            m1[i].start();
        }
        try {
            for (int i = 0; i < arry.length; i++) {
                m1[i].join();
                maxvalue[i]=m1[i].getMax();
            }
        }catch (InterruptedException e){
            System.out.println(e.getMessage());
        }
        int overall_max=maxvalue[0];
        for(int i=0;i<maxvalue.length;i++){
            if(maxvalue[i]>overall_max){
                overall_max=maxvalue[i];
            }
        }
        System.out.println(overall_max);

    }
}
