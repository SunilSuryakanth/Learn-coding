package Threading;

public class BlockLevelSynchronization {
    ;;; // 100 line of code assume
    public void greet(String name) {
        synchronized (name) {
            for (int i = 1; i <= 3; i++) {
                System.out.println("How are you " + name);
            }
        }
        ;;;; // 100 line of code assume
    }
}
class ourThread extends Thread {
    BlockLevelSynchronization b;
    String name;
    ourThread(BlockLevelSynchronization b, String name) {
      this.b = b;
      this.name = name;
    }
    public void run() {
        b.greet(name);
    }
}
class testBlockLS {
    public static void main(String[] args) {
        BlockLevelSynchronization b = new BlockLevelSynchronization();
        ourThread t1 = new ourThread(b,"Sunil");
        ourThread t2 = new ourThread(b,"Anju");

        t1.start(); t2.start();
    }
}

