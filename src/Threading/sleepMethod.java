package Threading;

public class sleepMethod extends Thread {
    public void run() {
        String s = Thread.currentThread().getName();
        for (int i=0; i<3; i++) {
            System.out.println(s);
            try {
                Thread.sleep(1000);
            }catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
class checkSleepMethod {
    public static void main(String[] args) throws Exception {
        sleepMethod s1 = new sleepMethod();
        sleepMethod s2 = new sleepMethod();
        sleepMethod s3 = new sleepMethod();

        s1.setName("Thread 1"); s2.setName("Thread 2");
        s3.setName("Thread 3");

        s1.start(); s2.start(); s3.start();

        String s = Thread.currentThread().getName();
        for (int i=0; i<3; i++) {
            System.out.println(s);
            Thread.sleep(1000);
        }
    }
}
