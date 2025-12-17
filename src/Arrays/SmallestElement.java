package Arrays;

import java.util.Scanner;

public class SmallestElement {
    public static void main(String[] args) {
        int arr[] = new int[5],min;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array elements: ");
        for (int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        min = arr[0];
        for (int i=1; i<arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("Smallest element is: " + min);
    }
}
