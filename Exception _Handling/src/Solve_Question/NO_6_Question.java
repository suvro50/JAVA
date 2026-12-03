package Solve_Question;
class AmmountNegativeException extends Exception{
    public AmmountNegativeException(){
        super("[Ammount Negative Exception !!]");
    }
}
interface Payment{
    void makePayment(double ammount) throws AmmountNegativeException;
}
class CreditCardPayment implements Payment{
    public void makePayment(double ammount) throws AmmountNegativeException{
        if(ammount <= 0){
            throw new AmmountNegativeException();
        }else{
            System.out.println("Credit Card Payment Successful");
        }
    }
}
class PayPalPayment implements Payment{
    public void makePayment(double ammount) throws AmmountNegativeException{
        if(ammount<=0){
            throw new AmmountNegativeException();
        }else{
            System.out.println("Payment Successful");
        }
    }
}
public class NO_6_Question {
    public static void main(String[] args) {
        Payment[] py=new Payment[2];
        py[0]=new CreditCardPayment();
        py[1]=new PayPalPayment();
            try{
                py[0].makePayment(100);
                py[1].makePayment(-39);
            }catch (AmmountNegativeException | ArrayIndexOutOfBoundsException e){
                System.out.println(e.getMessage());
            }
        }
}
