package BankManagment_Exception;

class DepositLimitExceededException extends Exception{
    public DepositLimitExceededException() {
        super("[System Generated Message].Deposit Limit Exceeded!");
    }
}

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(){
       super("[System Generated Message].Insufficient Balance!");
    }
}

class TransferLimitException extends Exception{
    TransferLimitException(){
        super("[System Generated Message].Transfer limit Exceeded");
    }
}

class BankAccount{
    String account_holder_name;
    double account_balance;
    BankAccount(String account_holder_name,double account_balance){
        this.account_holder_name=account_holder_name;
        this.account_balance=account_balance;
    }
    public void deposit(double ammount) throws DepositLimitExceededException{
        if(ammount>5000){
            throw new DepositLimitExceededException();
        }else{
            this.account_balance+=ammount;
            System.out.println("After "+ammount+" deposit your account balance is: "+account_balance);
        }
    }
    public void withdraw(double ammount) throws InsufficientBalanceException {
        if(ammount>account_balance){
            throw new InsufficientBalanceException();
        }else{
            account_balance-=ammount;
            System.out.println("After "+ammount+" withdrow your account balance is: "+account_balance);
        }
    }
    public void balance_transfer(double ammount) throws TransferLimitException{
        if(ammount>account_balance){
            throw new TransferLimitException();
        }else{
            account_balance-=ammount;
            System.out.println(ammount+"$ transfer successful!");
            System.out.println("Your new account balance is: "+account_balance);
        }
    }
}

public class Test {
    public static void main(String[] args) throws Exception {
        BankAccount bank=new BankAccount("Suvrojit",1000);
        System.out.println("Account balance: "+bank.account_balance);
        try {
            bank.deposit(5000);
        }catch (DepositLimitExceededException e){
            System.out.println(e.getMessage());
        }

        try{
            bank.withdraw(1000);
        }catch (InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }

        try{
            bank.balance_transfer(500);
        }catch (TransferLimitException e){
            System.out.println(e.getMessage());
        }
    }
}