package Arrays;

import java.util.Scanner;

/* find biggest element in array  */
public class BiggestElement {
    public static void main(String[] args) {
        int arr[] = new int[5]; int max,i;
        Scanner sc = new Scanner(System.in);
        System.out.println("Input array elements: ");
        for (i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt(); // 2 333 53 53 6
        }
        max = arr[0]; // 2
        for ( i=1; i<arr.length; i++) { // i=1
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("biggest element is: " + max);
    }
}
