package Threading;

public class ThreadSheduler extends Thread {
    public void run() {
        String s = Thread.currentThread().getName();
        for (int i=0; i<3; i++) {
            System.out.println(s);
        }
    }
}
class checkSheduler {
    public static void main(String[] args) {
        ThreadSheduler t1 = new ThreadSheduler();
        ThreadSheduler t2 = new ThreadSheduler();
        ThreadSheduler t3 = new ThreadSheduler();

        t1.setName("Thread 1"); t2.setName("Thread 2");
        t3.setName("Thread 3");

        t1.start(); t2.start(); t3.start();

        String s = Thread.currentThread().getName();
        for (int i=0; i<3; i++) {
            System.out.println(s);
        }
    }
}
