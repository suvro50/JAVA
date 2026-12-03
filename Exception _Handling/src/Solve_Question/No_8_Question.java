package Solve_Question;
abstract class Student {
    abstract double calculateAverage(int[] marks);
}

interface isPass{
    boolean pass();
}

class HighSchoolStudent extends Student implements isPass {
    String student_name;
    public HighSchoolStudent(String student_name) {
        this.student_name = student_name;
    }
    double calculateAverage(int[] marks) {
        double total = 0;
        for(int i=0;i<marks.length;i++){
            total+=marks[i];
        }
        return total/marks.length;
    }
    public boolean pass(){
       return false;
    }
}

public class No_8_Question {
    public static void main(String[] args) {
        int[][] marks = {{87,90},{70,80},{80,85}};
        HighSchoolStudent h1=new HighSchoolStudent("Suvro");
       HighSchoolStudent h2=new HighSchoolStudent("Adi");
        System.out.println(h1.student_name);
        System.out.println(h1.calculateAverage(marks[0]));

    }
}
