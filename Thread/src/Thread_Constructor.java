class Mythr1 extends Thread{
    public Mythr1(String name){
        super(name);
    }
    public void run(){
        System.out.println("Thank you.");
    }
}

public class Thread_Constructor {
    public static void main(String[] args) {
        Mythr1 m1=new Mythr1("Suvro");
        Mythr1 m2=new Mythr1("Adi");
        m1.start();
        m2.start();
        System.out.println(m1.getName());
        System.out.println(m1.threadId());

        System.out.println(m2.getName());
        System.out.println(m2.threadId());

    }
}
