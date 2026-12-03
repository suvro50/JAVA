class Sample{
    int[] arr;
    Sample(int[] arr) {
        this.arr = arr;
        double sum=0.0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        double ave=sum/arr.length;
        System.out.println(ave);
    }
}


public class Count_Average {
    public static void main(String[] args) {
        Sample s=new Sample(new int[] {85,90,85,80,82});
    }
}