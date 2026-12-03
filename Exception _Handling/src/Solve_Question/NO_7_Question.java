package Solve_Question;
abstract class Employee{
    String name;
    Employee(String name){
        this.name = name;
    }
    abstract double calculateSalary();
}
interface Bonus{
    double calculateBonus();
}
class FullTimeEmployee extends Employee implements Bonus{
    double salary;
    double bonus;
    public FullTimeEmployee(String name, double salary, double bonus){
        super(name);
        this.salary = salary;
        this.bonus = bonus;
    }

    double calculateSalary(){
        return salary;
    }
    public double calculateBonus(){
        return salary+bonus;
    }
}

class PartTimeEmployee extends Employee implements Bonus{
    double salary;
    double bonus;
    public PartTimeEmployee(String name, double salary, double bonus){
        super(name);
        this.salary=salary;
        this.bonus=bonus;
    }

    double calculateSalary(){
        return salary;
    }
    public double calculateBonus(){
        return salary+bonus;
    }
}
public class NO_7_Question {
    public static void main(String[] args) {
        Employee[] employees = new Employee[2];
        employees[0] = new FullTimeEmployee("Suvro",20000,2000);
        employees[1] = new PartTimeEmployee("Sudipto",10000,2000);
        System.out.println(employees[0].name+" Salary: "+employees[0].calculateSalary());
        System.out.println(employees[1].name+" Salary: "+employees[1].calculateSalary());
        System.out.println("After added bonus");

        System.out.println(employees[0].name+" Salary: "+((Bonus) employees[0]).calculateBonus());
        System.out.println(employees[1].name+" Salary: "+((Bonus) employees[1]).calculateBonus());

    }
}
