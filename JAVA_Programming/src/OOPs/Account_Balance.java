package OOPs;
class Account{
    int id;
    double balance;
    public Account(int id, double balance){ // constructor
        this.id = id;
        this.balance = balance;
    }
    public void Minus(double amount){
        this.balance = this.balance - amount; 
    }
    public void Plus(double amount){
        this.balance = this.balance + amount;
    }
    public void Transfer(Account s, double amount) {
        Minus(amount);// this.balance = this.balance - amount;
        s.Plus(amount);// S.balance = S.balance + amount;
    }
}
public class Account_Balance {
    public static void main(String[] args) {
        Account A = new Account(1,3000);
        Account B = new Account(2, 500);
//        A.Minus(100);
//        B.Minus(100);
//        A.Plus(100);
        A.Transfer(B, 500);
//        System.out.println("A's balance = " + A.balance);
//        System.out.println("B's balance = " + B.balance);
//        System.out.println("A plus= " + A.balance);
        System.out.println("B Transfer= " + A.balance);
        System.out.println("New A balance= " + B.balance);
    }
}