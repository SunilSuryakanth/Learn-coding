package Exception;

public class MultipleTryCatch {
    public static void main(String[] args) {
        try {
           int a=3, b = 0, c=a/b;
            System.out.println(c);
        }catch (ArithmeticException A) {
            System.out.println("Can't divide by zero");
        }
        int arr[] = {3,5,67,74,6};
        try {
            System.out.println(arr[7]);
        } catch (ArrayIndexOutOfBoundsException O) {
            System.out.println("Index out of bound");
        }
    }
}
