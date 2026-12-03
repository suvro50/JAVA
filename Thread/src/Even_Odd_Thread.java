
class EvenThread extends Thread{
    public void run() {
        int sum=0;
        for (int i = 2; i <= 20; i += 2) {
            System.out.println(" "+i);
            sum += i;
        }
        System.out.println("Even thread sum: "+sum);
    }
}
class OddThread extends Thread{
    public void run(){
        int sum=0;
        for (int i = 1; i <= 20; i += 2) {
            System.out.println(" "+i);
            sum += i;
        }
        System.out.println("Odd thread sum: "+sum);
    }
}

public class Even_Odd_Thread {

    public static void main(String[] args) {
        EvenThread evenThread=new EvenThread();
        OddThread oddThread=new OddThread();
        evenThread.start();
        try{
            evenThread.join();
        }catch (InterruptedException e){
            System.out.println(e.getMessage());
        }
        oddThread.start();
    }
}