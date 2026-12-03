class InvalidSalaryException extends Exception{
    public InvalidSalaryException(){
        super("[Your salary is invalid!]");
    }
}
abstract class employee{
    String name;
    double salary;
    employee(String name,double salary){
        this.name=name;
        this.salary=salary;
    }
    abstract double calculateBonus() throws InvalidSalaryException;
}

interface Taxable{
    void deductTax();
}
class Manager extends employee implements Taxable{
    public Manager(String name,double salary){
        super(name,salary);
    }
    double calculateBonus() throws InvalidSalaryException{
        if(salary<=5000){
            throw new InvalidSalaryException();
        }else{
            System.out.println("Your bonus is added to the salary");
        }
        return salary;
    }
    public void deductTax(){

    }
}


public class Employee_Salary_System {
    public static void main(String[] args) {
        Manager m = new Manager("Manager",7000);
        try{
            System.out.println(m.calculateBonus());
        }catch(InvalidSalaryException e){
            System.out.println(e.getMessage());
        }

    }
}
