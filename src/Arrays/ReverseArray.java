package Arrays;

import java.util.Scanner;

/*Print Array elements in reverse order
input arr[] = 20 10 30 40 ---> 40 30 10 20 ;
 */
public class ReverseArray {
    public static void main(String[] args) {
        int size;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of an array: ");
        size = sc.nextInt();
        int arr[] = new int[size];
        System.out.print("Input array elements: ");
        for (int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("\nPrinting array elements: ");
        for (int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("\nprinting in reverse order: ");
        for (int i=arr.length-1; i>=0; i--) {
            System.out.print(arr[i] + " ");
        }
    }
}
