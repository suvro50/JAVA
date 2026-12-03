package Multiple_2D_Array;
public class First_array {
    public static void main(String[] args) {
        int[][] arr=new int[][]{{1},{1,2,3},{1,2,3,4}};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
