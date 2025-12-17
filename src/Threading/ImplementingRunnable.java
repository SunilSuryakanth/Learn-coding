package Threading;

public class ImplementingRunnable implements Runnable{
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Anju magu");
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println("Handel exception");
            }
        }
    }
}
class main {
    public static void main(String[] args) throws Exception {
        ImplementingRunnable e = new ImplementingRunnable();
        Thread t = new Thread(e);
        t.start();
        for (int i = 0; i < 5; i++) {
            System.out.println("Sunil raja");
            Thread.sleep(1000);
        }
    }
    }
