package Arrays;
import java.util.Arrays;
import java.util.Scanner;

public class Equals {
    public static void main(String[] args) {
        int arr[] = new int[5];
        int arr2[] = new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array1: ");
        for (int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter array2: ");
        for (int i=0; i<arr2.length; i++) {
            arr2[i] = sc.nextInt();
        }
        boolean b = Arrays.equals(arr,arr2);
        System.out.println("Array's is: " + b);
    }
}
