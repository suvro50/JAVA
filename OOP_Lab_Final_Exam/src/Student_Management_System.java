import java.util.*;
import java.io.*;

class InvalidAgeException extends Exception{
    public InvalidAgeException(){
        super("[InvalidAgeException..!]");
    }
}

class InvalidGPAException extends Exception{
    public InvalidGPAException(){
        super("[InvalidGPAException..!]");
    }
}
abstract class Person{
    String name;
    int id;
    int age;
    public Person(String name,int id,int age) throws InvalidAgeException {
        if(age<10){
            throw new InvalidAgeException();
        }
        this.name=name;
        this.id=id;
        this.age=age;
    }
    public String toString(){
        return "Name: "+name+" Id: "+id+" Age: "+age;
    }
    abstract void displayDetails();
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
}
class student_ extends Person implements Comparable<student_>{
    String deparment;
    double gpa;
    public student_(String name,int id,int age,double gpa)throws InvalidAgeException,InvalidGPAException{
        if(gpa<0.0){
            throw new InvalidGPAException();
        }
        super(name, id, age);
        this.gpa=gpa;
    }
    public String toString(){
        return "Name: "+name+" Id: "+id+" Age: "+age+" Gpa: "+gpa;
    }
    @Override
    void displayDetails() {

    }
    public int compareTo(student_ other){
        return this.name.compareToIgnoreCase(other.name);
    }

}

public class Student_Management_System {
    static ArrayList<student_> list=new ArrayList<>();
    static File file=new File("src/student.txt");

    public static void Add_student(Scanner sc){
        sc.nextLine();
        System.out.print("Enter student name:");
        String name=sc.nextLine();
        System.out.print("Enter student id:");
        int id=sc.nextInt();
        System.out.print("Enter student age:");
        int age=sc.nextInt();
        System.out.println("Enter student Gpa");
        double gpa=sc.nextDouble();
        try {
            list.add(new student_(name,id,age,gpa));
        }catch (InvalidAgeException|InvalidGPAException e){
            System.out.println(e.getMessage());
        }

        System.out.println("Student added successful..");

    }

    public static void display_student(){
        if(list.isEmpty()){
            System.out.println("No student avalable");
        }else{
            for(student_ s:list){
                System.out.println(s);
            }
        }
    }


    public static void sort_Gpa(){
        if(list.isEmpty()){
            System.out.println("Sort not possible");
        }else{
            Comparator<student_> cmp=new Comparator<student_>() {
                public int compare(student_ i, student_ j) {
                    if(i.gpa>j.gpa){
                        return 1;
                    }else return -1;
                }
            };
            list.sort(cmp);
            for(student_ s:list){
                System.out.println(s);
            }
        }
    }
public static void sort_name(){
        if(list.isEmpty()){
            System.out.println("Name sorting not possible");
        }else {
           Collections.sort(list);
            for(student_ s:list){
                System.out.println(s);
            }
        }
}

public static void search_by_id(Scanner sc){
        if(list.isEmpty()){
            System.out.println("No student avalable");
        }else{
            System.out.print("Enter student id: ");
            int id=sc.nextInt();
            for(student_ s:list){
                if(s.getId()==id){
                    System.out.println(s);
                }else{
                    System.out.println("Id not mace");
                }
            }
        }
}
public static void save_file(){
        if(list.isEmpty()){

            System.out.println("Not student avalable");
        }else{
            try{
                BufferedWriter bfr=new BufferedWriter(new FileWriter(file));
                for(student_ s:list){
                    bfr.write(String.valueOf(s));
                    bfr.newLine();
                }
                bfr.close();

            }catch (IOException e){
                System.out.println(e.getMessage());
            }
        }
}
public static void lode_from_file(){
        try{
            BufferedReader bfr=new BufferedReader(new FileReader(file));
            String line;
            while((line=bfr.readLine())!=null){
                String[] read=line.split(",");
                String name=read[0];
                int id=Integer.parseInt(read[1]);
                int age=Integer.parseInt(read[2]);
                double gpa=Double.parseDouble(read[3]);
                try {
                    list.add(new student_(name, id, age, gpa));
                    System.out.println("Student lode Successful.");
                }catch (InvalidAgeException|InvalidGPAException e){
                    System.out.println(e.getMessage());
                }

            }

        }catch (IOException e){
            System.out.println(e.getMessage());
        }
}


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int choice;
        do{
            System.out.println("1.Add new student");
            System.out.println("2.Display all student");
            System.out.println("3.Sort student by Gpa");
            System.out.println("4.Sort student by name");
            System.out.println("5.Search student by id");
            System.out.println("6.Save students' data to a file.");
            System.out.println("7.Load students' data from a file.");
            System.out.println("8.Exit");

            choice=sc.nextInt();
            switch (choice) {
                case 1 -> Add_student(sc);
                case 2 -> display_student();
                case 3 -> sort_Gpa();
                case 4 -> sort_name();
                case 5 -> search_by_id(sc);
                case 6->save_file();
                case 7->lode_from_file();
                case 8-> System.out.println("Exiting..!");
            }

        }while(choice!=8);

    }
}
