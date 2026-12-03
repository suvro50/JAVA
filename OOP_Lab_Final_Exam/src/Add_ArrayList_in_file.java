import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

class Student {
    private String name;
    private int id;
    private int age;
    private double grade;

    public Student(String name, int id, int age, double grade) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.grade = grade;
    }

    public String toString() {
       return id + "," + name + "," + age + "," + grade;
    }
}
public class Add_ArrayList_in_file {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Alice", 101, 20, 3.8));
        students.add(new Student("Bob", 102, 21, 3.6));
        students.add(new Student("Charlie", 103, 22, 3.9));
        try{
            FileWriter wr=new FileWriter("src/input.txt");
            BufferedWriter bfr=new BufferedWriter(wr);

            for(Student s:students){
                bfr.write(String.valueOf(s));
                bfr.newLine();
            }
            bfr.close();
        }catch (IOException e){
            System.out.println(e.getMessage());
        }

    }
}
