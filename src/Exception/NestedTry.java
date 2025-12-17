package Exception;

public class NestedTry {
    public static void main(String[] args) {
        try {
            try {
                int arr[] = {3,5,6,6,7};
                System.out.println(arr[5]);
            }catch (ArrayIndexOutOfBoundsException a) {
                System.out.println(a);
            }
            System.out.println(3/0);
        } catch (ArithmeticException a) {
            System.out.println(a);
        }
        System.out.println("Normal termination");
    }
}
