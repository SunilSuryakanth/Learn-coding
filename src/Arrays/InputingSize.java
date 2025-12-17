package Arrays;

import java.util.Scanner;

//Dynamic array takes in run time
public class InputingSize {
    public static void main(String[] args) {
        int size;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of an array: ");
        size = sc.nextInt();
        int arr[] = new int[size];

        System.out.println("Enter the array elements: ");
        for (int i=0; i<size; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Printing arrays: ");
        for (int i=0; i<size; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
