class AdditionThread extends Thread {
    int sum = 0;

    public void run() {
        for (int i = 1; i <= 50; i += 2) {
            sum += i;
        }
    }
    public int oddsum(){
        return sum;
    }
}

 class SubtractionThread extends Thread {
     int sum = 0;

     public void run() {
         for (int i = 2; i <= 50; i += 2) {
             sum -= i;
         }
     }
     public int evensum(){
         return sum;
     }
 }

public class Project_1 {
    public static void main(String[] args) {
        AdditionThread t1 = new AdditionThread();
        SubtractionThread t2=new SubtractionThread();
        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.err.println("Thread interrupted: " + e.getMessage());
        }

        int result = t1.oddsum() + t2.evensum();
        System.out.println("Final result: " + result);
    }
}