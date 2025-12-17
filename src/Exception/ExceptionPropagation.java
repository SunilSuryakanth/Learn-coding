package Exception;

public class ExceptionPropagation {
    public static void main(String[] args) {
        m1();
    }
    public static void m1() {
        m2();
    }
    public static void m2() {
        try {
            m3();
        }catch (ArithmeticException a) {
            System.out.println("Exception handel by m2 method");
        }
    }
    public static void m3() {
        int a=5,b=0,c=a/b;
        System.out.println(c);
    }
}
