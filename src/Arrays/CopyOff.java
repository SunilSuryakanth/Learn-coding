package Arrays;
import java.util.Arrays;
import java.util.Scanner;

/* copy elements from 1 array to another  */
public class CopyOff {
    public static void main(String[] args) {
        int arr[] = new int[4];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the elements for array1: ");
        for (int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt(); // 1 2 3 4
        }
        for (int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");  // 1 2 3 4
        }
        System.out.println();
        int arr2[] = Arrays.copyOf(arr,6);
        arr2[3] = 5; // we modifi this in center of running
        arr2[5] = 23;
        arr2[4] = 4;
        for (int i=0; i< arr2.length; i++) {
            System.out.print(arr2[i] + " "); // 1 2 3 5 4 23
        }
    }
}
