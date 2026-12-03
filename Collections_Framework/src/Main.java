import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(9);
        list.add(7);
        list.add(2);
        list.add(3);
        list.add(20);
        System.out.println(list);


        System.out.println(list.get(4));  //show index value
        list.set(4,30);  //set elements
        System.out.println(list);

        list.remove(2);  //Remove index elements
        System.out.println(list);

        int size=list.size();  // get array size
        System.out.println(size);

        for(int i=0;i<list.size();i++){     //print array elements
            System.out.print(list.get(i)+" ");
        }
        System.out.println();

        //System.out.println(list.indexOf(10));

        Collections.sort(list);  //Sorting
        System.out.println(list);



//        list.add(4,10);    //add new elements in arry
//        System.out.println(list);
//
//        int elements=list.get(4);    // get array wtih index.
//        System.out.println(elements);
    }
}
