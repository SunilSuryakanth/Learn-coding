package Exception;

public class FinallyBlock {
    public static void main(String[] args) {
        int a,b,c;
        try {
            System.out.println("Sunil");
            a = 3; b = 1; c=a/b;
            System.out.println(c);
            System.out.println("koule");
        } catch (ArithmeticException A) {
            System.out.println("Can't divide by zero");
            System.out.println(A);
        } finally {
            System.out.println("This block complesary prints");
        }
        System.out.println("End of the code");
    }
}
