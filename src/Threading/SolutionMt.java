package Threading;

public class SolutionMt implements Runnable {
    int available = 2; int passenger;
    SolutionMt(int passenger) {
        this.passenger = passenger;
    }
    public synchronized void run() {
        String name = Thread.currentThread().getName();
        if (available >= passenger) {
            System.out.println(name +" Reserved the seat..");
            available = available-passenger;
        } else {
            System.out.println("Sorry Seat is not available");
        }
    }
}
class checkMt {
    public static void main(String[] args) {
        SolutionMt s = new SolutionMt(1);

        Thread t1 = new Thread(s);
        Thread t2 = new Thread(s);
        Thread t3 = new Thread(s);

        t1.setName("Anju");
        t2.setName("Sunil");
        t3.setName("Rajeshwari");

        t1.start(); t2.start(); t3.start();
    }
}
