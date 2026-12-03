import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

// for Comparable , we use compareTo()
class Student implements Comparable<Student> {
    String name;
    int id;
    double cgpa;
    double gpa;

    public Student(String name, int id, double cgpa, double gpa) {
        this.name = name;
        this.id = id;
        this.cgpa = cgpa;
        this.gpa = gpa;
    }

    public String toString() {
        return "Student{" + "name='" + name + '\'' + ", id=" + id + ", cgpa=" + cgpa + ", gpa=" + gpa + '}';
    }

    public int compareTo(Student other) {
        if (other.cgpa > this.cgpa) {
            return 1;
        } else if (other.cgpa < this.cgpa) {
            return -1;
        }else {
            if(other.gpa>this.gpa){
                return 1;
            }else return -1;
        }
    }
}
//for Comparator , we use compare()
 class SortByID implements Comparator<Student>{
    @Override
    public int compare(Student self, Student other) {
        if(other.id>self.id){
            return 1;
        }else return -1;
    }
}

class SortByLastDigit implements Comparator<Integer>{
    public int compare(Integer i,Integer j) {
        if (j % 10 < i % 10) {
            return 1;
        } else if (j % 10 > i % 10) {
            return -1;
        } else {
            if (j % 100 < i % 100) {
                return 1;
            }else return -1;
        }
    }
}

public class Student_cgpa_Gpa_Sorting {
    public static void main(String[] args) {

//        ArrayList<Student> student=new ArrayList<Student>();
//        student.add(new Student("Suvro",4,2.00,3.80));
//        student.add(new Student("Adi",3,3.50,3.10));
//        student.add(new Student("Dip",1,4.00,3.00));
//
//        Collections.sort(student,new SortByID());
//
//        for(Student s: student){
//            System.out.println(s);
//        }

        ArrayList<Integer> num=new ArrayList<>();

        num.add(47);
        num.add(63);
        num.add(453);
        num.add(39);
        num.add(67);
        Collections.sort(num,new SortByLastDigit());
        System.out.println(num);


    }
}
