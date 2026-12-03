import java.util.Collections;
import java.util.ArrayList;
class Student_ implements Comparable<Student_>{
    String name;
    int id;
    double cgpa;
    public Student_(String name,int id,double cgpa){
        this.name=name;
        this.id=id;
        this.cgpa=cgpa;
    }
    public int compareTo(Student_ other) {
        if (this.cgpa > other.cgpa) {
            return -1;
        } else return 1;
    }
    public String toString(){
        return "Name: "+name +" ID: "+id+" Cgpa: "+cgpa;
    }

}
public class Project_1 {
    public static void main(String[] args) {
        ArrayList<Student_> list=new ArrayList<>();
        list.add(new Student_("Suvro",278,2.50));
        list.add(new Student_("Sudipto",576,3.00));
        list.add(new Student_("Dip",387,4.50));
        list.add(new Student_("Tirtho",576,2.00));

//        System.out.println("Sort Cgpa:");
//        Collections.sort(list);
//        for(Student_ s:list){
//            System.out.println(s);
//        }

        System.out.println("Before swaping:");
        for (Student_ student : list) {
            System.out.println(student);
        }
        System.out.println("After swaping:");
        Collections.swap(list,0,1);    //swap 1st two elements..
        for(Student_ s:list){
            System.out.println(s);
        }

    }
}
