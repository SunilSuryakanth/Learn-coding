package Exception;

public class TryCatchThrows {
    public static void print() throws InterruptedException {
        for (int i=1; i<=5; i++) {
            System.out.println(i);
            Thread.sleep(500);
        }
    }
    public static void main(String[] args) {
        try {
            print();
            System.out.println(10 / 0);
        }catch (InterruptedException e) {
            System.out.println("Interrupted");
        }catch (ArithmeticException a) {
            System.out.println("ArithmeticException handel");
        }
        System.out.println("Normally ended program");
    }
}
