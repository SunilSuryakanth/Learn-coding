package Arrays;

import java.util.Scanner;

/* Copy array elements
first a[] = 10 20 30 ---? b[] = 10 20 30 (copy from a[] ) ;
 */
public class CopyArray {
    public static void main(String[] args) {
        int a[] = new int[5];
        int b[] = new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array eliments: ");
        for (int i=0; i<a.length; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("Printing array elements: ");
        for (int i=0; i<a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println("\nCopy array elements: ");
        for (int i=0; i<b.length; i++) {
            b[i] = a[i];
            System.out.print(b[i] + " ");
        }
    }
}
