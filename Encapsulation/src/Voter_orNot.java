import java.util.*;
class Voter{
    String name;
    private int age;
    Voter(String name,int age){
        this.name=name;
        this.age=age;
    }
    public int get_age(){
        return this.age;
    }
    public void set_age(int age){
        this.age=age;
    }
    public void can_vote() {
        if(this.age>=18){
            System.out.println(this.name+" You are a voter..");
        }
        else {
            System.out.println(this.name+" You are not a voter");
        }
    }
}
public class Voter_orNot{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter your name: ");
        String s=sc.nextLine();

        System.out.print("Enter your age: ");
        int g=sc.nextInt();
        Voter v=new Voter (s,g);
        System.out.println("Name: "+v.name);
        v.can_vote();
        v.set_age(v.get_age()+1);
        System.out.println("After +1,");
        v.can_vote();
        sc.close();

    }
}