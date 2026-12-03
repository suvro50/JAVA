package Solve_Question;

class InsufficientFundsException extends Exception{
    public InsufficientFundsException(){
        super("Insufficient Funds");
    }
}

interface OnlinePayment{
    double Pay(double ammount) throws InsufficientFundsException;
}

class DigitalWalle implements OnlinePayment{
    double wallet_balance;
    DigitalWalle(double wallet_balance){
        this.wallet_balance= wallet_balance;
    }
    public double Pay(double ammount) throws InsufficientFundsException{
        if(ammount > wallet_balance){
            throw new InsufficientFundsException();
        }else{
            wallet_balance-=ammount;
            return ammount;
        }
    }
}
public class Second_2_Question {
    public static void main(String[] args) {
        DigitalWalle dw=new DigitalWalle(1000);
        System.out.println("Deposit: "+dw.wallet_balance);

        try{
            System.out.println("Withdraw: "+dw.Pay(5000));
            System.out.println("Update Balance: "+dw.wallet_balance);
        }catch (InsufficientFundsException e){
            System.out.println(e.getMessage());
        }
    }
}
