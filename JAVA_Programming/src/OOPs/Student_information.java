package OOPs;
class Student {
     String name;
    int id;
    int trimester;
    double cgpa;
    Student(String name, int id, int trimester, double cgpa) {
        this.name = name;
        this.id = id;
        this.trimester = trimester;
        this.cgpa = cgpa;
    }
    void info(){
        System.out.println("Name: "+name);
        System.out.println("ID: "+id);
        System.out.println("Trimester: "+trimester);
        System.out.println("Cgpa: "+cgpa);
    }
}

public class Student_information{
    public static void main(String[] args) {
        Student s1 = new Student("suvro", 746, 3, 3.80);
        s1.info();
    }
}
