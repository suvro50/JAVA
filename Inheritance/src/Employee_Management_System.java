class Employee{
    String name;
    int id;
   double salary;
    Employee(String name, int id, double salary){
        this.name=name;
        this.id=id;
        this.salary=salary;
    }
    void calculatesalary(){
    }
    void displayDetails(){
        System.out.println("Name: "+name);
        System.out.println("Id: "+id);
        System.out.println("Salary: "+salary);
    }
}
class Manager extends Employee {
    private double bonus;

    Manager(String name, int id, double salary, double bonus) {
        super(name, id, salary);
        this.bonus = bonus;
    }

    @Override
    public void calculatesalary() {
        salary += bonus;
    }
}
 class Developer extends Employee{
        private int projectcount;
        Developer(String name, int id,double salary,int projectcount ){
            super(name,id,salary);
            this.projectcount=projectcount;
        }
        @Override
     void calculatesalary(){
            salary+=5000*projectcount;
        }
        void developer_detels(){
            System.out.println("\nDeveloper Details: ");
            super.displayDetails();
            System.out.println("After project: "+projectcount);
        }
    }

public class Employee_Management_System {
    public static void main(String[] args) {
        Manager m=new Manager("Suvro",750,5000000,500);
        m.calculatesalary();
        m.displayDetails();
        Developer d = new Developer("Bob", 102, 600000, 3);
        d.calculatesalary();
        d.developer_detels();
    }
}
