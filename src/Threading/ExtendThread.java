package Threading;

public class ExtendThread extends Thread {
    public void run()  {
        for (int i=1; i<=5; i++) {
            System.out.println("Sunil");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
class AnotherClass {
    public static void main(String[] args) {
        ExtendThread e = new ExtendThread();
        e.start();
        for (int i=1; i<=5; i++) {
            System.out.println("Koule");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException a) {
                System.out.println(a);
            }
        }
    }
}
