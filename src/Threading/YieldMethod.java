package Threading;

public class YieldMethod {
    public static void main(String[] args) {
        thread1 t1 = new thread1();
        thread2 t2 = new thread2();

        t1.start(); t2.start();
    }
}
class thread1 extends Thread {
   public void run() {
       String s = Thread.currentThread().getName();
       for (int i=1; i<=3; i++) {
           System.out.println(s);
           Thread.yield();
       }
   }
}
class thread2 extends Thread {
    public void run() {
        String s = Thread.currentThread().getName();
        for (int i=1; i<=3; i++) {
            System.out.println(s);
        }
    }
}
