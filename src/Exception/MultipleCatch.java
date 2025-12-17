package Exception;

import java.util.Scanner;

public class MultipleCatch {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            int a,b;
            System.out.println("Enter a And b: ");
            a = sc.nextInt();
            b = sc.nextInt();
            int c = a/b;
            System.out.println(c);

            int arr[] = new int[5];
            System.out.println("Enter array elements: ");
            for (int i=0; i<arr.length; i++) {
                arr[i] = sc.nextInt();
            }
            System.out.println(arr[3]);

            System.out.println("Enter the string which you want to covert case: ");
            String str = null;
            System.out.println(str.toUpperCase());

        } catch (ArrayIndexOutOfBoundsException A) {
            System.out.println("Array exception");
        } catch (ArithmeticException Ar) {
            System.out.println("Arithmetic exception");
        } catch (Exception e) {
            System.out.println("All type of exception handled here");
        }
    }
}
