
class Mythread1 extends Thread{
    @Override
    public void run(){
        for(int i=0;i<=100;i++) {
            System.out.println(i+"Hi suvro");
        }
    }
}

class MyThread2 extends Thread{
    @Override
    public void run(){
        for(int i=0;i<=100;i++) {
            System.out.println(i+"Adi");
        }
    }
}

public class Thread_Example {
    public static void main(String[] args) {
      Mythread1 myth1=new Mythread1();
      MyThread2 myth2=new MyThread2();

      myth1.start();
      myth2.start();

    }
}