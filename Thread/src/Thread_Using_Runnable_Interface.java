class My_Thread1 implements Runnable{
    @Override
    public void run(){
        for(int i=0;i<10;i++) {
            System.out.println("Hello");
        }
    }
}

class My_Thread2 implements Runnable {
    @Override
    public void run(){
        for(int i=0;i<10;i++) {
            System.out.println("Hi");
        }
    }
}

public class Thread_Using_Runnable_Interface {
    public static void main(String[] args) {
        My_Thread1 th1=new My_Thread1();
        Thread use1=new Thread(th1);

        My_Thread2 th2=new My_Thread2();
        Thread use2=new Thread(th2);

        use1.start();
        use2.start();

    }
}
