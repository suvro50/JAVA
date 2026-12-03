package OOPs;
import java.util.*;

class Bank_Account {
    String name;
    int id;
    private double balance;
    private String password;
    private boolean pass_protected;

    Bank_Account(String name, int id) {
        this.name = name;
        this.id = id;
        this.balance = 0.0;
        this.password = null;
        this.pass_protected = false;
    }

    void set_password(String password) {
        this.password = password;
        this.pass_protected = true;
    }

    void remove_password() {
        this.password = null;
        this.pass_protected = false;
    }

    double balance_inquiry() {
        Scanner sc=new Scanner(System.in);
        if (!this.pass_protected) {
            System.out.print("Your balance is: ");
            return this.balance;
        } else {
            System.out.print("Enter Your Password: ");
            String s = sc.nextLine();
            if (s.equals(this.password)) {
                System.out.print("Your balance is: ");
                return this.balance;
            } else {
                System.out.println("Wrong Password");
                return 0.0; // Return 0.0 for incorrect password
            }
        }
    }

    void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Successfully deposited $" + amount + ". New balance: $" + this.balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    void withdraw(double amount) {
        Scanner sc=new Scanner(System.in);
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > this.balance) {
            System.out.println("Insufficient balance.");
            return;
        }
        if (!this.pass_protected) {
            this.balance -= amount;
            System.out.println("Successfully withdrew $" + amount + ". New balance: $" + this.balance);
        } else {
            System.out.print("Enter Your Password: ");
            String s = sc.nextLine();
            if (s.equals(this.password)) {
                this.balance -= amount;
                System.out.println("Successfully withdrew $" + amount + ". New balance: $" + this.balance);
            } else {
                System.out.println("Wrong password.");
            }
        }
    }
}

 class Rady_Full_BankAccount{
   private static void menu() {
        System.out.println("1. Deposit\n2. Withdraw\n3. Balance Inquiry\n4. Set Password\n5. Remove Password\n6. Exit\n");
    }

    public static void main(String[] args) {
        Bank_Account B = new Bank_Account("Suvrojit", 512);
        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        do {
            menu();
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume leftover newline

            switch (choice) {
                case 1: {
                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine(); // Consume leftover newline
                    B.deposit(amount);
                    break;
                }
                case 2: {
                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine(); // Consume leftover newline
                    B.withdraw(amount);
                    break;
                }
                case 3: {
                    System.out.println(B.balance_inquiry());
                    break;
                }
                case 4: {
                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();
                    B.set_password(password);
                    break;
                }
                case 5: {
                    B.remove_password();
                    break;
                }
                case 6: {
                    exit=true;
                    break;
                }
                default: {
                    System.out.println("Invalid choice. Try again.");
                }
            }
       } while (!exit);
    }
}