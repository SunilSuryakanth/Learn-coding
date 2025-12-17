package Threading;

public class isALiveMethod extends Thread {
}
class testisALive {
    public static void main(String[] args) {
        isALiveMethod i1 = new isALiveMethod();
        isALiveMethod i2 = new isALiveMethod();

        System.out.println(i1.isAlive());
        i1.start();
        System.out.println(i1.isAlive());
        System.out.println(i2.isAlive());
        i2.start();
        System.out.println(i2.isAlive());
    }
}
