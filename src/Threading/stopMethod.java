package Threading;

public class stopMethod extends Thread {
    public void run() {
        String s = Thread.currentThread().getName();
        for (int i=0; i<3; i++) {
            System.out.println(s);
        }
    }
}
class testStopMethod {
    public static void main(String[] args) {
        stopMethod s = new stopMethod();
        stopMethod s2 = new stopMethod();
        stopMethod s3 = new stopMethod();

        s.setName("Thread 1");
        s2.setName("Thread 2");
        s3.setName("Thread 3");

        s.start(); s2.start(); s3.start();
        s2.stop();
    }
}
