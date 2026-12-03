import java.util.ArrayList;
import java.util.Comparator;

class Employ implements Comparable<Employ> {
    int id;
    double salary;
    public Employ(int id,double salary){
        this.id=id;
        this.salary=salary;
    }
    public int compareTo(Employ other){
        if(this.id>other.id){
            return -1;
        }else  return 1;
    }
    public String toString(){
        return "Id: "+id+" Salary: "+salary;
    }
}
class test implements Comparator<Employ>{
    public int compare(Employ i,Employ j){
        if(i.salary>j.salary){
            return -1;
        }else return 1;
    }
}

public class Sorting_Array {
    public static void main(String[] args) {
        ArrayList<Employ> list=new ArrayList<>();
        list.add(new Employ(420,5000));
        list.add(new Employ(500,1000));

        list.sort(new test());
        for(Employ e:list){
            System.out.println(e);
        }
    }
}