package Solve_Question;
class BalanceException extends Exception{
    public BalanceException(){
        super("Insufficient Balance");
    }
}

abstract class Bank_Account{
    abstract double Withdraw(double ammount) throws BalanceException;
}

class SavingsAccount extends Bank_Account {
    double Account_Balance;
    SavingsAccount(double Account_Balance){
        this.Account_Balance= Account_Balance;
    }
    public double Withdraw(double ammount) throws BalanceException {
        if (ammount > Account_Balance) {
            throw new BalanceException();
        }else{
            Account_Balance-=ammount;
            return ammount;
        }
    }
}

class CheckingAccount extends Bank_Account {
    double Account_Balance;
    CheckingAccount(double Account_Balance){
        this.Account_Balance= Account_Balance;
    }
    @Override
    double Withdraw(double ammount) throws BalanceException {
        if(ammount > Account_Balance){
            throw new BalanceException();
        }else{
            Account_Balance-=ammount;
            return ammount;
        }
    }
}

public class First_1_question {
    public static void main(String[] args) {
        SavingsAccount s=new SavingsAccount(1000);
        System.out.println("Deposit: "+s.Account_Balance);

        try{
            System.out.println( "Withdrow: "+s.Withdraw(100));
            System.out.println("Update Balance: "+s.Account_Balance);
        }catch (BalanceException e){
            System.out.println("Insufficient balance for Withdrow");
        }
    }
}