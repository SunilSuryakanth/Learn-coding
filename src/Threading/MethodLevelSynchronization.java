package Threading;

public class MethodLevelSynchronization {
    public synchronized void printTable(int n) {
        for (int i=1; i<=10; i++) {
            System.out.println(n + " * " + i + " = " + (n*i));
        }
    }
    public static void main(String[] args) {
        MethodLevelSynchronization m = new MethodLevelSynchronization();
        threadFis tf = new threadFis(m);
        threadSec ts = new threadSec(m);

        tf.start(); ts.start();
    }
}
class threadFis extends Thread {
    MethodLevelSynchronization m;
    threadFis(MethodLevelSynchronization m) {
        this.m = m;
    }
    public void run() {
        m.printTable(5);
    }
}
class threadSec extends Thread {
    MethodLevelSynchronization m;
    threadSec(MethodLevelSynchronization m) {
        this.m = m;
    }
    public void run() {
        m.printTable(9);
    }
}