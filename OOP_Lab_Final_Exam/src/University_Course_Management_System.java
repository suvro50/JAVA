import java.sql.SQLOutput;
import java.util.*;
import java.io.*;
class InvalidCreditHoursException extends Exception{
    public InvalidCreditHoursException(){
        super("[InvalidCreditHoursException..!]");
    }
}
abstract class Course{
    String course_name;
    int course_id;
    int credit_hour;
    public Course(String course_name,int course_id,int credit_hour) throws InvalidCreditHoursException {
        if(credit_hour<0){
            throw new InvalidCreditHoursException();
        }
        this.course_name = course_name;
        this.course_id = course_id;
        this.credit_hour = credit_hour;
    }
    public abstract int calculateFee();

    public String toString(){
        return "Course name: "+course_name+" course id: "+course_id+" credit hour: "+credit_hour;
    }
    public int getCourse_id(){
        return course_id;
    }
    public int getCredit_hour(){
        return credit_hour;
    }
}

class UndergraduateCourse extends Course{
    String year;
    public UndergraduateCourse(String course_name,int course_id,int credit_hour,String year) throws InvalidCreditHoursException{
        super(course_name, course_id, credit_hour); // call variable form parent class
        this.year=year;
    }

    // Automatic call when this function call
    public String toString(){
        return "Course name: "+course_name+" course id: "+course_id+" credit hour: "+credit_hour+" year: "+this.year;
    }
    public int calculateFee(){
        return credit_hour*1000;
    }



}
class PostGraduateCourse extends Course{
    String researchTopic;
    public PostGraduateCourse(String course_name,int course_id,int credit_hour,String researchTopic) throws InvalidCreditHoursException{
        super(course_name, course_id, credit_hour);
        this.researchTopic=researchTopic;
    }

    public String toString(){
        return "Course name: "+course_name+" course id: "+course_id+" credit hour: "+credit_hour+"researchTopic: "+this.researchTopic;
    }
    public int calculateFee(){
        return credit_hour*1500;
    }

}
class sort_by_fee implements Comparator<Course>{
    public int compare(Course i,Course j){
        if(i.calculateFee()>j.calculateFee()){
            return 1;
        }else return -1;
    }
}

public class University_Course_Management_System {
    static ArrayList<Course> list=new ArrayList<>();
    static File file=new File("src/CourseDetails.txt");

    public static void Add_course(Scanner sc){
        sc.nextLine();   //new line
        System.out.print("Enter Couse name:");
        String name=sc.nextLine();

        System.out.print("Enter course id:");
        int id=sc.nextInt();

        System.out.print("Enter credit hour:");
        int hour=sc.nextInt();
        sc.nextLine();
        System.out.print("Enyter Course type: 1.UnderGraduate ,2. PostGraduate ");
        int type=sc.nextInt();
        sc.nextLine();
        try {
            Course course = switch (type) {
                case 1 -> {
                    System.out.println("Enter year: ");
                    String year = sc.nextLine();
                    yield new UndergraduateCourse(name, id, hour, year);
                }
                case 2 -> {
                        System.out.println("Enter recarse topic: ");
                        String top = sc.nextLine();
                    yield new PostGraduateCourse(name, id, hour, top);

                }
                default -> throw new IllegalArgumentException("Enter valid number..!");
            };
            list.add(course);
            System.out.println("Course added successfull.");
        } catch (InvalidCreditHoursException e) {
        System.out.println(e.getMessage());
    }
    }

    public static void view_course(){
        if(list.isEmpty()){
            System.out.println("No course avalable..!");
        }else{
            for(Course c:list){
                System.out.println(c);
            }
        }
    }

    public static void sort_course() {
        if (list.isEmpty()) {
            System.out.println("No course avalable..!");
        } else {
            list.sort(new sort_by_fee());
            for(Course c:list){
                System.out.println(c);
            }
        }
    }

    public static void Save_file(){
        if (list.isEmpty()) {
            System.out.println("No course avalable..!");
        }else{
            try {
                BufferedWriter bfr = new BufferedWriter(new FileWriter(file));
                for(Course e:list){
                    bfr.write(String.valueOf(list));
                    bfr.newLine();
                }
                bfr.close();
                System.out.println("File vale Successful");

            }catch (IOException e){
                System.out.println(e.getMessage());
            }
        }
    }
    public static void lode_data(){
            try {
                BufferedReader bfr = new BufferedReader(new FileReader(file));
                String line;
                while ((line = bfr.readLine()) != null) {
                    String[] cr = line.split(",");
                    String name = cr[0];
                    int id = Integer.parseInt(cr[1]);
                    int course_hour = Integer.parseInt(cr[2]);
                    String year = cr[3];
                    list.add(new UndergraduateCourse(name, id, course_hour, year));
                }
                System.out.println("Data added successful");
            } catch (IOException | InvalidCreditHoursException e) {
                System.out.println(e.getMessage());
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int choice;
        do{
            System.out.println("1.Add new Course");
            System.out.println("2.View all Course");
            System.out.println("3.Sort course by fee");
            System.out.println("4.Save course details in file");
            System.out.println("5.Lode data from file");
            System.out.println("6.Exit the program");
            System.out.print("Enter number here: ");

            choice=sc.nextInt();
            switch (choice) {
                case 1 -> Add_course(sc);
                case 2->view_course();
                case 3->sort_course();
                case 4->Save_file();
                case 5->lode_data();
                case 6-> System.out.println("Exitting...");
                default ->System.out.println("Enter valid number");
            }
        }while(choice!=6);
    }
}
