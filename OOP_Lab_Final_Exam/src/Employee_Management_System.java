import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class NegativeSalaryException extends Exception{
    public NegativeSalaryException(){
        super("[NegativeSalaryException]");
    }
}

abstract class Employee implements Comparable<Employee>{
    String name;
    int id;
    double salary;
    Employee (String name,int id,double salary) throws NegativeSalaryException{
        if(salary<0){
            throw new NegativeSalaryException();
        }else {
            this.name = name;
            this.id = id;
            this.salary = salary;
        }
    }
    public int getId(){
        return id;
    }
    public int compareTo(Employee other){
        return this.name.compareTo(other.name);
    }

    abstract void calculateBonus() throws NegativeSalaryException;
}

class Manager extends Employee{
    String type="Manager";
    public Manager(String name,int id, double salary) throws NegativeSalaryException{
        super(name,id,salary);
    }
    public void calculateBonus() throws NegativeSalaryException{
        if(salary<0){
            throw new NegativeSalaryException();
        }else {
            System.out.println(salary+=0.2);
        }
    }
    public String toString(){
        return "Name: "+name+" ID: "+id+" Salary: "+salary+" Type: "+type;
    }
}

class Developer extends Employee{
    String type="Developer";
    public Developer(String name,int id,double salary) throws NegativeSalaryException{
        super(name,id,salary);
    }

    public void calculateBonus()throws NegativeSalaryException{
        if(salary<0) {
            throw new NegativeSalaryException();
        }else {
            System.out.println(salary+=0.1);
        }
    }
    public String toString(){
        return "Name: "+name+" ID: "+id+" Salary: "+salary+" Type: "+type;
    }

}
class Salary_sorting implements Comparator<Employee>{
    public int compare(Employee i,Employee j){
        if (i.salary > j.salary) {
            return  1;
        }else return -1;
    }
}
class name_sorting implements Comparator<Employee>{
    public int compare(Employee i,Employee j){
        return i.name.compareTo(j.name);
    }
}

public class Employee_Management_System{
   static ArrayList<Employee> employee=new ArrayList<>();
   static File same=new File("src/employees.txt");

    public static void addEmployee(Scanner sc) throws NegativeSalaryException{
            sc.nextLine(); //new line
            System.out.print("Enter Employee name: ");
            String name = sc.nextLine();

            System.out.print("Enter id: ");
            int id = sc.nextInt();

            System.out.print("Enter salary: ");
            double salary = sc.nextDouble();

            if(salary<0){
                throw new NegativeSalaryException();
            }
            System.out.print("Enter Employee type (1-Manager, 2-Developer): ");
            int type = sc.nextInt();
            Employee emp = switch (type) {
                case 1 -> new Manager(name, id, salary);
                case 2 -> new Developer(name, id, salary);
                default -> throw new IllegalArgumentException("Invalid employee type");
            };
            employee.add(emp);
        System.out.println("Employee added successfully.");
    }
    public static void display_Employee(){
       if(employee.isEmpty()){
           System.out.println("NO employee found..!");
       }else{
           for(Employee em: employee){
               System.out.println(em);
           }
       }
    }
    public static void Search_by_id(Scanner sc){
        System.out.print("Enter Employee id: ");
        int id=sc.nextInt();
        if(employee.isEmpty()){
            System.out.println("Employee not found!");
        }else {
              for(Employee e:employee){
                  if(e.getId()==id) {
                      System.out.println(e);
                  }
              }
        }
    }

    public static void sort_employee(){
        if(employee.isEmpty()){
            System.out.println("Sort not possible because no empoyee avaible..!");
        }else{
            employee.sort(new Salary_sorting());
           display_Employee();
        }
    }
    public static void save_Employee_in_File(){
        if(employee.isEmpty()){
            System.out.println("Save not possible..!");
        }else{
            try{
                FileWriter write=new FileWriter(same);
                BufferedWriter bfr=new BufferedWriter(write);
                for(Employee e:employee){
                    bfr.write(String.valueOf(e));
                    bfr.newLine();
                }
                bfr.close();
            }catch (IOException e){
                System.out.println(e.getMessage());
            }
        }
    }

//    public static void Sort_employee_name(){
//        if(employee.isEmpty()){
//            System.out.println("Sort not possible");
//        }else{
//            employee.sort(new name_sorting());
//            for(Employee e:employee){
//                System.out.println(e);
//            }
//        }
//
//    }
public static void readEmployeesFromFile() {
    employee.clear();  // Clear existing data first

    try (BufferedReader br = new BufferedReader(new FileReader(same))) {
        String line;
        while ((line = br.readLine()) != null) {
            try {
                String name = line.substring(line.indexOf("Name: ") + 6, line.indexOf(" ID: "));
                String idStr = line.substring(line.indexOf(" ID: ") + 5, line.indexOf(" Salary: "));
                String salaryStr = line.substring(line.indexOf(" Salary: ") + 9, line.indexOf(" Type: "));
                String type = line.substring(line.indexOf(" Type: ") + 7);

                int id = Integer.parseInt(idStr.trim());
                double salary = Double.parseDouble(salaryStr.trim());

                Employee emp = type.equals("Manager")
                        ? new Manager(name.trim(), id, salary)
                        : new Developer(name.trim(), id, salary);

                employee.add(emp);
            } catch (Exception e) {
                System.out.println("Skipping invalid line: " + line);
            }
        }
        System.out.println("Loaded " + employee.size() + " employees from file");
    } catch (IOException e) {
        System.out.println("Error reading file: " + e.getMessage());
    }
}
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int choice;
       do{
           System.out.println("1.Add Employee");
           System.out.println("2.Display Employees");
           System.out.println("3.Search Employee by ID");
           System.out.println("4.Sort Employees by Salary");
           System.out.println("5.Sort Employee by name");
           System.out.println("6.Save Employees in File");
           System.out.println("7.Read Employees From File");
           System.out.println("8.Exit");
           System.out.print("Enter your number:");
            choice=sc.nextInt();
            try {
                switch (choice) {
                    case 1 -> addEmployee(sc);
                    case 2 -> display_Employee();
                    case 3 -> Search_by_id(sc);
                    case 4 ->sort_employee();
                    case 5->{
                        Collections.sort(employee);
                        for(Employee e:employee){
                            System.out.println(e);
                        }
                    }
                    case 6->save_Employee_in_File();
                    case 7-> readEmployeesFromFile();
                    case 8->System.out.println("Exiting...");
                    default->System.out.println("Invalid input");
                }
            }catch (NegativeSalaryException |IllegalArgumentException e){
               System.out.println(e.getMessage());
           }
       }while (choice!=8);
    }

}