class Th1 extends Thread{
    public Th1(String name){
       super(name);
    }
    public void run(){
        for(int i=0;i<=10;i++) {
            System.out.println(i+" "+this.getName());
        }
    }
}

public class Thread_Priorities {
    public static void main(String[] args) {
        Th1 t1=new Th1("Suvro");
        Th1 t2=new Th1("Adi");
        t1.start();
        try{
            t2.join();
        }catch(InterruptedException e){
            System.err.println(e.getMessage());
        }
        t2.start();

    }
}
