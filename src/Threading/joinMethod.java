package Threading;

public class joinMethod extends Thread {
    public void run() {
        String s = Thread.currentThread().getName();
        for (int i=0; i<3; i++) {
            System.out.println(s);
        }
    }
}
class checkJoinMethod {
    public static void main(String[] args) {

        joinMethod j1 = new joinMethod();
        joinMethod j2 = new joinMethod();
        joinMethod j3 = new joinMethod();

        j1.setName("Thread 1"); j2.setName("Thread 2");
        j3.setName("Thread 3");

        j1.start();
        try {
            j1.join();
        }catch (Exception e) {
            System.out.println(e);
        }
        j2.start(); j3.start();

        String s = Thread.currentThread().getName();
        for (int i=0; i<3; i++) {
            System.out.println(s);
        }
    }
}