package Threading;

public class StaticSynchronization  {
    public static void main(String[] args) {
        Bank b = new Bank(5000);
        Bank b1 = new Bank(5000);

        Thread t1 = new Thread(b); Thread t2 = new Thread(b);
        Thread t3 = new Thread(b1); Thread t4 = new Thread(b1);

        t1.setName("Sunil"); t2.setName("Anju");
        t3.setName("Suryakanth"); t4.setName("Rajeshwari");

        t1.start();  t2.start(); t3.start(); t4.start();
    }
}
class Bank extends Thread {
    static int balance=5000,withdraw;
    Bank(int withdraw) {
        this.withdraw = withdraw;
    }
    public static synchronized void withdraw() {
        String name = Thread.currentThread().getName();
        if (withdraw<=balance) {
            System.out.println(name + " withdraw money ");
            balance = balance-withdraw;
        }else {
            System.out.println("Insufficient money");
        }
    }
    public void run() {
        withdraw();
    }
}

