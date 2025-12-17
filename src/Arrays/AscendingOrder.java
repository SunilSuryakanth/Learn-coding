package Arrays;

import java.util.Scanner;
/* int arr[5] = {10 2 33 4 5};
ascending order = 4 2 5 10 33;
 */
public class AscendingOrder {
    public static void main(String[] args) {
        int size,temp;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of an array: ");
        size = sc.nextInt();
        int arr[] = new int[size];
        System.out.println("Input array elements: ");
        for (int i=0; i<size; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("printing array in ascending order: ");
        for (int i=0; i<size; i++) {
            for (int j=i+1; j<size; j++) {
                if (arr[i] >arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
            System.out.print(arr[i] + " ");
        }
        System.out.println();//for new line
        for (int i=0; i<size; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}