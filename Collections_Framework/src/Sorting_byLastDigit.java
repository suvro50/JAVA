import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Hi implements Comparable<Hi>{
    int age;
    public Hi(int age){
        this.age=age;
    }
    public String toString(){
        return "Age: "+age;
    }
    public int compareTo(Hi other) {
       if(this.age%10>other.age%10){
           return 1;
       }else{
           return -1;
    }
  }
}

public class Sorting_byLastDigit {
    public static void main(String[] args) {
//        Comparator<Integer> cmp=new Comparator<Integer>() {
//
//            public int compare(Integer i,Integer j) {
//                if (i % 10 > j % 10) {
//                    return 1;
//                }else return -1;
//            }
//        };
        ArrayList<Hi> list = new ArrayList<Hi>();

        list.add(new Hi(19));
        list.add(new Hi(20));
        list.add(new Hi(12));
        list.add(new Hi(23));

        Collections.sort(list);
        System.out.println(list);
//        num.add(70);
//        num.add(34);
//        num.add(56);
//        num.add(39);

//        Collections.sort(num);
//        System.out.println(num);
    }
}
//return 1 means swap , return -1 means not swap