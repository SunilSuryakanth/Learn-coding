package Threading;
// seat is one but all are getting seat


public class probleWithMT implements Runnable{
    int available=1,passanger;
    probleWithMT(int passanger) {
       this.passanger =  passanger;
    }
    public void run() {
        String name = Thread.currentThread().getName();
        if (available >= passanger) {
            System.out.println(name + " Reserved the seat");
            available = available-passanger;
        }else {
            System.out.println("Sorry, Seat not available.");
        }
    }
}
class testMT {
    public static void main(String[] args) {
        probleWithMT p = new probleWithMT(1);

        Thread t1 = new Thread(p);
        Thread t2 = new Thread(p);
        Thread t3 = new Thread(p);

        t1.setName("Sunil");
        t2.setName("Anjali");
        t3.setName("Rajeshwari");

        t1.start(); t2.start(); t3.start();
    }
}
