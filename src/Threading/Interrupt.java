package Threading;

public class Interrupt extends Thread {
    public void run() {
        try {
            String s = Thread.currentThread().getName();
            for (int i = 0; i < 4; i++) {
                System.out.println(s);
                Thread.sleep(1000);
            }
        } catch (InterruptedException i) {
            System.out.println("Exception handel");
        }
    }
}
    class testInterrupt {
        public static void main(String[] args) {
            Interrupt i = new Interrupt();

            i.start();
            i.interrupt();
        }
    }
