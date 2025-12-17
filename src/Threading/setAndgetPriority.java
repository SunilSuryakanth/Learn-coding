package Threading;

public class setAndgetPriority extends Thread {
    public void run() {
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getPriority());
    }
}
class checkSetPriority {
    public static void main(String[] args) {
        setAndgetPriority s1 = new setAndgetPriority();
        setAndgetPriority s2 = new setAndgetPriority();
        setAndgetPriority s3 = new setAndgetPriority();

        s1.setName("thread 1");
        s2.setName("thread 2");
        s3.setName("thread 3");

        s1.setPriority(2);
        s2.setPriority(5);
        s3.setPriority(10);

        s1.start(); s2.start(); s3.start();
    }
}
